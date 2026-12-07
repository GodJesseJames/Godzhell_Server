import java.io.OutputStream;
import java.util.List;
import java.util.Locale;
import java.util.Random;

public final class ServerBot extends client {
    public static final int COUNT = 260;
    private static final int ROAM_RADIUS = 1060;
    private static final int NPC_SEARCH_RADIUS = 10;
    private static final long MIN_MOVE_INTERVAL_NANOS = 5000000000L;
    private static final long MOVE_INTERVAL_VARIANCE_NANOS = 5000000000L;
    private static final long SAVE_INTERVAL_NANOS = 60000000000L;
    static final int BANK_X = 3095;
    static final int BANK_Y = 3495;
    private static final String[] TRAVEL_COMMANDS = {
            "home", "train", "skillz", "shops", "edge", "train2", "thieve", "agility", "hang", "bank", "cather"
    };
    private static final String[] FIRST_NAMES = {
            "Alex", "Jamie", "Taylor", "Jordan", "Morgan", "Riley", "Casey", "Robin", "Avery", "Logan",
            "Ethan", "Emily", "Grace", "Alice", "Chloe", "Sofia", "Lucas", "Noah", "Liam", "Ella",
            "Maya", "Leah", "Sara", "Kate", "Jake", "Adam", "Ryan", "Evan"
    };
    private static final String[] LAST_NAMES = {
            "Mason", "Clark", "Reed", "King", "Wells", "Scott", "Green", "Stone", "Brooks", "Price",
            "Baker", "Morris", "Carter", "Foster", "Davis", "Brown", "Turner", "Parker", "Cooper", "Bell",
            "Adams", "Moore", "Young", "Ward", "Hill", "Lewis", "Gray", "Cook"
    };
    private static final OutputStream DISCARD_OUTPUT = new OutputStream() {
        @Override
        public void write(int value) {
        }

        @Override
        public void write(byte[] bytes, int offset, int length) {
        }
    };

    private final Random random;
    private final int botNumber;
    private int roamCenterX = Configuration.START_LOCATION_X;
    private int roamCenterY = Configuration.START_LOCATION_Y;
    private int targetNpcIndex = -1;
    private long nextMoveAtNanos;
    private long nextCommandAtNanos;
    private long nextSaveAtNanos;
    private int lootCountSinceBank;
    private boolean bankingRequested;

    ServerBot(int playerId, int botNumber, int spawnX, int spawnY) {
        this(playerId, botNumber, spawnX, spawnY,
                randomPersonName(new Random(System.nanoTime() ^ (playerId * 0x9E3779B9L))), null);
    }

    ServerBot(int playerId, int botNumber, int spawnX, int spawnY,
              String displayName, PlayerAutoSave savedState) {
        super(null, playerId);
        this.botNumber = botNumber;
        playerName = displayName;
        out = DISCARD_OUTPUT;
        outStream.setPacketEncryption(new Cryption(new int[4]));
        savefile = false;
        isActive = true;
        disconnected = false;
        initialized = true;
        Privatechat = 2;
        runningToggled = false;
        DirectionCount = 2;

        absX = spawnX;
        absY = spawnY;
        heightLevel = 0;
        setBotCombatLevel(playerAttack, 30);
        setBotCombatLevel(playerStrength, 30);
        setBotCombatLevel(playerDefence, 30);
        setBotCombatLevel(playerHitpoints, 50);
        restoreSavedState(savedState, spawnX, spawnY);
        mapRegionX = (absX >> 3) - 6;
        mapRegionY = (absY >> 3) - 6;
        currentX = absX - mapRegionX * 8;
        currentY = absY - mapRegionY * 8;
        teleportToX = teleportToY = -1;
        lastX = absX;
        lastY = absY;
        frontX = absX;
        frontY = absY + 1;
        maxHealth = Math.max(1, playerLevel[playerHitpoints]);
        currentHealth = Math.max(0, Math.min(currentHealth, maxHealth));
        NewHP = currentHealth;
        combatLevel = calculateCombatLevel();
        resetWalkingQueue();
        setWalkingDestination(new Position(absX, absY, heightLevel));

        random = new Random(System.nanoTime() ^ (playerId * 0x9E3779B9L));
        long now = System.nanoTime();
        nextMoveAtNanos = now + random.nextInt(5000) * 1000000L;
        nextCommandAtNanos = now + random.nextInt(12000) * 1000000L;
        nextSaveAtNanos = now + SAVE_INTERVAL_NANOS
                + random.nextInt(30000) * 1000000L;
    }

