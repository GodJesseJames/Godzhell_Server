public final class NpcCombatStatsTest {
    public static void main(String[] args) {
        testStrengthDeterminesNpcMaxHitWhenUnconfigured();
        testConfiguredMaxHitTakesPrecedence();
        testLegacyMaxHitIsUsedWithoutStrength();
    }

    private static void testStrengthDeterminesNpcMaxHitWhenUnconfigured() {
        assertEquals(6, NPCHandler.calculateNpcMaxHit(50, 0, 20),
                "strength stat determines max hit when no max hit is configured");
        assertEquals(11, NPCHandler.calculateMaxHitFromStrength(99),
                "high strength produces a higher max hit");
    }

    private static void testConfiguredMaxHitTakesPrecedence() {
        assertEquals(17, NPCHandler.calculateNpcMaxHit(99, 17, 5),
                "explicit max hit overrides the strength calculation");
    }

    private static void testLegacyMaxHitIsUsedWithoutStrength() {
        assertEquals(12, NPCHandler.calculateNpcMaxHit(0, 0, 12),
                "legacy NPC max hit remains the fallback when strength is unavailable");
        assertEquals(0, NPCHandler.calculateNpcMaxHit(0, 0, -1),
                "fallback max hit cannot be negative");
    }

    private static void assertEquals(int expected, int actual, String message) {
        if (expected != actual) {
            throw new AssertionError(message + ": expected " + expected + ", got " + actual);
        }
    }
}