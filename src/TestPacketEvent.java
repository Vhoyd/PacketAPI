import data.ReadOnlyPacket;
import event.PacketEvent;

public class TestPacketEvent extends PacketEvent {
    private boolean b;
    private char c1;
    private String s1;
    private char c2;
    private String s2;

    public TestPacketEvent(ReadOnlyPacket packet) {
        super(packet);
    }

    public boolean isB() {
        return b;
    }

    public char getC1() {
        return c1;
    }

    public char getC2() {
        return c2;
    }

    public String getS1() {
        return s1;
    }

    public String getS2() {
        return s2;
    }

    @Override
    protected void constructEvent(ReadOnlyPacket packet) {
        try {
            b = packet.nextBoolean();
            c1 = packet.nextChar();
            s1 = packet.nextString();
            c2 = packet.nextChar();
            s2 = packet.nextString();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
