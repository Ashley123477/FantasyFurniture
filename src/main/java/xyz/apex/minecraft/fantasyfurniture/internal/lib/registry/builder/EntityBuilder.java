package xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.builder;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.flag.FeatureFlag;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.Heightmap;
import org.apache.commons.lang3.tuple.Triple;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;
import xyz.apex.minecraft.fantasyfurniture.internal.core.InternalCore;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.PhysicalSide;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.hook.EntityHooks;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.hook.RendererHooks;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.AbstractRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.RegistryProviderListener;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.entry.EntityEntry;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.factory.EntityFactory;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.ProviderTypes;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.loot.EntityLootProvider;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.loot.LootTableSubProvider;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.loot.LootTypes;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.tag.TagsProvider;

import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;

/**
 * EntityType Builder implementation.
 */
public final class EntityBuilder<O extends AbstractRegistrar<O>, T extends Entity, P> extends AbstractBuilder<O, P, EntityType<?>, EntityType<T>, EntityBuilder<O, T, P>, EntityEntry<T>> implements FeaturedBuilder<O, P, EntityType<?>, EntityType<T>, EntityBuilder<O, T, P>, EntityEntry<T>>
{
    private final EntityFactory<T> entityFactory;
    private final MobCategory category;
    private Function<EntityType.Builder<T>, EntityType.Builder<T>> propertiesModifier = Function.identity();
    @Nullable private Triple<SpawnPlacementType, Heightmap.Types, SpawnPredicate<T>> spawnPlacementData = null;
    @Nullable private Supplier<AttributeSupplier.Builder> attributes = null;
    @Nullable private Supplier<Supplier<EntityRendererProvider<T>>> renderer = null;

