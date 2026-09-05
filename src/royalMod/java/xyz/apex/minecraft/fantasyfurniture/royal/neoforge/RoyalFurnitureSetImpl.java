package xyz.apex.minecraft.fantasyfurniture.royal.neoforge;

import org.jetbrains.annotations.ApiStatus;
import xyz.apex.minecraft.fantasyfurniture.royal.common.RoyalFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.royal.common.RoyalFurnitureSetClient;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.PhysicalSide;
import xyz.apex.minecraft.fantasyfurniture.internal.neoforge.lib.EventBuses;

@ApiStatus.Internal
public final class RoyalFurnitureSetImpl implements RoyalFurnitureSet
{
    @Override
    public void bootstrap()
    {
        RoyalFurnitureSet.super.bootstrap();
        EventBuses.registerForJavaFML();
        PhysicalSide.CLIENT.runWhenOn(() -> RoyalFurnitureSetClient.INSTANCE::bootstrap);
    }
}