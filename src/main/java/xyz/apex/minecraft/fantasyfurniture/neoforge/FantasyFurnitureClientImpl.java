package xyz.apex.minecraft.fantasyfurniture.neoforge;

import org.jetbrains.annotations.ApiStatus;
import xyz.apex.minecraft.fantasyfurniture.common.FantasyFurnitureClient;

@ApiStatus.Internal
public final class FantasyFurnitureClientImpl implements FantasyFurnitureClient
{
    @Override
    public void bootstrap()
    {
        xyz.apex.minecraft.fantasyfurniture.internal.neoforge.core.ModEvents.get(xyz.apex.minecraft.fantasyfurniture.common.FantasyFurniture.ID)
                .addListener(net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent.class, event -> {
                    event.registerSpriteSet(xyz.apex.minecraft.fantasyfurniture.common.FantasyFurniture.NECROLORD_FLAME.value(), net.minecraft.client.particle.FlameParticle.Provider::new);
                    event.registerSpriteSet(xyz.apex.minecraft.fantasyfurniture.common.FantasyFurniture.SMALL_NECROLORD_FLAME.value(), net.minecraft.client.particle.FlameParticle.SmallFlameProvider::new);
                    event.registerSpriteSet(xyz.apex.minecraft.fantasyfurniture.common.FantasyFurniture.SMALL_SOUL_FLAME.value(), net.minecraft.client.particle.FlameParticle.SmallFlameProvider::new);
                });

        // stops the game logging a warning for every furniture station recipe
        xyz.apex.minecraft.fantasyfurniture.internal.neoforge.core.ModEvents.get(xyz.apex.minecraft.fantasyfurniture.common.FantasyFurniture.ID)
                .addListener(net.neoforged.neoforge.client.event.RegisterRecipeBookCategoriesEvent.class, event ->
                        event.registerRecipeCategoryFinder(xyz.apex.minecraft.fantasyfurniture.common.FantasyFurniture.FURNITURE_STATION_RECIPE, recipe -> net.minecraft.client.RecipeBookCategories.UNKNOWN));
    }
}
