public class ItemOptionOne implements PacketType {
    @Override
    public void processPacket (client c, int packetType, int packetSize) {
        int interfaace = c.inStream.readSignedWordBigEndianA();
        int ItemSlot = c.inStream.readUnsignedWordA();
        int ItemID = c.inStream.readUnsignedWordBigEndian();
        if (c.debugMessages) {
            c.sendMessage(String.format("ItemClick[item=%d, option=%d, interface=%d, slot=%d]", ItemID, 1, interfaace, ItemSlot));
        }
        if (ItemSlot >= c.playerItems.length || ItemSlot < 0) {
            return;
        }
        if (ItemID != c.playerItems[ItemSlot] - 1) {
            return;
        }
        if (interfaace == 3214 && DwarfMultiCannon.isCannonBaseItem(ItemID)) {
            c.getDwarfMultiCannon().setUpCannon(ItemID);
            return;
        }
        if (interfaace == 3214 && SackSystem.isSack(ItemID)) {
            c.fillSack(ItemSlot);
            return;
        }
        if (interfaace == 3214 && BasketSystem.isBasket(ItemID)) {
            c.fillBasket(ItemSlot);
            return;
        }
        if (c.getFood().isFood(ItemID)) {
            c.getFood().eat(ItemID, ItemSlot);
            return;
        }
    }
}
