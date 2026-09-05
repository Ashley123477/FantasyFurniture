package xyz.apex.minecraft.fantasyfurniture.dunmer.neoforge;

import net.neoforged.fml.common.Mod;
import org.jetbrains.annotations.ApiStatus;
import xyz.apex.minecraft.fantasyfurniture.dunmer.common.DunmerFurnitureSet;

@ApiStatus.Internal
@Mod(DunmerFurnitureSet.ID)
public final class DunmerFurnitureSetNeoForgeEP
{
    public DunmerFurnitureSetNeoForgeEP()
    {
        DunmerFurnitureSet.INSTANCE.bootstrap();
    }
}