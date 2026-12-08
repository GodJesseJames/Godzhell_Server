public final class BasketSystem {
    public static final int EMPTY_BASKET_ITEM_ID = ItemIDs.BASKET;
    public static final int[] FRUIT_ITEM_IDS = {
            ItemIDs.COOKING_APPLE,
            ItemIDs.ORANGE,
            ItemIDs.STRAWBERRY,
            ItemIDs.BANANA
    };

    private static final int[] FIRST_FILLED_BASKET_ITEM_IDS = {
            ItemIDs.APPLES1,
            ItemIDs.ORANGES1,
            ItemIDs.STRAWBERRIES1,
            ItemIDs.BANANAS1
    };
    private static final int[] BASKET_CAPACITIES = {5, 5, 5, 5};

    private BasketSystem() {
    }

    public static boolean isBasket(int itemId) {
        return isEmptyBasket(itemId) || isFilledBasket(itemId);
    }

    public static boolean isEmptyBasket(int itemId) {
        return itemId == EMPTY_BASKET_ITEM_ID;
    }

    public static boolean isFilledBasket(int itemId) {
        return getBasketFruitIndex(itemId) >= 0;
    }

    public static int getFruitIndex(int itemId) {
        for (int i = 0; i < FRUIT_ITEM_IDS.length; i++) {
            if (FRUIT_ITEM_IDS[i] == itemId) {
                return i;
            }
        }
        return -1;
    }

    public static int getBasketFruitIndex(int itemId) {
        for (int i = 0; i < FIRST_FILLED_BASKET_ITEM_IDS.length; i++) {
            int offset = itemId - FIRST_FILLED_BASKET_ITEM_IDS[i];
            if (offset >= 0 && offset % 2 == 0 && offset / 2 < BASKET_CAPACITIES[i]) {
                return i;
            }
        }
        return -1;
    }

    public static int getBasketAmount(int itemId) {
        int index = getBasketFruitIndex(itemId);
        if (index < 0) {
            return 0;
        }
        return (itemId - FIRST_FILLED_BASKET_ITEM_IDS[index]) / 2 + 1;
    }

    public static int getBasketItemId(int fruitIndex, int amount) {
        if (fruitIndex < 0 || fruitIndex >= FIRST_FILLED_BASKET_ITEM_IDS.length
                || amount < 1 || amount > BASKET_CAPACITIES[fruitIndex]) {
            return -1;
        }
        return FIRST_FILLED_BASKET_ITEM_IDS[fruitIndex] + (amount - 1) * 2;
    }

    public static long amountToStore(int basketItemId, int fruitItemId, long amount) {
        int fruitIndex = getFruitIndex(fruitItemId);
        if (fruitIndex < 0 || amount <= 0) {
            return 0;
        }

        int basketFruitIndex = getBasketFruitIndex(basketItemId);
        if (!isEmptyBasket(basketItemId) && basketFruitIndex != fruitIndex) {
            return 0;
        }

        int stored = basketFruitIndex < 0 ? 0 : getBasketAmount(basketItemId);
        return Math.min(amount, BASKET_CAPACITIES[fruitIndex] - stored);
    }

    public static int getUpdatedBasketItemId(int basketItemId, int fruitItemId, long amount) {
        long moved = amountToStore(basketItemId, fruitItemId, amount);
        if (moved <= 0) {
            return basketItemId;
        }

        int fruitIndex = getFruitIndex(fruitItemId);
        int stored = isEmptyBasket(basketItemId) ? 0 : getBasketAmount(basketItemId);
        return getBasketItemId(fruitIndex, stored + (int) moved);
    }

    public static int getUpdatedBasketItemIdAfterTakingOne(int basketItemId) {
        int fruitIndex = getBasketFruitIndex(basketItemId);
        if (fruitIndex < 0) {
            return basketItemId;
        }

        int amount = getBasketAmount(basketItemId);
        return amount == 1 ? EMPTY_BASKET_ITEM_ID : getBasketItemId(fruitIndex, amount - 1);
    }
}