package xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.state;

import com.google.gson.JsonElement;
import net.minecraft.world.level.block.Block;

public interface BlockStateGenerator
{
    Block block();

    JsonElement toJson();
}
