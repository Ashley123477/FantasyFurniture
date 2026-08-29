package xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import xyz.apex.minecraft.fantasyfurniture.internal.core.InternalCore;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public final class DataProvider implements net.minecraft.data.DataProvider, ProviderLookup
{
    private final ProviderType.ProviderContext context;
    private final Set<ProviderType<?>> generated = Sets.newHashSet();
    private final Set<ProviderType<?>> gathered = Sets.newHashSet();
    private final Map<ProviderType<?>, net.minecraft.data.DataProvider> providerMap = Maps.newHashMap();

    private DataProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> registries, String ownerId)
    {
        context = new ProviderType.ProviderContext(packOutput, registries, ownerId);
    }

    @SuppressWarnings("unchecked")
    @Override
    public <P extends net.minecraft.data.DataProvider> P lookup(ProviderType<P> providerType)
    {
        return (P) providerMap.computeIfAbsent(providerType, p -> p.create(context));
    }

    @Override
    public CompletableFuture<?> run(CachedOutput cache)
    {
        return CompletableFuture.allOf(ProviderType
                .providerTypes()
                .stream()
                .peek(this::gather)
                .map(providerType -> provide(providerType, cache))
                .toArray(CompletableFuture[]::new)
        );
    }

    private <P extends net.minecraft.data.DataProvider> void gather(ProviderType<P> providerType)
    {
        var ownerId = context.ownerId();

        if(!gathered.add(providerType) || !providerType.hasListeners(ownerId))
            return;

        providerType.parents().forEach(this::gather);
        InternalCore.LOGGER.debug("Gather Generators for Provider: '{}'", providerType.providerName());
        providerType.gather(ownerId, lookup(providerType), this);
    }

    private <P extends net.minecraft.data.DataProvider> CompletableFuture<?> provide(ProviderType<P> providerType, CachedOutput cache)
    {
        var ownerId = context.ownerId();

        // has this provider already generated or have no listeners
        if(!generated.add(providerType) || !providerType.hasListeners(ownerId))
            return CompletableFuture.completedFuture(null);

        // linked list to ensure all parents run first
        var futures = Lists.<CompletableFuture<?>>newLinkedList();
        providerType.parents().stream().map(parent -> provide(parent, cache)).forEach(futures::add);

        var provider = lookup(providerType);
        futures.addLast(provider.run(cache)); // run this provider last
        InternalCore.LOGGER.debug("Executing Provider: '{}'", providerType.providerName());
        return CompletableFuture.allOf(futures.toArray(CompletableFuture[]::new));
    }

    @Override
    public String getName()
    {
        return "DataProvider for %s".formatted(ProviderType
                .providerTypes()
                .stream()
                .filter(providerType -> providerType.hasListeners(context.ownerId()))
                .map(ProviderType::providerName)
                .map(ResourceLocation::toString)
                .collect(Collectors.joining(", ", "[", "]"))
        );
    }

    // must be called from DataGeneration entry points per mod
    public static void register(String ownerId, Consumer<BiFunction<PackOutput, CompletableFuture<HolderLookup.Provider>, net.minecraft.data.DataProvider>> providerRegistrar)
    {
        ProviderTypes.bootstrap();
        providerRegistrar.accept((packOutput, registries) -> new DataProvider(packOutput, registries, ownerId));
    }
}
