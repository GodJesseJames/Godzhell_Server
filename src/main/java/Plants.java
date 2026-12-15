import java.util.HashMap;
import java.util.Map;

public enum Plants {
    REDBERRY_BUSH(ItemIDs.REDBERRY_SEED, 1, ItemIDs.REDBERRIES, 0x05, 0x05 + 13, 0x05 + 19, 0x05 + 25, 0x3a, 10, 100, SeedType.BUSH, 11.5, 64, 4.5, 9),
    Cadavaberry_bush(ItemIDs.CADAVABERRY_SEED, 1, ItemIDs.CADAVA_BERRIES, 0x0f, 0x0f + 13, 0x0f + 19, 0x0f + 25, 0x3b, 22, 140, SeedType.BUSH, 18, 102.5, 7, 10),
    DWELLBERRY_BUSH(ItemIDs.DWELLBERRY_SEED, 1, ItemIDs.DWELLBERRIES, 0x1a, 0x1a + 13, 0x1a + 19, 0x1a + 25, 0x3c, 36, 140, SeedType.BUSH, 31.5, 177.5, 12, 11),
    JANGERBERRY_BUSH(ItemIDs.JANGERBERRY_SEED, 1, ItemIDs.JANGERBERRIES, 0x26, 0x26 + 13, 0x26 + 19, 0x26 + 25, 0x3d, 48, 160, SeedType.BUSH, 50.5, 284.5, 19, 12),
    WHITEBERRY_BUSH(ItemIDs.WHITEBERRY_SEED, 1, ItemIDs.WHITE_BERRIES, 0x33, 0x33 + 13, 0x33 + 19, 0x33 + 25, 0x3e, 59, 160, SeedType.BUSH, 78, 437.5, 29, 12),
    OAK_TREE(ItemIDs.OAK_SAPLING, 1, ItemIDs.OAK_ROOTS, 8, 8 + 13, 8 + 19, 0x0e, 8 + 4 + 1, 15, 80, SeedType.TREE, 14, 467, 0, 4),
    WILLOW_TREE(ItemIDs.WILLOW_SAPLING, 1, ItemIDs.WILLOW_ROOTS, 15, 15 + 13, 15 + 19, 0x17, 15 + 6 + 1, 30, 80, SeedType.TREE, 25, 1456.5, 0, 6),
    Magic_TREE(ItemIDs.MAGIC_SAPLING, 1, ItemIDs.MAGIC_ROOTS, 48, 48 + 13, 48 + 19, 0x3e, 48 + 12 + 1, 75, 80, SeedType.TREE, 107.0, 5000.0, 50.9, 12),
     APPLE_TREE(ItemIDs.APPLE_SAPLING, 1, ItemIDs.COOKING_APPLE, 0x08, 0x14, 0x0e, 0x21, 0x22, 27, 15, SeedType.FRUIT_TREE, 22.0, 1199.5, 8.5, 12),
    BANANA_TREE(ItemIDs.BANANA_SAPLING, 1, ItemIDs.BANANA, 0x23, 0x2f, 0x29, 0x3c, 0x3d, 33, 15, SeedType.FRUIT_TREE, 28.0, 1750.5, 10.5, 12),
    ORANGE_TREE(ItemIDs.ORANGE_SAPLING, 1, ItemIDs.ORANGE, 0x48, 0x54, 0x4e, 0x61, 0x62, 39, 15, SeedType.FRUIT_TREE, 35.5, 2470.2, 13.5, 12),
    CURRY_TREE(ItemIDs.CURRY_SAPLING, 1, ItemIDs.CURRY_LEAF, 0x63, 0x6f, 0x69, 0x7c, 0x7d, 42, 15, SeedType.FRUIT_TREE, 40, 2906.9, 15, 12),
    PINEAPPLE_TREE(ItemIDs.PINEAPPLE_SAPLING, 1, ItemIDs.PINEAPPLE, 0x88, 0x94, 0x8e, 0xa1, 0xa2, 51, 15, SeedType.FRUIT_TREE, 57, 4605.7, 21.5, 12),
    PAPAYA_TREE(ItemIDs.PAPAYA_SAPLING, 1, ItemIDs.PAPAYA_FRUIT, 0xa3, 0xaf, 0xa9, 0xbc, 0xbd, 57, 15, SeedType.FRUIT_TREE, 72, 6146.4, 27, 12),
    PALM_TREE(ItemIDs.PALM_SAPLING, 1, ItemIDs.COCONUT, 0xc8, 0xd4, 0xce, 0xe1, 0xe2, 68, 15, SeedType.FRUIT_TREE, 170.5, 10150.1, 41.5, 12),
   HAMMERSTONE_HOPS(ItemIDs.HAMMERSTONE_SEED, 4, ItemIDs.HAMMERSTONE_HOPS, 4, 173, 170, 4, 80, SeedType.HOPS, 9, 10, 5), //24
    ASGARNIAN_HOPS(ItemIDs.ASGARNIAN_SEED, 4, ItemIDs.ASGARNIAN_HOPS, 11, 173, 170, 8, 80, SeedType.HOPS, 10.9, 12, 6), //24
    BARLEY_HOPS(ItemIDs.BARLEY_SEED, 4, ItemIDs.BARLEY, 49, 173, 170, 8, 80, SeedType.HOPS, 8.5, 6.5, 5), //24
    JUTE_HOPS(ItemIDs.JUTE_SEED, 3, ItemIDs.JUTE_FIBRE, 46, 173, 170, 13, 80, SeedType.HOPS, 13, 14.5, 6), //24
    KRANDORIAN_HOPS(ItemIDs.KRANDORIAN_SEED, 4, ItemIDs.KRANDORIAN_HOPS, 28, 173, 170, 21, 80, SeedType.HOPS, 17.5, 19.6, 8), //24
    WILDBLOOD_HOPS(ItemIDs.WILDBLOOD_SEED, 4, ItemIDs.WILDBLOOD_HOPS, 38, 173, 170, 21, 80, SeedType.HOPS, 23, 26, 9), //24
    GUAM(5291, 1, 199, 4, 173, 170, 9, 80, SeedType.HERB, 11, 12, 4), //24
    //test_tree(ItemIDs.APPLE_SAPLING,  ItemIDs.COOKING_APPLE, 8, 173, 170, 9, 80, SeedType.FRUIT_TREE, 22, 13.5, 4), //24
    MARENTILL(5292, 1, 201, 11, 173, 170, 14, 80, SeedType.HERB, 13, 15, 4), //24
    TARROMIN(5293, 1, 203, 18, 173, 170, 19, 80, SeedType.HERB, 16, 18, 4), //42
    HARRALANDER(5294, 1, 205, 25, 173, 170, 26, 80, SeedType.HERB, 21, 24, 4), //89
    RANARR(5295, 1, 207, 32, 173, 170, 32, 80, SeedType.HERB, 26, 30, 4), //35957
    TOADFLAX(5296, 1,  3049, 39, 173, 170, 36, 80, SeedType.HERB, 34, 38, 4), //5296
    IRIT(5297, 1, 209, 46, 173, 170, 44, 80, SeedType.HERB, 43, 48, 4), //89
    AVANTOE(5298, 1, 211, 53, 173, 170, 50, 80,	SeedType.HERB, 54, 61, 4), //805
    KWUARM(5299, 1, 213, 68, 173, 170, 56, 80, SeedType.HERB, 69, 78, 4), //1425
    SNAPDRAGON(5300, 1, 3051, 75, 173, 170, 62, 80, SeedType.HERB, 87, 98, 4), //43585
    CADANTINE(5301, 1,	215, 82, 173, 170, 67, 80, SeedType.HERB, 106, 120, 4), //285
    LANTADYME(5302, 1, 2485, 89, 173, 170, 73, 80,	SeedType.HERB, 134, 151, 4), //967
    DWARF_WEED(5303, 1, 217, 96, 173, 170, 79, 80, SeedType.HERB, 170,	192, 4), //268
    TORSTOL(5304, 1, 219, 103, 173, 170, 85, 80, SeedType.HERB, 199, 224, 4), //19813

