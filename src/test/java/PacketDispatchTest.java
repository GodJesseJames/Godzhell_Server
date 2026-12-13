public final class PacketDispatchTest {
    public static void main(String[] args) throws Exception {
        testPacketTypeReceivesPacketMetadata();
        testRegisteredAndUnregisteredPackets();
        testPacketSizeLookupBounds();
    }

    private static void testPacketTypeReceivesPacketMetadata() {
        int[] received = new int[2];
        PacketType packetType = (player, opcode, size) -> {
            received[0] = opcode;
            received[1] = size;
        };

        packetType.processPacket(null, 42, 7);

        assertEquals(42, received[0], "packet opcode");
        assertEquals(7, received[1], "packet size");
    }

    private static void testRegisteredAndUnregisteredPackets() throws Exception {
        assertTrue(PacketDispatcher.dispatch(null, 0, 0), "registered idle packet");
        assertFalse(PacketDispatcher.dispatch(null, 1, 0), "unregistered packet");
        assertFalse(PacketDispatcher.dispatch(null, -1, 0), "negative opcode");
        assertFalse(PacketDispatcher.dispatch(null, PacketHandler.PACKET_SIZES.length, 0),
                "opcode above packet table");
    }

    private static void testPacketSizeLookupBounds() {
        if (packetSizes.packetSizes != PacketHandler.PACKET_SIZES) {
            throw new AssertionError("Packet-size compatibility field must reference the shared table");
        }
        assertEquals(8, PacketHandler.getPacketSize(60), "player-name packet size");
        assertEquals(PacketHandler.OPCODE_OUT_OF_RANGE_SIZE, PacketHandler.getPacketSize(-1),
                "negative opcode");
        assertEquals(PacketHandler.OPCODE_OUT_OF_RANGE_SIZE,
                PacketHandler.getPacketSize(PacketHandler.PACKET_SIZES.length), "opcode above table");
    }

    private static void assertEquals(int expected, int actual, String message) {
        if (expected != actual) {
            throw new AssertionError(message + ": expected " + expected + ", got " + actual);
        }
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    private static void assertFalse(boolean condition, String message) {
        assertTrue(!condition, message);
    }
}