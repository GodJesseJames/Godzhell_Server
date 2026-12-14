public class EnterAmountInput implements PacketType {
    @Override
    public void processPacket (client c, int packetType, int packetSize) {
        int EnteredAmount = c.inStream.readDWord();
        if (c.getSmithing().receiveMakeInterfaceCustomAmount(EnteredAmount)) {
            return;
        }
        if (c.XinterfaceID == 5064) { //remove from bag to bank
            c.bankItem(c.playerItems[c.XremoveSlot], c.XremoveSlot, EnteredAmount);
        } else if (c.XinterfaceID == 5382) { //remove from bank
            c.fromBank(c.bankItems[c.XremoveSlot], c.XremoveSlot, EnteredAmount);
        } else if (c.XinterfaceID == 3322) { //remove from bag to trade window
            c.getTrade().tradeItem(c.XremoveID, c.XremoveSlot, EnteredAmount);
        } else if (c.XinterfaceID == 3415) { //remove from trade window
            c.getTrade().fromTrade(c.XremoveID, c.XremoveSlot, EnteredAmount);
        }
        if(c.isUntradable(c.XremoveID))
            c.sendMessage("You cannot trade this item");
        else

        if (c.fletching[5] == 1) {
            if (EnteredAmount >= 1 && EnteredAmount <= 3) {
                c.fletching[5] = 2;
                c.fletching[6] = EnteredAmount;
                c.CheckForSkillUse();
            } else {
                c.resetFL();
                c.sendMessage("1 = arrow shafts | 2 = short bow | 3 = long bow");
                c.sendMessage("Achey Logs: 1 = ogre arrow shafts | 2 = ogre composite bow");
            }
        }
    }
}
