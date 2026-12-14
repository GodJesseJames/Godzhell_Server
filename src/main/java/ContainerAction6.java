public class ContainerAction6 implements PacketType {
    @Override
    public void processPacket (client c, int packetType, int packetSize) {
        int slot = c.inStream.readUnsignedWordA();
        int component = c.inStream.readUnsignedWord();
        int item = c.inStream.readUnsignedWordA();
        int amount = c.inStream.readDWord();
    }
}
