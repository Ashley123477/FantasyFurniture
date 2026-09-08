package xyz.apex.minecraft.fantasyfurniture.venthyr.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.common.block.FurnaceBlock;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;

public final class VenthyrOvenBlock extends FurnaceBlock
{
    public VenthyrOvenBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected VenthyrOvenBlock createCodecInstance(Properties properties)
    {
        return new VenthyrOvenBlock(properties);
    }

    @Override
    protected net.minecraft.world.level.block.entity.BlockEntityType<?> getBlockEntityType()
    {
        return xyz.apex.minecraft.fantasyfurniture.venthyr.common.VenthyrFurnitureSet.OVEN_BLOCK_ENTITY.value();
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
        return VenthyrShapes.shape(this, blockState, pos, VenthyrShapes.OVEN_SHAPE);
    }
}
