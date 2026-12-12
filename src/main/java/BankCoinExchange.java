final class BankCoinExchange {
    private BankCoinExchange() {
    }

    static boolean exchange(client player, int itemId, int itemSlot, int objectId) {
        if (!isBankBooth(objectId)
                || (itemId != ItemIDs.BRONZE_COIN && itemId != ItemIDs.SILVER_COIN)) {
            return false;
        }
        if (itemSlot < 0 || itemSlot >= player.playerItems.length
                || player.playerItems[itemSlot] != itemId + 1) {
            return true;
        }

        long availableCoins = getInventoryAmount(player, itemId);
        ShopCurrency.ExchangePlan plan = ShopCurrency.planExchange(itemId, availableCoins);
        if (plan == null) {
            String coinName = itemId == ItemIDs.BRONZE_COIN ? "bronze" : "silver";
            String outputName = itemId == ItemIDs.BRONZE_COIN ? "silver" : "gold";
            player.sendMessage("You need " + ShopCurrency.coinsPerExchange(itemId) + " " + coinName
                    + " coins to exchange for 1 " + outputName + " coin.");
            return true;
        }

        int outputSlot = player.getItemSlot(plan.outputItemId);
        if (!canAddOutput(player, plan, outputSlot)) {
            player.sendMessage("You don't have enough inventory space to exchange those coins.");
            return true;
        }

        if (outputSlot >= 0 || player.freeSlots() > 0) {
            if (!player.addItem(plan.outputItemId, plan.outputCoins)) {
                return true;
            }
            removeInventoryAmount(player, plan.inputItemId, plan.inputCoins);
        } else {
            removeInventoryAmount(player, plan.inputItemId, plan.inputCoins);
            if (!player.addItem(plan.outputItemId, plan.outputCoins)) {
                player.addItem(plan.inputItemId, plan.inputCoins);
                player.sendMessage("You don't have enough inventory space to exchange those coins.");
                return true;
            }
        }

        String inputName = itemId == ItemIDs.BRONZE_COIN ? "bronze coin" : "silver coin";
        String outputName = itemId == ItemIDs.BRONZE_COIN ? "silver coin" : "gold coin";
        player.sendMessage("You exchange " + plan.inputCoins + " " + pluralize(inputName, plan.inputCoins)
                + " for " + plan.outputCoins + " " + pluralize(outputName, plan.outputCoins) + ".");
        return true;
    }

    private static boolean canAddOutput(client player, ShopCurrency.ExchangePlan plan, int outputSlot) {
        if (plan.outputCoins > player.maxItemAmount) {
            return false;
        }
        if (outputSlot >= 0) {
            long currentAmount = player.playerItemsN[outputSlot];
            return currentAmount >= 0 && currentAmount <= player.maxItemAmount
                    && plan.outputCoins <= player.maxItemAmount - currentAmount;
        }
        return player.freeSlots() > 0 || willFreeInputSlot(player, plan);
    }

    private static boolean willFreeInputSlot(client player, ShopCurrency.ExchangePlan plan) {
        long remaining = plan.inputCoins;
        boolean freedSlot = false;
        for (int slot = 0; slot < player.playerItems.length && remaining > 0; slot++) {
            if (player.playerItems[slot] != plan.inputItemId + 1 || player.playerItemsN[slot] <= 0) {
                continue;
            }
            if (remaining < player.playerItemsN[slot]) {
                return freedSlot;
            }
            remaining -= player.playerItemsN[slot];
            freedSlot = true;
            if (remaining == 0) {
                return true;
            }
        }
        return freedSlot && remaining == 0;
    }

    private static long getInventoryAmount(client player, int itemId) {
        long amount = 0;
        for (int slot = 0; slot < player.playerItems.length; slot++) {
            if (player.playerItems[slot] == itemId + 1 && player.playerItemsN[slot] > 0) {
                long slotAmount = player.playerItemsN[slot];
                if (slotAmount > Long.MAX_VALUE - amount) {
                    return Long.MAX_VALUE;
                }
                amount += slotAmount;
            }
        }
        return amount;
    }

    private static void removeInventoryAmount(client player, int itemId, long amount) {
        for (int slot = 0; slot < player.playerItems.length && amount > 0; slot++) {
            if (player.playerItems[slot] == itemId + 1 && player.playerItemsN[slot] > 0) {
                long toRemove = Math.min(amount, player.playerItemsN[slot]);
                if (player.deleteItem(itemId, slot, toRemove)) {
                    amount -= toRemove;
                }
            }
        }
    }

    private static String pluralize(String coinName, long amount) {
        return amount == 1 ? coinName : coinName + "s";
    }

    private static boolean isBankBooth(int objectId) {
        switch (objectId) {
            case ObjectIDs.BANK_BOOTH:
            case ObjectIDs.BANK_BOOTH_2:
            case ObjectIDs.BANK_BOOTH_3:
            case ObjectIDs.BANK_BOOTH_4:
            case ObjectIDs.BANK_BOOTH_5:
            case ObjectIDs.BANK_BOOTH_6:
            case ObjectIDs.BANK_BOOTH_7:
            case ObjectIDs.BANK_BOOTH_8:
            case ObjectIDs.BANK_BOOTH_9:
            case ObjectIDs.BANK_BOOTH_10:
            case ObjectIDs.BANK_BOOTH_11:
            case ObjectIDs.BANK_BOOTH_12:
            case ObjectIDs.BANK_BOOTH_13:
            case ObjectIDs.BANK_BOOTH_14:
                return true;
            default:
                return false;
        }
    }
}