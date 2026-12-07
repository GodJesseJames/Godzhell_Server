
import java.util.ArrayList;
import java.util.Collections;

/**
 *
 * @author Jason http://www.rune-server.org/members/jason
 * @date Sep 16, 2013
 */
public class PestControl {

    private static final Object LOBBY_EVENT_LOCK = new Object();

    private static final Object GAME_EVENT_LOCK = new Object();

    public static final Boundary GAME_BOUNDARY = new Boundary(2624, 2550, 2690, 2619);

    public static final Boundary LOBBY_BOUNDARY = new Boundary(2660, 2638, 2663, 2643);

    public static boolean gameActive, lobbyActive;

    private static int gameTime, lobbyTime, timeState;

    private static final int GAME_TIME = 300;

    private static final int PLAYERS_REQUIRED = 5;

    private static final int POINT_REWARD = 3;

    private static final int COIN_REWARD = 5000 + misc.random(30_000);

    public static final int MINIMUM_DAMAGE = 35;

    private static final ArrayList<client> lobbyMembers = new ArrayList<>();

    private static final ArrayList<client> gameMembers = new ArrayList<>();

    public static final int[][] PORTAL_DATA = {
            { 1739, 2628, 2591, 250, 0, 0 }, // portal
            { 1740, 2680, 2588, 250, 0, 0 }, // portal
            { 1741, 2669, 2570, 250, 0, 0 }, // portal
            { 1742, 2645, 2569, 250, 0, 0 }, // portal
    };

    private static int getLobbyTime() {
        return 30;
    }

    /**
     * Adds a player to the lobby area
     *
     * @param player the player to be added
     */
    public static void addToLobby(client player) {
        if (Boundary.isIn(player, GAME_BOUNDARY) || Boundary.isIn(player, LOBBY_BOUNDARY))
            return;
        if (player.combatLevel < 40) {
            player.sendMessage("You need a combat level of at least 40 to join in.");
            return;
        }
        if (!lobbyActive && lobbyMembers.size() == 0 && lobbyTime <= 0)
            createNewLobby();
        addLobbyMember(player);
        player.movePlayer(2661, 2639, 0);
        if (gameActive)
            player.sendMessage("You have joined the pest control waiting lobby. There is currently a game going on.");
        else
            player.sendMessage("You have joined the pest control waiting lobby. A new game will start shortly.");
    }

    /**
     * Removes a player from the lobby
     *
     * @param player the player to be removed
     */
    public static void removeFromLobby(client player) {
        removeLobbyMember(player);
        if (Boundary.isIn(player, LOBBY_BOUNDARY)) {
            player.movePlayer(2657, 2639, 0);
            player.sendMessage("You have left the pest control waiting lobby.");
        }
    }

    /**
     * The interface for both the lobby and the game
     *
     * @param player the player that the interface is drawn for
     * @param type the string that determines whether its for the game or the lobby
     */
    public static void drawInterface(client player, String type) {
        switch (type.toLowerCase()) {
            case "lobby":
                int minutes, seconds;
                if (gameActive) {
                    minutes = (gameTime + lobbyTime) / 60;
                    seconds = (gameTime + lobbyTime) % 60;
                } else {
                    minutes = lobbyTime / 60;
                    seconds = lobbyTime % 60;
                }
                if (seconds > 9)
                    player.sendFrame126("Next Departure: " + minutes + ":" + seconds, 18798);
                else
                    player.sendFrame126("Next Departure: " + minutes + ":0" + seconds, 18798);
                player.sendFrame126("Players Ready: " + lobbyMembers.size() + "", 18799);
                player.sendFrame126("Players Required: " + PLAYERS_REQUIRED + "", 18800);
                player.sendFrame126("Commendation Points: " + player.pcPoints + "", 18801);
                break;
            case "game":
                player.sendFrame126("@or1@Members: " + gameMembers.size(), 18806);
                player.sendFrame126("@or1@Health: " + getAllPortalHP(), 18816);
                for (int i = 0; i < PORTAL_DATA.length; i++) {
                    NPC npc = NPCHandler.getNpc(PORTAL_DATA[i][0], PORTAL_DATA[i][1], PORTAL_DATA[i][2]);

                    if (npc != null) {
                        String color = !npc.isAlive() ? "@red@" : npc.HP > 0 && npc.HP < 150 ? "@or1@" : "@gre@";
                        int hp = !npc.isAlive() ? 0 : npc.HP;
                        player.sendFrame126(color + hp, 18818 + i);
                    }
                }
                if (gameTime <= 20)
                    player.sendFrame126("@red@Time Remaining: " + gameTime, 18805);
                else if (gameTime > 20 && gameTime < 100)
                    player.sendFrame126("@or1@Time Remaining: " + gameTime, 18805);
                else
                    player.sendFrame126("@gre@Time Remaining: " + gameTime, 18805);
                break;
        }
    }

