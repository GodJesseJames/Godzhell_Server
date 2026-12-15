/**
 * GateHandler
 * @author Andrew (Mr Extremez)
 */
public class GateHandler {

    public  int gateAmount = 0;
    public static int gateTicks = 100;

    public static boolean isGate(int objectId) {
        ObjectDef objectDef = ObjectDef.getObjectDef(objectId);
        return objectDef != null && isGateName(objectDef.name);
    }

    static boolean isGateName(String objectName) {
        return objectName != null && objectName.toLowerCase(java.util.Locale.ROOT).contains("gate");
    }

    static int getOpenGateOffsetX(int face) {
        switch (Math.floorMod(face, 4)) {
            case 0:
                return -1;
            case 2:
                return 1;
            default:
                return 0;
        }
    }

    static int getOpenGateOffsetY(int face) {
        switch (Math.floorMod(face, 4)) {
            case 1:
                return 1;
            case 3:
                return -1;
            default:
                return 0;
        }
    }

    protected boolean isInGateArea(client player, int minX, int maxX, int minY, int maxY) {
        return player.objectX >= minX && player.objectX <= maxX
                && player.objectY >= minY && player.objectY <= maxY;
    }

    public void spawnGate(client player, int objectId, int newObjectX, int newObjectY, int height, int face) {
        server.getGlobalObjects().add(new GlobalObject(objectId, newObjectX, newObjectY, height, face, 0, 0));

        // player.getPacketSender().sendSound(SoundList.OPEN_GATE, 100, 0);
    }

    public boolean openUnmappedGate(client player, int objectId, int objectX, int objectY, int height, int face, int type) {
        if (!isGate(objectId) || player.getGateHandler().gateAmount != 0) {
            return false;
        }
        Region region = Region.getRegion(objectX, objectY);
        if (region == null) {
            return false;
        }

        int oldFace = Math.floorMod(face, 4);
        int openX = objectX + getOpenGateOffsetX(oldFace);
        int openY = objectY + getOpenGateOffsetY(oldFace);
        int openFace = (oldFace + 1) & 3;

        region.setClipToZero(objectX, objectY, height);
        server.getGlobalObjects().add(new GlobalObject(-1, objectX, objectY, height, oldFace, type, 0));
        server.getGlobalObjects().add(new GlobalObject(objectId, openX, openY, height, openFace, type, 0));
        player.getGateHandler().gateAmount = 1;
        server.getGlobalObjects().singleGateTicks(player, objectId, objectX, objectY, openX, openY,
                height, oldFace, type, player.getGateHandler().gateTicks);
        return true;
    }

    public void openSingleGate(client player, int objectId, int newObjectX, int newObjectY, int oldObjectX, int oldObjectY, int walkX, int walkY, int newFace, int oldFace) {
        if (isGate(objectId) && player.getGateHandler().gateAmount == 0) {
            spawnGate(player, -1, oldObjectX, oldObjectY, player.heightLevel, 0);
            spawnGate(player, objectId, newObjectX, newObjectY, player.heightLevel, newFace);
            player.getGateHandler().gateAmount = 1;
            player.walkTo(walkX, walkY);
            server.getGlobalObjects().singleGateTicks(player, objectId, oldObjectX, oldObjectY, newObjectX, newObjectY, player.heightLevel, oldFace, 2);
        }
    }

    private void openDoubleGate(client player, int objectId, int objectId2, int newObjectX, int newObjectY, int newObjectX2, int newObjectY2, int oldObjectX, int oldObjectY, int oldObjectX2, int oldObjectY2, int newFace, int oldFace) {
        if (isGate(objectId) && isGate(objectId2) && player.getGateHandler().gateAmount == 0) {
            spawnGate(player, -1, oldObjectX, oldObjectY, player.heightLevel, 0);
            spawnGate(player, -1, oldObjectX2, oldObjectY2, player.heightLevel, 0);
            spawnGate(player, objectId, newObjectX, newObjectY, player.heightLevel, newFace);
            Region.addObject(objectId, newObjectX, newObjectY, player.heightLevel, 0, newFace);
            player.getGateHandler().gateAmount = 1;
            Region.addWorldObject(objectId, newObjectX, newObjectY, player.heightLevel, 0, newFace);
            spawnGate(player, objectId2, newObjectX2, newObjectY2, player.heightLevel, newFace);
            Region.addObject(objectId2, newObjectX2, newObjectY2, player.heightLevel, 0, newFace);
            Region.addWorldObject(objectId2, newObjectX2, newObjectY2, player.heightLevel, 0, newFace);
            player.getGateHandler().gateAmount = 2;
            GlobalObjects.doubleGateTicks(player, objectId, oldObjectX, oldObjectY, newObjectX, newObjectY, newObjectX2, newObjectY2, player.heightLevel, oldFace, player.getGateHandler().gateTicks);
            GlobalObjects.doubleGateTicks(player, objectId2, oldObjectX2, oldObjectY2, newObjectX, newObjectY, newObjectX2, newObjectY2, player.heightLevel, oldFace, player.getGateHandler().gateTicks);
        } else if (isGate(objectId) && isGate(objectId2) && player.getGateHandler().gateAmount == 2) {
            GlobalObjects.doubleGateTicks(player, objectId, oldObjectX, oldObjectY, newObjectX, newObjectY, newObjectX2, newObjectY2, player.heightLevel, oldFace, 0);
            GlobalObjects.doubleGateTicks(player, objectId2, oldObjectX2, oldObjectY2, newObjectX, newObjectY, newObjectX2, newObjectY2, player.heightLevel, oldFace, 0);
        }
    }

