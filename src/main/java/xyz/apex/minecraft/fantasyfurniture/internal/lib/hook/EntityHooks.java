package xyz.apex.minecraft.fantasyfurniture.internal.lib.hook;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.SpawnPlacementType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.level.levelgen.Heightmap;
import org.jetbrains.annotations.ApiStatus;
import xyz.apex.minecraft.fantasyfurniture.internal.core.InternalCore;

import java.util.function.Supplier;

/**
 * Hooks for various entity related things.
 */
@ApiStatus.NonExtendable
public interface EntityHooks
{
    /**
     * Registers default attributes for given entity type.
     */
    void registerDefaultAttributes(Supplier<EntityType<? extends LivingEntity>> entityType, Supplier<AttributeSupplier.Builder> defaultAttributes);

    /**
     * Registers spawn placement details for the given entity type.
     */
    <T extends Mob> void registerSpawnPlacement(Supplier<EntityType<T>> entityType, SpawnPlacementType spawnPlacementType, Heightmap.Types heightmapType, SpawnPlacements.SpawnPredicate<T> spawnPredicate);

    static EntityHooks get()
    {
        return InternalCore.ENTITY_HOOKS;
    }
}
