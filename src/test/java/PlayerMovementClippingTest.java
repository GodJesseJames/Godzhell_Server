import java.lang.reflect.Field;

public final class PlayerMovementClippingTest {
    private static final int REGION_ID = 0x0101;

    public static void main(String[] args) throws Exception {
        testQueuedMovementCannotEnterTwoByTwoObject();
        testWorldObjectFootprintUsesRotatedObjectDefinitionSize();
        testRegionClipsDefinitionSizedObjectWithWallPlacementType();
        testFloorDecorationClipsItsDefinitionSizedFootprint();
        testEveryPlacementTypeClipsItsDefinitionSizedFootprint();
    }

    private static void testQueuedMovementCannotEnterTwoByTwoObject() throws Exception {
        if (!Region.registerDynamicRegion(REGION_ID)) {
            throw new AssertionError("test region must be new");
        }
        try {
            Region region = Region.get(REGION_ID);
            int[][][] clips = new int[4][64][64];
            Field clipsField = Region.class.getDeclaredField("clips");
            clipsField.setAccessible(true);
            clipsField.set(region, clips);
            for (int x = 76; x <= 77; x++) {
                for (int y = 76; y <= 77; y++) {
                    clips[0][x - 64][y - 64] = 256;
                }
            }

            TestPlayer player = new TestPlayer(-1);
            player.absX = 75;
            player.absY = 76;
            player.currentX = 75;
            player.currentY = 76;
            player.heightLevel = 0;
            player.addToWalkingQueue(78, 76);

            int direction = player.getNextWalkingDirection();

            assertEquals(-1, direction, "walking stops at the 2x2 object's west edge");
            assertEquals(75, player.absX, "player remains outside the object footprint");

            TestPlayer cornerCutPlayer = new TestPlayer(-1);
            cornerCutPlayer.absX = 75;
            cornerCutPlayer.absY = 77;
            cornerCutPlayer.currentX = 75;
            cornerCutPlayer.currentY = 77;
            cornerCutPlayer.heightLevel = 0;
            cornerCutPlayer.addToWalkingQueue(76, 78);
            assertEquals(-1, cornerCutPlayer.getNextWalkingDirection(),
                    "diagonal movement cannot cut past a blocked 2x2 object's corner");
            assertEquals(75, cornerCutPlayer.absX, "corner-cutting leaves the player outside the object footprint");

            TestPlayer clearPathPlayer = new TestPlayer(-1);
            clearPathPlayer.absX = 75;
            clearPathPlayer.absY = 74;
            clearPathPlayer.currentX = 75;
            clearPathPlayer.currentY = 74;
            clearPathPlayer.heightLevel = 0;
            clearPathPlayer.addToWalkingQueue(76, 74);
            assertEquals(2, clearPathPlayer.getNextWalkingDirection(), "clear eastward step remains walkable");
            assertEquals(76, clearPathPlayer.absX, "clear movement advances the player");

            TestPlayer clearDiagonalPlayer = new TestPlayer(-1);
            clearDiagonalPlayer.absX = 75;
            clearDiagonalPlayer.absY = 74;
            clearDiagonalPlayer.currentX = 75;
            clearDiagonalPlayer.currentY = 74;
            clearDiagonalPlayer.heightLevel = 0;
            clearDiagonalPlayer.addToWalkingQueue(76, 75);
            assertEquals(1, clearDiagonalPlayer.getNextWalkingDirection(), "clear diagonal step remains walkable");
            assertEquals(76, clearDiagonalPlayer.absX, "clear diagonal movement advances the player");
            assertEquals(75, clearDiagonalPlayer.absY, "clear diagonal movement advances the player");
        } finally {
            Region.unregisterDynamicRegion(REGION_ID);
        }
    }

    private static void testWorldObjectFootprintUsesRotatedObjectDefinitionSize() throws Exception {
        final int objectId = 60000;
        installTestObjectDefinition(objectId, 2, 3);
        if (!Region.registerDynamicRegion(REGION_ID)) {
            throw new AssertionError("test region must be new");
        }
        try {
            Region.addWorldObject(objectId, 88, 88, 0, 1);

            TestPlayer player = new TestPlayer(-1);
            player.absX = 91;
            player.absY = 89;
            player.currentX = 91;
            player.currentY = 89;
            player.heightLevel = 0;
            player.addToWalkingQueue(90, 89);

            assertEquals(-1, player.getNextWalkingDirection(),
                    "movement cannot enter the far tile of a rotated 3x2 object footprint");
            assertEquals(91, player.absX, "player remains outside the object footprint");
            assertEquals(256, Region.getClipping(90, 89, 0) & 256,
                    "object registration clips every tile using its rotated definition size");
        } finally {
            Region.unregisterDynamicRegion(REGION_ID);
        }
    }

