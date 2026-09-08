package xyz.apex.minecraft.fantasyfurniture.decorations.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class DecorationsMuffinsBlock extends DecorationsStackedBlock
{
    public static final IntegerProperty MUFFINS = IntegerProperty.create("muffins", 0, 2);

    public DecorationsMuffinsBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected DecorationsMuffinsBlock createCodecInstance(Properties properties)
    {
        return new DecorationsMuffinsBlock(properties);
    }

    @Override
    public IntegerProperty getStackSizeProperty()
    {
        return MUFFINS;
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        var count = blockState.getValue(MUFFINS);
        var shape = switch(count)
        {
            case 1 -> DecorationsShapes.MUFFINS_SHAPE_1;
            case 2 -> DecorationsShapes.MUFFINS_SHAPE_2;
            default -> DecorationsShapes.MUFFINS_SHAPE_0;
        };

        return DecorationsShapes.shape(this, blockState, pos, shape);
    }
}