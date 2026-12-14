public final class TradeStateTest {
    public static void main(String[] args) {
        assertTrue(Trade.isOfferEditable(2), "offer can be changed before accepting");
        assertFalse(Trade.isOfferEditable(3), "offer cannot be changed after accepting");
        assertFalse(Trade.isOfferEditable(4), "offer cannot be changed on the confirmation screen");
        assertFalse(Trade.isOfferEditable(5), "offer cannot be changed after confirmation");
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