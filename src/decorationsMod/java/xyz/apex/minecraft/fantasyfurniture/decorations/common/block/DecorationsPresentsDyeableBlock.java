package xyz.apex.minecraft.fantasyfurniture.decorations.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class DecorationsPresentsDyeableBlock extends DecorationsStackedBlock.Dyeable
{
    public DecorationsPresentsDyeableBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected DecorationsPresentsDyeableBlock createCodecInstance(Properties properties)
    {
        return new DecorationsPresentsDyeableBlock(properties);
    }

    @Override
    public IntegerProperty getStackSizeProperty()
    {
        return DecorationsPresentsBlock.PRESENTS;
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        var shape = blockState.getValue(DecorationsPresentsBlock.PRESENTS) == 0
                ? DecorationsShapes.PRESENTS_SHAPE_0
                : DecorationsShapes.PRESENTS_SHAPE_1;

        return DecorationsShapes.shape(this, blockState, pos, shape);
    }
}