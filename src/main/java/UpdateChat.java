public class UpdateChat implements PacketType {
    @Override
    public void processPacket (client c, int packetType, int packetSize) {
        c.Tradecompete = c.inStream.readUnsignedByte();
        c.Privatechat = c.inStream.readUnsignedByte();
        c.Publicchat = c.inStream.readUnsignedByte();
        for(int i1 = 1; i1 < c.handler.maxPlayers; i1++) {
            if(c.handler.players[i1] != null && c.handler.players[i1].isActive == true) {
                c.handler.players[i1].pmupdate(c.playerId, c.GetWorld(c.playerId));
            }
        }
    }
}