    private static void testRegionClipsDefinitionSizedObjectWithWallPlacementType() throws Exception {
        final int objectId = 60000;
        installTestObjectDefinition(objectId, 2, 1);
        if (!Region.registerDynamicRegion(REGION_ID)) {
            throw new AssertionError("test region must be new");
        }
        try {
            Region.addObject(objectId, 88, 88, 0, 0, 0);

            TestPlayer player = new TestPlayer(-1);
            player.absX = 90;
            player.absY = 88;
            player.currentX = 90;
            player.currentY = 88;
            player.heightLevel = 0;
            player.addToWalkingQueue(89, 88);

            assertEquals(-1, player.getNextWalkingDirection(),
                    "movement cannot enter the far tile of a 2x1 definition-sized object");
            assertEquals(256, Region.getClipping(89, 88, 0) & 256,
                    "Region clips the whole definition footprint even for placement type 0");
        } finally {
            Region.unregisterDynamicRegion(REGION_ID);
        }
    }

    private static void testFloorDecorationClipsItsDefinitionSizedFootprint() throws Exception {
        final int objectId = 60000;
        installTestObjectDefinition(objectId, 2, 1);
        if (!Region.registerDynamicRegion(REGION_ID)) {
            throw new AssertionError("test region must be new");
        }
        try {
            Region.addObject(objectId, 88, 88, 0, 22, 0);

            TestPlayer player = new TestPlayer(-1);
            player.absX = 90;
            player.absY = 88;
            player.currentX = 90;
            player.currentY = 88;
            player.heightLevel = 0;
            player.addToWalkingQueue(89, 88);

            assertEquals(-1, player.getNextWalkingDirection(),
                    "movement cannot enter the far tile of a sized floor decoration");
            assertEquals(256, Region.getClipping(89, 88, 0) & 256,
                    "floor decoration clipping covers its full definition footprint");
        } finally {
            Region.unregisterDynamicRegion(REGION_ID);
        }
    }

    private static void testEveryPlacementTypeClipsItsDefinitionSizedFootprint() throws Exception {
        final int objectId = 60000;
        installTestObjectDefinition(objectId, 2, 1, false);
        if (!Region.registerDynamicRegion(REGION_ID)) {
            throw new AssertionError("test region must be new");
        }
        try {
            for (int type = 0; type <= 22; type++) {
                int objectX = 66 + type * 2;
                int objectY = 88;
                Region.addObject(objectId, objectX, objectY, 0, type, 0);

                TestPlayer player = new TestPlayer(-1);
                player.absX = objectX + 2;
                player.absY = objectY;
                player.currentX = objectX + 2;
                player.currentY = objectY;
                player.heightLevel = 0;
                player.addToWalkingQueue(objectX + 1, objectY);

                assertEquals(-1, player.getNextWalkingDirection(),
                        "placement type " + type + " blocks entry into the far tile of its 2x1 footprint");
                assertEquals(objectX + 2, player.absX,
                        "placement type " + type + " keeps the player outside the object footprint");
            }
        } finally {
            Region.unregisterDynamicRegion(REGION_ID);
        }
    }

    private static void installTestObjectDefinition(int objectId, int xLength, int yLength) throws Exception {
        installTestObjectDefinition(objectId, xLength, yLength, true);
    }

    private static void installTestObjectDefinition(int objectId, int xLength, int yLength, boolean hasActions) throws Exception {
        Field cacheField = ObjectDef.class.getDeclaredField("cache");
        cacheField.setAccessible(true);
        ObjectDef[] cache = (ObjectDef[]) cacheField.get(null);
        if (cache == null) {
            cache = new ObjectDef[20];
            java.lang.reflect.Constructor<ObjectDef> constructor = ObjectDef.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            for (int i = 0; i < cache.length; i++) {
                cache[i] = constructor.newInstance();
            }
            cacheField.set(null, cache);
        }

        java.lang.reflect.Constructor<ObjectDef> constructor = ObjectDef.class.getDeclaredConstructor();
        constructor.setAccessible(true);
        ObjectDef definition = constructor.newInstance();
        definition.type = objectId;
        definition.xLength = xLength;
        definition.yLength = yLength;
        definition.aBoolean767 = true;
        definition.aBoolean779 = true;
        definition.hasActions = hasActions;
        cache[0] = definition;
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
        public void pmupdate(int playerId, int world) {
        }

        @Override
        public void sendpm(long name, int rights, byte[] message, int messageSize) {
        }
    }
}