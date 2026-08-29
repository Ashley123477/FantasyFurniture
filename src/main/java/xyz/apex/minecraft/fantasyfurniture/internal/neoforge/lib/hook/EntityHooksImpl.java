package xyz.apex.minecraft.fantasyfurniture.internal.neoforge.lib.hook;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.SpawnPlacementType;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import org.jetbrains.annotations.ApiStatus;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.hook.EntityHooks;
import xyz.apex.minecraft.fantasyfurniture.internal.neoforge.core.ModEvents;

import java.util.function.Supplier;

@ApiStatus.Internal
public final class EntityHooksImpl implements EntityHooks
{
    @Override
    public void registerDefaultAttributes(Supplier<EntityType<? extends LivingEntity>> entityType, Supplier<AttributeSupplier.Builder> defaultAttributes)
    {
        ModEvents.active().addListener(EntityAttributeCreationEvent.class, event -> event.put(entityType.get(), defaultAttributes.get().build()));
    }

    @Override
    public <T extends Mob> void registerSpawnPlacement(Supplier<EntityType<T>> entityType, SpawnPlacementType spawnPlacementType, Heightmap.Types heightmapType, SpawnPlacements.SpawnPredicate<T> spawnPredicate)
    {
        ModEvents.active().addListener(RegisterSpawnPlacementsEvent.class, event -> event.register(entityType.get(), spawnPlacementType, heightmapType, spawnPredicate, RegisterSpawnPlacementsEvent.Operation.AND));
    }
}