    /**
     * Destroys, or finalizes the lobby under certain circumstances that are not extracted to the method
     */
    private static void finalizeLobby() {
        lobbyTime = -1;
        lobbyActive = false;
        timeState = 0;
        lobbyMembers.clear();
        lobbyMembers.trimToSize();
    }

    /**
     * Destroys or finalizes the game under certain circumstances that are not extracted to the method
     */
    public static void finalizeGame() {
        gameTime = -1;
        gameActive = false;
        gameMembers.clear();
        gameMembers.trimToSize();
    }
    public static void refreshPlayer(client player) {
      //  player.specRestore = 120;
      //  player.specAmount = 10.0;
      //  player.addSpecialBar(player.playerEquipment[com.Ghreborn.model.entity.player.client.playerWeapon]);
        player.playerLevel[5] = player.getLevelForXP(player.playerXP[5]);
        player.setSkillLevel(5,  player.playerLevel[5], player.playerXP[5]);
    }
    public static void handleGameOutcome(boolean state) {
        if (state) {
            for (int i = 0; i < gameMembers.size(); i++) {
                if (gameMembers.get(i) != null) {
                    if (Boundary.isIn(gameMembers.get(i), GAME_BOUNDARY)) {
                        client player = gameMembers.get(i);
                        player.movePlayer(2657, 2638 + misc.random(10), 0);
                        if (player.pestControlDamage > MINIMUM_DAMAGE) {


                            int points = POINT_REWARD;
                          //  if (Wogw.PC_POINTS_TIMER > 0)
                             //   points += 5;
                            if (Configuration.BONUS_PC)
                                points += 5;

                            player.pcPoints += points;
                           // player.getEventCalendar().progress(EventChallenge.GAIN_X_PEST_CONTROL_POINTS, points);
                          //  player.getQuestTab().updateInformationTab();
                            player.sendMessage("You won! You obtain "+ points +" commendation points and " + COIN_REWARD + " coins as a bonus.");
                            player.addItem(995, COIN_REWARD);
                            refreshPlayer(player);
                        } else {
                            player.sendMessage("You won but you didn't deal enough damage on the portals.");
                            player.sendMessage("You must play your part in defeating the portals to get rewarded.");
                        }
                        refreshPlayer(player);
                    }
                }
            }
        } else {
            for (int i = 0; i < gameMembers.size(); i++) {
                if (gameMembers.get(i) != null) {
                    if (Boundary.isIn(gameMembers.get(i), GAME_BOUNDARY)) {
                        client player = gameMembers.get(i);
                        player.movePlayer(2657, 2639, 0);
                        player.sendMessage("You lost....better luck next time.");
                        refreshPlayer(player);
                    }
                }
            }
        }
    }

    /**
     * Changes all the necessary values for each variable needed for a new game
     */
    public static void createNewLobby() {
        timeState = 0;
        lobbyTime = getLobbyTime();
        lobbyActive = true;
        lobbyMembers.clear();
        lobbyMembers.trimToSize();
        lobbyCycle();
    }

    /**
     * Adds a player to the game aswell as refershes their statistics
     *
     * @param player the player
     */
    public static void addPlayerToGame(client player) {
        removeLobbyMember(player);
        addGameMember(player);
        player.pestControlDamage = 0;
        player.movePlayer(2656 + misc.random(2), 2614 - misc.random(3), 0);
        player.sendMessage("Welcome to pest control, defeat all the portals within the time frame.");
        player.playerLevel[5] = player.getLevelForXP(player.playerXP[5]);
        player.setSkillLevel(5,  player.playerLevel[5], player.playerXP[5]);
    }

    /**
     * Creates a new pest control game from the players in the lobby
     */
    public static void createNewGame() {
        killAllNpcs();
        for (int i = 0; i < PlayerHandler.players.length; i++) {
            client player = (client) PlayerHandler.players[i];
            if (player != null) {
                if (Boundary.isIn(player, LOBBY_BOUNDARY)) {
                    addPlayerToGame(player);
                }
            }
        }
        finalizeLobby();
        spawnAllNpcs();
        gameTime = GAME_TIME;
        gameActive = true;
        gameCycle();
    }

    public static int getAllPortalHP() {
        int total = 0;
        for (int i = 0; i < PORTAL_DATA.length; i++) {
            NPC npc = NPCHandler.getNpc(PORTAL_DATA[i][0], PORTAL_DATA[i][1], PORTAL_DATA[i][2]);
            if (npc == null || !npc.isAlive()) {
                continue;
            }
            total += npc.HP;
        }
        return total;
    }

