package xyz.apex.minecraft.fantasyfurniture.decorations.neoforge;

import org.jetbrains.annotations.ApiStatus;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.DecorationsFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.DecorationsFurnitureSetClient;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.PhysicalSide;
import xyz.apex.minecraft.fantasyfurniture.internal.neoforge.lib.EventBuses;

@ApiStatus.Internal
public final class DecorationsFurnitureSetImpl implements DecorationsFurnitureSet
{
    @Override
    public void bootstrap()
    {
        DecorationsFurnitureSet.super.bootstrap();
        EventBuses.registerForJavaFML();
        PhysicalSide.CLIENT.runWhenOn(() -> DecorationsFurnitureSetClient.INSTANCE::bootstrap);
    }
}