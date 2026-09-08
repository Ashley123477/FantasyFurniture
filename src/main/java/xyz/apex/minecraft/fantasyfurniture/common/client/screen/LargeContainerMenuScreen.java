package xyz.apex.minecraft.fantasyfurniture.common.client.screen;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import xyz.apex.minecraft.fantasyfurniture.internal.core.InternalCore;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.PhysicalSide;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.SideOnly;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.menu.SimpleContainerMenuScreen;
import xyz.apex.minecraft.fantasyfurniture.common.menu.LargeContainerMenu;

@SideOnly(PhysicalSide.CLIENT)
public final class LargeContainerMenuScreen extends SimpleContainerMenuScreen<LargeContainerMenu>
{
    private static final ResourceLocation SPRITE_LARGE_STORAGE = ResourceLocation.fromNamespaceAndPath(InternalCore.ID, "container/large_storage/background");

    public LargeContainerMenuScreen(LargeContainerMenu menu, Inventory playerInventory, Component title)
    {
        super(menu, playerInventory, title);
    }

    @Override
    protected void init()
    {
        super.init();

        // draw the large storage frame 1:1; the texture has no baked slot outlines
        // (slot frames are drawn dynamically by the base class)
        setFrameSize(176, 222);
    }

    @Override
    protected ResourceLocation backgroundSprite()
    {
        return SPRITE_LARGE_STORAGE;
    }
}
