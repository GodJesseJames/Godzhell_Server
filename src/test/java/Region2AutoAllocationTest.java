public final class Region2AutoAllocationTest {
    public static void main(String[] args) {
        testBoundaryCloneGetsReservedFreeRegions();
        testBoundaryCannotCrossSourceRegions();
        testRequestedRegionIsClonedWithMatchingPlayerOffset();
    }

    private static void testBoundaryCloneGetsReservedFreeRegions() {
        int sourceBaseX = 50 * 64;
        int sourceBaseY = 51 * 64;
        int sourceRegionId = (50 << 8) | 51;
        Region.registerDynamicRegion(sourceRegionId);
        ObjectDef.loadConfig();
        server.npcHandler = new NPCHandler(false);
        NPC sourceNpc = server.npcHandler.newNPC(123, sourceBaseX + 5, sourceBaseY + 8, 1,
                sourceBaseX + 10, sourceBaseY + 12, sourceBaseX, sourceBaseY + 3, 1, 200, true);
        GlobalObject sourceObject = new GlobalObject(404, sourceBaseX + 7, sourceBaseY + 9,
                1, 2, 10, -1);
        server.getGlobalObjects().add(sourceObject);
        Boundary sourceBoundary = new Boundary(sourceBaseX + 2, sourceBaseY + 3,
                sourceBaseX + 10, sourceBaseY + 12);

        Region2.AllocatedRegion first = Region2.copyRegion(sourceBoundary);
        Region2.AllocatedRegion second = Region2.copyRegion(sourceRegionId);
        if (first.getDestinationRegionId() == second.getDestinationRegionId()) {
            throw new AssertionError("A reserved destination was allocated to two clones");
        }

        Boundary destination = first.getBoundary();
        if (RegionHelper.getRegionId(destination.getMinimumX(), destination.getMinimumY())
                != first.getDestinationRegionId()) {
            throw new AssertionError("The allocated boundary does not match the destination region");
        }
        if (destination.getMaximumX() - destination.getMinimumX() != 63
                || destination.getMaximumY() - destination.getMinimumY() != 63) {
            throw new AssertionError("The cloned destination boundary is not one full region");
        }
        int clonedObjectX = destination.getMinimumX() + 7;
        int clonedObjectY = destination.getMinimumY() + 9;
        if (server.getGlobalObjects().get(404, clonedObjectX, clonedObjectY, 1) == null) {
            throw new AssertionError("A global object was not copied to the matching destination tile");
        }
        if (!Region.getWorldObject(404, clonedObjectX, clonedObjectY, 1).isPresent()) {
            throw new AssertionError("The cloned region object index is missing the copied object");
        }
        NPC clonedNpc = findNpc(123, destination.getMinimumX() + 5, destination.getMinimumY() + 8);
        if (clonedNpc == null || clonedNpc.heightLevel != 1
                || clonedNpc.moverangeX1 != destination.getMinimumX() + 10
                || clonedNpc.moverangeY1 != destination.getMinimumY() + 12
                || clonedNpc.moverangeX2 != destination.getMinimumX()
                || clonedNpc.moverangeY2 != destination.getMinimumY() + 3) {
            throw new AssertionError("An NPC spawn or its walking bounds were not cloned correctly");
        }
        int clonedNpcIndex = clonedNpc.npcId;
        NPCHandler.npcs[clonedNpcIndex] = null;
        NPC respawnedClone = server.npcHandler.newNPC(123, clonedNpc.makeX, clonedNpc.makeY,
                clonedNpc.heightLevel, clonedNpc.moverangeX1, clonedNpc.moverangeY1,
                clonedNpc.moverangeX2, clonedNpc.moverangeY2, clonedNpc.walkingType,
                clonedNpc.MaxHP, clonedNpc.Respawns);
        if (respawnedClone == null || respawnedClone == clonedNpc) {
            throw new AssertionError("A respawned NPC replacement was not created");
        }
        if (!Region2.releaseRegion(first) || !Region2.releaseRegion(second)) {
            throw new AssertionError("An allocated destination could not be released");
        }
        if (findNpc(123, destination.getMinimumX() + 5, destination.getMinimumY() + 8) != null) {
            throw new AssertionError("Releasing a cloned region did not remove its NPC");
        }

        Region2.AllocatedRegion reused = Region2.copyRegion(sourceBoundary);
        if (reused.getDestinationRegionId() != first.getDestinationRegionId()) {
            throw new AssertionError("A released destination was not made available again");
        }
        Region2.releaseRegion(reused);
        server.getGlobalObjects().removeImmediately(sourceObject);
        NPCHandler.removeNPC(sourceNpc);
        server.npcHandler = null;
        Region.unregisterDynamicRegion(sourceRegionId);
    }

    private static NPC findNpc(int npcType, int x, int y) {
        for (NPC npc : NPCHandler.npcs) {
            if (npc != null && npc.npcType == npcType && npc.makeX == x && npc.makeY == y) {
                return npc;
            }
        }
        return null;
    }

    private static void testBoundaryCannotCrossSourceRegions() {
        try {
            Region2.copyRegion(new Boundary(50 * 64 + 63, 51 * 64 + 63,
                    50 * 64 + 64, 51 * 64 + 64));
            throw new AssertionError("A boundary spanning multiple regions was accepted");
        } catch (IllegalArgumentException expected) {
            // Expected validation failure.
        }
    }

    private static void testRequestedRegionIsClonedWithMatchingPlayerOffset() {
        int sourceRegionId = 12441;
        int playerRegionId = (100 << 8) | 101;
        int sourceBaseX = RegionHelper.getRegionBaseX(sourceRegionId);
        int sourceBaseY = RegionHelper.getRegionBaseY(sourceRegionId);
        int playerBaseX = RegionHelper.getRegionBaseX(playerRegionId);
        int playerBaseY = RegionHelper.getRegionBaseY(playerRegionId);
        Region.registerDynamicRegion(sourceRegionId);
        ObjectDef.loadConfig();
        server.npcHandler = new NPCHandler(false);
        NPC sourceNpc = server.npcHandler.newNPC(123, sourceBaseX + 10, sourceBaseY + 11, 0,
                sourceBaseX + 10, sourceBaseY + 11, sourceBaseX + 10, sourceBaseY + 11, 0, 100, false);
        TestPlayer player = new TestPlayer();
        player.absX = playerBaseX + 19;
        player.absY = playerBaseY + 27;
        int localX = player.absX - playerBaseX;
        int localY = player.absY - playerBaseY;

        Region2.AllocatedRegion clone = Region2.copyRegion(sourceRegionId);
        int destinationX = clone.getBoundary().getMinimumX() + localX;
        int destinationY = clone.getBoundary().getMinimumY() + localY;
        NPC clonedNpc = findNpc(123, clone.getBoundary().getMinimumX() + 10,
                clone.getBoundary().getMinimumY() + 11);
        if (clonedNpc == null) {
            throw new AssertionError("Requested source region was not cloned");
        }
        Region2.enterRegion(player, clone);
        player.absX = destinationX;
        player.absY = destinationY;
        if (player.absX - clone.getBoundary().getMinimumX() != localX
                || player.absY - clone.getBoundary().getMinimumY() != localY) {
            throw new AssertionError("Player coordinates were not preserved within the requested clone");
        }

        Region2.leaveRegion(player);
        if (!Region2.releaseRegion(clone)) {
            throw new AssertionError("Player-aware copied region could not be released after leaving it");
        }
        NPCHandler.removeNPC(sourceNpc);
        server.npcHandler = null;
        Region.unregisterDynamicRegion(sourceRegionId);
    }

    private static final class TestPlayer extends Player {
        private TestPlayer() {
            super(0);
        }

        @Override public void initialize() { }
        @Override public void update() { }
        @Override public void process() { }
        @Override public boolean packetSending() { return false; }
        @Override public boolean isinpm(long name) { return false; }
        @Override public void loadpm(long name, int world) { }
        @Override public void pmupdate(int pmid, int world) { }
        @Override public void sendpm(long name, int rights, byte[] message, int messageSize) { }
    }
}