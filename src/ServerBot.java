import java.io.OutputStream;
import java.util.Locale;
import java.util.Random;

public final class ServerBot extends client {
    public static final int COUNT = 60;
    private static final int ROAM_RADIUS = 6;
    private static final int NPC_SEARCH_RADIUS = 10;
    private static final long MIN_MOVE_INTERVAL_NANOS = 5000000000L;
    private static final long MOVE_INTERVAL_VARIANCE_NANOS = 5000000000L;
    private static final String[] TRAVEL_COMMANDS = {
            "home", "train", "skillz", "shops", "edge", "train2", "thieve", "agility", "hang", "tzar"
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
    private int roamCenterX = Configuration.START_LOCATION_X;
    private int roamCenterY = Configuration.START_LOCATION_Y;
    private int targetNpcIndex = -1;
    private long nextMoveAtNanos;
    private long nextCommandAtNanos;

    ServerBot(int playerId, int botNumber, int spawnX, int spawnY) {
        super(null, playerId);
        playerName = "WorldBot" + String.format("%02d", botNumber);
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
        mapRegionX = (absX >> 3) - 6;
        mapRegionY = (absY >> 3) - 6;
        currentX = absX - mapRegionX * 8;
        currentY = absY - mapRegionY * 8;
        teleportToX = teleportToY = -1;
        lastX = absX;
        lastY = absY;
        frontX = absX;
        frontY = absY + 1;
        currentHealth = maxHealth = playerLevel[playerHitpoints];
        NewHP = currentHealth;
        combatLevel = calculateCombatLevel();
        resetWalkingQueue();
        setWalkingDestination(new Position(absX, absY, heightLevel));

        random = new Random(System.nanoTime() ^ (playerId * 0x9E3779B9L));
        long now = System.nanoTime();
        nextMoveAtNanos = now + random.nextInt(5000) * 1000000L;
        nextCommandAtNanos = now + random.nextInt(12000) * 1000000L;
    }

    @Override
    public void initialize() {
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

            if (teleportToX != -1 && teleportToY != -1) {
                roamCenterX = teleportToX;
                roamCenterY = teleportToY;
                clearNpcTarget();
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