public final class BarPresetTest {

    public static void main(String[] args) {
        assertEquals(1, new BarPreset(1, new int[]{1, 5, 10, 28}).getAmount(), "smelt one bar");
        assertEquals(5, new BarPreset(1, new int[]{5, 10, 28}).getAmount(), "smelt five bars");
        assertEquals(10, new BarPreset(1, new int[]{10, 28}).getAmount(), "smelt ten bars");
        assertEquals(28, new BarPreset(1, new int[]{28}).getAmount(), "smelt all bars");
    }

    private static void assertEquals(int expected, int actual, String message) {
        if (expected != actual) {
            throw new AssertionError(message + ": expected " + expected + " but got " + actual);
        }
    }
}