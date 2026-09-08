package xyz.apex.minecraft.fantasyfurniture.decorations.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class DecorationsFloatingTomesBlock extends DecorationsStackedBlock
{
    public static final IntegerProperty TOMES = IntegerProperty.create("tomes", 0, 1);

    public DecorationsFloatingTomesBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected DecorationsFloatingTomesBlock createCodecInstance(Properties properties)
    {
        return new DecorationsFloatingTomesBlock(properties);
    }

    @Override
    public IntegerProperty getStackSizeProperty()
    {
        return TOMES;
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        var shape = blockState.getValue(TOMES) == 0
                ? DecorationsShapes.TOMES_SHAPE_0
                : DecorationsShapes.TOMES_SHAPE_1;

        return DecorationsShapes.shape(this, blockState, pos, shape);
    }
}