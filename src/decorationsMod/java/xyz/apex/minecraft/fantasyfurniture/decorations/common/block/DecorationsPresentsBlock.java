package xyz.apex.minecraft.fantasyfurniture.decorations.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class DecorationsPresentsBlock extends DecorationsStackedBlock
{
    public static final IntegerProperty PRESENTS = IntegerProperty.create("presents", 0, 1);

    public DecorationsPresentsBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected DecorationsPresentsBlock createCodecInstance(Properties properties)
    {
        return new DecorationsPresentsBlock(properties);
    }

    @Override
    public IntegerProperty getStackSizeProperty()
    {
        return PRESENTS;
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        var shape = blockState.getValue(PRESENTS) == 0
                ? DecorationsShapes.PRESENTS_SHAPE_0
                : DecorationsShapes.PRESENTS_SHAPE_1;

        return DecorationsShapes.shape(this, blockState, pos, shape);
    }
}