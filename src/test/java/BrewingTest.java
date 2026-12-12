public final class BrewingTest {

    public static void main(String[] args) {
        testRecipeDefinitions();
        testRecipeIngredientLookup();
        testWaterCanBeAddedBeforeRecipe();
        testVatFermentationLifecycle();
        testVatLocations();
    }

    private static void testRecipeDefinitions() {
        BrewingType.Ingredient[] ciderIngredients = BrewingType.CIDER.getIngredients();
        assertEquals(4, ciderIngredients.length, "cider ingredient count");
        assertEquals(BrewingConstants.BUCKET_OF_WATER, ciderIngredients[0].getId(), "cider water ID");
        assertEquals(BrewingConstants.WATER_AMOUNT, ciderIngredients[0].getAmount(), "cider water amount");
        assertEquals(ItemIDs.CIDER, BrewingType.CIDER.getOutput(), "cider output ID");
        assertEquals(14, BrewingType.CIDER.getLevel(), "cider cooking level");
    }

    private static void testRecipeIngredientLookup() {
        assertEquals(BrewingType.CIDER, BrewingType.forIngredient(BrewingConstants.APPLE_MUSH),
                "apple mush recipe");
        assertEquals(BrewingType.Dwarven_stout, BrewingType.forIngredient(ItemIDs.HAMMERSTONE_HOPS),
                "hammerstone hops recipe");
        assertEquals(null, BrewingType.forIngredient(BrewingConstants.BUCKET_OF_WATER),
                "shared water ingredient is ambiguous");
    }

    private static void testWaterCanBeAddedBeforeRecipe() {
        BrewingVat vat = new BrewingVat();

        assertTrue(vat.addWater(), "first water bucket accepted without a recipe");
        assertEquals(null, vat.getBrewingType(), "water does not select a recipe");
        assertEquals(1, vat.getWaterAmount(), "first water bucket recorded");
        assertEquals(BrewingState.ADDING_INGREDIENTS, vat.getState(), "water-only vat state");
        assertTrue(vat.addWater(), "second water bucket accepted without a recipe");
        assertEquals(BrewingConstants.WATER_AMOUNT, vat.getWaterAmount(), "water amount capped at recipe requirement");
        assertFalse(vat.addWater(), "extra water rejected");

        vat.setBrewingType(BrewingType.CIDER);
        assertEquals(BrewingConstants.WATER_AMOUNT, vat.getWaterAmount(), "water retained when recipe is selected");
    }

    private static void testVatFermentationLifecycle() {
        BrewingVat vat = new BrewingVat();
        vat.setBrewingType(BrewingType.CIDER);
        vat.setWaterAmount(2);
        vat.setSecondaryIngredientAmount(2);
        vat.setThirdIngredientAmount(4);
        vat.setYeastAmount(1);
        vat.startBrewing();

        assertEquals(BrewingState.FERMENTING, vat.getState(), "vat fermentation state");
        assertFalse(vat.isFinished(), "vat before fermentation cycles");
        vat.setFermentationStage(BrewingType.CIDER.getCycles());
        assertTrue(vat.isFinished(), "vat after fermentation cycles");

        vat.reset();
        assertEquals(BrewingState.EMPTY, vat.getState(), "reset vat state");
        assertEquals(null, vat.getBrewingType(), "reset vat recipe");
        assertEquals(0, vat.getWaterAmount(), "reset water count");
    }

    private static void testVatLocations() {
        assertEquals(BrewingVatLocation.Keldagrim,
                BrewingVatLocation.forPosition(2917, 10194, 1), "Keldagrim vat position");
        assertEquals(null, BrewingVatLocation.forPosition(2917, 10194, 0), "vat position height match");
        assertEquals(BrewingVatLocation.Keldagrim,
                BrewingVatLocation.forObject(7437, 2917, 10194, 1), "Keldagrim vat location");
        assertEquals(null, BrewingVatLocation.forObject(7437, 2917, 10194, 0), "vat height match");
        assertEquals(null, BrewingVatLocation.forObject(11670, 2917, 10194, 1), "incorrect vat object ID");
        assertEquals(BrewingVatLocation.Keldagrim, BrewingVatLocation.forObjectId(7437),
                "Keldagrim item-on-vat lookup");
        assertEquals(null, BrewingVatLocation.forObjectId(11670), "incorrect item-on-vat object ID");
        assertTrue(BrewingVatLocation.Keldagrim.matchesBarrel(7407, 2917, 10193, 1),
                "Keldagrim barrel location");
        assertFalse(BrewingVatLocation.Keldagrim.matchesBarrel(7407, 2917, 10193, 0),
                "barrel height match");
    }

    private static void assertTrue(boolean actual, String message) {
        if (!actual) {
            throw new AssertionError(message + ": expected true");
        }
    }

    private static void assertFalse(boolean actual, String message) {
        if (actual) {
            throw new AssertionError(message + ": expected false");
        }
    }

    private static void assertEquals(Object expected, Object actual, String message) {
        if (expected == null ? actual != null : !expected.equals(actual)) {
            throw new AssertionError(message + ": expected " + expected + " but got " + actual);
        }
    }
}