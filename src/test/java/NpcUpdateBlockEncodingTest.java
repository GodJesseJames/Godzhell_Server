public final class NpcUpdateBlockEncodingTest {
    public static void main(String[] args) {
        testUpdateBlocksFollowClientReadOrder();
    }

    private static void testUpdateBlocksFollowClientReadOrder() {
        NPC npc = new NPC(1, 49);
        npc.updateRequired = true;
        npc.animUpdateRequired = true;
        npc.animNumber = 0x1234;
        npc.dirUpdateRequired = true;
        npc.direction = 5;
        npc.textUpdateRequired = true;
        npc.textUpdate = "We're the gateway to hell! fite us and die!!!!!!!!!";
        npc.hitUpdateRequired = true;
        npc.hitDiff = 4;
        npc.HP = 50;
        npc.MaxHP = 100;
        npc.turnUpdateRequired = true;
        npc.focusPointX = 0x1234;
        npc.focusPointY = 0x5678;
        int hpBeforeUpdate = npc.HP;

        stream actual = new stream(new byte[128]);
        npc.appendNPCUpdateBlock(actual);

        stream expected = new stream(new byte[128]);
        expected.writeByte(0x10 | 0x20 | 0x01 | 0x40 | 0x04);
        expected.writeWordBigEndian(npc.animNumber);
        expected.writeByte(1);
        expected.writeWord(npc.direction);
        expected.writeString(npc.textUpdate);
        expected.writeByteC(npc.hitDiff);
        expected.writeByteS(1);
        expected.writeByteS(hpBeforeUpdate - npc.hitDiff);
        expected.writeByteC(npc.MaxHP);
        expected.writeWordBigEndian(npc.focusPointX);
        expected.writeWordBigEndian(npc.focusPointY);

        assertBytesEqual(expected, actual,
                "NPC update blocks must match the client's decode order");
    }

    private static void assertBytesEqual(stream expected, stream actual, String message) {
        if (expected.currentOffset != actual.currentOffset) {
            throw new AssertionError(message + ": expected " + expected.currentOffset
                    + " bytes but got " + actual.currentOffset);
        }
        for (int i = 0; i < expected.currentOffset; i++) {
            if (expected.buffer[i] != actual.buffer[i]) {
                throw new AssertionError(message + ": mismatch at byte " + i
                        + ", expected " + (expected.buffer[i] & 0xff)
                        + " but got " + (actual.buffer[i] & 0xff));
            }
        }
    }
}