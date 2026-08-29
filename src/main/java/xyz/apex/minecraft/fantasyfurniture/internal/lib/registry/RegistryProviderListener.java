package xyz.apex.minecraft.fantasyfurniture.internal.lib.registry;

import net.minecraft.data.DataProvider;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.entry.RegistryEntry;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.ProviderLookup;

@FunctionalInterface
public interface RegistryProviderListener<P extends DataProvider, T, E extends RegistryEntry<T>>
{
    void accept(P provider, ProviderLookup lookup, E entry);
}
