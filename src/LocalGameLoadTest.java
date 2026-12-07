import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Persistent authenticated bot runner for a local, isolated GodzHell staging server.
 */
public final class LocalGameLoadTest {
    static final int MAX_CLIENTS = 1000;
    static final int MAX_CONNECTIONS_PER_SECOND = 25;
    static final int MAX_DURATION_SECONDS = 86400;
    static final int MAX_ROAM_RADIUS = 12;
    static final int MAX_MOVE_INTERVAL_SECONDS = 60;
    private static final int CONNECT_TIMEOUT_MILLIS = 5000;
    private static final int LOGIN_TIMEOUT_MILLIS = 15000;
    private static final int SOCKET_POLL_MILLIS = 250;
    private static final BigInteger RSA_PUBLIC_EXPONENT = BigInteger.valueOf(65537);
    private static final SecureRandom RANDOM = new SecureRandom();

    private LocalGameLoadTest() {
    }

    public static void main(String[] args) {
        if (args.length == 1 && "--help".equals(args[0])) {
            printUsage();
            return;
        }

        try {
            Config config = parseArguments(args);
            run(config);
        } catch (Exception e) {
            System.err.println("Load test not started: " + e.getMessage());
            System.err.println("Use --help to see safe local usage.");
            System.exit(2);
        }
    }

    static Config parseArguments(String[] args) throws Exception {
        Map<String, String> values = new HashMap<String, String>();
        boolean stagingCopyAcknowledged = false;
        for (int i = 0; i < args.length; i++) {
            String argument = args[i];
            if ("--staging-copy".equals(argument)) {
                if (stagingCopyAcknowledged) {
                    throw new IllegalArgumentException("--staging-copy was specified more than once");
                }
                stagingCopyAcknowledged = true;
            } else if (argument.startsWith("--")) {
                if (i + 1 >= args.length || args[i + 1].startsWith("--")) {
                    throw new IllegalArgumentException("Missing value for " + argument);
                }
                if (values.put(argument, args[++i]) != null) {
                    throw new IllegalArgumentException("Option specified more than once: " + argument);
                }
            } else {
                throw new IllegalArgumentException("Unexpected argument: " + argument);
            }
        }

        Set<String> allowed = new HashSet<String>();
        Collections.addAll(allowed, "--host", "--port", "--accounts", "--count",
                "--duration-seconds", "--connections-per-second", "--move-interval-seconds",
                "--roam-radius", "--center-x", "--center-y");
        for (String option : values.keySet()) {
            if (!allowed.contains(option)) {
                throw new IllegalArgumentException("Unknown option: " + option);
            }
        }
        if (!stagingCopyAcknowledged) {
            throw new IllegalArgumentException("--staging-copy is required; use only a copied, isolated staging server");
        }
        requireStagingMarker();
        if (!values.containsKey("--accounts") || !values.containsKey("--count")) {
            throw new IllegalArgumentException("--accounts and --count are required");
        }

        InetAddress address = resolveLoopbackAddress(values.containsKey("--host")
                ? values.get("--host") : "127.0.0.1");
        int port = parseBoundedInteger(values.containsKey("--port") ? values.get("--port") : "59999",
                "port", 1, 65535);
        int count = parseBoundedInteger(values.get("--count"), "count", 1, MAX_CLIENTS);
        int durationSeconds = parseBoundedInteger(values.containsKey("--duration-seconds")
                ? values.get("--duration-seconds") : "0", "duration-seconds", 0, MAX_DURATION_SECONDS);
        int connectionsPerSecond = parseBoundedInteger(values.containsKey("--connections-per-second")
                ? values.get("--connections-per-second") : "5", "connections-per-second",
                1, MAX_CONNECTIONS_PER_SECOND);
        int moveIntervalSeconds = parseBoundedInteger(values.containsKey("--move-interval-seconds")
                ? values.get("--move-interval-seconds") : "10", "move-interval-seconds",
                2, MAX_MOVE_INTERVAL_SECONDS);
        int roamRadius = parseBoundedInteger(values.containsKey("--roam-radius")
                ? values.get("--roam-radius") : "6", "roam-radius", 1, MAX_ROAM_RADIUS);
        if (values.containsKey("--center-x") != values.containsKey("--center-y")) {
            throw new IllegalArgumentException("--center-x and --center-y must be specified together");
        }
        int[] defaultCenter = getDefaultRoamCenter();
        int centerX = parseBoundedInteger(values.containsKey("--center-x")
                ? values.get("--center-x") : Integer.toString(defaultCenter[0]), "center-x", 0, 16383);
        int centerY = parseBoundedInteger(values.containsKey("--center-y")
                ? values.get("--center-y") : Integer.toString(defaultCenter[1]), "center-y", 0, 16383);
        if (centerX - roamRadius < 0 || centerX + roamRadius > 16383
                || centerY - roamRadius < 0 || centerY + roamRadius > 16383) {
            throw new IllegalArgumentException("The roam area must remain within world coordinates 0-16383");
        }
        List<Credentials> credentials = loadCredentials(values.get("--accounts"), count);
        return new Config(address, port, count, durationSeconds, connectionsPerSecond,
                moveIntervalSeconds, centerX, centerY, roamRadius, credentials);
    }

