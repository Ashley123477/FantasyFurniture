package xyz.apex.minecraft.fantasyfurniture.common.client.screen;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import xyz.apex.minecraft.fantasyfurniture.internal.core.InternalCore;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.PhysicalSide;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.SideOnly;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.menu.SimpleContainerMenuScreen;
import xyz.apex.minecraft.fantasyfurniture.common.menu.MediumContainerMenu;

@SideOnly(PhysicalSide.CLIENT)
public final class MediumContainerMenuScreen extends SimpleContainerMenuScreen<MediumContainerMenu>
{
    private static final ResourceLocation SPRITE_MEDIUM_STORAGE = ResourceLocation.fromNamespaceAndPath(InternalCore.ID, "container/medium_storage/background");

    public MediumContainerMenuScreen(MediumContainerMenu menu, Inventory playerInventory, Component title)
    {
        super(menu, playerInventory, title);
    }

    @Override
    protected void init()
    {
        super.init();

        // draw the restored 1.20.2 medium storage frame 1:1; the texture contains
        // no baked slot outlines, slot frames are drawn dynamically by the base class
        setFrameSize(176, 166);
    }

    @Override
    protected ResourceLocation backgroundSprite()
    {
        return SPRITE_MEDIUM_STORAGE;
    }
}