    private void openSpecialGate(client player, int objectId, int objectId2, int newObjectX, int newObjectY, int newObjectX2, int newObjectY2, int oldObjectX, int oldObjectY, int oldObjectX2, int oldObjectY2, int newFace, int newFace2, int oldFace) {
        if (isGate(objectId) && isGate(objectId2) && player.getGateHandler().gateAmount == 0) {
            spawnGate(player, -1, oldObjectX, oldObjectY, player.heightLevel, 0);
            spawnGate(player, -1, oldObjectX2, oldObjectY2, player.heightLevel, 0);
            spawnGate(player, objectId, newObjectX, newObjectY, player.heightLevel, newFace);
            player.getGateHandler().gateAmount = 1;
            Region.addObject(objectId, newObjectX, newObjectY, player.heightLevel, 0, newFace);
            spawnGate(player, objectId2, newObjectX2, newObjectY2, player.heightLevel, newFace2);
            player.getGateHandler().gateAmount = 2;
            Region.addObject(objectId2, newObjectX2, newObjectY2, player.heightLevel, 0, newFace2);
            server.getGlobalObjects().doubleGateTicks(player, objectId, oldObjectX, oldObjectY, newObjectX, newObjectY, newObjectX2, newObjectY2, player.heightLevel, oldFace, player.getGateHandler().gateTicks);
            server.getGlobalObjects().doubleGateTicks(player, objectId2, oldObjectX2, oldObjectY2, newObjectX, newObjectY, newObjectX2, newObjectY2, player.heightLevel, oldFace, player.getGateHandler().gateTicks);
        } else if (isGate(objectId) && isGate(objectId2) && player.getGateHandler().gateAmount == 2) {
            server.getGlobalObjects().doubleGateTicks(player, objectId, oldObjectX, oldObjectY, newObjectX, newObjectY, newObjectX2, newObjectY2, player.heightLevel, oldFace, 0);
            server.getGlobalObjects().doubleGateTicks(player, objectId2, oldObjectX2, oldObjectY2, newObjectX, newObjectY, newObjectX2, newObjectY2, player.heightLevel, oldFace, 0);
        }
    }

    public void openMetalGateWalk(client player, int objectId, int objectId2, int newObjectX, int newObjectY, int newObjectX2, int newObjectY2, int oldObjectX, int oldObjectY, int oldObjectX2, int oldObjectY2, int walkX, int walkY, int newFace, int newFace2, int oldFace) {
        if (isGate(objectId) && isGate(objectId2) && player.getGateHandler().gateAmount == 0) {
            spawnGate(player, -1, oldObjectX, oldObjectY, player.heightLevel, 0);
            spawnGate(player, -1, oldObjectX2, oldObjectY2, player.heightLevel, 0);
            spawnGate(player, objectId, newObjectX, newObjectY, player.heightLevel, newFace);
            player.getGateHandler().gateAmount = 1;
            spawnGate(player, objectId2, newObjectX2, newObjectY2, player.heightLevel, newFace2);
            player.getGateHandler().gateAmount = 2;
            player.walkTo(walkX, walkY);
            server.getGlobalObjects().doubleGateTicks(player, objectId, oldObjectX, oldObjectY, newObjectX, newObjectY, newObjectX2, newObjectY2, player.heightLevel, oldFace, 2);
            server.getGlobalObjects().doubleGateTicks(player, objectId2, oldObjectX2, oldObjectY2, newObjectX, newObjectY, newObjectX2, newObjectY2, player.heightLevel, oldFace, 2);
        } else if (isGate(objectId) && isGate(objectId2) && player.getGateHandler().gateAmount == 2) {
            server.getGlobalObjects().doubleGateTicks(player, objectId, oldObjectX, oldObjectY, newObjectX, newObjectY,
                    newObjectX2, newObjectY2, player.heightLevel, oldFace, 0);
            server.getGlobalObjects().doubleGateTicks(player, objectId2, oldObjectX2, oldObjectY2, newObjectX, newObjectY,
                    newObjectX2, newObjectY2, player.heightLevel, oldFace, 0);
        }
    }

