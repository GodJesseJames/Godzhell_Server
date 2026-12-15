import com.google.common.collect.Lists;

import java.util.List;

public class Plant {

    static final int FRUIT_TREE_CHECK_HEALTH_OPTION = 2;
    static final int FRUIT_TREE_PICK_FRUIT_OPTION = 1;

    public int patch;
    public int plant;
    public long time = 0;
    public byte stage = 0;
    public byte disease = -1;
    public long diseaseTime = 0;
    public byte watered = 0;
    public boolean magicCan = false;

    private boolean dead = false;

    public byte harvested = 0;
    boolean harvesting = false;
    private boolean chopped = false;
    private boolean chopping = false;
    public boolean healthChecked = false;

    public Plant(int patchId, int plantId) {
        patch = patchId;
        plant = plantId;
    }

    public void water(client player, int item) {
        if (item == 5332) {
            return;
        }

        if (!requiresWatering(getPatch().seedType)) {
            player.sendMessage("This patch doesn't need watering.");
            return;
        }

        if (isWatered()) {
            player.sendMessage("Your plants have already been watered.");
            return;
        }

        int usedCan = wateringCanAfterUse(item);
        if (usedCan == -1) {
            player.sendMessage("Your watering can is empty.");
            return;
        }

        int canSlot = item == 25025 ? -1 : player.getItemSlot(item);
        if (item != 25025 && !player.deleteItem(item, canSlot, 1)) {
            return;
        }
        if (item != 25025) {
            player.addItem(usedCan, 1);
        }

        player.sendMessage("You water the plant.");
        player.startAnimation(2293);
        watered = -1;
        doConfig(player);
    }

    public void setTime() {
        time = System.currentTimeMillis();
    }

    public void click(client player, int option) {
        Plants plant = Plants.values()[this.plant];
        if (plant.type == SeedType.TREE) {
            if (option == 2) {
                if (chopped) {
                    player.sendMessage("This tree has been cut down to a stump.");
                } else {
                    statusMessage(player, plant);
                }
            }
            return;
        }
        if (plant.type == SeedType.BUSH) {
            if (option == 1) {
                if (dead) {
                    player.sendMessage("Oh dear, your plants have died!");
                } else if (isDiseased()) {
                    player.sendMessage("Your plants are diseased!");
                } else if (stage == plant.stages) {
                    if (healthChecked) {
                        harvestBush(player, plant);
                    } else {
                        checkBushHealth(player, plant);
                    }
                } else {
                    statusMessage(player, plant);
                }
            } else if (option == 2) {
                statusMessage(player, plant);
            }
            return;
        }
        if (plant.type == SeedType.FRUIT_TREE) {
            if (!FruitTreeHarvestRules.isMature(stage, plant.stages)) {
                statusMessage(player, plant);
            } else if (option == FRUIT_TREE_CHECK_HEALTH_OPTION) {
                checkTreeHealth(player, plant);
            } else if (option == FRUIT_TREE_PICK_FRUIT_OPTION) {
                harvestFruitTree(player, plant);
            }
            return;
        }
        if (option == 1) {
            if (stage == plant.stages) {
                harvest(player);
            } else if (plant.type == SeedType.HERB) {
                statusMessage(player, plant);
            }
        } else if ((option == 2)) {
            statusMessage(player, plant);
        }
    }

    private void checkBushHealth(client player, Plants plant) {
        player.sendMessage("You examine the bush for signs of disease and find that it's in perfect health.");
        player.addSkillXP((int) plant.checkHealthExperience * player.expRate, Skill.FARMING.id);
        healthChecked = true;
        doConfig(player);
    }

    private void checkTreeHealth(client player, Plants plant) {
        if (dead) {
            player.sendMessage("Oh dear, your plants have died!");
        } else if (isDiseased()) {
            player.sendMessage("Your plants are diseased!");
        } else if (healthChecked) {
            player.sendMessage("You have already checked this tree's health.");
        } else {
            player.sendMessage("You examine the tree for signs of disease and find that it's in perfect health.");
            player.addSkillXP((int) plant.checkHealthExperience*player.expRate, Skill.FARMING.id);
            healthChecked = true;
            doConfig(player);
        }
    }

