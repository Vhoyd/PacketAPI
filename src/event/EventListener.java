package event;

/**
 * An abstract class for adding reactive code to the observer pattern event buses.
 * @param <T> the Event subclass to be listening for. Usually better the more specific
 *           it is; avoid listening to abstract Event classes when possible.
 */
public abstract class EventListener<T extends Event<?>> {
    private final Class<T> targetEventType;

    /**
     * Creates a new EventListener based on the given event class as a target.
     * @param targetEventType the event to listen for.
     */
    public EventListener(Class<T> targetEventType) {
        this.targetEventType = targetEventType;
    }

    /**
     * @return the target event class this EventListener is listening for.
     */
    public Class<T> getTargetEventType() {
        return targetEventType;
    }

    /**
     * Performs any action(s) desired when an event bus notifies
     * this EventListener.
     * @param event the event to pull data from and execute with.
     */
    abstract public void onEvent(T event);
}
