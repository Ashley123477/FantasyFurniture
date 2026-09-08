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
// Two blocks long, root at the foot end (the clicked cell); the far member is the head.
public final class VenthyrBedSingleBlock extends BaseBlockComponentHolder
{
    public VenthyrBedSingleBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected VenthyrBedSingleBlock createCodecInstance(Properties properties)
    {
        return new VenthyrBedSingleBlock(properties);
    }

    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
                registrar.register(BlockComponentTypes.MULTI_BLOCK, component -> component.setMultiBlockType(VenthyrFurnitureSet.MB_BED_SINGLE));
        registrar.register(BlockComponentTypes.WATERLOGGED);
        registrar.register(BlockComponentTypes.HORIZONTAL_FACING);
        registrar.register(BedComponent.COMPONENT_TYPE, component -> component.withHeadIndex(1));

    }
        @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        return VenthyrShapes.shape(this, blockState, pos, VenthyrShapes.BED_SINGLE_SHAPE);
    }

}
