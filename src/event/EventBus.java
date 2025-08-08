package event;

import java.util.*;

/**
 * Abstract class for handling thrown events in the manner of an observer pattern.
 * @param <T> the Event subclass this bus will be receiving, likely an abstract class of its own.
 */
public abstract class EventBus<T extends Event<?>> {

    protected final Map<Class<? extends T>, Set<EventListener<? extends T>>> listeners = new HashMap<>();

    protected List<Class<? extends T>> events = new ArrayList<>();


    /**
     * Registers a new event to the event bus, reading its event type to know when to notify it.
     * @param eventListener the event listener to register.
     */
    public <K extends T> void registerEventListener(EventListener<K> eventListener) {

        final Class<K> target = eventListener.getTargetEventType();
        final Set<EventListener<? extends T>> set;

        // first time registering a listener with the given event class
        if (listeners.get(target) == null) {
            set = new HashSet<>();
            set.add(eventListener);
            listeners.put(target, set);

        // event class has already been registered, add another listener to the group
        } else {
            set = listeners.get(target);
            set.add(eventListener);
        }
        // update ID list, better to do it only when a new listener is posted to the bus
        events = listeners.keySet().stream().toList();
    }

    /**
     * Returns the indexed ID of an event based on its provided class. Internally uses
     * Sets so IDs for the same event will be inconsistent if entries are added later.
     * @param event the class of the event to get the indexed ID for.
     * @return the ID of the event. If you have more event IDs than a short can represent,
     * you have bigger problems to worry about.
     */
    public short getEventID(Class<? extends T> event) {
        return (short)events.indexOf(event);
    }


    /**
     * Alerts all listeners listening to the given event type about the event,
     * calling the {@link event.EventListener#onEvent(T)} method with it as the
     * only argument.
     * @param event the event to post to the event bus.
     */
    @SuppressWarnings("unchecked")
    public <K extends T> void postEvent(K event) {
        listeners.get(event.getClass()).forEach(
                (e) -> ((EventListener<K>)e).onEvent(event)
        );
    }
}
