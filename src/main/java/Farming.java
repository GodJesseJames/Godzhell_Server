import com.google.common.base.Preconditions;

import java.io.*;

public class Farming {

    public static final int MAIN_TREE_CONFIG = 502;
    public static final int FRUIT_TREE_CONFIG = 503;
    public static final int MAIN_BUSHES_CONFIG = 509;
    public static final int MAIN_HOPS_CONFIG = 506;
    public static final int FALADOR_AND_CATHERBY_CONFIG = 504;
    public static final int ARDOUGNE_AND_PHASMATYS_CONFIG = 505;
    public static final int FLOWER_PATCH_CONFIG = 508;
    public static final int HERB_PATCH_CONFIG = 515;

    public static final int HARVEST_ANIMATION = 2275;

    /**
     * Placeholder for Tree harvesting
     */
    public static final int HARVEST_CHOPPING = -2;

    private static final int[] farmingOutfit = { 13646, 13642, 13640, 13644 };

    private final client player;
    private Plant[] plants = new Plant[100];
    private GrassyPatch[] patches = new GrassyPatch[100];
    private final Compost compost;

    public Farming(client player) {
        this.player = player;
        this.compost = new Compost(player);

        for (int i = 0; i < patches.length; i++)
            if (patches[i] == null)
                patches[i] = new GrassyPatch();
    }

    public static int getFarmingPieces(client player) {
        int pieces = 0;
        for (int aFarmingOutfit : farmingOutfit) {
            if (player.isWearingItem(aFarmingOutfit)) {
                pieces++;
            }
        }
        return pieces;
    }
    public void handleLogin() {
        doConfig();
        compost.regionChanged();
        player.addTickable((container, player1) -> sequence());
    }

    public void handleObjectClick(int objectId, int x, int y, int option) {
        if (player.getBrewing().handleObjectClick(objectId, x, y, option))
            return;
        if (compost.handleObjectClick(objectId, x, y, option))
            return;
        player.getFarming().click(player, x, y, option);
    }

    public boolean handleItemOnObject(int itemId, int objectId, int objectX, int objectY) {
        if (removeTreeStump(itemId, objectX, objectY))
            return true;
        if (compost.handleItemOnObject(itemId, objectId, objectX, objectY))
            return true;
        if (fillWateringCans(itemId, objectId, objectX, objectY))
            return true;
        if (plant(itemId, objectX, objectY))
            return true;
        if (useItemOnPlant(itemId, objectX, objectY))
            return true;
        return false;
    }

    private boolean removeTreeStump(int itemId, int x, int y) {
        if (itemId != ItemIDs.SPADE) {
            return false;
        }
        Plant tree = getPlantedTree(x, y);
        if (tree == null || !tree.isChopped() || tree.getPatch().seedType != SeedType.TREE) {
            return false;
        }
        if (player.freeInventorySlots() <= 0) {
            player.sendMessage("You need a free inventory slot to collect the roots.");
            return true;
        }

        Plants plant = Plants.values()[tree.plant];
        player.startAnimation(830);
        player.addItem(plant.harvest, 1);
        player.sendMessage("You dig up the stump and collect some roots.");
        remove(tree);
        return true;
    }

    public void regionChanged() {
        player.getFarming().doConfig();
        player.getBrewing().regionChanged();
        compost.regionChanged();
    }

    public void sequence() {
        for (Plant i : plants) {
            if (i != null) {
                i.process(player);
            }
        }
        for (int i = 0; i < patches.length; i++) {
            if (i >= FarmingPatches.values().length)
                break;
            if ((patches[i] != null) && (!inhabited(FarmingPatches.values()[i].bottomLeft.getX(), FarmingPatches.values()[i].bottomLeft.getY()))) {
                patches[i].process(player, i);
            }
        }
    }

    public int config(FarmingPatches patch) {
        if (inhabited(patch.bottomLeft.getX(), patch.bottomLeft.getY())) {
            for (Plant plant : plants) {
                if (plant != null && plant.getPatch() == patch) {
                    return plant.getConfig();
                }
            }
        }

        return patches[patch.ordinal()].stage;
    }

