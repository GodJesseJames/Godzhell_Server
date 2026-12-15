public class RemoveFriend implements PacketType {
    @Override
    public void processPacket (client c, int packetType, int packetSize) {
        long friendtorem = c.inStream.readQWord();
        for(int i1 = 0; i1 < c.friends.length; i1++) {
            if(c.friends[i1] == friendtorem) {
                c.friends[i1] = 0;
                break;
            }
        }
    }
}
