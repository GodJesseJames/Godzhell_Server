public class PickupItem implements PacketType {
    @Override
    public void processPacket (client c, int packetType, int packetSize) {
        int itemY = c.inStream.readSignedWordBigEndian();
        int itemID = c.inStream.readUnsignedWord();
        int itemX = c.inStream.readSignedWordBigEndian();

        synchronized (ItemHandler.class) {

            GroundItem item = ItemHandler.getItem(
                    itemID,
                    itemX,
                    itemY,
                    c.heightLevel
            );

            if (item == null || item.amount <= 0)
                return;

            if (c.absX != itemX || c.absY != itemY)
                return;

            if (!item.visibleToAll && item.ownerIndex != c.playerId)
                return;

            long amount = item.amount;

            // Add to inventory FIRST.
            if (!c.pickUpItem(itemID, amount))
                return;

            // Only remove after successful inventory insertion.
            ItemHandler.removeItem(item);
        }

        c.resetItems(3214);
    }
}