    public String getObjectAction(int objectId, int option) {
        ObjectDef definition = ObjectDef.getObjectDef(objectId);
        return definition == null ? null : definition.getAction(option, getObjectOptionSettings());
    }

    private int[] getObjectOptionSettings() {
        int[] settings = new int[2000];
        settings[MAIN_TREE_CONFIG] = treeConfigValue(
                config(FarmingPatches.VARROCK_TREE), config(FarmingPatches.LUMBRIDGE_TREE),
                config(FarmingPatches.TAVERLY_TREE), config(FarmingPatches.FALADOR_TREE));
        settings[FRUIT_TREE_CONFIG] = fruitTreeConfigValue(
                config(FarmingPatches.BRIMHAVEN_FRUIT_TREE), config(FarmingPatches.CATHERBY_FRUIT_TREE),
                config(FarmingPatches.STRONGHOLD_FRUIT_TREE), config(FarmingPatches.MAZE_FRUIT_TREE));
        return settings;
    }

    public void doConfig() {
        int x, y;
        if (player.absX == -1) {
            x = player.teleportToX;
            y = player.teleportToY;
        } else {
            x = player.getX();
            y = player.getY();
        }

        FarmingPatches closest = closestPatch(x, y);
        if (closest == null) {
            return;
        }

        player.sendConfig(FALADOR_AND_CATHERBY_CONFIG, allotmentConfigValue(
                config(FarmingPatches.CATHERBY_ALLOTMENT_NORTH),
                config(FarmingPatches.CATHERBY_ALLOTMENT_SOUTH),
                config(FarmingPatches.FALADOR_ALLOTMENT_NORTH),
                config(FarmingPatches.FALADOR_ALLOTMENT_SOUTH)));
        player.sendConfig(ARDOUGNE_AND_PHASMATYS_CONFIG, phasmatysArdougneConfigValue(
                config(FarmingPatches.PHAS_ALLOTMENT_WEST),
                config(FarmingPatches.PHAS_ALLOTMENT_EAST),
                config(FarmingPatches.ARDOUGNE_ALLOTMENT_NORTH),
                config(FarmingPatches.ARDOUGNE_ALLOTMENT_SOUTH)));
        player.sendConfig(HERB_PATCH_CONFIG, sharedPatchConfigValue(
                config(FarmingPatches.CATHERBY_HERB), config(FarmingPatches.FALADOR_HERB),
                config(FarmingPatches.ARDOUGNE_HERB), config(FarmingPatches.PHAS_HERB)));
        player.sendConfig(FLOWER_PATCH_CONFIG, sharedPatchConfigValue(
                config(FarmingPatches.CATHERBY_FLOWER), config(FarmingPatches.FALADOR_FLOWER),
                config(FarmingPatches.ARDOUGNE_FLOWER), config(FarmingPatches.PHAS_FLOWER)));
        player.sendConfig(MAIN_TREE_CONFIG, treeConfigValue(
                config(FarmingPatches.VARROCK_TREE), config(FarmingPatches.LUMBRIDGE_TREE),
                config(FarmingPatches.TAVERLY_TREE), config(FarmingPatches.FALADOR_TREE)));
        player.sendConfig(MAIN_HOPS_CONFIG, hopsConfigValue(
                config(FarmingPatches.LUMBRIDGE_HOPS), config(FarmingPatches.CAMELOT_HOPS), 0, 0));

        int config = 0;

        switch (closest) {
            case ARDOUGNE_HERB:
            case ARDOUGNE_FLOWER:
            case ARDOUGNE_ALLOTMENT_NORTH:
            case ARDOUGNE_ALLOTMENT_SOUTH:
            case PHAS_HERB:
            case PHAS_FLOWER:
            case PHAS_ALLOTMENT_WEST:
            case PHAS_ALLOTMENT_EAST:
                break;
            case CATHERBY_FRUIT_TREE:
            case BRIMHAVEN_FRUIT_TREE:
            case STRONGHOLD_FRUIT_TREE:
            case MAZE_FRUIT_TREE:
            case LLETYA_FRUIT_TREE:
                config = fruitTreeConfigValue(
                        config(FarmingPatches.BRIMHAVEN_FRUIT_TREE),
                        config(FarmingPatches.CATHERBY_FRUIT_TREE),
                        config(FarmingPatches.STRONGHOLD_FRUIT_TREE),
                        config(FarmingPatches.MAZE_FRUIT_TREE));
                player.sendConfig(FRUIT_TREE_CONFIG, config);
                break;
            case VARROCK_TREE:
            case FALADOR_TREE:
            case TAVERLY_TREE:
            case LUMBRIDGE_TREE:
                break;
            case LUMBRIDGE_HOPS:
            case CAMELOT_HOPS:
                break;
            case RIMMINGTON_BUSH:
            case ARDOUGNE_BUSH:
            case ETCETRIA_BUSH:
            case Champions_BUSH:
                player.sendConfig(MAIN_BUSHES_CONFIG, bushesConfigValue(
                        config(FarmingPatches.ETCETRIA_BUSH), config(FarmingPatches.ARDOUGNE_BUSH),
                        config(FarmingPatches.Champions_BUSH), config(FarmingPatches.RIMMINGTON_BUSH)));
                break;
        }

    }

