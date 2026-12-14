public class ContainerAction3 implements PacketType {
    @Override
    public void processPacket (client c, int packetType, int packetSize) {
        int interfaceID = c.inStream.readUnsignedWordBigEndian();
        int removeID = c.inStream.readUnsignedWordA();
        int removeSlot = c.inStream.readUnsignedWordA();
        switch(interfaceID){
            case 1119:
            case 1120:
            case 1121:
            case 1122:
            case 1123:
                c.getSmithing().readInput(c.playerLevel[c.playerSmithing],
                        Integer.toString(removeID), c, 10);
                break;
        }
        //println_debug("RemoveItem 10: "+removeID +" InterID: "+interfaceID +" slot: "+removeSlot );

        if (interfaceID == 5064) { //remove from bag to bank
            c.bankItem(removeID , removeSlot, 10);
        } else if (interfaceID == 5382) { //remove from bank
            c.fromBank(removeID , removeSlot, 10);
        } else if (interfaceID == 3322) { //remove from bag to trade window
            if(c.isUntradable(removeID))
                c.sendMessage("You cannot trade this item");
            else
                c.getTrade().tradeItem(removeID , removeSlot, 10);
        } else if (interfaceID == 3415) { //remove from trade window
            c.getTrade().fromTrade(removeID, removeSlot, 10);
        } else if (interfaceID == 3823) { //Show value to sell items
            c.getShops().sellItem(removeID, removeSlot, 5);
        } else if (interfaceID == 3900) { //Show value to buy items
            c.getShops().buyItem(removeID, removeSlot, 5);
        }

    }
}
