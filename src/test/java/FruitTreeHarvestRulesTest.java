public final class FruitTreeHarvestRulesTest {
    public static void main(String[] args) {
        testFruitTreeMenuOptionMapping();
        testFruitTreeStageDefinitions();
        testFruitTreesDoNotNeedWatering();
        testPickingLowersFruitTreeState();
        testFruitPickingRequiresMaturity();
        testFruitCapacity();
        testFruitRegrowthDelay();
    }

    private static void testFruitTreeMenuOptionMapping() {
        if (Plant.FRUIT_TREE_PICK_FRUIT_OPTION != 1 || Plant.FRUIT_TREE_CHECK_HEALTH_OPTION != 2) {
            throw new AssertionError("Fruit-tree menu options should pick fruit first and check health second");
        }
    }

    private static void testFruitTreesDoNotNeedWatering() {
        if (Plant.requiresWatering(SeedType.FRUIT_TREE)) {
            throw new AssertionError("Fruit trees should not require watering");
        }
        if (!Plant.requiresWatering(SeedType.ALLOTMENT)) {
            throw new AssertionError("Allotments should continue to require watering");
        }
        if (Plant.requiresWatering(SeedType.HERB)) {
            throw new AssertionError("Herbs should continue to grow without watering");
        }
    }

    private static void testFruitTreeStageDefinitions() {
        assertFruitTreeStates(Plants.APPLE_TREE, 0x08, 0x14, 0x0e, 0x21, 0x22, 22.0, 1199.5, 8.5);
        assertFruitTreeStates(Plants.BANANA_TREE, 0x23, 0x2f, 0x29, 0x3c, 0x3d, 28.0, 1750.5, 10.5);
        assertFruitTreeStates(Plants.ORANGE_TREE, 0x48, 0x54, 0x4e, 0x61, 0x62, 35.5, 2470.2, 13.5);
        assertFruitTreeStates(Plants.CURRY_TREE, 0x63, 0x6f, 0x69, 0x7c, 0x7d, 40.0, 2906.9, 15.0);
        assertFruitTreeStates(Plants.PINEAPPLE_TREE, 0x88, 0x94, 0x8e, 0xa1, 0xa2, 57.0, 4605.7, 21.5);
        assertFruitTreeStates(Plants.PAPAYA_TREE, 0xa3, 0xaf, 0xa9, 0xbc, 0xbd, 72.0, 6146.4, 27.0);
        assertFruitTreeStates(Plants.PALM_TREE, 0xc8, 0xd4, 0xce, 0xe1, 0xe2, 170.5, 10150.1, 41.5);
    }

    private static void assertFruitTreeStates(Plants plant, int startingState, int endingState, int limitState,
                                              int stumpState, int checkHealthState, double plantingXp,
                                              double checkHealthXp, double harvestXp) {
        if (plant.healthy != startingState || plant.diseased != endingState || plant.dead != limitState
                || plant.treeStump != stumpState || plant.checkHealth != checkHealthState
                || plant.stages != endingState - startingState || plant.minutes != 120 || plant.getMinutes() != 120
                || plant.plantExperience != plantingXp || plant.checkHealthExperience != checkHealthXp
                || plant.harvestExperience != harvestXp) {
            throw new AssertionError("Unexpected 2006Scape fruit-tree data for " + plant.name());
        }
        Plant plantedTree = new Plant(0, plant.ordinal());
        plantedTree.stage = plant.stages;
        if (plantedTree.getConfig() != endingState) {
            throw new AssertionError("Mature " + plant.name() + " should use its ending state");
        }
        plantedTree.healthChecked = true;
        if (plantedTree.getConfig() != checkHealthState) {
            throw new AssertionError("Checked " + plant.name() + " should use its check-health state");
        }
    }

    private static void testFruitPickingRequiresMaturity() {
        int maximumStage = Plants.APPLE_TREE.stages;
        if (FruitTreeHarvestRules.canPick(maximumStage - 1, maximumStage, 0)) {
            throw new AssertionError("An immature fruit tree cannot be picked");
        }
        if (!FruitTreeHarvestRules.canPick(maximumStage, maximumStage, 0)) {
            throw new AssertionError("A mature fruit tree should be pickable");
        }
    }

    private static void testPickingLowersFruitTreeState() {
        Plants plant = Plants.APPLE_TREE;
        Plant tree = new Plant(0, plant.ordinal());
        tree.stage = plant.stages;

        int previousState = tree.getConfig();
        for (int fruitCount = 1; fruitCount <= FruitTreeHarvestRules.FRUIT_CAPACITY; fruitCount++) {
            tree.harvested = (byte) fruitCount;
            int currentState = tree.getConfig();
            if (currentState >= previousState) {
                throw new AssertionError("Picking fruit should lower the tree config state");
            }
            if (fruitCount == 4 && currentState != plant.diseased - 4) {
                throw new AssertionError("Picking four apples should keep the tree in its mature fruiting states");
            }
            previousState = currentState;
        }
        if (previousState != plant.dead) {
            throw new AssertionError("A depleted fruit tree should reach its fruit-depleted state");
        }

        tree.harvested = 0;
        tree.healthChecked = true;
        if (tree.getConfig() != plant.checkHealth) {
            throw new AssertionError("An unharvested healthy tree should show its health-check state");
        }
        tree.harvested = 1;
        if (tree.getConfig() >= plant.checkHealth) {
            throw new AssertionError("Picking fruit should replace the health-check state with the lowered tree state");
        }
    }

    private static void testFruitCapacity() {
        int maximumStage = Plants.APPLE_TREE.stages;
        int harvested = 0;
        for (int i = 0; i < FruitTreeHarvestRules.FRUIT_CAPACITY; i++) {
            if (!FruitTreeHarvestRules.canPick(maximumStage, maximumStage, harvested)) {
                throw new AssertionError("Fruit should be available before the tree is depleted");
            }
            harvested = FruitTreeHarvestRules.nextHarvestedCount(harvested);
        }
        if (harvested != FruitTreeHarvestRules.FRUIT_CAPACITY
                || FruitTreeHarvestRules.canPick(maximumStage, maximumStage, harvested)) {
            throw new AssertionError("A fruit tree should stop yielding after six fruits");
        }
    }

    private static void testFruitRegrowthDelay() {
        int maximumStage = Plants.APPLE_TREE.stages;
        long lastHarvest = 10_000L;
        if (FruitTreeHarvestRules.shouldRegrow(maximumStage, maximumStage, 6, lastHarvest,
                lastHarvest + FruitTreeHarvestRules.REGROWTH_MILLIS - 1)) {
            throw new AssertionError("Fruit must not regrow before the full delay");
        }
        if (!FruitTreeHarvestRules.shouldRegrow(maximumStage, maximumStage, 6, lastHarvest,
                lastHarvest + FruitTreeHarvestRules.REGROWTH_MILLIS)) {
            throw new AssertionError("Fruit should regrow when the delay expires");
        }
        if (FruitTreeHarvestRules.shouldRegrow(maximumStage - 1, maximumStage, 6, lastHarvest,
                lastHarvest + FruitTreeHarvestRules.REGROWTH_MILLIS)) {
            throw new AssertionError("An immature tree must not regrow fruit");
        }
    }
}