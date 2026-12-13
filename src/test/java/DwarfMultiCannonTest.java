public final class DwarfMultiCannonTest {
    public static void main(String[] args) {
        testAllEightFiringArcs();
        testCannonRange();
        testSingleCombatTargeting();
        testCannonballLoadingCapacity();
        testCannonballInventorySlotValidation();
        testCannonDamageUsesNpcHitUpdate();
        testCannonVariants();
        testCannonPickupStagesAndOwnership();
    }

    private static void testAllEightFiringArcs() {
        assertTrue(DwarfMultiCannon.isNpcInCannonArc(1, 100, 100, 100, 101), "north arc");
        assertTrue(DwarfMultiCannon.isNpcInCannonArc(2, 100, 100, 101, 101), "north-east arc");
        assertTrue(DwarfMultiCannon.isNpcInCannonArc(3, 100, 100, 101, 100), "east arc");
        assertTrue(DwarfMultiCannon.isNpcInCannonArc(4, 100, 100, 101, 99), "south-east arc");
        assertTrue(DwarfMultiCannon.isNpcInCannonArc(5, 100, 100, 100, 99), "south arc");
        assertTrue(DwarfMultiCannon.isNpcInCannonArc(6, 100, 100, 99, 99), "south-west arc");
        assertTrue(DwarfMultiCannon.isNpcInCannonArc(7, 100, 100, 99, 100), "west arc");
        assertTrue(DwarfMultiCannon.isNpcInCannonArc(8, 100, 100, 99, 101), "north-west arc");
        assertFalse(DwarfMultiCannon.isNpcInCannonArc(1, 100, 100, 100, 99), "north cannon does not target south");
    }

    private static void testCannonRange() {
        assertTrue(DwarfMultiCannon.isWithinCannonRange(100, 100, 108, 108), "eight tile diagonal range");
        assertFalse(DwarfMultiCannon.isWithinCannonRange(100, 100, 109, 100), "target beyond eight tiles");
    }

    private static void testSingleCombatTargeting() {
        assertTrue(DwarfMultiCannon.canAttackNPC(false, false, 0, 1), "unengaged NPC in single combat");
        assertTrue(DwarfMultiCannon.canAttackNPC(false, true, 1, 1), "NPC already engaged by cannon owner");
        assertFalse(DwarfMultiCannon.canAttackNPC(false, true, 2, 1), "NPC engaged by another player");
        assertTrue(DwarfMultiCannon.canAttackNPC(true, true, 2, 1), "multi combat permits another player target");
    }

    private static void testCannonballLoadingCapacity() {
        assertEquals(30, DwarfMultiCannon.getCannonballLoadAmount(0, 50), "empty cannon loads up to capacity");
        assertEquals(10, DwarfMultiCannon.getCannonballLoadAmount(20, 15), "partially loaded cannon uses remaining capacity");
        assertEquals(0, DwarfMultiCannon.getCannonballLoadAmount(30, 15), "full cannon does not load more balls");
        assertEquals(0, DwarfMultiCannon.getCannonballLoadAmount(0, -1), "no inventory balls means no transfer");
    }

    private static void testCannonballInventorySlotValidation() {
        assertTrue(DwarfMultiCannon.isCannonballInSlot(new int[] { ItemIDs.CANNONBALL + 1 }, 0),
                "inventory slot contains cannonballs");
        assertFalse(DwarfMultiCannon.isCannonballInSlot(new int[] { ItemIDs.CANNONBALL + 1 }, -1),
                "negative inventory slot is rejected");
        assertFalse(DwarfMultiCannon.isCannonballInSlot(new int[] { ItemIDs.CANNONBALL + 1 }, 1),
                "out-of-range inventory slot is rejected");
        assertFalse(DwarfMultiCannon.isCannonballInSlot(new int[] { ItemIDs.CANNON_BASE + 1 }, 0),
                "another item is not treated as cannonballs");
    }

    private static void testCannonDamageUsesNpcHitUpdate() {
        NPC npc = new NPC(0, 1);
        npc.HP = 40;

        DwarfMultiCannon.applyCannonDamage(npc, 12, 3);

        assertEquals(40, npc.HP, "cannon damage waits for the NPC hit update to lower HP");
        assertEquals(12, npc.hitDiff, "cannon hit amount is queued");
        assertTrue(npc.hitUpdateRequired && npc.updateRequired, "cannon hit is included in the NPC update");
        assertEquals(3, npc.StartKilling, "cannon owner is credited as the attacker");
        assertEquals(12, npc.Killing[3], "damage is recorded for the cannon owner");
    }

    private static void testCannonVariants() {
        assertTrue(DwarfMultiCannon.isCannonObject(ObjectIDs.DWARF_MULTICANNON),
                "standard cannon object is recognized");
        assertTrue(DwarfMultiCannon.isCannonObject(14977), "golden cannon object is recognized");
        assertTrue(DwarfMultiCannon.isCannonPickupObject(14977), "golden cannon can be picked up");
        assertTrue(DwarfMultiCannon.isCannonAssemblyObject(14979), "golden stand uses the first-click pickup action");
        assertFalse(DwarfMultiCannon.isCannonAssemblyObject(14977), "complete cannon keeps its first-click fire action");
        assertFalse(DwarfMultiCannon.isCannonObject(14978), "golden cannon base is not a firing object");
        assertTrue(DwarfMultiCannon.isCannonPickupObject(14978), "golden cannon base can be picked up");
        assertTrue(DwarfMultiCannon.isCannonBaseItem(ItemIDs.CANNON_BASE), "standard cannon base starts setup");
        assertTrue(DwarfMultiCannon.isCannonBaseItem(ItemIDs.CANNON_BASE_2), "golden cannon base starts setup");
        assertFalse(DwarfMultiCannon.isCannonBaseItem(ItemIDs.CANNON_BASE_NOTED_2),
                "noted cannon base cannot start setup");
    }

    private static void testCannonPickupStagesAndOwnership() {
        int[] cannonObjectIds = { ObjectIDs.CANNON_BASE, ObjectIDs.CANNON_STAND, ObjectIDs.CANNON_BASE_2,
                ObjectIDs.DWARF_MULTICANNON, 14978, 14979, 14980, 14977 };
        for (int objectId : cannonObjectIds) {
            assertTrue(DwarfMultiCannon.isCannonPickupObject(objectId),
                    "every cannon assembly stage can be picked up");
        }

        GlobalObject cannon = new GlobalObject(ObjectIDs.DWARF_MULTICANNON, 3200, 3200, 0);
        cannon.belongsTo = "CannonOwner";
        GlobalObject anotherCannon = new GlobalObject(14977, 3201, 3200, 0);
        anotherCannon.belongsTo = "AnotherPlayer";
        assertTrue(DwarfMultiCannon.isOwnedBy(cannon, "cannonowner"),
                "the owner can reclaim their cannon");
        assertFalse(DwarfMultiCannon.isOwnedBy(cannon, "AnotherPlayer"),
                "another player cannot reclaim someone else's cannon");
        assertFalse(DwarfMultiCannon.isOwnedBy(anotherCannon, "CannonOwner"),
                "cannon ownership is stored independently per object");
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

    private static void assertFalse(boolean condition, String message) {
        if (condition) {
            throw new AssertionError(message);
        }
    }
}