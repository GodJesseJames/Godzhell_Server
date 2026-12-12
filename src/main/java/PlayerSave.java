import java.io.*;

public class PlayerSave {

    private final client c;

    public PlayerSave(client c) {
        this.c = c;
    }

    public boolean saveChar () {
        BufferedWriter characterfile = null;
        try {
            c.getFarming().save();
        } catch (Exception e) {
            //logger.error("Error while saving {}", p, e);
            e.printStackTrace();
        }
        try {
            c.getBrewing().save();
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            characterfile = new BufferedWriter(new FileWriter("./Data/characters/"+c.playerName+".txt"));
            /*ACCOUNT*/
            characterfile.write("[ACCOUNT]", 0, 9);
            characterfile.newLine();
            characterfile.write("character-username = ", 0, 21);
            characterfile.write(c.playerName, 0, c.playerName.length());
            characterfile.newLine();
            characterfile.write("character-password = ", 0, 21);
            characterfile.write(c.playerPass, 0, c.playerPass.length());
            characterfile.newLine();
            characterfile.newLine();
            /*CHARACTER*/
            characterfile.write("[CHARACTER]", 0, 11);
            characterfile.newLine();
            characterfile.write("character-height = ", 0, 19);
            characterfile.write(Integer.toString(c.heightLevel), 0, Integer.toString(c.heightLevel).length());
            characterfile.newLine();
            characterfile.write("character-posx = ", 0, 17);
            characterfile.write(Integer.toString(c.absX), 0, Integer.toString(c.absX).length());
            characterfile.newLine();
            characterfile.write("character-posy = ", 0, 17);
            characterfile.write(Integer.toString(c.absY), 0, Integer.toString(c.absY).length());
            characterfile.newLine();
            characterfile.write("character-rights = ", 0, 19);
            characterfile.write(Integer.toString(c.getRights().getValue()), 0, Integer.toString(c.getRights().getValue()).length());
            characterfile.newLine();
            characterfile.write("character-starter = ", 0, 20);
            characterfile.write(Integer.toString(c.starter), 0, Integer.toString(c.starter).length());
            characterfile.newLine();
            characterfile.write("character-ismember = ", 0, 21);
            characterfile.write(Integer.toString(c.playerIsMember), 0, Integer.toString(c.playerIsMember).length());
            characterfile.newLine();
            characterfile.write("character-isPlatiumMember = ", 0, 28);
            characterfile.write(Integer.toString(c.playerIsPlatiumMember), 0, Integer.toString(c.playerIsPlatiumMember).length());
            characterfile.newLine();
            characterfile.write("lastPlatCoinMonth = ");
            characterfile.write(c.lastPlatCoinMonth, 0, c.lastPlatCoinMonth.length());
            characterfile.newLine();
            characterfile.write("dailyNpcSpawns = ");
            characterfile.write(Integer.toString(c.dailyNpcSpawns), 0, Integer.toString(c.dailyNpcSpawns).length());
            characterfile.newLine();
            characterfile.write("lastNpcSpawnDate = ");
            characterfile.write(c.lastNpcSpawnDate, 0, c.lastNpcSpawnDate.length());
            characterfile.newLine();
            characterfile.write("playerintutoral = ");
            characterfile.write(Boolean.toString(c.playerintutoral));
            characterfile.newLine();
            characterfile.write("scaleX = ");
            characterfile.write(Integer.toString(c.scaleX), 0, Integer.toString(c.scaleX).length());
            characterfile.newLine();
            characterfile.write("scaleY = ");
            characterfile.write(Integer.toString(c.scaleY), 0, Integer.toString(c.scaleY).length());
            characterfile.newLine();
            characterfile.write("scaleZ = ");
            characterfile.write(Integer.toString(c.scaleZ), 0, Integer.toString(c.scaleZ).length());
            characterfile.newLine();
            characterfile.write("desertTreasure = ");
            characterfile.write(Integer.toString(c.desertTreasure), 0, Integer.toString(c.desertTreasure).length());
            characterfile.newLine();
            characterfile.write("pcPoints = ");
            characterfile.write(Integer.toString(c.pcPoints), 0, Integer.toString(c.pcPoints).length());
            characterfile.newLine();
            characterfile.write("expRate = ");
            characterfile.write(Integer.toString(c.expRate), 0, Integer.toString(c.expRate).length());
            characterfile.newLine();
            characterfile.write("CombatexpRate = ");
            characterfile.write(Integer.toString(c.CombatexpRate), 0, Integer.toString(c.CombatexpRate).length());
            characterfile.newLine();
            characterfile.write("dailymbox = ");
            characterfile.write(Integer.toString(c.dailymbox), 0, Integer.toString(c.dailymbox).length());
            characterfile.newLine();
            characterfile.write("isPker = ", 0 , 9);
            characterfile.write(Boolean.toString(c.isPker), 0, Boolean.toString(c.isPker).length());
            characterfile.newLine();
            characterfile.write("Menutoggle = ");
            characterfile.write(Boolean.toString(c.Menutoggle), 0, Boolean.toString(c.Menutoggle).length());
            characterfile.newLine();
            characterfile.write("isRunning = ");
            characterfile.write(Boolean.toString(c.isRunningToggled()), 0, Boolean.toString(c.isRunningToggled()).length());
            characterfile.newLine();
            characterfile.write("musicVolume = ");
            characterfile.write(Integer.toString(c.musicVolume), 0, Integer.toString(c.musicVolume).length());
            characterfile.newLine();
            characterfile.write("soundVolume = ");
            characterfile.write(Integer.toString(c.soundVolume), 0, Integer.toString(c.soundVolume).length());
            characterfile.newLine();
            characterfile.write("mousebuttons = ");
            characterfile.write(Integer.toString(c.mousebuttons), 0, Integer.toString(c.mousebuttons).length());
            characterfile.newLine();
            characterfile.write("splitchat = ");
            characterfile.write(Integer.toString(c.splitchat), 0, Integer.toString(c.splitchat).length());
            characterfile.newLine();
            characterfile.write("brightness = ");
            characterfile.write(Integer.toString(c.brightness), 0, Integer.toString(c.brightness).length());
            characterfile.newLine();
            characterfile.write("acceptaid = ");
            characterfile.write(Integer.toString(c.acceptaid), 0, Integer.toString(c.acceptaid).length());
            characterfile.newLine();
            characterfile.write("bronze_bar_Amount = " + c.getBlastFurnace().bronze_bar_Amount);
            characterfile.newLine();
            characterfile.write("iron_bar_Amount = " + c.getBlastFurnace().iron_bar_Amount);
            characterfile.newLine();
            characterfile.write("steel_bar_Amount = " + c.getBlastFurnace().steel_bar_Amount);
            characterfile.newLine();
            characterfile.write("mithril_bar_Amount = " + c.getBlastFurnace().mithril_bar_Amount);
            characterfile.newLine();
            characterfile.write("adamaninte_bar_Amount = " + c.getBlastFurnace().adamaninte_bar_Amount);
            characterfile.newLine();
            characterfile.write("runite_bar_Amount = " + c.getBlastFurnace().runite_bar_Amount);
            characterfile.newLine();
            characterfile.write("gold_bar_Amount = " + c.getBlastFurnace().gold_bar_Amount);
            characterfile.newLine();
            characterfile.write("sliver_bar_Amount = " + c.getBlastFurnace().sliver_bar_Amount);
            characterfile.newLine();
            characterfile.write("coal_Amount = " + c.getBlastFurnace().coal_Amount);
            characterfile.newLine();
            characterfile.write("copper_ore_Amount = " + c.getBlastFurnace().copper_ore_Amount);
            characterfile.newLine();
            characterfile.write("tin_ore_Amount = " + c.getBlastFurnace().tin_ore_Amount);
            characterfile.newLine();
            characterfile.write("iron_ore_Amount = " + c.getBlastFurnace().iron_ore_Amount);
            characterfile.newLine();
            characterfile.write("mithril_ore_Amount = " + c.getBlastFurnace().mithril_ore_Amount);
            characterfile.newLine();
            characterfile.write("adamite_ore_Amount = " + c.getBlastFurnace().adamite_ore_Amount);
            characterfile.newLine();
            characterfile.write("runite_ore_Amount = " + c.getBlastFurnace().runite_ore_Amount);
            characterfile.newLine();
            characterfile.write("sliver_ore_Amount = " + c.getBlastFurnace().sliver_ore_Amount);
            characterfile.newLine();
            characterfile.write("gold_ore_Amount = " + c.getBlastFurnace().gold_ore_Amount);
            characterfile.newLine();
            characterfile.write("isHeated = ");
            characterfile.write(Boolean.toString(c.getBlastFurnace().isHeated));
            characterfile.newLine();
            characterfile.write("isCooled = ");
            characterfile.write(Boolean.toString(c.getBlastFurnace().isCooled));
            characterfile.newLine();
            characterfile.write("cofferCoinAmount = "+c.getBlastFurnace().cofferCoinAmount);
            characterfile.newLine();
            characterfile.write("character-messages = ", 0, 21);
            characterfile.write(Integer.toString(c.playerMessages), 0, Integer.toString(c.playerMessages).length());
            characterfile.newLine();
            characterfile.write("character-lastconnection = ", 0, 27);
            characterfile.write(c.playerLastConnect, 0, c.playerLastConnect.length());
            characterfile.newLine();
            characterfile.write("character-lastlogin = ", 0, 22);
            characterfile.write(Integer.toString(c.playerLastLogin), 0, Integer.toString(c.playerLastLogin).length());
            characterfile.newLine();
            characterfile.write("character-energy = ");
            characterfile.write(Integer.toString(c.playerEnergy), 0, Integer.toString(c.playerEnergy).length());
            characterfile.newLine();
            characterfile.write("character-gametime = ", 0, 21);
            characterfile.write(Integer.toString(c.playerGameTime), 0, Integer.toString(c.playerGameTime).length());
            characterfile.newLine();
            characterfile.write("character-gamecount = ", 0, 22);
            characterfile.write(Integer.toString(c.playerGameCount), 0, Integer.toString(c.playerGameCount).length());
            characterfile.newLine();
            characterfile.write("miniMeEquipment = " + c.serializeMiniMeEquipment());
            characterfile.newLine();
            characterfile.newLine();
            /*EQUIPMENT*/
            characterfile.write("[EQUIPMENT]", 0, 11);
            characterfile.newLine();
            for (int i = 0; i < c.playerEquipment.length; i++) {
                characterfile.write("character-equip = ", 0, 18);
                characterfile.write(Integer.toString(i), 0, Integer.toString(i).length());
                characterfile.write("	", 0, 1);
                characterfile.write(Integer.toString(c.playerEquipment[i]), 0, Integer.toString(c.playerEquipment[i]).length());
                characterfile.write("	", 0, 1);
                characterfile.write(Long.toString(c.playerEquipmentN[i]), 0, Long.toString(c.playerEquipmentN[i]).length());
                characterfile.write("	", 0, 1);
                characterfile.newLine();
            }
            characterfile.newLine();
            /*LOOK*/
            characterfile.write("[LOOK]", 0, 6);
            characterfile.newLine();
            for (int i = 0; i < c.playerLook.length; i++) {
                characterfile.write("character-look = ", 0, 17);
                characterfile.write(Integer.toString(i), 0, Integer.toString(i).length());
                characterfile.write("	", 0, 1);
                characterfile.write(Integer.toString(c.playerLook[i]), 0, Integer.toString(c.playerLook[i]).length());
                characterfile.newLine();
            }
            characterfile.newLine();
            /*SKILLS*/
            characterfile.write("[SKILLS]", 0, 8);
            characterfile.newLine();
            for (int i = 0; i < c.playerLevel.length; i++) {
                characterfile.write("character-skill = ", 0, 18);
                characterfile.write(Integer.toString(i), 0, Integer.toString(i).length());
                characterfile.write("	", 0, 1);
                characterfile.write(Integer.toString(c.playerLevel[i]), 0, Integer.toString(c.playerLevel[i]).length());
                characterfile.write("	", 0, 1);
                characterfile.write(Integer.toString(c.playerXP[i]), 0, Integer.toString(c.playerXP[i]).length());
                characterfile.newLine();
            }
            characterfile.newLine();
            /*ITEMS*/
            characterfile.write("[ITEMS]", 0, 7);
            characterfile.newLine();
            for (int i = 0; i < c.playerItems.length; i++) {
                if (c.playerItems[i] > 0) {
                    characterfile.write("character-item = ", 0, 17);
                    characterfile.write(Integer.toString(i), 0, Integer.toString(i).length());
                    characterfile.write("	", 0, 1);
                    characterfile.write(Integer.toString(c.playerItems[i]), 0, Integer.toString(c.playerItems[i]).length());
                    characterfile.write("	", 0, 1);
                    characterfile.write(Long.toString(c.playerItemsN[i]), 0, Long.toString(c.playerItemsN[i]).length());
                    characterfile.newLine();
                }
            }
            characterfile.newLine();
            c.getSaplingSystem().writeSaveData(characterfile);
            /*BANK*/
            characterfile.write("[BANK]", 0, 6);
            characterfile.newLine();
            for (int i = 0; i < c.bankItems.length; i++) {
                if (c.bankItems[i] > 0) {
                    characterfile.write("character-bank = ", 0, 17);
                    characterfile.write(Integer.toString(i), 0, Integer.toString(i).length());
                    characterfile.write("	", 0, 1);
                    characterfile.write(Integer.toString(c.bankItems[i]), 0, Integer.toString(c.bankItems[i]).length());
                    characterfile.write("	", 0, 1);
                    characterfile.write(Long.toString(c.bankItemsN[i]), 0, Long.toString(c.bankItemsN[i]).length());
                    characterfile.newLine();
                }
            }
            characterfile.newLine();
            /*FRIENDS*/
            characterfile.write("[FRIENDS]", 0, 9);
            characterfile.newLine();
            for (int i = 0; i < c.friends.length; i++) {
                if (c.friends[i] > 0) {
                    characterfile.write("character-friend = ", 0, 19);
                    characterfile.write(Integer.toString(i), 0, Integer.toString(i).length());
                    characterfile.write("	", 0, 1);
                    characterfile.write(Long.toString(c.friends[i]), 0, Long.toString(c.friends[i]).length());
                    characterfile.newLine();
                }
            }
            characterfile.newLine();
            /*IGNORES*/
            characterfile.write("[IGNORES]", 0, 9);
            characterfile.newLine();
            for (int i = 0; i < c.ignores.length; i++) {
                if (c.ignores[i] > 0) {
                    characterfile.write("character-ignore = ", 0, 19);
                    characterfile.write(Integer.toString(i), 0, Integer.toString(i).length());
                    characterfile.write("	", 0, 1);
                    characterfile.write(Long.toString(c.ignores[i]), 0, Long.toString(c.ignores[i]).length());
                    characterfile.newLine();
                }
            }
            characterfile.newLine();
            /*EOF*/
            characterfile.write("[EOF]", 0, 5);
            characterfile.newLine();
            characterfile.newLine();
            characterfile.close();
        } catch(IOException ioexception) {
            misc.println(c.playerName+": error writing file.");
            return false;
        }
        return true;
    }
    public LoginResult loadGame(String playerName, String playerPass) {
        String line = "";
        String token = "";
        String token2 = "";
        String[] token3 = new String[3];
        boolean EndOfFile = false;
        int ReadMode = 0;
        BufferedReader characterfile = null;
        BufferedReader characterfile2 = null;
        boolean File1 = false;
        boolean File2 = false;
        String FTPAdress = "ftp://whitescape:password@81.165.211.142:2500";
        int World = c.GetWorld(c.playerId);
        //ResetPlayerVars();
        if (World == 2) {
            //FTPAdress = "ftp://white:azertyqume@white.22kb.com:21";
        }
        try {
            c.getFarming().load();
        } catch (Exception e) {
            //logger.error("Error while loading farming {}", playerName, e);
            e.printStackTrace();
        }
        try {
            c.getBrewing().load();
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            characterfile = new BufferedReader(new FileReader("./Data/characters/"+playerName+".txt"));
            File1 = true;
        } catch(FileNotFoundException fileex1) {
        }
        try {
            characterfile2 = new BufferedReader(new FileReader(FTPAdress+"/"+playerName+".txt"));
            File2 = true;
        } catch(FileNotFoundException fileex2) {
        }
        if (File1 == true && File2 == true) {
            File myfile1 = new File ("./Data/characters/"+playerName+".txt");
            File myfile2 = new File (FTPAdress+"/"+playerName+".txt");
            if (myfile1.lastModified() < myfile2.lastModified()) {
                characterfile = characterfile2;
            }
        } else if (File1 == false && File2 == true) {
            characterfile = characterfile2;
        } else if (File1 == false && File2 == false) {
            misc.println(playerName+": character file not found.");
            return LoginResult.NEW_ACCOUNT;
        }
        try {
            line = characterfile.readLine();
        } catch(IOException ioexception) {
            misc.println(playerName+": error loading file.");
            return LoginResult.ERROR;
        }
        while(EndOfFile == false && line != null) {
            line = line.trim();
            int spot = line.indexOf("=");
            if (spot > -1) {
                token = line.substring(0, spot);
                token = token.trim();
                token2 = line.substring(spot + 1);
                token2 = token2.trim();
                token3 = token2.split("\t");
                switch (ReadMode) {
                    case 1:
                        if (token.equals("character-username")) {
                            if (playerName.equalsIgnoreCase(token2)) {
                            } else {
                                return LoginResult.WRONG_PASSWORD;
                            }
                        } else if (token.equals("character-password")) {
                            if (!playerPass.equalsIgnoreCase(token2)) {
                                return LoginResult.WRONG_PASSWORD;
                            }
                        }
                        break;
                    case 2:
                        if (token.equals("character-height")) {
                            c.heightLevel = Integer.parseInt(token2);
                        } else if (token.equals("character-posx")) {
                            c.teleportToX = Integer.parseInt(token2);
                        } else if (token.equals("character-posy")) {
                            c.teleportToY = Integer.parseInt(token2);
                        } else if (token.equals("character-rights")) {
                            Rights right = Rights.get(Integer.parseInt(token2));
                            c.setRights(right);
                        } else if (token.equals("character-starter")) {
                            c.starter = Integer.parseInt(token2);
                        } else if (token.equals("character-ismember")) {
                            c.playerIsMember = Integer.parseInt(token2);
                        } else if (token.equals("character-isPlatiumMember")) {
                            c.playerIsPlatiumMember = Integer.parseInt(token2);
                        } else if(token.equals("lastPlatCoinMonth")) {
                            c.lastPlatCoinMonth = token2;
                        } else if(token.equals("dailyNpcSpawns")){
                            c.dailyNpcSpawns = Integer.parseInt(token2);
                        } else if(token.equals("lastNpcSpawnDate")) {
                            c.lastNpcSpawnDate = token2;
                        } else if(token.equals("playerintutoral")) {
                            c.playerintutoral = Boolean.parseBoolean(token2);
                        } else if(token.equals("scaleX")){
                            c.scaleX = Integer.parseInt(token2);
                        } else if(token.equals("scaleY")){
                            c.scaleY = Integer.parseInt(token2);
                        } else if(token.equals("scaleZ")){
                            c.scaleZ = Integer.parseInt(token2);
                        } else if(token.equals("desertTreasure")){
                            c.desertTreasure = Integer.parseInt(token2);
                        } else if(token.equals("pcPoints")){
                            c.pcPoints = Integer.parseInt(token2);
                        } else if(token.equals("expRate")){
                            c.expRate = Integer.parseInt(token2);
                        } else if(token.equals("CombatexpRate")){
                            c.CombatexpRate = Integer.parseInt(token2);
                        } else if(token.equals("dailymbox")){
                            c.dailymbox = Integer.parseInt(token2);
                        } else if (token.equals("isPker")) {
                            c.isPker = Boolean.parseBoolean(token2);
                        } else if (token.equals("Menutoggle")) {
                            c.Menutoggle = Boolean.parseBoolean(token2);
                        } else if (token.equals("isRunning")) {
                            c.setRunningToggled(Boolean.parseBoolean(token2));
                        } else if (token.equals("musicVolume")){
                            c.musicVolume = Integer.parseInt(token2);
                        } else if (token.equals("soundVolume")){
                            c.soundVolume = Integer.parseInt(token2);
                        } else if (token.equals("chateffects")){
                            c.chateffects = Integer.parseInt(token2);
                        } else if (token.equals("mousebuttons")){
                            c.mousebuttons = Integer.parseInt(token2);
                        } else if (token.equals("splitchat")){
                            c.splitchat = Integer.parseInt(token2);
                        } else if (token.equals("brightness")){
                            c.brightness = Integer.parseInt(token2);
                        } else if (token.equals("acceptaid")){
                            c.acceptaid = Integer.parseInt(token2);
                        } else if(token.equals("bronze_bar_Amount")){
                            c.getBlastFurnace().bronze_bar_Amount = Integer.parseInt(token2);
                        } else if(token.equals("iron_bar_Amount")){
                            c.getBlastFurnace().iron_bar_Amount = Integer.parseInt(token2);
                        } else if(token.equals("steel_bar_Amount")){
                            c.getBlastFurnace().steel_bar_Amount = Integer.parseInt(token2);
                        } else if(token.equals("mithril_bar_Amount")){
                            c.getBlastFurnace().mithril_bar_Amount = Integer.parseInt(token2);
                        }else if(token.equals("adamaninte_bar_Amount")){
                            c.getBlastFurnace().adamaninte_bar_Amount = Integer.parseInt(token2);
                        }else if(token.equals("runite_bar_Amount")){
                            c.getBlastFurnace().runite_bar_Amount = Integer.parseInt(token2);
                        }else if(token.equals("gold_bar_Amount")){
                            c.getBlastFurnace().gold_bar_Amount = Integer.parseInt(token2);
                        }else if(token.equals("sliver_bar_Amount")){
                            c.getBlastFurnace().sliver_bar_Amount = Integer.parseInt(token2);
                        }else if(token.equals("coal_Amount")){
                            c.getBlastFurnace().coal_Amount = Integer.parseInt(token2);
                        }else if(token.equals("copper_ore_Amount")){
                            c.getBlastFurnace().copper_ore_Amount = Integer.parseInt(token2);
                        }else if(token.equals("tin_ore_Amount")){
                            c.getBlastFurnace().tin_ore_Amount = Integer.parseInt(token2);
                        }else if(token.equals("iron_ore_Amount")){
                            c.getBlastFurnace().iron_ore_Amount = Integer.parseInt(token2);
                        }else if(token.equals("mithril_ore_Amount")){
                            c.getBlastFurnace().mithril_ore_Amount = Integer.parseInt(token2);
                        }else if(token.equals("adamite_ore_Amount")){
                            c.getBlastFurnace().adamite_ore_Amount = Integer.parseInt(token2);
                        }else if(token.equals("runite_ore_Amount")){
                            c.getBlastFurnace().runite_ore_Amount = Integer.parseInt(token2);
                        }else if(token.equals("sliver_ore_Amount")){
                            c.getBlastFurnace().sliver_ore_Amount = Integer.parseInt(token2);
                        }else if(token.equals("gold_ore_Amount")) {
                            c.getBlastFurnace().gold_ore_Amount = Integer.parseInt(token2);
                        } else if(token.equals("isHeated")){
                            c.getBlastFurnace().isHeated = Boolean.parseBoolean(token2);
                        } else if(token.equals("isCooled")) {
                            c.getBlastFurnace().isCooled = Boolean.parseBoolean(token2);
                        } else if(token.equals("cofferCoinAmount")) {
                            c.getBlastFurnace().cofferCoinAmount = Integer.parseInt(token2);
                        } else if (token.equals("character-messages")) {
                            c.playerMessages = Integer.parseInt(token2);
                        } else if (token.equals("character-lastconnection")) {
                            c.playerLastConnect = token2;
                        } else if (token.equals("character-lastlogin")) {
                            c.playerLastLogin = Integer.parseInt(token2);
                        } else if (token.equals("character-energy")) {
                            c.playerEnergy = Integer.parseInt(token2);
                        } else if (token.equals("character-gametime")) {
                            c.playerGameTime = Integer.parseInt(token2);
                        } else if (token.equals("character-gamecount")) {
                            c.playerGameCount = Integer.parseInt(token2);
                        } else if (token.equals("miniMeEquipment")) {
                            c.loadMiniMeEquipment(token2);
                        }
                        break;
                    case 3:
                        if (token.equals("character-equip")) {
                            c.playerEquipment[Integer.parseInt(token3[0])] = Integer.parseInt(token3[1]);
                            c.playerEquipmentN[Integer.parseInt(token3[0])] =  Long.parseLong(token3[2]);
                        }
                        break;
                    case 4:
                        if (token.equals("character-look")) {
                            c.playerLook[Integer.parseInt(token3[0])] = Integer.parseInt(token3[1]);
                        }
                        break;
                    case 5:
                        if (token.equals("character-skill")) {
                            c.playerLevel[Integer.parseInt(token3[0])] = Integer.parseInt(token3[1]);
                            c.playerXP[Integer.parseInt(token3[0])] = Integer.parseInt(token3[2]);
                        }
                        break;
                    case 6:
                        if (token.equals("character-item")) {
                            c.playerItems[Integer.parseInt(token3[0])] = Integer.parseInt(token3[1]);
                            c.playerItemsN[Integer.parseInt(token3[0])] = Long.parseLong(token3[2]);
                        }
                        break;
                    case 7:
                        if (token.equals("character-bank")) {
                            c.bankItems[Integer.parseInt(token3[0])] = Integer.parseInt(token3[1]);
                            c.bankItemsN[Integer.parseInt(token3[0])] = Long.parseLong(token3[2]);
                        }
                        break;
                    case 8:
                        if (token.equals("character-friend")) {
                            c.friends[Integer.parseInt(token3[0])] = Long.parseLong(token3[1]);
                        }
                        break;
                    case 9:
                        if (token.equals("character-ignore")) {
                            c.ignores[Integer.parseInt(token3[0])] = Long.parseLong(token3[1]);
                        }
                        break;
                    case 10:
                        if (token.equals("character-sapling-timer")) {
                            c.getSaplingSystem().loadBankedSince(Integer.parseInt(token3[0]), Long.parseLong(token3[1]));
                        }
                        break;
                }
            } else {
                if (line.equals("[ACCOUNT]")) {		ReadMode = 1;
                } else if (line.equals("[CHARACTER]")) {	ReadMode = 2;
                } else if (line.equals("[EQUIPMENT]")) {	ReadMode = 3;
                } else if (line.equals("[LOOK]")) {		ReadMode = 4;
                } else if (line.equals("[SKILLS]")) {		ReadMode = 5;
                } else if (line.equals("[ITEMS]")) {		ReadMode = 6;
                } else if (line.equals("[BANK]")) {		ReadMode = 7;
                } else if (line.equals("[SAPLING_TIMERS]")) { ReadMode = 10;
                } else if (line.equals("[FRIENDS]")) {		ReadMode = 8;
                } else if (line.equals("[IGNORES]")) {		ReadMode = 9;
                } else if (line.equals("[EOF]")) {		try { characterfile.close(); } catch(IOException ioexception) { } return LoginResult.SUCCESS;
                }
            }
            try {
                line = characterfile.readLine();

            } catch(IOException ioexception1) { EndOfFile = true; }
        }
        try { characterfile.close(); } catch(IOException ioexception) { }
        return LoginResult.SUCCESS;
    }

}
