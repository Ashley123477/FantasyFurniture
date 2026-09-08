package xyz.apex.minecraft.fantasyfurniture.decorations.neoforge;

import net.neoforged.fml.common.Mod;
import org.jetbrains.annotations.ApiStatus;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.DecorationsFurnitureSet;

@ApiStatus.Internal
@Mod(DecorationsFurnitureSet.ID)
public final class DecorationsFurnitureSetNeoForgeEP
{
    public DecorationsFurnitureSetNeoForgeEP()
    {
        DecorationsFurnitureSet.INSTANCE.bootstrap();
    }
}