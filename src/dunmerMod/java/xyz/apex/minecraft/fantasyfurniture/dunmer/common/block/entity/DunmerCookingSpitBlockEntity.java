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