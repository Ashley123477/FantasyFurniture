package xyz.apex.minecraft.fantasyfurniture.dunmer.common.block.entity;

import net.minecraft.client.gui.screens.recipebook.SmokingRecipeBookComponent;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.RecipeBookType;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.entity.BaseBlockEntityComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.entity.BlockEntityComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.common.block.entity.FurnaceBlockEntity;
import xyz.apex.minecraft.fantasyfurniture.common.block.entity.component.FurnaceBlockEntityComponent;

/**
 * Dunmer cooking spit block entity: a smoking furnace, ported from the legacy
 * {@code OvenBlockEntity}. The legacy spit used the smoking recipe type and the
 * smoker GUI; unlike the Bone oven it used standard fuel burn times, so no
 * burn-duration modifier is applied. Recipes and experience are awarded on
 * removal by the shared furnace block entity component.
 */
public class DunmerCookingSpitBlockEntity extends FurnaceBlockEntity
{
    public DunmerCookingSpitBlockEntity(BlockEntityType<? extends BaseBlockEntityComponentHolder> blockEntityType, BlockPos pos, BlockState blockState)
    {
        super(blockEntityType, pos, blockState);
    }

    @Override
    protected void registerComponents(BlockEntityComponentRegistrar registrar)
    {
        super.registerComponents(registrar);

        registrar.register(FurnaceBlockEntityComponent.COMPONENT_TYPE, component -> component
                .withRecipeType(RecipeType.SMOKING, RecipeBookType.SMOKER)
                .withMenuProperties(
                        ResourceLocation.parse("textures/gui/container/smoker.png"),
                        ResourceLocation.parse("container/smoker/lit_progress"),
                        ResourceLocation.parse("container/smoker/burn_progress"),
                        () -> SmokingRecipeBookComponent::new
                )
        );
    }
}