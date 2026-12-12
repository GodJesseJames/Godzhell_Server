public final class Region2MapRegionPacketTest {
    public static void main(String[] args) {
        testPacketMapsChunksAfterViewportShift();
        testRegionCopyMapsSourceIntoDestinationRegion();
        testClippingSourceTileMappingAndRotation();
        testCustomRegionReturnsToNormalMapOnExit();
        testInvalidChunkIsRejected();
    }

    private static void testPacketMapsChunksAfterViewportShift() {
        Region2.Chunk[][][] chunks = new Region2.Chunk[13][13][Region2.PLANE_COUNT];
        Region2.Chunk sourceChunk = new Region2.Chunk(3200, 3240, 2, 3);
        chunks[4][0][0] = sourceChunk;
        Region2.Template template = new Region2.Template(1000, 1000, chunks);

        stream output = new stream(new byte[256]);
        output.packetEncryption = new Cryption(new int[] {0, 0, 0, 0});
        Region2.writeMapRegionPacket(output, 1004, 1000, template);

        int frameSize = (output.buffer[1] & 0xff) << 8 | output.buffer[2] & 0xff;
        if (frameSize != 92 || output.currentOffset != frameSize + 3) {
            throw new AssertionError("Unexpected variable-size region packet length: " + frameSize);
        }

        int bitPosition = 5 * 8;
        if (readBits(output.buffer, bitPosition, 1) != 1) {
            throw new AssertionError("Shifted template chunk was not included in the packet");
        }
        bitPosition++;
        int actualTemplate = readBits(output.buffer, bitPosition, 26);
        int expectedTemplate = (2 << 24) | ((3200 >> 3) << 14) | ((3240 >> 3) << 3) | (3 << 1);
        if (actualTemplate != expectedTemplate) {
            throw new AssertionError("Unexpected chunk template bits: " + actualTemplate);
        }
        bitPosition += 26;
        for (int i = 0; i < 675; i++) {
            if (readBits(output.buffer, bitPosition++, 1) != 0) {
                throw new AssertionError("An empty chunk was marked present at slot " + i);
            }
        }
    }

    private static void testInvalidChunkIsRejected() {
        try {
            new Region2.Chunk(3200, 3240, 4, 0);
            throw new AssertionError("Invalid source plane was accepted");
        } catch (IllegalArgumentException expected) {
            // Expected validation failure.
        }
    }

    private static void testClippingSourceTileMappingAndRotation() {
        Region2.Chunk unrotated = new Region2.Chunk(3200, 3240, 0, 0);
        assertSourceTile(unrotated, 3, 5, 3203, 3245);

        Region2.Chunk rotated = new Region2.Chunk(3200, 3240, 1, 1);
        assertSourceTile(rotated, 4, 5, 3202, 3244);

        int sourceClipping = 2 | 1024 | 0x200000;
        int expectedClipping = 8 | 4096 | 0x200000;
        if (Region2.rotateClipping(sourceClipping, 1) != expectedClipping) {
            throw new AssertionError("Directional clipping flags were not rotated with the chunk");
        }
    }

    private static void testCustomRegionReturnsToNormalMapOnExit() {
        TestPlayer player = new TestPlayer();
        player.playerName = "region_relog_test";
        player.absX = 100 * 8 + 4;
        player.absY = 200 * 8 + 4;
        Region2.Template template = new Region2.Template(100, 200,
                new Region2.Chunk[2][2][Region2.PLANE_COUNT]);

        Region2.enterRegion(player, template);
        Region2.updateRegionState(player);
        if (Region2.getActiveTemplate(player) == null) {
            throw new AssertionError("Custom region was cleared while the player was inside it");
        }

        TestPlayer reloggedPlayer = new TestPlayer();
        reloggedPlayer.playerName = "REGION_RELOG_TEST";
        reloggedPlayer.absX = 100 * 8 + 4;
        reloggedPlayer.absY = 200 * 8 + 4;
        Region2.updateRegionState(reloggedPlayer);
        if (Region2.getActiveTemplate(reloggedPlayer) == null) {
            throw new AssertionError("Custom region was not restored for the player after relogging");
        }

        player.absX = 102 * 8;
        Region2.updateRegionState(player);
        if (Region2.getActiveTemplate(player) != null || !Region2.hasPendingMapUpdate(player)) {
            throw new AssertionError("Leaving the custom region did not restore the normal map");
        }

        stream output = new stream(new byte[8]);
        output.packetEncryption = new Cryption(new int[] {0, 0, 0, 0});
        Region.writeMapRegionPacket(player, output);
        int expectedNormalOpcode = 73 + new Cryption(new int[] {0, 0, 0, 0}).getNextKey();
        if ((output.buffer[0] & 0xff) != (expectedNormalOpcode & 0xff)) {
            throw new AssertionError("Leaving the custom region did not send the normal map packet");
        }

        Region2.clearPendingMapUpdate(player);
        if (Region2.hasPendingMapUpdate(player)) {
            throw new AssertionError("Normal map update was not cleared after sending");
        }
    }

    private static final class TestPlayer extends Player {
        private TestPlayer() {
            super(0);
        }

        @Override
        public void initialize() {
        }

        @Override
        public void update() {
        }

        @Override
        public void process() {
        }

        @Override
        public boolean packetSending() {
            return false;
        }

        @Override
        public boolean isinpm(long name) {
            return false;
        }

        @Override
        public void loadpm(long name, int world) {
        }

        @Override
        public void pmupdate(int pmid, int world) {
        }

        @Override
        public void sendpm(long name, int rights, byte[] message, int messageSize) {
        }
    }

    private static void assertSourceTile(Region2.Chunk chunk, int destinationX, int destinationY,
                                         int expectedX, int expectedY) {
        int[] sourceTile = chunk.getSourceTile(destinationX, destinationY);
        if (sourceTile[0] != expectedX || sourceTile[1] != expectedY) {
            throw new AssertionError("Unexpected source tile: " + sourceTile[0] + ", " + sourceTile[1]);
        }
    }

    private static void testRegionCopyMapsSourceIntoDestinationRegion() {
        int sourceRegionId = (50 << 8) | 51;
        int destinationRegionId = (100 << 8) | 101;
        Region2.Template template = Region2.copyRegion(sourceRegionId, destinationRegionId);

        stream output = new stream(new byte[2048]);
        output.packetEncryption = new Cryption(new int[] {0, 0, 0, 0});
        int mapRegionX = RegionHelper.getRegionXFromId(destinationRegionId) * 8 - 2;
        int mapRegionY = RegionHelper.getRegionYFromId(destinationRegionId) * 8 - 2;
        Region2.writeMapRegionPacket(output, mapRegionX, mapRegionY, template);

        int destinationSlot = 2 * Region2.CHUNKS_PER_AXIS + 2;
        int bitPosition = 5 * 8 + destinationSlot;
        if (readBits(output.buffer, bitPosition, 1) != 1) {
            throw new AssertionError("Copied source region was not placed at the destination region");
        }
        int actualTemplate = readBits(output.buffer, bitPosition + 1, 26);
        int expectedTemplate = ((50 * 8) << 14) | ((51 * 8) << 3);
        if (actualTemplate != expectedTemplate) {
            throw new AssertionError("Unexpected copied source chunk bits: " + actualTemplate);
        }
    }

    private static int readBits(byte[] data, int bitPosition, int bitCount) {
        int value = 0;
        for (int i = 0; i < bitCount; i++) {
            int currentBit = bitPosition + i;
            value = (value << 1) | ((data[currentBit >> 3] >> (7 - (currentBit & 7))) & 1);
        }
        return value;
    }
}