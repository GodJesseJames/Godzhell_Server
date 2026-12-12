import java.io.*;
import java.util.*;
import java.util.concurrent.*;

import org.jboss.netty.channel.Channel;

public class PlayerHandler {

    // Remark: the player structures are just a temporary solution for now
    // Later we will avoid looping through all the players for each player
    // by making use of a hash table maybe based on map regions (8x8 granularity should be ok)
    public static final int maxPlayers = 2000;
    public static volatile Player[] players = new Player[maxPlayers];
    public static String kickNick = "";
    public static boolean kickAllPlayers = false;
    public static String messageToAll = "";
    public static volatile int playerCount = 0;
    public static String[] playersCurrentlyOn = new String[maxPlayers];
    public static boolean updateAnnounced;
    public static boolean updateRunning;
    public static int updateSeconds;
    public static long updateStartTime;
    public static int playerSlotSearchStart = 1;            // where we start searching at when adding a new player
    public int lastchatid = 1; //PM System
    private static final Object SLOT_LOCK = new Object();
    private static final boolean[] slotFree = new boolean[maxPlayers];
    // holds indices of all currently-free player slots
    private static final ArrayDeque<Integer> freeSlots = new ArrayDeque<>(maxPlayers);
    private final ConcurrentLinkedQueue<Player> disconnectQueue =
            new ConcurrentLinkedQueue<>();
    private ServerBot[] serverBots = new ServerBot[0];
    private static final java.util.concurrent.atomic.AtomicInteger LOGIN_THREAD_ID =
            new java.util.concurrent.atomic.AtomicInteger();
    private final ThreadPoolExecutor loginExecutor = new ThreadPoolExecutor(
            8,
            8,
            0L,
            TimeUnit.MILLISECONDS,
            new ArrayBlockingQueue<>(256),
            r -> {
                Thread t = new Thread(r, "PlayerLogin-" + LOGIN_THREAD_ID.incrementAndGet());
                t.setDaemon(true);
                return t;
            },
            new ThreadPoolExecutor.AbortPolicy()
    );
    private long slowestTime = 0;
    private String slowestStage = "";
    // (Equivalent to Executors.newCachedThreadPool(factory) but with a sane max)
    private final ExecutorService saveExec =
            new ThreadPoolExecutor(
                    2,
                    2,
                    0L,
                    TimeUnit.MILLISECONDS,
                    new ArrayBlockingQueue<>(500),
                    r -> {
                        Thread t = new Thread(r, "Save-Worker");
                        t.setDaemon(true);
                        return t;
                    },
                    new ThreadPoolExecutor.CallerRunsPolicy()
            );
    PlayerHandler() {
        synchronized (SLOT_LOCK) {
            Arrays.fill(players, null);
            publishPlayerArray();
        }
        initFreeSlots();
        startServerBots();
    }

    private static void publishPlayerArray() {
        // Publish in-place slot updates to legacy readers of the volatile array reference.
        players = players;
    }

    public static int getPlayerCount() {
        return playerCount;
    }

