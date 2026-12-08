public class FarmingDialogue extends Dialogue {
    @Override
    public void execute () {
        switch (getNext()) {
            case 0:
                DialogueManager.sendOption(getPlayer(), "Falador Patches", "Catherby Patches", "Ardougne Patches", "Phasmatys Patches", "More Options");
                break;
        }
    }
    @Override
    public boolean clickButton(int id) {
        switch (id) {
            case DialogueConstants.OPTIONS_5_1:
                getPlayer().teleportToX = 3053;
                getPlayer().teleportToY = 3305;
                end();
                getPlayer().RemoveAllWindows();
                return true;
            case DialogueConstants.OPTIONS_5_2:
                getPlayer().teleportToX = 2807;
                getPlayer().teleportToY = 3464;
                //getPlayer().sendMessage("This one to disabled for right now.");
                end();
                getPlayer().RemoveAllWindows();

                return true;
            case DialogueConstants.OPTIONS_5_3:
                getPlayer().teleportToX = 2664;
                getPlayer().teleportToY = 3374;
                //getPlayer().sendMessage("This one to disabled for right now.");
                end();
                getPlayer().RemoveAllWindows();

                return true;
            case DialogueConstants.OPTIONS_5_4:
                getPlayer().teleportToX = 3603;
                getPlayer().teleportToY = 3528;
                //getPlayer().sendMessage("This one to disabled for right now.");
                end();
                getPlayer().RemoveAllWindows();

                return true;
        }
        return false;

    }
}
