public final class PlayerAnimationMovementLockTest {
    public static void main(String[] args) throws InterruptedException {
        blocksMovementDuringAnimationAndResumesAfterward();
    }

    private static void blocksMovementDuringAnimationAndResumesAfterward() throws InterruptedException {
        TestPlayer player = new TestPlayer();
        player.currentX = player.absX = 50;
        player.currentY = player.absY = 50;

        player.lockMovementForMillis(50);
        player.addToWalkingQueue(51, 50);

        assertEquals(-1, player.getNextWalkingDirection(), "movement stays blocked during the animation");
        assertEquals(50, player.absX, "blocked movement does not change the player's position");

        Thread.sleep(75);

        if (player.getNextWalkingDirection() == -1) {
            throw new AssertionError("movement resumes after the animation lock expires");
        }
        assertEquals(51, player.absX, "the queued movement is applied after the lock expires");
    }

    private static void assertEquals(int expected, int actual, String message) {
        if (expected != actual) {
            throw new AssertionError(message + ": expected " + expected + ", got " + actual);
        }
    }

    private static final class TestPlayer extends Player {
        private TestPlayer() {
            super(1);
        }

        @Override public void initialize() { }
        @Override public void update() { }
        @Override public void process() { }
        @Override public boolean packetSending() { return false; }
        @Override public boolean isinpm(long name) { return false; }
        @Override public void loadpm(long name, int world) { }

        @Override
        public void pmupdate (int pmid, int world) {

        }

         public void pmupdate(long name, int world) { }
        @Override public void sendpm(long name, int rights, byte[] chatmessage, int messagesize) { }
    }
}