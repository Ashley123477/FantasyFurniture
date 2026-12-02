package xyz.apex.minecraft.fantasyfurniture.neoforge;

import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;
import net.minecraft.world.entity.ai.village.poi.PoiTypes;
import net.neoforged.neoforge.common.world.poi.ExtendPoiTypesEvent;
import xyz.apex.minecraft.fantasyfurniture.internal.core.InternalCore;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.PhysicalSide;
import xyz.apex.minecraft.fantasyfurniture.internal.neoforge.lib.EventBuses;
import xyz.apex.minecraft.fantasyfurniture.common.FantasyFurniture;
import xyz.apex.minecraft.fantasyfurniture.common.FantasyFurnitureClient;
import xyz.apex.minecraft.fantasyfurniture.common.FurnitureSets;

import java.util.function.BiFunction;

@ApiStatus.Internal
public final class FantasyFurnitureImpl implements FantasyFurniture
{
    @Override
    public void bootstrap()
    {
        FantasyFurniture.super.bootstrap();
        EventBuses.registerForJavaFML();
        PhysicalSide.CLIENT.runWhenOn(() -> FantasyFurnitureClient.INSTANCE::bootstrap);

        // The HOME poi event fires once after the registry phase; the listener drains the pending bed blocks
        // exactly once (later dispatches from other mod containers in this jar find an empty list).
        EventBuses.addListener(InternalCore.ID, modBus -> modBus.addListener(ExtendPoiTypesEvent.class, event -> {
            var states = FurnitureSets.takeHomePoiBlockStates();
            if(!states.isEmpty())
                event.addStatesToPoi(PoiTypes.HOME, states);
        }));

        // our beds' FACING is reversed relative to vanilla, which breaks the vanilla sleep range/obstruction checks
        net.neoforged.neoforge.common.NeoForge.EVENT_BUS.addListener(net.neoforged.neoforge.event.entity.player.CanPlayerSleepEvent.class, event -> {
            // leave it alone if another mod already changed the outcome
            if(event.getProblem() == event.getVanillaProblem())
                event.setProblem(xyz.apex.minecraft.fantasyfurniture.common.block.component.BedComponent.checkCanSleep(event.getEntity(), event.getPos(), event.getState(), event.getVanillaProblem()));
        });
    }

    @Override
    public boolean canBurn(SingleRecipeInput input, RegistryAccess registryAccess, @Nullable RecipeHolder<?> recipe, NonNullList<ItemStack> items, int amount)
    {
        if(!items.get(AbstractFurnaceBlockEntity.SLOT_INPUT).isEmpty() && recipe != null)
        {
            var result = ((RecipeHolder<Recipe<SingleRecipeInput>>) recipe).value().assemble(input, registryAccess);

            if(result.isEmpty())
                return false;
            else
            {
                var stack = items.get(AbstractFurnaceBlockEntity.SLOT_RESULT);

                if(stack.isEmpty())
                    return true;
                else if(!ItemStack.isSameItem(stack, result))
                    return false;
                else if(stack.getCount() + result.getCount() <= amount && stack.getCount() + result.getCount() <= stack.getMaxStackSize())
                    return true;
                else
                    return stack.getCount() + result.getCount() <= result.getMaxStackSize();
            }
        }
        else
            return false;
    }

    @Override
    public boolean burn(SingleRecipeInput input, RegistryAccess registryAccess, @Nullable RecipeHolder<?> recipe, NonNullList<ItemStack> items, int amount)
    {
        if(recipe != null && canBurn(input, registryAccess, recipe, items, amount))
        {
            var result = ((RecipeHolder<Recipe<SingleRecipeInput>>) recipe).value().assemble(input, registryAccess);
            var current = items.get(AbstractFurnaceBlockEntity.SLOT_RESULT);
            var inputStack = items.get(AbstractFurnaceBlockEntity.SLOT_INPUT);

            if(current.isEmpty())
                items.set(AbstractFurnaceBlockEntity.SLOT_RESULT, result.copy());
            else if(current.is(result.getItem()))
                current.grow(result.getCount());

            if(inputStack.is(Blocks.WET_SPONGE.asItem()) && !items.get(AbstractFurnaceBlockEntity.SLOT_FUEL).isEmpty() && items.get(AbstractFurnaceBlockEntity.SLOT_FUEL).is(Items.BUCKET))
                items.set(AbstractFurnaceBlockEntity.SLOT_FUEL, new ItemStack(Items.WATER_BUCKET));

            inputStack.shrink(1);
            return true;
        }
        else
            return false;
    }
}
