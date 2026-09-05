package xyz.apex.minecraft.fantasyfurniture.royal.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.DyeColorBlockComponent;
import org.jetbrains.annotations.Nullable;

/**
 * Royal chalices: a stackable goblet block. Right clicking with the item grows the
 * stack (up to three goblets) and right clicking without it shrinks it, popping a
 * chalice like the legacy stacked block. Dyeable.
 */
public final class RoyalChalicesBlock extends BaseBlockComponentHolder
{
    public static final IntegerProperty CHALICES = IntegerProperty.create("chalices", 0, 2);

    public RoyalChalicesBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected RoyalChalicesBlock createCodecInstance(Properties properties)
    {
        return new RoyalChalicesBlock(properties);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder)
    {
        super.createBlockStateDefinition(builder);
        builder.add(CHALICES);
    }

    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        registrar.register(BlockComponentTypes.HORIZONTAL_FACING);
        registrar.register(BlockComponentTypes.WATERLOGGED);
        registrar.register(DyeColorBlockComponent.COMPONENT_TYPE);
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        var shape = switch(blockState.getValue(CHALICES))
        {
            case 1 -> RoyalShapes.CHALICES_SHAPE_1;
            case 2 -> RoyalShapes.CHALICES_SHAPE_2;
            default -> RoyalShapes.CHALICES_SHAPE_0;
        };

        // The current count-specific models have no facing rotation.
        return shape;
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
                var amount = Math.min(2, targetState.getValue(CHALICES) + 1);

                if(amount != targetState.getValue(CHALICES))
                {
                    for(var i = 0; i < 5; i++)
                    {
                        level.addParticle(new BlockParticleOption(ParticleTypes.BLOCK, targetState),
                                context.getClickedPos().getX() + .5D, context.getClickedPos().getY() + .5D, context.getClickedPos().getZ() + .5D, 0D, 0D, 0D);
                    }
                }

                state = state.setValue(CHALICES, amount);
            }
        }

        return state;
    }

    @Override
    public boolean canBeReplaced(BlockState state, BlockPlaceContext context)
    {
        var player = context.getPlayer();

        if(state.is(this) && player != null && player.getItemInHand(InteractionHand.MAIN_HAND).is(asItem()) && state.getValue(CHALICES) < 2)
            return true;

        return super.canBeReplaced(state, context);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState blockState, Level level, BlockPos pos, Player player, BlockHitResult hit)
    {
        // The legacy behavior only shrinks when the player is not holding the block item
        // (holding it grows the stack through the placement path above).
        if(player.getItemInHand(InteractionHand.MAIN_HAND).is(asItem())
                || player.getItemInHand(InteractionHand.OFF_HAND).is(asItem()))
            return InteractionResult.PASS;

        var count = blockState.getValue(CHALICES);
        var popped = DyeColorBlockComponent.applyToItem(blockState, new ItemStack(this));

        if(count - 1 < 0)
        {
            level.removeBlock(pos, false);
            popped.setCount(count + 1);
            spawnItemRightAbove(level, pos, popped);

            return InteractionResult.sidedSuccess(level.isClientSide);
        }

        var state = level.getBlockState(pos).setValue(CHALICES, count - 1);

        level.setBlock(pos, state, 3);
        level.playSound(player, pos, blockState.getSoundType().getPlaceSound(), SoundSource.BLOCKS, 1.0F, 1.0F);

        for(var i = 0; i < 5; i++)
        {
            level.addParticle(new BlockParticleOption(ParticleTypes.BLOCK, state), pos.getX() + .5D, pos.getY() + .5D, pos.getZ() + .5D, 0D, 0D, 0D);
        }

        spawnItemRightAbove(level, pos, popped);

        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    private void spawnItemRightAbove(Level level, BlockPos pos, ItemStack stack)
    {
        if(stack.isEmpty())
            return;

        var entity = new net.minecraft.world.entity.item.ItemEntity(level, pos.getX() + .5D, pos.getY() + 1.0D, pos.getZ() + .5D, stack);
        entity.setPickUpDelay(10);
        level.addFreshEntity(entity);
    }

    @Override
    public ItemStack getCloneItemStack(net.minecraft.world.level.LevelReader level, BlockPos pos, BlockState blockState)
    {
        var stack = super.getCloneItemStack(level, pos, blockState);
        stack.setCount(blockState.getValue(CHALICES) + 1);
        return DyeColorBlockComponent.applyToItem(blockState, stack);
    }
}
