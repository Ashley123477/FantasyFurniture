package xyz.apex.minecraft.fantasyfurniture.royal.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.common.block.FurnaceBlock;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.DyeColorBlockComponent;

/**
 * Royal oven: smokes like the legacy royal oven (standard fuel burn times) and is dyeable.
 */
public final class RoyalOvenBlock extends FurnaceBlock
{
    public RoyalOvenBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected RoyalOvenBlock createCodecInstance(Properties properties)
    {
        return new RoyalOvenBlock(properties);
    }

    @Override
    protected net.minecraft.world.level.block.entity.BlockEntityType<?> getBlockEntityType()
    {
        return xyz.apex.minecraft.fantasyfurniture.royal.common.RoyalFurnitureSet.OVEN_BLOCK_ENTITY.value();
    }

    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        super.registerComponents(registrar);
        registrar.register(BlockComponentTypes.HORIZONTAL_FACING);
        registrar.register(DyeColorBlockComponent.COMPONENT_TYPE);
    }

    @Override
    public net.minecraft.world.item.ItemStack getCloneItemStack(net.minecraft.world.level.LevelReader level, BlockPos pos, BlockState blockState)
    {
        var stack = super.getCloneItemStack(level, pos, blockState);
        return DyeColorBlockComponent.applyToItem(blockState, stack);
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        return RoyalShapes.shape(this, blockState, pos, RoyalShapes.OVEN_SHAPE);
    }
}
