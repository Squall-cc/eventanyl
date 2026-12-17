package cc.squall.event;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public final class EventBus {
    public static final EventBus INSTANCE = new EventBus();

    private final Map<Class<?>, List<EventListener<?>>> listeners = new ConcurrentHashMap<>();

    private EventBus() {}

    public <T extends Event> void subscribe(Class<T> type, EventListener<? super T> listener) {
        listeners.computeIfAbsent(type, k -> new CopyOnWriteArrayList<>()).add(listener);
    }

    public <T extends Event> void unsubscribe(Class<T> type, EventListener<? super T> listener) {
        List<EventListener<?>> list = listeners.get(type);
        if (list != null) list.remove(listener);
    }

    @SuppressWarnings("unchecked")
    public <T extends Event> T post(T event) {
        List<EventListener<?>> list = listeners.get(event.getClass());
        if (list != null) {
            for (EventListener<?> l : list) {
                ((EventListener<? super T>) l).onEvent(event);
            }
        }
        return event;
    }
}