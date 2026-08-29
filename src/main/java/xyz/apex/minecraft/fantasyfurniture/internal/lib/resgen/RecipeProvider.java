package xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.critereon.*;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.neoforge.common.conditions.ICondition;
import net.neoforged.neoforge.common.conditions.WithConditions;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import xyz.apex.minecraft.fantasyfurniture.internal.core.InternalCore;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

public final class RecipeProvider implements DataProvider, RecipeOutput
{
    public static final ProviderType<RecipeProvider> PROVIDER_TYPE = ProviderType.register(ResourceLocation.fromNamespaceAndPath(InternalCore.ID, "recipes"), RecipeProvider::new);

    private final ProviderType.ProviderContext context;
    private final List<Entry> entries = Lists.newArrayList();

    private RecipeProvider(ProviderType.ProviderContext context)
    {
        this.context = context;
    }

    public Criterion<EnterBlockTrigger.TriggerInstance> insideOf(Block block, StatePropertiesPredicate statePropertiesPredicate)
    {
        return CriteriaTriggers.ENTER_BLOCK.createCriterion(new EnterBlockTrigger.TriggerInstance(
                Optional.empty(),
                Optional.of(BuiltInRegistries.BLOCK.wrapAsHolder(block)),
                Optional.of(statePropertiesPredicate)
        ));
    }

    public Criterion<EnterBlockTrigger.TriggerInstance> insideOf(Block block)
    {
        return EnterBlockTrigger.TriggerInstance.entersBlock(block);
    }

    public Criterion<InventoryChangeTrigger.TriggerInstance> inventoryTrigger(ItemPredicate.Builder... builders)
    {
        return inventoryTrigger(Stream.of(builders).map(ItemPredicate.Builder::build).toArray(ItemPredicate[]::new));
    }

    public Criterion<InventoryChangeTrigger.TriggerInstance> inventoryTrigger(ItemPredicate... predicates)
    {
        return CriteriaTriggers.INVENTORY_CHANGED.createCriterion(new InventoryChangeTrigger.TriggerInstance(
                Optional.empty(),
                InventoryChangeTrigger.TriggerInstance.Slots.ANY,
                List.of(predicates)
        ));
    }

    public Criterion<InventoryChangeTrigger.TriggerInstance> has(MinMaxBounds.Ints count, ItemLike item)
    {
        return inventoryTrigger(ItemPredicate.Builder.item().of(item).withCount(count));
    }

    public Criterion<InventoryChangeTrigger.TriggerInstance> has(ItemLike item)
    {
        return inventoryTrigger(ItemPredicate.Builder.item().of(item));
    }

    public Criterion<InventoryChangeTrigger.TriggerInstance> has(TagKey<Item> tag)
    {
        return inventoryTrigger(ItemPredicate.Builder.item().of(tag));
    }

    @Override
    public void accept(ResourceLocation recipeId, Recipe<?> recipe, AdvancementHolder advancement, ICondition... conditions)
    {
        entries.add(new Entry(recipeId, recipe, advancement, conditions));
    }

    @Override
    public Advancement.Builder advancement()
    {
        return Advancement.Builder.recipeAdvancement().parent(RecipeBuilder.ROOT_RECIPE_ADVANCEMENT);
    }

    @Override
    public CompletableFuture<?> run(CachedOutput cache)
    {
        return context.registries().thenCompose(registries ->
        {
            var futures = new ArrayList<CompletableFuture<?>>();
            var set = Sets.<ResourceLocation>newHashSet();

            var packOutput = context.packOutput();
            var recipePaths = packOutput.createPathProvider(PackOutput.Target.DATA_PACK, "recipes");
            var advancementPaths = packOutput.createPathProvider(PackOutput.Target.DATA_PACK, "advancements");

            for(var entry : entries)
            {
                if(!set.add(entry.id()))
                    throw new IllegalStateException("Duplicate recipe: %s".formatted(entry.id()));

                futures.add(DataProvider.saveStable(cache, registries, Recipe.CONDITIONAL_CODEC,
                        Optional.of(new WithConditions<>(entry.recipe(), entry.conditions())),
                        recipePaths.json(entry.id())));

                if(entry.advancement() != null)
                    futures.add(DataProvider.saveStable(cache, registries, Advancement.CONDITIONAL_CODEC,
                            Optional.of(new WithConditions<>(entry.advancement().value(), entry.conditions())),
                            advancementPaths.json(entry.advancement().id())));
            }

            return CompletableFuture.allOf(futures.toArray(CompletableFuture[]::new));
        });
    }

    @Override
    public String getName()
    {
        return "Recipes";
    }

    record Entry(ResourceLocation id, Recipe<?> recipe, AdvancementHolder advancement, ICondition[] conditions) { }
}
