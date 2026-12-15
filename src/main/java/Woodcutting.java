
public class Woodcutting {



    private static final Woodcutting INSTANCE = new Woodcutting();

    public boolean chop(client c, int objectId, int x, int y) {
        return chop(c, objectId, x, y, false);
    }

    static boolean isCheckHealthAction(String action) {
        return action != null && (action.toLowerCase().contains("check-health")
                || action.toLowerCase().contains("check health"));
    }

    static boolean isChopAction(String action) {
        return action != null && action.toLowerCase().contains("chop");
    }

    static boolean shouldCheckFarmTreeHealth(String action, Plant farmingTree) {
        return farmingTree.needsTreeHealthCheck()
                && (isCheckHealthAction(action) || action == null || isChopAction(action));
    }

    static boolean shouldChopFarmTree(String action, Plant farmingTree) {
        return farmingTree.canBeChopped()
                && (isChopAction(action) || action == null || isCheckHealthAction(action));
    }

    public boolean chopFarmingTree(client c, int objectId, int x, int y) {
        return chop(c, objectId, x, y, true);
    }

    private boolean chop(client c, int objectId, int x, int y, boolean allowFruitTree) {
        Plant farmingTree = c.getFarming().getPlantedTree(x, y);
        if (farmingTree != null && farmingTree.getPatch().seedType == SeedType.FRUIT_TREE && !allowFruitTree) {
            return false;
        }
        Tree tree;
        if (farmingTree != null) {
            if (farmingTree.isChopped()) {
                c.sendMessage("This tree has been cut down to a stump.");
                return true;
            }
            if (farmingTree.getPatch().seedType == SeedType.TREE) {
                String action = c.getFarming().getObjectAction(objectId, 0);
                boolean checkHealthAction = shouldCheckFarmTreeHealth(action, farmingTree);
                boolean chopAction = shouldChopFarmTree(action, farmingTree);
                if (action != null && !isCheckHealthAction(action) && !isChopAction(action)) {
                    return false;
                }
                if (checkHealthAction) {
                    if (farmingTree.stage < Plants.values()[farmingTree.plant].stages) {
                        c.sendMessage("This farming tree is still growing.");
                    } else {
                        farmingTree.checkTreeHealth(c);
                    }
                    return true;
                }
                if (!chopAction) {
                    if (farmingTree.isDead() || farmingTree.isDiseased()) {
                        c.sendMessage("This farming tree cannot be cut down in its current state.");
                    } else if (farmingTree.stage < Plants.values()[farmingTree.plant].stages) {
                        c.sendMessage("This farming tree is still growing.");
                    } else {
                        c.sendMessage("You need to check this tree's health before chopping it.");
                    }
                    return true;
                }
            }
            if (farmingTree.isDead() || farmingTree.isDiseased()) {
                c.sendMessage("This farming tree cannot be cut down in its current state.");
                return true;
            }
            if (farmingTree.stage < Plants.values()[farmingTree.plant].stages) {
                c.sendMessage("This farming tree is still growing.");
                return true;
            }
            if (!farmingTree.healthChecked) {
                c.sendMessage("You need to check this tree's health before chopping it.");
                return true;
            }
            tree = Tree.forFarmingPlant(farmingTree.plant);
            if (tree == null) {
                return true;
            }
        } else {
            tree = Tree.forObject(objectId);
            if (tree == null) {
                return false;
            }
        }
        // c.face(x, y);
        if (c.playerLevel[c.playerWoodcutting] < tree.getLevelRequired()) {
            c.sendMessage("You do not have the woodcutting level required to cut this tree down.");
            return true;
        }
        Hatchet hatchet = Hatchet.getBest(c);
        if (hatchet == null) {
            c.sendMessage("You must have an axe and the level required to cut this tree down.");
            return true;
        }
        if (c.freeSlots() == 0) {
            c.sendMessage("You must have at least one free inventory space to do this.");
            return true;
        }
        if (farmingTree == null && server.getGlobalObjects().exists(tree.getStumpId(), x, y)) {
            c.sendMessage("This tree has been cut down to a stump, you must wait for it to grow.");
            return true;
        }
        if (farmingTree != null && !farmingTree.startChopping()) {
            c.sendMessage("You are already cutting this farming tree.");
            return true;
        }
        c.getSkilling().stop();
        c.sendMessage("You swing your axe at the tree.");
        c.setAnimation(hatchet.getAnimation());
        //c.getPA().sendSound(soundList.TREE_CUT_BEGIN, 100, 0);
        c.getSkilling().setSkill(Skill.WOODCUTTING);
        CycleEvent woodcuttingEvent = new WoodcuttingEvent(c, tree, hatchet, objectId, x, y, farmingTree);
        c.getSkilling().add(woodcuttingEvent, 1);
        return true;
    }

    public static Woodcutting getInstance() {
        return INSTANCE;
    }
}

