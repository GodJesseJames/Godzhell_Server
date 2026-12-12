import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;

public final class ItemStackQuantityEncodingTest {
    public static void main(String[] args) throws Exception {
        testGroundItemQuantities();
        testWidgetQuantities();
        testNegativeQuantities();
    }

    private static void testGroundItemQuantities() throws Exception {
        assertBytes(new byte[] {0, 0}, encode("writeGroundItemQuantity", 0), "ground zero");
        assertBytes(new byte[] {(byte) 0xff, (byte) 0xfe}, encode("writeGroundItemQuantity", 65534), "ground compact maximum");
        assertBytes(new byte[] {(byte) 0xff, (byte) 0xff, 0, 0, 0, 0, 0, 0, (byte) 0xff, (byte) 0xff},
                encode("writeGroundItemQuantity", 65535), "ground extension marker");
        assertBytes(new byte[] {(byte) 0xff, (byte) 0xff, 0x7f, (byte) 0xff, (byte) 0xff, (byte) 0xff,
                        (byte) 0xff, (byte) 0xff, (byte) 0xff, (byte) 0xff},
                encode("writeGroundItemQuantity", Long.MAX_VALUE), "ground maximum long");
    }

    private static void testWidgetQuantities() throws Exception {
        assertBytes(new byte[] {0}, encode("writeWidgetQuantity", 0), "widget zero");
        assertBytes(new byte[] {(byte) 0xfe}, encode("writeWidgetQuantity", 254), "widget compact maximum");
        assertBytes(new byte[] {(byte) 0xff, 0, 0, (byte) 0xff, 0},
                encode("writeWidgetQuantity", 255), "widget 32-bit extension");
        assertBytes(new byte[] {(byte) 0xff, (byte) 0xff, (byte) 0xff, (byte) 0xfe, (byte) 0xff},
                encode("writeWidgetQuantity", 4294967294L), "widget 32-bit maximum");
        assertBytes(new byte[] {(byte) 0xff, (byte) 0xff, (byte) 0xff, (byte) 0xff, (byte) 0xff,
                        0, 0, 0, 0, (byte) 0xff, (byte) 0xff, (byte) 0xff, (byte) 0xff},
                encode("writeWidgetQuantity", 4294967295L), "widget 64-bit extension marker");
        assertBytes(new byte[] {(byte) 0xff, (byte) 0xff, (byte) 0xff, (byte) 0xff, (byte) 0xff,
                        0x7f, (byte) 0xff, (byte) 0xff, (byte) 0xff, (byte) 0xff, (byte) 0xff, (byte) 0xff,
                        (byte) 0xff},
                encode("writeWidgetQuantity", Long.MAX_VALUE), "widget maximum long");
    }

    private static void testNegativeQuantities() throws Exception {
        assertRejected("writeGroundItemQuantity", -1);
        assertRejected("writeWidgetQuantity", -1);
    }

    private static byte[] encode(String methodName, long quantity) throws Exception {
        stream output = new stream(new byte[16]);
        Method writer = stream.class.getMethod(methodName, long.class);
        writer.invoke(output, quantity);
        return Arrays.copyOf(output.buffer, output.currentOffset);
    }

    private static void assertRejected(String methodName, long quantity) throws Exception {
        stream output = new stream(new byte[16]);
        Method writer = stream.class.getMethod(methodName, long.class);
        try {
            writer.invoke(output, quantity);
            throw new AssertionError(methodName + " accepted negative quantity");
        } catch (InvocationTargetException e) {
            if (!(e.getCause() instanceof IllegalArgumentException)) {
                throw e;
            }
        }
    }

    private static void assertBytes(byte[] expected, byte[] actual, String message) {
        if (!Arrays.equals(expected, actual)) {
            throw new AssertionError(message + ": expected " + Arrays.toString(expected)
                    + " but got " + Arrays.toString(actual));
        }
    }
}