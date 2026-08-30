package xyz.apex.minecraft.fantasyfurniture.common.recipe;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeInput;

/**
 * Fixed three-position recipe input for the Furniture Station.
 * <p>
 * The station is a custom recipe station, not a crafting grid, so it must not use
 * {@link net.minecraft.world.item.crafting.CraftingInput}, which crops the bounding
 * box of the non-empty cells and re-indexes its top-left corner to 0. That repositioning
 * destroys slot identity: with only one slot populated the input collapses to size 1 and
 * {@code getItem} on the higher (semantic) positions throws, and a physical item can be
 * observed at the wrong semantic position.
 * <p>
 * This input instead presents a stable, position-preserving view of the three semantic
 * station slots, keeping empty slots as {@link ItemStack#EMPTY}:
 * <pre>
 *   0 = ingredient A
 *   1 = ingredient B
 *   2 = binding agent
 * </pre>
 * Any partial fill therefore still exposes all three positions, so recipe matching sees a
 * physical item in its true semantic slot and safely yields no matches instead of throwing.
 */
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