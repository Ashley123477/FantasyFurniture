package xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen;

import net.minecraft.data.DataProvider;

public interface ProviderLookup
{
    <P extends DataProvider> P lookup(ProviderType<P> providerType);
}