    public void checkTreeHealth(client player) {
        checkTreeHealth(player, Plants.values()[plant]);
    }

    private void harvestFruitTree(final client player, final Plants plant) {
        if (dead) {
            player.sendMessage("Oh dear, your plants have died!");
            return;
        }
        if (isDiseased()) {
            player.sendMessage("Your plants are diseased!");
            return;
        }
        if (!FruitTreeHarvestRules.canPick(stage, plant.stages, harvested)) {
            player.sendMessage("This tree has no fruit ready to pick.");
            return;
        }
        if (player.freeInventorySlots() <= 0) {
            player.sendMessage("Not enough space in your inventory.");
            return;
        }

        player.startAnimation(832);
        player.setTickable((container, player1) -> {
            if (container.getTicks() == 2) {
                if (player.freeInventorySlots() <= 0) {
                    player.sendMessage("Not enough space in your inventory.");
                    container.stop();
                    return;
                }
                if (!FruitTreeHarvestRules.canPick(stage, plant.stages, harvested)) {
                    player.sendMessage("This tree has no fruit ready to pick.");
                    container.stop();
                    return;
                }

                player.sendMessage("You harvest the crop, and pick a fruit.");
                player.addItem(plant.harvest, 1);
                player.addSkillXP((int) plant.harvestExperience*player.expRate, Skill.FARMING.id);
                harvested = (byte) FruitTreeHarvestRules.nextHarvestedCount(harvested);
                if (harvested >= FruitTreeHarvestRules.FRUIT_CAPACITY) {
                    setTime();
                }
                doConfig(player);
                container.stop();
            }
        });
    }

    private void statusMessage(client player, Plants plant) {
        if (dead) {
            player.sendMessage("Oh dear, your plants have died!");
        } else if (isDiseased()) {
            player.sendMessage("Your plants are diseased!");
        } else if (stage == plant.stages) {
            player.sendMessage("Your plants are healthy and ready to harvest.");
        } else {
            int stagesLeft = plant.stages - stage;
            String s = "Your plants are healthy";
            if (!isWatered() && requiresWatering(getPatch().seedType))
                s += " but need some water to survive.";
            else {
                s += " and are currently growing (about " + (stagesLeft * (plant.getMinutes() / plant.stages)) + " minutes remain).";
            }
            player.sendMessage(s);
        }
    }

    public void harvest(final client player) {
        if(harvesting)
            return;
        List<Integer> harvestItemNeeded = Lists.newArrayList();
        harvestItemNeeded.add(getPatch().harvestItem);
        if (getPatch().harvestItem == ItemIDs.SECATEURS) {
            harvestItemNeeded.add(ItemIDs.MAGIC_SECATEURS);
            harvestItemNeeded.add(ItemIDs.MAGIC_SECATEURS);
        }

        if (harvestItemNeeded.stream().anyMatch(item -> player.playerHasItem(item) || player.isWearingItem(item))) {
            final Plant instance = this;
            player.setTickable((container, player1) -> {
                if (container.getTicks() % 3 == 0) {
                    if (player.freeInventorySlots() == 0) {
                        player.sendMessage("Your inventory is full.");
                        container.stop();
                        return;
                    }
                    player.startAnimation(2282);
                    int id = Plants.values()[plant].harvest;

                    player.addItem(id, 1);


                    String name = player.getItemName(Plants.values()[plant].harvest);
                    if (name.endsWith("s"))
                        name = name.substring(0, name.length() - 1);
                    player.sendMessage("You harvest " + misc.anOrA(name) + " " + name + ".");
                    player.addSkillXP((int) Plants.values()[plant].harvestExperience * (1 + (Farming.getFarmingPieces(player) * 0.12))*player.expRate, Skill.FARMING.id);

                    harvested++;

                    int min = 7;
                    if (magicCan)
                        min += 7;
                    if (player.isWearingItem(ItemIDs.MAGIC_SECATEURS))
                        min += 4;

                    //Achievements.increase(player, AchievementType.FARM, 1);
                    if (id == 225) {
                        player.addItem(225, 2);
                        player.getFarming().remove(instance);
                        container.stop();
                        return;
                    }
                    if (getPatch().seedType == SeedType.FLOWER || harvested >= min && misc.random(4) <= 1) {
                        player.getFarming().remove(instance);
                        container.stop();
                        return;
                    }
                }
            });

        } else {
            String name = player.getItemName(FarmingPatches.values()[patch].harvestItem);
            player.sendMessage("You need " + misc.anOrA(name) + " " + name + " to harvest these plants.");
        }
    }

