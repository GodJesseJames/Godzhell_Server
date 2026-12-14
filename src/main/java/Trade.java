import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Trade {
    private final client player;

    public Trade(client player) {
        this.player = player;
    }

    public int freeTradeSlots() {
        int freeSlots = 0;
        for (int i = 0; i < player.playerTItems.length; i++) {
            if (player.playerTItems[i] <= 0) {
                freeSlots++;
            }
        }
        return freeSlots;
    }

    static boolean isOfferEditable(int tradeStatus) {
        return tradeStatus == 2;
    }

    public void process() {
        if (player.tradeRequest > 0 && PlayerHandler.players[player.tradeRequest] != null) {
            player.sendMessage(PlayerHandler.players[player.tradeRequest].playerName + ":tradereq:");
            player.tradeRequest = 0;
        }
        if (player.tradeOtherDeclined == true) {
            if (PlayerHandler.players[player.tradeWith] != null) {
                player.sendMessage(PlayerHandler.players[player.tradeWith].playerName + " declined the trade.");
            } else {
                player.sendMessage("Other player declined the trade.");
            }
            player.RemoveAllWindows();
            DeclineTrade();
            player.tradeOtherDeclined = false;
        }
        if (player.tradeWaitingTime > 0) {
            player.tradeWaitingTime--;
            if (player.tradeWaitingTime <= 0) {
                player.sendMessage("Trade request suspended.");
                resetTrade();
            }
        }
        if (player.AntiTradeScam == true) {
            player.sendFrame126("", 3431);
            player.AntiTradeScam = false;
        }
        if (player.tradeWith > 0) {
            if (PlayerHandler.players[player.tradeWith] != null) {
                if (player.tradeStatus == 5) {
                    if (PlayerHandler.players[player.tradeWith].TradeConfirmed == true) {
                        PlayerHandler.players[player.tradeWith].tradeStatus = 5;
                    }
                    resetTrade();
                } else {
                    int otherStatus = PlayerHandler.players[player.tradeWith].tradeStatus;

                    if (otherStatus == 1) {
                        PlayerHandler.players[player.tradeWith].tradeStatus = 2;
                        player.tradeStatus = 2;
                        AcceptTrade();
                        PlayerHandler.players[player.tradeWith].tradeWaitingTime = 0;
                        player.tradeWaitingTime = 0;
                    } else if (otherStatus == 3) {
                        if (player.tradeStatus == 2) {
                            player.sendFrame126("Other player has accepted.", 3431);
                        } else if (player.tradeStatus == 3) {
                            TradeGoConfirm();
                        }
                    } else if (otherStatus == 4) {
                        if (player.tradeStatus == 3) {
                            player.sendFrame126("Other player has accepted.", 3535);
                        } else if (player.tradeStatus == 4) {
                            ConfirmTrade();
                            if (PlayerHandler.players[player.tradeWith].TradeConfirmed == true) {
                                PlayerHandler.players[player.tradeWith].tradeStatus = 5;
                            }
                        }
                    }
                    if (player.tradeUpdateOther == true) {
                        player.resetOTItems(3416);
                        player.tradeUpdateOther = false;
                    }
                }
            } else {
                resetTrade();
            }
        }
        if (player.WanneTrade == 1) {
            if (player.WanneTradeWith > PlayerHandler.maxPlayers) {
                resetTrade();
            } else if (PlayerHandler.players[player.WanneTradeWith] != null) {
                if (player.GoodDistance2(player.absX, player.absY,
                        PlayerHandler.players[player.WanneTradeWith].absX,
                        PlayerHandler.players[player.WanneTradeWith].absY, 1)
                        == true) {
                    int firstStatus = PlayerHandler.players[player.WanneTradeWith].tradeStatus;
                    int secondStatus = player.tradeStatus;

                    if (firstStatus <= 0 && secondStatus <= 0
                            && PlayerHandler.players[player.WanneTradeWith].tradeWaitingTime == 0) {
                        player.tradeWith = player.WanneTradeWith;
                        player.tradeWaitingTime = 40;
                        PlayerHandler.players[player.tradeWith].tradeRequest = player.playerId;
                        player.sendMessage("Sending trade request...");
                    } else if (firstStatus <= 0 && secondStatus <= 0
                            && PlayerHandler.players[player.WanneTradeWith].tradeWaitingTime > 0) {
                        player.tradeWith = player.WanneTradeWith;
                        player.tradeStatus = 1;
                        AcceptTrade();
                    }
                    player.WanneTrade = 0;
                    player.WanneTradeWith = 0;
                }
            } else {
                resetTrade();
            }
        }
        if (player.WanneTrade == 2) {
            try {
                if (player.WanneTradeWith > PlayerHandler.maxPlayers) {
                    resetTrade();
                } else if (PlayerHandler.players[player.WanneTradeWith] != null) {
                    if (player.GoodDistance2(player.absX, player.absY,
                            PlayerHandler.players[player.WanneTradeWith].absX,
                            PlayerHandler.players[player.WanneTradeWith].absY, 1)
                            == true) {
                        if (PlayerHandler.players[player.WanneTradeWith].tradeWith == player.playerId
                                && PlayerHandler.players[player.WanneTradeWith].tradeWaitingTime > 0) {
                            player.tradeWith = player.WanneTradeWith;
                            player.tradeStatus = 1;
                            AcceptTrade();
                        } else {
                            player.tradeWith = player.WanneTradeWith;
                            player.tradeWaitingTime = 40;
                            PlayerHandler.players[player.tradeWith].tradeRequest = player.playerId;
                            player.sendMessage("Sending trade request...");
                        }
                        player.WanneTrade = 0;
                        player.WanneTradeWith = 0;
                    }
                } else {
                    resetTrade();
                }
            } catch (Exception e) {
                player.sendMessage("");
            }
        }
    }

    public void AcceptTrade() {
        player.sendFrame248(3323, 3321); //trading window + bag
        player.resetItems(3322);
        player.resetTItems(3415);
        player.resetOTItems(3416);
        player.sendFrame126("Trading With: " + PlayerHandler.players[player.tradeWith].playerName, 3417);
        player.sendFrame126("", 3431);
    }

    public void DeclineTrade() {
        for (int i = 0; i < player.playerTItems.length; i++) {
            if (player.playerTItems[i] > 0) {
                fromTrade(player.playerTItems[i] - 1, i, player.playerTItemsN[i]);
            }
        }
        player.resetItems(3214);
        resetTrade();
    }

    public void resetTrade() {
        player.tradeWith = 0;
        player.tradeWaitingTime = 0;
        player.tradeStatus = 0;
        player.tradeUpdateOther = false;
        player.tradeOtherDeclined = false;
        player.WanneTrade = 0;
        player.WanneTradeWith = 0;
        player.TradeConfirmed = false;
        for (int i = 0; i < player.playerTItems.length; i++) {
            player.playerTItems[i] = 0;
            player.playerTItemsN[i] = 0;
            player.playerOTItems[i] = 0;
            player.playerOTItemsN[i] = 0;
        }
    }

    public void ConfirmTrade() {
        if (player.TradeConfirmed == false) {
            player.RemoveAllWindows();
            for (int i = 0; i < player.playerOTItems.length; i++) {
                if (player.playerOTItems[i] > 0) {
                    player.addItem(player.playerOTItems[i] - 1, player.playerOTItemsN[i]);
                    BufferedWriter bw = null;

                    try {
                        bw = new BufferedWriter(new FileWriter("./Data/logs/trades.txt", true));
                        bw.write(PlayerHandler.players[player.tradeWith].playerName + " trades item: "
                                + (player.playerOTItems[i] - 1) + " amount: " + player.playerOTItemsN[i]
                                + " with " + player.playerName);
                        bw.newLine();
                        bw.flush();
                    } catch (IOException ioe) {
                        ioe.printStackTrace();
                    } finally {
                        if (bw != null) try {
                            bw.close();
                        } catch (IOException ioe2) {
                            player.sendMessage("Error logging trade!");
                        }
                    }

                    try {
                        bw = new BufferedWriter(new FileWriter("./Data/logs/trades.txt", true));
                        bw.write(PlayerHandler.players[player.tradeWith].playerName + " trades item: "
                                + (player.playerOTItems[i] - 1) + " amount: " + player.playerOTItemsN[i]
                                + " with " + player.playerName);
                        bw.newLine();
                        bw.flush();
                    } catch (IOException ioe) {
                        ioe.printStackTrace();
                    } finally {
                        if (bw != null) try {
                            bw.close();
                        } catch (IOException ioe2) {
                            player.sendMessage("Error logging trade!");
                        }
                    }
                }
            }
            player.resetItems(3214);
            player.TradeConfirmed = true;
        }
    }

    public void TradeGoConfirm() {
        player.sendFrame248(3443, 3213); //trade confirm + normal bag
        player.resetItems(3214);
        String sendTrade = "Absolutely nothing!";
        String sendAmount = "";
        int count = 0;
        for (int i = 0; i < player.playerTItems.length; i++) {
            if (player.playerTItems[i] > 0) {
                if (player.playerTItemsN[i] >= 1000 && player.playerTItemsN[i] < 1000000) {
                    sendAmount = "@cya@" + (player.playerTItemsN[i] / 1000) + "K @whi@(" + player.playerTItemsN[i] + ")";
                } else if (player.playerTItemsN[i] >= 1000000) {
                    sendAmount = "@gre@" + (player.playerTItemsN[i] / 1000000) + " million @whi@(" + player.playerTItemsN[i] + ")";
                } else {
                    sendAmount = "" + player.playerTItemsN[i];
                }
                if (count == 0) {
                    sendTrade = player.GetItemName(player.playerTItems[i] - 1);
                } else {
                    sendTrade = sendTrade + "\\n" + player.GetItemName(player.playerTItems[i] - 1);
                }
                if (Item.itemIsNote[player.playerTItems[i] - 1] == true
                        || Item.itemStackable[player.playerTItems[i] - 1] == true) {
                    sendTrade = sendTrade + " x " + sendAmount;
                }
                count++;
            }
        }
        player.sendFrame126(sendTrade, 3557);
        sendTrade = "Absolutely nothing!";
        sendAmount = "";
        count = 0;
        for (int i = 0; i < player.playerOTItems.length; i++) {
            if (player.playerOTItems[i] > 0) {
                if (player.playerOTItemsN[i] >= 1000 && player.playerOTItemsN[i] < 1000000) {
                    sendAmount = "@cya@" + (player.playerOTItemsN[i] / 1000) + "K @whi@(" + player.playerOTItemsN[i] + ")";
                } else if (player.playerOTItemsN[i] >= 1000000) {
                    sendAmount = "@gre@" + (player.playerOTItemsN[i] / 1000000) + " million @whi@(" + player.playerOTItemsN[i] + ")";
                } else {
                    sendAmount = "" + player.playerOTItemsN[i];
                }
                if (count == 0) {
                    sendTrade = player.GetItemName(player.playerOTItems[i] - 1);
                } else {
                    sendTrade = sendTrade + "\\n" + player.GetItemName(player.playerOTItems[i] - 1);
                }
                if (Item.itemIsNote[player.playerOTItems[i] - 1] == true
                        || Item.itemStackable[player.playerOTItems[i] - 1] == true) {
                    sendTrade = sendTrade + " x " + sendAmount;
                }
                count++;
            }
        }
        player.sendFrame126(sendTrade, 3558);
    }

    public boolean fromTrade(int itemID, int fromSlot, long amount) {
        if (!isOfferEditable(player.tradeStatus)) {
            return false;
        }
        if (amount > 0 && (itemID + 1) == player.playerTItems[fromSlot]) {
            if (amount > player.playerTItemsN[fromSlot]) {
                amount = player.playerTItemsN[fromSlot];
            }
            player.addItem(player.playerTItems[fromSlot] - 1, amount);
            if (amount == player.playerTItemsN[fromSlot]) {
                player.playerTItems[fromSlot] = 0;
                PlayerHandler.players[player.tradeWith].playerOTItems[fromSlot] = 0;
            }
            player.playerTItemsN[fromSlot] -= amount;
            PlayerHandler.players[player.tradeWith].playerOTItemsN[fromSlot] -= amount;
            player.resetItems(3322);
            player.resetTItems(3415);
            PlayerHandler.players[player.tradeWith].tradeUpdateOther = true;
            if (PlayerHandler.players[player.tradeWith].tradeStatus == 3) {
                PlayerHandler.players[player.tradeWith].tradeStatus = 2;
                PlayerHandler.players[player.tradeWith].AntiTradeScam = true;
                player.sendFrame126("", 3431);
            }
            return true;
        }
        return false;
    }

    public boolean tradeItem(int itemID, int fromSlot, long amount) {
        if (player.tradeWith > 0) {
            if (PlayerHandler.players[player.tradeWith] == null) {
                DeclineTrade();
                player.sendMessage("FORCED DECLINE BY SERVER !");
                return false;
            }
        } else {
            DeclineTrade();
            player.sendMessage("FORCED DECLINE BY SERVER !");
            return false;
        }
        if (!isOfferEditable(player.tradeStatus)) {
            return false;
        }
        if (amount > 0 && itemID == (player.playerItems[fromSlot] - 1)) {
            if (amount > player.playerItemsN[fromSlot]) {
                amount = player.playerItemsN[fromSlot];
            }
            boolean isInTrade = false;
            for (int i = 0; i < player.playerTItems.length; i++) {
                if (player.playerTItems[i] == player.playerItems[fromSlot]) {
                    if (Item.itemStackable[player.playerItems[fromSlot] - 1] == true
                            || Item.itemIsNote[player.playerItems[fromSlot] - 1] == true) {
                        player.playerTItemsN[i] += amount;
                        PlayerHandler.players[player.tradeWith].playerOTItemsN[i] += amount;
                        isInTrade = true;
                        break;
                    }
                }
            }
            if (isInTrade == false) {
                for (int i = 0; i < player.playerTItems.length; i++) {
                    if (player.playerTItems[i] <= 0) {
                        player.playerTItems[i] = player.playerItems[fromSlot];
                        player.playerTItemsN[i] = amount;
                        PlayerHandler.players[player.tradeWith].playerOTItems[i] = player.playerItems[fromSlot];
                        PlayerHandler.players[player.tradeWith].playerOTItemsN[i] = amount;
                        break;
                    }
                }
            }
            if (amount == player.playerItemsN[fromSlot]) {
                player.playerItems[fromSlot] = 0;
            }
            player.playerItemsN[fromSlot] -= amount;
            player.resetItems(3322);
            player.resetTItems(3415);
            PlayerHandler.players[player.tradeWith].tradeUpdateOther = true;
            if (PlayerHandler.players[player.tradeWith].tradeStatus == 3) {
                PlayerHandler.players[player.tradeWith].tradeStatus = 2;
                PlayerHandler.players[player.tradeWith].AntiTradeScam = true;
                player.sendFrame126("", 3431);
            }
            return true;
        }
        return false;
    }
}