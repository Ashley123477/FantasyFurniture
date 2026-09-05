package xyz.apex.minecraft.fantasyfurniture.royal.neoforge;

import net.neoforged.fml.common.Mod;
import org.jetbrains.annotations.ApiStatus;
import xyz.apex.minecraft.fantasyfurniture.royal.common.RoyalFurnitureSet;

@ApiStatus.Internal
@Mod(RoyalFurnitureSet.ID)
public final class RoyalFurnitureSetNeoForgeEP
{
    public RoyalFurnitureSetNeoForgeEP()
    {
        RoyalFurnitureSet.INSTANCE.bootstrap();
    }
}