package xyz.apex.minecraft.fantasyfurniture.venthyr.common.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.entity.BaseBlockEntityComponentHolder;

// Empty block entity backing the custom rendering of the urn.
public final class VenthyrWidowBloomBlockEntity extends BaseBlockEntityComponentHolder
{
    public VenthyrWidowBloomBlockEntity(BlockEntityType<? extends BaseBlockEntityComponentHolder> blockEntityType, BlockPos pos, BlockState blockState)
    {
        super(blockEntityType, pos, blockState);
    }
}