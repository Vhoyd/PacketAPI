package data;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/**
 * Data structure class meant to send pieces of information to another application,
 * optimized into a byte[] before being sent. Can handle multiple Strings.
 */
public class WriteOnlyPacket {

    private final ByteArrayOutputStream baos = new ByteArrayOutputStream();
    private final DataOutputStream dataOut = new DataOutputStream(baos);

    public final WriteOnlyPacket addBoolean(boolean b) throws IOException {
        dataOut.writeBoolean(b);
        return this;
    }

    public final WriteOnlyPacket addByte(byte b) throws IOException {
        dataOut.writeByte(b);
        return this;
    }

    public final WriteOnlyPacket addChar(char c) throws IOException {
        dataOut.writeChar(c);
        return this;
    }

    public final WriteOnlyPacket addDouble(double d) throws IOException {
        dataOut.writeDouble(d);
        return this;
    }

    public final WriteOnlyPacket addFloat(float d) throws IOException {
        dataOut.writeFloat(d);
        return this;
    }

    public final WriteOnlyPacket addInt(int i) throws IOException {
        dataOut.writeChar(i);
        return this;
    }

    public final WriteOnlyPacket addLong(long l) throws IOException {
        dataOut.writeLong(l);
        return this;
    }

    public final WriteOnlyPacket addShort(short s) throws IOException {
        dataOut.writeShort(s);
        return this;
    }

    public final WriteOnlyPacket addString(String s) throws IOException {
        dataOut.writeInt(s.length());
        dataOut.writeChars(s);
        return this;
    }

    /**
     * Creates a new write-only packet to be modified and sent to another application.
     * Requires a name so the receiving application knows what to do.
     * @param ID the ID of the packet content.
     */
    public WriteOnlyPacket(short ID) {
        try {
            addShort(ID);
        } catch (IOException e) {
            System.err.println("Could not instantiate new WriteOnlyPacket object.");
            e.printStackTrace();
        }
    }

    public final byte[] toByteArray() throws IOException {
        dataOut.flush();
        return baos.toByteArray();
    }


}