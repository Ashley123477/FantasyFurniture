package xyz.apex.minecraft.fantasyfurniture.royal.common.integrations.rei;

import me.shedaniel.rei.api.client.plugins.REIClientPlugin;
import me.shedaniel.rei.api.client.registry.entry.CollapsibleEntryRegistry;
import me.shedaniel.rei.api.common.util.EntryStacks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import xyz.apex.minecraft.fantasyfurniture.royal.common.RoyalFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.entry.ItemEntry;

public class RoyalFurnitureSetReiClientPlugin implements REIClientPlugin
{
    @Override
    public void registerCollapsibleEntries(CollapsibleEntryRegistry registry)
    {
        registry.group(
                ResourceLocation.fromNamespaceAndPath(RoyalFurnitureSet.ID, "rei_group"),
                Component.literal("Royal"),
                RoyalFurnitureSet.REGISTRAR
                        .getAll(Registries.ITEM)
                        .stream()
                        .map(ItemEntry::cast)
                        .map(EntryStacks::of)
                        .toList()
        );
    }
}