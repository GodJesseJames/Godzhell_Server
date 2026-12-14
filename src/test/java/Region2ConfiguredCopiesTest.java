public final class Region2ConfiguredCopiesTest {
    public static void main(String[] args) {
        int sourceBaseX = 50 * 64;
        int sourceBaseY = 51 * 64;
        int sourceRegionId = (50 << 8) | 51;
        int destinationRegionId = (50 << 8) | 52;
        int adjacentSourceRegionId = (50 << 8) | 54;
        int adjacentDestinationRegionId = (50 << 8) | 53;
        Region.registerDynamicRegion(sourceRegionId);
        Region.registerDynamicRegion(adjacentSourceRegionId);
        ObjectDef.loadConfig();
        server.npcHandler = new NPCHandler(false);

        NPC sourceNpc = server.npcHandler.newNPC(123, sourceBaseX + 4, sourceBaseY + 9, 0,
                sourceBaseX + 8, sourceBaseY + 11, sourceBaseX + 1, sourceBaseY + 2, 1, 200, true);
        GlobalObject sourceObject = new GlobalObject(404, sourceBaseX + 6, sourceBaseY + 7,
                0, 2, 10, -1);
        server.getGlobalObjects().add(sourceObject);

        Region2.initializeConfiguredCopies(new int[][] {
                {sourceRegionId, destinationRegionId},
                {adjacentSourceRegionId, adjacentDestinationRegionId}
        });

        int destinationX = RegionHelper.getRegionBaseX(destinationRegionId);
        int destinationY = RegionHelper.getRegionBaseY(destinationRegionId);
        if (Region.get(destinationRegionId) == null || Region2.getConfiguredTemplate(destinationRegionId) == null) {
            throw new AssertionError("Configured destination region or map template was not initialized");
        }
        if (server.getGlobalObjects().get(404, destinationX + 6, destinationY + 7, 0) == null) {
            throw new AssertionError("Configured region did not copy its global objects");
        }
        if (!Region.getWorldObject(404, destinationX + 6, destinationY + 7, 0).isPresent()) {
            throw new AssertionError("Configured region object index was not copied");
        }
        if (findNpc(123, destinationX + 4, destinationY + 9) == null) {
            throw new AssertionError("Configured region did not copy its NPC spawns");
        }
        testConfiguredRegionReloadsAfterLeaving(destinationX, destinationY);

        server.getGlobalObjects().removeImmediately(sourceObject);
        NPCHandler.removeNPC(sourceNpc);
        server.npcHandler = null;
    }

    private static void testConfiguredRegionReloadsAfterLeaving(int destinationX, int destinationY) {
        TestPlayer player = new TestPlayer();
        player.absX = destinationX + 4;
        player.absY = destinationY + 4;

        Region2.updateRegionState(player);
        if (Region2.getActiveTemplate(player) == null || !Region2.hasPendingMapUpdate(player)) {
            throw new AssertionError("Entering a configured region did not request its map template");
        }
        Region2.clearPendingMapUpdate(player);

        player.absX = destinationX + 68;
        Region2.updateRegionState(player);
        if (Region2.getActiveTemplate(player) != null || !Region2.hasPendingMapUpdate(player)) {
            throw new AssertionError("Leaving a configured region did not request the normal map");
        }
        Region2.clearPendingMapUpdate(player);

        player.absX = destinationX + 4;
        Region2.updateRegionState(player);
        if (Region2.getActiveTemplate(player) == null || !Region2.hasPendingMapUpdate(player)) {
            throw new AssertionError("Returning to a configured region did not request its map template");
        }

        player.mapRegionX = (destinationX >> 3) - 2;
        player.mapRegionY = (destinationY >> 3) - 2;
        stream output = new stream(new byte[12000]);
        output.packetEncryption = new Cryption(new int[] {0, 0, 0, 0});
        Region.writeMapRegionPacket(player, output);
        int destinationSlot = 2 * Region2.CHUNKS_PER_AXIS + 2;
        if (readMapChunkTemplate(output.buffer, destinationSlot) == -1) {
            throw new AssertionError("Returning to a configured region did not send its copied map chunk");
        }
        int adjacentDestinationSlot = 2 * Region2.CHUNKS_PER_AXIS + 10;
        int adjacentTemplate = readMapChunkTemplate(output.buffer, adjacentDestinationSlot);
        if (adjacentTemplate == -1) {
            throw new AssertionError("Adjacent configured region was omitted from the map packet");
        }
        int expectedAdjacentTemplate = ((50 * 8) << 14) | ((54 * 8) << 3);
        if (adjacentTemplate != expectedAdjacentTemplate) {
            throw new AssertionError("Adjacent configured region did not map to its source chunks");
        }

        int normalNeighborSlot = 2 * Region2.CHUNKS_PER_AXIS;
        int normalNeighborTemplate = readMapChunkTemplate(output.buffer, normalNeighborSlot);
        if (normalNeighborTemplate == -1) {
            throw new AssertionError("Normal neighboring map chunk was omitted from the packet");
        }
        int expectedNormalTemplate = ((50 * 8) << 14) | (((52 * 8) - 2) << 3);
        if (normalNeighborTemplate != expectedNormalTemplate) {
            throw new AssertionError("Normal neighboring map chunk did not retain its world coordinates");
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

    private static NPC findNpc(int npcType, int x, int y) {
        for (NPC npc : NPCHandler.npcs) {
            if (npc != null && npc.npcType == npcType && npc.makeX == x && npc.makeY == y) {
                return npc;
            }
        }
        return null;
    }

    private static int readBits(byte[] data, int bitPosition, int bitCount) {
        int value = 0;
        for (int i = 0; i < bitCount; i++) {
            int currentBit = bitPosition + i;
            value = (value << 1) | ((data[currentBit >> 3] >> (7 - (currentBit & 7))) & 1);
        }
        return value;
    }

    private static int readMapChunkTemplate(byte[] data, int slot) {
        int bitPosition = 5 * 8;
        for (int currentSlot = 0; currentSlot <= slot; currentSlot++) {
            int present = readBits(data, bitPosition, 1);
            if (currentSlot == slot) {
                return present == 0 ? -1 : readBits(data, bitPosition + 1, 26);
            }
            bitPosition += present == 0 ? 1 : 27;
        }
        return -1;
    }
}