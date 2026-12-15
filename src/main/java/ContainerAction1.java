public class ContainerAction1 implements PacketType{
    @Override
    public void processPacket (client c, int packetType, int packetSize) {
        int interfaceID = c.inStream.readUnsignedWordA();
        int removeSlot = c.inStream.readUnsignedWordA();
        int removeID = c.inStream.readUnsignedWordA();
        if (interfaceID == SmeltingSelection.MAKE_INTERFACE_ITEMS_ID) {
            c.getSmithing().handleMakeInterfaceItem(removeSlot, removeID);
            return;
        }
        switch (interfaceID) {
            case 1119:
            case 1120:
            case 1121:
            case 1122:
            case 1123:
                Smithing.readInput(c.playerLevel[c.playerSmithing],
                        Integer.toString(removeID), c, 1);
                break;
        }
        if (interfaceID == 1688) {
            if (c.playerEquipment[removeSlot] == removeID) {
                c.remove(removeID , removeSlot);
            }
        } else if (interfaceID == 5064) { //remove from bag to bank
            c.bankItem(removeID , removeSlot, 1);
        } else if (interfaceID == 5382) { //remove from bank
            c.fromBank(removeID , removeSlot, 1);
        } else if (interfaceID == 3322) { //remove from bag to trade window
            if(removeID == 6556 || c.isUntradable(removeID))
            {
                c.sendMessage("You cannot trade this item.");
                if(c.foundz[3] == 0){
                }
            } else{
                c.getTrade().tradeItem(removeID , removeSlot, 1);}
        } else if (interfaceID == 3415) { //remove from trade window
            c.getTrade().fromTrade(removeID, removeSlot, 1);
        } else if (interfaceID == 3823) { //Show value to sell items
            if (c.MyShopID == ShopAssistant.PK_POINT_SHOP_ID) {
                c.sendMessage("You cannot sell items to the PK point shop.");
            } else if (Item.itemSellable[removeID] == false) {
                c.sendMessage("I cannot sell "+c.GetItemName(removeID)+".");
            } else {
                boolean IsIn = false;
                if (server.shopHandler.ShopSModifier[c.MyShopID] > 1) {
                    for (int j = 0; j < server.shopHandler.ShopItemsStandard[c.MyShopID]; j++) {
                        if (removeID == (server.shopHandler.ShopItems[c.MyShopID][j] - 1)) {
                            IsIn = true;
                            break;
                        }
                    }
                } else {
                    IsIn = true;
                }
                if (IsIn == false) {
                    c.sendMessage("You cannot sell "+c.GetItemName(removeID)+" in this store.");
                } else {
                    int ShopValue = (int)Math.floor(c.GetItemShopValue(removeID, 1, removeSlot));
                    String ShopAdd = "";
                    if (ShopValue <= 1)
                    {
                        ShopValue = (int)Math.floor(c.GetItemShopValue(removeID, 0, removeSlot));
                    }
                    if (ShopValue >= 1000 && ShopValue < 1000000) {
                        ShopAdd = " (" + (ShopValue / 1000) + "K)";
                    } else if (ShopValue >= 1000000) {
                        ShopAdd = " (" + (ShopValue / 1000000) + " million)";
                    }
                    c.sendMessage(c.GetItemName(removeID)+": shop will buy for "+ShopValue+"Coins"+ShopAdd);
                }
            }
        } else if (interfaceID == 3900) { //Show value to buy items
            int ShopValue = (int) Math.floor(c.GetItemShopValue(removeID, 0, removeSlot));
            if (c.MyShopID == ShopAssistant.PK_POINT_SHOP_ID) {
                if (ShopValue < 0) {
                    c.sendMessage(c.GetItemName(removeID) + " has no PK point price set.");
                } else {
                    c.sendMessage(c.GetItemName(removeID) + ": currently costs " + ShopValue
                            + " PK point" + (ShopValue == 1 ? "." : "s."));
                }
            } else {
                String ShopAdd = "";
                if (ShopValue >= 1000 && ShopValue < 1000000) {
                    ShopAdd = " (" + (ShopValue / 1000) + "K)";
                } else if (ShopValue >= 1000000) {
                    ShopAdd = " (" + (ShopValue / 1000000) + " million)";
                }
                String[] priceLines = ShopCurrency.formatPriceLines((long) Math.floor(ShopValue));
                c.sendMessage(c.GetItemName(removeID) + ": currently costs " + priceLines[0] + ShopAdd);
                c.sendMessage(priceLines[1]);
            }
        }
    }
}