    private void harvestBush(final client player, final Plants plant) {
        if (harvesting) {
            return;
        }
        if (player.freeInventorySlots() <= 0) {
            player.sendMessage("Not enough space in your inventory.");
            return;
        }

        harvesting = true;
        player.startAnimation(832);
        player.setTickable((container, player1) -> {
            if (container.getTicks() == 2) {
                if (dead || isDiseased() || stage != plant.stages) {
                    harvesting = false;
                    container.stop();
                    return;
                }
                if (player.freeInventorySlots() <= 0) {
                    player.sendMessage("Not enough space in your inventory.");
                    harvesting = false;
                    container.stop();
                    return;
                }

                player.sendMessage("You harvest the crop, and pick some berries.");
                player.addItem(plant.harvest, 1);
                player.addSkillXP((int) (plant.harvestExperience * player.expRate), Skill.FARMING.id);
                stage = (byte) Math.max(0, plant.stages - 1);
                healthChecked = false;
                setTime();
                doConfig(player);
                harvesting = false;
                container.stop();
            }
        });
    }

    public boolean useItemOnPlant(final client player, int item) {
        if (item == 952) {
            player.startAnimation(830);
            player.getFarming().remove(this);
            player.setTickable((container, player1) -> {
                if (container.getTicks() == 2) {
                    player.sendMessage("You remove your plants from the plot.");
                    player.startAnimation(65535);
                    container.stop();
                }
            });
            return true;
        }
        if (item == 6036) {
            if (dead) {
                player.sendMessage("Your plant is dead!");
            } else if (isDiseased()) {
                player.sendMessage("You cure the plant.");
                player.startAnimation(2288);
                player.deleteItem(6036, 1);
                disease = -1;
                diseaseTime = 0;
                doConfig(player);
            } else {
                player.sendMessage("Your plant does not need this.");
            }

            return true;
        }
        if ((item >= 5331) && (item <= 5340) || item == 25025) {
            water(player, item);
            return true;
        }

        return false;
    }

    public void process(client player) {
        if (chopped) {
            if (respawnIfReady(System.currentTimeMillis())) {
                player.getFarming().doConfig();
            }
            return;
        }
        Plants plant = Plants.values()[this.plant];
        if (plant.type == SeedType.TREE && stage >= plant.stages && healthChecked) {
            return;
        }
        if (dead) {
            return;
        }
        int grow = plant.getMinutes() / plant.stages;
        if (grow == 0)
            grow = 1;
        if (plant.type == SeedType.BUSH && isDiseased()) {
            if ((System.currentTimeMillis() - diseaseTime) / 60_000 >= grow) {
                dead = true;
                player.getFarming().doConfig();
            }
            return;
        }

        if (plant.type == SeedType.FRUIT_TREE && stage >= plant.stages) {
            if (FruitTreeHarvestRules.shouldRegrow(stage, plant.stages, harvested, time, System.currentTimeMillis())) {
                harvested = 0;
                setTime();
                player.getFarming().doConfig();
            }
            return;
        }
        if (stage >= plant.stages) {
            return;
        }

        long elapsed = (System.currentTimeMillis() - time) / 60_000;

//		if (Server.isDebug()) {
//			elapsed = plant.minutes * plant.stages;
//		}
        if (elapsed >= grow) {
            for (int i = 0; i < elapsed / grow; i++) {
                if (isWatered() || !requiresWatering(getPatch().seedType)) {
                    stage++;
                    player.getFarming().doConfig();
                    if (stage >= plant.stages) {
                        player.sendMessage("A seed you planted has finished growing!");
                        return;
                    }
                    if (plant.type == SeedType.BUSH && stage >= 1 && stage < plant.stages && misc.random(100) < 20) {
                        disease = 0;
                        setTime();
                        diseaseTime = time;
                        player.getFarming().doConfig();
                        return;
                    }
                }

            }
            setTime();
        }
    }

