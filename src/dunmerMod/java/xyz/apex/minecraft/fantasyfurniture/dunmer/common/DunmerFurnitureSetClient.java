package xyz.apex.minecraft.fantasyfurniture.dunmer.common;

import org.jetbrains.annotations.ApiStatus;
import xyz.apex.minecraft.fantasyfurniture.internal.Services;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.PhysicalSide;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.SideOnly;

@ApiStatus.NonExtendable
@SideOnly(PhysicalSide.CLIENT)
public interface DunmerFurnitureSetClient
{
    DunmerFurnitureSetClient INSTANCE = Services.singleton(DunmerFurnitureSetClient.class);

    default void bootstrap()
    {
    }
}