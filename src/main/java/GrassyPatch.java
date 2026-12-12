public class GrassyPatch {
    public byte stage = 0;
    long time = System.currentTimeMillis();

    public void setTime() {
        time = System.currentTimeMillis();
    }

    public boolean isRaked() {
        return stage == 3;
    }

    public void process(client player, int index) {
        if (stage == 0)
            return;
        long elapsed = (System.currentTimeMillis() - time) / 60_000;
        int grow = 1;

        if (elapsed >= grow) {
            for (int i = 0; i < elapsed / grow; i++) {
                if (stage == 0) {
                    player.getFarming().doConfig();
                    return;
                }

                stage = ((byte) (stage - 1));
                player.getFarming().doConfig();
            }
            setTime();
        }
    }

    public void click(client player, int option, int index) {
        if (option == 1)
            rake(player, index);
    }

    boolean raking = false;
    public void rake(final client p, final int index) {
        if(raking)
            return;
        if (isRaked()) {
            p.sendMessage("This plot is fully raked. Try planting a seed.");
            return;
        }
        if (!p.playerHasItem(5341)) {
            p.sendMessage("This patch needs to be raked before anything can grow in it.");
            p.sendMessage("You do not have a rake in your inventory.");
            return;
        }
        raking = true;
        if(p.playerHasWearing(11902, 1)){
            p.startAnimation(FarmingConstants.GOLDEN_RAKE);
        } else {
            p.startAnimation(FarmingConstants.RAKE);
        }
        p.setTickable((container, player1) -> {
            if (!p.playerHasItem(5341)) {
                p.sendMessage("This patch needs to be raked before anything can grow in it.");
                p.sendMessage("You do not have a rake in your inventory.");
                container.stop();
                return;
            }
            p.startAnimation(2273);
            if(container.getTicks() != 0 && container.getTicks() % (3 + misc.random4(3)) == 0) {
                setTime();
                GrassyPatch grassyPatch = GrassyPatch.this;
                grassyPatch.stage = ((byte) (grassyPatch.stage + 1));
                doConfig(p);
                p.addSkillXP(misc.random4(1) + 1, Skill.FARMING.id);
                p.addItem(6055, 1);
                if (isRaked()) {
                    p.sendMessage("Your patch is raked, no compost is required, just plant and water!");
                    p.startAnimation(65_535);
                    container.stop();
                }
            }

        });

        raking = false;
        p.startAnimation(65_535);
    }

    public static void doConfig(client player) {
        player.getFarming().doConfig();
    }

    public int getStage() {
        return stage;
    }
}

