package xyz.apex.minecraft.fantasyfurniture.decorations.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class DecorationsBookStackBlock extends DecorationsStackedBlock
{
    public static final IntegerProperty BOOKS = IntegerProperty.create("books", 0, 2);

    public DecorationsBookStackBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected DecorationsBookStackBlock createCodecInstance(Properties properties)
    {
        return new DecorationsBookStackBlock(properties);
    }

    @Override
    public IntegerProperty getStackSizeProperty()
    {
        return BOOKS;
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        var count = blockState.getValue(BOOKS);
        var shape = switch(count)
        {
            case 1 -> DecorationsShapes.BOOK_STACK_SHAPE_1;
            case 2 -> DecorationsShapes.BOOK_STACK_SHAPE_2;
            default -> DecorationsShapes.BOOK_STACK_SHAPE_0;
        };

        return DecorationsShapes.shape(this, blockState, pos, shape);
    }
}