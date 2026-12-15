public final class PlayerAnimationUpdateTest {
    public static void main(String[] args) {
        animationRequestsRequireAPlayerUpdate();
    }

    private static void animationRequestsRequireAPlayerUpdate() {
        TestPlayer player = new TestPlayer();
        player.updateRequired = false;

        player.startAnimation(829);

        if (!player.updateRequired) {
            throw new AssertionError("starting an animation marks the player for an update");
        }
        if (player.animationRequest != 829) {
            throw new AssertionError("the requested animation is queued");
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
         public void pmupdate(int pmid, int world) { }

        @Override public void sendpm(long name, int rights, byte[] chatmessage, int messagesize) { }
    }
}