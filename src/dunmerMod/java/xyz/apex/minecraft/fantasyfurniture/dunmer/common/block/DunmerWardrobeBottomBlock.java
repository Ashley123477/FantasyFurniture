package xyz.apex.minecraft.fantasyfurniture.dunmer.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.dunmer.common.DunmerFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;

/**
 * Bottom half of the two-wide-by-two-tall Dunmer wardrobe (the pattern root is the
 * +x/-z corner of the drawn model, at the lower level).
 */
public final class DunmerWardrobeBottomBlock extends DunmerLargeContainerBlock
{
    public DunmerWardrobeBottomBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected DunmerWardrobeBottomBlock createCodecInstance(Properties properties)
    {
        return new DunmerWardrobeBottomBlock(properties);
    }


    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        super.registerComponents(registrar);

        registrar.register(BlockComponentTypes.HORIZONTAL_FACING);
        registrar.register(BlockComponentTypes.WATERLOGGED);
        registrar.register(BlockComponentTypes.MULTI_BLOCK, component -> component.setMultiBlockType(DunmerFurnitureSet.MB_2x2x1));
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        return DunmerShapes.shape(this, blockState, pos, DunmerShapes.WARDROBE_BOTTOM_SHAPE);
    }
}