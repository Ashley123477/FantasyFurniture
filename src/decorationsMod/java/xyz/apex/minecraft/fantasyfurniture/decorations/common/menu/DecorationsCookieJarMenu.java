package xyz.apex.minecraft.fantasyfurniture.decorations.common.menu;

import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.network.RegistryFriendlyByteBuf;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.block.entity.DecorationsCookieJarBlockEntity;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.menu.EnhancedSlot;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.menu.SimpleContainerMenu;

public class DecorationsCookieJarMenu extends SimpleContainerMenu
{
    public static final int ROWS = 3;
    public static final int COLS = 3;
    public static final int SIZE = ROWS * COLS;
    public static final int X = 62;
    public static final int Y = 17;

    public DecorationsCookieJarMenu(MenuType<? extends DecorationsCookieJarMenu> menuType, int syncId, Inventory playerInventory, Container container)
    {
        super(menuType, syncId, playerInventory, container);
    }

    @Override
    protected void bindSlots(Inventory playerInventory)
    {
        for(var i = 0; i < ROWS; i++)
        {
            for(var j = 0; j < COLS; j++)
            {
                addSlot(new CookieSlot(container, j + i * COLS, X + j * SLOT_SIZE, Y + i * SLOT_SIZE));
            }
        }

        bindPlayerInventory(playerInventory, this::addSlot);

        if(container instanceof DecorationsCookieJarBlockEntity blockEntity)
            addSlotListener(blockEntity);
    }

    public static DecorationsCookieJarMenu forNetwork(MenuType<? extends DecorationsCookieJarMenu> menuType, int syncId, Inventory inventory, RegistryFriendlyByteBuf buffer)
    {
        return new DecorationsCookieJarMenu(menuType, syncId, inventory, new SimpleContainer(SIZE));
    }

    // Only cookies may be placed (1.20.2 parity).
    public static final class CookieSlot extends EnhancedSlot
    {
        public CookieSlot(Container container, int slotIndex, int x, int y)
        {
            super(container, slotIndex, x, y);
        }

        @Override
        public boolean mayPlace(ItemStack stack)
        {
            return stack.is(Items.COOKIE);
        }
    }
}