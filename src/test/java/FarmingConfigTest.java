public final class FarmingConfigTest {
    public static void main(String[] args) {
        testClosestPatchSelectionAcrossRegions();
        testLegacyPatchOrdinalsRemainStable();
        testAllotmentConfigIds();
        testSharedPatchConfigIds();
        testMainHopsConfigId();
        testMainHopsConfigPacking();
        testMainTreeConfigId();
        testMainTreeConfigPacking();
        testFruitTreeConfigPacking();
        testCatherbyFaladorAllotmentConfigPacking();
        testPhasmatysArdougneAllotmentConfigPacking();
        testSharedHerbFlowerConfigPacking();
    }

    private static void testClosestPatchSelectionAcrossRegions() {
        assertClosestPatch(2860, 3434, FarmingPatches.CATHERBY_FRUIT_TREE);
        assertClosestPatch(3229, 3459, FarmingPatches.VARROCK_TREE);
        assertClosestPatch(2617, 3225, FarmingPatches.ARDOUGNE_BUSH);
        assertClosestPatch(3192, 3230, FarmingPatches.LUMBRIDGE_TREE);
    }

    private static void testLegacyPatchOrdinalsRemainStable() {
        if (FarmingPatches.LEGACY_UNUSED_16.ordinal() != 16
                || FarmingPatches.LEGACY_UNUSED_19.ordinal() != 19
                || FarmingPatches.LUMBRIDGE_TREE.ordinal() != 20) {
            throw new AssertionError("Legacy farming patch ordinals changed");
        }
    }

    private static void testAllotmentConfigIds() {
        if (Farming.FALADOR_AND_CATHERBY_CONFIG != 504 || Farming.ARDOUGNE_AND_PHASMATYS_CONFIG != 505) {
            throw new AssertionError("Unexpected shared allotment config IDs");
        }
    }

    private static void testSharedPatchConfigIds() {
        if (Farming.HERB_PATCH_CONFIG != 515 || Farming.FLOWER_PATCH_CONFIG != 508) {
            throw new AssertionError("Unexpected shared herb/flower config IDs");
        }
    }

    private static void testMainTreeConfigId() {
        if (Farming.MAIN_TREE_CONFIG != 502) {
            throw new AssertionError("Unexpected main tree config ID");
        }
    }

    private static void testMainHopsConfigId() {
        if (Farming.MAIN_HOPS_CONFIG != 506) {
            throw new AssertionError("Unexpected main hops config ID");
        }
    }

    private static void testMainHopsConfigPacking() {
        int actual = Farming.hopsConfigValue(1, 2, 3, 4);
        if (actual != 0x02010403) {
            throw new AssertionError("Expected main hops config 0x02010403 but got 0x"
                    + Integer.toHexString(actual));
        }
    }

    private static void testMainTreeConfigPacking() {
        int actual = Farming.treeConfigValue(1, 2, 3, 4);
        if (actual != 0x02010403) {
            throw new AssertionError("Expected main tree config 0x02010403 but got 0x"
                    + Integer.toHexString(actual));
        }
    }

    private static void testFruitTreeConfigPacking() {
        int actual = Farming.fruitTreeConfigValue(1, 2, 3, 4);
        if (actual != 0x02010403) {
            throw new AssertionError("Expected fruit-tree config 0x02010403 but got 0x"
                    + Integer.toHexString(actual));
        }
    }

    private static void testCatherbyFaladorAllotmentConfigPacking() {
        int actual = Farming.allotmentConfigValue(1, 2, 3, 4);
        if (actual != 0x02010403) {
            throw new AssertionError("Expected Catherby/Falador allotment config 0x02010403 but got 0x"
                    + Integer.toHexString(actual));
        }
    }

    private static void testPhasmatysArdougneAllotmentConfigPacking() {
        int actual = Farming.phasmatysArdougneConfigValue(1, 2, 3, 4);
        if (actual != 0x02010403) {
            throw new AssertionError("Expected Phasmatys/Ardougne allotment config 0x02010403 but got 0x"
                    + Integer.toHexString(actual));
        }
    }

    private static void testSharedHerbFlowerConfigPacking() {
        int actual = Farming.sharedPatchConfigValue(1, 2, 3, 4);
        if (actual != 0x04030102) {
            throw new AssertionError("Expected shared patch config 0x04030102 but got 0x"
                    + Integer.toHexString(actual));
        }
    }

    private static void assertClosestPatch(int x, int y, FarmingPatches expected) {
        FarmingPatches actual = Farming.closestPatch(x, y);
        if (actual != expected) {
            throw new AssertionError("Expected closest patch " + expected + " but got " + actual);
        }
    }
}