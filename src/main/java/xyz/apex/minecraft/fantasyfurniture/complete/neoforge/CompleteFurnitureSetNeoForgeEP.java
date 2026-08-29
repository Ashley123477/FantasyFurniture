package xyz.apex.minecraft.fantasyfurniture.complete.neoforge;

import net.neoforged.fml.common.Mod;
import org.jetbrains.annotations.ApiStatus;
import xyz.apex.minecraft.fantasyfurniture.complete.common.CompleteFurnitureSet;

@ApiStatus.Internal
@Mod(CompleteFurnitureSet.ID)
public final class CompleteFurnitureSetNeoForgeEP
{
    public CompleteFurnitureSetNeoForgeEP()
    {
        CompleteFurnitureSet.INSTANCE.bootstrap();
    }
}