    public static int[] toIntArray(ArrayList<Integer> integerList) {
        int[] intArray = new int[integerList.size()];

        for (int i = 0; i < integerList.size(); i++) {
            intArray[i] = integerList.get(i);
        }

        return intArray;
    }
    public void fullyWipePlayerPresence() {
        synchronized (SLOT_LOCK) {
            for (int i = 0; i < maxPlayers; i++) {
                playersCurrentlyOn[i] = "";
            }
        }
    }
    public static boolean isPlayerOn(String playerName) {
        if (playerName == null) {
            return false;
        }

        synchronized (SLOT_LOCK) {
            for (int i = 0; i < maxPlayers; i++) {
                String name = playersCurrentlyOn[i];
                if (name != null && name.equalsIgnoreCase(playerName)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int getPlayerID(String playerName) {
        if (playerName == null) return -1;

        synchronized (SLOT_LOCK) {
            for (int i = 0; i < maxPlayers; i++) {
                Player p = players[i];
                if (p == null || !p.isActive || p.playerName == null) continue;

                if (p.playerName.equalsIgnoreCase(playerName)) {
                    return i;
                }
            }
        }
        return -1;
    }

    public client newPlayerClient(Channel channel, String connectedFrom) {

        int slot = -1;
        client newClient = null;
        boolean playerRegistered = false;
        boolean slotReserved = false;

        try {
            synchronized (SLOT_LOCK) {
                slot = getAvailableSlot();
                if (slot != -1) {
                    slotReserved = true;
                    try {
                        newClient = new client(channel, slot);

                        newClient.handler = this;
                        newClient.connectedFrom = connectedFrom;
                        newClient.savefile = false;
                        newClient.isActive = false;
                        newClient.disconnected = false;

                        players[slot] = newClient;
                        publishPlayerArray();
                        playerRegistered = true;
                        slotReserved = false;
                    } catch (Exception e) {
                        releaseSlot(slot);
                        slotReserved = false;
                        throw e;
                    }
                }
            }

            if (slot == -1) {
                System.out.println("Server full.");
                channel.close();
                return null;
            }

            updatePlayerNames();

            if (newClient.disconnected || !channel.isConnected()) {
                disconnectNow(slot, newClient);
                return null;
            }

            try {
                newClient.startLogin(loginExecutor);
            } catch (RejectedExecutionException e) {
                System.out.println("Login queue is full; rejecting connection from " + connectedFrom + ".");
                newClient.closeConnection();
                return null;
            }

            System.out.println("Player connected from " + connectedFrom + " (slot " + slot + ")");
            return newClient;

        } catch (Exception e) {

            System.out.println("[LOGIN ERROR] slot=" + slot);
            e.printStackTrace();

            if (playerRegistered) {
                cleanupSlot(slot, newClient);
            } else if (slotReserved) {
                releaseSlot(slot);
            }

            if (newClient != null) {
                try { newClient.destruct(); } catch (Exception ignored) {}
            }

            updatePlayerNames();

            channel.close();
            return null;
        }
    }
    public void destruct() {

        for (int i = 1; i < maxPlayers; i++) {
            Player p = players[i];

            if (p != null) {
                disconnectNow(i, p);
            }
        }

        processDisconnectQueue();

        synchronized (SLOT_LOCK) {

            Arrays.fill(players, null);
            Arrays.fill(playersCurrentlyOn, null);
            publishPlayerArray();

            playerCount = 0;

            freeSlots.clear();
            Arrays.fill(slotFree, false);

            for (int i = 1; i < maxPlayers; i++) {
                freeSlots.addLast(i);
                slotFree[i] = true;
            }
        }
    }
    public static void updatePlayerNames() {
        synchronized (SLOT_LOCK) {
            playerCount = 0;

            for (int i = 0; i < maxPlayers; i++) {
                Player p = players[i];

                if (p != null && p.isActive) {
                    playersCurrentlyOn[i] = p.playerName;
                    playerCount++;
                } else {
                    playersCurrentlyOn[i] = null;
                }
            }
        }
    }
    public void reset() {
        destruct(); // Wipe players and data
        fullyWipePlayerPresence();
        playerCount = 0;
        kickAllPlayers = false;
        kickNick = "";
        messageToAll = "";
        updateAnnounced = false;
        updateRunning = false;
        updateSeconds = 0;
        updateStartTime = 0;
        initFreeSlots();
    }

    private void initFreeSlots() {
        synchronized (SLOT_LOCK) {

            freeSlots.clear();

            Arrays.fill(slotFree, false);

            for (int i = 1; i < maxPlayers; i++) {

                if (players[i] == null) {
                    freeSlots.addLast(i);
                    slotFree[i] = true;
                }
            }
        }
    }

    private int rotateStart = 0;
    private int cachedTodayYmd = 0;
    private static int computeTodayYmd() {
        // No Calendar allocs; simple UTC/local doesn’t matter for daily stamp
        java.time.LocalDate d = java.time.LocalDate.now();
        return d.getYear() * 10000 + d.getMonthValue() * 100 + d.getDayOfMonth();
    }
    private static long lastTick = System.currentTimeMillis();

    public void process() {
        long tickStart = System.nanoTime();
        slowestStage = "";
        slowestTime = 0;

        try {
            runStage("computeTodayYmd", () -> {
                cachedTodayYmd = computeTodayYmd();
            });

            runStage("broadcastMessageToAll", this::broadcastMessageToAll);

            runStage("kickAllIfNeeded", this::kickAllIfNeeded);

            runStage("processAllPlayers", this::processAllPlayers);

            runStage("maintainServerBots", this::ensureServerBotsRegistered);

            runStage("updateAllPlayers", this::updateAllPlayers);

            runStage("postProcessAllPlayers", this::postProcessAllPlayers);

            runStage("processDisconnectQueue", this::processDisconnectQueue);

            runStage("handleServerUpdate", this::handleServerUpdate);

            long total = (System.nanoTime() - tickStart) / 1_000_000;

            if (total > 100) {
                System.out.println("\n[TICK LAG] " + total + "ms");
                System.out.println("Slowest stage: " + slowestStage + " (" + slowestTime + "ms)\n");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        // helper method inside class or lambda-friendly version below
    }
    private void runStage(String name, Runnable task) {
        long start = System.nanoTime();

        try {
            task.run();
        } catch (Exception e) {
            System.out.println("[STAGE CRASH] " + name);
            e.printStackTrace();
        }

        long took = (System.nanoTime() - start) / 1_000_000;

        if (took > 10) {
            System.out.println("[STAGE SLOW] " + name + " took " + took + "ms");
        }

        // track worst offender (you can make these fields)
        if (took > slowestTime) {
            slowestTime = took;
            slowestStage = name;
        }
    }

    private int getAvailableSlot() {
        synchronized (SLOT_LOCK) {

            while (!freeSlots.isEmpty()) {

                int slot = freeSlots.pollFirst();

                if (slot <= 0 || slot >= maxPlayers) {
                    continue;
                }

                if (players[slot] == null && slotFree[slot]) {
                    slotFree[slot] = false;
                    return slot;
                }
            }

            return -1;
        }
    }

    public void startServerBots() {
        synchronized (SLOT_LOCK) {
            if (serverBots.length == 0) {
                serverBots = new ServerBot[ServerBot.COUNT];
            }
        }
        ensureServerBotsRegistered();
    }

    void ensureServerBotsRegistered() {
        if (serverBots.length == 0) {
            return;
        }

        boolean changed = false;
        synchronized (SLOT_LOCK) {
            for (int i = 0; i < serverBots.length; i++) {
                ServerBot bot = serverBots[i];
                if (bot != null && bot.playerId > 0 && bot.playerId < maxPlayers
                        && players[bot.playerId] == bot && bot.isActive && !bot.disconnected) {
                    continue;
                }

                PlayerAutoSave savedState = bot == null
                        ? ServerBotPersistence.load(i + 1)
                        : ServerBotPersistence.snapshot(bot);

                if (bot != null && bot.playerId > 0 && bot.playerId < maxPlayers
                        && players[bot.playerId] == bot) {
                    disconnectNow(bot.playerId, bot);
                    changed = true;
                }

                int slot = getAvailableSlot();
                if (slot == -1) {
                    System.out.println("Unable to restore server bot " + (i + 1) + ": no free player slots.");
                    continue;
                }

                int[] spawn = chooseBotSpawn(i + 1);
                String botName = chooseBotName(savedState == null ? null : savedState.playerName, i + 1);
                ServerBot replacement = new ServerBot(slot, i + 1, spawn[0], spawn[1], botName, savedState);
                replacement.handler = this;
                replacement.connectedFrom = "server";
                players[slot] = replacement;
                publishPlayerArray();
                serverBots[i] = replacement;
                changed = true;
            }
        }

        if (changed) {
            updatePlayerNames();
        }
    }

    private String chooseBotName(String savedName, int botNumber) {
        if (isAvailableBotName(savedName)) {
            return savedName;
        }

        Random random = new Random(System.nanoTime() ^ (botNumber * 0x9E3779B9L));
        for (int attempt = 0; attempt < 1000; attempt++) {
            String candidate = ServerBot.randomPersonName(random);
            if (isAvailableBotName(candidate)) {
                return candidate;
            }
        }
        for (int suffix = 0; ; suffix++) {
            String candidate = "Player" + botNumber + suffix;
            if (candidate.length() <= 12 && isAvailableBotName(candidate)) {
                return candidate;
            }
        }
    }

    private boolean isAvailableBotName(String name) {
        if (name == null || !name.matches("[A-Za-z0-9_]{1,12}")) {
            return false;
        }
        for (Player player : players) {
            if (player != null && player.playerName != null && player.playerName.equalsIgnoreCase(name)) {
                return false;
            }
        }
        return !new File("./Data/characters/" + name + ".txt").exists()
                && !new File("./Data/savedgames/" + name + ".dat").exists();
    }

    void saveServerBot(int botNumber, PlayerAutoSave savedState) {
        if (botNumber < 1 || botNumber > ServerBot.COUNT || savedState == null) {
            return;
        }
        saveExec.submit(() -> ServerBotPersistence.save(botNumber, savedState));
    }

    private int[] chooseBotSpawn(int botNumber) {
        Random random = new Random(System.nanoTime() ^ (botNumber * 0x9E3779B9L));
        int centerX = Configuration.START_LOCATION_X;
        int centerY = Configuration.START_LOCATION_Y;
        for (int attempt = 0; attempt < 256; attempt++) {
            int[] candidate = ServerBot.chooseRoamTarget(random, centerX, centerY);
            if (!isBotSpawnTileClear(candidate[0], candidate[1])) {
                continue;
            }
            boolean occupied = false;
            for (Player player : players) {
                if (player != null && player.isActive
                        && player.absX == candidate[0] && player.absY == candidate[1]) {
                    occupied = true;
                    break;
                }
            }
            if (!occupied) {
                return candidate;
            }
        }
        return new int[] {centerX, centerY};
    }

    private boolean isBotSpawnTileClear(int x, int y) {
        try {
            return Region.getClipping(x, y, 0) == 0;
        } catch (RuntimeException ignored) {
            return true;
        }
    }

    private static void releaseSlot(int slot) {
        if (slot <= 0 || slot >= maxPlayers) {
            return;
        }

        synchronized (SLOT_LOCK) {
            if (slotFree[slot]) {
                return;
            }

            slotFree[slot] = true;
            freeSlots.addFirst(slot); // Reuse most recently released slot
        }
    }

    private void updateAllPlayers() {
        activeCount = collectActivePlayerIndices(players, activeIdx);
        playerSpatialIndex.clear();
        for (int n = 0; n < activeCount; n++) {
            int playerIndex = activeIdx[n];
            Player player = players[playerIndex];
            if (player != null && player.isActive) {
                playerSpatialIndex.add(player.heightLevel, player.absX, player.absY, playerIndex);
            }
        }

        NPC[] npcs = NPCHandler.npcs;
        if (activeNpcIdx.length < npcs.length) {
            activeNpcIdx = Arrays.copyOf(activeNpcIdx, npcs.length);
            nearbyNpcIdx = Arrays.copyOf(nearbyNpcIdx, npcs.length);
        }
        activeNpcCount = collectActiveNpcIndices(npcs, activeNpcIdx);
        npcSpatialIndex.clear();
        for (int n = 0; n < activeNpcCount; n++) {
            int npcIndex = activeNpcIdx[n];
            NPC npc = npcs[npcIndex];
            if (npc != null) {
                npcSpatialIndex.add(npc.heightLevel, npc.absX, npc.absY, npcIndex);
            }
        }
        playerSpatialIndex.pruneUnusedBuckets();
        npcSpatialIndex.pruneUnusedBuckets();

        for (int n = 0; n < activeCount; n++) {
            int i = activeIdx[n];
            Player p = players[i];
            if (p == null || !p.isActive || p.disconnected) continue;

            try {
                // Only initialize once (move out of update path as much as possible)
                if (!p.initialized) {
                    p.initialize();
                    p.initialized = true;
                    continue;
                }

                long start = System.nanoTime();

                p.update();

                long took = (System.nanoTime() - start) / 1_000_000;

                // Only log meaningful spikes (prevents log spam lag)
                if (took > 5) {
                    System.out.println("[PLAYER UPDATE SLOW] "
                            + p.playerName + " took " + took + "ms");
                }

            } catch (Exception t) {
                System.out.println("[UPDATE CRASH] " + (p.playerName != null ? p.playerName : "unknown"));
                t.printStackTrace();
                disconnectNow(i, p);
            }
        }
    }
    private void broadcastMessageToAll() {
        if (!messageToAll.isEmpty()) {
            for (int i = 1; i < maxPlayers; i++) {
                if (players[i] != null) {
                    players[i].globalMessage = messageToAll;
                }
            }
            messageToAll = "";
        }
    }

    private void cleanupSlot(int slot, Player p) {
        if (slot <= 0 || slot >= maxPlayers) {
            return;
        }

        synchronized (SLOT_LOCK) {

            // Make sure this slot still belongs to this player.
            if (players[slot] != p) {
                return;
            }

            players[slot] = null;
            playersCurrentlyOn[slot] = null;
            publishPlayerArray();

            // Return slot exactly once.
            if (!slotFree[slot]) {
                slotFree[slot] = true;
                freeSlots.addFirst(slot);
            }
        }
    }

    private void kickAllIfNeeded() {
        if (kickAllPlayers) {
            for (int i = 1; i < maxPlayers; i++) {
                if (players[i] != null && !(players[i] instanceof ServerBot)) {
                    players[i].isKicked = true;
                }
            }
            kickAllPlayers = false;
        }
    }
    private final int[] activeIdx = new int[maxPlayers];
    private int[] activeNpcIdx = new int[NPCHandler.maxNPCs];
    private final int[] nearbyPlayerIdx = new int[maxPlayers];
    private int[] nearbyNpcIdx = new int[NPCHandler.maxNPCs];
    private int activeCount;
    private int activeNpcCount;
    private final SpatialIndex playerSpatialIndex = new SpatialIndex();
    private final SpatialIndex npcSpatialIndex = new SpatialIndex();

    int activePlayerCount() {
        return activeCount;
    }

    int activePlayerIndexAt(int position) {
        return activeIdx[position];
    }

    static final class SpatialIndex {
        private final HashMap<Integer, HashMap<Long, IndexBucket>> bucketsByHeight = new HashMap<>();
        private int generation;
        private int activeBucketCount;
        private int storedBucketCount;

        void clear() {
            if (generation == Integer.MAX_VALUE) {
                for (HashMap<Long, IndexBucket> buckets : bucketsByHeight.values()) {
                    for (IndexBucket bucket : buckets.values()) {
                        bucket.generation = 0;
                    }
                }
                generation = 0;
            }
            generation++;
            activeBucketCount = 0;
        }

        void add(int height, int x, int y, int index) {
            HashMap<Long, IndexBucket> buckets = bucketsByHeight.get(height);
            if (buckets == null) {
                buckets = new HashMap<>();
                bucketsByHeight.put(height, buckets);
            }

            long key = regionKey(Math.floorDiv(x, 8), Math.floorDiv(y, 8));
            IndexBucket bucket = buckets.get(key);
            if (bucket == null) {
                bucket = new IndexBucket(generation);
                buckets.put(key, bucket);
                storedBucketCount++;
                activeBucketCount++;
            } else if (bucket.generation != generation) {
                bucket.generation = generation;
                bucket.size = 0;
                activeBucketCount++;
            }
            bucket.add(index);
            pruneUnusedBuckets();
        }

        int copyNearbyIndices(int height, int x, int y, int[] destination) {
            return copyNearbyIndices(height, x, y, destination, destination.length);
        }

        int copyNearbyIndices(int height, int x, int y, int[] destination, int maxCount) {
            if (maxCount <= 0) {
                return 0;
            }
            HashMap<Long, IndexBucket> buckets = bucketsByHeight.get(height);
            if (buckets == null) {
                return 0;
            }

            int minRegionX = Math.floorDiv(x - 16, 8);
            int maxRegionX = Math.floorDiv(x + 15, 8);
            int minRegionY = Math.floorDiv(y - 16, 8);
            int maxRegionY = Math.floorDiv(y + 15, 8);
            int count = 0;
            for (int regionX = minRegionX; regionX <= maxRegionX; regionX++) {
                for (int regionY = minRegionY; regionY <= maxRegionY; regionY++) {
                    IndexBucket bucket = buckets.get(regionKey(regionX, regionY));
                    if (bucket == null || bucket.generation != generation) {
                        continue;
                    }
                    for (int i = 0; i < bucket.size; i++) {
                        if (count >= maxCount || count >= destination.length) {
                            return count;
                        }
                        destination[count++] = bucket.indices[i];
                    }
                }
            }
            return count;
        }

        int retainedBucketCount() {
            return storedBucketCount;
        }

        void pruneUnusedBuckets() {
            if (storedBucketCount <= activeBucketCount * 2 + 64) {
                return;
            }

            int retainedCount = 0;
            Iterator<Map.Entry<Integer, HashMap<Long, IndexBucket>>> heights =
                    bucketsByHeight.entrySet().iterator();
            while (heights.hasNext()) {
                HashMap<Long, IndexBucket> buckets = heights.next().getValue();
                Iterator<Map.Entry<Long, IndexBucket>> entries = buckets.entrySet().iterator();
                while (entries.hasNext()) {
                    if (entries.next().getValue().generation != generation) {
                        entries.remove();
                    } else {
                        retainedCount++;
                    }
                }
                if (buckets.isEmpty()) {
                    heights.remove();
                }
            }
            storedBucketCount = retainedCount;
        }

        private static long regionKey(int regionX, int regionY) {
            return ((long) regionX << 32) | (regionY & 0xFFFFFFFFL);
        }
    }

    private static final class IndexBucket {
        private int[] indices = new int[8];
        private int size;
        private int generation;

        private IndexBucket(int generation) {
            this.generation = generation;
        }

        private void add(int index) {
            if (size == indices.length) {
                indices = Arrays.copyOf(indices, indices.length * 2);
            }
            indices[size++] = index;
        }
    }

    static int collectActivePlayerIndices(Player[] players, int[] activeIndices) {
        int count = 0;
        for (int i = 1; i < players.length; i++) {
            Player player = players[i];
            if (player != null && player.isActive) {
                activeIndices[count++] = i;
            }
        }
        return count;
    }

    static int collectActiveNpcIndices(NPC[] npcs, int[] activeIndices) {
        int count = 0;
        for (int i = 0; i < npcs.length; i++) {
            if (npcs[i] != null) {
                activeIndices[count++] = i;
            }
        }
        return count;
    }

    private void processAllPlayers() {
        // snapshot active players
        activeCount = collectActivePlayerIndices(players, activeIdx);

        if (activeCount == 0) return;

        // rotate start for fairness
        rotateStart = (rotateStart + 1) % activeCount;

        for (int n = 0; n < activeCount; n++) {
            int i = activeIdx[(rotateStart + n) % activeCount];
            Player base = players[i];

            if (base == null || !base.isActive) continue;
            if (!(base instanceof client)) continue;

            client p = (client) base;

            try {
                p.actionAmount--;

                // 🔥 PRE
                p.preProcessing();

                int loops = 0;
                boolean packetFlood = true;

                while (loops < 50) {

                    if (!p.packetSending()) {
                        packetFlood = false;
                        break;
                    }

                    loops++;
                }

                if (packetFlood) {
                    System.out.println("[KILL] packet flood: " + p.playerName);
                    disconnectNow(i, p);
                    continue;
                }

                // 🔥 PROCESS WITH TIME GUARD
                long start = System.nanoTime();

                p.process();
                p.postProcessing();
                p.getNextPlayerMovement();

                long took = System.nanoTime() - start;
                //if (took > 5_000_000) { // 5ms
                 //   System.out.println("[SLOW PLAYER] " + p.playerName + " " + (took / 1_000_000.0) + "ms");
                //}

                // 🔥 Kick handling
                if (p.playerName != null && p.playerName.equalsIgnoreCase(kickNick)) {
                    if (!(p instanceof ServerBot)) {
                        p.kick();
                    }
                    kickNick = "";
                }

                // 🔥 Disconnect handling
                if (p.disconnected) {
                    disconnectNow(i, p);
                }

            } catch (Throwable t) {
                System.out.println("[CRASH] player=" + (p.playerName != null ? p.playerName : "unknown"));
                t.printStackTrace();
                disconnectNow(i, p); // 🔥 NEVER let one player freeze the loop
            }
        }
    }

    public void disconnectNow(int slot, Player p) {

        if (p == null || slot <= 0 || slot >= maxPlayers) {
            return;
        }

        synchronized (SLOT_LOCK) {

            // Only process the player if this slot still belongs to them.
            if (players[slot] != p) {
                return;
            }

            // Do NOT return just because disconnected is already true.
            // The client thread may have set this before we get here.

            if (p.isActive && !(p instanceof ServerBot)) {
                p.savefile = true;
            }
            p.disconnected = true;
            p.isActive = false;
            Region2.leaveRegion(p);

            // Remove from the player structures and release the slot.
            cleanupSlot(slot, p);

            // Queue exactly once because the player is no longer in players[].
            disconnectQueue.offer(p);
        }

        TrainInstanceManager.cleanupInactiveInstances();
        updatePlayerNames();
    }

    private void processDisconnectQueue() {
        Player p;

        while ((p = disconnectQueue.poll()) != null) {

            try {

                // Closing the channel also wakes a login task blocked on input.
                if (p instanceof client) {
                    client c = (client) p;

                    c.closeConnection();
                    c.cancelLogin();
                }

                // npc cleanup
                server.npcHandler.despawnMiniMe(p.playerId);
                for (int i = 0; i < NPCHandler.maxNPCs; i++) {
                    NPC npc = NPCHandler.npcs[i];

                    if (npc != null && npc.followPlayer == p.playerId) {
                        npc.IsDead = true;
                        npc.followPlayer = -1;
                    }
                }

                // async save
                if (p instanceof ServerBot) {
                    ServerBot bot = (ServerBot) p;
                    saveServerBot(bot.getBotNumber(), ServerBotPersistence.snapshot(bot));
                } else if (p.savefile) {

                    final Player savePlayer = p;

                    saveExec.submit(() -> {
                        try {
                            saveGame(savePlayer);
                            savechar(savePlayer);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    });
                }

            } catch (Throwable t) {
                t.printStackTrace();
            }

            try {
                removePlayer(p);
            } catch (Exception ignored) {
            }
        }
    }

    public void savecharAsync(Player plr) {
        if (plr == null) {
            return;
        }

        try {
            saveExec.execute(() -> {
                try {
                    synchronized (plr) {
                        savechar(plr);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
        } catch (RejectedExecutionException e) {
            System.out.println("Could not queue character save for " + plr.playerName + ".");
        }
    }

    private void postProcessAllPlayers() {
        for (int n = 0; n < activeCount; n++) {
            int i = activeIdx[n];
            Player p = players[i];
            if (p != null && p.isActive) {
                p.clearUpdateFlags();
            }
        }
    }

    private void handleServerUpdate() {
        if (updateRunning && !updateAnnounced) {
            updateAnnounced = true;
        }
        if (updateRunning && System.currentTimeMillis() - updateStartTime > (updateSeconds * 1000L)) {
            kickAllPlayers = true;
            server.ShutDown = true;
        }
    }

    public static void updateGlobalPlayerState() {

        PlayerHandler handler = server.playerHandler;

        if (handler == null) {
            return;
        }

        for (int i = 1; i < maxPlayers; i++) {

            Player p = players[i];

            if (p != null && (!p.isActive || p.disconnected)) {
                handler.disconnectNow(i, p);
            }
        }
    }
    public void updateNPC(Player plr, stream str) {
        plr.updateBlock.currentOffset = 0;

        str.createFrameVarSizeWord(65);
        str.initBitAccess();
        if (plr.npcListSize > 60) {
            plr.npcListSize = 59;
        }
        str.writeBits(8, plr.npcListSize);
        int size = plr.npcListSize;

        plr.npcListSize = 0;
        for (int i = 0; i < size; i++) {
            if (!plr.RebuildNPCList && plr.withinDistance(plr.npcList[i])) {
                plr.npcList[i].updateNPCMovement(str);
                plr.npcList[i].appendNPCUpdateBlock(plr.updateBlock);
                plr.npcList[plr.npcListSize++] = plr.npcList[i];
            } else {
                int id = plr.npcList[i].npcId;
                plr.npcInListBitmap[id >> 3] &= ~(1 << (id & 7));        // clear the flag
                str.writeBits(1, 1);
                str.writeBits(2, 3);        // tells client to remove this npc from list
            }
        }

        // iterate through active npcs to check whether there's new npcs to add
        NPC[] npcs = server.npcHandler.npcs;
        int nearbyNpcCount = npcSpatialIndex.copyNearbyIndices(
                plr.heightLevel, plr.absX, plr.absY, nearbyNpcIdx);
        for (int n = 0; n < nearbyNpcCount; n++) {
            NPC npc = npcs[nearbyNpcIdx[n]];
            if (npc != null) {
                int id = npc.npcId;
                if (!plr.RebuildNPCList && (plr.npcInListBitmap[id >> 3] & (1 << (id & 7))) != 0) {
                    // npc already in npcList
                } else if (!plr.withinDistance(npc)) {
                    // out of sight
                } else {
                    plr.addNewNPC(npc, str, plr.updateBlock);
                }
            }
        }

        plr.RebuildNPCList = false;

        if (plr.updateBlock.currentOffset > 0) {
            str.writeBits(14, 16383);    // magic EOF - needed only when npc updateblock follows
            str.finishBitAccess();

            // append update block
            str.writeBytes(plr.updateBlock.buffer, plr.updateBlock.currentOffset, 0);
        } else {
            str.finishBitAccess();
        }
        str.endFrameVarSizeWord();
    }

    // should actually be moved to client.java because it's very client specific
    public void updatePlayer(Player plr, stream str) {
        if (plr.outStream == null)
            return;
        plr.updateBlock.currentOffset = 0;
        Region2.updateRegionState(plr);
        if (Region2.hasPendingMapUpdate(plr)) {
            TrainInstanceManager.cleanupInactiveInstances();
        }
        if (plr.mapRegionDidChange || Region2.hasPendingMapUpdate(plr)) {
            Region.writeMapRegionPacket(plr, str);
            Region2.clearPendingMapUpdate(plr);
        }
        if (updateRunning && !updateAnnounced) {
            str.createFrame(114);
            str.writeWordBigEndian(updateSeconds * 50 / 30);
        }

        // update thisPlayer
        plr.updateThisPlayerMovement(str);        // handles walking/running and teleporting
        // do NOT send chat text back to thisPlayer!
        boolean saveChatTextUpdate = plr.chatTextUpdateRequired;
        plr.chatTextUpdateRequired = false;
        plr.appendPlayerUpdateBlock(plr.updateBlock);
        plr.chatTextUpdateRequired = saveChatTextUpdate;
        int size = Math.min(plr.playerListSize, Player.MAX_PLAYER_LIST);
        plr.playerListSize = size;
        str.writeBits(8, size);

        // update/remove players that are already in the playerList
        plr.playerListSize = 0;        // we're going to rebuild the list right away
        for (int i = 0; i < size; i++) {
            Player listedPlayer = plr.playerList[i];
            // this update packet does not support teleporting of other players directly
            // instead we're going to remove this player here and readd it right away below
            if (listedPlayer != null && plr.playerListSize < Player.MAX_VISIBLE_PLAYERS
                    && !plr.didTeleport && !listedPlayer.didTeleport
                    && plr.withinDistance(listedPlayer) && listedPlayer.isActive) {

                listedPlayer.updatePlayerMovement(str);
                listedPlayer.appendPlayerUpdateBlock(plr.updateBlock);
                plr.playerList[plr.playerListSize++] = listedPlayer;
            } else {
                if (listedPlayer != null && listedPlayer.playerId >= 0 && listedPlayer.playerId < maxPlayers) {
                    int id = listedPlayer.playerId;
                    plr.playerInListBitmap[id >> 3] &= ~(1 << (id & 7));        // clear the flag
                }
                str.writeBits(1, 1);
                str.writeBits(2, 3);        // tells client to remove this char from list
            }
        }
        for (int k = plr.playerListSize; k < plr.playerList.length; k++) {
            plr.playerList[k] = null;
        }
        // iterate through active players to check whether there's new players to add
        if (plr.playerListSize < Player.MAX_VISIBLE_PLAYERS) {
            int nearbyPlayerCount = playerSpatialIndex.copyNearbyIndices(
                    plr.heightLevel, plr.absX, plr.absY, nearbyPlayerIdx,
                    Player.MAX_VISIBLE_PLAYERS + 1);
            for (int n = 0; n < nearbyPlayerCount; n++) {
                int i = nearbyPlayerIdx[n];

                if (plr.playerListSize >= Player.MAX_VISIBLE_PLAYERS) {
                    break;
                }

                if (players[i] == null || !players[i].isActive || players[i] == plr) {
                    continue;
                }

                int id = players[i].playerId;

                // already in local list
                if (!plr.didTeleport &&
                        (plr.playerInListBitmap[id >> 3] & (1 << (id & 7))) != 0) {
                    continue;
                }

                // out of viewing distance
                if (!plr.withinDistance(players[i])) {
                    continue;
                }

                // add new player
                plr.addNewPlayer(players[i], str, plr.updateBlock);
            }
        }

        if (plr.updateBlock.currentOffset > 0) {
            str.writeBits(11, 2047);    // magic EOF - needed only when player updateblock follows
            str.finishBitAccess();

            // append update block
            str.writeBytes(plr.updateBlock.buffer, plr.updateBlock.currentOffset, 0);
        } else {
            str.finishBitAccess();
        }
        str.endFrameVarSizeWord();
    }

    private void removePlayer(Player plr) {
        if (plr.Privatechat != 2) { //PM System
            for (int i = 1; i < maxPlayers; i++) {
                if (players[i] == null || !players[i].isActive) continue;
                players[i].pmupdate(plr.playerId, 0);
            }
        }
        // anything can be done here like unlinking this player structure from any of the other existing structures
        plr.destruct();
    }

    public boolean savechar(Player plr) {
        BufferedWriter characterfile = null;
        if (plr instanceof client) {
            client target = (client) plr;
            try {
                target.getFarming().save();
            } catch (Exception e) {
                //logger.error("Error while saving {}", p, e);
                e.printStackTrace();
            }
            try {
                target.getBrewing().save();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        try {
            new File("./Data/characters").mkdirs();
            characterfile = new BufferedWriter(new FileWriter("./Data/characters/" + plr.playerName + ".txt"));
            /*ACCOUNT*/
            characterfile.write("[ACCOUNT]", 0, 9);
            characterfile.newLine();
            characterfile.write("character-username = ", 0, 21);
            characterfile.write(plr.playerName, 0, plr.playerName.length());
            characterfile.newLine();
            characterfile.write("character-password = ", 0, 21);
            characterfile.write(plr.playerPass, 0, plr.playerPass.length());
            characterfile.newLine();
            characterfile.newLine();
            /*CHARACTER*/
            characterfile.write("[CHARACTER]", 0, 11);
            characterfile.newLine();
            characterfile.write("character-height = ", 0, 19);
            characterfile.write(Integer.toString(plr.heightLevel), 0, Integer.toString(plr.heightLevel).length());
            characterfile.newLine();
            characterfile.write("character-posx = ", 0, 17);
            characterfile.write(Integer.toString(plr.absX), 0, Integer.toString(plr.absX).length());
            characterfile.newLine();
            characterfile.write("character-posy = ", 0, 17);
            characterfile.write(Integer.toString(plr.absY), 0, Integer.toString(plr.absY).length());
            characterfile.newLine();
            characterfile.write("character-rights = ", 0, 19);
            characterfile.write(Integer.toString(plr.getRights().getValue()), 0, Integer.toString(plr.getRights().getValue()).length());
            characterfile.newLine();
            characterfile.write("character-starter = ", 0, 20);
            characterfile.write(Integer.toString(plr.starter), 0, Integer.toString(plr.starter).length());
            characterfile.newLine();
            characterfile.write("character-ismember = ", 0, 21);
            characterfile.write(Integer.toString(plr.playerIsMember), 0, Integer.toString(plr.playerIsMember).length());
            characterfile.newLine();
            characterfile.write("character-isPlatiumMember = ", 0, 28);
            characterfile.write(Integer.toString(plr.playerIsPlatiumMember), 0, Integer.toString(plr.playerIsPlatiumMember).length());
            characterfile.newLine();
            characterfile.write("lastPlatCoinMonth = ");
            characterfile.write(plr.lastPlatCoinMonth, 0, plr.lastPlatCoinMonth.length());
            characterfile.newLine();
            characterfile.write("dailyNpcSpawns = ");
            characterfile.write(Integer.toString(plr.dailyNpcSpawns), 0, Integer.toString(plr.dailyNpcSpawns).length());
            characterfile.newLine();
            characterfile.write("lastNpcSpawnDate = ");
            characterfile.write(plr.lastNpcSpawnDate, 0, plr.lastNpcSpawnDate.length());
            characterfile.newLine();
            characterfile.write("playerintutoral = ");
            characterfile.write(Boolean.toString(plr.playerintutoral));
            characterfile.newLine();
            characterfile.write("scaleX = ");
            characterfile.write(Integer.toString(plr.scaleX), 0, Integer.toString(plr.scaleX).length());
            characterfile.newLine();
            characterfile.write("scaleY = ");
            characterfile.write(Integer.toString(plr.scaleY), 0, Integer.toString(plr.scaleY).length());
            characterfile.newLine();
            characterfile.write("scaleZ = ");
            characterfile.write(Integer.toString(plr.scaleZ), 0, Integer.toString(plr.scaleZ).length());
            characterfile.newLine();
            characterfile.write("desertTreasure = ");
            characterfile.write(Integer.toString(plr.desertTreasure), 0, Integer.toString(plr.desertTreasure).length());
            characterfile.newLine();
            characterfile.write("pcPoints = ");
            characterfile.write(Integer.toString(plr.pcPoints), 0, Integer.toString(plr.pcPoints).length());
            characterfile.newLine();
            characterfile.write("expRate = ");
            characterfile.write(Integer.toString(plr.expRate), 0, Integer.toString(plr.expRate).length());
            characterfile.newLine();
            characterfile.write("CombatexpRate = ");
            characterfile.write(Integer.toString(plr.CombatexpRate), 0, Integer.toString(plr.CombatexpRate).length());
            characterfile.newLine();
            characterfile.write("dailymbox = ");
            characterfile.write(Integer.toString(plr.dailymbox), 0, Integer.toString(plr.dailymbox).length());
            characterfile.newLine();
            characterfile.write("isPker = ", 0 , 9);
            characterfile.write(Boolean.toString(plr.isPker), 0, Boolean.toString(plr.isPker).length());
            characterfile.newLine();
            characterfile.write("Menutoggle = ");
            characterfile.write(Boolean.toString(plr.Menutoggle), 0, Boolean.toString(plr.Menutoggle).length());
            characterfile.newLine();
            characterfile.write("isRunning = ");
            characterfile.write(Boolean.toString(plr.isRunningToggled()), 0, Boolean.toString(plr.isRunningToggled()).length());
            characterfile.newLine();
            characterfile.write("musicVolume = ");
            characterfile.write(Integer.toString(plr.musicVolume), 0, Integer.toString(plr.musicVolume).length());
            characterfile.newLine();
            characterfile.write("soundVolume = ");
            characterfile.write(Integer.toString(plr.soundVolume), 0, Integer.toString(plr.soundVolume).length());
            characterfile.newLine();
            characterfile.write("mousebuttons = ");
            characterfile.write(Integer.toString(plr.mousebuttons), 0, Integer.toString(plr.mousebuttons).length());
            characterfile.newLine();
            characterfile.write("splitchat = ");
            characterfile.write(Integer.toString(plr.splitchat), 0, Integer.toString(plr.splitchat).length());
            characterfile.newLine();
            characterfile.write("brightness = ");
            characterfile.write(Integer.toString(plr.brightness), 0, Integer.toString(plr.brightness).length());
            characterfile.newLine();
            characterfile.write("acceptaid = ");
            characterfile.write(Integer.toString(plr.acceptaid), 0, Integer.toString(plr.acceptaid).length());
            characterfile.newLine();
            client c = (client) plr;
            characterfile.write("bronze_bar_Amount = " + c.getBlastFurnace().bronze_bar_Amount);
            characterfile.newLine();
            characterfile.write("iron_bar_Amount = " + c.getBlastFurnace().iron_bar_Amount);
            characterfile.newLine();
            characterfile.write("steel_bar_Amount = " + c.getBlastFurnace().steel_bar_Amount);
            characterfile.newLine();
            characterfile.write("mithril_bar_Amount = " + c.getBlastFurnace().mithril_bar_Amount);
            characterfile.newLine();
            characterfile.write("adamaninte_bar_Amount = " + c.getBlastFurnace().adamaninte_bar_Amount);
            characterfile.newLine();
            characterfile.write("runite_bar_Amount = " + c.getBlastFurnace().runite_bar_Amount);
            characterfile.newLine();
            characterfile.write("gold_bar_Amount = " + c.getBlastFurnace().gold_bar_Amount);
            characterfile.newLine();
            characterfile.write("sliver_bar_Amount = " + c.getBlastFurnace().sliver_bar_Amount);
            characterfile.newLine();
            characterfile.write("coal_Amount = " + c.getBlastFurnace().coal_Amount);
            characterfile.newLine();
            characterfile.write("copper_ore_Amount = " + c.getBlastFurnace().copper_ore_Amount);
            characterfile.newLine();
            characterfile.write("tin_ore_Amount = " + c.getBlastFurnace().tin_ore_Amount);
            characterfile.newLine();
            characterfile.write("iron_ore_Amount = " + c.getBlastFurnace().iron_ore_Amount);
            characterfile.newLine();
            characterfile.write("mithril_ore_Amount = " + c.getBlastFurnace().mithril_ore_Amount);
            characterfile.newLine();
            characterfile.write("adamite_ore_Amount = " + c.getBlastFurnace().adamite_ore_Amount);
            characterfile.newLine();
            characterfile.write("runite_ore_Amount = " + c.getBlastFurnace().runite_ore_Amount);
            characterfile.newLine();
            characterfile.write("sliver_ore_Amount = " + c.getBlastFurnace().sliver_ore_Amount);
            characterfile.newLine();
            characterfile.write("gold_ore_Amount = " + c.getBlastFurnace().gold_ore_Amount);
            characterfile.newLine();
            characterfile.write("isHeated = ");
            characterfile.write(Boolean.toString(c.getBlastFurnace().isHeated));
            characterfile.newLine();
            characterfile.write("isCooled = ");
            characterfile.write(Boolean.toString(c.getBlastFurnace().isCooled));
            characterfile.newLine();
            characterfile.write("cofferCoinAmount = "+c.getBlastFurnace().cofferCoinAmount);
            characterfile.newLine();
            characterfile.write("character-messages = ", 0, 21);
            characterfile.write(Integer.toString(plr.playerMessages), 0, Integer.toString(plr.playerMessages).length());
            characterfile.newLine();
            characterfile.write("character-lastconnection = ", 0, 27);
            characterfile.write(plr.playerLastConnect, 0, plr.playerLastConnect.length());
            characterfile.newLine();
            characterfile.write("character-lastlogin = ", 0, 22);
            characterfile.write(Integer.toString(plr.playerLastLogin), 0, Integer.toString(plr.playerLastLogin).length());
            characterfile.newLine();
            characterfile.write("character-energy = ", 0, 19);
            characterfile.write(Integer.toString(plr.playerEnergy), 0, Integer.toString(plr.playerEnergy).length());
            characterfile.newLine();
            characterfile.write("character-gametime = ", 0, 21);
            characterfile.write(Integer.toString(plr.playerGameTime), 0, Integer.toString(plr.playerGameTime).length());
            characterfile.newLine();
            characterfile.write("character-gamecount = ", 0, 22);
            characterfile.write(Integer.toString(plr.playerGameCount), 0, Integer.toString(plr.playerGameCount).length());
            characterfile.newLine();
            characterfile.write("miniMeEquipment = " + plr.serializeMiniMeEquipment());
            characterfile.newLine();
            characterfile.newLine();
            /*EQUIPMENT*/
            characterfile.write("[EQUIPMENT]", 0, 11);
            characterfile.newLine();
            for (int i = 0; i < plr.playerEquipment.length; i++) {
                characterfile.write("character-equip = ", 0, 18);
                characterfile.write(Integer.toString(i), 0, Integer.toString(i).length());
                characterfile.write("	", 0, 1);
                characterfile.write(Integer.toString(plr.playerEquipment[i]), 0, Integer.toString(plr.playerEquipment[i]).length());
                characterfile.write("	", 0, 1);
                characterfile.write(Long.toString(plr.playerEquipmentN[i]), 0, Long.toString(plr.playerEquipmentN[i]).length());
                characterfile.write("	", 0, 1);
                characterfile.newLine();
            }
            characterfile.newLine();
            /*LOOK*/
            characterfile.write("[LOOK]", 0, 6);
            characterfile.newLine();
            for (int i = 0; i < plr.playerLook.length; i++) {
                characterfile.write("character-look = ", 0, 17);
                characterfile.write(Integer.toString(i), 0, Integer.toString(i).length());
                characterfile.write("	", 0, 1);
                characterfile.write(Integer.toString(plr.playerLook[i]), 0, Integer.toString(plr.playerLook[i]).length());
                characterfile.newLine();
            }
            characterfile.newLine();
            /*SKILLS*/
            characterfile.write("[SKILLS]", 0, 8);
            characterfile.newLine();
            for (int i = 0; i < plr.playerLevel.length; i++) {
                characterfile.write("character-skill = ", 0, 18);
                characterfile.write(Integer.toString(i), 0, Integer.toString(i).length());
                characterfile.write("	", 0, 1);
                characterfile.write(Integer.toString(plr.playerLevel[i]), 0, Integer.toString(plr.playerLevel[i]).length());
                characterfile.write("	", 0, 1);
                characterfile.write(Integer.toString(plr.playerXP[i]), 0, Integer.toString(plr.playerXP[i]).length());
                characterfile.newLine();
            }
            characterfile.newLine();
            /*ITEMS*/
            characterfile.write("[ITEMS]", 0, 7);
            characterfile.newLine();
            for (int i = 0; i < plr.playerItems.length; i++) {
                if (plr.playerItems[i] > 0) {
                    characterfile.write("character-item = ", 0, 17);
                    characterfile.write(Integer.toString(i), 0, Integer.toString(i).length());
                    characterfile.write("	", 0, 1);
                    characterfile.write(Integer.toString(plr.playerItems[i]), 0, Integer.toString(plr.playerItems[i]).length());
                    characterfile.write("	", 0, 1);
                    characterfile.write(Long.toString(plr.playerItemsN[i]), 0, Long.toString(plr.playerItemsN[i]).length());
                    characterfile.newLine();
                }
            }
            characterfile.newLine();
            if (plr instanceof client) {
                ((client) plr).getSaplingSystem().writeSaveData(characterfile);
            }
            /*BANK*/
            characterfile.write("[BANK]", 0, 6);
            characterfile.newLine();
            for (int i = 0; i < plr.bankItems.length; i++) {
                if (plr.bankItems[i] > 0) {
                    characterfile.write("character-bank = ", 0, 17);
                    characterfile.write(Integer.toString(i), 0, Integer.toString(i).length());
                    characterfile.write("	", 0, 1);
                    characterfile.write(Integer.toString(plr.bankItems[i]), 0, Integer.toString(plr.bankItems[i]).length());
                    characterfile.write("	", 0, 1);
                    characterfile.write(Long.toString(plr.bankItemsN[i]), 0, Long.toString(plr.bankItemsN[i]).length());
                    characterfile.newLine();
                }
            }
            characterfile.newLine();
            /*FRIENDS*/
            characterfile.write("[FRIENDS]", 0, 9);
            characterfile.newLine();
            for (int i = 0; i < plr.friends.length; i++) {
                if (plr.friends[i] > 0) {
                    characterfile.write("character-friend = ", 0, 19);
                    characterfile.write(Integer.toString(i), 0, Integer.toString(i).length());
                    characterfile.write("	", 0, 1);
                    characterfile.write(Long.toString(plr.friends[i]), 0, Long.toString(plr.friends[i]).length());
                    characterfile.newLine();
                }
            }
            characterfile.newLine();
            /*IGNORES*/
            characterfile.write("[IGNORES]", 0, 9);
            characterfile.newLine();
            for (int i = 0; i < plr.ignores.length; i++) {
                if (plr.ignores[i] > 0) {
                    characterfile.write("character-ignore = ", 0, 19);
                    characterfile.write(Integer.toString(i), 0, Integer.toString(i).length());
                    characterfile.write("	", 0, 1);
                    characterfile.write(Long.toString(plr.ignores[i]), 0, Long.toString(plr.ignores[i]).length());
                    characterfile.newLine();
                }
            }
            characterfile.newLine();
            /*EOF*/
            characterfile.write("[EOF]", 0, 5);
            characterfile.newLine();
            characterfile.newLine();
            characterfile.close();
        } catch (IOException ioexception) {
            misc.println(plr.playerName + ": error writing file.");
            return false;
        }
        return true;
    }

    public boolean saveGame(Player plr) {
        PlayerAutoSave tempSave = new PlayerAutoSave(plr);
        try {
            new File("./Data/savedgames").mkdirs();
            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("./Data/savedgames/" + tempSave.playerName + ".dat"));
            out.writeObject(tempSave);
            out.close();
        } catch (Exception e) {
            return false;
        }
        return true;
    }

    public void println_debug(String str, int ID, String Name) {
        System.out.println("[client-" + ID + "-" + Name + "]: " + str);
    }
}
