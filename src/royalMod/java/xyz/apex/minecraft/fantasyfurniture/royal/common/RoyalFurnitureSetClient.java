package xyz.apex.minecraft.fantasyfurniture.royal.common;

import org.jetbrains.annotations.ApiStatus;
import xyz.apex.minecraft.fantasyfurniture.internal.Services;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.PhysicalSide;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.SideOnly;

@ApiStatus.NonExtendable
@SideOnly(PhysicalSide.CLIENT)
public interface RoyalFurnitureSetClient
{
    RoyalFurnitureSetClient INSTANCE = Services.singleton(RoyalFurnitureSetClient.class);

    default void bootstrap()
    {
    }
}