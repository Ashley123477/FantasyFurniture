package xyz.apex.minecraft.fantasyfurniture.dunmer.neoforge;

import org.jetbrains.annotations.ApiStatus;
import xyz.apex.minecraft.fantasyfurniture.dunmer.common.DunmerFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.dunmer.common.DunmerFurnitureSetClient;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.PhysicalSide;
import xyz.apex.minecraft.fantasyfurniture.internal.neoforge.lib.EventBuses;

@ApiStatus.Internal
public final class DunmerFurnitureSetImpl implements DunmerFurnitureSet
{
    @Override
    public void bootstrap()
    {
        DunmerFurnitureSet.super.bootstrap();
        EventBuses.registerForJavaFML();
        PhysicalSide.CLIENT.runWhenOn(() -> DunmerFurnitureSetClient.INSTANCE::bootstrap);
    }
}