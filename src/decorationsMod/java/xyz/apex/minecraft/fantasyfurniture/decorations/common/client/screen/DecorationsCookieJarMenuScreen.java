package xyz.apex.minecraft.fantasyfurniture.decorations.common.client.screen;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.DecorationsFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.menu.DecorationsCookieJarMenu;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.PhysicalSide;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.SideOnly;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.menu.SimpleContainerMenuScreen;

@SideOnly(PhysicalSide.CLIENT)
public final class DecorationsCookieJarMenuScreen extends SimpleContainerMenuScreen<DecorationsCookieJarMenu>
{
    private static final ResourceLocation SPRITE_COOKIE_JAR = ResourceLocation.fromNamespaceAndPath(DecorationsFurnitureSet.ID, "container/cookie_jar/background");

    public DecorationsCookieJarMenuScreen(DecorationsCookieJarMenu menu, Inventory playerInventory, Component title)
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
        return SPRITE_COOKIE_JAR;
    }
}