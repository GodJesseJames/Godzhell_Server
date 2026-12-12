import java.util.HashMap;
import java.util.Map;

public final class SaplingSystemTest {
    public static void main(String[] args) {
        testSpeciesMappings();
        testBankGrowthAfterFifteenMinutes();
        testBankTimerStartsAndRestartsWhenQuantityIncreases();
        testWithdrawingAllSeedlingsClearsTimer();
        testWateringCanCharges();
        testPlantWateringCanCharges();
    }

    private static void testSpeciesMappings() {
        int[] seeds = {
                ItemIDs.ACORN, ItemIDs.WILLOW_SEED, ItemIDs.MAPLE_SEED, ItemIDs.YEW_SEED,
                ItemIDs.MAGIC_SEED, ItemIDs.SPIRIT_SEED, ItemIDs.APPLE_TREE_SEED,
                ItemIDs.BANANA_TREE_SEED, ItemIDs.ORANGE_TREE_SEED, ItemIDs.CURRY_TREE_SEED,
                ItemIDs.PINEAPPLE_SEED, ItemIDs.PAPAYA_TREE_SEED, ItemIDs.PALM_TREE_SEED,
                ItemIDs.CALQUAT_TREE_SEED
        };
        int[] seedlings = {
                ItemIDs.OAK_SEEDLING, ItemIDs.WILLOW_SEEDLING, ItemIDs.MAPLE_SEEDLING,
                ItemIDs.YEW_SEEDLING, ItemIDs.MAGIC_SEEDLING, ItemIDs.SPIRIT_SEEDLING,
                ItemIDs.APPLE_SEEDLING, ItemIDs.BANANA_SEEDLING, ItemIDs.ORANGE_SEEDLING,
                ItemIDs.CURRY_SEEDLING, ItemIDs.PINEAPPLE_SEEDLING, ItemIDs.PAPAYA_SEEDLING,
                ItemIDs.PALM_SEEDLING, ItemIDs.CALQUAT_SEEDLING
        };
        int[] watered = {
                ItemIDs.OAK_SEEDLING_2, ItemIDs.WILLOW_SEEDLING_2, ItemIDs.MAPLE_SEEDLING_2,
                ItemIDs.YEW_SEEDLING_2, ItemIDs.MAGIC_SEEDLING_2, ItemIDs.SPIRIT_SEEDLING_2,
                ItemIDs.APPLE_SEEDLING_2, ItemIDs.BANANA_SEEDLING_2, ItemIDs.ORANGE_SEEDLING_2,
                ItemIDs.CURRY_SEEDLING_2, ItemIDs.PINEAPPLE_SEEDLING_2, ItemIDs.PAPAYA_SEEDLING_2,
                ItemIDs.PALM_SEEDLING_2, ItemIDs.CALQUAT_SEEDLING_2
        };
        int[] saplings = {
                ItemIDs.OAK_SAPLING, ItemIDs.WILLOW_SAPLING, ItemIDs.MAPLE_SAPLING,
                ItemIDs.YEW_SAPLING, ItemIDs.MAGIC_SAPLING, ItemIDs.SPIRIT_SAPLING,
                ItemIDs.APPLE_SAPLING, ItemIDs.BANANA_SAPLING, ItemIDs.ORANGE_SAPLING,
                ItemIDs.CURRY_SAPLING, ItemIDs.PINEAPPLE_SAPLING, ItemIDs.PAPAYA_SAPLING,
                ItemIDs.PALM_SAPLING, ItemIDs.CALQUAT_SAPLING
        };
        for (int i = 0; i < seeds.length; i++) {
            assertEquals(seedlings[i], SaplingSystem.seedlingForSeed(seeds[i]), "seedling mapping " + i);
            assertEquals(watered[i], SaplingSystem.wateredSeedlingFor(seedlings[i]), "watered mapping " + i);
            assertEquals(saplings[i], SaplingSystem.saplingForWateredSeedling(watered[i]), "sapling mapping " + i);
        }
        assertEquals(-1, SaplingSystem.seedlingForSeed(ItemIDs.POTATO_SEED), "unrelated seed mapping");
    }

