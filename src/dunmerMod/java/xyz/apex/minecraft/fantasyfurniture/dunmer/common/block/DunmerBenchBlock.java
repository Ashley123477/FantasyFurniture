package xyz.apex.minecraft.fantasyfurniture.dunmer.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.dunmer.common.DunmerFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.multiblock.MultiBlockComponent;
import xyz.apex.minecraft.fantasyfurniture.common.block.SeatBlock;
import xyz.apex.minecraft.fantasyfurniture.common.block.component.SeatComponent;

public final class DunmerBenchBlock extends BaseBlockComponentHolder implements SeatBlock
{
    public DunmerBenchBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected DunmerBenchBlock createCodecInstance(Properties properties)
    {
        return new DunmerBenchBlock(properties);
    }


    @Override
    public BlockPos getSittingPos(BlockGetter level, BlockState blockState, BlockPos pos)
    {
        var multiBlockType = getRequiredComponent(BlockComponentTypes.MULTI_BLOCK).getMultiBlockType();
        return MultiBlockComponent.rootPosition(multiBlockType, pos, blockState);
    }

    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        registrar.register(BlockComponentTypes.HORIZONTAL_FACING);
        registrar.register(BlockComponentTypes.WATERLOGGED);
        registrar.register(BlockComponentTypes.MULTI_BLOCK, component -> component.setMultiBlockType(DunmerFurnitureSet.MB_2WIDE));
        registrar.register(SeatComponent.COMPONENT_TYPE);
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        return DunmerShapes.shape(this, blockState, pos, DunmerShapes.BENCH_SHAPE);
    }
}