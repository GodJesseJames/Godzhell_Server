public class WearItem implements PacketType {
    @Override
    public void processPacket (client c, int packetType, int packetSize) {
        int wearID = c.inStream.readUnsignedWord();
        int wearSlot = c.inStream.readUnsignedWordA();
        int interfaceID = c.inStream.readUnsignedWordA();
        if (SackSystem.isSack(wearID)) {
            c.takeOneFromSack(wearSlot);
            c.flushOutStream();
            return;
        }
        if (BasketSystem.isBasket(wearID)) {
            c.takeOneFromBasket(wearSlot);
            c.flushOutStream();
            return;
        }
        boolean cannotEquipWithTwoHander = wearSlot == 5 && c.is2Hander();
        if (cannotEquipWithTwoHander) {
            c.sendMessage("Two handed item = You cant equip a 2hander with a shield");
        } else if (c.playerEquipment[c.playerShield] != -1) {
            for (int I = 0; I < c.twoHanderz.length; I++) {
                if (wearID == c.twoHanderz[I]) {
                    cannotEquipWithTwoHander = true;
                    break;
                }
            }
            if (cannotEquipWithTwoHander) {
                c.sendMessage("You cant equip a 2hander with a shield");
            }
        }
        if (!cannotEquipWithTwoHander) {
            c.wear(wearID, wearSlot);
        }
        c.flushOutStream();
    }
}
