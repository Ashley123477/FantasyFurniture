package xyz.apex.minecraft.fantasyfurniture.internal.core;

import com.google.errorprone.annotations.DoNotCall;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.ApiStatus;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.helper.TagHelper;

@ApiStatus.NonExtendable
public interface Tags
{
    @ApiStatus.NonExtendable
    interface Blocks
    {
        TagKey<Block> PLACEMENT_VISUALIZER = TagHelper.apexBlockTag("placement_visualizer");

        private static void bootstrap()
        {
        }
    }

    @DoNotCall
    @ApiStatus.Internal
    static void bootstrap()
    {
    }
}
