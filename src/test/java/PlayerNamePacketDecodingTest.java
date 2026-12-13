public final class PlayerNamePacketDecodingTest {
    public static void main(String[] args) {
        if (packetSizes.getPacketSize(60) != 8) {
            throw new AssertionError("Player-name input packet must contain an 8-byte encoded name");
        }

        long encodedName = misc.playerNameToLong("TrainHost");
        if (!"trainhost".equals(misc.longToPlayerName(encodedName))) {
            throw new AssertionError("A valid encoded player name did not round-trip");
        }
        if (!misc.longToPlayerName(-35L).isEmpty()) {
            throw new AssertionError("A negative encoded player name was not rejected");
        }

        long tooLongName = 1L;
        for (int i = 0; i < 12; i++) {
            tooLongName *= 37L;
        }
        if (!misc.longToPlayerName(tooLongName).isEmpty()) {
            throw new AssertionError("An encoded player name longer than 12 characters was not rejected");
        }
    }
}