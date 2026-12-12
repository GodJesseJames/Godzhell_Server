import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class VoiceChatServer implements Runnable {
    private static final int PORT = Integer.getInteger("godzhell.voice.port", 59998);
    private static final int MAX_PACKETS_PER_SECOND = 60;
    private static final int VOICE_RANGE_TILES = 12;
    private static final SecureRandom RANDOM = new SecureRandom();
    private static final Map<Long, VoiceSession> SESSIONS = new ConcurrentHashMap<>();
    private static final Map<client, VoiceSession> PLAYER_SESSIONS = new ConcurrentHashMap<>();
    private static volatile VoiceChatServer instance;

    private final DatagramSocket socket;
    private volatile boolean running = true;

    private VoiceChatServer(DatagramSocket socket) {
        this.socket = socket;
    }

    public static synchronized void start() {
        if (instance != null) {
            return;
        }
        try {
            DatagramSocket socket = new DatagramSocket(PORT);
            socket.setSoTimeout(1000);
            instance = new VoiceChatServer(socket);
            Thread thread = new Thread(instance, "VoiceChat-Relay");
            thread.setDaemon(true);
            thread.start();
            System.out.println("Voice chat UDP relay listening on port " + PORT + ".");
        } catch (IOException exception) {
            System.err.println("Voice chat is disabled; unable to bind UDP port " + PORT + ": "
                    + exception.getMessage());
        }
    }

    public static synchronized void shutdown() {
        VoiceChatServer service = instance;
        instance = null;
        if (service != null) {
            service.running = false;
            service.socket.close();
        }
        SESSIONS.clear();
        PLAYER_SESSIONS.clear();
    }

    static String register(client player) {
        VoiceChatServer service = instance;
        if (service == null || !service.running || player == null || !player.isActive
                || player.disconnected || player.connectedFrom == null) {
            return null;
        }

        VoiceSession previous = PLAYER_SESSIONS.remove(player);
        if (previous != null) {
            SESSIONS.remove(previous.token, previous);
        }

        long token;
        do {
            token = RANDOM.nextLong();
        } while (token == 0L || SESSIONS.containsKey(token));

        VoiceSession session = new VoiceSession(token, player);
        SESSIONS.put(token, session);
        PLAYER_SESSIONS.put(player, session);
        return PORT + ":" + Long.toHexString(token);
    }

    @Override
    public void run() {
        byte[] receiveBuffer = new byte[VoiceChatProtocol.CLIENT_HEADER_SIZE + VoiceChatProtocol.FRAME_SIZE + 1];
        long nextSessionCleanup = 0L;
        while (running) {
            DatagramPacket packet = new DatagramPacket(receiveBuffer, receiveBuffer.length);
            try {
                socket.receive(packet);
                handle(packet);
            } catch (SocketTimeoutException timeout) {
            } catch (IOException exception) {
                if (running) {
                    System.err.println("Voice chat relay receive failed: " + exception.getMessage());
                }
            } catch (RuntimeException exception) {
                System.err.println("Rejected malformed voice packet: " + exception.getMessage());
            }
            long now = System.currentTimeMillis();
            if (now >= nextSessionCleanup) {
                removeDisconnectedSessions();
                nextSessionCleanup = now + 1000L;
            }
        }
    }

    private void handle(DatagramPacket packet) throws IOException {
        if (packet.getLength() != VoiceChatProtocol.CLIENT_HEADER_SIZE
                && packet.getLength() != VoiceChatProtocol.CLIENT_HEADER_SIZE + VoiceChatProtocol.FRAME_SIZE) {
            return;
        }
        ByteBuffer buffer = ByteBuffer.wrap(packet.getData(), packet.getOffset(), packet.getLength())
                .order(ByteOrder.BIG_ENDIAN);
        if (buffer.getInt() != VoiceChatProtocol.MAGIC) {
            return;
        }
        byte type = buffer.get();
        long token = buffer.getLong();
        int sequence = buffer.getShort() & 0xffff;
        VoiceSession session = SESSIONS.get(token);
        if (session == null) {
            return;
        }
        if (!isActive(session.player)) {
            SESSIONS.remove(session.token, session);
            PLAYER_SESSIONS.remove(session.player, session);
            return;
        }
        if (!matchesGameAddress(session.player, packet.getAddress())) {
            return;
        }

        session.address = packet.getAddress();
        session.port = packet.getPort();
        session.lastActivity = System.currentTimeMillis();
        if (type == VoiceChatProtocol.TYPE_HELLO && packet.getLength() == VoiceChatProtocol.CLIENT_HEADER_SIZE) {
            return;
        }
        if (type != VoiceChatProtocol.TYPE_AUDIO
                || packet.getLength() != VoiceChatProtocol.CLIENT_HEADER_SIZE + VoiceChatProtocol.FRAME_SIZE
                || !session.accept(sequence, System.currentTimeMillis())) {
            return;
        }

        byte[] audio = Arrays.copyOfRange(packet.getData(), packet.getOffset() + VoiceChatProtocol.CLIENT_HEADER_SIZE,
                packet.getOffset() + packet.getLength());
        byte[] relay = VoiceChatProtocol.createRelayPacket(session.player.playerId, sequence, audio);
        DatagramPacket outgoing = new DatagramPacket(relay, relay.length);
        int relayedTo = 0;
        for (VoiceSession recipient : SESSIONS.values()) {
            if (recipient == session || recipient.address == null || recipient.port <= 0
                    || !isActive(recipient.player) || !areNearby(session.player, recipient.player)) {
                continue;
            }
            if (relayedTo >= 64) {
                break;
            }
            outgoing.setAddress(recipient.address);
            outgoing.setPort(recipient.port);
            socket.send(outgoing);
            relayedTo++;
        }
    }

    private static boolean isActive(client player) {
        return player != null && player.isActive && !player.disconnected && player.playerName != null;
    }

    private static boolean matchesGameAddress(client player, InetAddress address) {
        return player.connectedFrom != null && player.connectedFrom.equals(address.getHostAddress());
    }

    static boolean areNearby(Player first, Player second) {
        return first != null && second != null && first.heightLevel == second.heightLevel
                && Math.max(Math.abs(first.absX - second.absX), Math.abs(first.absY - second.absY))
                <= VOICE_RANGE_TILES;
    }

    private static void removeDisconnectedSessions() {
        for (VoiceSession session : SESSIONS.values()) {
            if (!isActive(session.player)
                    || System.currentTimeMillis() - session.lastActivity > 120000L) {
                SESSIONS.remove(session.token, session);
                PLAYER_SESSIONS.remove(session.player, session);
            }
        }
    }

    private static final class VoiceSession {
        private final long token;
        private final client player;
        private volatile InetAddress address;
        private volatile int port;
        private volatile long lastActivity = System.currentTimeMillis();
        private long rateWindowStart;
        private int packetsInWindow;
        private int lastSequence = -1;

        private VoiceSession(long token, client player) {
            this.token = token;
            this.player = player;
        }

        private boolean accept(int sequence, long now) {
            if (now - rateWindowStart >= 1000L) {
                rateWindowStart = now;
                packetsInWindow = 0;
            }
            if (++packetsInWindow > MAX_PACKETS_PER_SECOND) {
                return false;
            }
            if (lastSequence >= 0) {
                int difference = sequence - lastSequence & 0xffff;
                if (difference == 0 || difference >= 0x8000) {
                    return false;
                }
            }
            lastSequence = sequence;
            return true;
        }
    }
}