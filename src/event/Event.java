package event;

/**
 * Abstract class for handling any "events" to be handled by an event bus.
 * @param <T> a source data type from which the events will be constructed.
 */
public abstract class Event<T> {
    protected final long timestamp;
    private final T data;
    protected boolean cancelled = false;

    public void setCancelled(boolean cancelled) {
        this.cancelled = cancelled;
    }

    public boolean isCancelled() {
        return cancelled;
    }

    /**
     * @return the timestamp this event was created at.
     */
    public long getTimestamp() {
        return timestamp;
    }


    /**
     * This constructor requires source data to instantiate, which is passed to an
     * abstract helper method that requires implementation to extract the data and store it.
     * @param data the source data that this event will construct itself from.
     *             In order for this to be compatible with event busses this constructor
     *             should not be overloaded.
     * @see #constructEvent(T)
     */
    protected Event(T data) {
        timestamp = System.currentTimeMillis();
        this.data = data;
        constructEvent(data);
    }

    /**
     * Abstract method to be implemented in order to modify source data into an event format,
     * in whatever way makes sense for the current framework.
     * @param data the data used to create the event, provided by the constructor.
     */
    protected abstract void constructEvent(T data);

    /**
     * @return the source data used to construct this event.
     */
    public T getData() {
        return data;
    }
}
