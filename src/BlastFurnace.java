/**
 * Made by GodJesseJames aka Sgsrocks
 */
public class BlastFurnace {
    private  client player;

    public BlastFurnace(client player) {
        this.player = player;
    }

    //bar values
    public int bronze_bar_Amount;
    public int iron_bar_Amount;
    public int steel_bar_Amount;
    public int mithril_bar_Amount;
    public int adamaninte_bar_Amount;
    public int runite_bar_Amount;
    public int gold_bar_Amount;
    public int sliver_bar_Amount;
    //coalAmount value
    public int coal_Amount;
    public int copper_ore_Amount;
    public int tin_ore_Amount;
    public int iron_ore_Amount;
    public int mithril_ore_Amount;
    public int adamite_ore_Amount;
    public int runite_ore_Amount;
    public int sliver_ore_Amount;
    public int gold_ore_Amount;
    public boolean pedelingdone;
    public static boolean donePumping;
    public boolean isHeated;
    public  boolean isCooled;
    public static int heatlevel;
    public static int cokeLevel;
    public static int cokeAmount;
    public  int cofferCoinAmount;
    private static int cofferTickCounter = 0;

    public void OpenBarInterface(){
        blastvatbits();
        player.showInterface(14458);
    }
    public void startBelt(client player){

                if (Boundary.isIn(player, Boundary.blastf)) {
                    player.objectAnim(1945, 4965, BlastFurnaceConfig.drive_belt_animation, 10, 0);
                    player.objectAnim(1944, 4965, BlastFurnaceConfig.drive_belt_animation, 10, 0);
                    player.objectAnim(1943, 4965, BlastFurnaceConfig.belt_Animation, 10, 0);
                    player.objectAnim(1943, 4966, BlastFurnaceConfig.belt_Animation, 10, 0);
                    player.objectAnim(1943, 4967, BlastFurnaceConfig.belt_Animation, 10, 0);
                    player.objectAnim(1944, 4967, BlastFurnaceConfig.drive_belt_animation, 10, 0);
                    player.objectAnim(1945, 4967, BlastFurnaceConfig.drive_belt_animation, 10, 0);
                    player.objectAnim(1945, 4966, BlastFurnaceConfig.drive_belt_animation, 10, 0);
                }
    }
    public void stopBelt(client player){
                if (Boundary.isIn(player, Boundary.blastf)) {
                    player.objectAnim(1944, 4965, BlastFurnaceConfig.stop_drive_belt_animation, 10, 0);
                    player.objectAnim(1945, 4965, BlastFurnaceConfig.stop_drive_belt_animation, 10, 0);
                    player.objectAnim(1943, 4965, BlastFurnaceConfig.stop_belt_Animation, 10, 0);
                    player.objectAnim(1943, 4966, BlastFurnaceConfig.stop_belt_Animation, 10, 0);
                    player.objectAnim(1943, 4967, BlastFurnaceConfig.stop_belt_Animation, 10, 0);
                    player.objectAnim(1944, 4967, BlastFurnaceConfig.stop_drive_belt_animation, 10, 0);
                    player.objectAnim(1945, 4967, BlastFurnaceConfig.stop_drive_belt_animation, 10, 0);
                    player.objectAnim(1945, 4966, BlastFurnaceConfig.stop_drive_belt_animation, 10, 0);
                }
    }
    public void blastvatbits(){
        if((player.getBlastFurnace().bronze_bar_Amount >= 1 || player.getBlastFurnace().iron_bar_Amount >= 1
                || player.getBlastFurnace().steel_bar_Amount >= 1 || player.getBlastFurnace().mithril_bar_Amount >= 1
                || player.getBlastFurnace().adamaninte_bar_Amount >= 1 || player.getBlastFurnace().sliver_bar_Amount >= 1
                || player.getBlastFurnace().gold_bar_Amount >= 1 || player.getBlastFurnace().runite_bar_Amount >= 1) && (player.getBlastFurnace().isHeated || !player.getBlastFurnace().isCooled)){
            player.sendConfig(VarBitDefinitions.get(BlastFurnaceConfig.dispenser_varbit).configID, VarBitDefinitions.get(BlastFurnaceConfig.dispenser_varbit).setBit(BlastFurnaceConfig.dispenser_varbit,2));
        } else if(player.getBlastFurnace().bronze_bar_Amount >= 1 || player.getBlastFurnace().iron_bar_Amount >= 1
                || player.getBlastFurnace().steel_bar_Amount >= 1 || player.getBlastFurnace().mithril_bar_Amount >= 1
                || player.getBlastFurnace().adamaninte_bar_Amount >= 1 || player.getBlastFurnace().sliver_bar_Amount >= 1
                || player.getBlastFurnace().gold_bar_Amount >= 1 || player.getBlastFurnace().runite_bar_Amount >= 1 && (!player.getBlastFurnace().isHeated || player.getBlastFurnace().isCooled)){
            player.sendConfig(VarBitDefinitions.get(BlastFurnaceConfig.dispenser_varbit).configID, VarBitDefinitions.get(BlastFurnaceConfig.dispenser_varbit).setBit(BlastFurnaceConfig.dispenser_varbit,3));
        }  else {
            player.sendConfig(VarBitDefinitions.get(BlastFurnaceConfig.dispenser_varbit).configID, VarBitDefinitions.get(BlastFurnaceConfig.dispenser_varbit).setBit(BlastFurnaceConfig.dispenser_varbit,0));
        }
        player.sendConfig(545,
                (bronze_bar_Amount << 32)//bronze_bar_Amount
                        + (mithril_bar_Amount << 24)//mithril_bar_Amount
                        + (steel_bar_Amount << 16)
                        + (iron_bar_Amount << 8));
        player.sendConfig(546,
                (adamaninte_bar_Amount << 32)
                        + (sliver_bar_Amount << 24)
                        + (gold_bar_Amount << 16)
                        + (runite_bar_Amount << 8));
        player.sendConfig(547, coal_Amount);
        if (cokeLevel == 0){
            player.makeGlobalObject(1948, 4963,9085, 0, 10);
        }
        if(cokeAmount > 4) {
            if (cokeLevel == 1) {
                player.makeGlobalObject(1948, 4963,9086, 0, 10);
              
            } else if (cokeLevel == 2) {
                player.makeGlobalObject(1948, 4963,9087, 0, 10);
            }
        }
    }
    public void put_ore(){
        for(final BlastfurnaceData bd : BlastfurnaceData.values()) {
            int amount2 = player.getItemAmount(bd.getItemId());
            if(player.playerHasItem(bd.getItemId(), amount2)) {
                if (bd.equals(BlastfurnaceData.TIN)) {
                    if (player.playerLevel[player.playerSmithing] >= bd.getLevel()) {
                        if (player.getBlastFurnace().tin_ore_Amount >= 0 && player.getBlastFurnace().tin_ore_Amount < 28) {
                            int amount = player.getItemAmount(bd.getItemId());
                            player.deleteItem2(bd.getItemId(), amount);
                            player.getBlastFurnace().tin_ore_Amount += amount;
                            for (int i = 0; i < amount; i++) {
       //                                                         server.npcHandler.newNPC(                          bd.getNpcId(),
//                                        1942,
//                                        4966,
//                                        0,
//                                        0,
//                                        0,
//                                        0,
//                                        0,
//                                        1,
//                                        server.npcHandler.GetNpcListHP( bd.getNpcId()),
//                                        false
//                                );
                            }
                        } else if (player.getBlastFurnace().tin_ore_Amount >= 28) {
                            player.sendMessage("You can't put more ore in.");
                        }
                    } else {
                        player.sendMessage("You need a Smithing level of " + bd.getLevel() + " to smelt " + player.getItemName(bd.getItemId()));
                    }
                } else if (bd.equals(BlastfurnaceData.COPPER)) {
                    if (player.playerLevel[player.playerSmithing] >= bd.getLevel()) {
                        if (player.getBlastFurnace().copper_ore_Amount >= 0 && player.getBlastFurnace().copper_ore_Amount < 28) {
                            int amount = player.getItemAmount(bd.getItemId());
                            player.deleteItem2(bd.getItemId(), amount);
                            player.getBlastFurnace().copper_ore_Amount += amount;
                            for (int i = 0; i < amount; i++) {
       //                                                         server.npcHandler.newNPC(                          bd.getNpcId(),
//                                        1942,
//                                        4966,
//                                        0,
//                                        0,
//                                        0,
//                                        0,
//                                        0,
//                                        1,
//                                        server.npcHandler.GetNpcListHP( bd.getNpcId()),
//                                        false
//                                );
                            }
                        } else if (player.getBlastFurnace().copper_ore_Amount > 28) {
                            player.sendMessage("You can't put more ore in.");
                        }
                    } else {
                        if(player.playerHasItem(bd.getItemId())) {
                            player.sendMessage("You need a Smithing level of " + bd.getLevel() + " to smelt  " + player.getItemName(bd.getItemId()));
                        }
                    }
                } else if (bd.equals(BlastfurnaceData.IRON)) {
                    if (player.playerLevel[player.playerSmithing] >= bd.getLevel()) {
                        if (player.getBlastFurnace().iron_ore_Amount >= 0 && player.getBlastFurnace().iron_ore_Amount < 28) {
                            int amount = player.getItemAmount(bd.getItemId());
                            player.deleteItem2(bd.getItemId(), amount);
                            player.getBlastFurnace().iron_ore_Amount += amount;
                            for (int i = 0; i < amount; i++) {
       //                                                         server.npcHandler.newNPC(                          bd.getNpcId(),
//                                        1942,
//                                        4966,
//                                        0,
//                                        0,
//                                        0,
//                                        0,
//                                        0,
//                                        1,
//                                        server.npcHandler.GetNpcListHP( bd.getNpcId()),
//                                        false
//                                );
                            }
                        } else  if (player.getBlastFurnace().iron_ore_Amount > 28) {
                            player.sendMessage("You can't put more ore in.");
                        }
                    } else {
                        if(player.playerHasItem(bd.getItemId())) {
                            player.sendMessage("You need a Smithing level of " + bd.getLevel() + " to smelt  " + player.getItemName(bd.getItemId()));
                        }
                    }
                } else if (bd.equals(BlastfurnaceData.MITHRIL)) {
                    if (player.playerLevel[player.playerSmithing] >= bd.getLevel()) {
                        if (player.getBlastFurnace().mithril_ore_Amount >= 0 && player.getBlastFurnace().mithril_ore_Amount < 28) {
                            int amount = player.getItemAmount(bd.getItemId());
                            player.deleteItem2(bd.getItemId(), amount);
                            player.getBlastFurnace().mithril_ore_Amount += amount;
                            for (int i = 0; i < amount; i++) {
                                server.npcHandler.newNPC(                          bd.getNpcId(),
                                        1942,
                                        4966,
                                        0,
                                        0,
                                        0,
                                        0,
                                        0,
                                        1,
                                        server.npcHandler.GetNpcListHP( bd.getNpcId()),
                                        false
                                );
                            }
                        } else   if (player.getBlastFurnace().mithril_ore_Amount > 28) {
                            player.sendMessage("You can't put more ore in.");
                        }
                    } else {
                        if(player.playerHasItem(bd.getItemId())) {
                            player.sendMessage("You need a Smithing level of " + bd.getLevel() + " to smelt  " + player.getItemName(bd.getItemId()));
                        }

                    }
                } else if (bd.equals(BlastfurnaceData.ADAMANTITE)) {
                    if (player.playerLevel[player.playerSmithing] >= bd.getLevel()) {
                        if (player.getBlastFurnace().adamite_ore_Amount >= 0 && player.getBlastFurnace().adamite_ore_Amount < 28) {
                            int amount = player.getItemAmount(bd.getItemId());
                            player.deleteItem2(bd.getItemId(), amount);
                            player.getBlastFurnace().adamite_ore_Amount += amount;
                            for (int i = 0; i < amount; i++) {
       //                                                         server.npcHandler.newNPC(                          bd.getNpcId(),
//                                        1942,
//                                        4966,
//                                        0,
//                                        0,
//                                        0,
//                                        0,
//                                        0,
//                                        1,
//                                        server.npcHandler.GetNpcListHP( bd.getNpcId()),
//                                        false
//                                );
                            }
                        } else  if (player.getBlastFurnace().adamite_ore_Amount > 28) {
                            player.sendMessage("You can't put more ore in.");
                        }
                    } else {
                        if(player.playerHasItem(bd.getItemId())) {
                            player.sendMessage("You need a Smithing level of " + bd.getLevel() + " to smelt  " + player.getItemName(bd.getItemId()));
                        }
                    }
                } else if (bd.equals(BlastfurnaceData.RUNITE)) {
                    if (player.playerLevel[player.playerSmithing] >= bd.getLevel()) {
                        if (player.getBlastFurnace().runite_ore_Amount >= 0 && player.getBlastFurnace().runite_ore_Amount < 28) {
                            int amount = player.getItemAmount(bd.getItemId());
                            player.deleteItem2(bd.getItemId(), amount);
                            player.getBlastFurnace().runite_ore_Amount += amount;
                            for (int i = 0; i < amount; i++) {
       //                                                         server.npcHandler.newNPC(                          bd.getNpcId(),
//                                        1942,
//                                        4966,
//                                        0,
//                                        0,
//                                        0,
//                                        0,
//                                        0,
//                                        1,
//                                        server.npcHandler.GetNpcListHP( bd.getNpcId()),
//                                        false
//                                );
                            }
                        } else  if (player.getBlastFurnace().runite_ore_Amount > 28) {
                            player.sendMessage("You can't put more ore in.");
                        }
                    } else {
                        if(player.playerHasItem(bd.getItemId())) {
                            player.sendMessage("You need a Smithing level of " + bd.getLevel() + " to smelt  " + player.getItemName(bd.getItemId()));
                        }
                    }
                } else if (bd.equals(BlastfurnaceData.GOLD)) {
                    if (player.playerLevel[player.playerSmithing] >= bd.getLevel()) {
                        if (player.getBlastFurnace().gold_ore_Amount >= 0 && player.getBlastFurnace().gold_ore_Amount < 28) {
                            int amount = player.getItemAmount(bd.getItemId());
                            player.deleteItem2(bd.getItemId(), amount);
                            player.getBlastFurnace().gold_ore_Amount += amount;
                            for (int i = 0; i < amount; i++) {
       //                                                         server.npcHandler.newNPC(                          bd.getNpcId(),
//                                        1942,
//                                        4966,
//                                        0,
//                                        0,
//                                        0,
//                                        0,
//                                        0,
//                                        1,
//                                        server.npcHandler.GetNpcListHP( bd.getNpcId()),
//                                        false
//                                );
                            }
                        } else  if (player.getBlastFurnace().gold_ore_Amount > 28) {
                            player.sendMessage("You can't put more ore in.");
                        }
                    } else {
                        if(player.playerHasItem(bd.getItemId())) {
                            player.sendMessage("You need a Smithing level of " + bd.getLevel() + " to smelt  " + player.getItemName(bd.getItemId()));
                        }
                    }
                } else if (bd.equals(BlastfurnaceData.SILVER)) {
                    if (player.playerLevel[player.playerSmithing] >= bd.getLevel()) {
                        if (player.getBlastFurnace().sliver_ore_Amount >= 0 && player.getBlastFurnace().sliver_ore_Amount < 28) {
                            int amount = player.getItemAmount(bd.getItemId());
                            player.deleteItem2(bd.getItemId(), amount);
                            player.getBlastFurnace().sliver_ore_Amount += amount;
                            for (int i = 0; i < amount; i++) {
       //                                                         server.npcHandler.newNPC(                          bd.getNpcId(),
//                                        1942,
//                                        4966,
//                                        0,
//                                        0,
//                                        0,
//                                        0,
//                                        0,
//                                        1,
//                                        server.npcHandler.GetNpcListHP( bd.getNpcId()),
//                                        false
//                                );
                            }
                        }else  if (player.getBlastFurnace().sliver_ore_Amount > 28) {
                            player.sendMessage("You can't put more ore in.");
                        }
                    } else {
                        if(player.playerHasItem(bd.getItemId())) {
                            player.sendMessage("You need a Smithing level of " + bd.getLevel() + " to smelt  " + player.getItemName(bd.getItemId()));
                        }
                    }
                } else if (bd.equals(BlastfurnaceData.COAL)) {
                    if (player.playerLevel[player.playerSmithing] >= bd.getLevel()) {
                        if (player.getBlastFurnace().coal_Amount >= 254) {
                            player.sendMessage("You can't put more coal in.");
                            return;
                        }
                        int amount = player.getItemAmount(bd.getItemId());
                        player.deleteItem2(bd.getItemId(), amount);
                        player.getBlastFurnace().coal_Amount += amount;
                        for (int i = 0; i < amount; i++) {
//                                                         server.npcHandler.newNPC(                          bd.getNpcId(),
//                                        1942,
//                                        4966,
//                                        0,
//                                        0,
//                                        0,
//                                        0,
//                                        0,
//                                        1,
//                                        server.npcHandler.GetNpcListHP( bd.getNpcId()),
//                                        false
//                                );
                        }
                    } else {
                        if(player.playerHasItem(bd.getItemId())) {
                            player.sendMessage("You need a Smithing level of " + bd.getLevel() + " to smelt  " + player.getItemName(bd.getItemId()));
                        }
                    }
                }
            }
        }
    }
    public static void handleXp(client c) {
        if (c.getBlastFurnace().copper_ore_Amount > 0 && c.getBlastFurnace().tin_ore_Amount > 0) {
            c.addSkillXP(6 * c.getBlastFurnace().copper_ore_Amount, c.playerSmithing);
        } else if (c.getBlastFurnace().iron_ore_Amount > 0 && c.getBlastFurnace().coal_Amount >= 1) {
            c.addSkillXP(17 * c.getBlastFurnace().iron_ore_Amount, c.playerSmithing);
        } else if(c.getBlastFurnace().iron_ore_Amount > 0){
            c.addSkillXP(12 * c.getBlastFurnace().iron_ore_Amount, c.playerSmithing);
        } else if(c.getBlastFurnace().mithril_ore_Amount > 0  && c.getBlastFurnace().coal_Amount >= 2){
            c.addSkillXP(30 * c.getBlastFurnace().mithril_ore_Amount, c.playerSmithing);
        } else if(c.getBlastFurnace().adamite_ore_Amount > 0 && c.getBlastFurnace().coal_Amount >= 3){
            c.addSkillXP(37 * c.getBlastFurnace().adamite_ore_Amount, c.playerSmithing);
        } else if(c.getBlastFurnace().runite_ore_Amount > 0 && c.getBlastFurnace().coal_Amount >= 4){
            c.addSkillXP(50 * c.getBlastFurnace().runite_ore_Amount, c.playerSmithing);
        } else if(c.getBlastFurnace().gold_ore_Amount > 0){
            c.addSkillXP(22 * c.getBlastFurnace().gold_ore_Amount, c.playerSmithing);
        } else if(c.getBlastFurnace().sliver_ore_Amount > 0){
            c.addSkillXP(13 * c.getBlastFurnace().sliver_ore_Amount, c.playerSmithing);
        }
    }
    public static void processtick() {
        cofferTickCounter++;
        if (cofferTickCounter >= 1000) {
            cofferTickCounter = 0;
            for (int i = 0; i < PlayerHandler.maxPlayers; i++) {
                client p = (client) server.playerHandler.players[i];
                if (p == null) continue;
                if (Boundary.isIn(p, Boundary.blastf)) {
                    if (p.getBlastFurnace().cofferCoinAmount > 0) {
                        p.getBlastFurnace().cofferCoinAmount  -= 1250;
                        if (p.getBlastFurnace().cofferCoinAmount  < 0) {
                            p.getBlastFurnace().cofferCoinAmount  = 0;
                        }
                    }
                }
            }
        }
        if (heatlevel > 101) {
            heatlevel = 101;
        }
        if (heatlevel < 0) {
            heatlevel = 0;
        }
        if (cokeLevel >= 1 && donePumping) {
            heatlevel -= 1;
        }
        for (int i = 0; i < PlayerHandler.maxPlayers; i++) {
            client p = (client) server.playerHandler.players[i];
            if (p == null) continue;
            if (Boundary.isIn(p, Boundary.blastf)) {
                if (heatlevel >= 1) {
                    p.sendInterfaceAnimation(14599, 2451 + heatlevel);
                } else if(heatlevel == 0){
                    p.sendInterfaceAnimation(14599, 2452);
                }
            }
        }
        if(cokeAmount < 1) {
            cokeLevel = 0;
        } else if(cokeAmount > 4 && cokeAmount < 9){
            cokeLevel = 1;
        } else if(cokeAmount > 10 && cokeAmount < 14){
            cokeLevel = 2;
        }
        if(cokeAmount > 14){
            cokeAmount = 14;
        }
        if (heatlevel >= 50 && heatlevel <= 67) {
            for (int i = 0; i < PlayerHandler.maxPlayers; i++) {
                client p = (client) server.playerHandler.players[i];
                if (p == null) continue;
                if (Boundary.isIn(p, Boundary.blastf)) {
                    if(p.getBlastFurnace().copper_ore_Amount > 0 || p.getBlastFurnace().tin_ore_Amount > 0 || p.getBlastFurnace().iron_ore_Amount > 0 || p.getBlastFurnace().mithril_ore_Amount  > 0 || p.getBlastFurnace().adamite_ore_Amount > 0 || p.getBlastFurnace().runite_ore_Amount > 0 || p.getBlastFurnace().gold_ore_Amount > 0 || p.getBlastFurnace().sliver_ore_Amount > 0) {
                        p.getBlastFurnace().isHeated = true;
                    }
                    p.getBlastFurnace().blastvatbits();
                    BlastFurnace.handleXp(p);
                    while (p.getBlastFurnace().copper_ore_Amount > 0 && p.getBlastFurnace().tin_ore_Amount > 0) {
                        p.getBlastFurnace().copper_ore_Amount--;
                        p.getBlastFurnace().tin_ore_Amount--;
                        p.getBlastFurnace().bronze_bar_Amount++;
                    }
                    while (p.getBlastFurnace().iron_ore_Amount > 0 && p.getBlastFurnace().coal_Amount >= 1) {
                        p.getBlastFurnace().iron_ore_Amount--;
                        p.getBlastFurnace().coal_Amount--;
                        p.getBlastFurnace().steel_bar_Amount++;
                    }
                    while (p.getBlastFurnace().iron_ore_Amount > 0) {
                        p.getBlastFurnace().iron_ore_Amount--;
                        p.getBlastFurnace().iron_bar_Amount++;
                    }
                    while (p.getBlastFurnace().mithril_ore_Amount > 0 && p.getBlastFurnace().coal_Amount >= 2) {
                        p.getBlastFurnace().mithril_ore_Amount--;
                        p.getBlastFurnace().coal_Amount -= 2;
                        p.getBlastFurnace().mithril_bar_Amount++;
                    }
                    while (p.getBlastFurnace().adamite_ore_Amount > 0 && p.getBlastFurnace().coal_Amount >= 3) {
                        p.getBlastFurnace().adamite_ore_Amount--;
                        p.getBlastFurnace().coal_Amount -= 3;
                        p.getBlastFurnace().adamaninte_bar_Amount++;
                    }
                    while (p.getBlastFurnace().runite_ore_Amount > 0 && p.getBlastFurnace().coal_Amount >= 4) {
                        p.getBlastFurnace().runite_ore_Amount--;
                        p.getBlastFurnace().coal_Amount -= 4;
                        p.getBlastFurnace().runite_bar_Amount++;
                    }
                    while (p.getBlastFurnace().gold_ore_Amount > 0) {
                        p.getBlastFurnace().gold_ore_Amount--;
                        p.getBlastFurnace().gold_bar_Amount++;
                    }
                    while (p.getBlastFurnace().sliver_ore_Amount > 0) {
                        p.getBlastFurnace().sliver_ore_Amount--;
                        p.getBlastFurnace().sliver_bar_Amount++;
                    }
                }
            }
        }
    }
    public void startpumping(client player){
        if (player.playerLevel[player.playerStrength] >= 30) {
            player.movePlayer(1950, 4961, 0);
            player.viewTo(1949, 4961);
            player.startAnimation(2432);
            donePumping = false;
            CycleEventHandler.getSingleton().addEvent(player, new CycleEvent() {
                @Override
                public void execute(CycleEventContainer container) {
                    if(heatlevel >= 100){
                        player.movePlayer(1951, 4961, 0);
                        //player.appendDamage(7, Hitmark.HIT);
                        //player.stopAnimation();
                        container.stop();
                    }
                    if(donePumping){
                         player.movePlayer(1951, 4961, 0);
                        container.stop();
                    }
                    if(cokeAmount >= 4) {
                        heatlevel += 1;
                        if (heatlevel % 20 == 0 && heatlevel >= 35) {
                            cokeAmount -= 1;
                            player.getBlastFurnace().blastvatbits();
                        }
                    }
                    player.addSkillXP(1, player.playerStrength);
                }
            }, 1);
        } else {
            player.sendMessage("You need a Strength level of 30 to pump this.");
        }
    }
    public void startpedal(client player){
        try {
            if (player.playerLevel[player.playerAgility] >= 30) {
                player.movePlayer(1947, 4966, 0);
                player.viewTo(1945, 4966);
                player.startAnimation(2433);
                pedelingdone = true;
                startBelt(player);
                CycleEventHandler.getSingleton().addEvent(player, new CycleEvent() {
                    @Override
                    public void execute(CycleEventContainer container) {
                        if (player.playerEnergy <= 0) {
                           //  player.movePlayer(1948, 4966, 0);
                       //   player.viewTo(1947, 4966);
                           // player.stopAnimation();
                            stopBelt(player);
                            container.stop();
                        }
                        if (!pedelingdone) {
                         //   player.movePlayer(1948, 4966, 0);
                          //  player.viewTo(1947, 4966);
                            stopBelt(player);
                            container.stop();
                        }
                        for (final BlastfurnaceData bd : BlastfurnaceData.values()) {
                            NPC npcs = NPCHandler.getNpc(bd.getNpcId());
                            if (npcs == null) {
                                continue;
                            }
                            int targetX = 1942;
                            int targetY = 4964;

                            if (npcs.absX < targetX) {
                                npcs.moveX = 1;
                            } else if (npcs.absX > targetX) {
                                npcs.moveX = -1;
                            } else {
                                npcs.moveX = 0;
                            }

                            if (npcs.absY < targetY) {
                                npcs.moveY = 1;
                            } else if (npcs.absY > targetY) {
                                npcs.moveY = -1;
                            } else {
                                npcs.moveY = 0;
                            }

                            npcs.updateRequired = true;
                            npcs.dirUpdateRequired = true;

                            if (npcs.absX == npcs.absX && npcs.absY == npcs.absY) {
                                NPCHandler.despawn(npcs.npcType, npcs.heightLevel);
                            }
                        }
                        player.addSkillXP(1, player.playerAgility);
                        //player.setRunEnergy(player.getRunEnergy() - 1, true);
                    }
                }, 1);
            } else {
                player.sendMessage("You need a Agility level of 30 to pedal this.");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    public static boolean clickButton(client c, int actionButtonId) {
        switch (actionButtonId) {
            case 56232:
                if(c.freeSlots() >= 1){
                    if(c.getBlastFurnace().bronze_bar_Amount >= 1){
                        c.getBlastFurnace().bronze_bar_Amount--;
                        c.addItem(2_349, 1);
                        c.getBlastFurnace().blastvatbits();
                        if(c.isWearingItem(1_580)){
                            if( c.getBlastFurnace().isHeated) {
                                c.getBlastFurnace().isHeated = false;
                            }
                        }
                    }
                }
                break;
            case 56223:
                if(c.getBlastFurnace().bronze_bar_Amount >= 1){
                    if(c.freeSlots() <= c.getBlastFurnace().bronze_bar_Amount){
                        int amount = c.freeSlots();
                        c.getBlastFurnace().bronze_bar_Amount -= amount;
                        c.addItem(2_349, amount);
                        c.getBlastFurnace().blastvatbits();
                        if(c.isWearingItem(1_580)){
                            if( c.getBlastFurnace().isHeated) {
                                c.getBlastFurnace().isHeated = false;
                            }
                        }
                    } else {
                        int amount = c.getBlastFurnace().bronze_bar_Amount;
                        c.getBlastFurnace().bronze_bar_Amount -= amount;
                        c.addItem(2_349, amount);
                        c.getBlastFurnace().blastvatbits();
                        if(c.isWearingItem(1_580)){
                            if( c.getBlastFurnace().isHeated) {
                                c.getBlastFurnace().isHeated = false;
                            }
                        }
                    }
                }
                break;
            case 56233:
                if(c.freeSlots() >= 1){
                    if(c.getBlastFurnace().iron_bar_Amount >= 1){
                        c.getBlastFurnace().iron_bar_Amount--;
                        c.addItem(2_351, 1);
                        c.getBlastFurnace().blastvatbits();
                        if(c.isWearingItem(1_580)){
                            if( c.getBlastFurnace().isHeated) {
                                c.getBlastFurnace().isHeated = false;
                            }
                        }
                    }
                }
                break;
            case 56224:
                if(c.getBlastFurnace().iron_bar_Amount >= 1){
                    if(c.freeSlots() <= c.getBlastFurnace().iron_bar_Amount){
                        int amount = c.freeSlots();
                        c.getBlastFurnace().iron_bar_Amount -= amount;
                        c.addItem(2_351, amount);
                        c.getBlastFurnace().blastvatbits();
                        if(c.isWearingItem(1_580)){
                            if( c.getBlastFurnace().isHeated) {
                                c.getBlastFurnace().isHeated = false;
                            }
                        }
                    } else {
                        int amount = c.getBlastFurnace().iron_bar_Amount;
                        c.getBlastFurnace().iron_bar_Amount -= amount;
                        c.addItem(2_351, amount);
                        c.getBlastFurnace().blastvatbits();
                        if(c.isWearingItem(1_580)){
                            if( c.getBlastFurnace().isHeated) {
                                c.getBlastFurnace().isHeated = false;
                            }
                        }
                    }
                }
                break;
            case 56234:
                if(c.freeSlots() >= 1){
                    if(c.getBlastFurnace().steel_bar_Amount >= 1){
                        c.getBlastFurnace().steel_bar_Amount--;
                        c.addItem(2_353, 1);
                        c.getBlastFurnace().blastvatbits();
                        if(c.isWearingItem(1_580)){
                            if( c.getBlastFurnace().isHeated) {
                                c.getBlastFurnace().isHeated = false;
                            }
                        }
                    }
                }
                break;
            case 56225:
                if(c.getBlastFurnace().steel_bar_Amount >= 1){
                    if(c.freeSlots() <= c.getBlastFurnace().steel_bar_Amount){
                        int amount = c.freeSlots();
                        c.getBlastFurnace().steel_bar_Amount -= amount;
                        c.addItem(2_353, amount);
                        c.getBlastFurnace().blastvatbits();
                        if(c.isWearingItem(1_580)){
                            if( c.getBlastFurnace().isHeated) {
                                c.getBlastFurnace().isHeated = false;
                            }
                        }
                    } else {
                        int amount = c.getBlastFurnace().steel_bar_Amount;
                        c.getBlastFurnace().steel_bar_Amount -= amount;
                        c.addItem(2_353, amount);
                        c.getBlastFurnace().blastvatbits();
                        if(c.isWearingItem(1_580)){
                            if( c.getBlastFurnace().isHeated) {
                                c.getBlastFurnace().isHeated = false;
                            }
                        }
                    }
                }
                break;
            case 56235:
                if(c.freeSlots() >= 1){
                    if(c.getBlastFurnace().mithril_bar_Amount >= 1){
                        c.getBlastFurnace().mithril_bar_Amount--;
                        c.addItem(2_359, 1);
                        c.getBlastFurnace().blastvatbits();
                        if(c.isWearingItem(1_580)){
                            if( c.getBlastFurnace().isHeated) {
                                c.getBlastFurnace().isHeated = false;
                            }
                        }
                    }
                }
                break;
            case 56226:
                if(c.getBlastFurnace().mithril_bar_Amount >= 1){
                    if(c.freeSlots() <= c.getBlastFurnace().mithril_bar_Amount){
                        int amount = c.freeSlots();
                        c.getBlastFurnace().mithril_bar_Amount -= amount;
                        c.addItem(2_359, amount);
                        c.getBlastFurnace().blastvatbits();
                        if(c.isWearingItem(1_580)){
                            if( c.getBlastFurnace().isHeated) {
                                c.getBlastFurnace().isHeated = false;
                            }
                        }
                    } else {
                        int amount = c.getBlastFurnace().mithril_bar_Amount;
                        c.getBlastFurnace().mithril_bar_Amount -= amount;
                        c.addItem(2_359, amount);
                        c.getBlastFurnace().blastvatbits();
                        if(c.isWearingItem(1_580)){
                            if( c.getBlastFurnace().isHeated) {
                                c.getBlastFurnace().isHeated = false;
                            }
                        }
                    }
                }
                break;
            case 56236:
                if(c.freeSlots() >= 1){
                    if(c.getBlastFurnace().adamaninte_bar_Amount >= 1){
                        c.getBlastFurnace().adamaninte_bar_Amount--;
                        c.addItem(2_361, 1);
                        c.getBlastFurnace().blastvatbits();
                        if(c.isWearingItem(1_580)){
                            if( c.getBlastFurnace().isHeated) {
                                c.getBlastFurnace().isHeated = false;
                            }
                        }
                    }
                }
                break;
            case 56227:
                if(c.getBlastFurnace().adamaninte_bar_Amount >= 1){
                    if(c.freeSlots() <= c.getBlastFurnace().adamaninte_bar_Amount){
                        int amount = c.freeSlots();
                        c.getBlastFurnace().adamaninte_bar_Amount -= amount;
                        c.addItem(2_361, amount);
                        c.getBlastFurnace().blastvatbits();
                        if(c.isWearingItem(1_580)){
                            if( c.getBlastFurnace().isHeated) {
                                c.getBlastFurnace().isHeated = false;
                            }
                        }
                    } else {
                        int amount = c.getBlastFurnace().adamaninte_bar_Amount;
                        c.getBlastFurnace().adamaninte_bar_Amount -= amount;
                        c.addItem(2_361, amount);
                        c.getBlastFurnace().blastvatbits();
                        if(c.isWearingItem(1_580)){
                            if( c.getBlastFurnace().isHeated) {
                                c.getBlastFurnace().isHeated = false;
                            }
                        }
                    }
                }
                break;
            case 56237:
                if(c.freeSlots() >= 1){
                    if(c.getBlastFurnace().runite_bar_Amount >= 1){
                        c.getBlastFurnace().runite_bar_Amount--;
                        c.addItem(2_363, 1);
                        c.getBlastFurnace().blastvatbits();
                        if(c.isWearingItem(1_580)){
                            if( c.getBlastFurnace().isHeated) {
                                c.getBlastFurnace().isHeated = false;
                            }
                        }
                    }
                }
                break;
            case 56228:
                if(c.getBlastFurnace().runite_bar_Amount >= 1){
                    if(c.freeSlots() <= c.getBlastFurnace().runite_bar_Amount){
                        int amount = c.freeSlots();
                        c.getBlastFurnace().runite_bar_Amount -= amount;
                        c.addItem(2_363, amount);
                        c.getBlastFurnace().blastvatbits();
                        if(c.isWearingItem(1_580)){
                            if( c.getBlastFurnace().isHeated) {
                                c.getBlastFurnace().isHeated = false;
                            }
                        }
                    } else {
                        int amount = c.getBlastFurnace().runite_bar_Amount;
                        c.getBlastFurnace().runite_bar_Amount -= amount;
                        c.addItem(2_363, amount);
                        c.getBlastFurnace().blastvatbits();
                        if(c.isWearingItem(1_580)){
                            if( c.getBlastFurnace().isHeated) {
                                c.getBlastFurnace().isHeated = false;
                            }
                        }
                    }
                }
                break;
            case 56238:
                if(c.freeSlots() >= 1){
                    if(c.getBlastFurnace().sliver_bar_Amount >= 1){
                        c.getBlastFurnace().sliver_bar_Amount--;
                        c.addItem(2_355, 1);
                        c.getBlastFurnace().blastvatbits();
                        if(c.isWearingItem(1_580)){
                            if( c.getBlastFurnace().isHeated) {
                                c.getBlastFurnace().isHeated = false;
                            }
                        }
                    }
                }
                break;
            case 56229:
                if(c.getBlastFurnace().sliver_bar_Amount >= 1){
                    if(c.freeSlots() <= c.getBlastFurnace().sliver_bar_Amount){
                        int amount = c.freeSlots();
                        c.getBlastFurnace().sliver_bar_Amount -= amount;
                        c.addItem(2_355, amount);
                        c.getBlastFurnace().blastvatbits();
                        if(c.isWearingItem(1_580)){
                            if( c.getBlastFurnace().isHeated) {
                                c.getBlastFurnace().isHeated = false;
                            }
                        }
                    } else {
                        int amount = c.getBlastFurnace().sliver_bar_Amount;
                        c.getBlastFurnace().sliver_bar_Amount -= amount;
                        c.addItem(2_355, amount);
                        c.getBlastFurnace().blastvatbits();
                        if(c.isWearingItem(1_580)){
                            if( c.getBlastFurnace().isHeated) {
                                c.getBlastFurnace().isHeated = false;
                            }
                        }
                    }
                }
                break;
            case 56239:
                if(c.freeSlots() >= 1){
                    if(c.getBlastFurnace().gold_bar_Amount >= 1){
                        c.getBlastFurnace().gold_bar_Amount--;
                        c.addItem(2_357, 1);
                        c.getBlastFurnace().blastvatbits();
                        if(c.isWearingItem(1_580)){
                            if( c.getBlastFurnace().isHeated) {
                                c.getBlastFurnace().isHeated = false;
                            }
                        }
                    }
                }
                break;
            case 56230:
                if(c.getBlastFurnace().gold_bar_Amount >= 1){
                    if(c.freeSlots() <= c.getBlastFurnace().gold_bar_Amount){
                        int amount = c.freeSlots();
                        c.getBlastFurnace().gold_bar_Amount -= amount;
                        c.addItem(2_357, amount);
                        c.getBlastFurnace().blastvatbits();
                        if(c.isWearingItem(1_580)){
                            if( c.getBlastFurnace().isHeated) {
                                c.getBlastFurnace().isHeated = false;
                            }
                        }
                    } else {
                        int amount = c.getBlastFurnace().gold_bar_Amount;
                        c.getBlastFurnace().gold_bar_Amount -= amount;
                        c.addItem(2_357, amount);
                        c.getBlastFurnace().blastvatbits();
                        if(c.isWearingItem(1_580)){
                            if( c.getBlastFurnace().isHeated) {
                                c.getBlastFurnace().isHeated = false;
                            }
                        }
                    }
                }
                break;
            case 9157:
                if(c.NpcDialogue == 9100){
                    c.getBlastFurnace().put_ore();
                    c.NpcDialogueSend = false;
                    c.RemoveAllWindows();
                }
                break;
            case 9158:
                if(c.NpcDialogue == 9100){
                    c.NpcDialogueSend = false;
                    c.RemoveAllWindows();
                }
                break;
        }
        return false;
    }
    public static boolean handleInteraction(client c, int objectId, int option) {
        switch(objectId) {
            case 9088:
                if(c.playerHasItem(952)){
                    c.deleteItem(952, 1);
                    c.addItem(6448, 1);
                }
                break;
            case 29330:
               // c.getDH().sendOption3("What would you like to use the coffer for?","Add coins to coffer", "Remove coins from coffer", "Check Coffer");
               // c.dialogueAction = 29330;
                break;
            case 9085:
            case 9086:
            case 9087:

                if(c.playerHasItem(6448) == true){
                    if(cokeAmount == 14){
                        c.sendMessage("The stove is already full of coke.");
                        return false;
                    }
                    c.deleteItem(6448, 1);
                    c.addItem(952, 1);
                    c.getBlastFurnace().blastvatbits();
                    cokeAmount += 1;
                } else {
                    c.sendMessage("You need a spadeful of coke.");
                }
                break;
            case 9089:
                if (option == 1) {

                    c.showInterface(14594);
                }
                break;
            case 9092:
                if (option == 1) {
                    if(c.getBlastFurnace().isHeated){
                        if(c.isWearingItem(1_580)){
                            c.getBlastFurnace().OpenBarInterface();
                            return false;
                        }
                        c.sendMessage("its too hot to use, use some water to cool it.");
                        return false;
                    }
                    c.getBlastFurnace().OpenBarInterface();
                }
                break;
            case 9097:
                if (option == 1) {
                    c.getBlastFurnace().startpedal(c);
                }
                break;
            case 9100:
                if (option == 1) {
                        c.sendOption2("Add all your ore to the furnace?","Yes", "No");
                      c.NpcDialogue = 9100;
                        c.NpcDialogueSend = true;
                }
                break;
            case 9090:
                c.getBlastFurnace().startpumping(c);
                break;
            case 9143:
                if(c.playerHasItem(1925)){
                    c.deleteItem(1925, 1);
                    c.addItem(1929, 1);
                    c.startAnimation(832);
                }
                break;
        }
        return false;
    }
    public static boolean itemonObject(client c, int itemId, int objectID) {
        switch (objectID) {
            case 9092:
                switch(itemId){
                    case 1929:
                        if(c.playerHasItem(1929)) {
                                if (Boundary.isIn(c, Boundary.blastf)) {
                                    c.deleteItem(1929, 1);
                                    c.addItem(1925, 1);
                                    c.getBlastFurnace().isHeated = false;
                                    c.sendConfig(VarBitDefinitions.get(BlastFurnaceConfig.dispenser_varbit).configID, VarBitDefinitions.get(BlastFurnaceConfig.dispenser_varbit).setBit(BlastFurnaceConfig.dispenser_varbit, 3));
                                    c.getBlastFurnace().isCooled = true;
                                    c.getBlastFurnace().blastvatbits();
                                }
                        }
                        break;
                }
                break;
        }
        return false;
    }
}
