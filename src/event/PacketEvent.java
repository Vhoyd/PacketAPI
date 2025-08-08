package event;

import data.ReadOnlyPacket;

/**
 * Example subclass of Event meant to demonstrate how they can be subclassed and labeled.
 */
public abstract class PacketEvent extends Event<ReadOnlyPacket> {
    protected PacketEvent(ReadOnlyPacket data) {
        super(data);
    }
}