    static int fruitTreeConfigValue(int brimhaven, int catherby, int stronghold, int village) {
        return (brimhaven << 16) | (catherby << 24) | stronghold | (village << 8);
    }

    static int treeConfigValue(int varrock, int lumbridge, int taverly, int falador) {
        return (varrock << 16) | (lumbridge << 24) | taverly | (falador << 8);
    }

    static int hopsConfigValue(int lumbridge, int mcGrubor, int yanille, int entrana) {
        return (lumbridge << 16) | (mcGrubor << 24) | yanille | (entrana << 8);
    }

    static int bushesConfigValue(int etceteria, int ardougne, int championsGuild, int rimmington) {
        return (etceteria << 16) | (ardougne << 24) | championsGuild | (rimmington << 8);
    }

    static int sharedPatchConfigValue(int catherbyState, int faladorState, int ardougneState, int phasmatysState) {
        return (phasmatysState << 24) | (ardougneState << 16) | (catherbyState << 8) | faladorState;
    }

    static int allotmentConfigValue(int catherbyNorth, int catherbySouth, int faladorNorth, int faladorSouth) {
        return (catherbySouth << 24) | (catherbyNorth << 16) | (faladorSouth << 8) | faladorNorth;
    }

    static int phasmatysArdougneConfigValue(int phasmatysNorthWest, int phasmatysSouthEast,
                                           int ardougneNorth, int ardougneSouth) {
        return (phasmatysSouthEast << 24) | (phasmatysNorthWest << 16) | (ardougneSouth << 8) | ardougneNorth;
    }

    static FarmingPatches closestPatch(int x, int y) {
        FarmingPatches closest = null;
        long closestDistance = Long.MAX_VALUE;
        for (FarmingPatches patch : FarmingPatches.values()) {
            long deltaX = (long) x - patch.bottomLeft.getX();
            long deltaY = (long) y - patch.bottomLeft.getY();
            long distance = deltaX * deltaX + deltaY * deltaY;
            if (distance < closestDistance) {
                closest = patch;
                closestDistance = distance;
            }
        }
        return closest;
    }

    public boolean fillWateringCans(int item, int objectId, int x, int y) {
        if (objectId == 15936) {
            int[] cans = {5331, 5333, 5334, 5335, 5336, 5337, 5338, 5339};
            int full = 5340;
            for (int can : cans) {
                if (can == item) {
                    player.setTickable((container, player1) -> {
                        if (container.getTicks() == 3) {
                            for (int i = 0; i < 28; i++) {
                                for (int can1 : cans) {
                                    if (can1 == player.playerItems[i] - 1) {
                                        player.deleteItem(can1, 1);
                                        player.addItem(full, 1);
                                        player.startAnimation(2295);
                                        //player.facePosition(new Position(x, y));
                                        player.sendMessage("You fill the can with water.");
                                        return;
                                    }
                                }
                            }
                            container.stop();
                        }
                    });
                    return true;
                }
            }
        }
        return false;
    }

