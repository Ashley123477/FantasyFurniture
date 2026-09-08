package xyz.apex.minecraft.fantasyfurniture.decorations.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class DecorationsStackablePumpkinsBlock extends DecorationsStackedBlock
{
    public static final IntegerProperty PUMPKINS = IntegerProperty.create("pumpkins", 0, 2);

    public DecorationsStackablePumpkinsBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected DecorationsStackablePumpkinsBlock createCodecInstance(Properties properties)
    {
        return new DecorationsStackablePumpkinsBlock(properties);
    }

    @Override
    public IntegerProperty getStackSizeProperty()
    {
        return PUMPKINS;
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        var count = blockState.getValue(PUMPKINS);
        var shape = switch(count)
        {
            case 1 -> DecorationsShapes.STACKABLE_PUMPKINS_SHAPE_1;
            case 2 -> DecorationsShapes.STACKABLE_PUMPKINS_SHAPE_2;
            default -> DecorationsShapes.STACKABLE_PUMPKINS_SHAPE_0;
        };

        return DecorationsShapes.shape(this, blockState, pos, shape);
    }
}