package xyz.apex.minecraft.fantasyfurniture.necrolord.common;

import org.jetbrains.annotations.ApiStatus;
import xyz.apex.minecraft.fantasyfurniture.internal.Services;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.PhysicalSide;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.SideOnly;

@ApiStatus.NonExtendable
@SideOnly(PhysicalSide.CLIENT)
public interface NecrolordFurnitureSetClient
{
    NecrolordFurnitureSetClient INSTANCE = Services.singleton(NecrolordFurnitureSetClient.class);

    default void bootstrap()
    {
    }
}