package xyz.apex.minecraft.fantasyfurniture.internal.neoforge.lib;

import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.IEventBus;
import org.jetbrains.annotations.ApiStatus;

import java.util.function.Consumer;

/**
 * Simple helper class to add missing method overloads for optional parameters to {@linkplain IEventBus}
 */
@ApiStatus.NonExtendable
public interface EventBusHelper
{
    static <T extends Event> void addListener(IEventBus eventBus, EventPriority priority, Consumer<T> consumer)
    {
        eventBus.addListener(priority, consumer);
    }

    static <T extends Event> void addListener(IEventBus eventBus, EventPriority priority, boolean receiveCancelled, Consumer<T> consumer)
    {
        eventBus.addListener(priority, receiveCancelled, consumer);
    }

    static <T extends Event> void addListener(IEventBus eventBus, EventPriority priority, Class<T> eventType, Consumer<T> consumer)
    {
        eventBus.addListener(priority, false, eventType, consumer);
    }

    static <T extends Event> void addListener(IEventBus eventBus, EventPriority priority, boolean receiveCancelled, Class<T> eventType, Consumer<T> consumer)
    {
        eventBus.addListener(priority, receiveCancelled, eventType, consumer);
    }

    static <T extends Event> void addListener(IEventBus eventBus, boolean receiveCancelled, Class<T> eventType, Consumer<T> consumer)
    {
        eventBus.addListener(EventPriority.NORMAL, receiveCancelled, eventType, consumer);
    }

    static <T extends Event> void addListener(IEventBus eventBus, boolean receiveCancelled, Consumer<T> consumer)
    {
        eventBus.addListener(EventPriority.NORMAL, receiveCancelled, consumer);
    }

    static <T extends Event> void addListener(IEventBus eventBus, Class<T> eventType, Consumer<T> consumer)
    {
        eventBus.addListener(EventPriority.NORMAL, false, eventType, consumer);
    }

    static <T extends Event> void addListener(IEventBus eventBus, Consumer<T> consumer)
    {
        eventBus.addListener(consumer);
    }








}
