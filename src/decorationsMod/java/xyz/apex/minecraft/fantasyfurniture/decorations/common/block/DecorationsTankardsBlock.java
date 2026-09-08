package xyz.apex.minecraft.fantasyfurniture.decorations.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class DecorationsTankardsBlock extends DecorationsStackedBlock
{
    public static final IntegerProperty TANKARDS = IntegerProperty.create("tankards", 0, 1);

    public DecorationsTankardsBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected DecorationsTankardsBlock createCodecInstance(Properties properties)
    {
        return new DecorationsTankardsBlock(properties);
    }

    @Override
    public IntegerProperty getStackSizeProperty()
    {
        return TANKARDS;
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        var shape = blockState.getValue(TANKARDS) == 0
                ? DecorationsShapes.TANKARDS_SHAPE_0
                : DecorationsShapes.TANKARDS_SHAPE_1;

        return DecorationsShapes.shape(this, blockState, pos, shape);
    }
}