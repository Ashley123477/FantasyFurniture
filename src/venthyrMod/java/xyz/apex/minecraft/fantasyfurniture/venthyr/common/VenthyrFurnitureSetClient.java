package xyz.apex.minecraft.fantasyfurniture.venthyr.common;

import org.jetbrains.annotations.ApiStatus;
import xyz.apex.minecraft.fantasyfurniture.internal.Services;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.PhysicalSide;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.SideOnly;

@ApiStatus.NonExtendable
@SideOnly(PhysicalSide.CLIENT)
public interface VenthyrFurnitureSetClient
{
    VenthyrFurnitureSetClient INSTANCE = Services.singleton(VenthyrFurnitureSetClient.class);

    default void bootstrap()
    {
    }
}