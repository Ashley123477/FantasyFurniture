package xyz.apex.minecraft.fantasyfurniture.venthyr.neoforge;

import org.jetbrains.annotations.ApiStatus;
import xyz.apex.minecraft.fantasyfurniture.venthyr.common.VenthyrFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.venthyr.common.VenthyrFurnitureSetClient;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.PhysicalSide;
import xyz.apex.minecraft.fantasyfurniture.internal.neoforge.lib.EventBuses;

@ApiStatus.Internal
public final class VenthyrFurnitureSetImpl implements VenthyrFurnitureSet
{
    @Override
    public void bootstrap()
    {
        VenthyrFurnitureSet.super.bootstrap();
        EventBuses.registerForJavaFML();
        PhysicalSide.CLIENT.runWhenOn(() -> VenthyrFurnitureSetClient.INSTANCE::bootstrap);
    }
}