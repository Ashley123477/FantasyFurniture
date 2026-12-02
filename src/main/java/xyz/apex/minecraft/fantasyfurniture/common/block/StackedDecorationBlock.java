package xyz.apex.minecraft.fantasyfurniture.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.phys.BlockHitResult;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.DyeColorBlockComponent;

import java.util.List;

public abstract class StackedDecorationBlock extends BaseBlockComponentHolder
{
    protected StackedDecorationBlock(Properties properties)
    {
        super(properties);
    }

    public abstract IntegerProperty getStackSizeProperty();

    protected int getMinValue()
    {
        return getStackSizeProperty().getPossibleValues().stream().mapToInt(Integer::intValue).min().orElse(0);
    }

    protected int getMaxValue()
    {
        return getStackSizeProperty().getPossibleValues().stream().mapToInt(Integer::intValue).max().orElse(0);
    }

    protected boolean isForStack(ItemStack stack)
    {
        return stack.is(asItem());
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder)
    {
        super.createBlockStateDefinition(builder);
        builder.add(getStackSizeProperty());
    }

    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        registrar.register(BlockComponentTypes.HORIZONTAL_FACING);
        registrar.register(BlockComponentTypes.WATERLOGGED);
    }

    protected ItemStack getPoppedStack(BlockState blockState)
    {
        return new ItemStack(this);
    }

    /** Whether the given item may be added onto the given stack (same block, and same dye colour for dyeable stacks). */
    protected boolean canStackOnto(BlockState blockState, ItemStack stack)
    {
        return isForStack(stack);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context)
    {
        var level = context.getLevel();
        var pos = context.getClickedPos();
        var targetState = level.getBlockState(pos);

        if(targetState.is(this))
        {
            // adding onto an existing stack: keep its facing, dye colour and waterlogging, only bump the count
            var property = getStackSizeProperty();
            var amount = Math.min(getMaxValue(), targetState.getValue(property) + 1);

            if(amount != targetState.getValue(property))
            {
                for(var i = 0; i < 5; i++)
                {
                    level.addParticle(new BlockParticleOption(ParticleTypes.BLOCK, targetState), pos.getX() + .5D, pos.getY() + .5D, pos.getZ() + .5D, 0D, 0D, 0D);
                }
            }

            return targetState.setValue(property, amount);
        }

        return super.getStateForPlacement(context);
    }

    @Override
    public boolean canBeReplaced(BlockState blockState, BlockPlaceContext context)
    {
        if(blockState.is(this) && canStackOnto(blockState, context.getItemInHand()) && blockState.getValue(getStackSizeProperty()) < getMaxValue())
            return true;

        return super.canBeReplaced(blockState, context);
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState blockState, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit)
    {
        // empty hand: fall through to useWithoutItem, which takes one off the stack
        if(stack.isEmpty())
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;

        // dyes recolour the stack (handled by the dye component)
        if(DyeColorBlockComponent.isDye(stack))
            return super.useItemOn(stack, blockState, level, pos, player, hand, hit);

        // any other item (including this stack's own item, which places onto the stack via canBeReplaced)
        // gets its normal item use instead of touching the stack
        return ItemInteractionResult.SKIP_DEFAULT_BLOCK_INTERACTION;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState blockState, Level level, BlockPos pos, Player player, BlockHitResult hit)
    {
        // only reached with an empty main hand; if the offhand holds something that can stack onto this,
        // pass so the offhand item gets placed instead of taking one off
        if(!player.getMainHandItem().isEmpty()
                || (canStackOnto(blockState, player.getOffhandItem()) && blockState.getValue(getStackSizeProperty()) < getMaxValue()))
            return InteractionResult.PASS;

        return shrink(blockState, level, pos, player);
    }

    private InteractionResult shrink(BlockState blockState, Level level, BlockPos pos, Player player)
    {
        if(level.isClientSide)
            return InteractionResult.SUCCESS;

        var property = getStackSizeProperty();
        var count = blockState.getValue(property);
        var popped = player.getAbilities().instabuild ? ItemStack.EMPTY : getPoppedStack(blockState);

        if(count - 1 < getMinValue())
        {
            level.removeBlock(pos, false);
            spawnItemRightAbove(level, pos, popped);
            return InteractionResult.CONSUME;
        }

        var newState = blockState.setValue(property, count - 1);
        level.playSound(null, pos, blockState.getSoundType().getPlaceSound(), SoundSource.BLOCKS, 1.0F, 1.0F);
        level.setBlock(pos, newState, 3);
        spawnItemRightAbove(level, pos, popped);
        return InteractionResult.CONSUME;
    }

    @Override
    protected List<ItemStack> getDrops(BlockState blockState, LootParams.Builder params)
    {
        // the loot tables drop a single item; scale it up to the number of items in the stack
        var drops = super.getDrops(blockState, params);
        var count = blockState.getValue(getStackSizeProperty()) - getMinValue() + 1;

        if(count > 1)
        {
            for(var drop : drops)
            {
                if(isForStack(drop))
                    drop.setCount(Math.min(drop.getMaxStackSize(), drop.getCount() * count));
            }
        }

        return drops;
    }

    private void spawnItemRightAbove(Level level, BlockPos pos, ItemStack stack)
    {
        if(stack.isEmpty())
            return;

        var entity = new ItemEntity(level, pos.getX() + .5D, pos.getY() + 1.0D, pos.getZ() + .5D, stack);
        entity.setPickUpDelay(10);
        level.addFreshEntity(entity);
    }

    public static abstract class Dyeable extends StackedDecorationBlock
    {
        protected Dyeable(Properties properties)
        {
            super(properties);
        }

        @Override
        protected void registerComponents(BlockComponentRegistrar registrar)
        {
            super.registerComponents(registrar);
            registrar.register(DyeColorBlockComponent.COMPONENT_TYPE);
        }

        @Override
        protected boolean canStackOnto(BlockState blockState, ItemStack stack)
        {
            if(!super.canStackOnto(blockState, stack))
                return false;

            var defaultColor = defaultBlockState().getValue(DyeColorBlockComponent.DYE_COLOR);
            return DyeColorBlockComponent.dyeFromItemOr(stack, defaultColor) == blockState.getValue(DyeColorBlockComponent.DYE_COLOR);
        }

        @Override
        protected List<ItemStack> getDrops(BlockState blockState, LootParams.Builder params)
        {
            // the loot tables don't copy the dye colour, so apply it to our own drops here
            var drops = super.getDrops(blockState, params);
            drops.replaceAll(drop -> isForStack(drop) ? DyeColorBlockComponent.applyToItem(blockState, drop) : drop);
            return drops;
        }

        @Override
        protected ItemStack getPoppedStack(BlockState blockState)
        {
            return DyeColorBlockComponent.applyToItem(blockState, new ItemStack(this));
        }

        @Override
        public ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState blockState)
        {
            var stack = super.getCloneItemStack(level, pos, blockState);
            return DyeColorBlockComponent.applyToItem(blockState, stack);
        }
    }
}