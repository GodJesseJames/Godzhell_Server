public class ShopAssistant {
    private final client c;

    public ShopAssistant(client client) {
        this.c = client;
    }

    public void openUpShop(int ShopID) {
        c.sendFrame126(server.shopHandler.ShopName[ShopID], 3901);
        c.sendFrame248(3824, 3822);
        c.resetItems(3823);
        resetShop(ShopID);
        c.IsShopping = true;
        c.MyShopID = ShopID;
    }
    public void process() {
        //check shopping
        if (c.WanneShop > 0) {
            if (c.GoodDistance(c.skillX, c.skillY, c.absX, c.absY, 1) == true) {
                c.getShops().openUpShop(c.WanneShop);
                c.WanneShop = 0;
            }
        }
    }
    public void resetShop(int ShopID) {
        int TotalItems = 0;
        for (int i = 0; i < server.shopHandler.MaxShopItems; i++) {
            if (server.shopHandler.ShopItems[ShopID][i] > 0) {
                TotalItems++;
            }
        }
        if (TotalItems > server.shopHandler.MaxShopItems) {
            TotalItems = server.shopHandler.MaxShopItems;
        }
        c.outStream.createFrameVarSizeWord(53);
        c.outStream.writeWord(3900);
        c.outStream.writeWord(TotalItems);
        int TotalCount = 0;
        for (int i = 0; i < server.shopHandler.ShopItems.length; i++) {
            if (server.shopHandler.ShopItems[ShopID][i] > 0 || i <= server.shopHandler.ShopItemsStandard[ShopID]) {
                if (server.shopHandler.ShopItemsN[ShopID][i] > 254) {
                    c.outStream.writeByte(255); 						// item's stack count. if over 254, write byte 255
                    c.outStream.writeDWord_v2(server.shopHandler.ShopItemsN[ShopID][i]);	// and then the real value with writeDWord_v2
                } else {
                    c.outStream.writeByte(server.shopHandler.ShopItemsN[ShopID][i]);
                }
                if (server.shopHandler.ShopItems[ShopID][i] > 20000 || server.shopHandler.ShopItems[ShopID][i] < 0) {
                    server.shopHandler.ShopItems[ShopID][i] = 20000;
                }
                c.outStream.writeWordBigEndianA(server.shopHandler.ShopItems[ShopID][i]); //item id
                TotalCount++;
            }
            if (TotalCount > TotalItems) {
                break;
            }
        }
        c.outStream.endFrameVarSizeWord();
    }
    public boolean sellItem(int itemID, int fromSlot, long amount) {
        if (amount > 0 && itemID == (c.playerItems[fromSlot] - 1)) {
            if (server.shopHandler.ShopSModifier[c.MyShopID] > 1) {
                boolean IsIn = false;
                for (int i = 0; i <= server.shopHandler.ShopItemsStandard[c.MyShopID]; i++) {
                    if (itemID == (server.shopHandler.ShopItems[c.MyShopID][i] - 1)) {
                        IsIn = true;
                        break;
                    }
                }
                if (IsIn == false) {
                    c.sendMessage("You cannot sell "+c.GetItemName(itemID)+" in this store.");
                    return false;
                }
            }
            if (Item.itemSellable[(c.playerItems[fromSlot] - 1)] == false) {
                c.sendMessage("I cannot sell "+c.GetItemName(itemID)+".");
                return false;
            }
            if (amount > c.playerItemsN[fromSlot] && (Item.itemIsNote[(c.playerItems[fromSlot] - 1)] == true || Item.itemStackable[(c.playerItems[fromSlot] - 1)] == true)) {
                amount = c.playerItemsN[fromSlot];
            } else if (amount > c.GetXItemsInBag(itemID) && Item.itemIsNote[(c.playerItems[fromSlot] - 1)] == false && Item.itemStackable[(c.playerItems[fromSlot] - 1)] == false) {
                amount = c.GetXItemsInBag(itemID);
            }
            double ShopValue;
            double TotPrice;
            int TotPrice2;
            int Overstock;
            for (long i = amount; i > 0; i--) {
                TotPrice2 = (int)Math.floor(c.GetItemShopValue(itemID, 1, fromSlot));
                if (c.freeSlots() > 0) {
                    if (Item.itemIsNote[itemID] == false) {
                        c.deleteItem(itemID, c.GetItemSlot(itemID), 1);
                    } else {
                        c.deleteItem(itemID, fromSlot, 1);
                    }
                    c.addItem(ItemIDs.COINS, TotPrice2);
                    addShopItem(itemID, 1);
                } else {
                    c.sendMessage("Not enough space in your inventory.");
                    break;
                }
            }
            c.resetItems(3823);
            resetShop(c.MyShopID);
            UpdatePlayerShop();
            return true;
        }
        return true;
    }
    public boolean buyItem(int itemID, int fromSlot, int amount) {
        if (amount > 0 && itemID == (server.shopHandler.ShopItems[c.MyShopID][fromSlot] - 1)) {
            if (amount > server.shopHandler.ShopItemsN[c.MyShopID][fromSlot]) {
                amount = server.shopHandler.ShopItemsN[c.MyShopID][fromSlot];
            }
            double ShopValue;
            double TotPrice;
            int TotPrice2;
            int Overstock;
            int Slot = 0;
            for (int i = amount; i > 0; i--) {
                TotPrice2 = (int)Math.floor(c.GetItemShopValue(itemID, 0, fromSlot));
                Slot = c.GetItemSlot(ItemIDs.COINS);
                if (Slot == -1) {
                    c.sendMessage("You don't have enough coins.");
                    break;
                }
                if(TotPrice2 <= 1)
                {
                    TotPrice2 = (int)Math.floor(c.GetItemShopValue(itemID, 0, fromSlot));
                }
                if (c.playerItemsN[Slot] >= TotPrice2) {
                    if (c.freeSlots() > 0) {
                        c.deleteItem(ItemIDs.COINS, c.GetItemSlot(ItemIDs.COINS), TotPrice2);
                        c.addItem(itemID, 1);
                        server.shopHandler.ShopItemsN[c.MyShopID][fromSlot] -= 1;
                        server.shopHandler.ShopItemsDelay[c.MyShopID][fromSlot] = 0;
                        if ((fromSlot + 1) > server.shopHandler.ShopItemsStandard[c.MyShopID]) {
                            server.shopHandler.ShopItems[c.MyShopID][fromSlot] = 0;
                        }
                    } else {
                        c.sendMessage("Not enough space in your inventory.");
                        break;
                    }
                } else {
                    c.sendMessage("You don't have enough coins.");
                    break;
                }
            }
            c.resetItems(3823);
            resetShop(c.MyShopID);
            UpdatePlayerShop();
            return true;
        }
        return false;
    }
    public void UpdatePlayerShop() {
        for (int i = 1; i < PlayerHandler.maxPlayers; i++) {
            if (PlayerHandler.players[i] != null) {
                if (PlayerHandler.players[i].IsShopping == true && PlayerHandler.players[i].MyShopID == c.MyShopID && i != c.playerId) {
                    PlayerHandler.players[i].UpdateShop = true;
                }
            }
        }
    }
    public boolean addShopItem(int itemID, int amount) {
        boolean Added = false;
        if (amount <= 0) {
            return false;
        }
        if (Item.itemIsNote[itemID] == true) {
            itemID = c.GetUnnotedItem(itemID);
        }
        for (int i = 0; i < server.shopHandler.ShopItems.length; i++) {
            if ((server.shopHandler.ShopItems[c.MyShopID][i] - 1) == itemID) {
                server.shopHandler.ShopItemsN[c.MyShopID][i] += amount;
                Added = true;
            }
        }
        if (Added == false) {
            for (int i = 0; i < server.shopHandler.ShopItems.length; i++) {
                if (server.shopHandler.ShopItems[c.MyShopID][i] == 0) {
                    server.shopHandler.ShopItems[c.MyShopID][i] = (itemID + 1);
                    server.shopHandler.ShopItemsN[c.MyShopID][i] = amount;
                    server.shopHandler.ShopItemsDelay[c.MyShopID][i] = 0;
                    break;
                }
            }
        }
        return true;
    }
}
