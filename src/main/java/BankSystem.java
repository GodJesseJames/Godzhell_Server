public class BankSystem {
    private final client player;

    public BankSystem(client player) {
        this.player = player;
    }

    static boolean isStackableBankItem(int bankItemId) {
        int itemId = bankItemId - 1;
        return itemId >= 0 && itemId < Item.itemStackable.length && Item.itemStackable[itemId];
    }

    public void fromBank(int itemID, int fromSlot, long amount) {
        if (amount > 0) {
            if (player.bankItems[fromSlot] > 0) {
                if (!player.takeAsNote) {
                    if (isStackableBankItem(player.bankItems[fromSlot])) {
                        if (player.bankItemsN[fromSlot] > amount) {
                            if (player.addItem((player.bankItems[fromSlot] - 1), amount)) {
                                player.bankItemsN[fromSlot] -= amount;
                                resetBank();
                                player.resetItems(5064);
                            }
                        } else {
                            if (player.addItem((player.bankItems[fromSlot] - 1), player.bankItemsN[fromSlot])) {
                                player.bankItems[fromSlot] = 0;
                                player.bankItemsN[fromSlot] = 0;
                                resetBank();
                                player.resetItems(5064);
                            }
                        }
                    } else {
                        while (amount > 0) {
                            if (player.bankItemsN[fromSlot] > 0) {
                                if (player.addItem((player.bankItems[fromSlot] - 1), 1)) {
                                    player.bankItemsN[fromSlot] += -1;
                                    amount--;
                                } else {
                                    amount = 0;
                                }
                            } else amount = 0;
                        }
                        resetBank();
                        player.resetItems(5064);
                    }
                }

                else if (player.takeAsNote && Item.itemIsNote[player.bankItems[fromSlot]]) {
                    //if (Item.itemStackable[player.bankItems[fromSlot]+1])
                    //{
                    if (player.bankItemsN[fromSlot] > amount) {
                        if (player.addItem(player.bankItems[fromSlot], amount)) {
                            player.bankItemsN[fromSlot] -= amount;
                            resetBank();
                            player.resetItems(5064);
                        }
                    } else {
                        if (player.addItem(player.bankItems[fromSlot], player.bankItemsN[fromSlot])) {
                            player.bankItems[fromSlot] = 0;
                            player.bankItemsN[fromSlot] = 0;
                            resetBank();
                            player.resetItems(5064);
                        }
                    }
                } else {
                    player.sendMessage("Item can't be drawn as note.");
                    if (isStackableBankItem(player.bankItems[fromSlot])) {
                        if (player.bankItemsN[fromSlot] > amount) {
                            if (player.addItem((player.bankItems[fromSlot] - 1), amount)) {
                                player.bankItemsN[fromSlot] -= amount;
                                resetBank();
                                player.resetItems(5064);
                            }
                        } else {
                            if (player.addItem((player.bankItems[fromSlot] - 1), player.bankItemsN[fromSlot])) {
                                player.bankItems[fromSlot] = 0;
                                player.bankItemsN[fromSlot] = 0;
                                resetBank();
                                player.resetItems(5064);
                            }
                        }
                    } else {
                        while (amount > 0) {
                            if (player.bankItemsN[fromSlot] > 0) {
                                if (player.addItem((player.bankItems[fromSlot] - 1), 1)) {
                                    player.bankItemsN[fromSlot] += -1;
                                    amount--;
                                } else {
                                    amount = 0;
                                }
                            } else amount = 0;
                        }
                        resetBank();
                        player.resetItems(5064);
                    }
                }
            }
        }
    }

    public boolean depositInventory() {
        if (!player.IsBanking) {
            return false;
        }

        boolean deposited = false;
        for (int slot = 0; slot < player.playerItems.length; slot++) {
            if (player.playerItems[slot] <= 0 || player.playerItemsN[slot] <= 0) {
                continue;
            }

            int itemId = player.playerItems[slot] - 1;
            if (itemId < 0 || itemId >= Item.itemIsNote.length || itemId >= Item.itemStackable.length) {
                continue;
            }
            deposited |= bankItem(itemId, slot, player.playerItemsN[slot]);
        }
        return deposited;
    }

    public boolean depositEquipment() {
        if (!player.IsBanking) {
            return false;
        }

        boolean deposited = false;
        for (int slot = 0; slot < player.playerEquipment.length; slot++) {
            int itemId = player.playerEquipment[slot];
            if (itemId < 0 || itemId >= Item.itemIsNote.length || itemId >= Item.itemStackable.length) {
                continue;
            }

            long amount = player.playerEquipmentN[slot] > 0 ? player.playerEquipmentN[slot] : 1;
            if (bankEquippedItem(itemId, amount)) {
                player.deleteequiment(itemId, slot);
                deposited = true;
            }
        }
        if (deposited) {
            resetBank();
        }
        return deposited;
    }

    private boolean bankEquippedItem(int itemId, long amount) {
        int bankItemId = itemId + 1;
        int firstEmptySlot = -1;
        int bankSlot = -1;
        for (int slot = 0; slot < player.playerBankSize; slot++) {
            if (player.bankItems[slot] == bankItemId) {
                bankSlot = slot;
                break;
            }
            if (player.bankItems[slot] <= 0 && firstEmptySlot < 0) {
                firstEmptySlot = slot;
            }
        }

        if (bankSlot < 0) {
            bankSlot = firstEmptySlot;
        }
        if (bankSlot < 0) {
            player.sendMessage("Bank full!");
            return false;
        }

        long currentAmount = player.bankItems[bankSlot] == bankItemId ? player.bankItemsN[bankSlot] : 0;
        if (currentAmount < 0 || amount <= 0 || amount > player.maxItemAmount - currentAmount) {
            player.sendMessage("Bank full!");
            return false;
        }

        player.bankItems[bankSlot] = bankItemId;
        player.bankItemsN[bankSlot] = currentAmount + amount;
        return true;
    }

    public boolean bankItem(int itemID, int fromSlot, long amount) {
        if (player.playerItemsN[fromSlot] <= 0) {
            return false;
        }
        if (!Item.itemIsNote[player.playerItems[fromSlot] - 1]) {
            if (player.playerItems[fromSlot] <= 0) {
                return false;
            }
            if (Item.itemStackable[player.playerItems[fromSlot] - 1] || player.playerItemsN[fromSlot] > 1) {
                int toBankSlot = 0;
                boolean alreadyInBank = false;
                for (int i = 0; i < player.playerBankSize; i++) {
                    if (player.bankItems[i] == player.playerItems[fromSlot]) {
                        if (player.playerItemsN[fromSlot] < amount)
                            amount = player.playerItemsN[fromSlot];
                        alreadyInBank = true;
                        toBankSlot = i;
                        i = player.playerBankSize + 1;
                    }
                }

                if (!alreadyInBank && freeBankSlots() > 0) {
                    for (int i = 0; i < player.playerBankSize; i++) {
                        if (player.bankItems[i] <= 0) {
                            toBankSlot = i;
                            i = player.playerBankSize + 1;
                        }
                    }
                    player.bankItems[toBankSlot] = player.playerItems[fromSlot];
                    if (player.playerItemsN[fromSlot] < amount) {
                        amount = player.playerItemsN[fromSlot];
                    }
                    if ((player.bankItemsN[toBankSlot] + amount) <= player.maxItemAmount && (player.bankItemsN[toBankSlot] + amount) > -1) {
                        player.bankItemsN[toBankSlot] += amount;
                    } else {
                        player.sendMessage("Bank full!");
                        return false;
                    }
                    player.deleteItem((player.playerItems[fromSlot] - 1), fromSlot, amount);
                    player.resetItems(5064);
                    resetBank();
                    return true;
                } else if (alreadyInBank) {
                    if ((player.bankItemsN[toBankSlot] + amount) <= player.maxItemAmount && (player.bankItemsN[toBankSlot] + amount) > -1) {
                        player.bankItemsN[toBankSlot] += amount;
                    } else {
                        player.sendMessage("Bank full!");
                        return false;
                    }
                    player.deleteItem((player.playerItems[fromSlot] - 1), fromSlot, amount);
                    player.resetItems(5064);
                    resetBank();
                    return true;
                } else {
                    player.sendMessage("Bank full!");
                    return false;
                }
            } else {
                itemID = player.playerItems[fromSlot];
                int toBankSlot = 0;
                boolean alreadyInBank = false;
                for (int i = 0; i < player.playerBankSize; i++) {
                    if (player.bankItems[i] == player.playerItems[fromSlot]) {
                        alreadyInBank = true;
                        toBankSlot = i;
                        i = player.playerBankSize + 1;
                    }
                }
                if (!alreadyInBank && freeBankSlots() > 0) {
                    for (int i = 0; i < player.playerBankSize; i++) {
                        if (player.bankItems[i] <= 0) {
                            toBankSlot = i;
                            i = player.playerBankSize + 1;
                        }
                    }
                    int firstPossibleSlot = 0;
                    boolean itemExists = false;
                    while (amount > 0) {
                        itemExists = false;
                        for (int i = firstPossibleSlot; i < player.playerItems.length; i++) {
                            if ((player.playerItems[i]) == itemID) {
                                firstPossibleSlot = i;
                                itemExists = true;
                                i = 30;
                            }
                        }
                        if (itemExists) {
                            player.bankItems[toBankSlot] = player.playerItems[firstPossibleSlot];
                            player.bankItemsN[toBankSlot] += 1;
                            player.deleteItem((player.playerItems[firstPossibleSlot] - 1), firstPossibleSlot, 1);
                            amount--;
                        } else {
                            amount = 0;
                        }
                    }
                    player.resetItems(5064);
                    resetBank();
                    return true;
                } else if (alreadyInBank) {
                    int firstPossibleSlot = 0;
                    boolean itemExists = false;
                    while (amount > 0) {
                        itemExists = false;
                        for (int i = firstPossibleSlot; i < player.playerItems.length; i++) {
                            if ((player.playerItems[i]) == itemID) {
                                firstPossibleSlot = i;
                                itemExists = true;
                                i = 30;
                            }
                        }
                        if (itemExists) {
                            player.bankItemsN[toBankSlot] += 1;
                            player.deleteItem((player.playerItems[firstPossibleSlot] - 1), firstPossibleSlot, 1);
                            amount--;
                        } else {
                            amount = 0;
                        }
                    }
                    player.resetItems(5064);
                    resetBank();
                    return true;
                } else {
                    player.sendMessage("Bank full!");
                    return false;
                }
            }
        } else if (Item.itemIsNote[player.playerItems[fromSlot] - 1] && !Item.itemIsNote[player.playerItems[fromSlot] - 2]) {
            if (player.playerItems[fromSlot] <= 0) {
                return false;
            }
            if (Item.itemStackable[player.playerItems[fromSlot] - 1] || player.playerItemsN[fromSlot] > 1) {
                int toBankSlot = 0;
                boolean alreadyInBank = false;
                for (int i = 0; i < player.playerBankSize; i++) {
                    if (player.bankItems[i] == (player.playerItems[fromSlot] - 1)) {
                        if (player.playerItemsN[fromSlot] < amount)
                            amount = player.playerItemsN[fromSlot];
                        alreadyInBank = true;
                        toBankSlot = i;
                        i = player.playerBankSize + 1;
                    }
                }

                if (!alreadyInBank && freeBankSlots() > 0) {
                    for (int i = 0; i < player.playerBankSize; i++) {
                        if (player.bankItems[i] <= 0) {
                            toBankSlot = i;
                            i = player.playerBankSize + 1;
                        }
                    }
                    player.bankItems[toBankSlot] = (player.playerItems[fromSlot] - 1);
                    if (player.playerItemsN[fromSlot] < amount) {
                        amount = player.playerItemsN[fromSlot];
                    }
                    if ((player.bankItemsN[toBankSlot] + amount) <= player.maxItemAmount && (player.bankItemsN[toBankSlot] + amount) > -1) {
                        player.bankItemsN[toBankSlot] += amount;
                    } else {
                        return false;
                    }
                    player.deleteItem((player.playerItems[fromSlot] - 1), fromSlot, amount);
                    player.resetItems(5064);
                    resetBank();
                    return true;
                } else if (alreadyInBank) {
                    if ((player.bankItemsN[toBankSlot] + amount) <= player.maxItemAmount && (player.bankItemsN[toBankSlot] + amount) > -1) {
                        player.bankItemsN[toBankSlot] += amount;
                    } else {
                        return false;
                    }
                    player.deleteItem((player.playerItems[fromSlot] - 1), fromSlot, amount);
                    player.resetItems(5064);
                    resetBank();
                    return true;
                } else {
                    player.sendMessage("Bank full!");
                    return false;
                }
            } else {
                itemID = player.playerItems[fromSlot];
                int toBankSlot = 0;
                boolean alreadyInBank = false;
                for (int i = 0; i < player.playerBankSize; i++) {
                    if (player.bankItems[i] == (player.playerItems[fromSlot] - 1)) {
                        alreadyInBank = true;
                        toBankSlot = i;
                        i = player.playerBankSize + 1;
                    }
                }
                if (!alreadyInBank && freeBankSlots() > 0) {
                    for (int i = 0; i < player.playerBankSize; i++) {
                        if (player.bankItems[i] <= 0) {
                            toBankSlot = i;
                            i = player.playerBankSize + 1;
                        }
                    }
                    int firstPossibleSlot = 0;
                    boolean itemExists = false;
                    while (amount > 0) {
                        itemExists = false;
                        for (int i = firstPossibleSlot; i < player.playerItems.length; i++) {
                            if ((player.playerItems[i]) == itemID) {
                                firstPossibleSlot = i;
                                itemExists = true;
                                i = 30;
                            }
                        }
                        if (itemExists) {
                            player.bankItems[toBankSlot] = (player.playerItems[firstPossibleSlot] - 1);
                            player.bankItemsN[toBankSlot] += 1;
                            player.deleteItem((player.playerItems[firstPossibleSlot] - 1), firstPossibleSlot, 1);
                            amount--;
                        } else {
                            amount = 0;
                        }
                    }
                    player.resetItems(5064);
                    resetBank();
                    return true;
                } else if (alreadyInBank) {
                    int firstPossibleSlot = 0;
                    boolean itemExists = false;
                    while (amount > 0) {
                        itemExists = false;
                        for (int i = firstPossibleSlot; i < player.playerItems.length; i++) {
                            if ((player.playerItems[i]) == itemID) {
                                firstPossibleSlot = i;
                                itemExists = true;
                                i = 30;
                            }
                        }
                        if (itemExists) {
                            player.bankItemsN[toBankSlot] += 1;
                            player.deleteItem((player.playerItems[firstPossibleSlot] - 1), firstPossibleSlot, 1);
                            amount--;
                        } else {
                            amount = 0;
                        }
                    }
                    player.resetItems(5064);
                    resetBank();
                    return true;
                } else {
                    player.sendMessage("Bank full!");
                    return false;
                }
            }
        } else {
            player.sendMessage("Item not supported " + (player.playerItems[fromSlot] - 1));
            return false;
        }
    }

    public void resetBank() {
        player.getPlayerAssistant().resetBank();
    }

    public int freeBankSlots() {
        int freeS = 0;
        for (int i = 0; i < player.playerBankSize; i++) {
            if (player.bankItems[i] <= 0) {
                freeS++;
            }
        }
        return freeS;
    }

    public void moveBankItems(int from, int to) {
        if (from >= 0 && to >= 0 && from < player.playerBankSize && to < player.playerBankSize) {
            int item = player.bankItems[from];
            long amount = player.bankItemsN[from];

            player.bankItems[from] = player.bankItems[to];
            player.bankItemsN[from] = player.bankItemsN[to];
            player.bankItems[to] = item;
            player.bankItemsN[to] = amount;
        }
        resetBank();
    }

    public void rearrangeBank() { //this fills up the empty spots
        int totalItems = 0;
        int highestSlot = 0;
        for (int i = 0; i < player.playerBankSize; i++) {
            if (player.bankItems[i] != 0) {
                totalItems++;
                if (highestSlot <= i) highestSlot = i;
            }
        }

        for (int i = 0; i <= highestSlot; i++) {
            if (player.bankItems[i] == 0) {
                boolean stop = false;

                for (int k = i; k <= highestSlot; k++) {
                    if (player.bankItems[k] != 0 && !stop) {
                        int spots = k - i;
                        for (int j = k; j <= highestSlot; j++) {
                            player.bankItems[j - spots] = player.bankItems[j];
                            player.bankItemsN[j - spots] = player.bankItemsN[j];
                            stop = true;
                            player.bankItems[j] = 0;
                            player.bankItemsN[j] = 0;
                        }
                    }
                }
            }
        }

        int totalItemsAfter = 0;
        for (int i = 0; i < player.playerBankSize; i++) {
            if (player.bankItems[i] != 0) {
                totalItemsAfter++;
            }
        }

        if (totalItems != totalItemsAfter) player.getPlayerAssistant().sendLogoutFrame(); //disconnects when duping
    }

    public void openUpBank() {
        //if(getBankPin().getFullPin().equalsIgnoreCase("")){
        //getBankPin().open();
        //        return;
        //}
        if (player.outStream != null) {
            player.resetItems(5064);
            rearrangeBank();
            resetBank();
            //resetTempItems();
            player.getPlayerAssistant().sendFrame248(5292, 5063);
            player.IsBanking = true;
        }
    }
}