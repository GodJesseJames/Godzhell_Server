public class AddIgnore implements PacketType {
    @Override
    public void processPacket (client c, int packetType, int packetSize) {
        long igtoadd = c.inStream.readQWord();
        for (int i10 = 0; i10 < c.ignores.length; i10++) {
            if (c.ignores[i10] == 0) {
                c.ignores[i10] = igtoadd;
                break;
            }
        }
    }
}
