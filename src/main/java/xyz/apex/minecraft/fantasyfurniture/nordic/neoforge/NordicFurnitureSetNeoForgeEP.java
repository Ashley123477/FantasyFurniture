package xyz.apex.minecraft.fantasyfurniture.nordic.neoforge;

import net.neoforged.fml.common.Mod;
import org.jetbrains.annotations.ApiStatus;
import xyz.apex.minecraft.fantasyfurniture.nordic.common.NordicFurnitureSet;

@ApiStatus.Internal
@Mod(NordicFurnitureSet.ID)
public final class NordicFurnitureSetNeoForgeEP
{
    public NordicFurnitureSetNeoForgeEP()
    {
        NordicFurnitureSet.INSTANCE.bootstrap();
    }
}
