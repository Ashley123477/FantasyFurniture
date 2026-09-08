package xyz.apex.minecraft.fantasyfurniture.decorations.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class DecorationsSnowballsBlock extends DecorationsStackedBlock
{
    public static final IntegerProperty SNOWBALLS = IntegerProperty.create("snowballs", 0, 3);

    public DecorationsSnowballsBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected DecorationsSnowballsBlock createCodecInstance(Properties properties)
    {
        return new DecorationsSnowballsBlock(properties);
    }

    @Override
    public IntegerProperty getStackSizeProperty()
    {
        return SNOWBALLS;
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        var count = blockState.getValue(SNOWBALLS);
        var shape = switch(count)
        {
            case 1 -> DecorationsShapes.SNOWBALLS_SHAPE_1;
            case 2 -> DecorationsShapes.SNOWBALLS_SHAPE_2;
            case 3 -> DecorationsShapes.SNOWBALLS_SHAPE_3;
            default -> DecorationsShapes.SNOWBALLS_SHAPE_0;
        };

        return DecorationsShapes.shape(this, blockState, pos, shape);
    }
}