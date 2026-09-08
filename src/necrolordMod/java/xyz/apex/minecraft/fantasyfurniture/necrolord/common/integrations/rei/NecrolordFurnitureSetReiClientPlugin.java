package xyz.apex.minecraft.fantasyfurniture.necrolord.common.integrations.rei;

import me.shedaniel.rei.api.client.plugins.REIClientPlugin;
import me.shedaniel.rei.api.client.registry.entry.CollapsibleEntryRegistry;
import me.shedaniel.rei.api.common.util.EntryStacks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.entry.ItemEntry;
import xyz.apex.minecraft.fantasyfurniture.necrolord.common.NecrolordFurnitureSet;

public class NecrolordFurnitureSetReiClientPlugin implements REIClientPlugin
{
    @Override
    public void registerCollapsibleEntries(CollapsibleEntryRegistry registry)
    {
        registry.group(
                ResourceLocation.fromNamespaceAndPath(NecrolordFurnitureSet.ID, "rei_group"),
                Component.literal("Necrolord"),
                NecrolordFurnitureSet.REGISTRAR
                        .getAll(Registries.ITEM)
                        .stream()
                        .map(ItemEntry::cast)
                        .map(EntryStacks::of)
                        .toList()
        );
    }
}
