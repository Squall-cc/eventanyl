package cc.squall.event;

public abstract class Event {

    private boolean cancelled = false;

    public boolean isCancellable() {
        return false;
    }

    public boolean isCancelled() {
        return cancelled;
    }

    public void setCancelled(boolean cancelled) {
        if (!isCancellable()) {
            throw new UnsupportedOperationException(getClass().getSimpleName() + " is not cancellable");
        }
        this.cancelled = cancelled;
    }
}