package xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.loot;

import com.mojang.serialization.Lifecycle;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraft.Util;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.MappedRegistry;
import net.minecraft.core.RegistrationInfo;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.RandomSequence;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.RandomSupport;
import net.minecraft.world.level.storage.loot.*;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSet;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import org.jetbrains.annotations.Nullable;
import xyz.apex.minecraft.fantasyfurniture.internal.core.InternalCore;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.ProviderType;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public final class LootTableProvider extends net.minecraft.data.loot.LootTableProvider
{
    public static final ProviderType<LootTableProvider> PROVIDER_TYPE = ProviderType.register(ResourceLocation.fromNamespaceAndPath(InternalCore.ID, "loot_table"), LootTableProvider::new);
    private static final Map<ResourceLocation, LootType<?>> LOOT_TYPES = Maps.newConcurrentMap();

    private static final Set<Item> VANILLA_EXPLOSION_RESISTANT = Stream.of(
            Blocks.DRAGON_EGG, Blocks.BEACON, Blocks.CONDUIT, Blocks.SKELETON_SKULL, Blocks.WITHER_SKELETON_SKULL,
            Blocks.PLAYER_HEAD, Blocks.ZOMBIE_HEAD, Blocks.CREEPER_HEAD, Blocks.DRAGON_HEAD, Blocks.PIGLIN_HEAD,
            Blocks.SHULKER_BOX, Blocks.BLACK_SHULKER_BOX, Blocks.BLUE_SHULKER_BOX, Blocks.BROWN_SHULKER_BOX, Blocks.CYAN_SHULKER_BOX,
            Blocks.GRAY_SHULKER_BOX, Blocks.GREEN_SHULKER_BOX, Blocks.LIGHT_BLUE_SHULKER_BOX, Blocks.LIGHT_GRAY_SHULKER_BOX, Blocks.LIME_SHULKER_BOX,
            Blocks.MAGENTA_SHULKER_BOX, Blocks.ORANGE_SHULKER_BOX, Blocks.PINK_SHULKER_BOX, Blocks.PURPLE_SHULKER_BOX, Blocks.RED_SHULKER_BOX,
            Blocks.WHITE_SHULKER_BOX, Blocks.YELLOW_SHULKER_BOX
    ).map(ItemLike::asItem).collect(Collectors.toUnmodifiableSet());

    private final ProviderType.ProviderContext context;
    private final Set<Item> explosionResistant = Sets.newHashSet();
    private final Map<LootType<?>, LootTableSubProvider> subProviders = Maps.newHashMap();

    private LootTableProvider(ProviderType.ProviderContext context)
    {
        super(context.packOutput(), Set.of(), List.of(), context.registries());

        this.context = context;
    }

    public LootTableProvider withExplosionResistant(ItemLike item)
    {
        explosionResistant.add(item.asItem());
        return this;
    }

    public boolean isExplosionResistant(ItemLike item)
    {
        var test = item.asItem();
        return VANILLA_EXPLOSION_RESISTANT.contains(test) || explosionResistant.contains(test);
    }

    @SuppressWarnings("unchecked")
    public <T extends LootTableSubProvider> T subProvider(LootType<T> lootType)
    {
        return (T) subProviders.computeIfAbsent(lootType, type -> type.createSubProvider(this));
    }

    @Override
    public CompletableFuture<?> run(CachedOutput cache)
    {
        return context.registries().thenCompose(registries -> run(cache, registries));
    }

    private CompletableFuture<?> run(CachedOutput cache, HolderLookup.Provider registries)
    {
        var lootTables = Maps.<ResourceKey<LootTable>, LootTable>newHashMap();
        var lootTableSeeds = new Object2ObjectOpenHashMap<RandomSupport.Seed128bit, ResourceLocation>();
        var ownerId = context.ownerId();

        subProviders.forEach((lootType, subProvider) -> {
            var paramSet = lootType.paramSet();

            subProvider.generate(ownerId, (lootTableId, lootTable) -> {
                var existing = lootTableSeeds.put(RandomSequence.seedForKey(lootTableId), lootTableId);

                if(existing != null)
                    Util.logAndPauseIfInIde("Loot table random sequence seed collision on %s and %s".formatted(existing, lootTableId));

                var finalizedLootTable = lootTable
                        .setRandomSequence(lootTableId)
                        .setParamSet(paramSet)
                        .build();

                var key = ResourceKey.create(Registries.LOOT_TABLE, lootTableId);

                if(lootTables.put(key, finalizedLootTable) != null)
                    throw new IllegalStateException("Duplicate loot table %s".formatted(lootTableId));
            });
        });

        // validate all generated loot tables against each other
        var writableRegistry = new MappedRegistry<>(Registries.LOOT_TABLE, Lifecycle.experimental());
        lootTables.forEach((key, table) -> writableRegistry.register(key, table, RegistrationInfo.BUILT_IN));
        var frozenRegistry = writableRegistry.freeze();

        var collector = new ProblemReporter.Collector();
        var frozenAccess = new RegistryAccess.ImmutableRegistryAccess(List.of(frozenRegistry)).freeze();
        var validationContext = new ValidationContext(collector, LootContextParamSets.ALL_PARAMS, frozenAccess.asGetterLookup());

        frozenRegistry.holders().forEach(holder -> holder.value().validate(validationContext));

        var problems = collector.get();

        if(!problems.isEmpty())
        {
            problems.forEach((key, value) -> InternalCore.LOGGER.warn("Found validation problem in {}: {}", key, value));
            throw new IllegalStateException("Failed to validate loot tables, see logs");
        }

        var pathProvider = context.packOutput().createPathProvider(PackOutput.Target.DATA_PACK, "loot_table");

        return CompletableFuture.allOf(lootTables.entrySet().stream().map(entry -> DataProvider.saveStable(
                cache,
                registries,
                LootTable.DIRECT_CODEC,
                entry.getValue(),
                pathProvider.json(entry.getKey().location())
        )).toArray(CompletableFuture[]::new));
    }

    public static <T extends LootTableSubProvider> LootType<T> registerLootType(LootContextParamSet paramSet, Function<LootTableProvider, T> subProviderFactory)
    {
        var lootTypeId = LootContextParamSets.REGISTRY.inverse().get(paramSet);
        var lootType = new LootTypeImpl<>(paramSet, lootTypeId, subProviderFactory);

        if(LOOT_TYPES.put(lootTypeId, lootType) != null)
            throw new IllegalStateException("Duplicate LootType registration: %s".formatted(lootTypeId));

        return lootType;
    }

    static final class LootTypeImpl<T extends LootTableSubProvider> implements LootType<T>
    {
        private final LootContextParamSet paramSet;
        private final ResourceLocation lootTypeName;
        private final Function<LootTableProvider, T> subProviderFactory;

        private LootTypeImpl(LootContextParamSet paramSet, ResourceLocation lootTypeName, Function<LootTableProvider, T> subProviderFactory)
        {
            this.paramSet = paramSet;
            this.lootTypeName = lootTypeName;
            this.subProviderFactory = subProviderFactory;
        }

        @Override
        public ResourceLocation lootTypeName()
        {
            return lootTypeName;
        }

        @Override
        public LootContextParamSet paramSet()
        {
            return paramSet;
        }

        @Override
        public T createSubProvider(LootTableProvider provider)
        {
            return subProviderFactory.apply(provider);
        }

        @Override
        public boolean equals(Object obj)
        {
            if(this == obj)
                return true;
            if(!(obj instanceof LootType<?> other))
                return false;
            return paramSet == other.paramSet();
        }

        @Override
        public int hashCode()
        {
            return lootTypeName().hashCode();
        }

        @Override
        public String toString()
        {
            return "LootType{%s}".formatted(lootTypeName());
        }
    }
}
