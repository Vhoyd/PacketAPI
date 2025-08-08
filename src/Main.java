import data.ReadOnlyPacket;
import data.WriteOnlyPacket;
import event.EventListener;
import event.PacketEventBus;

import java.io.IOException;

public final class Main {

    public static final PacketEventBus peb = new PacketEventBus();
    public static void main(String[] args) throws IOException {

        //create test packet to write to
        WriteOnlyPacket write = new WriteOnlyPacket(peb.getEventID(TestPacketEvent.class))
                .addBoolean(true)
                .addChar('e')
                .addString("test1")
                .addChar('a')
                .addString("hello world");

        //create read-only packet from written packet data, this is scuffed but works
        ReadOnlyPacket read = new ReadOnlyPacket(write.toByteArray());

        TestPacketEvent test = new TestPacketEvent(read);
        peb.registerEventListener(new EventListener<>(TestPacketEvent.class){
            @Override
            public void onEvent(TestPacketEvent event) {
                System.out.println(event.getS1());
                System.out.println(event.getC1());
                System.out.println(event.isB());
                System.out.println(event.getS2());
            }
        });

        peb.postEvent(test);

    }
}
