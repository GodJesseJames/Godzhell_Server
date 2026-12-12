/**
 *
 * @author Mack
 *
 */
public class TeleportTablets {

    public enum TabType {
        HOME(8013, Configuration.START_LOCATION_X, Configuration.START_LOCATION_Y),
        //City teleports
        VARROCK(8007, Configuration.VARROCK_X, Configuration.VARROCK_Y),
        LUMBRIDGE(8008, Configuration.LUMBY_X, Configuration.LUMBY_Y),
        FALADOR(8009, Configuration.FALADOR_X, Configuration.FALADOR_Y),
        CAMELOT(8010, Configuration.CAMELOT_X, Configuration.CAMELOT_Y),
        ARDOUGNE(8011, Configuration.ARDOUGNE_X, Configuration.ARDOUGNE_Y),
        TROLLHEIM(11747, Configuration.TROLLHEIM_X, Configuration.TROLLHEIM_Y);


        private final int tab;
        private final int x;
        private final int y;

        public int getTabId() {
            return tab;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        TabType(int tab, int x, int y) {
            this.tab = tab;
            this.x = x;
            this.y = y;
        }
    }

    /**
     * Operates the teleport tab
     *
     * @param player
     * @param item
     */
    public static void operate(final client player, int item) {
        for (TabType type : TabType.values()) {
            if (type.getTabId() == item) {
                if (System.currentTimeMillis() - player.lastTeleport < 3500)
                    return;
                if (!player.canTeleport("modern")) {
                    return;
                }
                player.teleporting = true;
                player.deleteItem(type.getTabId(), 1);
                player.lastTeleport = System.currentTimeMillis();
              //  player.startAnimation(4731);
               // player.gfx100(678);
                final int x = type.getX();
                final int y = type.getY();
                CycleEventHandler.getSingleton().addEvent(player, new CycleEvent() {

                    @Override
                    public void execute(CycleEventContainer container) {
                        player.setTeleportToX(x);
                        player.setTeleportToY(y);
                        player.heightLevel = 0;
                        player.teleporting = false;
                       // player.gfx100(-1);
                       // player.startAnimation(65535);
                        container.stop();
                    }

                }, 3);
            }
        }
    }

}
