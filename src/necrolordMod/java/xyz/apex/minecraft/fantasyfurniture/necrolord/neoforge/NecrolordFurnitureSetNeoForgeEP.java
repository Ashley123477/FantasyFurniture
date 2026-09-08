package xyz.apex.minecraft.fantasyfurniture.necrolord.neoforge;

import net.neoforged.fml.common.Mod;
import org.jetbrains.annotations.ApiStatus;
import xyz.apex.minecraft.fantasyfurniture.necrolord.common.NecrolordFurnitureSet;

@ApiStatus.Internal
@Mod(NecrolordFurnitureSet.ID)
public final class NecrolordFurnitureSetNeoForgeEP
{
    public NecrolordFurnitureSetNeoForgeEP()
    {
        NecrolordFurnitureSet.INSTANCE.bootstrap();
    }
}
