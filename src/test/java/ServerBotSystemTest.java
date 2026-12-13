import java.io.File;
import java.nio.file.Files;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public final class ServerBotSystemTest {
    public static void main(String[] args) {
        NPCCacheDefinition.unpackConfig();
        testNpcCombatLevelsAreReadFromCache();
        testFishingSpotSelection();
        testRoamTargetsExploreBeyondTheirStartingArea();
        testServerStartsAndMaintainsConfiguredBots();
    }

    private static void testNpcCombatLevelsAreReadFromCache() {
        assertTrue(NPCCacheDefinition.getCombatLevelForID(100) > 0,
                "combat-level NPC definition is loaded from the cache");
        assertEquals(0, NPCCacheDefinition.getCombatLevelForID(30),
                "non-combat NPC definition has no combat level");
    }

    private static void testRoamTargetsExploreBeyondTheirStartingArea() {
        Random random = new Random(1L);
        int startX = Configuration.START_LOCATION_X;
        int startY = Configuration.START_LOCATION_Y;
        int centerX = startX;
        int centerY = startY;
        int farthestDistanceSquared = 0;
        for (int i = 0; i < 1000; i++) {
            int[] target = ServerBot.chooseRoamTarget(random, centerX, centerY);
            int deltaX = target[0] - centerX;
            int deltaY = target[1] - centerY;
            assertTrue(deltaX * deltaX + deltaY * deltaY <= 40 * 40,
                    "each roam target stays within the local movement radius");
            assertTrue(deltaX != 0 || deltaY != 0, "bot target differs from its center");
            assertTrue(target[0] >= 0 && target[0] <= 16383 && target[1] >= 0 && target[1] <= 16383,
                    "roam target stays within world coordinates");
            int distanceX = target[0] - startX;
            int distanceY = target[1] - startY;
            farthestDistanceSquared = Math.max(farthestDistanceSquared,
                    distanceX * distanceX + distanceY * distanceY);
            centerX = target[0];
            centerY = target[1];
        }
        assertTrue(farthestDistanceSquared > 60 * 60,
                "repeated roam legs carry bots beyond their original local area");

        int targetX = 12000;
        int targetY = 9000;
        int currentX = startX;
        int currentY = startY;
        int legs = 0;
        while (Math.max(Math.abs(targetX - currentX), Math.abs(targetY - currentY)) > 40) {
            int[] waypoint = ServerBot.chooseRoamWaypoint(currentX, currentY, targetX, targetY);
            assertTrue(Math.max(Math.abs(waypoint[0] - currentX), Math.abs(waypoint[1] - currentY)) <= 40,
                    "each distant destination is split into a pathfinder-sized leg");
            assertTrue((targetX - waypoint[0]) * (targetX - currentX) >= 0
                            && (targetY - waypoint[1]) * (targetY - currentY) >= 0,
                    "roam waypoints continue toward the selected world destination");
            currentX = waypoint[0];
            currentY = waypoint[1];
            legs++;
            assertTrue(legs < 1000, "long-range roaming converges in a bounded number of legs");
        }
        assertTrue(legs > 1, "world destinations require multiple nearby waypoints");

        assertRejected(new Runnable() {
            @Override
            public void run() {
                ServerBot.chooseRoamTarget(new Random(1L), -1, 2);
            }
        }, "invalid roam center outside world bounds");
        for (int i = 0; i < 100; i++) {
            int[] edgeTarget = ServerBot.chooseRoamTarget(random, 2, 2);
            assertTrue(edgeTarget[0] >= 0 && edgeTarget[1] >= 0,
                    "roaming near the world edge stays within bounds");
        }
    }

    private static void testFishingSpotSelection() {
        NPC shrimpSpot = newTestNpc(1, 316, 10, 10, 0);
        NPC lobsterSpot = newTestNpc(2, 319, 11, 10, 0);
        assertTrue(ServerBot.findNearestFishingSpot(10, 10, 0,
                new NPC[]{lobsterSpot, shrimpSpot}, 1) == shrimpSpot,
                "bots choose an accessible net fishing spot");
        assertTrue(ServerBot.findNearestFishingSpot(10, 10, 0,
                new NPC[]{lobsterSpot}, 32) == null,
                "bots skip fishing spots above their fishing level");
        assertTrue(ServerBot.findNearestFishingSpot(10, 10, 0,
                new NPC[]{lobsterSpot}, 33) == lobsterSpot,
                "bots can select higher-level fishing spots after levelling");
    }

    private static void testServerStartsAndMaintainsConfiguredBots() {
        PlayerHandler handler = new PlayerHandler();
        server.playerHandler = handler;
        handler.startServerBots();
        assertEquals(ServerBot.COUNT, PlayerHandler.getPlayerCount(), "server bot startup is idempotent");
        testBankDepositButtons();
        testNakedBotsTravelToTheGearShop();

        Set<String> names = new HashSet<String>();
        ServerBot removedBot = null;
        for (Player player : PlayerHandler.players) {
            if (!(player instanceof ServerBot)) {
                continue;
            }
            ServerBot bot = (ServerBot) player;
            assertTrue(bot.isActive && !bot.disconnected, "bot is registered as active");
            assertTrue(!bot.savefile, "bots do not persist character files");
            assertTrue(!bot.packetSending(), "bot does not require a client socket");
            assertTrue(bot.playerName.matches("[A-Za-z]{4,12}"), "bot has a person-style account name");
            assertTrue(!bot.playerName.startsWith("WorldBot"), "bot does not use a generated label as its name");
            assertTrue(names.add(bot.playerName), "bot names are unique");
            assertTrue(bot.absX >= 0 && bot.absX <= 16383 && bot.absY >= 0 && bot.absY <= 16383,
                    "bot position remains within world coordinates");
            if (removedBot == null) {
                removedBot = bot;
            }
        }
        assertEquals(ServerBot.COUNT, names.size(), "exactly the configured server bots are registered");

        testBotsSkipClientOnlyUpdates();
        testBotTravelCommandsAndNpcTargeting(handler);
        testBotProgressionPickupBankAndPersistence(findServerBot());

        handler.disconnectNow(removedBot.playerId, removedBot);
        assertTrue(!removedBot.savefile, "disconnecting a bot does not enable character saving");
        handler.ensureServerBotsRegistered();
        assertEquals(ServerBot.COUNT, PlayerHandler.getPlayerCount(), "removed bot is replaced");
        ServerBot replacement = null;
        for (Player player : PlayerHandler.players) {
            if (player instanceof ServerBot && player.playerName.equals(removedBot.playerName)) {
                replacement = (ServerBot) player;
                break;
            }
        }
        assertTrue(replacement != null && replacement != removedBot,
                "replacement remains in the player registry");
    }

    private static void testBankDepositButtons() {
        int playerId = PlayerHandler.players.length - 1;
        Player previousPlayer = PlayerHandler.players[playerId];
        ItemHandler previousItemHandler = server.itemHandler;
        clickingMost previousClickingMost = server.clickingMost;
        try {
            if (server.itemHandler == null) {
                server.itemHandler = new ItemHandler();
            }
            ServerBot bot = new ServerBot(playerId, ServerBot.COUNT + 1,
                    Configuration.START_LOCATION_X, Configuration.START_LOCATION_Y);
            PlayerHandler.players[playerId] = bot;
            server.clickingMost = new clickingMost();
            for (int slot = 0; slot < bot.playerItems.length; slot++) {
                bot.playerItems[slot] = 0;
                bot.playerItemsN[slot] = 0;
            }
            bot.playerItems[0] = ItemIDs.COINS + 1;
            bot.playerItemsN[0] = 250;
            bot.actionButtonId = 73146;
            bot.IsBanking = false;
           // server.clickingMost.clicking(playerId);
            assertEquals(250, (int) bot.playerItemsN[0],
                    "inventory deposit button does nothing when the bank is closed");

            bot.IsBanking = true;
           // server.clickingMost.clicking(playerId);
            assertEquals(0, bot.playerItems[0], "inventory deposit button clears carried items");
            assertTrue(bankContains(bot, ItemIDs.COINS + 1, 250),
                    "inventory deposit button transfers items into the bank");

            int wornItemId = ItemIDs.DRAGON_BOOTS;
            for (int slot = 0; slot < bot.playerEquipment.length; slot++) {
                bot.playerEquipment[slot] = -1;
                bot.playerEquipmentN[slot] = 0;
            }
            bot.playerEquipment[bot.playerFeet] = wornItemId;
            bot.playerEquipmentN[bot.playerFeet] = 1;
            for (int slot = 0; slot < bot.playerItems.length; slot++) {
                bot.playerItems[slot] = ItemIDs.RAW_SHRIMPS + 1;
                bot.playerItemsN[slot] = 1;
            }
            bot.actionButtonId = 73148;
            //server.clickingMost.clicking(playerId);
            assertEquals(-1, bot.playerEquipment[bot.playerFeet],
                    "equipped-item deposit button removes deposited equipment");
            assertTrue(bankContains(bot, wornItemId + 1, 1),
                    "equipped-item deposit button banks worn items with a full inventory");
            assertEquals(ItemIDs.RAW_SHRIMPS + 1, bot.playerItems[0],
                    "equipped-item deposit leaves inventory contents alone");

            bot.IsBanking = false;
            bot.playerEquipment[bot.playerFeet] = wornItemId;
            bot.playerEquipmentN[bot.playerFeet] = 1;
            //server.clickingMost.clicking(playerId);
            assertEquals(wornItemId, bot.playerEquipment[bot.playerFeet],
                    "equipped-item deposit button does nothing when the bank is closed");
        } finally {
            PlayerHandler.players[playerId] = previousPlayer;
            server.itemHandler = previousItemHandler;
            server.clickingMost = previousClickingMost;
        }
    }

    private static void testNakedBotsTravelToTheGearShop() {
        int playerId = PlayerHandler.players.length - 1;
        Player previousPlayer = PlayerHandler.players[playerId];
        ItemHandler previousItemHandler = server.itemHandler;
        ShopHandler previousShopHandler = server.shopHandler;
        NPCHandler previousNpcHandler = server.npcHandler;
        NPC[] previousNpcs = NPCHandler.npcs.clone();
        try {
            server.itemHandler = new ItemHandler();
            server.shopHandler = new ShopHandler();
            server.npcHandler = new NPCHandler();
            ServerBot bot = new ServerBot(playerId, ServerBot.COUNT + 1, 3351, 3343);
            PlayerHandler.players[playerId] = bot;
            bot.playerLevel[bot.playerAttack] = 40;
            bot.playerLevel[bot.playerDefence] = 40;
            assertTrue(bot.addItem(ItemIDs.COINS, 100_000), "naked bot has shop currency");

            NPC vendor = new NPC(1, 944);
            vendor.absX = 3351;
            vendor.absY = 3343;
            vendor.heightLevel = 0;
            NPCHandler.npcs[1] = vendor;

            bot.process();

            assertEquals(3351, bot.teleportToX, "naked bot travels to the shops");
            assertEquals(3343, bot.teleportToY, "naked bot arrives at the gear shop hub");
        } finally {
            System.arraycopy(previousNpcs, 0, NPCHandler.npcs, 0,
                    Math.min(previousNpcs.length, NPCHandler.npcs.length));
            PlayerHandler.players[playerId] = previousPlayer;
            server.itemHandler = previousItemHandler;
            server.shopHandler = previousShopHandler;
            server.npcHandler = previousNpcHandler;
        }
    }

    private static ServerBot findServerBot() {
        for (Player player : PlayerHandler.players) {
            if (player instanceof ServerBot) {
                return (ServerBot) player;
            }
        }
        throw new AssertionError("server bot is available for progression tests");
    }

    private static void testBotsSkipClientOnlyUpdates() {
        ServerBot bot = findServerBot();
        ServerBot nearbyBot = null;
        for (Player player : PlayerHandler.players) {
            if (player instanceof ServerBot && player != bot) {
                nearbyBot = (ServerBot) player;
                break;
            }
        }
        assertTrue(nearbyBot != null, "another server bot exists for visibility test");

        int previousX = nearbyBot.absX;
        int previousY = nearbyBot.absY;
        nearbyBot.absX = bot.absX;
        nearbyBot.absY = bot.absY;
        bot.updateVisiblePlayers();
        assertEquals(0, bot.addPlayerSize, "server bot skips unused player-visibility scans");
        assertTrue(bot.addPlayerList.isEmpty(), "server bot does not queue client visibility updates");
        nearbyBot.absX = previousX;
        nearbyBot.absY = previousY;

        PlayerHandler handler = bot.handler;
        bot.handler = null;
        try {
            bot.update();
        } finally {
            bot.handler = handler;
        }
    }

    private static void testBotProgressionPickupBankAndPersistence(ServerBot bot) {
        int originalAttackXp = bot.playerXP[bot.playerAttack];
        int originalAttackLevel = bot.playerLevel[bot.playerAttack];
        assertTrue(bot.addSkillXP(4000, bot.playerAttack), "server bot uses the normal skill XP path");
        assertTrue(bot.playerXP[bot.playerAttack] > originalAttackXp, "combat skill XP is retained");
        assertTrue(bot.playerLevel[bot.playerAttack] > originalAttackLevel,
                "combat XP levels up the bot's attack skill");

        bot.absX = 3068;
        bot.absY = 3310;
        ItemHandler.addItem(995, 3072, bot.absY, bot.heightLevel, 1, bot.playerId);
        GroundItem boundaryDrop = ItemHandler.getItem(995, 3072, bot.absY, bot.heightLevel);
        assertTrue(bot.findNearestOwnedDrop() == boundaryDrop,
                "bot can find its own drop in the neighboring 64-tile region");
        ItemHandler.removeRegionItem(boundaryDrop);

        bot.absX = 3058;
        ItemHandler.addItem(995, bot.absX, bot.absY, bot.heightLevel, 100, bot.playerId);
        GroundItem drop = ItemHandler.getItem(995, bot.absX, bot.absY, bot.heightLevel);
        assertTrue(bot.pickUpOwnedItem(drop), "bot picks up its own ground item");
        assertTrue(inventoryContains(bot, 996, 100), "picked up stack enters bot inventory");

        testBotFishingAndAutomaticBanking(bot);

        assertTrue(bot.executeCommand("::bank"), "bank command is accepted");
        assertEquals(ServerBot.BANK_X, bot.teleportToX, "bank command travels to the bank X");
        assertEquals(ServerBot.BANK_Y, bot.teleportToY, "bank command travels to the bank Y");
        bot.teleportToX = bot.teleportToY = -1;
        bot.absX = ServerBot.BANK_X;
        bot.absY = ServerBot.BANK_Y;
        assertTrue(bot.clickObject(ObjectIDs.BANK_BOOTH, ServerBot.BANK_X + 2, ServerBot.BANK_Y, 2),
                "bot can click a bank booth");
        assertTrue(bot.IsBanking, "bank booth interaction opens the bot's bank");
        bot.IsBanking = false;
        assertTrue(bot.addItem(ItemIDs.COINS, 1), "bot has an item available for the explicit bank test");
        assertTrue(bot.depositInventoryAtBank(), "bot deposits carried items using the normal bank flow");
        assertTrue(!inventoryContains(bot, 996, 1), "banked item is removed from inventory");
        assertTrue(bankContains(bot, 996, 100), "bank retains the deposited stack");
        assertTrue(bankContains(bot, ItemIDs.RAW_SHRIMPS + 1, 1), "bank retains fish caught by the bot");
        assertTrue(inventoryContains(bot, ItemIDs.SMALL_FISHING_NET + 1, 1),
                "banking keeps the bot's fishing net available");

        File directory = new File("temp/server-bot-state-test-" + System.nanoTime());
        try {
            PlayerAutoSave snapshot = ServerBotPersistence.snapshot(bot);
            assertTrue(ServerBotPersistence.save(directory, bot.getBotNumber(), snapshot),
                    "bot state saves into a separate bot directory");
            PlayerAutoSave loaded = ServerBotPersistence.load(directory, bot.getBotNumber());
            assertTrue(loaded != null, "bot state can be loaded again");
            assertEquals(bot.playerXP[bot.playerAttack], loaded.playerXP[bot.playerAttack],
                    "saved bot skill XP is restored");
            assertTrue(loaded.playerName.equals(bot.playerName), "saved bot keeps its generated name");
            assertTrue(loaded.bankItems[0] > 0, "saved bot retains bank contents");

            ServerBot restored = new ServerBot(bot.playerId, bot.getBotNumber(), bot.absX, bot.absY,
                    loaded.playerName, loaded);
            assertTrue(restored.playerName.equals(bot.playerName), "restored bot keeps the same name");
            assertEquals(bot.playerXP[bot.playerAttack], restored.playerXP[bot.playerAttack],
                    "restored bot keeps skill progression");
            assertTrue(bankContains(restored, 996, 100), "restored bot keeps banked items");
        } catch (Exception e) {
            throw new AssertionError("bot state persistence test failed", e);
        } finally {
            File stateFile = new File(directory, String.format("bot-%02d.dat", bot.getBotNumber()));
            try {
                Files.deleteIfExists(stateFile.toPath());
                Files.deleteIfExists(new File(directory, stateFile.getName() + ".tmp").toPath());
                Files.deleteIfExists(directory.toPath());
            } catch (Exception e) {
                throw new AssertionError("could not clean up bot state test files", e);
            }
        }
    }

    private static void testBotFishingAndAutomaticBanking(ServerBot bot) {
        int fishingNpcIndex = NPCHandler.maxNPCs - 2;
        NPC previousNpc = NPCHandler.npcs[fishingNpcIndex];
        int previousFishingXp = bot.playerXP[bot.playerFishing];
        try {
            bot.teleportToX = bot.teleportToY = -1;
            bot.absX = ServerBot.BANK_X;
            bot.absY = ServerBot.BANK_Y;
            NPC fishingSpot = newTestNpc(fishingNpcIndex, 316, bot.absX + 1, bot.absY, bot.heightLevel);
            NPCHandler.npcs[fishingNpcIndex] = fishingSpot;

            assertTrue(bot.clickNpc(fishingNpcIndex, 1), "bot can click a fishing NPC");
            for (int tick = 0; tick < 20000 && bot.teleportToX != ServerBot.BANK_X; tick++) {
                bot.process();
            }

            assertTrue(bot.playerXP[bot.playerFishing] > previousFishingXp,
                    "bot fishing uses the normal fishing XP path");
            assertTrue(bankContains(bot, ItemIDs.RAW_SHRIMPS + 1, 1),
                    "bot automatically banks fish caught from the fishing spot");
            assertEquals(ServerBot.BANK_X, bot.teleportToX,
                    "bot automatically starts a bank trip after collecting fish");
        } finally {
            NPCHandler.npcs[fishingNpcIndex] = previousNpc;
            bot.teleportToX = bot.teleportToY = -1;
            bot.absX = ServerBot.BANK_X;
            bot.absY = ServerBot.BANK_Y;
        }
    }

    private static boolean inventoryContains(Player player, int itemId, long amount) {
        for (int slot = 0; slot < player.playerItems.length; slot++) {
            if (player.playerItems[slot] == itemId && player.playerItemsN[slot] >= amount) {
                return true;
            }
        }
        return false;
    }

    private static boolean bankContains(Player player, int itemId, long amount) {
        for (int slot = 0; slot < player.bankItems.length; slot++) {
            if (player.bankItems[slot] == itemId && player.bankItemsN[slot] >= amount) {
                return true;
            }
        }
        return false;
    }

    private static void testBotTravelCommandsAndNpcTargeting(PlayerHandler handler) {
        ServerBot bot = null;
        for (Player player : PlayerHandler.players) {
            if (player instanceof ServerBot) {
                bot = (ServerBot) player;
                break;
            }
        }
        assertTrue(bot != null, "server bot is available for behavior tests");

        assertTrue(bot.executeCommand("::home"), "home command is accepted");
        assertEquals(3015, bot.teleportToX, "home command uses the server home X");
        assertEquals(3452, bot.teleportToY, "home command uses the server home Y");
        bot.teleportToX = bot.teleportToY = -1;
        assertTrue(bot.executeCommand("::train"), "train command is accepted");
        assertTrue(bot.getDialogue() instanceof TrainDialogue, "train command opens the train options");
        bot.process();
        assertEquals(3117, bot.teleportToX, "train command uses the train X");
        assertEquals(9849, bot.teleportToY, "train command uses the train Y");
        testTrainInstanceUsesTrainRoomEntry(bot);
        assertTrue(bot.executeCommand("::skills"), "skills alias is accepted");
        assertEquals(3254, bot.teleportToX, "skills alias uses the skills-area X");
        assertEquals(3287, bot.teleportToY, "skills alias uses the skills-area Y");
        assertTrue(bot.executeCommand("::shops"), "shops command is accepted");
        assertEquals(3351, bot.teleportToX, "shops command uses the shop-area X");
        assertEquals(3343, bot.teleportToY, "shops command uses the shop-area Y");
        bot.getNextPlayerMovement();
        assertEquals(3351, bot.absX, "bot completes travel without a client session");
        assertEquals(3343, bot.absY, "bot completes travel without a client session");
        bot.teleportToX = 3058;
        bot.teleportToY = 3310;
        bot.getNextPlayerMovement();
        assertEquals(3058, bot.absX, "bot can send farming configuration after teleport");
        assertEquals(3310, bot.absY, "bot can send farming configuration after teleport");
        assertTrue(!bot.executeCommand("::npc"), "non-travel commands are rejected");

        NPC nearest = newTestNpc(1, 100, bot.absX + 3, bot.absY, bot.heightLevel);
        NPC chicken = newTestNpc(2, 41, bot.absX + 1, bot.absY, bot.heightLevel);
        NPC townNpc = newTestNpc(3, 30, bot.absX + 1, bot.absY, bot.heightLevel);
        NPC tooFar = newTestNpc(4, 100, bot.absX + 11, bot.absY, bot.heightLevel);
        NPC dead = newTestNpc(5, 100, bot.absX + 1, bot.absY, bot.heightLevel);
        dead.IsDead = true;
        NPC wrongPlane = newTestNpc(6, 100, bot.absX + 1, bot.absY, bot.heightLevel + 1);
        NPC slayerLocked = newTestNpc(7, 1615, bot.absX + 1, bot.absY, bot.heightLevel);
        NPC[] npcs = {townNpc, chicken, nearest, tooFar, dead, wrongPlane, slayerLocked};

        NPC selected = ServerBot.findNearestAttackableNpc(bot.absX, bot.absY, bot.heightLevel,
                bot.playerId, npcs);
        assertTrue(selected == chicken, "bot skips zero-combat NPCs and attacks nearby positive-combat NPCs");
        selected = ServerBot.findNearestAttackableNpc(bot.absX, bot.absY, bot.heightLevel,
                bot.playerId, new NPC[]{nearest});
        assertTrue(selected == nearest, "bot attacks combat NPCs without relying on manual allowlists");

        testNpcRetaliatesAgainstBot(bot);
    }

    private static void testTrainInstanceUsesTrainRoomEntry(ServerBot bot) {
        bot.absX = 12000;
        bot.absY = 9000;
        bot.heightLevel = 2;
        TrainDialogue dialogue = new TrainDialogue();
        dialogue.setPlayer(bot);

        assertTrue(dialogue.clickButton(DialogueConstants.OPTIONS_2_2),
                "train instance option is handled");
        int destinationRegionId = RegionHelper.getRegionId(bot.teleportToX, bot.teleportToY);
        assertEquals(45, bot.teleportToX - RegionHelper.getRegionBaseX(destinationRegionId),
                "train instance preserves the room entrance X");
        assertEquals(57, bot.teleportToY - RegionHelper.getRegionBaseY(destinationRegionId),
                "train instance preserves the room entrance Y");
        assertEquals(0, bot.heightLevel, "train instance enters on the ground level");

        Region2.leaveRegion(bot);
        bot.teleportToX = bot.teleportToY = -1;
    }

    private static void testNpcRetaliatesAgainstBot(ServerBot bot) {
        NPCHandler npcHandler = new NPCHandler();
        server.npcHandler = npcHandler;

        int npcIndex = NPCHandler.maxNPCs - 1;
        NPC npc = new NPC(npcIndex, 100);
        npc.absX = npc.makeX = bot.absX + 1;
        npc.absY = npc.makeY = bot.absY;
        npc.heightLevel = bot.heightLevel;
        npc.HP = npc.MaxHP = 100;
        npc.MaxHit = 1;
        npc.StartKilling = bot.playerId;
        npc.RandomWalk = false;
        npc.IsUnderAttack = true;
        NPCHandler.npcs[npcIndex] = npc;

        assertTrue(bot.DirectionCount >= 2,
                "server bots are ready for NPC attacks without client movement updates");
        bot.hitDiff = 0;
        bot.hitUpdateRequired = false;
        try {
            npcHandler.AttackPlayer(npcIndex);
            assertTrue(bot.hitUpdateRequired,
                    "NPC retaliation reaches bots even though they have no network movement updates");
        } finally {
            NPCHandler.npcs[npcIndex] = null;
        }
    }

    private static NPC newTestNpc(int index, int type, int x, int y, int plane) {
        NPC npc = new NPC(index, type);
        npc.absX = x;
        npc.absY = y;
        npc.heightLevel = plane;
        npc.HP = 20;
        return npc;
    }

    private static void assertRejected(Runnable action, String message) {
        try {
            action.run();
        } catch (IllegalArgumentException expected) {
            return;
        }
        throw new AssertionError(message + " should be rejected");
    }

    private static void assertEquals(int expected, int actual, String message) {
        if (expected != actual) {
            throw new AssertionError(message + ": expected " + expected + ", got " + actual);
        }
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}