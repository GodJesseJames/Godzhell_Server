public final class NpcAggressionFilterTest {
    public static void main(String[] args) {
        assertTrue(NPCHandler.shouldCheckNpcAggression(1913, 0),
                "untargeted aggressive NPC checks for players");
        assertFalse(NPCHandler.shouldCheckNpcAggression(100, 0),
                "non-aggressive NPC skips player and target scans");
        assertFalse(NPCHandler.shouldCheckNpcAggression(1913, 1),
                "NPC with a target skips redundant aggression scans");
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