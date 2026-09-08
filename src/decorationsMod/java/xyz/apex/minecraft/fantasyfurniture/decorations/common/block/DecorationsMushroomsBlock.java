package xyz.apex.minecraft.fantasyfurniture.decorations.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class DecorationsMushroomsBlock extends DecorationsStackedBlock
{
    public static final IntegerProperty MUSHROOMS = IntegerProperty.create("mushrooms", 0, 2);

    private final boolean red;

    public DecorationsMushroomsBlock(Properties properties, boolean red)
    {
        super(properties);
        this.red = red;
    }

    @Override
    protected DecorationsMushroomsBlock createCodecInstance(Properties properties)
    {
        return new DecorationsMushroomsBlock(properties, red);
    }

    @Override
    public IntegerProperty getStackSizeProperty()
    {
        return MUSHROOMS;
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        var count = blockState.getValue(MUSHROOMS);
        VoxelShape shape;

        if(red)
        {
            shape = switch(count)
            {
                case 1 -> DecorationsShapes.MUSHROOMS_RED_SHAPE_1;
                case 2 -> DecorationsShapes.MUSHROOMS_RED_SHAPE_2;
                default -> DecorationsShapes.MUSHROOMS_RED_SHAPE_0;
            };
        }
        else
        {
            shape = switch(count)
            {
                case 1 -> DecorationsShapes.MUSHROOMS_BROWN_SHAPE_1;
                case 2 -> DecorationsShapes.MUSHROOMS_BROWN_SHAPE_2;
                default -> DecorationsShapes.MUSHROOMS_BROWN_SHAPE_0;
            };
        }

        var result = DecorationsShapes.shape(this, blockState, pos, shape);
        var offset = blockState.getOffset(level, pos);

        // 1.21.1 getOffset is never null (returns Vec3.ZERO when no offset type),
        // and Vec3 has no isZero(), so move unconditionally (a zero move is a no-op).
        return result.move(offset.x, offset.y, offset.z);
    }
}