    private static void testBankGrowthAfterFifteenMinutes() {
        int[] bankItems = {
                ItemIDs.OAK_SEEDLING_2 + 1, ItemIDs.APPLE_SEEDLING_2 + 1,
                ItemIDs.OAK_SEEDLING + 1, ItemIDs.COINS + 1
        };
        long[] bankAmounts = {2, 1, 1, 150};
        Map<Integer, Long> bankedSince = new HashMap<>();
        Map<Integer, Long> previousAmounts = new HashMap<>();
        long startedAt = 1_000L;
        bankedSince.put(ItemIDs.OAK_SEEDLING_2, startedAt);
        bankedSince.put(ItemIDs.APPLE_SEEDLING_2, startedAt);
        previousAmounts.put(ItemIDs.OAK_SEEDLING_2, 2L);
        previousAmounts.put(ItemIDs.APPLE_SEEDLING_2, 1L);

        boolean grewEarly = SaplingSystem.processBankedItems(bankItems, bankAmounts, bankedSince,
                previousAmounts, startedAt + SaplingSystem.GROW_TIME_MILLIS - 1);
        assertFalse(grewEarly, "seedlings must not grow before 15 minutes");
        assertEquals(ItemIDs.OAK_SEEDLING_2 + 1, bankItems[0], "oak remains a watered seedling before timeout");

        boolean grew = SaplingSystem.processBankedItems(bankItems, bankAmounts, bankedSince,
                previousAmounts, startedAt + SaplingSystem.GROW_TIME_MILLIS);
        assertTrue(grew, "bank should update after seedlings mature");
        assertEquals(ItemIDs.OAK_SAPLING + 1, bankItems[0], "oak seedling matures");
        assertEquals(ItemIDs.APPLE_SAPLING + 1, bankItems[1], "apple seedling matures");
        assertEquals(ItemIDs.OAK_SEEDLING + 1, bankItems[2], "unwatered seedling is unchanged");
        assertEquals(ItemIDs.COINS + 1, bankItems[3], "unrelated bank item is unchanged");
        assertEquals(2L, bankAmounts[0], "oak quantity is preserved");
        assertFalse(bankedSince.containsKey(ItemIDs.OAK_SEEDLING_2), "mature timer is cleared");
    }

    private static void testBankTimerStartsAndRestartsWhenQuantityIncreases() {
        int[] bankItems = {ItemIDs.WILLOW_SEEDLING_2 + 1};
        long[] bankAmounts = {1};
        Map<Integer, Long> bankedSince = new HashMap<>();
        Map<Integer, Long> previousAmounts = new HashMap<>();

        SaplingSystem.processBankedItems(bankItems, bankAmounts, bankedSince, previousAmounts, 5_000L);
        assertEquals(5_000L, bankedSince.get(ItemIDs.WILLOW_SEEDLING_2), "timer starts on bank deposit");

        bankAmounts[0] = 2;
        SaplingSystem.processBankedItems(bankItems, bankAmounts, bankedSince, previousAmounts, 8_000L);
        assertEquals(8_000L, bankedSince.get(ItemIDs.WILLOW_SEEDLING_2), "new deposit restarts timer");
        assertFalse(SaplingSystem.processBankedItems(bankItems, bankAmounts, bankedSince, previousAmounts,
                8_000L + SaplingSystem.GROW_TIME_MILLIS - 1), "newly deposited seedlings wait full duration");
    }

    private static void testWithdrawingAllSeedlingsClearsTimer() {
        int[] bankItems = {0};
        long[] bankAmounts = {0};
        Map<Integer, Long> bankedSince = new HashMap<>();
        Map<Integer, Long> previousAmounts = new HashMap<>();
        bankedSince.put(ItemIDs.MAGIC_SEEDLING_2, 100L);
        previousAmounts.put(ItemIDs.MAGIC_SEEDLING_2, 1L);

        SaplingSystem.processBankedItems(bankItems, bankAmounts, bankedSince, previousAmounts, 200L);
        assertFalse(bankedSince.containsKey(ItemIDs.MAGIC_SEEDLING_2), "timer clears when item leaves bank");
    }

    private static void testWateringCanCharges() {
        assertTrue(SaplingSystem.isWateringCan(ItemIDs.WATERING_CAN), "empty watering can is recognized");
        assertEquals(-1, SaplingSystem.wateringCanAfterUse(ItemIDs.WATERING_CAN), "empty can cannot water");
        assertEquals(ItemIDs.WATERING_CAN,
                SaplingSystem.wateringCanAfterUse(ItemIDs.WATERING_CAN1), "last charge empties can");
        assertEquals(ItemIDs.WATERING_CAN7,
                SaplingSystem.wateringCanAfterUse(ItemIDs.WATERING_CAN8), "full can loses one charge");
        assertEquals(-1, SaplingSystem.wateringCanAfterUse(ItemIDs.WATERING_CAN_NOTED), "noted can cannot water");
    }

    private static void testPlantWateringCanCharges() {
        assertEquals(-1, Plant.wateringCanAfterUse(ItemIDs.WATERING_CAN), "empty can cannot water a plant");
        assertEquals(-1, Plant.wateringCanAfterUse(ItemIDs.WATERING_CAN_NOTED), "noted can cannot water a plant");
        assertEquals(ItemIDs.WATERING_CAN, Plant.wateringCanAfterUse(ItemIDs.WATERING_CAN1),
                "plant watering consumes the last can charge");
        assertEquals(ItemIDs.WATERING_CAN7, Plant.wateringCanAfterUse(ItemIDs.WATERING_CAN8),
                "plant watering consumes one charge from a full can");
        assertEquals(25025, Plant.wateringCanAfterUse(25025), "magic watering can keeps its charge");
    }

    private static void assertEquals(long expected, long actual, String message) {
        if (expected != actual) {
            throw new AssertionError(message + ": expected " + expected + " but got " + actual);
        }
    }

    private static void assertTrue(boolean value, String message) {
        if (!value) {
            throw new AssertionError(message);
        }
    }

    private static void assertFalse(boolean value, String message) {
        if (value) {
            throw new AssertionError(message);
        }
    }
}