    /**
     * The main cycle for the lobby that is only active when a player is in the lobby
     */
    public static void lobbyCycle() {
        CycleEventHandler.getSingleton().stopEvents(LOBBY_EVENT_LOCK);
        CycleEventHandler.getSingleton().addEvent(LOBBY_EVENT_LOCK, new CycleEvent() {

            @Override
            public void execute(CycleEventContainer container) {
                if (!lobbyActive) {
                    finalizeLobby();
                    container.stop();
                    return;
                }
                if (lobbyTime > 0) {
                    if (!gameActive) {
                        if (lobbyMembers.size() >= 2 && lobbyTime > (getLobbyTime() / 2))
                            lobbyTime = (getLobbyTime() / 3);
                    }
                    lobbyTime--;
                    if (lobbyTime <= 0) {
                        if (lobbyMembers.size() < PLAYERS_REQUIRED) {
                            if (timeState == 0)
                                lobbyTime = (getLobbyTime() / 2);
                            else if (timeState == 1)
                                lobbyTime = (getLobbyTime() / 3);
                            else if (timeState == 2)
                                lobbyTime = (getLobbyTime() / 4);
                            else {
                                lobbyTime = getLobbyTime();
                                timeState = 0;
                            }
                            sendLobbyMessage("There is not enough players to start a new game, you need at least " + PLAYERS_REQUIRED + " players.");
                            timeState++;
                            container.stop();
                            lobbyCycle();
                            return;
                        }
                        if (gameActive) {
                            lobbyTime = getLobbyTime();
                            sendLobbyMessage("Game is still active, timer restarted.");
                            container.stop();
                            lobbyCycle();
                            return;
                        }
                        createNewGame();
                        container.stop();
                        return;
                    }
                }
                if (lobbyMembers.size() == 0) {
                    finalizeLobby();
                    container.stop();
                    return;
                }
            }

        }, 2);
    }

    /**
     * The main game cycle meant to handle operations that include the players within the pest control minigame
     */
    public static void gameCycle() {
        CycleEventHandler.getSingleton().stopEvents(GAME_EVENT_LOCK);
        CycleEventHandler.getSingleton().addEvent(GAME_EVENT_LOCK, new CycleEvent() {

            @Override
            public void execute(CycleEventContainer container) {
                if (!gameActive || gameMembers.size() == 0) {
                    container.stop();
                    finalizeGame();
                    return;
                }
                if (gameTime > 0) {
                    gameTime--;
                    if (getAllPortalHP() == 0) {
                        container.stop();
                        handleGameOutcome(true);
                        finalizeGame();
                        return;
                    }
                    if (gameTime <= 0) {
                        container.stop();
                        handleGameOutcome(false);
                        finalizeGame();
                        return;
                    }
                }
            }

        }, 2);
    }

    /**
     * Sending the message to each of the lobby members
     *
     * @param string the message
     */
    private static void sendLobbyMessage(String string) {
        for (client p : lobbyMembers)
            if (p != null)
                if (Boundary.isIn(p, LOBBY_BOUNDARY))
                    p.sendMessage(string);
    }

    /**
     * Adds the player to the lobby in LILO order
     *
     * @param player the player
     */
    private static void addLobbyMember(client player) {
        if (player == null)
            return;
        lobbyMembers.remove(player);
        lobbyMembers.add(player);
        lobbyMembers.trimToSize();
    }

    /**
     * Removes a member from the lobby
     *
     * @param player the player
     */
    private static void removeLobbyMember(client player) {
        lobbyMembers.removeAll(Collections.singleton(null));
        if (player == null)
            return;
        lobbyMembers.remove(player);
        lobbyMembers.trimToSize();
    }

    /**
     * Adds a member to the game
     *
     * @param player the player
     */
    private static void addGameMember(client player) {
        if (player == null)
            return;
        gameMembers.remove(player);
        gameMembers.add(player);
        gameMembers.trimToSize();
    }

    /**
     * Remoes a member from the gameMembers ArrayList
     *
     * @param player the player to be removed
     */
    public static void removeGameMember(client player) {
        gameMembers.removeAll(Collections.singleton(null));
        if (player == null)
            return;
        gameMembers.remove(player);
        gameMembers.trimToSize();
    }

    public static void spawnAllNpcs() {
        int increase = gameMembers.size() * 25;
        for (int i = 0; i < PORTAL_DATA.length; i++) {
            server.npcHandler.newNPC(PORTAL_DATA[i][0], PORTAL_DATA[i][1], PORTAL_DATA[i][2], 0, 0, 0, 0, 0, 0, PORTAL_DATA[i][3] + increase, false);
        }
    }

    public static void killAllNpcs() {
        for (int i = 0; i < PORTAL_DATA.length; i++) {
            NPC npc = NPCHandler.getNpc(PORTAL_DATA[i][0]);
            if (npc != null) {
                NPCHandler.npcs[npc.npcType].DeadApply = true;
                NPCHandler.npcs[npc.npcType].updateRequired = true;
                NPCHandler.npcs[npc.npcType] = null;
            }
        }
    }
}