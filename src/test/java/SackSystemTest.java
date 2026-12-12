public final class SackSystemTest {
    public static void main(String[] args) {
        testQuantitySpecificItemIds();
        testStoreIntoEmptyAndFilledSacks();
        testTakingOneItemFromSack();
        testUnsupportedAndNotedItems();
    }

    private static void testQuantitySpecificItemIds() {
        assertEquals(ItemIDs.POTATOES1, SackSystem.getSackItemId(0, 1), "one potato");
        assertEquals(ItemIDs.POTATOES10, SackSystem.getSackItemId(0, 10), "ten potatoes");
        assertEquals(ItemIDs.CABBAGES1, SackSystem.getSackItemId(2, 1), "one cabbage");
        assertEquals(ItemIDs.CABBAGES10, SackSystem.getSackItemId(2, 10), "ten cabbages");
        assertEquals(7, SackSystem.getSackAmount(ItemIDs.ONIONS7), "onion sack amount");
        assertEquals(-1, SackSystem.getSackItemId(3, 6), "tomato sack capacity");
    }

    private static void testStoreIntoEmptyAndFilledSacks() {
        assertEquals(4, SackSystem.amountToStore(ItemIDs.EMPTY_SACK, ItemIDs.CABBAGE, 4), "fill empty sack");
        assertEquals(ItemIDs.CABBAGES4,
                SackSystem.getUpdatedSackItemId(ItemIDs.EMPTY_SACK, ItemIDs.CABBAGE, 4), "updated cabbage sack");
        assertEquals(6, SackSystem.amountToStore(ItemIDs.CABBAGES4, ItemIDs.CABBAGE, 9), "remaining capacity");
        assertEquals(ItemIDs.CABBAGES10,
                SackSystem.getUpdatedSackItemId(ItemIDs.CABBAGES4, ItemIDs.CABBAGE, 9), "full cabbage sack");
        assertEquals(ItemIDs.POTATOES10,
                SackSystem.getUpdatedSackItemId(ItemIDs.EMPTY_SACK, ItemIDs.POTATO, 10), "fill all available potatoes");
        assertEquals(0, SackSystem.amountToStore(ItemIDs.CABBAGES4, ItemIDs.ONION, 1), "cannot mix produce");
        assertEquals(ItemIDs.CABBAGES4,
                SackSystem.getUpdatedSackItemId(ItemIDs.CABBAGES4, ItemIDs.ONION, 1), "unchanged on mismatch");
        assertEquals(ItemIDs.TOMATOES5,
                SackSystem.getUpdatedSackItemId(ItemIDs.EMPTY_SACK, ItemIDs.TOMATO, 10), "tomatoes capped at five");
    }

    private static void testUnsupportedAndNotedItems() {
        assertFalse(SackSystem.isSack(ItemIDs.CABBAGES1_NOTED), "noted filled sack");
        assertFalse(SackSystem.isSack(ItemIDs.EMPTY_SACK_NOTED), "noted empty sack");
        assertEquals(0, SackSystem.amountToStore(ItemIDs.EMPTY_SACK, ItemIDs.POTATO_NOTED, 1), "noted produce");
        assertEquals(-1, SackSystem.getProduceIndex(ItemIDs.SWEETCORN), "no sweetcorn sack variant IDs");
        assertEquals(-1, SackSystem.getSackProduceIndex(ItemIDs.TOMATOES5 + 2), "out-of-range sack ID");
    }

    private static void testTakingOneItemFromSack() {
        assertEquals(ItemIDs.CABBAGES4, SackSystem.getUpdatedSackItemIdAfterTakingOne(ItemIDs.CABBAGES5),
                "taking one cabbage leaves four");
        assertEquals(ItemIDs.EMPTY_SACK, SackSystem.getUpdatedSackItemIdAfterTakingOne(ItemIDs.POTATOES1),
                "taking the last produce empties the sack");
        assertEquals(ItemIDs.EMPTY_SACK, SackSystem.getUpdatedSackItemIdAfterTakingOne(ItemIDs.EMPTY_SACK),
                "taking from an empty sack leaves it unchanged");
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