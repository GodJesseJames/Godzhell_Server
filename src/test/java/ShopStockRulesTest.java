public final class ShopStockRulesTest {
    public static void main(String[] args) {
        testStandardSlotBoundary();
        testDepletedStandardStockKeepsItem();
        testDepletedDynamicStockClearsItem();
    }

    private static void testStandardSlotBoundary() {
        assertTrue(ShopStockRules.isStandardSlot(0, 1), "first configured item is standard");
        assertFalse(ShopStockRules.isStandardSlot(1, 1), "slot after configured items is dynamic");
    }

    private static void testDepletedStandardStockKeepsItem() {
        assertFalse(ShopStockRules.shouldClearItemId(0, 1, 0), "zero-stock standard item remains listed");
    }

    private static void testDepletedDynamicStockClearsItem() {
        assertTrue(ShopStockRules.shouldClearItemId(1, 1, 0), "depleted dynamic item is removed");
    }

    private static void assertTrue(boolean actual, String message) {
        if (!actual) {
            throw new AssertionError(message);
        }
    }

    private static void assertFalse(boolean actual, String message) {
        if (actual) {
            throw new AssertionError(message);
        }
    }
}