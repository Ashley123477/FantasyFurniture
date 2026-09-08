package xyz.apex.minecraft.fantasyfurniture.necrolord.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.common.block.FurnaceBlock;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;

public final class NecrolordOvenBlock extends FurnaceBlock
{
    public NecrolordOvenBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected NecrolordOvenBlock createCodecInstance(Properties properties)
    {
        return new NecrolordOvenBlock(properties);
    }

    @Override
    protected net.minecraft.world.level.block.entity.BlockEntityType<?> getBlockEntityType()
    {
        return xyz.apex.minecraft.fantasyfurniture.necrolord.common.NecrolordFurnitureSet.OVEN_BLOCK_ENTITY.value();
    }

    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        super.registerComponents(registrar);
        registrar.register(BlockComponentTypes.HORIZONTAL_FACING);
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        return NecrolordShapes.shape(this, blockState, pos, NecrolordShapes.OVEN_SHAPE);
    }
}
