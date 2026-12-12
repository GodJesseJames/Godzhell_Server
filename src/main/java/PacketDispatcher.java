import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public final class PacketDispatcher {
    private static final Map<Integer, PacketHandler> HANDLERS = createHandlers();

    private PacketDispatcher() {
    }

    private static Map<Integer, PacketHandler> createHandlers() {
        Map<Integer, PacketHandler> handlers = new HashMap<>();
        handlers.put(0, new IdlePacket());
        handlers.put(40, new DialogueSwitchPacket());
        handlers.put(202, new IdleLogoutPacket());
        handlers.put(210, new RegionLoadedPacket());
        handlers.put(VoiceChatProtocol.REQUEST_OPCODE, new VoiceChatRequestPacket());
        return Collections.unmodifiableMap(handlers);
    }

    public static boolean dispatch(client player, int opcode) throws Exception {
        PacketHandler handler = HANDLERS.get(opcode);
        if (handler == null) {
            return false;
        }
        handler.handle(player);
        return true;
    }
}