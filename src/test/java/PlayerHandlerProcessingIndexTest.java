public final class PlayerHandlerProcessingIndexTest {
    public static void main(String[] args) {
        testActivePlayerIndexContainsOnlyActiveSlots();
        testNpcIndexContainsOnlyOccupiedSlots();
        testSpatialIndexUsesViewRegionsAndHeight();
        testSpatialIndexPrunesRegionsVisitedOverTime();
        testSpatialIndexNarrowsLargePopulations();
        testSpatialIndexBoundsCrowdedRegionCandidates();
    }

    private static void testActivePlayerIndexContainsOnlyActiveSlots() {
        Player[] players = new Player[5];
        TestPlayer activePlayer = new TestPlayer(1);
        activePlayer.isActive = true;
        TestPlayer inactivePlayer = new TestPlayer(2);
        players[0] = activePlayer;
        players[2] = inactivePlayer;
        players[4] = new TestPlayer(4);
        players[4].isActive = true;

        int[] activeIndices = new int[players.length];
        int count = PlayerHandler.collectActivePlayerIndices(players, activeIndices);

        assertEquals(1, count, "active player count");
        assertEquals(4, activeIndices[0], "slot zero is excluded and inactive slots are skipped");
    }

    private static void testNpcIndexContainsOnlyOccupiedSlots() {
        NPC[] npcs = new NPC[5];
        npcs[1] = new NPC(1, 100);
        npcs[4] = new NPC(4, 101);

        int[] activeIndices = new int[npcs.length];
        int count = PlayerHandler.collectActiveNpcIndices(npcs, activeIndices);

        assertEquals(2, count, "occupied NPC count");
        assertEquals(1, activeIndices[0], "first occupied NPC slot");
        assertEquals(4, activeIndices[1], "second occupied NPC slot");
    }

    private static void testSpatialIndexUsesViewRegionsAndHeight() {
        PlayerHandler.SpatialIndex spatialIndex = new PlayerHandler.SpatialIndex();
        spatialIndex.add(0, 84, 100, 1);
        spatialIndex.add(0, 115, 100, 2);
        spatialIndex.add(0, 79, 100, 3);
        spatialIndex.add(1, 100, 100, 4);

        int[] nearbyIndices = new int[4];
        int count = spatialIndex.copyNearbyIndices(0, 100, 100, nearbyIndices);

        assertEquals(2, count, "nearby candidates on the same height");
        assertEquals(1, nearbyIndices[0], "inclusive lower view boundary");
        assertEquals(2, nearbyIndices[1], "inclusive upper view boundary");

        spatialIndex.clear();
        assertEquals(0, spatialIndex.copyNearbyIndices(0, 100, 100, nearbyIndices), "cleared index");
    }

    private static void testSpatialIndexNarrowsLargePopulations() {
        PlayerHandler.SpatialIndex spatialIndex = new PlayerHandler.SpatialIndex();
        for (int i = 0; i < 1000; i++) {
            spatialIndex.add(0, i * 64, 0, i);
        }

        int[] nearbyIndices = new int[1000];
        int count = spatialIndex.copyNearbyIndices(0, 500 * 64, 0, nearbyIndices);

        assertEquals(1, count, "candidates for a player among 1,000 spread-out players");
        assertEquals(500, nearbyIndices[0], "nearby player slot");
    }

    private static void testSpatialIndexBoundsCrowdedRegionCandidates() {
        PlayerHandler.SpatialIndex spatialIndex = new PlayerHandler.SpatialIndex();
        for (int i = 0; i < 1000; i++) {
            spatialIndex.add(0, 3200 + (i % 8), 3200 + (i / 8), i);
        }

        int[] nearbyIndices = new int[1000];
        int count = spatialIndex.copyNearbyIndices(0, 3200, 3200, nearbyIndices,
                Player.MAX_VISIBLE_PLAYERS + 1);

        assertEquals(61, count, "crowded-region candidates are bounded to the viewer plus 60 others");
    }

    private static void testSpatialIndexPrunesRegionsVisitedOverTime() {
        PlayerHandler.SpatialIndex spatialIndex = new PlayerHandler.SpatialIndex();
        for (int tick = 0; tick < 1000; tick++) {
            spatialIndex.clear();
            spatialIndex.add(0, tick * 64, 0, tick);
        }

        assertTrue(spatialIndex.retainedBucketCount() <= 66,
                "moving players do not retain every previously visited region");
        int[] nearbyIndices = new int[1];
        assertEquals(1, spatialIndex.copyNearbyIndices(0, 999 * 64, 0, nearbyIndices),
                "only the current tick's region is queryable");
        assertEquals(999, nearbyIndices[0], "current region candidate");
    }

    private static void assertEquals(int expected, int actual, String message) {
        if (expected != actual) {
            throw new AssertionError(message + ": expected " + expected + ", got " + actual);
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
        }

        @Override
        public void initialize() {}

        @Override
        public void update() {}

        @Override
        public void process() {}

        @Override
        public boolean packetSending() {
            return false;
        }

        @Override
        public boolean isinpm(long name) {
            return false;
        }

        @Override
        public void loadpm(long name, int world) {}

        @Override
        public void pmupdate(int id, int world) {}

        @Override
        public void sendpm(long name, int rights, byte[] chatmessage, int messagesize) {}
    }
}