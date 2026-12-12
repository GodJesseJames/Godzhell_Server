public final class BasketSystemTest {
    public static void main(String[] args) {
        testQuantitySpecificItemIds();
        testStoreIntoEmptyAndFilledBaskets();
        testTakingOneFruitFromBasket();
        testUnsupportedAndNotedItems();
    }

    private static void testQuantitySpecificItemIds() {
        assertEquals(ItemIDs.APPLES1, BasketSystem.getBasketItemId(0, 1), "one apple");
        assertEquals(ItemIDs.APPLES5, BasketSystem.getBasketItemId(0, 5), "five apples");
        assertEquals(ItemIDs.ORANGES1, BasketSystem.getBasketItemId(1, 1), "one orange");
        assertEquals(ItemIDs.STRAWBERRIES5, BasketSystem.getBasketItemId(2, 5), "five strawberries");
        assertEquals(ItemIDs.BANANAS5, BasketSystem.getBasketItemId(3, 5), "five bananas");
        assertEquals(4, BasketSystem.getBasketAmount(ItemIDs.ORANGES4), "orange basket amount");
        assertEquals(-1, BasketSystem.getBasketItemId(0, 6), "basket capacity");
    }

    private static void testStoreIntoEmptyAndFilledBaskets() {
        assertEquals(4, BasketSystem.amountToStore(ItemIDs.BASKET, ItemIDs.COOKING_APPLE, 4), "fill empty basket");
        assertEquals(ItemIDs.APPLES4,
                BasketSystem.getUpdatedBasketItemId(ItemIDs.BASKET, ItemIDs.COOKING_APPLE, 4), "updated apple basket");
        assertEquals(1, BasketSystem.amountToStore(ItemIDs.APPLES4, ItemIDs.COOKING_APPLE, 3), "remaining capacity");
        assertEquals(ItemIDs.APPLES5,
                BasketSystem.getUpdatedBasketItemId(ItemIDs.APPLES4, ItemIDs.COOKING_APPLE, 3), "full apple basket");
        assertEquals(ItemIDs.BANANAS5,
                BasketSystem.getUpdatedBasketItemId(ItemIDs.BASKET, ItemIDs.BANANA, 10), "fill all available bananas");
        assertEquals(0, BasketSystem.amountToStore(ItemIDs.APPLES4, ItemIDs.ORANGE, 1), "cannot mix fruit");
        assertEquals(ItemIDs.APPLES4,
                BasketSystem.getUpdatedBasketItemId(ItemIDs.APPLES4, ItemIDs.ORANGE, 1), "unchanged on mismatch");
    }

    private static void testUnsupportedAndNotedItems() {
        assertFalse(BasketSystem.isBasket(ItemIDs.APPLES1_NOTED), "noted filled basket");
        assertFalse(BasketSystem.isBasket(ItemIDs.BASKET_NOTED), "noted empty basket");
        assertEquals(0, BasketSystem.amountToStore(ItemIDs.BASKET, ItemIDs.BANANA_NOTED, 1), "noted fruit");
        assertEquals(-1, BasketSystem.getFruitIndex(ItemIDs.APPLES1), "basket contents are not loose fruit");
        assertEquals(-1, BasketSystem.getBasketFruitIndex(ItemIDs.BANANAS5 + 2), "out-of-range basket ID");
    }

    private static void testTakingOneFruitFromBasket() {
        assertEquals(ItemIDs.STRAWBERRIES4,
                BasketSystem.getUpdatedBasketItemIdAfterTakingOne(ItemIDs.STRAWBERRIES5),
                "taking one strawberry leaves four");
        assertEquals(ItemIDs.BASKET,
                BasketSystem.getUpdatedBasketItemIdAfterTakingOne(ItemIDs.BANANAS1),
                "taking the last fruit empties the basket");
        assertEquals(ItemIDs.BASKET,
                BasketSystem.getUpdatedBasketItemIdAfterTakingOne(ItemIDs.BASKET),
                "taking from an empty basket leaves it unchanged");
    }

    private static void assertEquals(long expected, long actual, String message) {
        if (expected != actual) {
            throw new AssertionError(message + ": expected " + expected + " but got " + actual);
        }
    }

    private static void assertFalse(boolean actual, String message) {
        if (actual) {
            throw new AssertionError(message + ": expected false");
        }
    }
}