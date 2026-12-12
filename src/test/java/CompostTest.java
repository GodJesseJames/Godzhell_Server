public final class CompostTest {
    public static void main(String[] args) {
        testCompostItemTypes();
        testNormalCompostLifecycle();
        testSuperCompostNeedsLongerToRot();
        testTomatoObjectStages();
        testBinLocations();
    }

    private static void testCompostItemTypes() {
        assertEquals(Compost.TYPE_COMPOST, Compost.compostTypeForItem(6055));
        assertEquals(Compost.TYPE_SUPER_COMPOST, Compost.compostTypeForItem(2114));
        assertEquals(Compost.TYPE_SUPER_COMPOST, Compost.compostTypeForItem(5982));
        assertEquals(Compost.TYPE_TOMATO, Compost.compostTypeForItem(Compost.TOMATO));
        assertEquals(Compost.TYPE_NONE, Compost.compostTypeForItem(995));
    }

    private static void testNormalCompostLifecycle() {
        Compost.BinState bin = new Compost.BinState();
        for (int i = 0; i < 15; i++) {
            assertTrue(bin.add(Compost.TYPE_COMPOST));
        }
        assertEquals(30, bin.getState());
        assertEquals(7810, bin.getObjectId(7808));
        assertFalse(bin.add(Compost.TYPE_COMPOST));
        assertFalse(bin.add(Compost.TYPE_SUPER_COMPOST));
        assertTrue(bin.close(1_000));
        assertEquals(7813, bin.getObjectId(7808));
        assertFalse(bin.open(1_000 + 45L * 60_000 - 1));
        assertTrue(bin.open(1_000 + 45L * 60_000));
        assertTrue(bin.isMature());
        assertEquals(7815, bin.getObjectId(7808));
        bin.take();
        assertEquals(14, bin.getItemCount());
        assertEquals(7814, bin.getObjectId(7808));
        for (int i = 0; i < 14; i++) {
            bin.take();
        }
        assertTrue(bin.isEmpty());
        assertEquals(7808, bin.getObjectId(7808));
    }

    private static void testSuperCompostNeedsLongerToRot() {
        Compost.BinState bin = new Compost.BinState();
        for (int i = 0; i < 15; i++) {
            assertTrue(bin.add(Compost.TYPE_SUPER_COMPOST));
        }
        assertEquals(255, bin.getState());
        assertTrue(bin.close(5_000));
        assertFalse(bin.open(5_000 + 45L * 60_000));
        assertTrue(bin.open(5_000 + 90L * 60_000));
        assertEquals(250, bin.getState());
    }

    private static void testTomatoObjectStages() {
        Compost.BinState bin = new Compost.BinState();
        for (int i = 0; i < 15; i++) {
            assertTrue(bin.add(Compost.TYPE_TOMATO));
        }
        assertEquals(1155, bin.getState());
        assertEquals(7829, bin.getObjectId(7808));
        assertTrue(bin.close(10_000));
        assertTrue(bin.open(10_000 + 45L * 60_000));
        assertEquals(7831, bin.getObjectId(7808));
        bin.take();
        assertEquals(7830, bin.getObjectId(7808));
    }

    private static void testBinLocations() {
        assertEquals(Compost.CompostBinLocations.CATHERBY,
                Compost.CompostBinLocations.forPosition(2804, 3464, 0));
        assertEquals(Compost.CompostBinLocations.PHASMATYS,
                Compost.CompostBinLocations.forPosition(3610, 3522, 0));
        assertEquals(null, Compost.CompostBinLocations.forPosition(2804, 3464, 1));
        assertEquals(null, Compost.CompostBinLocations.forPosition(0, 0, 0));
    }

    private static void assertTrue(boolean value) {
        if (!value) {
            throw new AssertionError("Expected true");
        }
    }

    private static void assertFalse(boolean value) {
        if (value) {
            throw new AssertionError("Expected false");
        }
    }

    private static void assertEquals(Object expected, Object actual) {
        if (expected == null ? actual != null : !expected.equals(actual)) {
            throw new AssertionError("Expected " + expected + " but got " + actual);
        }
    }
}