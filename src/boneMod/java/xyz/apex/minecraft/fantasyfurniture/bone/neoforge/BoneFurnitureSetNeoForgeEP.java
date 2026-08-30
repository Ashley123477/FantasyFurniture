package xyz.apex.minecraft.fantasyfurniture.bone.neoforge;

import net.neoforged.fml.common.Mod;
import org.jetbrains.annotations.ApiStatus;
import xyz.apex.minecraft.fantasyfurniture.bone.common.BoneFurnitureSet;

@ApiStatus.Internal
@Mod(BoneFurnitureSet.ID)
public final class BoneFurnitureSetNeoForgeEP
{
    public BoneFurnitureSetNeoForgeEP()
    {
        BoneFurnitureSet.INSTANCE.bootstrap();
    }
}