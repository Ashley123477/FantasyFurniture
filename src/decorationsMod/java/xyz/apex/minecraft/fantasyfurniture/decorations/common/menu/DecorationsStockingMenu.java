package xyz.apex.minecraft.fantasyfurniture.decorations.common.menu;

import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.network.RegistryFriendlyByteBuf;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.menu.SimpleContainerMenu;

public class DecorationsStockingMenu extends SimpleContainerMenu
{
    public static final int ROWS = 2;
    public static final int COLS = 3;
    public static final int SIZE = ROWS * COLS;
    public static final int X = 62;
    public static final int Y = 26;

    public DecorationsStockingMenu(MenuType<? extends DecorationsStockingMenu> menuType, int syncId, Inventory playerInventory, Container container)
    {
        super(menuType, syncId, playerInventory, container);
    }

    @Override
    protected void bindSlots(Inventory playerInventory)
    {
        bindContainer(container, ROWS, COLS, X, Y, this::addSlot);
        bindPlayerInventory(playerInventory, this::addSlot);
    }

    public static DecorationsStockingMenu forNetwork(MenuType<? extends DecorationsStockingMenu> menuType, int syncId, Inventory inventory, RegistryFriendlyByteBuf buffer)
    {
        return new DecorationsStockingMenu(menuType, syncId, inventory, new SimpleContainer(SIZE));
    }
}