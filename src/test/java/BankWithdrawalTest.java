public final class BankWithdrawalTest {
    public static void main(String[] args) {
        int cannonballId = ItemIDs.CANNONBALL;
        boolean cannonballWasStackable = Item.itemStackable[cannonballId];
        boolean nextIndexWasStackable = Item.itemStackable[cannonballId + 2];
        try {
            Item.itemStackable[cannonballId] = true;
            Item.itemStackable[cannonballId + 2] = false;

            assertTrue(client.isStackableBankItem(cannonballId + 1),
                    "bank item ID maps back to its stackability entry");
            assertFalse(client.isStackableBankItem(0), "empty bank slots are not stackable items");
            assertFalse(client.isStackableBankItem(Item.itemStackable.length + 1),
                    "out-of-range bank item IDs are not stackable");
        } finally {
            Item.itemStackable[cannonballId] = cannonballWasStackable;
            Item.itemStackable[cannonballId + 2] = nextIndexWasStackable;
        }
    }

    private static void assertTrue(boolean actual, String message) {
        if (!actual) {
            throw new AssertionError(message);
        }
    }

    private static void assertFalse(boolean actual, String message) {
        assertTrue(!actual, message);
    }
}