    POTATO(5318, 3, 1942, 6, 0, 0, 1, 40, SeedType.ALLOTMENT, 8, 9, 4),
    ONION(5319, 3, 1957, 13, 0, 0, 5, 40,SeedType.ALLOTMENT,  9, 10, 4),
    CABBAGE(5324, 3, 1967, 20, 0, 0, 7, 40, SeedType.ALLOTMENT, 10, 11,4),
    TOMATO(5322, 3, 1982, 27, 0, 0, 12, 40, SeedType.ALLOTMENT, 12, 14, 4),
    SWEETCORN(5320, 3, 5986, 34, 0,0, 20, 40, SeedType.ALLOTMENT, 17, 19, 6),
    STRAWBERRY(5323, 3, 5504, 43, 0, 0, 31, 40, SeedType.ALLOTMENT, 26, 29, 6),
    WATERMELON(5321, 3, 5982, 52, 0, 0, 47, 40, SeedType.ALLOTMENT, 48, 54, 8),

    MARIGOLD(5096, 1, 6010, 8, 0, 0, 2, 60, SeedType.FLOWER, 8, 47, 4),
    ROSEMARY(5097, 1, 6014, 13, 0, 0, 11, 60, SeedType.FLOWER, 12, 66, 4),
    NASTURTIUM(5098, 1, 6012, 18, 0, 0, 24, 60, SeedType.FLOWER, 19, 111,4),
    WOAD(5099, 1, 5738, 23, 0, 0, 25, 60, SeedType.FLOWER, 20, 115, 4),
    LIMPWURT(5100, 1, 225, 28, 0, 0, 26, 60, SeedType.FLOWER, 21, 120, 4),//156
    POISON_IVY_BUSH(ItemIDs.POISON_IVY_SEED, 1, ItemIDs.POISON_IVY_BERRIES, 0xc5, 0xc5 + 13, 0xc5 + 19, 0xc5 + 25, 0x3f, 70, 160, SeedType.BUSH, 120, 674, 45, 12),
    //WHITE_LILY(14589, 14583, 37, 0, 0, 52, 7, SeedType.FLOWER, 300, 20547, 4)
    MAPLE_TREE(ItemIDs.MAPLE_SAPLING, 1, ItemIDs.MAPLE_ROOTS, 0x18, 0x18 + 13, 0x18 + 19, 0x22, 0x18 + 8 + 1, 45, 80, SeedType.TREE, 45, 3403.4, 0, 8),
    YEW_TREE(ItemIDs.YEW_SAPLING, 1, ItemIDs.YEW_ROOTS, 0x23, 0x23 + 13, 0x23 + 19, 0x2f, 0x23 + 10 + 1, 60, 80, SeedType.TREE, 81, 7069.9, 0, 10)
    ;

