package xyz.apex.minecraft.fantasyfurniture.internal.neoforge.core;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.RegisterEvent;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;
import xyz.apex.minecraft.fantasyfurniture.internal.core.InternalCore;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.PhysicalSide;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.AbstractRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.RegistryHelper;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.factory.MenuFactory;
import xyz.apex.minecraft.fantasyfurniture.internal.neoforge.lib.EventBuses;

import java.util.function.Supplier;

@ApiStatus.Internal
public final class InternalCoreImpl implements InternalCore
{
    private final PhysicalSide physicalSide = switch(FMLEnvironment.dist) {
        case CLIENT -> PhysicalSide.CLIENT;
        case DEDICATED_SERVER -> PhysicalSide.DEDICATED_SERVER;
    };

    @Override
    public void bootstrap()
    {
        InternalCore.super.bootstrap();

        EventBuses.registerForJavaFML();
    }

    @Override
    public PhysicalSide physicalSide()
    {
        return physicalSide;
    }

    @Override
    public void register(AbstractRegistrar<?> registrar)
    {
        // we could make use of `ModEvents` but that does not currently support priorities,
        // so we register a listener to be invoked when the matching IEventBus is registered
        EventBuses.addListener(registrar.getOwnerId(), modBus -> {
            modBus.addListener(RegisterEvent.class, event -> registrar.onRegisterPre(event.getRegistryKey(), new RegistryHelper() {
                @Override
                public <T, R extends T> void register(ResourceKey<? extends Registry<T>> registryType, ResourceLocation registryName, Supplier<R> entryFactory)
                {
                    event.register(registryType, registryName, (Supplier<T>) (Supplier<?>) entryFactory);
                }
            }));

            modBus.addListener(EventPriority.LOWEST, RegisterEvent.class, event -> registrar.onRegisterPost(event.getRegistryKey()));
        });
    }

    @Override
    public SpawnEggItem createSpawnEgg(Supplier<? extends EntityType<? extends Mob>> entityType, int backgroundColor, int highlightColor, Item.Properties properties)
    {
        return new DeferredSpawnEggItem(entityType, backgroundColor, highlightColor, properties);
    }

    @Override
    public <T extends AbstractContainerMenu> MenuType<T> createMenuType(MenuFactory<T> menuFactory, Supplier<MenuType<T>> selfSupplier)
    {
        return IMenuTypeExtension.create((syncId, inventory, buffer) -> menuFactory.create(null, syncId, inventory, buffer));
    }

    @Override
    public boolean isFakePlayer(@Nullable Entity entity)
    {
        return entity instanceof ServerPlayer serverPlayer && serverPlayer.getClass() != ServerPlayer.class;
    }
}
