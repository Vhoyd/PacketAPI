package data;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;

/**
 * Data structure class for interpreting received data from another application.
 * This class will fully trust that you read from its byte stream in the correct sequence;
 * misusing the class will result in unintended behavior.
 */
public class ReadOnlyPacket {
    private final DataInputStream dataIn;
    private final byte[] assignedData;
    private final short ID;

    public ReadOnlyPacket(byte[] data) {
        assignedData = data;
        short id;
        ByteArrayInputStream bais = new ByteArrayInputStream(data);
        dataIn = new DataInputStream(bais);
        try {
            id = nextShort();
        } catch (IOException e) {
            id = -1;
            System.err.println("Failed to read ReadOnlyPacket name.");
            e.printStackTrace();
        }
        ID = id;
    }

    public boolean nextBoolean() throws IOException {
        return dataIn.readBoolean();
    }

    public byte nextByte() throws IOException {
        return dataIn.readByte();
    }

    public char nextChar() throws IOException {
        return dataIn.readChar();
    }

    public double nextDouble() throws IOException {
        return dataIn.readDouble();
    }

    public float nextFloat() throws IOException {
        return dataIn.readFloat();
    }

    public int nextInt() throws IOException {
        return dataIn.readInt();
    }

    public long nextLong() throws IOException {
        return dataIn.readLong();
    }

    public Short nextShort() throws IOException {
        return dataIn.readShort();
    }

    public String nextString() throws IOException {
        int length = dataIn.readInt();
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < length; i++) {
            builder.append(dataIn.readChar());
        }
        return builder.toString();
    }

    public short getID() {
        return ID;
    }

    public byte[] toByteArray() {
        return assignedData;
    }
}
