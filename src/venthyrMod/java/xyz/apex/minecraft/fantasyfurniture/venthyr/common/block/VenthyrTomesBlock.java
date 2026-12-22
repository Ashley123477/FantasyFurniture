package xyz.apex.minecraft.fantasyfurniture.venthyr.common.block;

import java.util.List;
import net.minecraft.world.level.storage.loot.LootParams;
import xyz.apex.minecraft.fantasyfurniture.common.block.StackedDecorationBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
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

public final class VenthyrTomesBlock extends BaseBlockComponentHolder
{
    public static final IntegerProperty TOMES = IntegerProperty.create("tomes", 0, 2);

    public VenthyrTomesBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected VenthyrTomesBlock createCodecInstance(Properties properties)
    {
        return new VenthyrTomesBlock(properties);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder)
    {
        super.createBlockStateDefinition(builder);
        builder.add(TOMES);
    }

    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        registrar.register(BlockComponentTypes.HORIZONTAL_FACING);
        registrar.register(BlockComponentTypes.WATERLOGGED);
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        var shape = switch(blockState.getValue(TOMES))
        {
            case 1 -> VenthyrShapes.TOMES_SHAPE_1;
            case 2 -> VenthyrShapes.TOMES_SHAPE_2;
            default -> VenthyrShapes.TOMES_SHAPE_0;
        };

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
                var amount = Math.min(2, targetState.getValue(TOMES) + 1);

                if(amount != targetState.getValue(TOMES))
                {
                    for(var i = 0; i < 5; i++)
                    {
                        level.addParticle(new BlockParticleOption(ParticleTypes.BLOCK, targetState),
                                context.getClickedPos().getX() + .5D, context.getClickedPos().getY() + .5D, context.getClickedPos().getZ() + .5D, 0D, 0D, 0D);
                    }
                }

                state = state.setValue(TOMES, amount);
            }
        }

        return state;
    }

    @Override
    public boolean canBeReplaced(BlockState state, BlockPlaceContext context)
    {
        var player = context.getPlayer();

        if(state.is(this) && player != null && player.getItemInHand(InteractionHand.MAIN_HAND).is(asItem()) && state.getValue(TOMES) < 2)
            return true;

        return super.canBeReplaced(state, context);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState blockState, Level level, BlockPos pos, Player player, BlockHitResult hit)
    {
        if(player.getItemInHand(InteractionHand.MAIN_HAND).is(asItem())
                || player.getItemInHand(InteractionHand.OFF_HAND).is(asItem()))
            return InteractionResult.PASS;

        var count = blockState.getValue(TOMES);
        var popped = new ItemStack(this);

        if(count - 1 < 0)
        {
            level.removeBlock(pos, false);
            popped.setCount(count + 1);
            spawnItemRightAbove(level, pos, popped);

            return InteractionResult.sidedSuccess(level.isClientSide);
        }

        var state = level.getBlockState(pos).setValue(TOMES, count - 1);

        level.setBlock(pos, state, 3);
        level.playSound(player, pos, blockState.getSoundType().getPlaceSound(), SoundSource.BLOCKS, 1.0F, 1.0F);

        for(var i = 0; i < 5; i++)
        {
            level.addParticle(new BlockParticleOption(ParticleTypes.BLOCK, state), pos.getX() + .5D, pos.getY() + .5D, pos.getZ() + .5D, 0D, 0D, 0D);
        }

        spawnItemRightAbove(level, pos, popped);

        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    protected List<ItemStack> getDrops(BlockState blockState, LootParams.Builder params)
    {
        return StackedDecorationBlock.withStackCount(super.getDrops(blockState, params), this, blockState.getValue(TOMES) + 1);
    }

    private void spawnItemRightAbove(Level level, BlockPos pos, ItemStack stack)
    {
        if(stack.isEmpty())
            return;

        var entity = new net.minecraft.world.entity.item.ItemEntity(level, pos.getX() + .5D, pos.getY() + 1.0D, pos.getZ() + .5D, stack);
        entity.setPickUpDelay(10);
        level.addFreshEntity(entity);
    }
}