public final class SmeltingSelectionTest {
    public static void main(String[] args) {
        testBarItemSelection();
        testMakeInterfaceQuantityButtons();
        testMakeInterfaceButtonPacketDecoding();
        testRecipeIngredientLimits();
        testRequestedQuantityIsCapped();
    }

    private static void testMakeInterfaceQuantityButtons() {
        assertEquals(1, SmeltingSelection.quantityForMakeInterfaceButton(20001), "one button quantity");
        assertEquals(5, SmeltingSelection.quantityForMakeInterfaceButton(20002), "five button quantity");
        assertEquals(10, SmeltingSelection.quantityForMakeInterfaceButton(20003), "ten button quantity");
        assertEquals(28, SmeltingSelection.quantityForMakeInterfaceButton(20004), "all button quantity");
        assertEquals(0, SmeltingSelection.quantityForMakeInterfaceButton(20005), "X button is not a quantity");
        assertTrue(SmeltingSelection.isMakeInterfaceQuantityButton(20005), "X button belongs to the make interface");
        assertFalse(SmeltingSelection.isMakeInterfaceQuantityButton(20006), "unrelated button is not a quantity control");
    }

    private static void testMakeInterfaceButtonPacketDecoding() {
        int[] buttonIds = {20001, 20002, 20003, 20004, 20005};
        int[] quantities = {1, 5, 10, 28, 0};
        for (int i = 0; i < buttonIds.length; i++) {
            int buttonId = buttonIds[i];
            stream input = new stream(new byte[] {(byte) (buttonId >> 8), (byte) buttonId});
            int decodedButtonId = clickingMost.readActionButtonId(input);
            assertEquals(buttonId, decodedButtonId, "decoded make-interface button ID");
            assertEquals(quantities[i], SmeltingSelection.quantityForMakeInterfaceButton(decodedButtonId),
                    "decoded make-interface button quantity");
        }
    }

    private static void testBarItemSelection() {
        int[] itemIds = {2349, 2351, 2353, 2355, 2357, 2359, 2361, 2363, 2893, 11968};
        int[] barTypes = {1, 2, 3, 7, 8, 4, 5, 6, 9, 10};
        assertEquals(19997, SmeltingSelection.MAKE_INTERFACE_ITEMS_ID, "Make item widget");
        assertArrayEquals(itemIds, SmeltingSelection.getBarItemIds(), "server-provided bar order");
        for (int i = 0; i < itemIds.length; i++) {
            assertEquals(barTypes[i], SmeltingSelection.barTypeForItemId(itemIds[i]), "bar item mapping");
        }
        assertEquals(0, SmeltingSelection.barTypeForItemId(6611), "content type is not an item id");
        assertEquals(10, SmeltingSelection.getBarItemIds().length, "supported bar count");
        assertTrue(SmeltingSelection.isValidItemSelection(9, 11968), "valid dragonite-bar slot");
        assertTrue(SmeltingSelection.isValidItemSelection(8, 2893), "valid elemental-metal slot");
        assertFalse(SmeltingSelection.isValidItemSelection(0, 2893), "mismatched item and slot");
        assertFalse(SmeltingSelection.isValidItemSelection(9, 2349), "slot outside the client list");
    }

    private static void testRecipeIngredientLimits() {
        assertEquals(3, SmeltingSelection.maxCraftable(3, 1, 5, 1), "bronze is limited by copper");
        assertEquals(2, SmeltingSelection.maxCraftable(3, 1, 5, 2), "steel is limited by coal");
        assertEquals(3, SmeltingSelection.maxCraftable(5, 1, 15, 4), "elemental metal is limited by coal");
        assertEquals(4, SmeltingSelection.maxCraftable(4, 1, 0, -1), "single-ore recipe");
        assertEquals(0, SmeltingSelection.maxCraftable(0, 1, 5, 1), "missing first ingredient");
        assertEquals(0, SmeltingSelection.maxCraftable(4, 1, 3, 4), "insufficient coal");
    }

    private static void testRequestedQuantityIsCapped() {
        assertEquals(4, PacketHandler.getPacketSize(208), "custom amount packet payload size");
        assertEquals(2, SmeltingSelection.capRequestedQuantity(28, 2), "cap to available bars");
        assertEquals(5, SmeltingSelection.capRequestedQuantity(5, 10), "keep request below inventory");
        assertEquals(0, SmeltingSelection.capRequestedQuantity(0, 10), "reject zero quantity");
        assertEquals(0, SmeltingSelection.capRequestedQuantity(5, 0), "reject empty inventory");
    }

    private static void assertEquals(int expected, int actual, String message) {
        if (expected != actual) {
            throw new AssertionError(message + ": expected " + expected + ", got " + actual);
        }
    }

    private static void assertArrayEquals(int[] expected, int[] actual, String message) {
        if (expected.length != actual.length) {
            throw new AssertionError(message + ": expected length " + expected.length + ", got " + actual.length);
        }
        for (int i = 0; i < expected.length; i++) {
            assertEquals(expected[i], actual[i], message + " at slot " + i);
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