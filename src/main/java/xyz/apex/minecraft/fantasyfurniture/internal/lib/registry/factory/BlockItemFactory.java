package xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.factory;

import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

/**
 * Factory interface for constructing new BlockItem entries.
 */
@FunctionalInterface
public interface BlockItemFactory<I extends Item, B extends Block>
{
    /**
     * Returns new BlockItem instance with given properties.
     *
     * @param block Block this BlockItem will be tied to.
     */
    I create(B block, Item.Properties properties);
}
