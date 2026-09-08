package xyz.apex.minecraft.fantasyfurniture.necrolord.neoforge;

import org.jetbrains.annotations.ApiStatus;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.PhysicalSide;
import xyz.apex.minecraft.fantasyfurniture.internal.neoforge.lib.EventBuses;
import xyz.apex.minecraft.fantasyfurniture.necrolord.common.NecrolordFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.necrolord.common.NecrolordFurnitureSetClient;

@ApiStatus.Internal
public final class NecrolordFurnitureSetImpl implements NecrolordFurnitureSet
{
    @Override
    public void bootstrap()
    {
        NecrolordFurnitureSet.super.bootstrap();
        EventBuses.registerForJavaFML();
        PhysicalSide.CLIENT.runWhenOn(() -> NecrolordFurnitureSetClient.INSTANCE::bootstrap);
    }
}
