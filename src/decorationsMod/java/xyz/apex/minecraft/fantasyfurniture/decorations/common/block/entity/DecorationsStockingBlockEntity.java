package xyz.apex.minecraft.fantasyfurniture.decorations.common.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import xyz.apex.minecraft.fantasyfurniture.common.block.entity.component.InventoryBlockEntityComponent;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.DecorationsFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.menu.DecorationsStockingMenu;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.entity.BaseBlockEntityComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.entity.BlockEntityComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.entity.types.BlockEntityComponentTypes;

public final class DecorationsStockingBlockEntity extends BaseBlockEntityComponentHolder
{
    public DecorationsStockingBlockEntity(BlockEntityType<? extends DecorationsStockingBlockEntity> blockEntityType, BlockPos pos, BlockState blockState)
    {
        super(blockEntityType, pos, blockState);
    }

    @Override
    protected void registerComponents(BlockEntityComponentRegistrar registrar)
    {
        registrar.register(InventoryBlockEntityComponent.COMPONENT_TYPE, component -> component.withSlotCount(DecorationsStockingMenu.SIZE));
        registrar.register(BlockEntityComponentTypes.NAMEABLE);
    }

    @Override
    protected AbstractContainerMenu createMenu(int syncId, Inventory playerInventory)
    {
        return new DecorationsStockingMenu(DecorationsFurnitureSet.STOCKING_MENU.value(), syncId, playerInventory, this);
    }
}