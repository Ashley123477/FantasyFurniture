package xyz.apex.minecraft.fantasyfurniture.dunmer.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;

public final class DunmerPaintingSmallBlock extends BaseBlockComponentHolder
{
    public DunmerPaintingSmallBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected DunmerPaintingSmallBlock createCodecInstance(Properties properties)
    {
        return new DunmerPaintingSmallBlock(properties);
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
        return DunmerShapes.shape(this, blockState, pos, DunmerShapes.PAINTING_SMALL_SHAPE);
    }
}