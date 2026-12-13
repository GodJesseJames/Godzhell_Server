public final class ObjectInteractionIdsTest {
    public static void main(String[] args) {
        testBankObjects();
        testThievingStalls();
        testFurnaces();
    }

    private static void testBankObjects() {
        int[] bankIds = {
                ObjectIDs.BANK_BOOTH, ObjectIDs.BANK_BOOTH_2, ObjectIDs.BANK_BOOTH_3,
                ObjectIDs.BANK_BOOTH_4, ObjectIDs.BANK_BOOTH_5, ObjectIDs.BANK_BOOTH_6,
                ObjectIDs.BANK_BOOTH_7, ObjectIDs.BANK_BOOTH_8, ObjectIDs.BANK_BOOTH_9,
                ObjectIDs.BANK_BOOTH_10, ObjectIDs.BANK_BOOTH_11, ObjectIDs.BANK_BOOTH_12,
                ObjectIDs.BANK_BOOTH_13, ObjectIDs.BANK_BOOTH_14, ObjectIDs.BANK_CHEST,
                ObjectIDs.BANK_CHEST_2, ObjectIDs.BANK_CHEST_3
        };
        for (int bankId : bankIds) {
            assertTrue(ObjectInteractionIds.isBankObject(bankId), "bank object " + bankId);
            assertTrue(ObjectInteractionIds.isKnownInteraction(bankId), "bank routing " + bankId);
        }
        assertFalse(ObjectInteractionIds.isBankObject(ObjectIDs.CLOSED_BANK_BOOTH),
                "closed bank booth is not an active bank object");
    }

    private static void testThievingStalls() {
        int[] stallIds = {
                ObjectIDs.SILK_STALL_2, ObjectIDs.BAKERS_STALL, ObjectIDs.GEM_STALL_2,
                ObjectIDs.FUR_STALL_2, ObjectIDs.SPICE_STALL_2, ObjectIDs.SILVER_STALL_2,
                ObjectIDs.GENERAL_STALL, ObjectIDs.MAGIC_STALL, ObjectIDs.SCIMITAR_STALL,
                ObjectIDs.TEA_STALL
        };
        for (int stallId : stallIds) {
            assertTrue(ObjectInteractionIds.isThievingStall(stallId), "thieving stall " + stallId);
            assertTrue(ObjectInteractionIds.isKnownInteraction(stallId), "stall routing " + stallId);
        }
        assertFalse(ObjectInteractionIds.isThievingStall(ObjectIDs.BANK_BOOTH),
                "bank booth is not a thieving stall");
    }

    private static void testFurnaces() {
        int[] furnaceIds = {11666, 9390};
        for (int furnaceId : furnaceIds) {
            assertTrue(ObjectInteractionIds.isKnownInteraction(furnaceId),
                    "furnace action-2 routing " + furnaceId);
        }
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