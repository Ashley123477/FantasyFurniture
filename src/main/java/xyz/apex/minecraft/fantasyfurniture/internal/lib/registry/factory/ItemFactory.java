package xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.factory;

import net.minecraft.world.item.Item;

/**
 * Factory interface for constructing new Item entries.
 */
@FunctionalInterface
public interface ItemFactory<T extends Item>
{
    /**
     * Returns new Item instance with given properties.
     */
    T create(Item.Properties properties);
}
