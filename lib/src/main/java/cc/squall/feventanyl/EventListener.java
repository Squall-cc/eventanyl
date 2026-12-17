package cc.squall.event;

public interface EventListener<T> {
    void onEvent(T event);
}