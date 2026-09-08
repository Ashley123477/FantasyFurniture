package xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.factory;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Factory interface for constructing new BlockEntity entries.
 */
@FunctionalInterface
public interface BlockEntityFactory<T extends BlockEntity>
{
    /**
     * Returns new BlockEntity instance with given properties.
     */
    T create(BlockEntityType<T> blockEntityType, BlockPos pos, BlockState blockState);
}