    public final int seed;
    public final int seedAmount;
    public final int harvest;
    public final int healthy;
    public final int diseased;
    public final int dead;

    /**
     * The Experience gained when checking a Tree
     */
    public final double checkHealthExperience;
    /**
     * The configuration to check the health of a tree
     */
    public final int checkHealth;

    /**
     * The configuration to see a tree stump
     */
    public final int treeStump;

    public final int level;
    public final int minutes;
    public final byte stages;
    public final double plantExperience;
    public final double harvestExperience;
    public final SeedType type;

    private static final Map<Integer, Plants> plantsBySeed = new HashMap<Integer, Plants>();

    static {
        for (Plants plant : Plants.values()) {
            plantsBySeed.put(plant.seed, plant);
        }
    }

    public static Plants getPlantForSeed(int seed) {
        return plantsBySeed.get(seed);
    }

    public static boolean isSeed(int id) {
        return plantsBySeed.containsKey(id);
    }

    Plants(int seed, int seedAmount, int harvest, int config, int diseased, int dead, int level, int minutes, SeedType type,
           double plantExperience, double harvestExperience, int stages) {
        this.seed = seed;
        this.seedAmount = seedAmount;
        this.harvest = harvest;
        healthy = config;
        this.level = level;
        this.diseased = diseased;
        this.dead = dead;
        this.minutes = minutes;
        this.type = type;
        this.checkHealth = 0;
        this.checkHealthExperience = 0;
        this.treeStump = 0;
        this.plantExperience = plantExperience;
        this.harvestExperience = harvestExperience;
        this.stages = ((byte) stages);
    }

    Plants(int seed, int seedAmount, int harvest, int config, int diseased, int dead, int treeStump, int checkHealth, int level, int minutes, SeedType type,
           double plantExperience, double checkHealthExperience, double harvestExperience, int stages) {
        this.seed = seed;
        this.seedAmount = seedAmount;
        this.harvest = harvest;
        healthy = config;
        this.level = level;
        this.diseased = diseased;
        this.dead = dead;
        this.treeStump = treeStump;
        this.checkHealth = checkHealth;
        this.checkHealthExperience = checkHealthExperience;
        this.minutes = minutes;
        this.type = type;
        this.plantExperience = plantExperience;
        this.harvestExperience = harvestExperience;
        this.stages = ((byte) stages);
    }

    public int getMinutes() {
        switch (type) {
            case HERB:
                return 7;
            case FLOWER:
                return 5;
            case HOPS:
                return 6;
            case BUSH:
                return minutes;
            case FRUIT_TREE:
                return minutes;
            default:
                return 3;
        }
    }
}
