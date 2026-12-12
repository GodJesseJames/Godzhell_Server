public final class MiniMeSystemTest {
    public static void main(String[] args) {
        testMiniMeSpawnCarriesOwnerAndEquipment();
        testOwnerSpawnMarksLocalPlayer();
        testRegularNpcSpawnFormatIsUnchanged();
        testEquipmentSerializationRoundTrip();
    }

    private static void testMiniMeSpawnCarriesOwnerAndEquipment() {
        TestPlayer viewer = new TestPlayer(1);
        TestPlayer owner = new TestPlayer(2);
        owner.miniMeEquipment[0] = 1050;
        owner.miniMeEquipment[3] = 4151;
        owner.miniMeEquipment[10] = 3105;
        PlayerHandler.players[owner.playerId] = owner;

        NPC miniMe = new NPC(10, NPCHandler.MINI_ME_NPC_ID);
        miniMe.followPlayer = owner.playerId;
        stream spawn = new stream(new byte[128]);
        spawn.initBitAccess();
        viewer.addNewNPC(miniMe, spawn, new stream(new byte[128]));
        spawn.finishBitAccess();

        int[] bitPosition = {0};
        assertEquals(10, readBits(spawn.buffer, bitPosition, 14), "NPC index");
        readBits(spawn.buffer, bitPosition, 5);
        readBits(spawn.buffer, bitPosition, 5);
        readBits(spawn.buffer, bitPosition, 1);
        assertEquals(NPCHandler.MINI_ME_NPC_ID, readBits(spawn.buffer, bitPosition, 12), "mini-me type");
        assertEquals(owner.playerId, readBits(spawn.buffer, bitPosition, 11), "mini-me owner");
        assertEquals(0, readBits(spawn.buffer, bitPosition, 1), "remote owner flag");
        assertEquals(1051, readBits(spawn.buffer, bitPosition, 16), "hat item");
        readBits(spawn.buffer, bitPosition, 16);
        readBits(spawn.buffer, bitPosition, 16);
        assertEquals(4152, readBits(spawn.buffer, bitPosition, 16), "weapon item");
        readBits(spawn.buffer, bitPosition, 16);
        readBits(spawn.buffer, bitPosition, 16);
        readBits(spawn.buffer, bitPosition, 16);
        readBits(spawn.buffer, bitPosition, 16);
        readBits(spawn.buffer, bitPosition, 16);
        readBits(spawn.buffer, bitPosition, 16);
        assertEquals(3106, readBits(spawn.buffer, bitPosition, 16), "boots item");
        readBits(spawn.buffer, bitPosition, 16);
        readBits(spawn.buffer, bitPosition, 16);
        readBits(spawn.buffer, bitPosition, 16);
        assertEquals(1, readBits(spawn.buffer, bitPosition, 1), "update flag");

        PlayerHandler.players[owner.playerId] = null;
    }

    private static void testOwnerSpawnMarksLocalPlayer() {
        TestPlayer owner = new TestPlayer(2);
        PlayerHandler.players[owner.playerId] = owner;

        NPC miniMe = new NPC(12, NPCHandler.MINI_ME_NPC_ID);
        miniMe.followPlayer = owner.playerId;
        stream spawn = new stream(new byte[128]);
        spawn.initBitAccess();
        owner.addNewNPC(miniMe, spawn, new stream(new byte[128]));
        spawn.finishBitAccess();

        int[] bitPosition = {0};
        readBits(spawn.buffer, bitPosition, 14);
        readBits(spawn.buffer, bitPosition, 5);
        readBits(spawn.buffer, bitPosition, 5);
        readBits(spawn.buffer, bitPosition, 1);
        assertEquals(NPCHandler.MINI_ME_NPC_ID, readBits(spawn.buffer, bitPosition, 12), "owner mini-me type");
        assertEquals(owner.playerId, readBits(spawn.buffer, bitPosition, 11), "owner mini-me owner id");
        assertEquals(1, readBits(spawn.buffer, bitPosition, 1), "local owner flag");

        PlayerHandler.players[owner.playerId] = null;
    }

    private static void testRegularNpcSpawnFormatIsUnchanged() {
        TestPlayer viewer = new TestPlayer(1);
        NPC npc = new NPC(11, 49);
        stream spawn = new stream(new byte[32]);
        spawn.initBitAccess();
        viewer.addNewNPC(npc, spawn, new stream(new byte[32]));
        spawn.finishBitAccess();

        int[] bitPosition = {0};
        assertEquals(11, readBits(spawn.buffer, bitPosition, 14), "regular NPC index");
        readBits(spawn.buffer, bitPosition, 5);
        readBits(spawn.buffer, bitPosition, 5);
        readBits(spawn.buffer, bitPosition, 1);
        assertEquals(49, readBits(spawn.buffer, bitPosition, 12), "regular NPC type");
        assertEquals(1, readBits(spawn.buffer, bitPosition, 1), "regular NPC update flag");
        assertEquals(38, bitPosition[0], "regular NPC spawn bit length");
    }

    private static void testEquipmentSerializationRoundTrip() {
        TestPlayer original = new TestPlayer(1);
        original.miniMeEquipment[0] = 1050;
        original.miniMeEquipment[3] = 4151;
        original.miniMeEquipment[13] = 892;

        TestPlayer restored = new TestPlayer(2);
        restored.loadMiniMeEquipment(original.serializeMiniMeEquipment());

        assertEquals(1050, restored.miniMeEquipment[0], "restored hat");
        assertEquals(4151, restored.miniMeEquipment[3], "restored weapon");
        assertEquals(892, restored.miniMeEquipment[13], "restored arrows");
        assertEquals(-1, restored.miniMeEquipment[1], "empty equipment slot");
    }

    private static int readBits(byte[] data, int[] bitPosition, int count) {
        int value = 0;
        for (int i = 0; i < count; i++) {
            int position = bitPosition[0]++;
            value = (value << 1) | ((data[position >> 3] >> (7 - (position & 7))) & 1);
        }
        return value;
    }

    private static void assertEquals(int expected, int actual, String message) {
        if (expected != actual) {
            throw new AssertionError(message + ": expected " + expected + ", got " + actual);
        }
    }

    private static final class TestPlayer extends Player {
        private TestPlayer(int playerId) {
            super(playerId);
        }

        @Override
        public void initialize() {}

        @Override
        public void update() {}

        @Override
        public void process() {}

        @Override
        public boolean packetSending() {
            return false;
        }

        @Override
        public boolean isinpm(long name) {
            return false;
        }

        @Override
        public void loadpm(long name, int world) {}

        @Override
        public void pmupdate(int id, int world) {}

        @Override
        public void sendpm(long name, int rights, byte[] chatmessage, int messagesize) {}
    }
}