    static String randomPersonName(Random random) {
        for (int attempt = 0; attempt < 100; attempt++) {
            String firstName = FIRST_NAMES[random.nextInt(FIRST_NAMES.length)];
            String lastName = LAST_NAMES[random.nextInt(LAST_NAMES.length)];
            String name = firstName + lastName;
            if (name.length() <= 12) {
                return name;
            }
        }
        return "AlexMason";
    }

    private void restoreSavedState(PlayerAutoSave savedState, int spawnX, int spawnY) {
        if (savedState == null) {
            absX = spawnX;
            absY = spawnY;
            maxHealth = playerLevel[playerHitpoints];
            currentHealth = maxHealth;
            return;
        }

        copy(savedState.playerItem, playerItems);
        copy(savedState.playerItemN, playerItemsN);
        copy(savedState.playerEquipment, playerEquipment);
        copy(savedState.playerEquipmentN, playerEquipmentN);
        copy(savedState.bankItems, bankItems);
        copy(savedState.bankItemsN, bankItemsN);
        copy(savedState.playerXP, playerXP);
        copy(savedState.playerLevel, playerLevel);

        if (savedState.playerPosX >= 0 && savedState.playerPosX <= 16383
                && savedState.playerPosY >= 0 && savedState.playerPosY <= 16383) {
            absX = savedState.playerPosX;
            absY = savedState.playerPosY;
        } else {
            absX = spawnX;
            absY = spawnY;
        }
        heightLevel = savedState.playerHeight >= 0 && savedState.playerHeight <= 3
                ? savedState.playerHeight : 0;

        for (int skill = 0; skill < playerLevel.length && skill < playerXP.length; skill++) {
            if (playerXP[skill] > 0) {
                playerLevel[skill] = getLevelForXP(playerXP[skill]);
            } else if (playerLevel[skill] <= 0) {
                playerLevel[skill] = 1;
            }
        }
        maxHealth = Math.max(1, playerLevel[playerHitpoints]);
        currentHealth = Math.max(0, Math.min(savedState.currentHealth, maxHealth));
    }

    private static void copy(int[] source, int[] destination) {
        if (source != null) {
            System.arraycopy(source, 0, destination, 0, Math.min(source.length, destination.length));
        }
    }

    private static void copy(long[] source, long[] destination) {
        if (source != null) {
            System.arraycopy(source, 0, destination, 0, Math.min(source.length, destination.length));
        }
    }

    @Override
    public void initialize() {
    }

    @Override
    public void updateVisiblePlayers() {
    }

    @Override
    public void update() {
    }

    @Override
    public boolean packetSending() {
        return false;
    }

    @Override
    public void process() {
        if (!isActive || disconnected) {
            return;
        }

        try {
            tickCombatTimers();
            long now = System.nanoTime();

            if (now - nextSaveAtNanos >= 0L) {
                saveProgress();
                nextSaveAtNanos = now + SAVE_INTERVAL_NANOS
                        + random.nextInt(30000) * 1000000L;
            }

            if (teleportToX != -1 && teleportToY != -1) {
                roamCenterX = teleportToX;
                roamCenterY = teleportToY;
                clearNpcTarget();
                return;
            }

            if (!bankingRequested && shouldBank()) {
                requestBankTrip();
            }
            if (bankingRequested) {
                processBankTrip();
                return;
            }

            if (now - nextCommandAtNanos >= 0L) {
                clearNpcTarget();
                executeCommand(TRAVEL_COMMANDS[random.nextInt(TRAVEL_COMMANDS.length)]);
                nextCommandAtNanos = now + 30000000000L + random.nextInt(30000) * 1000000L;
                return;
            }

            if (IsAttackingNPC) {
                NPC target = getNpc(targetNpcIndex);
                if (!canAttackNpc(target, playerId, heightLevel)) {
                    clearNpcTarget();
                    return;
                }
                pursueOrAttack(target);
                return;
            }

            if (now - nextMoveAtNanos < 0L || wQueueReadPtr != wQueueWritePtr) {
                return;
            }

            GroundItem loot = findNearestOwnedDrop();
            if (loot != null) {
                if (loot.x == absX && loot.y == absY) {
                    pickUpOwnedItem(loot);
                } else {
                    playerWalk(loot.x, loot.y);
                    setWalkingDestination(new Position(loot.x, loot.y, heightLevel));
                }
                nextMoveAtNanos = now + MIN_MOVE_INTERVAL_NANOS;
                return;
            }

            NPC target = findNearestAttackableNpc(absX, absY, heightLevel, playerId,
                    server.npcHandler == null ? null : server.npcHandler.npcs);
            if (target != null) {
                targetNpcIndex = target.npcId;
                attacknpc = targetNpcIndex;
                IsAttackingNPC = true;
                target.StartKilling = playerId;
                target.RandomWalk = false;
                target.IsUnderAttack = true;
                pursueOrAttack(target);
            } else {
                int[] destination = chooseRoamTarget(random, roamCenterX, roamCenterY);
                playerWalk(destination[0], destination[1]);
                setWalkingDestination(new Position(destination[0], destination[1], heightLevel));
                nextMoveAtNanos = now + MIN_MOVE_INTERVAL_NANOS
                        + random.nextInt((int) (MOVE_INTERVAL_VARIANCE_NANOS / 1000000L)) * 1000000L;
            }
        } finally {
            discardBufferedOutput();
        }
    }

