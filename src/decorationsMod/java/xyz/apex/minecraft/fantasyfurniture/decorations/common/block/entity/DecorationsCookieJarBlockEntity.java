package xyz.apex.minecraft.fantasyfurniture.decorations.common.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerListener;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import xyz.apex.minecraft.fantasyfurniture.common.block.entity.component.InventoryBlockEntityComponent;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.DecorationsFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.block.DecorationsCookieJarBlock;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.menu.DecorationsCookieJarMenu;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.entity.BaseBlockEntityComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.entity.BlockEntityComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.entity.types.BlockEntityComponentTypes;

public final class DecorationsCookieJarBlockEntity extends BaseBlockEntityComponentHolder implements ContainerListener
{
    private static final int EMPTY_SLOT_LIMIT = 36;

    public DecorationsCookieJarBlockEntity(BlockEntityType<? extends DecorationsCookieJarBlockEntity> blockEntityType, BlockPos pos, BlockState blockState)
    {
        super(blockEntityType, pos, blockState);
    }

    @Override
    protected void registerComponents(BlockEntityComponentRegistrar registrar)
    {
        registrar.register(InventoryBlockEntityComponent.COMPONENT_TYPE, component -> component.withSlotCount(DecorationsCookieJarMenu.SIZE));
        registrar.register(BlockEntityComponentTypes.NAMEABLE);
    }

    @Override
    protected AbstractContainerMenu createMenu(int syncId, Inventory playerInventory)
    {
        return new DecorationsCookieJarMenu(DecorationsFurnitureSet.COOKIE_JAR_MENU.value(), syncId, playerInventory, this);
    }

    @Override
    public void slotChanged(AbstractContainerMenu menu, int slot, ItemStack stack)
    {
        updateFillState();
    }

    @Override
    public void dataChanged(AbstractContainerMenu menu, int slot, int value)
    {
    }

    private void updateFillState()
    {
        if(level == null)
            return;

        var oldBlockState = getBlockState();
        var maxItems = 0;
        var filledItems = 0;

        for(var i = 0; i < getContainerSize(); i++)
        {
            var stack = getItem(i);

            if(stack.isEmpty())
                maxItems += EMPTY_SLOT_LIMIT;
            else
            {
                maxItems += stack.getMaxStackSize();
                filledItems += stack.getCount();
            }
        }

        var fillPercent = filledItems * 100 / maxItems;
        var fillStage = fillPercent < 33 ? DecorationsCookieJarBlock.FillStage.EMPTY
                : fillPercent < 66 ? DecorationsCookieJarBlock.FillStage.HALF
                : DecorationsCookieJarBlock.FillStage.FULL;

        var newBlockState = oldBlockState.setValue(DecorationsCookieJarBlock.FILL_STAGE, fillStage);

        if(oldBlockState != newBlockState)
        {
            level.setBlockAndUpdate(worldPosition, newBlockState);
            setChanged();
        }
    }
}