    static int[] getDefaultRoamCenter() throws IOException {
        File configuration = new File(new File("src"), "Configuration.java");
        if (!configuration.isFile()) {
            throw new IllegalArgumentException("Run this command from the server source root; missing "
                    + configuration.getPath());
        }
        int[] center = new int[2];
        String[] coordinateNames = {"START_LOCATION_X", "START_LOCATION_Y"};
        for (int coordinate = 0; coordinate < coordinateNames.length; coordinate++) {
            Pattern declaration = Pattern.compile("\\b" + coordinateNames[coordinate]
                    + "\\s*=\\s*(\\d+)\\s*;");
            boolean found = false;
            for (String line : Files.readAllLines(configuration.toPath(), StandardCharsets.UTF_8)) {
                Matcher matcher = declaration.matcher(line);
                if (matcher.find()) {
                    center[coordinate] = Integer.parseInt(matcher.group(1));
                    found = true;
                    break;
                }
            }
            if (!found) {
                throw new IllegalArgumentException("Could not find " + coordinateNames[coordinate]
                        + " in " + configuration.getPath());
            }
        }
        return center;
    }

    private static void requireStagingMarker() throws IOException {
        File marker = new File(new File("Data"), "LOCAL_LOAD_TEST_STAGING.txt");
        if (!marker.isFile()) {
            throw new IllegalArgumentException("Missing " + marker.getPath()
                    + "; create it only inside a copied, disposable staging data directory");
        }
        List<String> contents = Files.readAllLines(marker.toPath(), StandardCharsets.UTF_8);
        if (contents.size() != 1 || !"STAGING-COPY-ONLY".equals(contents.get(0))) {
            throw new IllegalArgumentException(marker.getPath()
                    + " must contain exactly STAGING-COPY-ONLY");
        }
    }

    static int parseBoundedInteger(String value, String name, int min, int max) {
        final int parsed;
        try {
            parsed = Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(name + " must be a whole number between " + min + " and " + max);
        }
        if (parsed < min || parsed > max) {
            throw new IllegalArgumentException(name + " must be between " + min + " and " + max);
        }
        return parsed;
    }

    static InetAddress resolveLoopbackAddress(String host) throws IOException {
        InetAddress[] addresses = InetAddress.getAllByName(host);
        if (addresses.length == 0) {
            throw new IllegalArgumentException("Host did not resolve: " + host);
        }
        for (InetAddress address : addresses) {
            if (!address.isLoopbackAddress()) {
                throw new IllegalArgumentException("Only loopback targets (127.0.0.1 or ::1) are allowed");
            }
        }
        return addresses[0];
    }

    static List<Credentials> loadCredentials(String fileName, int count) throws IOException {
        File credentialsFile = new File(fileName);
        if (!credentialsFile.isFile()) {
            throw new IllegalArgumentException("Account file does not exist: " + credentialsFile.getPath());
        }

        List<Credentials> credentials = new ArrayList<Credentials>();
        Set<String> seenNames = new HashSet<String>();
        List<String> lines = Files.readAllLines(credentialsFile.toPath(), StandardCharsets.UTF_8);
        for (int lineNumber = 1; lineNumber <= lines.size(); lineNumber++) {
            String line = lines.get(lineNumber - 1);
            if (line.trim().isEmpty() || line.trim().startsWith("#")) {
                continue;
            }

            if (line.startsWith("@range:")) {
                addAccountRange(line, lineNumber, credentials, seenNames);
                continue;
            }

            int separator = line.indexOf('\t');
            if (separator <= 0 || separator == line.length() - 1) {
                throw new IllegalArgumentException("Account file line " + lineNumber
                        + " must contain username<TAB>password");
            }

            String username = line.substring(0, separator).trim();
            String password = line.substring(separator + 1);
            addCredential(username, password, lineNumber, credentials, seenNames);
        }

        if (credentials.size() < count) {
            throw new IllegalArgumentException("Account file has " + credentials.size()
                    + " accounts; " + count + " are required");
        }
        return new ArrayList<Credentials>(credentials.subList(0, count));
    }

