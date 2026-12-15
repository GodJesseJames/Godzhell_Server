import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public final class MorphDefinitionLinksTest {
    public static void main(String[] args) throws Exception {
        npcMorphsLinkVarbitAndVarpDefinitions();
        objectMorphsLinkVarbitAndVarpDefinitions();
        objectDefaultsClearMorphDefinitions();
    }

    private static void npcMorphsLinkVarbitAndVarpDefinitions() throws Exception {
        VarBitDefinitions bit = installVarbit(3, 2, 1, 3);
        installVarps(8);
        NPCCacheDefinition definition = new NPCCacheDefinition();
        invokeReadValues(definition, new stream(bytes(
                106, 0, 3, 0, 7, 2, 0, 100, 0, 101, 0, 102, 0)));

        assertEquals(3, intField(definition, "varbitId"), "NPC varbit ID");
        assertEquals(7, intField(definition, "varpIndex"), "NPC varp ID");
        assertArrayEquals(new int[]{100, 101, 102}, (int[]) field(definition, "configs"), "NPC morph children");
        assertSame(bit, invoke(definition, "getVarbitDefinition", new Class<?>[0]), "NPC varbit definition link");
        assertSame(VarpDefinitions.cache[7], invoke(definition, "getVarpDefinition", new Class<?>[0]),
                "NPC varp definition link");
        assertEquals(102, (int) invoke(definition, "getMorphId", new Class<?>[]{int[].class},
                new int[]{0, 0, 4, 0, 0, 0, 0, 1}), "NPC uses varbit before varp");

        NPCCacheDefinition withoutMorphSelector = new NPCCacheDefinition();
        invokeReadValues(withoutMorphSelector, new stream(bytes(
                106, 255, 255, 255, 255, 0, 255, 255, 0)));
        assertEquals(-1, intField(withoutMorphSelector, "varbitId"), "unset NPC varbit ID");
        assertEquals(-1, intField(withoutMorphSelector, "varpIndex"), "unset NPC varp ID");
        assertEquals(-1, (int) invoke(withoutMorphSelector, "getMorphId", new Class<?>[]{int[].class},
                new int[]{0}), "NPC with unset selectors has no morph");
    }

    private static void objectMorphsLinkVarbitAndVarpDefinitions() throws Exception {
        VarBitDefinitions bit = installVarbit(3, 2, 1, 3);
        installVarps(8);
        ObjectDef definition = newObjectDefinition();
        invokeReadValues(definition, new ByteStreamExt(bytes(
                92, 0, 3, 0, 7, 0, 204, 1, 0, 201, 0, 202, 0)));

        assertEquals(3, intField(definition, "varbit"), "object varbit ID");
        assertEquals(7, intField(definition, "setting"), "object varp ID");
        assertArrayEquals(new int[]{201, 202, 204}, (int[]) field(definition, "childrenIDs"),
                "object morph children and fallback");
        assertSame(bit, invoke(definition, "getVarbitDefinition", new Class<?>[0]), "object varbit definition link");
        assertSame(VarpDefinitions.cache[7], invoke(definition, "getVarpDefinition", new Class<?>[0]),
                "object varp definition link");
        assertEquals(204, (int) invoke(definition, "getMorphId", new Class<?>[]{int[].class},
                new int[]{0, 0, 4, 0, 0, 0, 0, 1}), "object selects the configured fallback child");

        invokeReadValues(definition, new ByteStreamExt(bytes(
                77, 255, 255, 0, 7, 1, 1, 45, 1, 46, 0)));
        assertEquals(-1, intField(definition, "varbit"), "unset object varbit ID");
        assertEquals(302, (int) invoke(definition, "getMorphId", new Class<?>[]{int[].class},
                new int[]{0, 0, 0, 0, 0, 0, 0, 1}), "object selects a child using its varp");
    }

    private static void objectDefaultsClearMorphDefinitions() throws Exception {
        ObjectDef definition = newObjectDefinition();
        invokeReadValues(definition, new ByteStreamExt(bytes(
                77, 0, 3, 0, 7, 0, 1, 45, 0)));
        invoke(definition, "setDefaults", new Class<?>[0]);

        assertEquals(-1, intField(definition, "varbit"), "object reset clears varbit ID");
        assertEquals(-1, intField(definition, "setting"), "object reset clears varp ID");
        assertEquals(null, field(definition, "childrenIDs"), "object reset clears morph children");
    }

    private static VarBitDefinitions installVarbit(int id, int configId, int startBit, int endBit) throws Exception {
        Field cacheField = VarBitDefinitions.class.getDeclaredField("cache");
        cacheField.setAccessible(true);
        VarBitDefinitions[] cache = new VarBitDefinitions[id + 1];
        VarBitDefinitions definition = new VarBitDefinitions();
        definition.configID = configId;
        definition.lsb = startBit;
        definition.msb = endBit;
        cache[id] = definition;
        cacheField.set(null, cache);
        return definition;
    }

    private static void installVarps(int count) {
        VarpDefinitions.cache = new VarpDefinitions[count];
        for (int id = 0; id < count; id++) {
            VarpDefinitions.cache[id] = new VarpDefinitions();
        }
    }

    private static ObjectDef newObjectDefinition() throws Exception {
        Constructor<ObjectDef> constructor = ObjectDef.class.getDeclaredConstructor();
        constructor.setAccessible(true);
        return constructor.newInstance();
    }

    private static void invokeReadValues(Object definition, Object data) throws Exception {
        Class<?> streamType = data instanceof stream ? stream.class : ByteStreamExt.class;
        Method method = definition.getClass().getDeclaredMethod("readValues", streamType);
        method.setAccessible(true);
        method.invoke(definition, data);
    }

    private static Object invoke(Object target, String methodName, Class<?>[] parameterTypes, Object... arguments)
            throws Exception {
        Method method = target.getClass().getDeclaredMethod(methodName, parameterTypes);
        method.setAccessible(true);
        return method.invoke(target, arguments);
    }

    private static Object field(Object target, String name) throws Exception {
        Field field = target.getClass().getDeclaredField(name);
        field.setAccessible(true);
        return field.get(target);
    }

    private static int intField(Object target, String name) throws Exception {
        return field(target, name) == null ? 0 : (int) field(target, name);
    }

    private static byte[] bytes(int... values) {
        byte[] bytes = new byte[values.length];
        for (int index = 0; index < values.length; index++) {
            bytes[index] = (byte) values[index];
        }
        return bytes;
    }

    private static void assertArrayEquals(int[] expected, int[] actual, String message) {
        if (actual == null || expected.length != actual.length) {
            throw new AssertionError(message + ": expected " + java.util.Arrays.toString(expected)
                    + ", got " + java.util.Arrays.toString(actual));
        }
        for (int index = 0; index < expected.length; index++) {
            assertEquals(expected[index], actual[index], message + " at index " + index);
        }
    }

    private static void assertEquals(int expected, int actual, String message) {
        if (expected != actual) {
            throw new AssertionError(message + ": expected " + expected + ", got " + actual);
        }
    }

    private static void assertEquals(Object expected, Object actual, String message) {
        if (expected == null ? actual != null : !expected.equals(actual)) {
            throw new AssertionError(message + ": expected " + expected + ", got " + actual);
        }
    }

    private static void assertSame(Object expected, Object actual, String message) {
        if (expected != actual) {
            throw new AssertionError(message + ": expected same definition instance");
        }
    }
}