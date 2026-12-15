public final class FarmingWoodcuttingTest {
    public static void main(String[] args) {
        testFarmTreeChopEligibility();
        testMapleHealthCheckActionFallback();
        testTreeHealthCheckAndChopCycle();
        testCheckedFarmTreeStateStaysChecked();
        testFarmTreeActionsAreDistinct();
        testFarmTreeHealthCheckConfigValues();
        testChoppedFarmTreeUsesStumpConfig();
        testChoppedFarmTreesRespawnAfterWoodcuttingDelay();
        testFarmTreeWoodcuttingMapping();
    }

    private static void testFarmTreeChopEligibility() {
        Plant plant = new Plant(FarmingPatches.LUMBRIDGE_TREE.ordinal(), Plants.OAK_TREE.ordinal());
        if (plant.canBeChopped()) {
            throw new AssertionError("An immature farming tree must not be chop-eligible");
        }
        if (plant.needsTreeHealthCheck()) {
            throw new AssertionError("An immature farming tree must not offer its health check yet");
        }

        plant.stage = Plants.OAK_TREE.stages;
        if (plant.canBeChopped()) {
            throw new AssertionError("A mature farming tree must be health-checked before chopping");
        }
        if (!plant.needsTreeHealthCheck()) {
            throw new AssertionError("The mature tree's first action must check its health before chopping");
        }
        plant.healthChecked = true;
        if (plant.needsTreeHealthCheck() || !plant.canBeChopped() || plant.getConfig() != Plants.OAK_TREE.checkHealth) {
            throw new AssertionError("A health-checked mature farming tree should allow chopping and update its config");
        }
    }

    private static void testMapleHealthCheckActionFallback() {
        Plant maple = new Plant(FarmingPatches.LUMBRIDGE_TREE.ordinal(), Plants.MAPLE_TREE.ordinal());
        maple.stage = Plants.MAPLE_TREE.stages;

        if (!Woodcutting.shouldCheckFarmTreeHealth("Chop down", maple)) {
            throw new AssertionError("A mature unchecked maple must be health-checked even if its resolved action says chop");
        }

        maple.healthChecked = true;
        if (Woodcutting.shouldCheckFarmTreeHealth("Chop down", maple) || !maple.canBeChopped()) {
            throw new AssertionError("A checked maple must proceed to chopping instead of being checked again");
        }
    }

    private static void testTreeHealthCheckAndChopCycle() {
        Plant tree = new Plant(FarmingPatches.LUMBRIDGE_TREE.ordinal(), Plants.OAK_TREE.ordinal());
        tree.stage = Plants.OAK_TREE.stages;

        if (!Woodcutting.shouldCheckFarmTreeHealth("Check-health", tree)) {
            throw new AssertionError("A mature unchecked tree must offer one health check");
        }

        tree.healthChecked = true;
        if (Woodcutting.shouldCheckFarmTreeHealth("Check-health", tree)
                || !Woodcutting.shouldChopFarmTree("Check-health", tree)
                || !Woodcutting.shouldChopFarmTree("Chop down", tree)) {
            throw new AssertionError("A checked tree must stop offering health checks and allow chopping");
        }

        tree.time = 10_000L;
        tree.setChopped(true);
        if (!tree.respawnIfReady(tree.time + Tree.OAK.getRespawnTimeMillis())) {
            throw new AssertionError("The chopped farming tree must respawn after its Woodcutting delay");
        }
        if (!tree.healthChecked || Woodcutting.shouldCheckFarmTreeHealth("Chop down", tree)
                || !Woodcutting.shouldChopFarmTree("Chop down", tree)) {
            throw new AssertionError("A respawned tree must keep its one-time health check and remain chop-eligible");
        }

        tree.time += Tree.OAK.getRespawnTimeMillis();
        tree.setChopped(true);
        if (!tree.respawnIfReady(tree.time + Tree.OAK.getRespawnTimeMillis()) || !tree.healthChecked
                || !Woodcutting.shouldChopFarmTree("Chop down", tree)) {
            throw new AssertionError("A farming tree must remain chop-eligible after every respawn");
        }
    }

    private static void testFarmTreeActionsAreDistinct() {
        if (!Woodcutting.isCheckHealthAction("Check-health")
                || Woodcutting.isChopAction("Check-health")
                || !Woodcutting.isChopAction("Chop down")
                || Woodcutting.isCheckHealthAction("Chop down")) {
            throw new AssertionError("Farm tree actions must route health checks and chopping separately");
        }
    }

    private static void testFarmTreeHealthCheckConfigValues() {
        assertHealthCheckConfig(Plants.OAK_TREE, 0x0d);
        assertHealthCheckConfig(Plants.WILLOW_TREE, 0x16);
        assertHealthCheckConfig(Plants.MAPLE_TREE, 0x21);
        assertHealthCheckConfig(Plants.YEW_TREE, 0x2e);
        assertHealthCheckConfig(Plants.Magic_TREE, 0x3d);
    }

    private static void testCheckedFarmTreeStateStaysChecked() {
        Plants[] treeTypes = {Plants.OAK_TREE, Plants.WILLOW_TREE, Plants.MAPLE_TREE, Plants.YEW_TREE, Plants.Magic_TREE};
        for (Plants treeType : treeTypes) {
            Plant plant = new Plant(FarmingPatches.LUMBRIDGE_TREE.ordinal(), treeType.ordinal());
            plant.stage = treeType.stages;
            plant.healthChecked = true;

            for (int tick = 0; tick < 3; tick++) {
                plant.process(null);
            }
            if (!plant.healthChecked || plant.getConfig() != treeType.checkHealth || !plant.canBeChopped()) {
                throw new AssertionError(treeType + " must stay in its checked state until chopped");
            }
        }
    }

    private static void assertHealthCheckConfig(Plants treeType, int expectedConfig) {
        Plant plant = new Plant(FarmingPatches.LUMBRIDGE_TREE.ordinal(), treeType.ordinal());
        plant.stage = treeType.stages;
        plant.healthChecked = true;

        if (plant.getConfig() != expectedConfig || treeType.checkHealth != expectedConfig
                || treeType.treeStump != expectedConfig + 1) {
            throw new AssertionError(treeType + " must use the single state after maturity for health check and the next state for its stump");
        }
    }

    private static void testChoppedFarmTreeUsesStumpConfig() {
        Plant plant = new Plant(FarmingPatches.LUMBRIDGE_TREE.ordinal(), Plants.OAK_TREE.ordinal());
        plant.stage = Plants.OAK_TREE.stages;
        plant.setChopped(true);

        if (Plants.OAK_TREE.treeStump != 0x0e || Plants.WILLOW_TREE.treeStump != 0x17
                || Plants.MAPLE_TREE.treeStump != 0x22 || Plants.YEW_TREE.treeStump != 0x2f
                || Plants.Magic_TREE.treeStump != 0x3e || plant.getConfig() != 0x0e) {
            throw new AssertionError("A chopped farming tree must use its configured stump state");
        }
        int treeConfig = Farming.treeConfigValue(0, plant.getConfig(), 0, 0);
        if (((treeConfig >>> 24) & 0xFF) != 0x0e) {
            throw new AssertionError("The farming stump state must be sent in the Lumbridge tree config slot");
        }

        Plant fruitTree = new Plant(FarmingPatches.CATHERBY_FRUIT_TREE.ordinal(), Plants.APPLE_TREE.ordinal());
        fruitTree.stage = Plants.APPLE_TREE.stages;
        fruitTree.setChopped(true);
        if (fruitTree.getConfig() != Plants.APPLE_TREE.treeStump
                || Tree.forFarmingPlant(Plants.APPLE_TREE.ordinal()) != Tree.NORMAL) {
            throw new AssertionError("A chopped farming fruit tree must use its stump config and normal logs");
        }
        int fruitTreeConfig = Farming.fruitTreeConfigValue(0, fruitTree.getConfig(), 0, 0);
        if (((fruitTreeConfig >>> 24) & 0xFF) != Plants.APPLE_TREE.treeStump) {
            throw new AssertionError("The fruit-tree stump state must be sent in its varbit-backed config slot");
        }
    }

    private static void testFarmTreeWoodcuttingMapping() {
        if (Tree.forFarmingPlant(Plants.OAK_TREE.ordinal()) != Tree.OAK
                || Tree.forFarmingPlant(Plants.WILLOW_TREE.ordinal()) != Tree.WILLOW_2
                || Tree.forFarmingPlant(Plants.MAPLE_TREE.ordinal()) != Tree.MAPLE
                || Tree.forFarmingPlant(Plants.YEW_TREE.ordinal()) != Tree.YEW
                || Tree.forFarmingPlant(Plants.Magic_TREE.ordinal()) != Tree.MAGIC) {
            throw new AssertionError("Farming tree seeds must map to their Woodcutting tree types");
        }
    }

    private static void testChoppedFarmTreesRespawnAfterWoodcuttingDelay() {
        assertRespawnDelay(Plants.OAK_TREE, FarmingPatches.LUMBRIDGE_TREE, Tree.OAK, 0);
        assertRespawnDelay(Plants.WILLOW_TREE, FarmingPatches.LUMBRIDGE_TREE, Tree.WILLOW_2, 0);
        assertRespawnDelay(Plants.MAPLE_TREE, FarmingPatches.LUMBRIDGE_TREE, Tree.MAPLE, 0);
        assertRespawnDelay(Plants.YEW_TREE, FarmingPatches.LUMBRIDGE_TREE, Tree.YEW, 0);
        assertRespawnDelay(Plants.Magic_TREE, FarmingPatches.LUMBRIDGE_TREE, Tree.MAGIC, 0);
        assertRespawnDelay(Plants.APPLE_TREE, FarmingPatches.CATHERBY_FRUIT_TREE, Tree.NORMAL, 3);
    }

    private static void assertRespawnDelay(Plants treeType, FarmingPatches patch, Tree woodcuttingTree, int harvested) {
        Plant plant = new Plant(patch.ordinal(), treeType.ordinal());
        plant.stage = treeType.stages;
        plant.healthChecked = true;
        plant.harvested = (byte) harvested;
        plant.time = 10_000L;
        plant.setChopped(true);

        long respawnAt = plant.time + woodcuttingTree.getRespawnTimeMillis();
        if (plant.respawnIfReady(respawnAt - 1L) || !plant.isChopped()) {
            throw new AssertionError(treeType + " must remain a stump until its Woodcutting respawn delay expires");
        }
        if (!plant.respawnIfReady(respawnAt) || plant.isChopped() || !plant.healthChecked
                || plant.harvested != 0 || plant.getConfig() == treeType.treeStump) {
            throw new AssertionError(treeType + " must regrow with its health check preserved and fruit restored");
        }
        if (!plant.canBeChopped()) {
            throw new AssertionError("A respawned farm tree must remain eligible for chopping");
        }
    }
}