    public boolean executeCommand(String input) {
        if (input == null) {
            return false;
        }

        String command = input.trim().toLowerCase(Locale.ROOT);
        while (command.startsWith("::")) {
            command = command.substring(2).trim();
        }
        if (command.equals("bank")) {
            requestBankTrip();
            return true;
        }
        if (command.equals("skills")) {
            command = "skillz";
        }
        if (!isTravelCommand(command)) {
            return false;
        }

        customCommand(command);
        if (teleportToX != -1 && teleportToY != -1) {
            roamCenterX = teleportToX;
            roamCenterY = teleportToY;
            clearNpcTarget();
        }
        return true;
    }

    GroundItem findNearestOwnedDrop() {
        GroundItem nearest = null;
        int nearestDistance = NPC_SEARCH_RADIUS + 1;
        synchronized (ItemHandler.class) {
            int currentRegionX = absX >> 6;
            int currentRegionY = absY >> 6;
            for (int regionX = currentRegionX - 1; regionX <= currentRegionX + 1; regionX++) {
                for (int regionY = currentRegionY - 1; regionY <= currentRegionY + 1; regionY++) {
                    if (regionX < 0 || regionX > 255 || regionY < 0 || regionY > 255) {
                        continue;
                    }
                    List<GroundItem> items = ItemHandler.regionItems.get((regionX << 8) + regionY);
                    if (items == null) {
                        continue;
                    }
                    for (GroundItem item : items) {
                        if (!isOwnedDrop(item)) {
                            continue;
                        }
                        int distance = Math.max(Math.abs(item.x - absX), Math.abs(item.y - absY));
                        if (distance <= NPC_SEARCH_RADIUS && distance < nearestDistance) {
                            nearest = item;
                            nearestDistance = distance;
                        }
                    }
                }
            }
        }
        return nearest;
    }

    private boolean isOwnedDrop(GroundItem item) {
        return item != null && item.amount > 0 && item.ownerIndex == playerId
                && item.height == heightLevel && item.id >= 0 && item.id < Item.itemStackable.length;
    }

    boolean pickUpOwnedItem(GroundItem item) {
        if (item == null || item.x != absX || item.y != absY || !isOwnedDrop(item)) {
            return false;
        }

        synchronized (ItemHandler.class) {
            GroundItem current = ItemHandler.getItem(item.id, item.x, item.y, item.height);
            if (current != item || !isOwnedDrop(current)) {
                return false;
            }
            long amountBefore = current.amount;
            apickupid = current.id;
            apickupx = current.x;
            apickupy = current.y;
            scanPickup();
            boolean pickedUp = current.amount < amountBefore;
            if (pickedUp) {
                lootCountSinceBank++;
            }
            return pickedUp;
        }
    }

    private boolean shouldBank() {
        return lootCountSinceBank >= 5 || (lootCountSinceBank > 0 && freeInventorySlots() <= 4);
    }

    private void requestBankTrip() {
        bankingRequested = true;
        clearNpcTarget();
        teleportToX = BANK_X;
        teleportToY = BANK_Y;
    }

    private void processBankTrip() {
        int distance = Math.max(Math.abs(BANK_X - absX), Math.abs(BANK_Y - absY));
        if (distance > 2) {
            if (wQueueReadPtr == wQueueWritePtr) {
                playerWalk(BANK_X, BANK_Y);
                setWalkingDestination(new Position(BANK_X, BANK_Y, heightLevel));
            }
            return;
        }

        depositInventoryAtBank();
        bankingRequested = false;
        lootCountSinceBank = 0;
        IsBanking = false;
        saveProgress();
    }

    boolean depositInventoryAtBank() {
        if (Math.max(Math.abs(BANK_X - absX), Math.abs(BANK_Y - absY)) > 2) {
            return false;
        }

        openUpBank();
        boolean deposited = false;
        for (int slot = 0; slot < playerItems.length; slot++) {
            if (playerItems[slot] > 0 && playerItemsN[slot] > 0) {
                int itemId = playerItems[slot] - 1;
                if (itemId >= 0 && itemId < Item.itemStackable.length) {
                    deposited |= bankItem(itemId, slot, playerItemsN[slot]);
                }
            }
        }
        IsBanking = false;
        return deposited;
    }

