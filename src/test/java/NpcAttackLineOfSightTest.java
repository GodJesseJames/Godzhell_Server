import java.util.HashMap;
import java.util.Map;
import java.util.function.IntBinaryOperator;

public final class NpcAttackLineOfSightTest {
    public static void main(String[] args) {
        testClearPaths();
        testSolidObjectsBlockAttacks();
        testWallsBlockAttacks();
        testDiagonalCornersMustBeOpen();
    }

    private static void testClearPaths() {
        IntBinaryOperator clipping = (x, y) -> 0;
        assertTrue(NPCHandler.hasClearAttackPath(10, 10, 14, 10, clipping),
                "unblocked horizontal attack path is clear");
        assertTrue(NPCHandler.hasClearAttackPath(10, 10, 13, 13, clipping),
                "unblocked diagonal attack path is clear");
    }

    private static void testSolidObjectsBlockAttacks() {
        Map<Long, Integer> tiles = new HashMap<>();
        tiles.put(tileKey(11, 10), 0x200000);
        assertFalse(NPCHandler.hasClearAttackPath(10, 10, 12, 10, clippingFrom(tiles)),
                "solid object between NPC and player blocks attack");
    }

    private static void testWallsBlockAttacks() {
        Map<Long, Integer> horizontalWall = new HashMap<>();
        horizontalWall.put(tileKey(11, 10), 0x1280180);
        assertFalse(NPCHandler.hasClearAttackPath(10, 10, 12, 10, clippingFrom(horizontalWall)),
                "east-facing wall blocks an attack");

        Map<Long, Integer> verticalWall = new HashMap<>();
        verticalWall.put(tileKey(10, 11), 0x1280120);
        assertFalse(NPCHandler.hasClearAttackPath(10, 10, 10, 12, clippingFrom(verticalWall)),
                "north-facing wall blocks an attack");
    }

    private static void testDiagonalCornersMustBeOpen() {
        Map<Long, Integer> tiles = new HashMap<>();
        tiles.put(tileKey(11, 10), 0x1280180);
        assertFalse(NPCHandler.hasClearAttackPath(10, 10, 11, 11, clippingFrom(tiles)),
                "NPC cannot attack diagonally through a blocked corner");

        tiles.clear();
        tiles.put(tileKey(11, 10), 0x200000);
        assertFalse(NPCHandler.hasClearAttackPath(10, 10, 11, 11, clippingFrom(tiles)),
                "NPC cannot attack diagonally past a solid corner object");
    }

    private static IntBinaryOperator clippingFrom(Map<Long, Integer> tiles) {
        return (x, y) -> tiles.getOrDefault(tileKey(x, y), 0);
    }

    private static long tileKey(int x, int y) {
        return ((long) x << 32) | (y & 0xffffffffL);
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