    private static void addAccountRange(String line, int lineNumber, List<Credentials> credentials,
                                        Set<String> seenNames) {
        int prefixEnd = line.indexOf('\t');
        int rangeEnd = prefixEnd < 0 ? -1 : line.indexOf('\t', prefixEnd + 1);
        if (prefixEnd <= "@range:".length() || rangeEnd <= prefixEnd + 1 || rangeEnd == line.length() - 1) {
            throw new IllegalArgumentException("Account range on line " + lineNumber
                    + " must be @range:<prefix><TAB><start>-<end><TAB><password>");
        }

        String prefix = line.substring("@range:".length(), prefixEnd);
        String range = line.substring(prefixEnd + 1, rangeEnd);
        int separator = range.indexOf('-');
        if (separator <= 0 || separator == range.length() - 1 || range.indexOf('-', separator + 1) >= 0) {
            throw new IllegalArgumentException("Invalid account range on line " + lineNumber);
        }

        String startText = range.substring(0, separator);
        String endText = range.substring(separator + 1);
        int start = parseBoundedInteger(startText, "account range start", 1, MAX_CLIENTS);
        int end = parseBoundedInteger(endText, "account range end", 1, MAX_CLIENTS);
        if (end < start) {
            throw new IllegalArgumentException("Account range end must not be less than its start on line "
                    + lineNumber);
        }
        if (!prefix.matches("[A-Za-z0-9_]+") || prefix.length() + endText.length() > 12) {
            throw new IllegalArgumentException("Invalid account range prefix on line " + lineNumber);
        }

        String password = line.substring(rangeEnd + 1);
        int width = startText.length();
        for (int value = start; value <= end; value++) {
            String number = Integer.toString(value);
            StringBuilder username = new StringBuilder(prefix);
            for (int padding = number.length(); padding < width; padding++) {
                username.append('0');
            }
            username.append(number);
            addCredential(username.toString(), password, lineNumber, credentials, seenNames);
        }
    }

    private static void addCredential(String username, String password, int lineNumber,
                                      List<Credentials> credentials, Set<String> seenNames) {
        if (username.length() < 3 || username.length() > 12
                || !username.matches("[A-Za-z0-9_ ]+")) {
            throw new IllegalArgumentException("Invalid username on account file line " + lineNumber);
        }
        if (password.length() > 80 || !isPrintableAscii(password)) {
            throw new IllegalArgumentException("Password on account file line " + lineNumber
                    + " must be 1-80 printable ASCII characters");
        }

        String normalizedName = username.toLowerCase(Locale.ROOT);
        if (!seenNames.add(normalizedName)) {
            throw new IllegalArgumentException("Duplicate username in account file: " + normalizedName);
        }
        credentials.add(new Credentials(normalizedName, password));
        if (credentials.size() > MAX_CLIENTS) {
            throw new IllegalArgumentException("Account file contains more than " + MAX_CLIENTS + " accounts");
        }
    }

    private static boolean isPrintableAscii(String value) {
        if (value.isEmpty()) {
            return false;
        }
        for (int i = 0; i < value.length(); i++) {
            char character = value.charAt(i);
            if (character < 0x20 || character > 0x7e) {
                return false;
            }
        }
        return true;
    }

    static BigInteger getServerRsaModulus() throws IOException {
        return getServerRsaConstant("RSA_MODULUS");
    }

    static BigInteger getServerRsaExponent() throws IOException {
        return getServerRsaConstant("RSA_EXPONENT");
    }

    private static BigInteger getServerRsaConstant(String name) throws IOException {
        File clientSource = new File(new File("src"), "client.java");
        if (!clientSource.isFile()) {
            throw new IllegalArgumentException("Run this command from the server source root; missing "
                    + clientSource.getPath());
        }
        Pattern declaration = Pattern.compile("\\b" + name
                + "\\s*=\\s*new\\s+BigInteger\\(\"([0-9]+)\"\\)");
        for (String line : Files.readAllLines(clientSource.toPath(), StandardCharsets.UTF_8)) {
            Matcher matcher = declaration.matcher(line);
            if (matcher.find()) {
                return new BigInteger(matcher.group(1));
            }
        }
        throw new IllegalArgumentException("Could not find " + name + " in " + clientSource.getPath());
    }

