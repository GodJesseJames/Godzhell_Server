public class AddFriend implements PacketType {
    @Override
    public void processPacket (client c, int packetType, int packetSize) {
        long friendtoadd = c.inStream.readQWord();
        boolean CanAdd = true;
        for(int i1 = 0; i1 < c.friends.length; i1++) {
            if (c.friends[i1] != 0 && c.friends[i1] == friendtoadd) {
                CanAdd = false;
                c.sendMessage(friendtoadd+" is already in your friendlist.");
            }
        }
        if (CanAdd == true) {
            for(int i1 = 0; i1 < c.friends.length; i1++) {
                if(c.friends[i1] == 0) {
                    c.friends[i1] = friendtoadd;
                    for(int i2 = 1; i2 < c.handler.maxPlayers; i2++) {
                        if(c.handler.players[i2] != null && c.handler.players[i2].isActive && misc.playerNameToInt64(c.handler.players[i2].playerName) == friendtoadd) {
                            if(c.getRights().isAdministrator() || c.handler.players[i2].Privatechat == 0 || (c.handler.players[i2].Privatechat == 1 && c.handler.players[i2].isinpm(misc.playerNameToInt64(c.playerName)))) {
                                c.loadpm(friendtoadd, c.GetWorld(i2));
                                break;
                            }
                        }
                    }
                    break;
                }
            }
        }
    }
}
