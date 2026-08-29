package xyz.apex.minecraft.fantasyfurniture.common.mixin;

import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import java.util.HashSet;
import java.util.Set;

/**
 * Vanilla constructs PoiType matching state sets as immutable sets.
 * FantasyFurniture furniture beds need to be added to the HOME poi type's
 * matching states at mod bootstrap, so this copies the set into a mutable one.
 */
@Mixin(PoiType.class)
public class MixinPoiType
{
    @ModifyArg(method = "<init>", at = @At("_"), index = 0)
    private Set<BlockState> makeMatchingStatesMutable(Set<BlockState> matchingStates)
    {
        return new HashSet<>(matchingStates);
    }
}