    static byte[] buildLoginFrame(Credentials credentials, long serverSessionKey,
                                  long clientSessionKey, BigInteger modulus) throws IOException {
        ByteArrayOutputStream rsaBytes = new ByteArrayOutputStream();
        DataOutputStream rsa = new DataOutputStream(rsaBytes);
        rsa.writeByte(10);
        rsa.writeLong(clientSessionKey);
        rsa.writeLong(serverSessionKey);
        rsa.writeInt(0);
        rsa.write(credentials.username.getBytes(StandardCharsets.US_ASCII));
        rsa.writeByte(10);
        rsa.write(credentials.password.getBytes(StandardCharsets.US_ASCII));
        rsa.writeByte(10);
        rsa.flush();

        byte[] encrypted = new BigInteger(1, rsaBytes.toByteArray())
                .modPow(RSA_PUBLIC_EXPONENT, modulus).toByteArray();
        if (encrypted.length > 255) {
            throw new IllegalArgumentException("RSA block is too large for the legacy login packet");
        }

        ByteArrayOutputStream packetBytes = new ByteArrayOutputStream();
        DataOutputStream packet = new DataOutputStream(packetBytes);
        packet.writeByte(255);
        packet.writeShort(317);
        packet.writeShort(562);
        packet.writeShort(711);
        packet.writeShort(1562);
        packet.writeShort(1711);
        packet.writeByte(1);
        for (int i = 0; i < 9; i++) {
            packet.writeInt(0);
        }
        packet.writeByte(encrypted.length);
        packet.write(encrypted);
        packet.flush();

        byte[] payload = packetBytes.toByteArray();
        if (payload.length > 255) {
            throw new IllegalArgumentException("Login packet is too large for the legacy protocol");
        }
        ByteArrayOutputStream frameBytes = new ByteArrayOutputStream();
        DataOutputStream frame = new DataOutputStream(frameBytes);
        frame.writeByte(16);
        frame.writeByte(payload.length);
        frame.write(payload);
        frame.flush();
        return frameBytes.toByteArray();
    }

    private static void run(Config config) throws Exception {
        final BigInteger modulus = getServerRsaModulus();
        final Stats stats = new Stats();
        final Set<Socket> openSockets = Collections.synchronizedSet(new HashSet<Socket>());
        final CountDownLatch finished = new CountDownLatch(config.credentials.size());
        Thread shutdownHook = new Thread(new Runnable() {
            @Override
            public void run() {
                closeSockets(openSockets);
            }
        }, "LocalGameLoadTest-shutdown");
        Runtime.getRuntime().addShutdownHook(shutdownHook);

        System.out.println("Local bot system: " + config.credentials.size()
                + " clients, ramp " + config.connectionsPerSecond + "/s, target "
                + config.address.getHostAddress() + ":" + config.port);
        System.out.println("Bots walk within radius " + config.roamRadius + " of "
                + config.centerX + "," + config.centerY + " every "
                + config.moveIntervalSeconds + "s.");
        System.out.println(config.durationSeconds == 0
                ? "Bots stay online until this process is stopped (Ctrl+C)."
                : "Bot sessions run for " + config.durationSeconds + "s.");
        System.out.println("Sessions save into this staging copy when disconnected.");

        try {
            long launchIntervalMillis = 1000L / config.connectionsPerSecond;
            for (int i = 0; i < config.credentials.size(); i++) {
                final Credentials credentials = config.credentials.get(i);
                Thread bot = new Thread(new Runnable() {
                    @Override
                    public void run() {
                        try {
                            runBot(config.address, config.port, credentials, modulus,
                                    config.durationSeconds, config.moveIntervalSeconds,
                                    config.centerX, config.centerY, config.roamRadius, stats, openSockets);
                        } catch (Exception e) {
                            stats.errors.incrementAndGet();
                        } finally {
                            finished.countDown();
                        }
                    }
                }, "LocalGameBot-" + (i + 1));
                bot.start();
                if ((i + 1) % 100 == 0 || i + 1 == config.credentials.size()) {
                    System.out.println("Started " + (i + 1) + "/" + config.credentials.size() + " bots");
                }
                if (i + 1 < config.credentials.size()) {
                    Thread.sleep(launchIntervalMillis);
                }
            }
            while (!finished.await(30, TimeUnit.SECONDS)) {
                System.out.println("Bots online: " + stats.active.get() + "/" + stats.accepted.get()
                        + ", walk commands sent: " + stats.movements.get());
            }
        } finally {
            closeSockets(openSockets);
            try {
                Runtime.getRuntime().removeShutdownHook(shutdownHook);
            } catch (IllegalStateException ignored) {
                // JVM shutdown is already in progress.
            }
        }

        System.out.println("Login accepted: " + stats.accepted.get());
        System.out.println("Peak simultaneous accepted sessions: " + stats.peakActive.get());
        System.out.println("Login rejected: " + stats.rejected.get());
        System.out.println("Connection/protocol errors: " + stats.errors.get());
        System.out.println("Walk commands sent: " + stats.movements.get());
        System.out.println("Sessions disconnected before their duration ended: " + stats.earlyDisconnects.get());
    }

