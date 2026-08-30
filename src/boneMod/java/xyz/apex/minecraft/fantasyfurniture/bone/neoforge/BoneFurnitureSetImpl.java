package xyz.apex.minecraft.fantasyfurniture.bone.neoforge;

import org.jetbrains.annotations.ApiStatus;
import xyz.apex.minecraft.fantasyfurniture.bone.common.BoneFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.bone.common.BoneFurnitureSetClient;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.PhysicalSide;
import xyz.apex.minecraft.fantasyfurniture.internal.neoforge.lib.EventBuses;

@ApiStatus.Internal
public final class BoneFurnitureSetImpl implements BoneFurnitureSet
{
    @Override
    public void bootstrap()
    {
        BoneFurnitureSet.super.bootstrap();
        EventBuses.registerForJavaFML();
        PhysicalSide.CLIENT.runWhenOn(() -> BoneFurnitureSetClient.INSTANCE::bootstrap);
    }
}