    @ApiStatus.Internal
    public EntityBuilder(O registrar, P parent, String registrationName, MobCategory category, EntityFactory<T> entityFactory)
    {
        super(registrar, parent, Registries.ENTITY_TYPE, registrationName);

        this.entityFactory = entityFactory;
        this.category = category;

        defaultLootTable();
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    @Override
    protected void onRegister(EntityType<T> entry)
    {
        if(attributes != null)
            EntityHooks.get().registerDefaultAttributes(() -> (EntityType<? extends LivingEntity>) entry, attributes);
        if(spawnPlacementData != null)
            EntityHooks.get().registerSpawnPlacement(() -> (EntityType) entry, spawnPlacementData.getLeft(), spawnPlacementData.getMiddle(), (SpawnPlacements.SpawnPredicate<? extends Mob>) spawnPlacementData.getRight());

        PhysicalSide.CLIENT.runWhenOn(() -> () -> {
            if(renderer != null)
                RendererHooks.get().registerEntityRenderer(() -> entry, renderer);
        });
    }

    /**
     * Registers spawn placement data and predicate for this Entity.
     */
    public EntityBuilder<O, T, P> spawnPlacement(SpawnPlacementType spawnPlacementType, Heightmap.Types heightMapType, SpawnPredicate<T> spawnPredicate)
    {
        spawnPlacementData = Triple.of(spawnPlacementType, heightMapType, spawnPredicate);
        return this;
    }

    /**
     * Sets the Attribute builder for this Entity.
     * <p>
     * <b>NOTE</b>: This assumes your Entity is a LivingEntity subtype.
     */
    public EntityBuilder<O, T, P> attributes(Supplier<AttributeSupplier.Builder> attributes)
    {
        this.attributes = attributes;
        return this;
    }

    /**
     * Returns new Item Builder constructing SpawnEgg Item bound to this Entity.
     * <p>
     * <b>NOTE</b>: This assumes your Entity is a Mob subtype.
     */
    @SuppressWarnings("unchecked")
    public ItemBuilder<O, SpawnEggItem, EntityBuilder<O, T, P>> spawnEgg(int backgroundColor, int highlightColor)
    {
        return registrar.item(this, "%s_spawn_egg".formatted(registrationName()), properties -> InternalCore.INSTANCE.createSpawnEgg(() -> (EntityType<? extends Mob>) getEntry(), backgroundColor, highlightColor, properties))
                        .model((provider, lookup, entry) -> provider.spawnEgg(entry.value()));
    }

    /**
     * Builds and registers default spawn egg item bound to this entity.
     * <p>
     * <b>NOTE</b>: This assumes your Entity is a Mob subtype.
     */
    public EntityBuilder<O, T, P> defaultSpawnEgg(int backgroundColor, int highlightColor)
    {
        return spawnEgg(backgroundColor, highlightColor).build();
    }

    /**
     * Registers a renderer for this entity.
     */
    public EntityBuilder<O, T, P> renderer(Supplier<Supplier<EntityRendererProvider<T>>> renderer)
    {
        this.renderer = renderer;
        return this;
    }

    /**
     * Adds a new property modifier, used to modify the Entity builder.
     */
    public EntityBuilder<O, T, P> properties(UnaryOperator<EntityType.Builder<T>> propertiesModifier)
    {
        this.propertiesModifier = this.propertiesModifier.andThen(propertiesModifier);
        return this;
    }

    /**
     * Sets the bounding box size for this Entity.
     */
    public EntityBuilder<O, T, P> sized(float width, float height)
    {
        return properties(properties -> properties.sized(width, height));
    }

    /**
     * Marks this Entity as not being summonable via Commands.
     */
    public EntityBuilder<O, T, P> noSummon()
    {
        return properties(EntityType.Builder::noSummon);
    }

    /**
     * Marks this Entity as not saving to disk.
     */
    public EntityBuilder<O, T, P> noSave()
    {
        return properties(EntityType.Builder::noSave);
    }

    /**
     * Marks this EntityType as being fire-immune.
     */
    public EntityBuilder<O, T, P> fireImmune()
    {
        return properties(EntityType.Builder::fireImmune);
    }

    /**
     * Marks this Entity as being immune to the given Blocks.
     */
    @SafeVarargs
    public final EntityBuilder<O, T, P> immuneTo(Supplier<Block>... blocks)
    {
        return properties(properties -> {
            var resolvedBlocks = Stream.of(blocks).map(Supplier::get).toArray(Block[]::new);
            return properties.immuneTo(resolvedBlocks);
        });
    }

    /**
     * Marks this Entity as being able to spawn far from Players.
     */
    public EntityBuilder<O, T, P> canSpawnFarFromPlayer()
    {
        return properties(EntityType.Builder::canSpawnFarFromPlayer);
    }

    /**
     * Sets the client tracking range for this Entity.
     */
    public EntityBuilder<O, T, P> clientTrackingRange(int clientTrackingRange)
    {
        return properties(properties -> properties.clientTrackingRange(clientTrackingRange));
    }

    /**
     * Sets the update interval for this Entity.
     */
    public EntityBuilder<O, T, P> updateInterval(int updateInterval)
    {
        return properties(properties -> properties.updateInterval(updateInterval));
    }

    @Override
    public EntityBuilder<O, T, P> requiredFeatures(FeatureFlag... requiredFeatures)
    {
        return properties(properties -> properties.requiredFeatures(requiredFeatures));
    }

    /**
     * Registers a set of Tags for this Entity.
     */
    @SafeVarargs
    public final EntityBuilder<O, T, P> tag(TagKey<EntityType<?>>... tags)
    {
        return tag((provider, lookup, entry) -> Stream.of(tags).map(provider::tag).forEach(tag -> tag.addElement(entry.value())));
    }

    /**
     * Sets the Tag generator for this Entity.
     */
    public EntityBuilder<O, T, P> tag(RegistryProviderListener<TagsProvider<EntityType<?>>, EntityType<T>, EntityEntry<T>> listener)
    {
        return setProvider(ProviderTypes.ENTITY_TYPE_TAGS, listener);
    }

    /**
     * Clears the currently registered Tag generator.
     */
    public EntityBuilder<O, T, P> noTags()
    {
        return clearProvider(ProviderTypes.ENTITY_TYPE_TAGS);
    }

    /**
     * Sets the LootTable generator for this Entity.
     */
    public EntityBuilder<O, T, P> lootTable(BiConsumer<EntityLootProvider, EntityEntry<T>> listener)
    {
        return setLootTableProvider(LootTypes.ENTITIES, listener);
    }

    /**
     * Sets the Default LootTable generator for this Entity.
     */
    public EntityBuilder<O, T, P> defaultLootTable()
    {
        return lootTable((provider, entry) -> provider.add(entry.value(), LootTableSubProvider.noDrop()));
    }

    /**
     * Clears the currently registered LootTable generator.
     */
    public EntityBuilder<O, T, P> clearLootTable()
    {
        return clearLootTableProvider(LootTypes.ENTITIES);
    }

    @Override
    protected EntityEntry<T> createRegistryEntry()
    {
        return new EntityEntry<>(registrar, registryKey);
    }

    @Override
    protected EntityType<T> createEntry()
    {
        return propertiesModifier.apply(EntityType.Builder.of(entityFactory, category)).build(registryName().toString());
    }

    @Override
    protected String getDescriptionId(EntityEntry<T> entry)
    {
        return entry.value().getDescriptionId();
    }

    @FunctionalInterface
    public interface SpawnPredicate<T extends Entity> extends SpawnPlacements.SpawnPredicate<T>
    {
        @Override
        boolean test(EntityType<T> entityType, ServerLevelAccessor level, MobSpawnType spawnType, BlockPos pos, RandomSource rng);
    }
}