    static void runBot(InetAddress address, int port, Credentials credentials, BigInteger modulus,
                       int durationSeconds, int moveIntervalSeconds, int centerX, int centerY, int roamRadius,
                       Stats stats, Set<Socket> openSockets) throws Exception {
        Socket socket = new Socket();
        openSockets.add(socket);
        boolean accepted = false;
        boolean stayedToEnd = false;
        try {
            socket.setTcpNoDelay(true);
            socket.connect(new InetSocketAddress(address, port), CONNECT_TIMEOUT_MILLIS);
            socket.setSoTimeout(LOGIN_TIMEOUT_MILLIS);
            DataInputStream input = new DataInputStream(socket.getInputStream());
            DataOutputStream output = new DataOutputStream(socket.getOutputStream());

            output.writeByte(14);
            output.writeByte(0);
            output.flush();

            byte[] handshakePadding = new byte[8];
            input.readFully(handshakePadding);
            for (byte value : handshakePadding) {
                if (value != 0) {
                    throw new IOException("Unexpected handshake response");
                }
            }
            if (input.readUnsignedByte() != 0) {
                stats.rejected.incrementAndGet();
                return;
            }
            long serverSessionKey = input.readLong();
            long clientSessionKey = RANDOM.nextLong();
            output.write(buildLoginFrame(credentials, serverSessionKey, clientSessionKey, modulus));
            output.flush();

            int responseCode = input.readUnsignedByte();
            if (responseCode != 2) {
                stats.rejected.incrementAndGet();
                return;
            }
            input.readUnsignedByte(); // rights
            input.readUnsignedByte(); // no-log flag
            accepted = true;
            stats.accepted.incrementAndGet();
            int active = stats.active.incrementAndGet();
            updateMaximum(stats.peakActive, active);

            Cryption outboundCipher = createOutboundCipher(clientSessionKey, serverSessionKey);
            Random roamRandom = new Random(RANDOM.nextLong());
            long now = System.nanoTime();
            long deadline = durationSeconds == 0 ? 0L
                    : now + durationSeconds * 1000000000L;
            long nextMoveAt = now;
            long moveIntervalNanos = moveIntervalSeconds * 1000000000L;
            byte[] discardBuffer = new byte[4096];
            while (durationSeconds == 0 || System.nanoTime() - deadline < 0L) {
                now = System.nanoTime();
                if (now - nextMoveAt >= 0L) {
                    int[] target = chooseRoamTarget(roamRandom, centerX, centerY, roamRadius);
                    output.write(buildWalkPacket(target[0], target[1], outboundCipher));
                    output.flush();
                    stats.movements.incrementAndGet();
                    nextMoveAt = now + moveIntervalNanos;
                }

                int timeoutMillis = SOCKET_POLL_MILLIS;
                if (durationSeconds > 0) {
                    long remainingNanos = deadline - System.nanoTime();
                    if (remainingNanos <= 0L) {
                        break;
                    }
                    long remainingMillis = Math.max(1L, remainingNanos / 1000000L);
                    timeoutMillis = (int) Math.min(timeoutMillis, remainingMillis);
                }
                socket.setSoTimeout(timeoutMillis);
                try {
                    if (input.read(discardBuffer) == -1) {
                        return;
                    }
                } catch (SocketTimeoutException ignored) {
                    // Poll periodically to keep the bot moving while draining game updates.
                }
            }
            stayedToEnd = true;
        } finally {
            if (accepted) {
                stats.active.decrementAndGet();
                if (!stayedToEnd) {
                    stats.earlyDisconnects.incrementAndGet();
                }
            }
            openSockets.remove(socket);
            try {
                socket.close();
            } catch (IOException ignored) {
            }
        }
    }

