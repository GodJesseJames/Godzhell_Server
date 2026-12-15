public class PrivateMessage implements PacketType {
    @Override
    public void processPacket (client c, int packetType, int packetSize) {
        long friendtosend = c.inStream.readQWord();
        byte pmchatText[] = new byte[100];
        int pmchatTextSize = (byte)(packetSize-8);
        c.inStream.readBytes(pmchatText, pmchatTextSize, 0);
        for(int i1 = 0; i1 < c.friends.length; i1++) {
            if(c.friends[i1] == friendtosend) {
                boolean pmsent = false;
                for(int i2 = 1; i2 < c.handler.maxPlayers; i2++) {
                    if(c.handler.players[i2] != null && c.handler.players[i2].isActive && misc.playerNameToInt64(c.handler.players[i2].playerName) == friendtosend) {
                        if (c.getRights().isAdministrator() || c.handler.players[i2].Privatechat == 0 || (c.handler.players[i2].Privatechat == 1 && c.handler.players[i2].isinpm(misc.playerNameToInt64(c.playerName)))) {
                            c.handler.players[i2].sendpm(misc.playerNameToInt64(c.playerName), c.playerRights, pmchatText, pmchatTextSize);
                            pmsent = true;
                        }
                        break;
                    }
                }
                if(!pmsent) {
                    c.sendMessage("Player currently not available");
                    break;
                }
            }
        }
    }
}
