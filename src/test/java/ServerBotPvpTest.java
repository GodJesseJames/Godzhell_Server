public final class ServerBotPvpTest {
    public static void main(String[] args) {
        testBotsEnablePkerModeWhenTheyStart();
        testBotsSelectOnlyEligibleNearbyWildernessTargets();
        testCombatRangeRequiresAdjacency();
        testBotsStopQueuedMovementBeforeAttacking();
    }

    private static void testBotsEnablePkerModeWhenTheyStart() {
        ServerBot bot = new ServerBot(1, 1, Configuration.START_LOCATION_X,
                Configuration.START_LOCATION_Y, "PvpTester", null);
        assertTrue(bot.isPker, "server bots start with pker mode enabled");
    }

    private static void testBotsSelectOnlyEligibleNearbyWildernessTargets() {
        ServerBot attacker = newBot(1, 3100, 3540);
        ServerBot nearer = newBot(2, 3101, 3541);
        ServerBot farther = newBot(3, 3102, 3540);
        Player[] candidates = {farther, nearer, attacker};

        assertTrue(ServerBot.findNearestPvpTarget(attacker, candidates) == nearer,
                "bot selects an eligible pker within one tile");
        assertTrue(!ServerBot.canAttackPvpTarget(attacker, farther),
                "bot cannot attack a pker more than one tile away");

        nearer.isPker = false;
        assertTrue(ServerBot.findNearestPvpTarget(attacker, candidates) == null,
                "bot does not pursue a pker more than one tile away");
        farther.absX = 3101;
        assertTrue(ServerBot.findNearestPvpTarget(attacker, candidates) == farther,
                "bot selects an eligible pker exactly one tile away");
        farther.isPker = false;
        assertTrue(ServerBot.findNearestPvpTarget(attacker, candidates) == null,
                "bot does not select a target with pker mode disabled");

        farther.isPker = true;
        farther.absY = 3500;
        assertTrue(ServerBot.findNearestPvpTarget(attacker, candidates) == null,
                "bot skips players in safe zones");
        farther.absY = 3540;
        farther.heightLevel = 1;
        assertTrue(ServerBot.findNearestPvpTarget(attacker, candidates) == null,
                "bot skips players on another plane");
        farther.heightLevel = 0;
        farther.IsDead = true;
        assertTrue(ServerBot.findNearestPvpTarget(attacker, candidates) == null,
                "bot skips dead players");
        farther.IsDead = false;
        farther.attackingPlayerId = 999;
        assertTrue(ServerBot.findNearestPvpTarget(attacker, candidates) == null,
                "bot respects single-combat wilderness targets already fighting");
        farther.attackingPlayerId = 0;
        farther.combatLevel = 1000;
        assertTrue(ServerBot.findNearestPvpTarget(attacker, candidates) == null,
                "bot respects wilderness combat-level range");
    }

    private static void testCombatRangeRequiresAdjacency() {
        assertTrue(!client.isWithinMeleeRange(3100, 3540, 3102, 3540),
                "bots cannot attack a player or NPC more than one tile away");
        assertTrue(client.isWithinMeleeRange(3100, 3540, 3101, 3540),
                "bots can attack a player or NPC from an adjacent tile");
    }

    private static void testBotsStopQueuedMovementBeforeAttacking() {
        ServerBot bot = newBot(4, 3100, 3540);
        bot.addToWalkingQueue(bot.currentX + 1, bot.currentY);
        assertTrue(bot.wQueueReadPtr != bot.wQueueWritePtr,
                "test bot starts with a pending movement step");

        assertTrue(bot.stopQueuedMovementBeforeAttack(),
                "bot defers its attack while stopping queued movement");
        assertTrue(bot.wQueueReadPtr == bot.wQueueWritePtr,
                "bot has no movement queued when it begins attacking");
        assertTrue(!bot.stopQueuedMovementBeforeAttack(),
                "bot may attack on the next stationary tick");
    }

    private static ServerBot newBot(int playerId, int x, int y) {
        return new ServerBot(playerId, playerId, x, y, "PvpTester" + playerId, null);
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}