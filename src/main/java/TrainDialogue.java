public class TrainDialogue extends Dialogue {

    @Override
    public void execute () {
        switch (getNext()) {
            case 0:
                DialogueManager.sendOption(getPlayer(), "Normal", "Instance", "Join Instance");
                break;
        }
    }

    @Override
    public boolean clickButton (int id) {
        switch(id){
            case DialogueConstants.OPTIONS_3_1:
                getPlayer().sendMessage("train.noob.");
                getPlayer().teleportToX = 3117;
                getPlayer().teleportToY = 9849;
                getPlayer().heightLevel = 0;
                end();
                getPlayer().RemoveAllWindows();
                return true;
            case DialogueConstants.OPTIONS_3_2:
                TrainInstanceManager.createOrEnter(getPlayer());
                end();
                getPlayer().RemoveAllWindows();
                return true;
            case DialogueConstants.OPTIONS_3_3:
                client player = getPlayer();
                end();
                player.RemoveAllWindows();
                player.requestTrainInstanceOwnerInput();
                return true;
        }
        return false;
    }

}
