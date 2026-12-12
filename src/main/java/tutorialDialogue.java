
public class tutorialDialogue extends Dialogue {

    @Override
    public void execute() {
        switch (getNext()) {
            case 0:
                DialogueManager.sendNpcChat(getPlayer(), 945, Emotion.HAPPY,
                        "Welcome to OG GodzHell.",
                        "This is the West, theres some skilling",
                        "stuff here");
                setNext(1);
                break;

            case 1:
                DialogueManager.sendNpcChat(getPlayer(), 945, Emotion.HAPPY,
                        "This is the theving area",
                        "you can find it in the emote tab.",
                        "start with the general stall");
                getPlayer().movePlayer(2964, 3380, 0);
                setNext(2);
                break;

            case 2:
                DialogueManager.sendNpcChat(getPlayer(), 945, Emotion.CALM,
                        "This is the SKillz area",
                        "theres a general store here..");
                getPlayer().movePlayer(3254, 3287, 0);
                setNext(3);
                break;
            case 3:
                DialogueManager.sendNpcChat(getPlayer(), 945, Emotion.CALM,
                        "This is the Hang area",
                        "King black dragon at the portal..");
                getPlayer().movePlayer(2388, 3488, 0);
                setNext(4);
                break;

            case 4:
                DialogueManager.sendNpcChat(getPlayer(), 945, Emotion.CALM,
                        "This is the training zone",
                        "theres some barbarians, soldiers, Jogues",
                        "and a blue dragon");
                getPlayer().movePlayer(3117, 9849, 0);
                setNext(5);
                break;

            case 5:
                DialogueManager.sendNpcChat(getPlayer(), 945, Emotion.CALM,
                        "This is the Shopping zone",
                        "located at ::shops or on the emote tab.");
                getPlayer().movePlayer(3351, 3343, 0);
                setNext(255);
                break;
            case 255:
                DialogueManager.sendNpcChat(getPlayer(), 945, Emotion.CALM,
                        "This is the WC area ",
                        "located at on the emote tab.");
                getPlayer().movePlayer(2471, 3189, 0);
                setNext(256);
                break;
            case 256:
                DialogueManager.sendNpcChat(getPlayer(), 945, Emotion.CALM,
                        "This is the Rcing area ",
                        "located at Wc in the house with the portals.");
                getPlayer().movePlayer(2273, 4694, 0);
                setNext(257);
                break;
            case 257:
                DialogueManager.sendNpcChat(getPlayer(), 945, Emotion.CALM,
                        "This is the Barrows. ",
                        "located at Barrw in the emote tab.");
                getPlayer().movePlayer(3552, 9693, 0);
                setNext(258);
                break;
            case 258:
                DialogueManager.sendNpcChat(getPlayer(), 945, Emotion.CALM,
                        "This is the Edgeville. ",
                        "located at edge in the emote tab.");
                getPlayer().movePlayer(3085, 3518, 0);
                setNext(6);
                break;
            case 6:
                DialogueManager.sendOption(getPlayer(), "Normal", "Ironman", "Ultimate Ironman", "Hardcore Ironman");
                break;
            case 7:
                DialogueManager.sendNpcChat(getPlayer(), 945, Emotion.CALM,
                        "You are now a ironman");
                getPlayer().setRights(Rights.IRONMAN);
                getPlayer().requestUpdates();
                setNext(10);
                break;
            case 8:
                DialogueManager.sendNpcChat(getPlayer(), 945, Emotion.CALM,
                        "You are now a Ultimate ironman");
                getPlayer().setRights(Rights.ULTIMATE_IRONMAN);
                getPlayer().requestUpdates();
                setNext(10);
                break;
            case 9:
                DialogueManager.sendNpcChat(getPlayer(), 945, Emotion.CALM,
                        "You are now a Hardcore ironman");
                getPlayer().setRights(Rights.HARDCORE_IRONMAN);
                getPlayer().requestUpdates();
                setNext(10);
                break;
            case 10:
                DialogueManager.sendNpcChat(getPlayer(), 945, Emotion.CALM,
                        "Now that you picked your Game mode time to ", "pick your Skilling exp rate, the rates are x5, x10 x50,", "x100, x250, x500", "WHat exp Rate would you want?");
                setNext(11);
                break;
            case 11:
                DialogueManager.sendOption(getPlayer(), "x5", "x10", "x50", "x100", "Next page");
                break;
            case 12:
                DialogueManager.sendOption(getPlayer(), "x250", "x500",  "Last page");
                break;
            case 13:
                DialogueManager.sendNpcChat(getPlayer(), 945, Emotion.CALM,
                        "Okay Now that you Skilling Exp rate is "+getPlayer().expRate+",", "you will pick your combat xp rate.");
                setNext(15);
                break;
            case 15:
                DialogueManager.sendNpcChat(getPlayer(), 945, Emotion.CALM,
                        "Now that you picked your Game mode time to ", "pick your Combat exp rate, the rates are x5, x10 x50,", "x100, x250, x500", "WHat exp Rate would you want?");
                setNext(16);
                break;
            case 16:
                DialogueManager.sendOption(getPlayer(), "x5", "x10", "x50", "x100", "Next page");
                break;
            case 17:
                DialogueManager.sendOption(getPlayer(), "x250", "x500", "x1000", "Default GH XP rate",  "Last page");
                break;
            case 18:
                DialogueManager.sendNpcChat(getPlayer(), 945, Emotion.CALM,
                        "Okay Now that you Combat Exp rate is "+getPlayer().CombatexpRate+", you can now start");
                setNext(25);
                break;
            case 25:
                getPlayer().addItem(ItemIDs.BRONZE_COIN, 50000000);
                getPlayer().addItem(ItemIDs.SILVER_COIN, 50000000);
                getPlayer().addItem(ItemIDs.MANTA_RAY_NOTED, 1000);
                getPlayer().addItem(ItemIDs.GAME_BOOK, 1);
                getPlayer().starter = 1;
                getPlayer().movePlayer(3015, 3452, 0);
                getPlayer().playerintutoral = false;
                getPlayer().savemoreinfo();
                getPlayer().getPlayerSave().saveChar();
                getPlayer().RemoveAllWindows();

                end();
                break;
        }
    }
    @Override
    public boolean clickButton(int id) {
        switch(id) {
            case DialogueConstants.OPTIONS_4_1:
                DialogueManager.sendPlayerChat(getPlayer(), Emotion.CALM, "I would like to be a normal account.");
                setNext(10);
                break;
            case DialogueConstants.OPTIONS_4_2:
                DialogueManager.sendPlayerChat(getPlayer(), Emotion.CALM, "I would like to be a Ironman account.");
                setNext(7);
                break;

            case DialogueConstants.OPTIONS_4_3:
                DialogueManager.sendPlayerChat(getPlayer(), Emotion.CALM, "I would like to be a Ultimate Ironman account.");
                setNext(8);
                break;

            case DialogueConstants.OPTIONS_4_4:
                DialogueManager.sendPlayerChat(getPlayer(), Emotion.CALM, "I would like to be a Hardcore Ironman account.");
                setNext(9);
                break;
            case DialogueConstants.OPTIONS_5_1:
                if(getNext() == 11) {
                    DialogueManager.sendPlayerChat(getPlayer(), Emotion.CALM, "I would like Skilling Exp rate to be x5. please");
                    getPlayer().expRate = 5;
                    setNext(13);
                } else if(getNext() == 16) {
                    DialogueManager.sendPlayerChat(getPlayer(), Emotion.CALM, "I would like Combat Exp rate to be x5. please");
                    getPlayer().CombatexpRate = 5;
                    setNext(18);
                }else if(getNext() == 17) {
                    DialogueManager.sendPlayerChat(getPlayer(), Emotion.CALM, "I would like Combat Exp rate to be x250. please");
                    getPlayer().CombatexpRate = 250;
                    setNext(18);
                }
                break;
            case DialogueConstants.OPTIONS_5_2:
                if(getNext() == 11) {
                    DialogueManager.sendPlayerChat(getPlayer(), Emotion.CALM, "I would like Skilling Exp rate to be x10. please");
                    getPlayer().expRate = 10;
                    setNext(13);
                } else if(getNext() == 16) {
                    DialogueManager.sendPlayerChat(getPlayer(), Emotion.CALM, "I would like Combat Exp rate to be x10. please");
                    getPlayer().CombatexpRate = 10;
                    setNext(18);
                } else if(getNext() == 17) {
                    DialogueManager.sendPlayerChat(getPlayer(), Emotion.CALM, "I would like Combat Exp rate to be x500. please");
                    getPlayer().CombatexpRate = 500;
                    setNext(18);
                }
                break;
            case DialogueConstants.OPTIONS_5_3:
                if(getNext() == 11) {
                    DialogueManager.sendPlayerChat(getPlayer(), Emotion.CALM, "I would like Skilling Exp rate to be x50. please");
                    getPlayer().expRate = 50;
                    setNext(13);
                } else if(getNext() == 16) {
                    DialogueManager.sendPlayerChat(getPlayer(), Emotion.CALM, "I would like Combat Exp rate to be x50. please");
                    getPlayer().CombatexpRate = 50;
                    setNext(18);
                }else if(getNext() == 17) {
                    DialogueManager.sendPlayerChat(getPlayer(), Emotion.CALM, "I would like Combat Exp rate to be x1000. please");
                    getPlayer().CombatexpRate = 1000;
                    setNext(18);
                }
                break;
            case DialogueConstants.OPTIONS_5_4:
                if(getNext() == 11) {
                    DialogueManager.sendPlayerChat(getPlayer(), Emotion.CALM, "I would like Skilling Exp rate to be x100. please");
                    getPlayer().expRate = 100;
                    setNext(13);
                } else if(getNext() == 16) {
                    DialogueManager.sendPlayerChat(getPlayer(), Emotion.CALM, "I would like Combat Exp rate to be x100. please");
                    getPlayer().CombatexpRate = 100;
                    setNext(18);
                }else if(getNext() == 17) {
                    DialogueManager.sendPlayerChat(getPlayer(), Emotion.CALM, "I would like Combat Exp rate to be Gh Default xp. please");
                    getPlayer().CombatexpRate = 950;
                    setNext(18);
                }
                break;
            case DialogueConstants.OPTIONS_5_5:
                if(getNext() == 11) {
                    DialogueManager.sendOption(getPlayer(), "x250", "x500", "Last page");
                    setNext(12);
                } else if(getNext() == 16) {
                    DialogueManager.sendOption(getPlayer(), "x250", "x500", "x1000", "Default GH XP rate",  "Last page");
                    setNext(17);
                } else if(getNext() == 17) {
                    DialogueManager.sendOption(getPlayer(), "x5", "x10", "x50", "x100", "Next page");
                setNext(16);
            }
                break;
            case DialogueConstants.OPTIONS_3_1:
                DialogueManager.sendPlayerChat(getPlayer(), Emotion.CALM, "I would like Exp rate to be x250. please");
                getPlayer().expRate = 250;
                setNext(13);
                break;
            case DialogueConstants.OPTIONS_3_2:
                DialogueManager.sendPlayerChat(getPlayer(), Emotion.CALM, "I would like Exp rate to be x500. please");
                getPlayer().expRate = 500;
                setNext(13);
                break;
            case DialogueConstants.OPTIONS_3_3:
                DialogueManager.sendOption(getPlayer(), "x5", "x10", "x50", "x100", "Next page");
                setNext(11);
                break;
        }
        return false;
    }
}
