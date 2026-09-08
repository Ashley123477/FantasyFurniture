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

public final class VenthyrBookshelfBlock extends BaseBlockComponentHolder
{
    public VenthyrBookshelfBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected VenthyrBookshelfBlock createCodecInstance(Properties properties)
    {
        return new VenthyrBookshelfBlock(properties);
    }

    @Override
    protected net.minecraft.world.level.block.entity.BlockEntityType<?> getBlockEntityType()
    {
        return VenthyrFurnitureSet.BOOKSHELF_BLOCK_ENTITY.value();
    }

    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        registrar.register(BlockComponentTypes.MENU_PROVIDER);
        registrar.register(BlockComponentTypes.HORIZONTAL_FACING);
        registrar.register(BlockComponentTypes.WATERLOGGED);
        registrar.register(BlockComponentTypes.MULTI_BLOCK, component -> component.setMultiBlockType(VenthyrFurnitureSet.MB_2x2x1));

    }
        @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        return VenthyrShapes.shape(this, blockState, pos, VenthyrShapes.BOOKSHELF_SHAPE);
    }

}
