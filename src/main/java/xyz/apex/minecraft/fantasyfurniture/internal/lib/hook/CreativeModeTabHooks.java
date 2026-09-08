package xyz.apex.minecraft.fantasyfurniture.internal.lib.hook;


import net.minecraft.Util;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import org.jetbrains.annotations.ApiStatus;
import xyz.apex.minecraft.fantasyfurniture.internal.core.InternalCore;

import java.util.function.Consumer;

/**
 * Hooks for registering new creative mode tabs and modifying existing ones.
 */
@ApiStatus.NonExtendable
public interface CreativeModeTabHooks
{
    /**
     * Returns a raw CreativeModeTab builder; internal use only, prefer {@link CreativeModeTabBuilder}.
     */
    @ApiStatus.Internal
    CreativeModeTab.Builder createNewBuilder();

    /**
     * Registers listener to modify given creative mode tab.
     */
    void modify(ResourceKey<CreativeModeTab> creativeModeTab, Consumer<CreativeModeTab.Output> modifier);

    static CreativeModeTabHooks get()
    {
        return InternalCore.CREATIVE_MODE_TAB_HOOKS;
    }

    /**
     * Returns translatable component for creative mode tab translation key.
     */
    static Component getDisplayName(String ownerId, String registrationName)
    {
        return Component.translatable(Util.makeDescriptionId("itemGroup", ResourceLocation.fromNamespaceAndPath(ownerId, registrationName)));
    }
}
