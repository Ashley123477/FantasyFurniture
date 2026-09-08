package xyz.apex.minecraft.fantasyfurniture.common.recipe;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeInput;

// Preserves fixed Furniture Station slot indices.
public record FurnitureStationRecipeInput(ItemStack ingredientA, ItemStack ingredientB, ItemStack bindingAgent)
        implements RecipeInput
{
    public static final int SLOT_INGREDIENT_A = 0;
    public static final int SLOT_INGREDIENT_B = 1;
    public static final int SLOT_BINDING_AGENT = 2;
    public static final int SLOT_COUNT = 3;

    @Override
    public ItemStack getItem(int index)
    {
        return switch (index)
        {
            case SLOT_INGREDIENT_A -> ingredientA;
            case SLOT_INGREDIENT_B -> ingredientB;
            case SLOT_BINDING_AGENT -> bindingAgent;
            default -> throw new IllegalArgumentException("Furniture station recipe input has no slot " + index);
        };
    }

    @Override
    public int size()
    {
        return SLOT_COUNT;
    }

    @Override
    public boolean isEmpty()
    {
        return ingredientA.isEmpty() && ingredientB.isEmpty() && bindingAgent.isEmpty();
    }
}