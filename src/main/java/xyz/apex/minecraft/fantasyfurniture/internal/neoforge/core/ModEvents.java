package xyz.apex.minecraft.fantasyfurniture.internal.neoforge.core;

import com.google.common.collect.Maps;
import com.google.common.collect.Multimap;
import com.google.common.collect.MultimapBuilder;
import com.google.common.collect.Sets;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.fml.ModLoadingContext;
import net.neoforged.fml.event.IModBusEvent;
import org.jetbrains.annotations.ApiStatus;
import xyz.apex.minecraft.fantasyfurniture.internal.neoforge.lib.EventBusHelper;
import xyz.apex.minecraft.fantasyfurniture.internal.neoforge.lib.EventBuses;

import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;

/**
 * Manages IModBus event listeners for any mod, keyed by mod id.
 */
@ApiStatus.Internal
public final class ModEvents
{
    private static final Map<String, ModEvents> MOD_EVENTS_MAP = Maps.newConcurrentMap();

    private final Multimap<Class<? extends Event>, Consumer<? super Event>> eventListeners = MultimapBuilder.hashKeys().linkedListValues().build();
    private final Set<Class<? extends Event>> registeredEvents = Sets.newConcurrentHashSet();
    private final String ownerId;

    private ModEvents(String ownerId)
    {
        this.ownerId = ownerId;
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    public <E extends Event & IModBusEvent> void addListener(Class<E> eventType, Consumer<E> listener)
    {
        eventListeners.put(eventType, (Consumer) listener);

        EventBuses.addListener(ownerId, modBus -> {
            if(!registeredEvents.add(eventType)) return;
            EventBusHelper.addListener(modBus, EventPriority.HIGH, eventType, this::onEvent);
        });
    }

    // Generic event listeners are ignored: no IModBus event is also an IGenericEvent type.

    @SuppressWarnings("unchecked")
    private <E extends Event & IModBusEvent> void onEvent(E event)
    {
        eventListeners.get(event.getClass()).forEach(listener -> listener.accept(event));
    }

    public static ModEvents get(String ownerId)
    {
        return MOD_EVENTS_MAP.computeIfAbsent(ownerId, ModEvents::new);
    }

    // Prefer get(ownerId) over active().
    public static ModEvents active()
    {
        return get(ModLoadingContext.get().getActiveNamespace());
    }
}
