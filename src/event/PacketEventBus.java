package event;

import data.ReadOnlyPacket;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.HashMap;
import java.util.Map;

/**
 * Example subclass of an EventBus to show how to use it. Has some extra packet-related features.
 */
public class PacketEventBus extends EventBus<PacketEvent>{
    protected final Map<Class<? extends PacketEvent>, MethodHandle> constructors = new HashMap<>();

    /**
     * Creates some PacketEvent based on the data inside the ReadOnlyPacket provided,
     * heavily dependent on ID. Does some funky unsafe casting that should be
     * logically sound.
     * @param source the ReadOnlyPacket to pull data from.
     * @return the newly created PacketEvent subclass object.
     */
    public <K extends PacketEvent> K getEvent(ReadOnlyPacket source) {

        Class<K> eventClass = (Class<K>) events.get(source.getID());
        MethodHandle constructor = constructors.get(eventClass);
        try{
            return (K) constructor.invoke(source);
        } catch (Throwable e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Registers a new event to the event bus, reading its event type to know when to notify it.
     * Additionally, logs how to construct its corresponding event for when that packet
     * is received and posted.
     * @param eventListener the event listener to register.
     */
    @Override
    public <K extends PacketEvent> void registerEventListener(EventListener<K> eventListener) {
        super.registerEventListener(eventListener);

        // now to yoink the constructor handle for making a new event object whenever
        Class<K> target = eventListener.getTargetEventType();
        if (constructors.containsKey(target)) return; // no point in trying to duplicate entries
        try {
            MethodHandles.Lookup lookup = MethodHandles.privateLookupIn(target, MethodHandles.lookup());
            MethodType mt = MethodType.methodType(void.class, ReadOnlyPacket.class);
            MethodHandle constructor = lookup.findConstructor(target, mt);
            constructors.put(target, constructor);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
