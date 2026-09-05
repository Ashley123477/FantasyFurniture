package xyz.apex.minecraft.fantasyfurniture.dunmer.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.dunmer.common.DunmerFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;
import xyz.apex.minecraft.fantasyfurniture.common.block.FurnaceBlock;

/**
 * Dunmer cooking spit: the set's two-wide (model frame, root at the +x/-z corner
 * of the drawn model) oven. It smokes like the legacy {@code OvenMultiBlock}
 * ({@code OvenBlockEntity}, standard burn times) and awards recipes and
 * experience on removal (handled by the furnace block entity).
 */
public final class DunmerCookingSpitBlock extends FurnaceBlock
{
    public DunmerCookingSpitBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected DunmerCookingSpitBlock createCodecInstance(Properties properties)
    {
        return new DunmerCookingSpitBlock(properties);
    }

    @Override
    protected BlockEntityType<?> getBlockEntityType()
    {
        return DunmerFurnitureSet.COOKING_SPIT_BLOCK_ENTITY.value();
    }


    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        super.registerComponents(registrar);

        registrar.register(BlockComponentTypes.MULTI_BLOCK, component -> component.setMultiBlockType(DunmerFurnitureSet.MB_2WIDE));
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        return DunmerShapes.shape(this, blockState, pos, DunmerShapes.OVEN_SHAPE);
    }
}
