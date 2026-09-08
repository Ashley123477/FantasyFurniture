package xyz.apex.minecraft.fantasyfurniture.venthyr.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.venthyr.common.VenthyrFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;
import xyz.apex.minecraft.fantasyfurniture.common.block.component.BedComponent;
// 2x2 bed, root at the foot end corner (the clicked cell); the far-end members are the head.
public final class VenthyrBedDoubleBlock extends BaseBlockComponentHolder
{
    public VenthyrBedDoubleBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected VenthyrBedDoubleBlock createCodecInstance(Properties properties)
    {
        return new VenthyrBedDoubleBlock(properties);
    }

    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
                registrar.register(BlockComponentTypes.MULTI_BLOCK, component -> component.setMultiBlockType(VenthyrFurnitureSet.MB_BED_DOUBLE));
        registrar.register(BlockComponentTypes.WATERLOGGED);
        registrar.register(BlockComponentTypes.HORIZONTAL_FACING);
        registrar.register(BedComponent.COMPONENT_TYPE, component -> component.withHeadIndex(2, 3));

    }
        @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        return VenthyrShapes.shape(this, blockState, pos, VenthyrShapes.BED_DOUBLE_SHAPE);
    }

}
