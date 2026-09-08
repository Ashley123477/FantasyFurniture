package xyz.apex.minecraft.fantasyfurniture.decorations.common.client.screen;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.DecorationsFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.menu.DecorationsStockingMenu;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.PhysicalSide;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.SideOnly;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.menu.SimpleContainerMenuScreen;

@SideOnly(PhysicalSide.CLIENT)
public final class DecorationsStockingMenuScreen extends SimpleContainerMenuScreen<DecorationsStockingMenu>
{
    private static final ResourceLocation SPRITE_STOCKING = ResourceLocation.fromNamespaceAndPath(DecorationsFurnitureSet.ID, "container/stocking/background");

    public DecorationsStockingMenuScreen(DecorationsStockingMenu menu, Inventory playerInventory, Component title)
    {
        super(menu, playerInventory, title);
    }

    @Override
    protected void init()
    {
        super.init();

        // the GUI texture is 176x166; slot frames are drawn dynamically by the base class
        setFrameSize(176, 166);
    }

    @Override
    protected ResourceLocation backgroundSprite()
    {
        return SPRITE_STOCKING;
    }
}