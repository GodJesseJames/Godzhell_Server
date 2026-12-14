public final class ResetAttackNPCTest {
    public static void main(String[] args) {
        testMissingNpcCanBeReset();
        testLiveNpcIsReleased();
        testInvalidNpcIndexIsIgnored();
    }

    private static void testMissingNpcCanBeReset() {
        NPCHandler.clearNpcUnderAttackIfPresent(new NPC[2], 1);
    }

    private static void testLiveNpcIsReleased() {
        NPC npc = new NPC(1, 50);
        npc.IsUnderAttack = true;
        NPC[] npcs = new NPC[] { null, npc };

        NPCHandler.clearNpcUnderAttackIfPresent(npcs, 1);

        assertFalse(npc.IsUnderAttack, "live NPC is no longer marked under attack");
    }

    private static void testInvalidNpcIndexIsIgnored() {
        NPCHandler.clearNpcUnderAttackIfPresent(new NPC[1], -1);
        NPCHandler.clearNpcUnderAttackIfPresent(new NPC[1], 1);
        NPCHandler.clearNpcUnderAttackIfPresent(null, 0);
    }

    private static void assertFalse(boolean condition, String message) {
        if (condition) {
            throw new AssertionError(message);
        }
    }
}