    public void clear() {
        for (int i = 0; i < plants.length; i++) {
            plants[i] = null;
        }

        for (int i = 0; i < patches.length; i++) {
            patches[i] = new GrassyPatch();
        }
    }

    public void insert(Plant patch) {
        for (int i = 0; i < plants.length; i++)
            if (plants[i] == null) {
                plants[i] = patch;
                break;
            }
    }

    public boolean inhabited(int x, int y) {
        for (int i = 0; i < plants.length; i++) {
            if (plants[i] != null) {
                FarmingPatches patch = plants[i].getPatch();
                if ((x >= patch.bottomLeft.getX()) && (y >= patch.bottomLeft.getY()) && (x <= patch.topLeft.getX()) && (y <= patch.topLeft.getY())) {
                    if (isPatchException(x, y, patch)) {
                        continue;
                    }
                    return true;
                }
            }
        }

        return false;
    }

    public int getGrassyPatch(int x, int y) {
        for (int i = 0; i < FarmingPatches.values().length; i++) {
            FarmingPatches patch = FarmingPatches.values()[i];
            if (x >= patch.bottomLeft.getX() && y >= patch.bottomLeft.getY() && x <= patch.topLeft.getX() && y <= patch.topLeft.getY()) {
                if (!isPatchException(x, y, patch)) {
                    if (inhabited(x, y) || patches[i] == null)
                        break;
                    return i;
                }
            }
        }

        return -1;
    }

    public Plant getPlantedPatch(int x, int y) {
        for (int i = 0; i < FarmingPatches.values().length; i++) {
            FarmingPatches patch = FarmingPatches.values()[i];
            if (x >= patch.bottomLeft.getX() && y >= patch.bottomLeft.getY() && x <= patch.topLeft.getX() && y <= patch.topLeft.getY()) {
                if (!isPatchException(x, y, patch)) {
                    for (Plant plant : plants) {
                        if (plant != null && plant.patch == patch.ordinal()) {
                            return plant;
                        }
                    }
                }
            }
        }

        return null;
    }

    public Plant getPlantedTree(int x, int y) {
        Plant plant = getPlantedPatch(x, y);
        if (plant != null && isTreePatch(plant.getPatch())) {
            return plant;
        }

        for (Plant planted : plants) {
            if (planted == null || !isTreePatch(planted.getPatch())) {
                continue;
            }
            FarmingPatches patch = planted.getPatch();
            if (x >= patch.bottomLeft.getX() - 2 && y >= patch.bottomLeft.getY() - 2
                    && x <= patch.topLeft.getX() + 2 && y <= patch.topLeft.getY() + 2) {
                return planted;
            }
        }
        return null;
    }

    private boolean isTreePatch(FarmingPatches patch) {
        return patch.seedType == SeedType.TREE || patch.seedType == SeedType.FRUIT_TREE;
    }

    public boolean chopTree(Plant plant) {
        if (plant == null || !plant.canBeChopped()) {
            return false;
        }
        plant.setTime();
        plant.setChopped(true);
        doConfig();
        return true;
    }

    private boolean isPatchException(int x, int y, FarmingPatches patch) {
        if(x == 3054 && y == 3307 && patch != FarmingPatches.FALADOR_FLOWER)
            return true;
        if (x == 3601 && y == 3525 && patch != FarmingPatches.PHAS_FLOWER)
            return true;
        return false;
    }

    public boolean click(client player, int x, int y, int option) {
        int grass = getGrassyPatch(x, y);
        if (grass != -1) {
            if (option == 1) {
                patches[grass].click(player, option, grass);
            }
            return true;
        } else {
            Plant plant = getPlantedPatch(x, y);

            if (plant != null) {
                plant.click(player, option);
                return true;
            }
        }

        return false;
    }

