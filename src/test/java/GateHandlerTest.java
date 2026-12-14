public final class GateHandlerTest {
    public static void main(String[] args) {
        testGateNames();
        testGateOffsets();
    }

    private static void testGateNames() {
        assertTrue(GateHandler.isGateName("Gate"), "gate names are recognized");
        assertTrue(GateHandler.isGateName("Wooden Gate"), "qualified gate names are recognized");
        assertTrue(GateHandler.isGateName("iron GATE door"), "gate recognition ignores case");
        assertFalse(GateHandler.isGateName(null), "missing object names are safe");
        assertFalse(GateHandler.isGateName("door"), "non-gate names are not recognized");
    }

    private static void testGateOffsets() {
        int[] expectedX = {-1, 0, 1, 0};
        int[] expectedY = {0, 1, 0, -1};
        for (int face = 0; face < 4; face++) {
            assertEquals(expectedX[face], GateHandler.getOpenGateOffsetX(face), "x offset for face " + face);
            assertEquals(expectedY[face], GateHandler.getOpenGateOffsetY(face), "y offset for face " + face);
        }
        assertEquals(-1, GateHandler.getOpenGateOffsetX(4), "face values wrap around");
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

    private static void assertEquals(int expected, int actual, String message) {
        if (expected != actual) {
            throw new AssertionError(message + ": expected " + expected + " but got " + actual);
        }
    }
}