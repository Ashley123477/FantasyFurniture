package xyz.apex.minecraft.fantasyfurniture.decorations.common.block;

import net.minecraft.world.item.DyeColor;
import java.util.List;
import net.minecraft.world.level.storage.loot.LootParams;
import xyz.apex.minecraft.fantasyfurniture.common.block.StackedDecorationBlock;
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
import net.minecraft.world.phys.BlockHitResult;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.DyeColorBlockComponent;

public abstract class DecorationsStackedBlock extends BaseBlockComponentHolder
{
    protected DecorationsStackedBlock(Properties properties)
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

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context)
    {
        var state = super.getStateForPlacement(context);

        if(state != null)
        {
            var level = context.getLevel();
            var targetState = level.getBlockState(context.getClickedPos());

            if(targetState.is(this))
            {
                var property = getStackSizeProperty();
                var amount = Math.min(getMaxValue(), targetState.getValue(property) + 1);

                if(amount != targetState.getValue(property))
                {
                    for(var i = 0; i < 5; i++)
                    {
                        level.addParticle(new BlockParticleOption(ParticleTypes.BLOCK, targetState),
                                context.getClickedPos().getX() + .5D, context.getClickedPos().getY() + .5D, context.getClickedPos().getZ() + .5D, 0D, 0D, 0D);
                    }
                }

                state = state.setValue(property, amount);
            }
        }

        return state;
    }

    @Override
    public boolean canBeReplaced(BlockState blockState, BlockPlaceContext context)
    {
        var player = context.getPlayer();

        if(blockState.is(this) && player != null && player.getItemInHand(InteractionHand.MAIN_HAND).is(asItem())
                && blockState.getValue(getStackSizeProperty()) < getMaxValue())
            return true;

        return super.canBeReplaced(blockState, context);
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState blockState, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit)
    {
        if(isForStack(stack) || DyeColorBlockComponent.isDye(stack))
            return super.useItemOn(stack, blockState, level, pos, player, hand, hit);

        return toItemInteractionResult(shrink(blockState, level, pos, player));
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState blockState, Level level, BlockPos pos, Player player, BlockHitResult hit)
    {
        // dont take one off if holding the same item or a dye
        var mainHand = player.getMainHandItem();
        var offhand = player.getOffhandItem();

        if(isForStack(mainHand) || isForStack(offhand) || DyeColorBlockComponent.isDye(mainHand) || DyeColorBlockComponent.isDye(offhand))
            return super.useWithoutItem(blockState, level, pos, player, hit);

        return shrink(blockState, level, pos, player);
    }

    private ItemInteractionResult toItemInteractionResult(InteractionResult result)
    {
        return switch(result)
        {
            case SUCCESS, CONSUME, CONSUME_PARTIAL -> ItemInteractionResult.sidedSuccess(true);
            case FAIL -> ItemInteractionResult.FAIL;
            default -> ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        };
    }

    private InteractionResult shrink(BlockState blockState, Level level, BlockPos pos, Player player)
    {
        var property = getStackSizeProperty();
        var count = blockState.getValue(property);
        var popped = getPoppedStack(blockState);

        if(count - 1 < getMinValue())
        {
            level.removeBlock(pos, false);
            popped.setCount(count - getMinValue() + 1);
            spawnItemRightAbove(level, pos, popped);

            return InteractionResult.sidedSuccess(level.isClientSide);
        }

        var newState = blockState.setValue(property, count - 1);

        level.playSound(player, pos, blockState.getSoundType().getPlaceSound(), SoundSource.BLOCKS, 1.0F, 1.0F);

        for(var i = 0; i < 5; i++)
        {
            level.addParticle(new BlockParticleOption(ParticleTypes.BLOCK, newState), pos.getX() + .5D, pos.getY() + .5D, pos.getZ() + .5D, 0D, 0D, 0D);
        }

        level.setBlock(pos, newState, 3);
        spawnItemRightAbove(level, pos, popped);

        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    protected List<ItemStack> getDrops(BlockState blockState, LootParams.Builder params)
    {
        return StackedDecorationBlock.withStackCount(super.getDrops(blockState, params), this, blockState.getValue(getStackSizeProperty()) - getMinValue() + 1);
    }

    private void spawnItemRightAbove(Level level, BlockPos pos, ItemStack stack)
    {
        if(stack.isEmpty())
            return;

        var entity = new ItemEntity(level, pos.getX() + .5D, pos.getY() + 1.0D, pos.getZ() + .5D, stack);
        entity.setPickUpDelay(10);
        level.addFreshEntity(entity);
    }

    public static abstract class Dyeable extends DecorationsStackedBlock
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
        public boolean canBeReplaced(BlockState blockState, BlockPlaceContext context)
        {
            // dont mix colors in one stack
            if(blockState.is(this) && DyeColorBlockComponent.dyeFromItemOr(context.getItemInHand(), DyeColor.WHITE) != blockState.getValue(DyeColorBlockComponent.DYE_COLOR))
                return false;

            return super.canBeReplaced(blockState, context);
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