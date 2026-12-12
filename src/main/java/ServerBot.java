import java.io.OutputStream;
import java.util.List;
import java.util.Locale;
import java.util.Random;

public final class ServerBot extends client {
    public static final int COUNT = 1991;
    private static final int ROAM_RADIUS = 40;
    private static final int NPC_SEARCH_RADIUS = 10;
    private static final int PVP_SEARCH_RADIUS = 1;
    private static final int MAX_CURRENT_HEALTH = 99;
    private static final int DEFAULT_COMBAT_XP_RATE = 950;
    private static final long PVP_TARGET_SCAN_INTERVAL_NANOS = 5000000000L;
    private static final long MIN_MOVE_INTERVAL_NANOS = 5000000000L;
    private static final long MOVE_INTERVAL_VARIANCE_NANOS = 5000000000L;
    private static final long SAVE_INTERVAL_NANOS = 60000000000L;
    static final int BANK_X = 3095;
    static final int BANK_Y = 3495;
    private static final String[] TRAVEL_COMMANDS = {
            "home", "train", "skillz", "shops", "edge", "train2", "thieve", "agility", "hang", "bank", "cather", "kqueen", "barrows", "wc", "slayer"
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
    private int roamTargetX = -1;
    private int roamTargetY = -1;
    private int targetNpcIndex = -1;
    private int pendingNpcIndex = -1;
    private int pendingNpcOption;
    private int pendingObjectId = -1;
    private int pendingObjectX;
    private int pendingObjectY;
    private int pendingObjectOption;
    private long nextMoveAtNanos;
    private long nextCommandAtNanos;
    private long nextSaveAtNanos;
    private long nextPvpScanAtNanos;
    private int lootCountSinceBank;
    private boolean bankingRequested;
    private boolean botHitApplied;
    private boolean equipmentBonusesLoaded;

    ServerBot(int playerId, int botNumber, int spawnX, int spawnY) {
        this(playerId, botNumber, spawnX, spawnY,
                randomPersonName(new Random(System.nanoTime() ^ (playerId * 0x9E3779B9L))), null);
    }

    ServerBot(int playerId, int botNumber, int spawnX, int spawnY,
              String displayName, PlayerAutoSave savedState) {
        super(null, playerId);
        this.botNumber = botNumber;
        playerName = displayName;
        CombatexpRate = DEFAULT_COMBAT_XP_RATE;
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
        restoreSavedState(savedState, spawnX, spawnY);
        isPker = true;
        refreshEquipmentBonusesIfAvailable();
        ensureBotFishingNet();
        mapRegionX = (absX >> 3) - 6;
        mapRegionY = (absY >> 3) - 6;
        currentX = absX - mapRegionX * 8;
        currentY = absY - mapRegionY * 8;
        teleportToX = teleportToY = -1;
        lastX = absX;
        lastY = absY;
        frontX = absX;
        frontY = absY + 1;
        maxHealth = Math.max(1, getLevelForXP(playerXP[playerHitpoints]));
        currentHealth = Math.max(1, Math.min(currentHealth, MAX_CURRENT_HEALTH));
        playerLevel[playerHitpoints] = currentHealth;
        NewHP = currentHealth;
        combatLevel = calculateCombatLevel();
        resetWalkingQueue();
        setWalkingDestination(new Position(absX, absY, heightLevel));

        random = new Random(System.nanoTime() ^ (playerId * 0x9E3779B9L));
        long now = System.nanoTime();
        nextMoveAtNanos = now + random.nextInt(5000) * 1000000L;
        nextCommandAtNanos = now + random.nextInt(12000) * 1000000L;
        nextPvpScanAtNanos = now + random.nextInt(5000) * 1000000L;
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
            normalizeSkillLevelsFromExperience();
            maxHealth = Math.max(1, getLevelForXP(playerXP[playerHitpoints]));
            currentHealth = MAX_CURRENT_HEALTH;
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

        normalizeSkillLevelsFromExperience();
        maxHealth = Math.max(1, getLevelForXP(playerXP[playerHitpoints]));
        currentHealth = savedState.currentHealth <= 0
                ? MAX_CURRENT_HEALTH : Math.min(savedState.currentHealth, MAX_CURRENT_HEALTH);
    }

    private void normalizeSkillLevelsFromExperience() {
        int skillCount = Math.min(playerLevel.length, playerXP.length);
        for (int skill = 0; skill < skillCount; skill++) {
            playerLevel[skill] = getLevelForXP(playerXP[skill]);
        }
    }

    private void refreshEquipmentBonusesIfAvailable() {
        if (equipmentBonusesLoaded || server.itemHandler == null) {
            return;
        }
        ResetBonus();
        GetBonus();
        equipmentBonusesLoaded = true;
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
    public boolean addSkillXP(double amount, int skill) {
        int previousMaxHealth = maxHealth;
        int previousHealth = currentHealth;
        boolean levelledUp = super.addSkillXP(amount, skill);
        if (skill == playerHitpoints) {
            maxHealth = Math.max(1, getLevelForXP(playerXP[playerHitpoints]));
            currentHealth = Math.min(MAX_CURRENT_HEALTH,
                    previousHealth + Math.max(0, maxHealth - previousMaxHealth));
            playerLevel[playerHitpoints] = currentHealth;
            NewHP = currentHealth;
        }
        return levelledUp;
    }

    @Override
    public void CalculateMaxHit() {
        super.CalculateMaxHit();
        playerMaxHit = Math.max(1, playerMaxHit);
    }

    @Override
    public void clearUpdateFlags() {
        super.clearUpdateFlags();
        botHitApplied = false;
    }

    @Override
    protected void appendHitUpdate(stream str) {
        playerLevel[playerHitpoints] = getHitpointsBeforeLastHit();
        try {
            super.appendHitUpdate(str);
        } finally {
            playerLevel[playerHitpoints] = currentHealth;
        }
    }

    @Override
    protected void appendHitUpdate2(stream str) {
        playerLevel[playerHitpoints] = getHitpointsBeforeLastHit();
        try {
            super.appendHitUpdate2(str);
        } finally {
            playerLevel[playerHitpoints] = currentHealth;
        }
    }

    @Override
    public void process() {
        if (!isActive || disconnected) {
            return;
        }

        try {
            refreshEquipmentBonusesIfAvailable();
            tickCombatTimers();
            processIncomingHit();
            if (processBotDeath()) {
                return;
            }
            Dialogue dialogue = getDialogue();
            if (dialogue instanceof TrainDialogue && dialogue.getNext() == 0) {
                dialogue.clickButton(DialogueConstants.OPTIONS_3_1);
                return;
            }
            if (IsAttacking && processBotPlayerCombat()) {
                return;
            }
            if (processServerBotFishing()) {
                lootCountSinceBank++;
            }
            long now = System.nanoTime();

            if (now - nextSaveAtNanos >= 0L) {
                saveProgress();
                nextSaveAtNanos = now + SAVE_INTERVAL_NANOS
                        + random.nextInt(30000) * 1000000L;
            }

            if (teleportToX != -1 && teleportToY != -1) {
                clearRoamTarget();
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

            if (processPendingInteraction()) {
                return;
            }

            if (processBotPvp(now)) {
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
                NPC fishingSpot = findNearestFishingSpot(absX, absY, heightLevel,
                        server.npcHandler == null ? null : server.npcHandler.npcs,
                        playerLevel[playerFishing]);
                if (fishingSpot != null) {
                    clickNpc(fishingSpot.npcId, 1);
                    nextMoveAtNanos = now + MIN_MOVE_INTERVAL_NANOS;
                    return;
                }
                int[] destination = chooseReachableRoamWaypoint();
                if (destination != null) {
                    playerWalk(destination[0], destination[1]);
                    setWalkingDestination(new Position(destination[0], destination[1], heightLevel));
                }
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
            clearRoamTarget();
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
        stopServerBotFishing();
        pendingNpcIndex = -1;
        pendingObjectId = -1;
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

        clickObject(ObjectIDs.BANK_BOOTH, BANK_X + 2, BANK_Y, 2);
        boolean deposited = false;
        for (int slot = 0; slot < playerItems.length; slot++) {
            if (playerItems[slot] > 0 && playerItemsN[slot] > 0) {
                int itemId = playerItems[slot] - 1;
                if (itemId >= 0 && itemId < Item.itemStackable.length
                        && itemId != ItemIDs.SMALL_FISHING_NET) {
                    deposited |= bankItem(itemId, slot, playerItemsN[slot]);
                }
            }
        }
        IsBanking = false;
        return deposited;
    }

    boolean clickObject(int objectId, int objectX, int objectY, int option) {
        if (objectId < 0 || objectX < 0 || objectX > 16383 || objectY < 0 || objectY > 16383
                || option < 1 || option > 3) {
            return false;
        }

        pendingNpcIndex = -1;
        pendingObjectId = -1;
        clearNpcTarget();
        stopServerBotFishing();
        if (Math.max(Math.abs(objectX - absX), Math.abs(objectY - absY)) <= 2) {
            performObjectClick(objectId, objectX, objectY, option);
            return true;
        }

        pendingObjectId = objectId;
        pendingObjectX = objectX;
        pendingObjectY = objectY;
        pendingObjectOption = option;
        pendingNpcIndex = -1;
        playerWalk(objectX, objectY);
        setWalkingDestination(new Position(objectX, objectY, heightLevel));
        return true;
    }

    boolean clickNpc(int npcIndex, int option) {
        NPC npc = getNpc(npcIndex);
        if (npc == null || npc.heightLevel != heightLevel || option < 1 || option > 2) {
            return false;
        }

        pendingNpcIndex = -1;
        pendingObjectId = -1;
        int distance = Math.max(Math.abs(npc.absX - absX), Math.abs(npc.absY - absY));
        boolean banker = isBankerNpc(npc.npcType);
        int interactionDistance = banker ? 2 : 1;
        if (distance > interactionDistance) {
            clearNpcTarget();
            stopServerBotFishing();
            pendingNpcIndex = npcIndex;
            pendingNpcOption = option;
            playerWalk(npc.absX, npc.absY);
            setWalkingDestination(new Position(npc.absX, npc.absY, heightLevel));
            return true;
        }

        faceNPC(npcIndex);
        if (banker) {
            clearNpcTarget();
            stopServerBotFishing();
            openUpBank();
            return true;
        }
        if (isFishingNpc(npc.npcType)) {
            if (isServerBotFishing() && skillX == npc.absX && skillY == npc.absY) {
                return true;
            }
            clearNpcTarget();
            stopServerBotFishing();
            return startServerBotFishing(npc.npcType, option, npc.absX, npc.absY);
        }
        if (option == 2 && canAttackNpc(npc, playerId, heightLevel)) {
            clearNpcTarget();
            stopServerBotFishing();
            targetNpcIndex = npcIndex;
            attacknpc = npcIndex;
            IsAttackingNPC = true;
            npc.StartKilling = playerId;
            npc.RandomWalk = false;
            npc.IsUnderAttack = true;
            pursueOrAttack(npc);
            return true;
        }
        return false;
    }

    private void performObjectClick(int objectId, int objectX, int objectY, int option) {
        if (isBankObject(objectId)) {
            openUpBank();
        } else if (option == 1) {
            objectClick(objectId, objectX, objectY, 0, 0, 1);
        } else if (option == 2) {
            objectClick2(objectId, objectX, objectY);
        } else {
            objectClick3(objectId, objectX, objectY);
        }
    }

    private boolean processPendingInteraction() {
        if (pendingObjectId >= 0) {
            if (Math.max(Math.abs(pendingObjectX - absX), Math.abs(pendingObjectY - absY)) <= 2) {
                int objectId = pendingObjectId;
                int objectX = pendingObjectX;
                int objectY = pendingObjectY;
                int option = pendingObjectOption;
                pendingObjectId = -1;
                performObjectClick(objectId, objectX, objectY, option);
                return true;
            }
            if (wQueueReadPtr == wQueueWritePtr) {
                playerWalk(pendingObjectX, pendingObjectY);
                setWalkingDestination(new Position(pendingObjectX, pendingObjectY, heightLevel));
            }
            return true;
        }

        if (pendingNpcIndex >= 0) {
            NPC npc = getNpc(pendingNpcIndex);
            if (npc == null || npc.heightLevel != heightLevel) {
                pendingNpcIndex = -1;
                return false;
            }
            int range = isBankerNpc(npc.npcType) ? 2 : 1;
            if (Math.max(Math.abs(npc.absX - absX), Math.abs(npc.absY - absY)) <= range) {
                int npcIndex = pendingNpcIndex;
                int option = pendingNpcOption;
                pendingNpcIndex = -1;
                clickNpc(npcIndex, option);
                return true;
            }
            if (wQueueReadPtr == wQueueWritePtr) {
                playerWalk(npc.absX, npc.absY);
                setWalkingDestination(new Position(npc.absX, npc.absY, heightLevel));
            }
            return true;
        }
        return false;
    }

    private void ensureBotFishingNet() {
        int netItem = ItemIDs.SMALL_FISHING_NET + 1;
        for (int slot = 0; slot < playerItems.length; slot++) {
            if (playerItems[slot] == netItem && playerItemsN[slot] > 0) {
                return;
            }
        }
        for (int slot = 0; slot < playerItems.length; slot++) {
            if (playerItems[slot] <= 0) {
                playerItems[slot] = netItem;
                playerItemsN[slot] = 1;
                return;
            }
        }
    }

    private static boolean isFishingNpc(int npcType) {
        return npcType == 309 || npcType == 312 || npcType == 313 || npcType == 316 || npcType == 319;
    }

    private static boolean isBankerNpc(int npcType) {
        return npcType == 494 || npcType == 495 || npcType == 166 || npcType == 2619;
    }

    private static boolean isBankObject(int objectId) {
        switch (objectId) {
            case ObjectIDs.BANK_BOOTH:
            case ObjectIDs.BANK_BOOTH_2:
            case ObjectIDs.BANK_BOOTH_3:
            case ObjectIDs.BANK_BOOTH_4:
            case ObjectIDs.BANK_BOOTH_5:
            case ObjectIDs.BANK_BOOTH_6:
            case ObjectIDs.BANK_BOOTH_7:
            case ObjectIDs.BANK_BOOTH_8:
            case ObjectIDs.BANK_BOOTH_9:
            case ObjectIDs.BANK_BOOTH_10:
            case ObjectIDs.BANK_BOOTH_11:
            case ObjectIDs.BANK_BOOTH_12:
            case ObjectIDs.BANK_BOOTH_13:
            case ObjectIDs.BANK_BOOTH_14:
            case ObjectIDs.BANK_CHEST:
            case ObjectIDs.BANK_CHEST_2:
            case ObjectIDs.BANK_CHEST_3:
            case ObjectIDs.BANK_DEPOSIT_BOX:
                return true;
            default:
                return false;
        }
    }

    static NPC findNearestFishingSpot(int x, int y, int plane, NPC[] npcs, int fishingLevel) {
        if (npcs == null) {
            return null;
        }
        NPC nearest = null;
        int nearestDistance = NPC_SEARCH_RADIUS + 1;
        for (NPC npc : npcs) {
            if (npc == null || npc.heightLevel != plane
                    || (npc.npcType != 316 && (npc.npcType != 319 || fishingLevel < 33))) {
                continue;
            }
            int distance = Math.max(Math.abs(npc.absX - x), Math.abs(npc.absY - y));
            if (distance <= NPC_SEARCH_RADIUS && distance < nearestDistance) {
                nearest = npc;
                nearestDistance = distance;
            }
        }
        return nearest;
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

    static client findNearestPvpTarget(client attacker, Player[] players) {
        if (attacker == null || players == null || !attacker.isPker || attacker.IsDead
                || attacker.nonWild()) {
            return null;
        }

        client nearest = null;
        int nearestDistance = PVP_SEARCH_RADIUS + 1;
        for (Player player : players) {
            if (!(player instanceof client)) {
                continue;
            }
            client target = (client) player;
            int distance = Math.max(Math.abs(target.absX - attacker.absX),
                    Math.abs(target.absY - attacker.absY));
            if (distance <= PVP_SEARCH_RADIUS && distance < nearestDistance
                    && canAttackPvpTarget(attacker, target)) {
                nearest = target;
                nearestDistance = distance;
            }
        }
        return nearest;
    }

    static boolean canAttackPvpTarget(client attacker, client target) {
        if (attacker == null || target == null || attacker == target
                || attacker.playerId == target.playerId || !attacker.isPker || !target.isPker
                || !attacker.isActive || attacker.disconnected || attacker.IsDead
                || !target.isActive || target.disconnected || target.IsDead
                || attacker.heightLevel != target.heightLevel
                || attacker.nonWild() || target.nonWild()) {
            return false;
        }

        int distance = Math.max(Math.abs(target.absX - attacker.absX),
                Math.abs(target.absY - attacker.absY));
        if (distance > PVP_SEARCH_RADIUS) {
            return false;
        }

        int wildernessLevel = Math.max(1, ((attacker.absY - 2703) / 8) + 1);
        if (Math.abs(attacker.combatLevel - target.combatLevel) > wildernessLevel) {
            return false;
        }
        return !attacker.singleWild() || !target.singleWild()
                || target.attackingPlayerId == 0 || target.attackingPlayerId == attacker.playerId;
    }

    private boolean processBotPvp(long now) {
        if (now - nextPvpScanAtNanos < 0L || IsAttackingNPC || bankingRequested || nonWild()) {
            return false;
        }
        nextPvpScanAtNanos = now + PVP_TARGET_SCAN_INTERVAL_NANOS;

        Player[] players = PlayerHandler.players;
        client target = findNearestPvpTarget(this, players);
        if (target == null) {
            return false;
        }

        clearNpcTarget();
        stopServerBotFishing();
        pendingNpcIndex = -1;
        pendingObjectId = -1;
        AttackingOn = target.playerId;
        IsAttacking = true;
        inCombat();
        target.inCombat();
        faceNPC = 32768 + target.playerId;
        faceNPCupdate = true;
        return processBotPlayerCombat();
    }

    private boolean processBotPlayerCombat() {
        if (!IsAttacking) {
            return false;
        }

        if (AttackingOn < 0 || AttackingOn >= PlayerHandler.players.length
                || !(PlayerHandler.players[AttackingOn] instanceof client)) {
            ResetAttack();
            return true;
        }
        client target = (client) PlayerHandler.players[AttackingOn];
        if (!canAttackPvpTarget(this, target)) {
            ResetAttack();
            return true;
        }
        if (stopQueuedMovementBeforeAttack()) {
            return true;
        }
        if (PkingDelay > 0) {
            return true;
        }
        Attack();
        return true;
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
            if (stopQueuedMovementBeforeAttack()) {
                return;
            }
            faceNPC(targetNpcIndex);
            AttackNPC();
        } else if (wQueueReadPtr == wQueueWritePtr) {
            playerWalk(target.absX, target.absY);
            setWalkingDestination(new Position(target.absX, target.absY, heightLevel));
        }
    }

    boolean stopQueuedMovementBeforeAttack() {
        if (wQueueReadPtr == wQueueWritePtr) {
            return false;
        }
        resetWalkingQueue();
        setWalkingDestination(new Position(absX, absY, heightLevel));
        return true;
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
        if (FightDelayz > 0) {
            FightDelayz--;
        }
        if (FightDelayz <= 0) {
            attackingPlayerId = 0;
            FightDelayz = 20;
        }
        if (actionTimer > 0) {
            actionTimer--;
        }
    }

    private void processIncomingHit() {
        if (!hitUpdateRequired) {
            botHitApplied = false;
            return;
        }
        if (botHitApplied) {
            return;
        }

        botHitApplied = true;
        if (hitDiff > 0) {
            currentHealth = Math.max(0, currentHealth - hitDiff);
        }
        playerLevel[playerHitpoints] = currentHealth;
        NewHP = currentHealth;
        if (currentHealth == 0) {
            IsDead = true;
            clearNpcTarget();
        }
    }

    private int getHitpointsBeforeLastHit() {
        return (int) Math.min(MAX_CURRENT_HEALTH, (long) currentHealth + Math.max(0, hitDiff));
    }

    private boolean processBotDeath() {
        if (!IsDead) {
            return false;
        }

        if (NewHP <= 1) {
            ApplyDead();
            if (IsDeadTeleporting && teleportToX != -1 && teleportToY != -1) {
                maxHealth = Math.max(1, getLevelForXP(playerXP[playerHitpoints]));
                currentHealth = MAX_CURRENT_HEALTH;
                playerLevel[playerHitpoints] = currentHealth;
                NewHP = currentHealth;
                IsDead = false;
                IsDeadTimer = false;
                IsDeadTeleporting = false;
                actionTimer = 0;
                clearNpcTarget();
                return false;
            }
        }
        return IsDead;
    }

    private int[] chooseReachableRoamWaypoint() {
        if (roamTargetX < 0 || Math.max(Math.abs(roamTargetX - absX), Math.abs(roamTargetY - absY)) <= 2) {
            int[] target = Region.getRandomWalkableTile(random, heightLevel);
            if (target == null) {
                target = chooseRoamTarget(random, absX, absY);
            }
            roamTargetX = target[0];
            roamTargetY = target[1];
        }

        int[] waypoint = chooseRoamWaypoint(absX, absY, roamTargetX, roamTargetY);
        int localX = waypoint[0] - mapRegionX * 8;
        int localY = waypoint[1] - mapRegionY * 8;
        if (localX < 0 || localX >= 104 || localY < 0 || localY >= 104
                || Region.getRegion(waypoint[0], waypoint[1]) == null
                || !PathFinder.getPathFinder().accessable(this, waypoint[0], waypoint[1])) {
            clearRoamTarget();
            return null;
        }
        return waypoint;
    }

    static int[] chooseRoamWaypoint(int currentX, int currentY, int targetX, int targetY) {
        int deltaX = targetX - currentX;
        int deltaY = targetY - currentY;
        int distance = Math.max(Math.abs(deltaX), Math.abs(deltaY));
        if (distance <= ROAM_RADIUS) {
            return new int[] {targetX, targetY};
        }

        int stepX = deltaX * ROAM_RADIUS / distance;
        int stepY = deltaY * ROAM_RADIUS / distance;
        if (stepX == 0 && deltaX != 0) {
            stepX = deltaX > 0 ? 1 : -1;
        }
        if (stepY == 0 && deltaY != 0) {
            stepY = deltaY > 0 ? 1 : -1;
        }
        return new int[] {currentX + stepX, currentY + stepY};
    }

    private void clearRoamTarget() {
        roamTargetX = -1;
        roamTargetY = -1;
    }

    private void discardBufferedOutput() {
        if (outStream != null) {
            outStream.currentOffset = 0;
        }
    }

    static int[] chooseRoamTarget(Random random, int centerX, int centerY) {
        if (centerX < 0 || centerX > 16383 || centerY < 0 || centerY > 16383) {
            throw new IllegalArgumentException("The bot roam center must remain within world coordinates 0-16383");
        }

        int minOffsetX = Math.max(-ROAM_RADIUS, -centerX);
        int maxOffsetX = Math.min(ROAM_RADIUS, 16383 - centerX);
        int minOffsetY = Math.max(-ROAM_RADIUS, -centerY);
        int maxOffsetY = Math.min(ROAM_RADIUS, 16383 - centerY);
        int offsetX;
        int offsetY;
        do {
            offsetX = random.nextInt(maxOffsetX - minOffsetX + 1) + minOffsetX;
            offsetY = random.nextInt(maxOffsetY - minOffsetY + 1) + minOffsetY;
        } while (offsetX * offsetX + offsetY * offsetY > ROAM_RADIUS * ROAM_RADIUS
                || (offsetX == 0 && offsetY == 0));

        return new int[] {centerX + offsetX, centerY + offsetY};
    }
}