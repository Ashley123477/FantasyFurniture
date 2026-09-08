package xyz.apex.minecraft.fantasyfurniture.necrolord.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.necrolord.common.NecrolordFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;

public final class NecrolordWardrobeBottomBlock extends NecrolordLargeContainerBlock
{
    public NecrolordWardrobeBottomBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected NecrolordWardrobeBottomBlock createCodecInstance(Properties properties)
    {
        return new NecrolordWardrobeBottomBlock(properties);
    }

    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
                super.registerComponents(registrar);
        registrar.register(BlockComponentTypes.HORIZONTAL_FACING);
        registrar.register(BlockComponentTypes.WATERLOGGED);
        registrar.register(BlockComponentTypes.MULTI_BLOCK, component -> component.setMultiBlockType(NecrolordFurnitureSet.MB_2x2x1));

    }
        @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        return NecrolordShapes.shape(this, blockState, pos, NecrolordShapes.WARDROBE_BOTTOM_SHAPE);
    }


}
