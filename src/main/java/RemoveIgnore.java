public class RemoveIgnore implements PacketType {
    @Override
    public void processPacket (client c, int packetType, int packetSize) {
        long igtorem = c.inStream.readQWord();
        for(int i11 = 0; i11 < c.ignores.length; i11++) {
            if(c.ignores[i11] == igtorem) {
                c.ignores[i11] = 0;
                break;
            }
        }
    }
}