    private void saveProgress() {
        PlayerAutoSave snapshot = ServerBotPersistence.snapshot(this);
        if (handler != null) {
            handler.saveServerBot(botNumber, snapshot);
        } else {
            ServerBotPersistence.save(botNumber, snapshot);
        }
    }

    int getBotNumber() {
        return botNumber;
    }

    @Override
    public void sendMessage(String message) {
    }

    static NPC findNearestAttackableNpc(int x, int y, int plane, int playerId, NPC[] npcs) {
        if (npcs == null) {
            return null;
        }

        NPC nearest = null;
        int nearestDistance = NPC_SEARCH_RADIUS + 1;
        for (NPC npc : npcs) {
            if (npc == null) {
                continue;
            }

            int distance = Math.max(Math.abs(npc.absX - x), Math.abs(npc.absY - y));
            if (distance <= NPC_SEARCH_RADIUS && distance < nearestDistance
                    && canAttackNpc(npc, playerId, plane)
                    && (!npc.IsUnderAttack || npc.StartKilling == playerId)) {
                nearest = npc;
                nearestDistance = distance;
            }
        }
        return nearest;
    }

    private static boolean canAttackNpc(NPC npc, int playerId, int plane) {
        if (npc == null || !npc.attackable || npc.IsDead || npc.HP <= 0 || npc.HP >= 10000
                || npc.heightLevel != plane || npc.attacknpc > 0
                || (npc.followPlayer > 0 && npc.followPlayer != playerId)) {
            return false;
        }

        return NPCCacheDefinition.getCombatLevelForID(npc.npcType) > 0;
    }

    private static boolean isTravelCommand(String command) {
        for (String travelCommand : TRAVEL_COMMANDS) {
            if (travelCommand.equals(command)) {
                return true;
            }
        }
        return false;
    }

    private NPC getNpc(int index) {
        if (server.npcHandler == null || index < 0 || index >= server.npcHandler.npcs.length) {
            return null;
        }
        return server.npcHandler.npcs[index];
    }

    private void pursueOrAttack(NPC target) {
        int distance = Math.max(Math.abs(target.absX - absX), Math.abs(target.absY - absY));
        if (distance <= 1) {
            faceNPC(targetNpcIndex);
            AttackNPC();
        } else if (wQueueReadPtr == wQueueWritePtr) {
            playerWalk(target.absX, target.absY);
            setWalkingDestination(new Position(target.absX, target.absY, heightLevel));
        }
    }

    private void clearNpcTarget() {
        NPC target = getNpc(targetNpcIndex);
        if (target != null && target.StartKilling == playerId) {
            target.StartKilling = 0;
            target.IsUnderAttack = false;
            target.RandomWalk = true;
        }
        if (IsAttackingNPC || attacknpc >= 0) {
            ResetAttackNPC2();
        }
        targetNpcIndex = -1;
    }

    private void tickCombatTimers() {
        if (LoopAttDelay > 0) {
            LoopAttDelay--;
        }
        if (PkingDelay > 0) {
            PkingDelay--;
        }
        if (actionTimer > 0) {
            actionTimer--;
        }
    }

    private void discardBufferedOutput() {
        if (outStream != null) {
            outStream.currentOffset = 0;
        }
    }

    private void setBotCombatLevel(int skill, int level) {
        playerLevel[skill] = level;
        playerXP[skill] = experienceForLevel(level);
    }

    private static int experienceForLevel(int level) {
        int points = 0;
        for (int currentLevel = 1; currentLevel < level; currentLevel++) {
            points += (int) Math.floor(currentLevel + 300.0 * Math.pow(2.0, currentLevel / 7.0));
        }
        return points / 4;
    }

    static int[] chooseRoamTarget(Random random, int centerX, int centerY) {
        if (centerX - ROAM_RADIUS < 0 || centerX + ROAM_RADIUS > 16383
                || centerY - ROAM_RADIUS < 0 || centerY + ROAM_RADIUS > 16383) {
            throw new IllegalArgumentException("The bot roam area must remain within world coordinates 0-16383");
        }

        int offsetX;
        int offsetY;
        do {
            offsetX = random.nextInt(ROAM_RADIUS * 2 + 1) - ROAM_RADIUS;
            offsetY = random.nextInt(ROAM_RADIUS * 2 + 1) - ROAM_RADIUS;
        } while (offsetX * offsetX + offsetY * offsetY > ROAM_RADIUS * ROAM_RADIUS
                || (offsetX == 0 && offsetY == 0));

        return new int[] {centerX + offsetX, centerY + offsetY};
    }
}