public final class NPCStatLoaderTest {
    public static void main(String[] args) {
        testStatsLoadAndLookupByNpcType();
        testDefaultStatsFileLoads();
        testMissingAttackSpeedUsesDefault();
        testFailedLoadKeepsPreviousStats();
    }

    private static void testStatsLoadAndLookupByNpcType() {
        NPCStatLoader loader = new NPCStatLoader();
        loader.loadFromJson("[{\"id\":100,\"name\":\"Goblin\",\"attack\":20,"
                + "\"strength\":18,\"defense\":16,\"ranged\":0,\"magic\":0,"
                + "\"prayer\":0,\"maxHit\":4,\"attackSpeed\":5,"
                + "\"rangedDefense\":12,\"magicDefense\":8}]");

        NPCStatLoader.NPCStats stats = loader.getStats(100);
        assertEquals(20, stats.attack, "attack stat loads");
        assertEquals(18, stats.strength, "strength stat loads");
        assertEquals(16, stats.defense, "defence stat loads");
        assertEquals(4, stats.maxHit, "maximum hit loads");
        assertEquals(5, stats.attackSpeed, "attack speed loads");
        assertTrue(loader.getStats(101) == null, "unconfigured NPC stats are absent");
    }

    private static void testDefaultStatsFileLoads() {
        NPCStatLoader loader = new NPCStatLoader();
        loader.loadFromFile("./Data/json/npc_stats.json");
        assertTrue(loader.getStats(1) != null, "default stats file loads");
        assertEquals(0, loader.getStats(50).maxHit,
                "generated stats leave max hit to the NPC health configuration");
    }

    private static void testMissingAttackSpeedUsesDefault() {
        NPCStatLoader loader = new NPCStatLoader();
        loader.loadFromJson("[{\"id\":101,\"attack\":1,\"strength\":1,"
                + "\"defense\":1,\"ranged\":0,\"magic\":0,\"prayer\":0,"
                + "\"maxHit\":1}]");
        assertEquals(4, loader.getStats(101).attackSpeed,
                "omitted attack speed uses the safe default");
    }

    private static void testFailedLoadKeepsPreviousStats() {
        NPCStatLoader loader = new NPCStatLoader();
        loader.loadFromJson("[{\"id\":1,\"attack\":5,\"strength\":5,"
                + "\"defense\":5,\"ranged\":0,\"magic\":0,\"prayer\":0,"
                + "\"maxHit\":2,\"attackSpeed\":4,\"rangedDefense\":0,"
                + "\"magicDefense\":0}]");
        try {
            loader.loadFromJson("not json");
            throw new AssertionError("invalid JSON should be rejected");
        } catch (RuntimeException expected) {
            assertEquals(5, loader.getStats(1).attack,
                    "failed load leaves the previously loaded stats intact");
        }
    }

    private static void assertEquals(int expected, int actual, String message) {
        if (expected != actual) {
            throw new AssertionError(message + ": expected " + expected + " but got " + actual);
        }
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}