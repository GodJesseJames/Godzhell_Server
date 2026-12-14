public class DropItem implements PacketType {
    @Override
    public void processPacket (client c, int packetType, int packetSize) {

        int droppedItem = c.inStream.readUnsignedWordA();
        int somejunk = c.inStream.readUnsignedByte()+c.inStream.readUnsignedByte();
        int slot = c.inStream.readUnsignedWordA();
        //println_debug("dropItem: "+droppedItem+" Slot: "+slot);
        if(c.isUntradable(droppedItem)) {
            c.sendMessage("You drop the "+c.getItemName(droppedItem)+", it vanishes into the ground.");
            c.deleteItem(droppedItem, slot, c.playerItemsN[slot]);
        }
        if(droppedItem == 744 && c.absX == 2780 && c.absY == 3515 && c.q3stage == 5) {
            server.npcHandler.newNPC(1645, c.absX+1, c.absY, c.heightLevel, c.absX + 3, c.absY + 3, c.absX + -3, c.absY + -3, 1, server.npcHandler.GetNpcListHP(1645), false);
        }
        else if(c.wearing == false && c.playerItems[slot] == droppedItem+1){
            c.dropItem(droppedItem, slot);
        }
    }
}
