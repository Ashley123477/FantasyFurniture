package xyz.apex.minecraft.fantasyfurniture.royal.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.royal.common.RoyalFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.DyeColorBlockComponent;

/**
 * Royal food: a small serving block with a horizontal facing.
 */
public final class RoyalFoodBlock extends BaseBlockComponentHolder
{
    public RoyalFoodBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected RoyalFoodBlock createCodecInstance(Properties properties)
    {
        return new RoyalFoodBlock(properties);
    }

    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
                registrar.register(BlockComponentTypes.HORIZONTAL_FACING);
        registrar.register(BlockComponentTypes.WATERLOGGED);
    }
        @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        return RoyalShapes.shape(this, blockState, pos, RoyalShapes.FOOD_SHAPE);
    }

    
}
