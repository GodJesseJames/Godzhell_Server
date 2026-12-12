public final class ServerBotCombatProgressionTest {
    public static void main(String[] args) {
        testBotsStartWithConsistentNewPlayerStats();
        testBotsGainCombatExperienceWhenAttacking();
        testSavedStatsAreReconciledWithExperience();
        testCombatLevelChangesWhenCombatExperienceIsGained();
        testIncomingHitsReduceBotHealthAndCanKill();
        testSavedEquipmentBonusesLoadAfterItemDefinitionsBecomeAvailable();
    }

    private static void testBotsStartWithConsistentNewPlayerStats() {
        ServerBot bot = newBot(null);
        assertEquals(1, bot.getLevelForXP(bot.playerXP[bot.playerAttack]), "new bot attack level");
        assertEquals(1, bot.getLevelForXP(bot.playerXP[bot.playerStrength]), "new bot strength level");
        assertEquals(1, bot.getLevelForXP(bot.playerXP[bot.playerDefence]), "new bot defence level");
        assertEquals(10, bot.getLevelForXP(bot.playerXP[bot.playerHitpoints]), "new bot hitpoints level");
        assertEquals(10, bot.maxHealth, "new bot maximum hitpoints");
        assertEquals(99, bot.currentHealth, "new bot current hitpoints match normal players");
        assertEquals(99, bot.playerLevel[bot.playerHitpoints], "new bot current hitpoints skill state");
        assertEquals(3, bot.combatLevel, "new bot combat level");
    }

    private static void testBotsGainCombatExperienceWhenAttacking() {
        ServerBot bot = newBot(null);
        assertEquals(950, bot.CombatexpRate, "bots use the server's default combat XP rate");

        NPCHandler previousHandler = server.npcHandler;
        NPCHandler handler = new NPCHandler();
        server.npcHandler = handler;
        int npcIndex = NPCHandler.maxNPCs - 1;
        NPC npc = new NPC(npcIndex, 100);
        npc.absX = bot.absX + 1;
        npc.absY = bot.absY;
        npc.heightLevel = bot.heightLevel;
        npc.HP = npc.MaxHP = 100000;
        NPCHandler.npcs[npcIndex] = npc;
        bot.attacknpc = npcIndex;

        int initialAttackXp = bot.playerXP[bot.playerAttack];
        try {
            bot.CalculateMaxHit();
            assertTrue(bot.playerMaxHit >= 1, "fresh bot can deal unarmed damage");
            for (int attempt = 0; attempt < 100 && bot.playerXP[bot.playerAttack] == initialAttackXp; attempt++) {
                bot.LoopAttDelay = 0;
                bot.AttackNPC();
            }
            assertTrue(bot.playerXP[bot.playerAttack] > initialAttackXp,
                    "successful bot attacks award combat XP");
            assertTrue(bot.combatLevel > 3, "combat level increases after bot attacks");
        } finally {
            NPCHandler.npcs[npcIndex] = null;
            server.npcHandler = previousHandler;
        }
    }

    private static void testSavedStatsAreReconciledWithExperience() {
        ServerBot source = newBot(null);
        PlayerAutoSave saved = new PlayerAutoSave(source);
        saved.playerLevel = source.playerLevel.clone();
        saved.playerXP = source.playerXP.clone();
        saved.playerLevel[source.playerAttack] = 99;
        saved.playerXP[source.playerAttack] = 0;
        saved.playerLevel[source.playerHitpoints] = 99;
        saved.playerXP[source.playerHitpoints] = 1155;
        saved.currentHealth = 99;
        saved.maxHealth = 99;

        ServerBot restored = newBot(saved);
        assertEquals(1, restored.playerLevel[restored.playerAttack], "saved attack level matches XP");
        assertEquals(10, restored.maxHealth, "saved maximum hitpoints match XP");
        assertEquals(99, restored.currentHealth, "saved current hitpoints preserve normal player health");
        assertEquals(3, restored.combatLevel, "saved combat level matches XP-derived skills");
    }

    private static void testCombatLevelChangesWhenCombatExperienceIsGained() {
        ServerBot bot = newBot(null);
        int originalCombatLevel = bot.combatLevel;

        assertTrue(bot.addSkillXP(4000, bot.playerAttack), "combat XP is accepted");

        assertTrue(bot.getLevelForXP(bot.playerXP[bot.playerAttack]) > 1, "attack levels up from XP");
        assertTrue(bot.combatLevel > originalCombatLevel, "combat level increases when combat skills level up");
        assertEquals(bot.calculateCombatLevel(), bot.combatLevel, "combat level tracks XP-derived skill levels");
    }

    private static void testIncomingHitsReduceBotHealthAndCanKill() {
        ServerBot bot = newBot(null);
        bot.currentHealth = 3;
        bot.playerLevel[bot.playerHitpoints] = 3;
        bot.hitDiff = 2;
        bot.hitUpdateRequired = true;

        bot.process();

        assertEquals(1, bot.currentHealth, "incoming NPC damage reduces current hitpoints");
        assertEquals(1, bot.playerLevel[bot.playerHitpoints], "current hitpoints are reflected in the skill state");
        assertTrue(!bot.IsDead, "non-lethal incoming damage does not kill the bot");
        bot.appendHitUpdate(new stream(new byte[32]));
        assertEquals(1, bot.NewHP, "visible hit update reports the already-applied damage once");
        assertTrue(!bot.IsDead, "visible hit update does not turn a non-lethal hit into a death");

        bot.clearUpdateFlags();
        bot.currentHealth = 1;
        bot.playerLevel[bot.playerHitpoints] = 1;
        bot.hitDiff = 1;
        bot.hitUpdateRequired = true;

        bot.process();

        assertEquals(0, bot.currentHealth, "lethal NPC damage reduces health to zero");
        assertTrue(bot.IsDead, "lethal NPC damage marks the bot dead");

        bot.clearUpdateFlags();
        bot.process();

        assertTrue(!bot.IsDead, "bot leaves the dead state after the normal death flow");
        assertEquals(99, bot.currentHealth, "bot respawns with normal player hitpoints");
        assertTrue(bot.teleportToX != -1 && bot.teleportToY != -1, "normal death flow schedules a respawn teleport");
    }

    private static void testSavedEquipmentBonusesLoadAfterItemDefinitionsBecomeAvailable() {
        ServerBot source = newBot(null);
        PlayerAutoSave saved = ServerBotPersistence.snapshot(source);
        int equippedItemId = 1127;
        for (int slot = 0; slot < saved.playerEquipment.length; slot++) {
            saved.playerEquipment[slot] = -1;
            saved.playerEquipmentN[slot] = 0;
        }
        saved.playerEquipment[0] = equippedItemId;
        saved.playerEquipmentN[0] = 1;

        server.itemHandler = null;
        ServerBot bot = newBot(saved);
        assertEquals(0, sumBonuses(bot.playerBonus), "bonuses are not calculated before item definitions load");

        server.itemHandler = new ItemHandler();
        ItemList item = findItemDefinition(equippedItemId);
        assertTrue(item != null, "equipped item definition is available");
        bot.process();

        for (int bonus = 0; bonus < bot.playerBonus.length; bonus++) {
            assertEquals(item.Bonuses[bonus], bot.playerBonus[bonus],
                    "restored equipment bonus " + bonus + " is loaded");
        }
    }

    private static ItemList findItemDefinition(int itemId) {
        for (ItemList item : ItemHandler.ItemList) {
            if (item != null && item.itemId == itemId) {
                return item;
            }
        }
        return null;
    }

    private static int sumBonuses(int[] bonuses) {
        int total = 0;
        for (int bonus : bonuses) {
            total += Math.abs(bonus);
        }
        return total;
    }

    private static ServerBot newBot(PlayerAutoSave savedState) {
        return new ServerBot(1, 1, Configuration.START_LOCATION_X, Configuration.START_LOCATION_Y,
                "CombatTester", savedState);
    }

    private static void assertEquals(int expected, int actual, String message) {
        if (expected != actual) {
            throw new AssertionError(message + ": expected " + expected + " but got " + actual);
        }
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}