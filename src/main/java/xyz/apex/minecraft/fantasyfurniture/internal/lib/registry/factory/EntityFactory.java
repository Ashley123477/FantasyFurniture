package xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.factory;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

/**
 * Factory interface for constructing new Entity entries.
 */
@FunctionalInterface
public interface EntityFactory<T extends Entity> extends EntityType.EntityFactory<T>
{
    /**
     * Returns new Entity instance with given properties.
     */
    @Override
    T create(EntityType<T> entityType, Level level);
}
