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
 * Royal desk (right): a two-wide (model frame) five slot container. Dyeable.
 */
public final class RoyalDeskRightBlock extends RoyalSmallContainerBlock
{
    public RoyalDeskRightBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected RoyalDeskRightBlock createCodecInstance(Properties properties)
    {
        return new RoyalDeskRightBlock(properties);
    }

    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
                super.registerComponents(registrar);
        registrar.register(BlockComponentTypes.HORIZONTAL_FACING);
        registrar.register(BlockComponentTypes.WATERLOGGED);
        registrar.register(DyeColorBlockComponent.COMPONENT_TYPE);
        registrar.register(BlockComponentTypes.MULTI_BLOCK, component -> component.setMultiBlockType(RoyalFurnitureSet.MB_2WIDE));

    }
        @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        return RoyalShapes.shape(this, blockState, pos, RoyalShapes.DESK_RIGHT_SHAPE);
    }

    
    @Override
    public net.minecraft.world.item.ItemStack getCloneItemStack(net.minecraft.world.level.LevelReader level, BlockPos pos, BlockState blockState)
    {
        var stack = super.getCloneItemStack(level, pos, blockState);
        return DyeColorBlockComponent.applyToItem(blockState, stack);
    }

}
