public final class SackSystem {
    public static final int EMPTY_SACK_ITEM_ID = ItemIDs.EMPTY_SACK;
    public static final int[] PRODUCE_ITEM_IDS = {
            ItemIDs.POTATO,
            ItemIDs.ONION,
            ItemIDs.CABBAGE,
            ItemIDs.TOMATO
    };

    private static final int[] FIRST_FILLED_SACK_ITEM_IDS = {
            ItemIDs.POTATOES1,
            ItemIDs.ONIONS1,
            ItemIDs.CABBAGES1,
            ItemIDs.TOMATOES1
    };
    private static final int[] SACK_CAPACITIES = {10, 10, 10, 5};

    private SackSystem() {
    }

    public static boolean isSack(int itemId) {
        return isEmptySack(itemId) || isFilledSack(itemId);
    }

    public static boolean isEmptySack(int itemId) {
        return itemId == EMPTY_SACK_ITEM_ID;
    }

    public static boolean isFilledSack(int itemId) {
        return getSackProduceIndex(itemId) >= 0;
    }

    public static int getProduceIndex(int itemId) {
        for (int i = 0; i < PRODUCE_ITEM_IDS.length; i++) {
            if (PRODUCE_ITEM_IDS[i] == itemId) {
                return i;
            }
        }
        return -1;
    }

    public static int getSackProduceIndex(int itemId) {
        for (int i = 0; i < FIRST_FILLED_SACK_ITEM_IDS.length; i++) {
            int offset = itemId - FIRST_FILLED_SACK_ITEM_IDS[i];
            if (offset >= 0 && offset % 2 == 0 && offset / 2 < SACK_CAPACITIES[i]) {
                return i;
            }
        }
        return -1;
    }

    public static int getSackAmount(int itemId) {
        int index = getSackProduceIndex(itemId);
        if (index < 0) {
            return 0;
        }
        return (itemId - FIRST_FILLED_SACK_ITEM_IDS[index]) / 2 + 1;
    }

    public static int getSackItemId(int produceIndex, int amount) {
        if (produceIndex < 0 || produceIndex >= FIRST_FILLED_SACK_ITEM_IDS.length
                || amount < 1 || amount > SACK_CAPACITIES[produceIndex]) {
            return -1;
        }
        return FIRST_FILLED_SACK_ITEM_IDS[produceIndex] + (amount - 1) * 2;
    }

    public static long amountToStore(int sackItemId, int produceItemId, long amount) {
        int produceIndex = getProduceIndex(produceItemId);
        if (produceIndex < 0 || amount <= 0) {
            return 0;
        }

        int sackProduceIndex = getSackProduceIndex(sackItemId);
        if (!isEmptySack(sackItemId) && sackProduceIndex != produceIndex) {
            return 0;
        }

        int stored = sackProduceIndex < 0 ? 0 : getSackAmount(sackItemId);
        return Math.min(amount, SACK_CAPACITIES[produceIndex] - stored);
    }

    public static int getUpdatedSackItemId(int sackItemId, int produceItemId, long amount) {
        long moved = amountToStore(sackItemId, produceItemId, amount);
        if (moved <= 0) {
            return sackItemId;
        }

        int produceIndex = getProduceIndex(produceItemId);
        int stored = isEmptySack(sackItemId) ? 0 : getSackAmount(sackItemId);
        return getSackItemId(produceIndex, stored + (int) moved);
    }

    public static int getUpdatedSackItemIdAfterTakingOne(int sackItemId) {
        int produceIndex = getSackProduceIndex(sackItemId);
        if (produceIndex < 0) {
            return sackItemId;
        }

        int amount = getSackAmount(sackItemId);
        return amount == 1 ? EMPTY_SACK_ITEM_ID : getSackItemId(produceIndex, amount - 1);
    }
}