public class ShopAssistant {
    public static final int PK_POINT_SHOP_ID = 60;

    private final client c;

    public ShopAssistant(client client) {
        this.c = client;
    }

    public static int getPkPointShopPrice(int itemID) {
        switch (itemID) {
            case 11912: return 35;
            case 11914: return 55;
            case 11906: return 60;
            case 11908: return 50;
            case 11915: return 45;
            case 11911: return 40;
            case 11962: return 75;
            case 11909: return 25;
            case 11907: return 50;
            case 11910: return 30;
            case 12012: return 10;
            case 12011: return 15;
            case 12010: return 20;
            case 12008: return 25;
            case 12006: return 35;
            case 12007: return 45;
            case 12013: return 60;
            case 773: return 100;
            case 11694: return 100;
            case 11696: return 95;
            case 11698: return 90;
            case 11700: return 85;
            default: return -1;
        }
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
            if (server.shopHandler.ShopItems[ShopID][i] > 0
                    || ShopStockRules.isStandardSlot(i, server.shopHandler.ShopItemsStandard[ShopID])) {
                c.outStream.writeWidgetQuantity(server.shopHandler.ShopItemsN[ShopID][i]);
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
        if (c.MyShopID == PK_POINT_SHOP_ID) {
            c.sendMessage("You cannot sell items to the PK point shop.");
            return false;
        }
        if (amount > 0 && itemID == (c.playerItems[fromSlot] - 1)) {
            if (server.shopHandler.ShopSModifier[c.MyShopID] > 1) {
                boolean IsIn = false;
                for (int i = 0; i < server.shopHandler.ShopItemsStandard[c.MyShopID]; i++) {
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
    public boolean buyItem(int itemID, int fromSlot, long amount) {
        if (amount > 0 && itemID == (server.shopHandler.ShopItems[c.MyShopID][fromSlot] - 1)) {
            if (amount > server.shopHandler.ShopItemsN[c.MyShopID][fromSlot]) {
                amount = server.shopHandler.ShopItemsN[c.MyShopID][fromSlot];
            }
            boolean isPkPointShop = c.MyShopID == PK_POINT_SHOP_ID;
            for (long i = amount; i > 0; i--) {
                int price = (int) Math.floor(c.GetItemShopValue(itemID, 0, fromSlot));
                if (price < 0) {
                    c.sendMessage("This item has no PK point price set.");
                    break;
                }

                ShopCurrency.PaymentPlan payment = null;
                if (isPkPointShop) {
                    if (c.pkpoints < price) {
                        c.sendMessage("You need " + price + " PK points to buy this item. You have "
                                + c.pkpoints + ".");
                        break;
                    }
                } else {
                    payment = ShopCurrency.planPayment(
                            getCurrencyAmount(ItemIDs.COINS),
                            getCurrencyAmount(ItemIDs.SILVER_COIN),
                            getCurrencyAmount(ItemIDs.BRONZE_COIN),
                            price);
                    if (payment == null) {
                        sendInsufficientCurrencyMessage(price);
                        break;
                    }
                }

                if (c.freeSlots() <= 0) {
                    c.sendMessage("Not enough space in your inventory.");
                    break;
                }

                if (isPkPointShop) {
                    c.pkpoints -= price;
                } else {
                    removeCurrency(ItemIDs.COINS, payment.goldCoins);
                    removeCurrency(ItemIDs.SILVER_COIN, payment.silverCoins);
                    removeCurrency(ItemIDs.BRONZE_COIN, payment.bronzeCoins);
                }
                c.addItem(itemID, 1);
                server.shopHandler.ShopItemsN[c.MyShopID][fromSlot] -= 1;
                server.shopHandler.ShopItemsDelay[c.MyShopID][fromSlot] = 0;
                if (!ShopStockRules.isStandardSlot(fromSlot,
                        server.shopHandler.ShopItemsStandard[c.MyShopID])) {
                    server.shopHandler.ShopItems[c.MyShopID][fromSlot] = 0;
                }
            }
            c.resetItems(3823);
            resetShop(c.MyShopID);
            UpdatePlayerShop();
            return true;
        }
        return false;
    }

    private long getCurrencyAmount(int itemId) {
        long amount = 0;
        for (int slot = 0; slot < c.playerItems.length; slot++) {
            if (c.playerItems[slot] == itemId + 1) {
                amount += c.playerItemsN[slot];
            }
        }
        return amount;
    }

    private void sendInsufficientCurrencyMessage(long goldPrice) {
        StringBuilder balances = new StringBuilder();
        appendCurrencyBalance(balances, getCurrencyAmount(ItemIDs.COINS), "gold coin");
        appendCurrencyBalance(balances, getCurrencyAmount(ItemIDs.SILVER_COIN), "silver coin");
        appendCurrencyBalance(balances, getCurrencyAmount(ItemIDs.BRONZE_COIN), "bronze coin");
        String price = ShopCurrency.formatPrice(goldPrice);
        c.sendMessage("Cost: " + price + ".");
        if (balances.length() == 0) {
            c.sendMessage("You don't have enough coins.");
            return;
        }
        c.sendMessage("Not enough coins. You have " + balances + ".");
    }

    private void appendCurrencyBalance(StringBuilder balances, long amount, String coinName) {
        if (amount <= 0) {
            return;
        }
        if (balances.length() > 0) {
            balances.append(", ");
        }
        balances.append(amount).append(" ").append(coinName);
        if (amount != 1) {
            balances.append("s");
        }
    }

    private void removeCurrency(int itemId, long amount) {
        for (int slot = 0; slot < c.playerItems.length && amount > 0; slot++) {
            if (c.playerItems[slot] == itemId + 1) {
                long toRemove = Math.min(amount, c.playerItemsN[slot]);
                c.deleteItem(itemId, slot, toRemove);
                amount -= toRemove;
            }
        }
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
    public boolean addShopItem(int itemID, long amount) {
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
