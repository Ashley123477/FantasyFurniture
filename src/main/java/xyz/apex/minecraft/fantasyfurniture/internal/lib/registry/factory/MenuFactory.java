package xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.factory;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;

/**
 * Factory interface for constructing new MenuType entries.
 */
@FunctionalInterface
public interface MenuFactory<T extends AbstractContainerMenu>
{
    /**
     * Returns new Menu instance with given properties.
     *
     * @param buffer Network buffer for reading additional data from [Must have been written].
     */
    T create(MenuType<T> menuType, int syncId, Inventory inventory, RegistryFriendlyByteBuf buffer);
}
