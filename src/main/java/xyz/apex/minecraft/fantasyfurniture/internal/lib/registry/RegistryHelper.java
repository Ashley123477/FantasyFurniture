package xyz.apex.minecraft.fantasyfurniture.internal.lib.registry;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;

import java.util.function.Supplier;

/**
 * Helper interface used to register entries to backing platform registries.
 */
@FunctionalInterface
public interface RegistryHelper
{
    /**
     * Registers new entry with given name for the provided registry type.
     */
    <T, R extends T> void register(ResourceKey<? extends Registry<T>> registryType, ResourceLocation registryName, Supplier<R> entryFactory);
}
