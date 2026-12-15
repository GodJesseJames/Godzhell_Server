public final class InventoryPickupRulesTest {
    public static void main(String[] args) {
        assertFalse(InventoryPickupRules.hasSpace(0), "full inventory cannot pick up items");
        assertFalse(InventoryPickupRules.hasSpace(-1), "invalid free-slot count is rejected");
        assertTrue(InventoryPickupRules.hasSpace(1), "pickup is allowed when a slot is free");
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    private static void assertFalse(boolean condition, String message) {
        if (condition) {
            throw new AssertionError(message);
        }
    }
}