    static Cryption createOutboundCipher(long clientSessionKey, long serverSessionKey) {
        int[] sessionKey = {
                (int) (clientSessionKey >> 32), (int) clientSessionKey,
                (int) (serverSessionKey >> 32), (int) serverSessionKey
        };
        return new Cryption(sessionKey);
    }

    static byte[] buildWalkPacket(int targetX, int targetY, Cryption outboundCipher) throws IOException {
        if (targetX < 0 || targetX > 16383 || targetY < 0 || targetY > 16383) {
            throw new IllegalArgumentException("Walk target is outside world coordinates 0-16383");
        }
        ByteArrayOutputStream packetBytes = new ByteArrayOutputStream();
        DataOutputStream packet = new DataOutputStream(packetBytes);
        packet.writeByte((164 + outboundCipher.getNextKey()) & 0xff);
        packet.writeByte(5);
        packet.writeByte(targetX + 128);
        packet.writeByte(targetX >> 8);
        packet.writeByte(targetY);
        packet.writeByte(targetY >> 8);
        packet.writeByte(0);
        packet.flush();
        return packetBytes.toByteArray();
    }

    static int[] chooseRoamTarget(Random random, int centerX, int centerY, int radius) {
        if (radius < 1 || radius > MAX_ROAM_RADIUS
                || centerX - radius < 0 || centerX + radius > 16383
                || centerY - radius < 0 || centerY + radius > 16383) {
            throw new IllegalArgumentException("Invalid roam area");
        }
        int offsetX;
        int offsetY;
        do {
            offsetX = random.nextInt(radius * 2 + 1) - radius;
            offsetY = random.nextInt(radius * 2 + 1) - radius;
        } while (offsetX * offsetX + offsetY * offsetY > radius * radius);
        return new int[] {centerX + offsetX, centerY + offsetY};
    }

    private static void updateMaximum(AtomicInteger maximum, int value) {
        int previous;
        do {
            previous = maximum.get();
            if (value <= previous) {
                return;
            }
        } while (!maximum.compareAndSet(previous, value));
    }

    private static void closeSockets(Set<Socket> sockets) {
        synchronized (sockets) {
            for (Socket socket : sockets) {
                try {
                    socket.close();
                } catch (IOException ignored) {
                }
            }
        }
    }

    private static void printUsage() {
        System.out.println("Usage: LoadTest.bat --accounts <file> --count <1-1000> --staging-copy"
                + " [--host 127.0.0.1] [--port 59999]"
                + " [--duration-seconds 0-86400] [--connections-per-second 1-25]"
                + " [--move-interval-seconds 2-60] [--roam-radius 1-12]"
                + " [--center-x 0-16383 --center-y 0-16383]");
        System.out.println("Duration defaults to 0 (run until Ctrl+C); movement defaults to a 6-tile radius around the configured start.");
        System.out.println("Account file: one disposable username<TAB>password per line; character files are not required.");
        System.out.println("Only loopback targets are accepted; missing character files may be created by the server.");
    }

    static final class Config {
        final InetAddress address;
        final int port;
        final int count;
        final int durationSeconds;
        final int connectionsPerSecond;
        final int moveIntervalSeconds;
        final int centerX;
        final int centerY;
        final int roamRadius;
        final List<Credentials> credentials;

        Config(InetAddress address, int port, int count, int durationSeconds,
               int connectionsPerSecond, int moveIntervalSeconds, int centerX, int centerY,
               int roamRadius, List<Credentials> credentials) {
            this.address = address;
            this.port = port;
            this.count = count;
            this.durationSeconds = durationSeconds;
            this.connectionsPerSecond = connectionsPerSecond;
            this.moveIntervalSeconds = moveIntervalSeconds;
            this.centerX = centerX;
            this.centerY = centerY;
            this.roamRadius = roamRadius;
            this.credentials = credentials;
        }
    }

    static final class Credentials {
        final String username;
        final String password;

        Credentials(String username, String password) {
            this.username = username;
            this.password = password;
        }
    }

    static final class Stats {
        final AtomicInteger accepted = new AtomicInteger();
        final AtomicInteger rejected = new AtomicInteger();
        final AtomicInteger errors = new AtomicInteger();
        final AtomicInteger active = new AtomicInteger();
        final AtomicInteger peakActive = new AtomicInteger();
        final AtomicInteger movements = new AtomicInteger();
        final AtomicInteger earlyDisconnects = new AtomicInteger();
    }
}