    public void doConfig(client player) {
        player.getFarming().doConfig();
    }

    public int getConfig() {
        Plants plants = Plants.values()[plant];
        if ((plants.type == SeedType.TREE || plants.type == SeedType.FRUIT_TREE) && chopped) {
            return plants.treeStump;
        }
        if (plants.type == SeedType.BUSH) {
            int state = dead ? 2 : isDiseased() ? 1 : 0;
            if (state == 0 && stage >= plants.stages && !healthChecked) {
                return (3 << 6) + plants.checkHealth;
            }
            if (plants.seed == ItemIDs.POISON_IVY_SEED) {
                return plants.healthy + stage + (state == 1 ? 12 : state == 2 ? 20 : 0);
            }
            return (state << 6) + plants.healthy + stage - (state == 2 ? 1 : 0);
        }
        if (plants.type == SeedType.TREE && healthChecked) {
            return plants.checkHealth;
        }
        if (plants.type == SeedType.FRUIT_TREE) {
            if (healthChecked && harvested == 0) {
                return plants.checkHealth;
            }
            return FruitTreeHarvestRules.visibleState(stage, plants.stages, plants.healthy, plants.dead, harvested);
        }
        return (plants.healthy + stage + (isWatered() && stage == 0 ? 64 : 0));
    }

    public boolean canBeChopped() {
        Plants plants = Plants.values()[plant];
        return (plants.type == SeedType.TREE || plants.type == SeedType.FRUIT_TREE)
                && stage >= plants.stages && !dead && !isDiseased() && healthChecked && !chopped;
    }

    boolean needsTreeHealthCheck() {
        Plants plants = Plants.values()[plant];
        return plants.type == SeedType.TREE && stage >= plants.stages && !dead && !isDiseased()
                && !healthChecked && !chopped;
    }

    public boolean startChopping() {
        if (!canBeChopped() || chopping) {
            return false;
        }
        chopping = true;
        return true;
    }

    public void setChopping(boolean chopping) {
        this.chopping = chopping;
    }

    public boolean isChopped() {
        return chopped;
    }

    boolean respawnIfReady(long currentTimeMillis) {
        if (!chopped || currentTimeMillis < time) {
            return false;
        }
        Tree tree = Tree.forFarmingPlant(plant);
        if (tree == null || currentTimeMillis - time < tree.getRespawnTimeMillis()) {
            return false;
        }

        setChopped(false);
        harvested = 0;
        time = currentTimeMillis;
        return true;
    }

    public void setChopped(boolean chopped) {
        this.chopped = chopped;
        if (chopped) {
            chopping = false;
        }
    }

    public FarmingPatches getPatch() {
        return FarmingPatches.values()[patch];
    }

    public boolean isDiseased() {
        return disease > -1;
    }

    public boolean isDead() {
        return dead;
    }

    public void setDead(boolean dead) {
        this.dead = dead;
    }

    public boolean isWatered() {
        return watered == -1;
    }

    static boolean requiresWatering(SeedType type) {
        return type != SeedType.HERB && type != SeedType.FRUIT_TREE && type != SeedType.BUSH&& type != SeedType.TREE;
    }

    static int wateringCanAfterUse(int item) {
        return item == 25025 ? item : SaplingSystem.wateringCanAfterUse(item);
    }
}