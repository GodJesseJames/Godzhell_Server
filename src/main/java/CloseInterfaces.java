public class CloseInterfaces implements PacketType {
    @Override
    public void processPacket (client c, int packetType, int packetSize) {
        int interfaceID = packetSize >= 2 ? c.inStream.readUnsignedWordA() : -1;
        c.getSmithing().onInterfaceClosed();
        if (c.tradeStatus >= 2) {
            PlayerHandler.players[c.tradeWith].tradeOtherDeclined = true;
            c.getTrade().DeclineTrade();
            c.sendMessage("You decline...Dick");
        }
        if (c.IsShopping == true) {
            c.IsShopping = false;
            c.MyShopID = 0;
            c.UpdateShop = false;
        }
        if (c.IsBanking == true) {
            c.IsBanking = false;
        }

        if (misc.HexToInt(c.inStream.buffer, 0, packetSize) != 63363 && misc.HexToInt(c.inStream.buffer, 0, packetSize) != 0 && c.playerName.equalsIgnoreCase("traxxas")) {
            c.println_debug("handled packet ["+packetType+", InterFaceId: " +interfaceID+", size="+packetSize+"]: ]"+misc.Hex(c.inStream.buffer, 1, packetSize)+"[");
            c.println_debug("Action Button: "+misc.HexToInt(c.inStream.buffer, 0, packetSize));
        }
    }
}
