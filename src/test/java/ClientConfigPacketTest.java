public final class ClientConfigPacketTest {
    public static void main(String[] args) {
        assertPacketChoice(0, true);
        assertPacketChoice(127, true);
        assertPacketChoice(128, false);

        assertFruitTreeConfigUsesLargePacket(0x88, "pineapple");
        assertFruitTreeConfigUsesLargePacket(0xc8, "palm");
    }

    private static void assertFruitTreeConfigUsesLargePacket(int state, String tree) {
        int packedConfig = Farming.fruitTreeConfigValue(0, state, 0, 0);
        if (packedConfig >= 0 || PlayerAssistant.usesSmallConfigPacket(packedConfig)) {
            throw new AssertionError("Packed " + tree + " config must use the large config packet");
        }
    }

    private static void assertPacketChoice(int value, boolean expectedSmallPacket) {
        if (PlayerAssistant.usesSmallConfigPacket(value) != expectedSmallPacket) {
            throw new AssertionError("Unexpected config packet choice for value " + value);
        }
    }
}