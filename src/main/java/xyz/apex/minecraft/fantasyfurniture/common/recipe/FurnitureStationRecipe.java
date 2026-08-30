package xyz.apex.minecraft.fantasyfurniture.common.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import xyz.apex.minecraft.fantasyfurniture.common.FantasyFurniture;

import java.util.Objects;

public final class FurnitureStationRecipe implements Recipe<FurnitureStationRecipeInput>
{
    private static final String JSON_GROUP = "group";
    private static final String JSON_INGREDIENT_A = "ingredient_a";
    private static final String JSON_INGREDIENT_B = "ingredient_b";
    private static final String JSON_RESULT = "result";
    private static final String JSON_ITEM = "item";
    private static final String JSON_COUNT = "count";

    public static final Codec<FurnitureStationRecipe> CODEC = RecordCodecBuilder.create(instance -> instance
            .group(
                    Codec.STRING.optionalFieldOf(JSON_GROUP, "").forGetter(FurnitureStationRecipe::getGroup),
                    Ingredient.CODEC_NONEMPTY.fieldOf(JSON_INGREDIENT_A).forGetter(recipe -> recipe.ingredientA),
                    Ingredient.CODEC_NONEMPTY.fieldOf(JSON_INGREDIENT_B).forGetter(recipe -> recipe.ingredientB),
                    BuiltInRegistries.ITEM.byNameCodec().fieldOf(JSON_RESULT).forGetter(recipe -> recipe.result.asItem()),
                    Codec.INT.fieldOf(JSON_COUNT).forGetter(recipe -> recipe.count)
            ).apply(instance, FurnitureStationRecipe::new)
    );
    public static final StreamCodec<RegistryFriendlyByteBuf, FurnitureStationRecipe> STREAM_CODEC = StreamCodec.of(FurnitureStationRecipe::toNetwork, FurnitureStationRecipe::fromNetwork);


    @Nullable private final String group;
    private final Ingredient ingredientA;
    private final Ingredient ingredientB;
    private final ItemLike result;
    private final int count;

    FurnitureStationRecipe(@Nullable String group, Ingredient ingredientA, Ingredient ingredientB, ItemLike result, int count)
    {
        this.group = group;
        this.ingredientA = ingredientA;
        this.ingredientB = ingredientB;
        this.result = result;
        this.count = count;
    }

    private boolean matches(FurnitureStationRecipeInput input)
    {
        // The input is the station's fixed three-position view (see FurnitureStationRecipeInput),
        // so these semantic slot indices are stable even when slots are empty.
        var inputA = input.getItem(FurnitureStationRecipeInput.SLOT_INGREDIENT_A);
        var inputB = input.getItem(FurnitureStationRecipeInput.SLOT_INGREDIENT_B);
        var bindingAgent = input.getItem(FurnitureStationRecipeInput.SLOT_BINDING_AGENT);

        return ingredientA.test(inputA) && ingredientB.test(inputB) && bindingAgent.is(FantasyFurniture.FURNITURE_STATION_BINDING_AGENT);
    }

    @Override
    public ItemStack getToastSymbol()
    {
        return FantasyFurniture.FURNITURE_STATION_BLOCK.asStack();
    }

    @Override
    public String getGroup()
    {
        return Objects.requireNonNullElse(group, "");
    }

    @Override
    public boolean isIncomplete()
    {
        return ingredientA.isEmpty() || ingredientB.isEmpty();
    }

    @Override
    public NonNullList<Ingredient> getIngredients()
    {
        var ingredients = NonNullList.<Ingredient>create();
        ingredients.add(ingredientA);
        ingredients.add(ingredientB);
        return ingredients;
    }

    @Override
    public boolean matches(FurnitureStationRecipeInput input, Level level)
    {
        return matches(input);
    }

    @Override
    public ItemStack assemble(FurnitureStationRecipeInput input, HolderLookup.Provider registryAccess)
    {
        return matches(input) ? getResultItem(registryAccess) : ItemStack.EMPTY;
    }

    @Override
    public boolean canCraftInDimensions(int width, int height)
    {
        // Not a crafting-grid recipe; dimension checks only apply to the vanilla crafting table.
        return true;
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider registryAccess)
    {
        var result = this.result.asItem().getDefaultInstance();
        result.setCount(count);
        return result;
    }

    @Override
    public RecipeSerializer<?> getSerializer()
    {
        return FantasyFurniture.FURNITURE_STATION_RECIPE.value();
    }

    @Override
    public RecipeType<?> getType()
    {
        return FantasyFurniture.FURNITURE_STATION_RECIPE;
    }

    public static FurnitureStationRecipeBuilder builder(RecipeCategory category, Ingredient ingredientA, Ingredient ingredientB, ItemLike result, int count)
    {
        return new FurnitureStationRecipeBuilder(category, ingredientA, ingredientB, result, count);
    }

    public static FurnitureStationRecipeBuilder builder(RecipeCategory category, Ingredient ingredientA, Ingredient ingredientB, ItemLike result)
    {
        return builder(category, ingredientA, ingredientB, result, 1);
    }

    public static FurnitureStationRecipe fromNetwork(RegistryFriendlyByteBuf buffer)
    {
        var group = buffer.readBoolean() ? buffer.readUtf() : null;
        var ingredientA = Ingredient.CONTENTS_STREAM_CODEC.decode(buffer);
        var ingredientB = Ingredient.CONTENTS_STREAM_CODEC.decode(buffer);
        var result = BuiltInRegistries.ITEM.get(buffer.readResourceLocation());
        var count = buffer.readBoolean() ? buffer.readVarInt() : 1;

        return new FurnitureStationRecipe(group, ingredientA, ingredientB, result, count);
    }

    public static void toNetwork(RegistryFriendlyByteBuf buffer, FurnitureStationRecipe recipe)
    {
        buffer.writeBoolean(recipe.group != null);

        if(recipe.group != null)
            buffer.writeUtf(recipe.group);

        Ingredient.CONTENTS_STREAM_CODEC.encode(buffer, recipe.ingredientA);
        Ingredient.CONTENTS_STREAM_CODEC.encode(buffer, recipe.ingredientB);
        buffer.writeResourceLocation(BuiltInRegistries.ITEM.getKey(recipe.result.asItem()));

        buffer.writeBoolean(recipe.count > 1);

        if(recipe.count > 1)
            buffer.writeVarInt(recipe.count);
    }
}