    public void remove(Plant plant) {
        for (int i = 0; i < plants.length; i++) {
            if ((plants[i] != null) && (plants[i] == plant)) {
                patches[plants[i].getPatch().ordinal()].setTime();
                plants[i] = null;
                doConfig();
                return;
            }
        }
    }

    public boolean useItemOnPlant(int item, int x, int y) {
        if (item == ItemIDs.RAKE) {
            int patch = getGrassyPatch(x, y);
            if (patch != -1) {
                patches[patch].rake(player, patch);
                return true;
            }
        }

        Plant plant = getPlantedPatch(x, y);
        if (plant != null) {
            plant.useItemOnPlant(player, item);
            return true;
        }

        return false;
    }

    public boolean plant(int seed, int x, int y) {
        if (!Plants.isSeed(seed)) {
            return false;
        }
        boolean sapling = false;
        for (FarmingPatches patch : FarmingPatches.values()) {
            if ((x >= patch.bottomLeft.getX()) && (y >= patch.bottomLeft.getY()) && (x <= patch.topLeft.getX()) && (y <= patch.topLeft.getY())) {
                if (isPatchException(x, y, patch)) {
                    continue;
                }
                if (!patches[patch.ordinal()].isRaked()) {
                    player.sendMessage("This patch needs to be raked before anything can grow in it.");
                    return true;
                }

                for (Plants plant : Plants.values()) {
                    if (plant.seed == seed) {
                        if (player.getLevelForXP(player.playerXP[Skill.FARMING.id]) >= plant.level) {
                            if (inhabited(x, y)) {
                                player.sendMessage("There are already seeds planted here.");
                                return true;
                            }
                            if (patch.seedType != plant.type) {
                                player.sendMessage("You can't plant this type of seed here.");
                                return true;
                            }
                            if(!player.playerHasItem(seed, plant.seedAmount)){
                                player.sendMessage("You need "+plant.seedAmount+" of "+player.getItemName(plant.seed).toLowerCase()+" to plant this.");
                                return false;
                            }
                            String type = sapling ? "sapling" : "seed";
                            if (player.playerHasItem(sapling ? 5325 : 5343, 1)) {
                                player.startAnimation(sapling ? 830 : 2291);
                                player.sendMessage("You plant the "+ player.getItemName(plant.seed).toLowerCase()+" in the dirt.");
                                player.deleteItem(seed, plant.seedAmount);
                                if(player.getItemName(plant.seed).toLowerCase().contains("sapling")){
                                    player.addItem(ItemIDs.PLANT_POT, 1);
                                }
                                Plant planted = new Plant(patch.ordinal(), plant.ordinal());
                                planted.setTime();
                                insert(planted);
                                if (player.playerHasItem(25025)) { // Magic watering can (doesn't exist in osrs)
                                    planted.watered = -1;
                                    planted.magicCan = true;
                                    player.sendMessage("Your magic watering can waters and fertilizes the soil.");
                                }
                                doConfig();
                                player.addSkillXP((int)plant.plantExperience, Skill.FARMING.id);
                            } else {
                                String name = player.getItemName(plant.seed);
                                player.sendMessage("You need a " + (sapling ? "gardening trowel" : "seed dibber") + " to plant " + type +"s.");
                            }

                        } else {
                            player.sendMessage("You need a Farming level of " + plant.level + " to plant this.");
                        }

                        return true;
                    }
                }

                return false;
            }
        }

        return false;
    }

    private String getDirectory() {
        return "./Data/farming/";
    }

    private String getFile() {
        return getDirectory() + player.playerName + ".txt";
    }

