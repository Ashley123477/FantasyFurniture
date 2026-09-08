package xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.builder;

import net.minecraft.core.Registry;
import net.minecraft.data.DataProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.ApiStatus;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.AbstractRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.RegistryProviderListener;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.entry.RegistryEntry;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.ProviderType;

import java.util.function.Consumer;
import java.util.function.Supplier;

/**
 * Base interface for all Builders.
 */
public interface Builder<O extends AbstractRegistrar<O>, P, T, R extends T, B extends Builder<O, P, T, R, B, E>, E extends RegistryEntry<R>> extends Supplier<E>
{
    @ApiStatus.NonExtendable
    O registrar();

    @ApiStatus.NonExtendable
    P parent();

    @ApiStatus.NonExtendable
    ResourceKey<? extends Registry<T>> registryType();

    /**
     * Registration key for the finalized entry.
     */
    @ApiStatus.NonExtendable
    ResourceKey<R> registryKey();

    /**
     * Registry name for the finalized entry.
     */
    @ApiStatus.NonExtendable
    ResourceLocation registryName();

    /**
     * Registration name for the finalized entry.
     */
    @ApiStatus.NonExtendable
    String registrationName();

    /**
     * Owning mod id.
     */
    @ApiStatus.NonExtendable
    String ownerId();

    /**
     * @return Registry entry built by this builder. Prefer using {@link #asSupplier()}.
     */
    @ApiStatus.NonExtendable
    @Override
    E get();

    @ApiStatus.NonExtendable
    R getEntry();

    @ApiStatus.NonExtendable
    Supplier<R> asSupplier();

    /**
     * Complete the current entry, and return the {@link RegistryEntry} that will supply the built entry once it is available.
     */
    @ApiStatus.NonExtendable
    E register();

    /**
     * Complete the current entry, and return the {@linkplain #parent() parent object}.
     */
    @ApiStatus.NonExtendable
    P build();

    /**
     * Adds a listener to be invoked when this entry is registered.
     */
    @ApiStatus.NonExtendable
    B onRegister(Consumer<R> listener);

    /**
     * Adds a listener to be invoked when this entry is registered, but only after some other Registry has been registered as well.
     */
    @ApiStatus.NonExtendable
    <OR> B onRegisterAfter(ResourceKey<? extends Registry<OR>> dependencyType, Consumer<R> listener);

    @ApiStatus.NonExtendable
    B with(Consumer<B> consumer);

    /**
     * Registers listener to be invoked during resource generation for given provider.
     * <p>
     * This will wipe out all previously registered listeners.
     */
    @ApiStatus.NonExtendable
    <D extends DataProvider> B setProvider(ProviderType<D> providerType, RegistryProviderListener<D, R, E> listener);

    /**
     * Clears all previously registered listeners for given provider.
     */
    @ApiStatus.NonExtendable
    <D extends DataProvider> B clearProvider(ProviderType<D> providerType);

    @ApiStatus.NonExtendable
    B self();
}
