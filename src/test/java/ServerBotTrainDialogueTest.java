public final class ServerBotTrainDialogueTest {
    public static void main(String[] args) {
        testBotSelectsNormalTrainOption();
        testPlayersCanJoinAnOwnersTrainInstance();
    }

    private static void testBotSelectsNormalTrainOption() {
        ServerBot bot = new ServerBot(1, 1, Configuration.START_LOCATION_X,
                Configuration.START_LOCATION_Y, "TrainDialogueBot", null);
        if (!bot.executeCommand("train")) {
            throw new AssertionError("Bot did not accept the train command");
        }
        if (!(bot.getDialogue() instanceof TrainDialogue)) {
            throw new AssertionError("Train command did not open the train dialogue");
        }

        bot.process();

        if (bot.teleportToX != 3117 || bot.teleportToY != 9849) {
            throw new AssertionError("Bot did not select Normal and travel to the train area");
        }
        if (bot.getDialogue().getNext() != -1) {
            throw new AssertionError("Bot did not close the train dialogue after selecting Normal");
        }
    }

    private static void testPlayersCanJoinAnOwnersTrainInstance() {
        int sourceRegionId = 12441;
        NPCHandler previousNpcHandler = server.npcHandler;
        Player previousOwnerSlot = PlayerHandler.players[1];
        Player previousJoinerSlot = PlayerHandler.players[2];
        Player previousMissingSlot = PlayerHandler.players[3];
        Player previousLateJoinerSlot = PlayerHandler.players[4];
        ServerBot owner = new ServerBot(1, 1, Configuration.START_LOCATION_X,
                Configuration.START_LOCATION_Y, "TrainHostTest", null);
        ServerBot joiner = new ServerBot(2, 2, Configuration.START_LOCATION_X,
                Configuration.START_LOCATION_Y, "TrainGuestTest", null);
        ServerBot missingOwnerJoiner = new ServerBot(3, 3, Configuration.START_LOCATION_X,
                Configuration.START_LOCATION_Y, "TrainMissingTest", null);
        ServerBot lateJoiner = new ServerBot(4, 4, Configuration.START_LOCATION_X,
                Configuration.START_LOCATION_Y, "TrainLateGuestTest", null);
        try {
            Region.registerDynamicRegion(sourceRegionId);
            ObjectDef.loadConfig();
            server.npcHandler = new NPCHandler(false);
            PlayerHandler.players[1] = owner;
            PlayerHandler.players[2] = joiner;
            PlayerHandler.players[3] = missingOwnerJoiner;
            PlayerHandler.players[4] = lateJoiner;

            owner.start(new TrainDialogue());
            owner.getDialogue().clickButton(DialogueConstants.OPTIONS_3_2);
            int ownerDestinationX = owner.teleportToX;
            int ownerDestinationY = owner.teleportToY;
            if (ownerDestinationX < 0 || ownerDestinationY < 0) {
                throw new AssertionError("Instance option did not create an owner instance");
            }
            owner.absX = ownerDestinationX;
            owner.absY = ownerDestinationY;
            owner.teleportToX = owner.teleportToY = -1;

            joiner.start(new TrainDialogue());
            joiner.getDialogue().clickButton(DialogueConstants.OPTIONS_3_3);
            joiner.handleTrainInstanceOwnerInput(" trainhosttest ");
            if (Region2.getActiveTemplate(joiner) == null
                    || Region2.getActiveTemplate(joiner) != Region2.getActiveTemplate(owner)) {
                throw new AssertionError("Join Instance did not place the player in the owner's region copy");
            }
            if (joiner.teleportToX != ownerDestinationX || joiner.teleportToY != ownerDestinationY) {
                throw new AssertionError("Joining player was not sent to the train entry in the shared instance");
            }

            PlayerHandler.players[1] = null;
            Region2.leaveRegion(owner);
            lateJoiner.start(new TrainDialogue());
            lateJoiner.getDialogue().clickButton(DialogueConstants.OPTIONS_3_3);
            lateJoiner.handleTrainInstanceOwnerInput("TrainHostTest");
            if (Region2.getActiveTemplate(lateJoiner) != Region2.getActiveTemplate(joiner)) {
                throw new AssertionError("A player could not join the active instance after its owner left");
            }

            missingOwnerJoiner.start(new TrainDialogue());
            missingOwnerJoiner.getDialogue().clickButton(DialogueConstants.OPTIONS_3_3);
            missingOwnerJoiner.handleTrainInstanceOwnerInput("NoSuchTrainHost");
            if (missingOwnerJoiner.teleportToX != -1 || missingOwnerJoiner.teleportToY != -1) {
                throw new AssertionError("Join Instance accepted a username without an active instance");
            }
        } finally {
            Region2.leaveRegion(owner);
            Region2.leaveRegion(joiner);
            Region2.leaveRegion(missingOwnerJoiner);
            Region2.leaveRegion(lateJoiner);
            TrainInstanceManager.cleanupInactiveInstances();
            PlayerHandler.players[1] = previousOwnerSlot;
            PlayerHandler.players[2] = previousJoinerSlot;
            PlayerHandler.players[3] = previousMissingSlot;
            PlayerHandler.players[4] = previousLateJoinerSlot;
            server.npcHandler = previousNpcHandler;
            Region.unregisterDynamicRegion(sourceRegionId);
        }
    }
}