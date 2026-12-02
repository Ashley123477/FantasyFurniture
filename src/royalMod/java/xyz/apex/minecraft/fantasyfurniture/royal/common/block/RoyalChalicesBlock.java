package xyz.apex.minecraft.fantasyfurniture.royal.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.common.block.StackedDecorationBlock;

public final class RoyalChalicesBlock extends StackedDecorationBlock.Dyeable
{
    public static final IntegerProperty CHALICES = IntegerProperty.create("chalices", 0, 2);

    public RoyalChalicesBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected RoyalChalicesBlock createCodecInstance(Properties properties)
    {
        return new RoyalChalicesBlock(properties);
    }

    @Override
    public IntegerProperty getStackSizeProperty()
    {
        return CHALICES;
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        // Count-specific models have no facing rotation.
        return switch(blockState.getValue(CHALICES))
        {
            case 1 -> RoyalShapes.CHALICES_SHAPE_1;
            case 2 -> RoyalShapes.CHALICES_SHAPE_2;
            default -> RoyalShapes.CHALICES_SHAPE_0;
        };
    }

    @Override
    public ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState blockState)
    {
        var stack = super.getCloneItemStack(level, pos, blockState);
        stack.setCount(blockState.getValue(CHALICES) + 1);
        return stack;
    }
}
