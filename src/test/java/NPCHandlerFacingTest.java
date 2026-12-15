public final class NPCHandlerFacingTest {
    public static void main(String[] args) {
        playerFacingIsQueuedBeforeCombat();
        npcFacingIsQueuedBeforeCombat();
        deadNpcClearsItsFacingTargetBeforeDeathAnimation();
    }

    private static void playerFacingIsQueuedBeforeCombat() {
        NPCHandler handler = new NPCHandler(false);
        NPC npc = new NPC(1, 50);
        npc.IsUnderAttack = true;
        npc.StartKilling = 2;
        npc.PoisonDelay = 1;
        NPCHandler.npcs[1] = npc;

        Player previousPlayer = PlayerHandler.players[2];
        PlayerHandler.players[2] = new TestPlayer(2);
        try {
            handler.process();

            assertEquals(0, npc.face, "facing waits while the NPC has another update to send");
            assertTrue(npc.hitUpdateRequired, "poison hit is preserved while facing is deferred");
            assertFalse(npc.faceUpdateRequired, "deferred facing does not collide with the hit update");

            handler.process();

            assertEquals(32770, npc.face, "NPC faces the attacking player");
            assertTrue(npc.faceUpdateRequired, "player-facing update is queued");
            assertFalse(npc.animUpdateRequired, "NPC waits to attack until the facing update is sent");

            npc.hitUpdateRequired = true;
            npc.updateRequired = true;
            handler.process();

            assertTrue(npc.faceUpdateRequired, "facing is requeued when a later hit update suppresses it");
            assertFalse(npc.animUpdateRequired, "combat remains delayed until the face block is sent");

            stream update = new stream(new byte[8]);
            npc.appendNPCUpdateBlock(update);
            assertEquals(0x20, update.buffer[0] & 0xFF,
                    "the first combat update contains only the player-facing block");
            int encodedTarget = (update.buffer[1] & 0xFF) << 8 | update.buffer[2] & 0xFF;
            assertEquals(32770, encodedTarget, "the face update contains the player index");
        } finally {
            PlayerHandler.players[2] = previousPlayer;
        }
    }

    private static void npcFacingIsQueuedBeforeCombat() {
        NPCHandler handler = new NPCHandler(false);
        NPC attacker = new NPC(1, 999);
        NPC target = new NPC(2, 51);
        attacker.IsUnderAttackNpc = true;
        attacker.attacknpc = 2;
        attacker.MaxHit = 1;
        attacker.absX = 100;
        attacker.absY = 100;
        target.HP = 100;
        target.absX = 101;
        target.absY = 100;
        target.walkingType = 1;
        NPCHandler.npcs[1] = attacker;
        NPCHandler.npcs[2] = target;

        handler.process();

        assertEquals(2, attacker.face, "NPC faces the NPC it is attacking");
        assertFalse(attacker.animUpdateRequired, "NPC waits to attack until the facing update is sent");

        handler.process();

        assertEquals(7, attacker.actionTimer, "NPC attacks after the facing update has had a tick to send");
    }

    private static void deadNpcClearsItsFacingTargetBeforeDeathAnimation() {
        NPCHandler handler = new NPCHandler(false);
        NPC npc = new NPC(1, 50);
        npc.IsDead = true;
        npc.face = 32769;
        NPCHandler.npcs[1] = npc;

        handler.process();

        assertEquals(-1, npc.face, "dead NPC clears its entity-facing target");
        assertFalse(npc.turnUpdateRequired, "dead NPC does not receive a standing-turn update");
        assertFalse(npc.animUpdateRequired, "facing is cleared before the death animation starts");

        npc.hitUpdateRequired = true;
        npc.updateRequired = true;
        handler.process();

        assertTrue(npc.faceUpdateRequired, "no-target facing is retried after a hit suppresses it");
        assertFalse(npc.animUpdateRequired, "death animation waits for the no-target update");

        stream update = new stream(new byte[8]);
        npc.appendNPCUpdateBlock(update);
        assertEquals(0x20, update.buffer[0] & 0xFF,
                "the dead NPC sends its no-target face update before the death animation");
        int encodedTarget = (update.buffer[1] & 0xFF) << 8 | update.buffer[2] & 0xFF;
        assertEquals(65535, encodedTarget, "dead NPC facing is cleared with the no-target sentinel");

        handler.process();

        assertTrue(npc.animUpdateRequired, "death animation starts after the target is cleared");
        assertFalse(npc.turnUpdateRequired, "death animation does not turn the NPC toward a player");
    }

    private static void assertEquals(int expected, int actual, String message) {
        if (expected != actual) {
            throw new AssertionError(message + ": expected " + expected + ", got " + actual);
        }
    }

    private static void assertFalse(boolean condition, String message) {
        if (condition) {
            throw new AssertionError(message);
        }
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    private static final class TestPlayer extends Player {
        private TestPlayer(int playerId) {
            super(playerId);
            isActive = true;
        }

        @Override
        public void initialize() {
        }

        @Override
        public void update() {
        }

        @Override
        public void process() {
        }

        @Override
        public boolean packetSending() {
            return false;
        }

        @Override
        public boolean isinpm(long name) {
            return false;
        }

        @Override
        public void loadpm(long name, int world) {
        }

        @Override
        public void pmupdate(int playerId, int world) {
        }

        @Override
        public void sendpm(long name, int rights, byte[] chatmessage, int messagesize) {
        }
    }
}