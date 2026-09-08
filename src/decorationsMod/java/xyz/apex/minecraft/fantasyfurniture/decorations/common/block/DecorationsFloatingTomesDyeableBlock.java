package xyz.apex.minecraft.fantasyfurniture.decorations.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class DecorationsFloatingTomesDyeableBlock extends DecorationsStackedBlock.Dyeable
{
    public DecorationsFloatingTomesDyeableBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected DecorationsFloatingTomesDyeableBlock createCodecInstance(Properties properties)
    {
        return new DecorationsFloatingTomesDyeableBlock(properties);
    }

    @Override
    public IntegerProperty getStackSizeProperty()
    {
        return DecorationsFloatingTomesBlock.TOMES;
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        var shape = blockState.getValue(DecorationsFloatingTomesBlock.TOMES) == 0
                ? DecorationsShapes.TOMES_SHAPE_0
                : DecorationsShapes.TOMES_SHAPE_1;

        return DecorationsShapes.shape(this, blockState, pos, shape);
    }
}