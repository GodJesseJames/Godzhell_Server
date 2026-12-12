import java.nio.ByteBuffer;
import java.nio.ByteOrder;

final class VoiceChatProtocol {
    static final int REQUEST_OPCODE = 250;
    static final String CONFIG_PREFIX = "VOICECHATCFG:";
    static final int MAGIC = 0x47485631;
    static final byte TYPE_HELLO = 1;
    static final byte TYPE_AUDIO = 2;
    static final byte TYPE_RELAY = 3;
    static final int FRAME_SIZE = 160;
    static final int CLIENT_HEADER_SIZE = 15;
    static final int RELAY_HEADER_SIZE = 9;

    private VoiceChatProtocol() {
    }

    static byte[] createRelayPacket(int senderId, int sequence, byte[] audio) {
        if (audio == null || audio.length != FRAME_SIZE) {
            throw new IllegalArgumentException("Invalid voice frame length.");
        }
        ByteBuffer packet = ByteBuffer.allocate(RELAY_HEADER_SIZE + FRAME_SIZE).order(ByteOrder.BIG_ENDIAN);
        packet.putInt(MAGIC);
        packet.put(TYPE_RELAY);
        packet.putShort((short) senderId);
        packet.putShort((short) sequence);
        packet.put(audio);
        return packet.array();
    }
}