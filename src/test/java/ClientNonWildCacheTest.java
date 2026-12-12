import java.lang.reflect.Field;
import java.lang.reflect.Method;

public final class ClientNonWildCacheTest {
    public static void main(String[] args) throws Exception {
        client player = newClientWithoutConstructor();

        player.absX = 3000;
        player.absY = 3300;
        player.heightLevel = 0;
        assertTrue(player.nonWild(), "safe-zone location is cached as safe");
        assertTrue(player.nonWild(), "unchanged location keeps the safe-zone result");

        player.absX = 3200;
        player.absY = 3380;
        assertTrue(!player.nonWild(), "moving out of a safe zone invalidates the cached result");

        player.heightLevel = 1;
        assertTrue(player.nonWild(), "changing height invalidates the cached result");

        player.heightLevel = 0;
        assertTrue(!player.nonWild(), "returning to the previous height restores the current result");
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    private static client newClientWithoutConstructor() throws Exception {
        Class<?> unsafeClass = Class.forName("sun.misc.Unsafe");
        Field unsafeField = unsafeClass.getDeclaredField("theUnsafe");
        unsafeField.setAccessible(true);
        Object unsafe = unsafeField.get(null);
        Method allocateInstance = unsafeClass.getMethod("allocateInstance", Class.class);
        return (client) allocateInstance.invoke(unsafe, client.class);
    }
}