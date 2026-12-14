public class ContainerAction4 implements PacketType {
    @Override
    public void processPacket (client c, int packetType, int packetSize) {
        int removeSlot = c.inStream.readUnsignedWordA();
        int interfaceID = c.inStream.readUnsignedWord();
        int removeID = c.inStream.readUnsignedWordA();

        //println_debug("RemoveItem all: "+removeID +" InterID: "+interfaceID +" slot: "+removeSlot );

        if (interfaceID == 5064) { //remove from bag to bank
            if (Item.itemStackable[removeID]) {
                c.bankItem(c.playerItems[removeSlot] , removeSlot, c.playerItemsN[removeSlot]);
            } else {
                c.bankItem(c.playerItems[removeSlot] , removeSlot, c.itemAmount(c.playerItems[removeSlot]));
            }
        } else if (interfaceID == 5382) { //remove from bank
            c.fromBank(c.bankItems[removeSlot] , removeSlot, c.bankItemsN[removeSlot]);
        } else if (interfaceID == 3322) { //remove from bag to trade window
            if(c.isUntradable(removeID))
                c.sendMessage("You cannot trade this item");
            else
                c.getTrade().tradeItem(removeID, removeSlot, c.playerItemsN[removeSlot]);
        } else if (interfaceID == 3415) { //remove from trade window
            c.getTrade().fromTrade(removeID, removeSlot, c.playerTItemsN[removeSlot]);
        } else if (interfaceID == 3823) { //Show value to sell items
            c.getShops().sellItem(removeID, removeSlot, 10);
        } else if (interfaceID == 3900) { //Show value to buy items
            c.getShops().buyItem(removeID, removeSlot, 10);
        }
    }
}