    public void save() {
        try {
            if (!new File(getDirectory()).exists()) {
                Preconditions.checkState(new File(getDirectory()).mkdirs());
            }
            BufferedWriter writer = new BufferedWriter(new FileWriter(getFile()));
            for (int i = 0; i < patches.length; i++) {
                if (i >= FarmingPatches.values().length)
                    break;
                if (patches[i] != null) {
                    writer.write("[PATCH]");
                    writer.newLine();
                    writer.write("patch: "+i);
                    writer.newLine();
                    writer.write("stage: "+patches[i].stage);
                    writer.newLine();
                    writer.write("time: "+patches[i].time);
                    writer.newLine();
                    writer.write("END PATCH");
                    writer.newLine();
                    writer.newLine();
                }
            }
            for (int i = 0; i < plants.length; i++) {
                if (plants[i] != null) {
                    writer.write("[PLANT]");
                    writer.newLine();
                    writer.write("patch: "+plants[i].patch);
                    writer.newLine();
                    writer.write("plant: "+plants[i].plant);
                    writer.newLine();
                    writer.write("stage: "+plants[i].stage);
                    writer.newLine();
                    writer.write("watered: "+plants[i].watered);
                    writer.newLine();
                    writer.write("harvested: "+plants[i].harvested);
                    writer.newLine();
                    writer.write("chopped: "+plants[i].isChopped());
                    writer.newLine();
                    writer.write("healthChecked: "+plants[i].healthChecked);
                    writer.newLine();
                    writer.write("disease: "+plants[i].disease);
                    writer.newLine();
                    writer.write("diseaseTime: "+plants[i].diseaseTime);
                    writer.newLine();
                    writer.write("dead: "+plants[i].isDead());
                    writer.newLine();
                    writer.write("magicCan: "+plants[i].magicCan);
                    writer.newLine();
                    writer.write("time: "+plants[i].time);
                    writer.newLine();
                    writer.write("END PLANT");
                    writer.newLine();
                    writer.newLine();
                }
            }
            for (int i = 0; i < Compost.CompostBinLocations.values().length; i++) {
                Compost.BinState bin = compost.getBinState(i);
                if (!bin.isEmpty()) {
                    writer.write("[COMPOST BIN]");
                    writer.newLine();
                    writer.write("compostBin: " + i);
                    writer.newLine();
                    writer.write("compostState: " + bin.getState());
                    writer.newLine();
                    writer.write("compostItems: " + bin.getItemCount());
                    writer.newLine();
                    writer.write("compostType: " + bin.getContentType());
                    writer.newLine();
                    writer.write("compostTimer: " + bin.getRottingStartedAt());
                    writer.newLine();
                    writer.write("END COMPOST BIN");
                    writer.newLine();
                    writer.newLine();
                }
            }
            writer.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void load() {
        try {
            if (!new File(getFile()).exists())
                return;
            BufferedReader r = new BufferedReader(new FileReader(getFile()));
            int stage = -1, patch = -1, plant = -1, watered = -1, harvested = -1;
            int compostBin = -1, compostState = 0, compostItems = 0, compostType = 0;
            boolean magicCan = false;
            boolean chopped = false;
            boolean healthChecked = false;
            boolean dead = false;
            int disease = -1;
            long time = -1, compostTimer = 0, diseaseTime = 0;
            while(true) {
                String line = r.readLine();
                if(line == null) {
                    break;
                } else {
                    line = line.trim();
                }
                if (line.startsWith("compostBin"))
                    compostBin = Integer.valueOf(line.substring(line.indexOf(":") + 2));
                else if (line.startsWith("compostState"))
                    compostState = Integer.valueOf(line.substring(line.indexOf(":") + 2));
                else if (line.startsWith("compostItems"))
                    compostItems = Integer.valueOf(line.substring(line.indexOf(":") + 2));
                else if (line.startsWith("compostType"))
                    compostType = Integer.valueOf(line.substring(line.indexOf(":") + 2));
                else if (line.startsWith("compostTimer"))
                    compostTimer = Long.valueOf(line.substring(line.indexOf(":") + 2));
                else if (line.equals("END COMPOST BIN")) {
                    compost.restoreBin(compostBin, compostState, compostItems, compostType, compostTimer);
                    compostBin = -1;
                    compostState = 0;
                    compostItems = 0;
                    compostType = 0;
                    compostTimer = 0;
                }
                else if(line.startsWith("patch"))
                    patch = Integer.valueOf(line.substring(line.indexOf(":")+2));
                else if(line.startsWith("stage"))
                    stage = Integer.valueOf(line.substring(line.indexOf(":")+2));
                else if(line.startsWith("plant"))
                    plant = Integer.valueOf(line.substring(line.indexOf(":")+2));
                else if(line.startsWith("watered"))
                    watered = Integer.valueOf(line.substring(line.indexOf(":")+2));
                else if(line.startsWith("harvested"))
                    harvested = Integer.valueOf(line.substring(line.indexOf(":")+2));
                else if(line.startsWith("chopped"))
                    chopped = Boolean.valueOf(line.substring(line.indexOf(":")+2));
                else if(line.startsWith("healthChecked"))
                    healthChecked = Boolean.valueOf(line.substring(line.indexOf(":")+2));
                else if(line.startsWith("diseaseTime"))
                    diseaseTime = Long.valueOf(line.substring(line.indexOf(":")+2));
                else if(line.startsWith("disease"))
                    disease = Integer.valueOf(line.substring(line.indexOf(":")+2));
                else if(line.startsWith("dead"))
                    dead = Boolean.valueOf(line.substring(line.indexOf(":")+2));
                else if(line.startsWith("magicCan"))
                    magicCan = Boolean.valueOf(line.substring(line.indexOf(":")+2));
                else if(line.startsWith("time"))
                    time = Long.valueOf(line.substring(line.indexOf(":")+2));
                else if(line.equals("END PATCH") && patch >= 0) {
                    patches[patch].stage = (byte)stage;
                    patches[patch].time = time;
                    patch = -1;
                }
                else if(line.equals("END PLANT") && patch >= 0) {
                    plants[patch] = new Plant(patch, plant);
                    plants[patch].watered = (byte) watered;
                    plants[patch].stage = (byte) stage;
                    plants[patch].harvested = (byte) harvested;
                    plants[patch].setChopped(chopped);
                    plants[patch].time = time;
                    plants[patch].magicCan = magicCan;
                    plants[patch].healthChecked = healthChecked;
                    plants[patch].disease = (byte) disease;
                    plants[patch].diseaseTime = diseaseTime;
                    plants[patch].setDead(dead);
                    healthChecked = false;
                    chopped = false;
                    disease = -1;
                    diseaseTime = 0;
                    dead = false;
                    patch = -1;
                }
            }
            r.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


//Catherby
//		504(<<0) = Fruit Tree
//		504(<<24) = Herb
//		504(<<16) = Flower
//		504(<<8) = South Allotment
//		504(<<0) = North Allotment
//		511(<<24) = Compost Bin
//		Falador
//		504(<<0) = Tree
//		504(<<24) = Herb
//		504(<<16) = Flower
//		504(<<8) = South Allotment
//		504(<<0) = North Allotment
//		511(<<0) = Compost Bin
//		Ardougne
//		504(<<24) = Herb
//		504(<<16) = Flower
//		504(<<8) = South Allotment
//		504(<<0) = North Allotment
//		504(<<24) = Compost Bin
//		504(<<0) = Bush
//		Port Phasmatys
//		504(<<24) = Herb
//		504(<<16) = Flower
//		504(<<8) = South Allotment
//		504(<<0) = North Allotment
//		511(<<16) = Compost Bin
//		Lumbridge
//		504(<<0) = Tree
//		Taverley
//		504(<<0) = Tree
//		Varrock
//		504(<<0) = Tree
//		504(<<0) = Bush
//		Gnome Stronghold
//		504(<<0) = Tree
//		504(<<8) = Fruit Tree
//		Tree Gnome Village
//		504(<<0) = Fruit Tree
//		Brimhaven
//		504(<<0) = Fruit Tree
//		Rimmington
//		504(<<0) = Bush
//		Etceteria
//		504(<<0) = Bush
//		Al Kharid
//		504(<<0) = Cactus
//		farming guild redwood
//		2077(<<0)