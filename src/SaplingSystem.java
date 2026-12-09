import java.io.BufferedWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public final class SaplingSystem {
    public static final long GROW_TIME_MILLIS = 15 * 60 * 1000L;

    private static final int[] SEEDS = {
            ItemIDs.ACORN, ItemIDs.WILLOW_SEED, ItemIDs.MAPLE_SEED, ItemIDs.YEW_SEED,
            ItemIDs.MAGIC_SEED, ItemIDs.SPIRIT_SEED, ItemIDs.APPLE_TREE_SEED,
            ItemIDs.BANANA_TREE_SEED, ItemIDs.ORANGE_TREE_SEED, ItemIDs.CURRY_TREE_SEED,
            ItemIDs.PINEAPPLE_SEED, ItemIDs.PAPAYA_TREE_SEED, ItemIDs.PALM_TREE_SEED,
            ItemIDs.CALQUAT_TREE_SEED
    };

    private static final int[] SEEDLINGS = {
            ItemIDs.OAK_SEEDLING, ItemIDs.WILLOW_SEEDLING, ItemIDs.MAPLE_SEEDLING,
            ItemIDs.YEW_SEEDLING, ItemIDs.MAGIC_SEEDLING, ItemIDs.SPIRIT_SEEDLING,
            ItemIDs.APPLE_SEEDLING, ItemIDs.BANANA_SEEDLING, ItemIDs.ORANGE_SEEDLING,
            ItemIDs.CURRY_SEEDLING, ItemIDs.PINEAPPLE_SEEDLING, ItemIDs.PAPAYA_SEEDLING,
            ItemIDs.PALM_SEEDLING, ItemIDs.CALQUAT_SEEDLING
    };

    private static final int[] WATERED_SEEDLINGS = {
            ItemIDs.OAK_SEEDLING_2, ItemIDs.WILLOW_SEEDLING_2, ItemIDs.MAPLE_SEEDLING_2,
            ItemIDs.YEW_SEEDLING_2, ItemIDs.MAGIC_SEEDLING_2, ItemIDs.SPIRIT_SEEDLING_2,
            ItemIDs.APPLE_SEEDLING_2, ItemIDs.BANANA_SEEDLING_2, ItemIDs.ORANGE_SEEDLING_2,
            ItemIDs.CURRY_SEEDLING_2, ItemIDs.PINEAPPLE_SEEDLING_2, ItemIDs.PAPAYA_SEEDLING_2,
            ItemIDs.PALM_SEEDLING_2, ItemIDs.CALQUAT_SEEDLING_2
    };

    private static final int[] SAPLINGS = {
            ItemIDs.OAK_SAPLING, ItemIDs.WILLOW_SAPLING, ItemIDs.MAPLE_SAPLING,
            ItemIDs.YEW_SAPLING, ItemIDs.MAGIC_SAPLING, ItemIDs.SPIRIT_SAPLING,
            ItemIDs.APPLE_SAPLING, ItemIDs.BANANA_SAPLING, ItemIDs.ORANGE_SAPLING,
            ItemIDs.CURRY_SAPLING, ItemIDs.PINEAPPLE_SAPLING, ItemIDs.PAPAYA_SAPLING,
            ItemIDs.PALM_SAPLING, ItemIDs.CALQUAT_SAPLING
    };

    private final client player;
    private final Map<Integer, Long> bankedSince = new HashMap<>();
    private final Map<Integer, Long> previousBankAmounts = new HashMap<>();

    public SaplingSystem(client player) {
        this.player = player;
    }

    public static int seedlingForSeed(int seedId) {
        return find(SEEDS, SEEDLINGS, seedId);
    }

    public static int wateredSeedlingFor(int seedlingId) {
        return find(SEEDLINGS, WATERED_SEEDLINGS, seedlingId);
    }

    public static int saplingForWateredSeedling(int seedlingId) {
        return find(WATERED_SEEDLINGS, SAPLINGS, seedlingId);
    }

    private static int find(int[] inputs, int[] outputs, int id) {
        for (int i = 0; i < inputs.length; i++) {
            if (inputs[i] == id) {
                return outputs[i];
            }
        }
        return -1;
    }

    public boolean handleItemOnItem(int itemId, int itemSlot, int usedWithId, int usedWithSlot) {
        int seedling = itemId == ItemIDs.PLANT_POT_2 ? seedlingForSeed(usedWithId)
                : usedWithId == ItemIDs.PLANT_POT_2 ? seedlingForSeed(itemId) : -1;
        if (seedling != -1) {
            int seedId = itemId == ItemIDs.PLANT_POT_2 ? usedWithId : itemId;
            int seedSlot = itemId == ItemIDs.PLANT_POT_2 ? usedWithSlot : itemSlot;
            int potSlot = itemId == ItemIDs.PLANT_POT_2 ? itemSlot : usedWithSlot;
            if (!hasItemAt(seedId, seedSlot) || !hasItemAt(ItemIDs.PLANT_POT_2, potSlot)) {
                return true;
            }
            player.deleteItem(seedId, seedSlot, 1);
            player.deleteItem(ItemIDs.PLANT_POT_2, potSlot, 1);
            player.addItem(seedling, 1);
            player.sendMessage("You plant the seed in the soil.");
            return true;
        }

        int seedlingId = isSeedling(itemId) ? itemId : isSeedling(usedWithId) ? usedWithId : -1;
        int wateringCan = isWateringCan(itemId) ? itemId : isWateringCan(usedWithId) ? usedWithId : -1;
        if (seedlingId == -1 || wateringCan == -1) {
            return false;
        }

        int seedlingSlot = itemId == seedlingId ? itemSlot : usedWithSlot;
        int wateringCanSlot = itemId == wateringCan ? itemSlot : usedWithSlot;
        if (!hasItemAt(seedlingId, seedlingSlot) || !hasItemAt(wateringCan, wateringCanSlot)) {
            return true;
        }

        int wateredSeedling = wateredSeedlingFor(seedlingId);
        int usedCan = wateringCanAfterUse(wateringCan);
        if (usedCan == -1) {
            player.sendMessage("Your watering can is empty.");
            return true;
        }

        player.deleteItem(seedlingId, seedlingSlot, 1);
        player.deleteItem(wateringCan, wateringCanSlot, 1);
        player.addItem(wateredSeedling, 1);
        player.addItem(usedCan, 1);
        player.sendMessage("You water the seedling.");
        return true;
    }

    private boolean hasItemAt(int itemId, int slot) {
        return slot >= 0 && slot < player.playerItems.length && player.playerItems[slot] == itemId + 1;
    }

    private static boolean isSeedling(int itemId) {
        return find(SEEDLINGS, WATERED_SEEDLINGS, itemId) != -1;
    }

    static boolean isWateringCan(int itemId) {
        return itemId == ItemIDs.WATERING_CAN
                || itemId >= ItemIDs.WATERING_CAN1 && itemId <= ItemIDs.WATERING_CAN8;
    }

    static int wateringCanAfterUse(int itemId) {
        if (itemId == ItemIDs.WATERING_CAN1) {
            return ItemIDs.WATERING_CAN;
        }
        if (itemId > ItemIDs.WATERING_CAN1 && itemId <= ItemIDs.WATERING_CAN8) {
            return itemId - 1;
        }
        return -1;
    }

    public void handleLogin() {
        previousBankAmounts.clear();
        for (int seedlingId : WATERED_SEEDLINGS) {
            previousBankAmounts.put(seedlingId, bankAmount(player.bankItems, player.bankItemsN, seedlingId));
        }
        player.addTickable((container, player1) -> {
            if (processBank(System.currentTimeMillis())) {
                player.playerAssistant.resetBank();
            }
        });
    }

    private boolean processBank(long now) {
        return processBankedItems(player.bankItems, player.bankItemsN, bankedSince, previousBankAmounts, now);
    }

    private static long bankAmount(int[] itemIds, long[] amounts, int itemId) {
        long amount = 0;
        for (int i = 0; i < itemIds.length && i < amounts.length; i++) {
            if (itemIds[i] == itemId + 1 && amounts[i] > 0) {
                amount += amounts[i];
            }
        }
        return amount;
    }

    public static boolean processBankedItems(int[] itemIds, long[] amounts, Map<Integer, Long> bankedSince,
                                              Map<Integer, Long> previousAmounts, long now) {
        boolean changed = false;
        for (int i = 0; i < WATERED_SEEDLINGS.length; i++) {
            int seedlingId = WATERED_SEEDLINGS[i];
            long amount = bankAmount(itemIds, amounts, seedlingId);
            Long started = bankedSince.get(seedlingId);
            Long previousAmount = previousAmounts.get(seedlingId);
            if (amount <= 0) {
                bankedSince.remove(seedlingId);
            } else {
                if (started == null || previousAmount != null && amount > previousAmount) {
                    started = now;
                    bankedSince.put(seedlingId, started);
                }
                if (now - started >= GROW_TIME_MILLIS) {
                    for (int slot = 0; slot < itemIds.length && slot < amounts.length; slot++) {
                        if (itemIds[slot] == seedlingId + 1 && amounts[slot] > 0) {
                            itemIds[slot] = SAPLINGS[i] + 1;
                        }
                    }
                    bankedSince.remove(seedlingId);
                    changed = true;
                }
            }
            previousAmounts.put(seedlingId, amount);
        }
        return changed;
    }

    public void loadBankedSince(int seedlingId, long timestamp) {
        if (saplingForWateredSeedling(seedlingId) != -1 && timestamp > 0) {
            bankedSince.put(seedlingId, timestamp);
        }
    }

    public void writeSaveData(BufferedWriter writer) throws IOException {
        processBank(System.currentTimeMillis());
        writer.write("[SAPLING_TIMERS]");
        writer.newLine();
        for (Map.Entry<Integer, Long> timer : bankedSince.entrySet()) {
            writer.write("character-sapling-timer = ");
            writer.write(Integer.toString(timer.getKey()));
            writer.write('\t');
            writer.write(Long.toString(timer.getValue()));
            writer.newLine();
        }
        writer.newLine();
    }
}