    public void handleWoodenGate(client player, int objectId, int objectId2, int newObjectX, int newObjectY, int newObjectX2, int newObjectY2, int oldObjectX, int oldObjectY, int oldObjectX2, int oldObjectY2, int type) {
        switch (type) {
            /**
             * X Gate 1
             */
            case 0:
                openDoubleGate(player, objectId, objectId2, newObjectX, newObjectY, newObjectX2, newObjectY2, oldObjectX, oldObjectY, oldObjectX2, oldObjectY2, 2, 3);
                break;
            /**
             * Y Gate 1
             */
            case 1:
                openDoubleGate(player, objectId, objectId2, newObjectX, newObjectY, newObjectX2, newObjectY2, oldObjectX, oldObjectY, oldObjectX2, oldObjectY2, 3, 0);
                break;
            /**
             * X Gate 2
             */
            case 2:
                openDoubleGate(player, objectId, objectId2, newObjectX, newObjectY, newObjectX2, newObjectY2, oldObjectX, oldObjectY, oldObjectX2, oldObjectY2, 0, 1);
                break;
            /**
             * Y Gate 2
             */
            case 3:
                openDoubleGate(player, objectId, objectId2, newObjectX, newObjectY, newObjectX2, newObjectY2, oldObjectX, oldObjectY, oldObjectX2, oldObjectY2, 1, 0);
                break;
            /**
             * X Gate 3
             */
            case 4:
                openDoubleGate(player, objectId, objectId2, newObjectX, newObjectY, newObjectX2, newObjectY2, oldObjectX, oldObjectY, oldObjectX2, oldObjectY2, 0, 3);
                break;
            /**
             * Y Gate 3
             */
            case 5:
                openDoubleGate(player, objectId, objectId2, newObjectX, newObjectY, newObjectX2, newObjectY2, oldObjectX, oldObjectY, oldObjectX2, oldObjectY2, 1, 2);
                break;
            /**
             * X Gate 4
             */
            case 6:
                openDoubleGate(player, objectId, objectId2, newObjectX, newObjectY, newObjectX2, newObjectY2, oldObjectX, oldObjectY, oldObjectX2, oldObjectY2, 2, 1);
                break;
            /**
             * Y Gate 4
             */
            case 7:
                openDoubleGate(player, objectId, objectId2, newObjectX, newObjectY, newObjectX2, newObjectY2, oldObjectX, oldObjectY, oldObjectX2, oldObjectY2, 3, 2);
                break;
        }
    }

    public void handleMetalGate(client player, int objectId, int objectId2, int newObjectX, int newObjectY, int newObjectX2, int newObjectY2, int oldObjectX, int oldObjectY, int oldObjectX2, int oldObjectY2, int type) {
        switch (type) {
            /**
             * X Gate 1
             */
            case 0:
                openSpecialGate(player, objectId, objectId2, newObjectX, newObjectY, newObjectX2, newObjectY2, oldObjectX, oldObjectY, oldObjectX2, oldObjectY2, 2, 0, 3);
                break;
            /**
             * Y Gate 1
             */
            case 1:
                openSpecialGate(player, objectId, objectId2, newObjectX, newObjectY, newObjectX2, newObjectY2, oldObjectX, oldObjectY, oldObjectX2, oldObjectY2, 1, 3, 0);
                break;
            /**
             * X Gate 2
             */
            case 2:
                openSpecialGate(player, objectId, objectId2, newObjectX, newObjectY, newObjectX2, newObjectY2, oldObjectX, oldObjectY, oldObjectX2, oldObjectY2, 0, 2, 3);
                break;
            /**
             * Y Gate 2
             */
            case 3:
                openSpecialGate(player, objectId, objectId2, newObjectX, newObjectY, newObjectX2, newObjectY2, oldObjectX, oldObjectY, oldObjectX2, oldObjectY2, 3, 1, 0);
                break;
            /**
             * X Gate 3
             */
            case 4:
                openSpecialGate(player, objectId, objectId2, newObjectX, newObjectY, newObjectX2, newObjectY2, oldObjectX, oldObjectY, oldObjectX2, oldObjectY2, 2, 0, 1);
                break;
            /**
             * Y Gate 3
             */
            case 5:
                openSpecialGate(player, objectId, objectId2, newObjectX, newObjectY, newObjectX2, newObjectY2, oldObjectX, oldObjectY, oldObjectX2, oldObjectY2, 3, 1, 2);
                break;
            /**
             * X Gate 4
             */
            case 6:
                openSpecialGate(player, objectId, objectId2, newObjectX, newObjectY, newObjectX2, newObjectY2, oldObjectX, oldObjectY, oldObjectX2, oldObjectY2, 0, 2, 1);
                break;
            /**
             * Y Gate 4
             */
            case 7:
                openSpecialGate(player, objectId, objectId2, newObjectX, newObjectY, newObjectX2, newObjectY2, oldObjectX, oldObjectY, oldObjectX2, oldObjectY2, 1, 3, 2);
                break;
        }
    }

}