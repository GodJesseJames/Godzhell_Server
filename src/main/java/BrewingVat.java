public class BrewingVat {

    public static final long BREWING_CYCLE = 60_000L;

    private BrewingType brewingType;
    private BrewingState state = BrewingState.EMPTY;
    private int fermentationStage;
    private long brewingTimer = -1;
    private boolean hasStuff;
    private int ingredientStage;
    private int barrelAmount;
    private int[] ingredientAmounts = new int[10];

    public BrewingType getBrewingType() {
        return brewingType;
    }

    public void setBrewingType(BrewingType brewingType) {
        this.brewingType = brewingType;
    }

    public int getIngredientStage() {
        return ingredientStage;
    }

    public void setIngredientStage(int ingredientStage) {
        this.ingredientStage = ingredientStage;
    }

    public BrewingState getState() {
        return state;
    }

    public void setState(BrewingState state) {
        this.state = state;
    }

    public int getFermentationStage() {
        return fermentationStage;
    }

    public void setFermentationStage(int fermentationStage) {
        this.fermentationStage = fermentationStage;
    }

    public long getBrewingTimer() {
        return brewingTimer;
    }

    public void setBrewingTimer(long brewingTimer) {
        this.brewingTimer = brewingTimer;
    }

    public int getBarrelAmount() {
        return barrelAmount;
    }

    public void setBarrelAmount(int barrelAmount) {
        this.barrelAmount = Math.max(0, barrelAmount);
    }

    public boolean hasStuff() {
        return hasStuff;
    }

    public void setHasStuff(boolean hasStuff) {
        this.hasStuff = hasStuff;
    }

    public int getWaterAmount() {
        return getIngredientAmount(0);
    }

    public void setWaterAmount(int amount) {
        setIngredientAmount(0, amount);
    }

    public boolean addWater() {
        if (getWaterAmount() >= BrewingConstants.WATER_AMOUNT) {
            return false;
        }
        addIngredientAmount(0, 1);
        hasStuff = true;
        state = BrewingState.ADDING_INGREDIENTS;
        return true;
    }

    public int getSecondaryIngredientAmount() {
        return getIngredientAmount(1);
    }

    public void setSecondaryIngredientAmount(int amount) {
        setIngredientAmount(1, amount);
    }

    public int getThirdIngredientAmount() {
        return getIngredientAmount(2);
    }

    public void setThirdIngredientAmount(int amount) {
        setIngredientAmount(2, amount);
    }

    public int getYeastAmount() {
        return getIngredientAmount(3);
    }

    public void setYeastAmount(int amount) {
        setIngredientAmount(3, amount);
    }

    public int getIngredientAmount(int index) {
        if (index < 0 || index >= ingredientAmounts.length) {
            return 0;
        }
        return ingredientAmounts[index];
    }

    public void addIngredientAmount(int index, int amount) {
        if (index >= 0 && index < ingredientAmounts.length && amount > 0) {
            ingredientAmounts[index] += amount;
        }
    }

    public void addIngredientAmount(int index) {
        addIngredientAmount(index, 1);
    }

    public void setIngredientAmount(int index, int amount) {
        if (index >= 0 && index < ingredientAmounts.length) {
            ingredientAmounts[index] = Math.max(0, amount);
        }
    }

    public void resetIngredientAmounts() {
        ingredientAmounts = new int[10];
    }

    public boolean isFinished() {
        return brewingType != null && fermentationStage >= brewingType.getCycles();
    }

    public void startBrewing() {
        state = BrewingState.FERMENTING;
        fermentationStage = 0;
        brewingTimer = System.currentTimeMillis();
        hasStuff = true;
    }

    public void reset() {
        brewingType = null;
        state = BrewingState.EMPTY;
        fermentationStage = 0;
        brewingTimer = -1;
        hasStuff = false;
        ingredientStage = 0;
        barrelAmount = 0;
        resetIngredientAmounts();
    }
}