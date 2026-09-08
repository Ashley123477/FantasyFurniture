package xyz.apex.minecraft.fantasyfurniture.venthyr.neoforge;

import net.neoforged.fml.common.Mod;
import org.jetbrains.annotations.ApiStatus;
import xyz.apex.minecraft.fantasyfurniture.venthyr.common.VenthyrFurnitureSet;

@ApiStatus.Internal
@Mod(VenthyrFurnitureSet.ID)
public final class VenthyrFurnitureSetNeoForgeEP
{
    public VenthyrFurnitureSetNeoForgeEP()
    {
        VenthyrFurnitureSet.INSTANCE.bootstrap();
    }
}