package xyz.apex.minecraft.fantasyfurniture.decorations.common;

import xyz.apex.minecraft.fantasyfurniture.internal.Services;

public interface DecorationsFurnitureSetClient
{
    DecorationsFurnitureSetClient INSTANCE = Services.singleton(DecorationsFurnitureSetClient.class);

    default void bootstrap()
    {
    }
}