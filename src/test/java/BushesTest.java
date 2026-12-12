import java.lang.reflect.Field;
import java.lang.reflect.Method;

public final class BushesTest {
    public static void main(String[] args) throws Exception {
        testMainBushConfig();
        testBushSeedsAndGrowth();
        testBushPlantStates();
    }

    private static void testMainBushConfig() throws Exception {
        Class<?> farming = Class.forName("Farming");
        if (farming.getField("MAIN_BUSHES_CONFIG").getInt(null) != 509) {
            throw new AssertionError("Bushes must use config 509");
        }
        Method pack = farming.getDeclaredMethod("bushesConfigValue", int.class, int.class, int.class, int.class);
        pack.setAccessible(true);
        int actual = (Integer) pack.invoke(null, 1, 2, 3, 4);
        if (actual != 0x02010403) {
            throw new AssertionError("Unexpected bush config packing: 0x" + Integer.toHexString(actual));
        }
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    private static void testBushSeedsAndGrowth() throws Exception {
        Class<?> plants = Class.forName("Plants");
        Object poisonIvy = Enum.valueOf((Class<Enum>) plants, "POISON_IVY_BUSH");
        Field seed = plants.getField("seed");
        if (seed.getInt(poisonIvy) != 5106) {
            throw new AssertionError("Poison ivy seed should be 5106");
        }
        Object oakTree = Enum.valueOf((Class<Enum>) plants, "OAK_TREE");
        if (((Enum<?>) oakTree).ordinal() != 5) {
            throw new AssertionError("Adding poison ivy must not shift saved plant ordinals");
        }
        Method getMinutes = plants.getMethod("getMinutes");
        Object redberry = Enum.valueOf((Class<Enum>) plants, "REDBERRY_BUSH");
        if ((Integer) getMinutes.invoke(redberry) != 100) {
            throw new AssertionError("Redberry bushes should take 100 minutes to grow");
        }
        Method requiresWatering = Class.forName("Plant").getDeclaredMethod("requiresWatering", Class.forName("SeedType"));
        requiresWatering.setAccessible(true);
        Object bushType = Enum.valueOf((Class<Enum>) Class.forName("SeedType"), "BUSH");
        if ((Boolean) requiresWatering.invoke(null, bushType)) {
            throw new AssertionError("Bushes should not require watering");
        }
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    private static void testBushPlantStates() throws Exception {
        Class<?> plants = Class.forName("Plants");
        Object redberry = Enum.valueOf((Class<Enum>) plants, "REDBERRY_BUSH");
        int plantId = ((Enum<?>) redberry).ordinal();
        Class<?> plantClass = Class.forName("Plant");
        Object plant = plantClass.getConstructor(int.class, int.class).newInstance(0, plantId);
        Field stage = plantClass.getField("stage");
        Method getConfig = plantClass.getMethod("getConfig");
        if ((Integer) getConfig.invoke(plant) != 0x05) {
            throw new AssertionError("Newly planted redberry bush should use its first stage config");
        }
        stage.setByte(plant, (byte) 9);
        if ((Integer) getConfig.invoke(plant) != 0x00fa) {
            throw new AssertionError("Mature redberry bush should show its health-check config");
        }
        plantClass.getField("healthChecked").setBoolean(plant, true);
        if ((Integer) getConfig.invoke(plant) != 0x0e) {
            throw new AssertionError("Health-checked redberry bush should show its mature stage");
        }
        plantClass.getField("disease").setByte(plant, (byte) 0);
        if ((Integer) getConfig.invoke(plant) != 0x4e) {
            throw new AssertionError("Diseased redberry bush should use its diseased state config");
        }
        plantClass.getMethod("setDead", boolean.class).invoke(plant, true);
        if ((Integer) getConfig.invoke(plant) != 0x8d) {
            throw new AssertionError("Dead redberry bush should use its dead state config");
        }

        Object poisonIvy = Enum.valueOf((Class<Enum>) plants, "POISON_IVY_BUSH");
        Object poisonPlant = plantClass.getConstructor(int.class, int.class)
                .newInstance(0, ((Enum<?>) poisonIvy).ordinal());
        stage.setByte(poisonPlant, (byte) 12);
        if ((Integer) getConfig.invoke(poisonPlant) != 0xff) {
            throw new AssertionError("Mature poison ivy should use its health-check config");
        }
    }
}