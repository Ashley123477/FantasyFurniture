package xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.tag;

import com.google.common.base.Suppliers;
import com.google.common.collect.Maps;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagEntry;
import net.minecraft.tags.TagFile;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.entity.animal.CatVariant;
import net.minecraft.world.entity.decoration.PaintingVariant;
import net.minecraft.world.item.Instrument;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BannerPattern;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.levelgen.flat.FlatLevelGeneratorPreset;
import net.minecraft.world.level.levelgen.presets.WorldPreset;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.material.Fluid;
import org.jetbrains.annotations.Nullable;
import xyz.apex.minecraft.fantasyfurniture.internal.core.InternalCore;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.ProviderType;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public final class TagsProvider<T> implements DataProvider
{
    public static final ProviderType<TagsProvider<Block>> BLOCK = register(ResourceLocation.fromNamespaceAndPath(InternalCore.ID, "tags/block"), Registries.BLOCK, block -> block.builtInRegistryHolder().key());
    public static final ProviderType<TagsProvider<Fluid>> FLUID = register(ResourceLocation.fromNamespaceAndPath(InternalCore.ID, "tags/fluid"), Registries.FLUID, fluid -> fluid.builtInRegistryHolder().key(), BLOCK);
    public static final ProviderType<TagsProvider<Item>> ITEM = register(ResourceLocation.fromNamespaceAndPath(InternalCore.ID, "tags/item"), Registries.ITEM, item -> item.builtInRegistryHolder().key(), BLOCK);
    public static final ProviderType<TagsProvider<Enchantment>> ENCHANTMENT = register(ResourceLocation.fromNamespaceAndPath(InternalCore.ID, "tags/enchantment"), Registries.ENCHANTMENT, ITEM);
    public static final ProviderType<TagsProvider<EntityType<?>>> ENTITY_TYPE = register(ResourceLocation.fromNamespaceAndPath(InternalCore.ID, "tags/entity_type"), Registries.ENTITY_TYPE, entityType -> entityType.builtInRegistryHolder().key(), ITEM);
    public static final ProviderType<TagsProvider<BlockEntityType<?>>> BLOCK_ENTITY_TYPE = register(ResourceLocation.fromNamespaceAndPath(InternalCore.ID, "tags/block_entity_type"), Registries.BLOCK_ENTITY_TYPE, BLOCK);
    public static final ProviderType<TagsProvider<PaintingVariant>> PAINTING_VARIANT = register(ResourceLocation.fromNamespaceAndPath(InternalCore.ID, "tags/painting_variant"), Registries.PAINTING_VARIANT);
    public static final ProviderType<TagsProvider<PoiType>> POINT_OF_INTEREST_TYPE = register(ResourceLocation.fromNamespaceAndPath(InternalCore.ID, "tags/point_of_interest_type"), Registries.POINT_OF_INTEREST_TYPE, BLOCK);
    public static final ProviderType<TagsProvider<Biome>> BIOME = register(ResourceLocation.fromNamespaceAndPath(InternalCore.ID, "tags/biome"), Registries.BIOME);
    public static final ProviderType<TagsProvider<BannerPattern>> BANNER_PATTERN = register(ResourceLocation.fromNamespaceAndPath(InternalCore.ID, "tags/banner_pattern"), Registries.BANNER_PATTERN);
    public static final ProviderType<TagsProvider<CatVariant>> CAT_VARIANT = register(ResourceLocation.fromNamespaceAndPath(InternalCore.ID, "tags/cat_variant"), Registries.CAT_VARIANT);
    public static final ProviderType<TagsProvider<DamageType>> DAMAGE_TYPE = register(ResourceLocation.fromNamespaceAndPath(InternalCore.ID, "tags/damage_type"), Registries.DAMAGE_TYPE);
    public static final ProviderType<TagsProvider<FlatLevelGeneratorPreset>> FLAT_LEVEL_GENERATOR_PRESET = register(ResourceLocation.fromNamespaceAndPath(InternalCore.ID, "tags/flat_level_generator_preset"), Registries.FLAT_LEVEL_GENERATOR_PRESET);
    public static final ProviderType<TagsProvider<Instrument>> INSTRUMENT = register(ResourceLocation.fromNamespaceAndPath(InternalCore.ID, "tags/instrument"), Registries.INSTRUMENT);
    public static final ProviderType<TagsProvider<Structure>> STRUCTURE = register(ResourceLocation.fromNamespaceAndPath(InternalCore.ID, "tags/structure"), Registries.STRUCTURE);
    public static final ProviderType<TagsProvider<WorldPreset>> WORLD_PRESET = register(ResourceLocation.fromNamespaceAndPath(InternalCore.ID, "tags/world_preset"), Registries.WORLD_PRESET);

    private final ProviderType.ProviderContext context;
    private final ResourceKey<? extends Registry<T>> registryType;
    private final Map<ResourceLocation, TagBuilder<T>> builders = Maps.newLinkedHashMap();
    @Nullable private final Function<T, ResourceKey<T>> intrinsicKeyExtractor;
    private final Supplier<Registry<T>> registry;

    @SuppressWarnings({"unchecked", "rawtypes"})
    private TagsProvider(ProviderType.ProviderContext context, ResourceKey<? extends Registry<T>> registryType, @Nullable Function<T, ResourceKey<T>> intrinsicKeyExtractor)
    {
        this.context = context;
        this.registryType = registryType;
        this.intrinsicKeyExtractor = intrinsicKeyExtractor;

        registry = Suppliers.memoize(() -> BuiltInRegistries.REGISTRY.getOrThrow((ResourceKey) registryType));
    }

    public TagBuilder<T> tag(TagKey<T> tag)
    {
        return builders.computeIfAbsent(tag.location(), tagName -> new TagBuilder<>(tagName, this::getKey));
    }

    public ResourceKey<T> getKey(T element)
    {
        if(intrinsicKeyExtractor != null)
            return intrinsicKeyExtractor.apply(element);

        return registry.get().getResourceKey(element).orElseThrow();
    }

    @Override
    public CompletableFuture<?> run(CachedOutput cache)
    {
        var pathProvider = context.packOutput().createRegistryTagsPathProvider(registryType);

        return context.registries()
                      .thenApply(registries -> CompletableFuture.allOf(
                              builders.values().stream().map(builder -> generate(cache, pathProvider, registries, builder)).toArray(CompletableFuture[]::new)
                      ));
    }

    private CompletableFuture<?> generate(CachedOutput cache, PackOutput.PathProvider pathProvider, HolderLookup.Provider registries, TagBuilder<T> builder)
    {
        var registryLookup = registries.lookupOrThrow(registryType);
        var entries = builder.entries();
        var missingTags = entries.stream().filter(Predicate.not(t -> t.verifyIfPresent(
                registryName -> registryLookup.get(ResourceKey.create(registryType, registryName)).isPresent(),
                builders::containsKey
        ))).toList();

        if(!missingTags.isEmpty())
        {
            var missingTagNames = missingTags.stream().map(TagEntry::toString).collect(Collectors.joining(","));
            throw new IllegalArgumentException("Couldn't define tag %s as it is missing the following references: %s".formatted(builder.tagName(), missingTagNames));
        }

        var tagFile = new TagFile(entries, builder.isReplace(), List.of());

        return DataProvider.saveStable(
                cache,
                registries,
                TagFile.CODEC,
                tagFile,
                pathProvider.json(builder.tagName())
        );
    }

    @Override
    public String getName()
    {
        return "Tags for %s".formatted(registryType.location());
    }

    public static <T> ProviderType<TagsProvider<T>> register(ResourceLocation providerName, ResourceKey<? extends Registry<T>> registryType, Function<T, ResourceKey<T>> intrinsicKeyExtractor, ProviderType<?>... parents)
    {
        return ProviderType.register(providerName, context -> new TagsProvider<>(context, registryType, intrinsicKeyExtractor), parents);
    }

    public static <T> ProviderType<TagsProvider<T>> register(ResourceLocation providerName, ResourceKey<? extends Registry<T>> registryType, ProviderType<?>... parents)
    {
        return ProviderType.register(providerName, context -> new TagsProvider<>(context, registryType, null), parents);
    }
}
