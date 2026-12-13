package xyz.apex.minecraft.fantasyfurniture.common.mixin.client;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.core.BlockPos;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.multiblock.MultiBlockComponent;

@Mixin(LevelRenderer.class)
public abstract class MixinLevelRenderer
{
    @Shadow @Nullable private ClientLevel level;

    // only the origin has a model, so show the cracks on that
    @ModifyVariable(
            method = "destroyBlockProgress",
            at = @At("HEAD"),
            argsOnly = true
    )
    private BlockPos FantasyFurniture$destroyBlockProgress(BlockPos pos)
    {
        if(level == null)
            return pos;

        var blockState = level.getBlockState(pos);

        return BlockComponentHolder.mapAsComponent(blockState, MultiBlockComponent.COMPONENT_TYPE, component -> {
            var multiBlockType = component.getMultiBlockType();

            if(!multiBlockType.renderAtOriginOnly() || MultiBlockComponent.getIndex(multiBlockType, blockState) == 0)
                return pos;

            var root = MultiBlockComponent.rootPosition(multiBlockType, pos, blockState);
            return level.getBlockState(root).is(blockState.getBlock()) ? root : pos;
        }).orElse(pos);
    }
}
