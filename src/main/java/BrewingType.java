public enum BrewingType {

    CIDER("Cider", new Ingredient[] {
            new Ingredient(BrewingConstants.BUCKET_OF_WATER, BrewingConstants.WATER_AMOUNT),
            new Ingredient(BrewingConstants.BARLEY_MALT, 2),
            new Ingredient(BrewingConstants.APPLE_MUSH, 4),
            new Ingredient(BrewingConstants.ALE_YEAST, 1)
    }, 3, BrewingConstants.CIDER_OUTPUT,
            new int[] {BrewingConstants.HAS_WATER, BrewingConstants.FERMENTATION_ALE}, 14, 182),
    Dwarven_stout("Dwarven stout", new Ingredient[] {
            new Ingredient(BrewingConstants.BUCKET_OF_WATER, BrewingConstants.WATER_AMOUNT),
            new Ingredient(BrewingConstants.BARLEY_MALT, 2),
            new Ingredient(ItemIDs.HAMMERSTONE_HOPS, 4),
            new Ingredient(BrewingConstants.ALE_YEAST, 1)
    }, 3, ItemIDs.DWARVEN_STOUT,
            new int[] {BrewingConstants.HAS_WATER, BrewingConstants.OBJECT_23940, BrewingConstants.OBJECT_23941}, 19, 215),
    Asgarnian_ale("Asgarnian ale", new Ingredient[] {
            new Ingredient(BrewingConstants.BUCKET_OF_WATER, BrewingConstants.WATER_AMOUNT),
            new Ingredient(BrewingConstants.BARLEY_MALT, 2),
            new Ingredient(ItemIDs.ASGARNIAN_HOPS, 4),
            new Ingredient(BrewingConstants.ALE_YEAST, 1)
    }, 3, ItemIDs.ASGARNIAN_ALE,
            new int[] {BrewingConstants.HAS_WATER, BrewingConstants.OBJECT_24912, BrewingConstants.OBJECT_24913}, 24, 248),
    Greenmans_ale("Greenman's ale", new Ingredient[] {
            new Ingredient(BrewingConstants.BUCKET_OF_WATER, BrewingConstants.WATER_AMOUNT),
            new Ingredient(BrewingConstants.BARLEY_MALT, 2),
            new Ingredient(ItemIDs.CLEAN_HARRALANDER, 4),
            new Ingredient(BrewingConstants.ALE_YEAST, 1)
    }, 3, ItemIDs.GREENMANS_ALE,
            new int[] {BrewingConstants.HAS_WATER, BrewingConstants.OBJECT_24917, BrewingConstants.OBJECT_24918}, 29, 281),
    wizards_mind_bomb("Wizard's mind bomb", new Ingredient[] {
            new Ingredient(BrewingConstants.BUCKET_OF_WATER, BrewingConstants.WATER_AMOUNT),
            new Ingredient(BrewingConstants.BARLEY_MALT, 2),
            new Ingredient(ItemIDs.YANILLIAN_HOPS, 4),
            new Ingredient(BrewingConstants.ALE_YEAST, 1)
    }, 3, ItemIDs.WIZARDS_MIND_BOMB,
            new int[] {BrewingConstants.HAS_WATER, BrewingConstants.OBJECT_24923, BrewingConstants.OBJECT_24924}, 34, 314),
    Dragon_bitter("Dragon bitter", new Ingredient[] {
            new Ingredient(BrewingConstants.BUCKET_OF_WATER, BrewingConstants.WATER_AMOUNT),
            new Ingredient(BrewingConstants.BARLEY_MALT, 2),
            new Ingredient(ItemIDs.KRANDORIAN_HOPS, 4),
            new Ingredient(BrewingConstants.ALE_YEAST, 1)
    }, 3, ItemIDs.DRAGON_BITTER,
            new int[] {BrewingConstants.HAS_WATER, BrewingConstants.OBJECT_24927, BrewingConstants.OBJECT_24928}, 39, 347);

    private final String name;
    private final Ingredient[] ingredients;
    private final int cycles;
    private final int output;
    private int[] stages;
    public final int level;
    public final int xp;

    BrewingType(String name, Ingredient[] ingredients, int cycles, int output, int[] stages, int level, int xp) {
        this.name = name;
        this.ingredients = ingredients;
        this.cycles = cycles;
        this.output = output;
        this.stages = stages;
        this.level = level;
        this.xp = xp;
    }

    public String getName() {
        return name;
    }

    public Ingredient[] getIngredients() {
        return ingredients;
    }

    public int getCycles() {
        return cycles;
    }

    public int getOutput() {
        return output;
    }

    public int[] getStages() {
        return stages;
    }

    public void setStages(int[] stages) {
        this.stages = stages;
    }

    public int getLevel() {
        return level;
    }

    public int getXp() {
        return xp;
    }

    public static BrewingType forIngredient(int itemId) {
        BrewingType match = null;
        for (BrewingType type : values()) {
            for (Ingredient ingredient : type.ingredients) {
                if (ingredient.getId() == itemId) {
                    if (match != null && match != type) {
                        return null;
                    }
                    match = type;
                    break;
                }
            }
        }
        return match;
    }

    public static final class Ingredient {
        private final int id;
        private final int amount;

        public Ingredient(int id, int amount) {
            this.id = id;
            this.amount = amount;
        }

        public int getId() {
            return id;
        }

        public int getAmount() {
            return amount;
        }
    }
}