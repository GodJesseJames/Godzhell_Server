public class FirstObjectClick implements  PacketType {
    @Override
    public void processPacket (client c, int packetType, int packetSize) {
        int objectX = c.inStream.readSignedWordBigEndianA();
        int objectID = c.inStream.readUnsignedWord();
        int objectY = c.inStream.readUnsignedWordA();
        c.ResetWalkTo();
        if (DwarfMultiCannon.isCannonAssemblyObject(objectID)) {
            c.destinationRange = 2;
            if (c.GoodDistance(objectX, objectY, c.absX, c.absY, c.destinationRange)) {
                c.viewTo(objectX, objectY);
                c.getDwarfMultiCannon().pickUpCannon(objectID, objectX, objectY);
            } else {
                c.ActionType = 1;
                c.destinationX = objectX;
                c.destinationY = objectY;
                c.objectXOffset = 0;
                c.objectYOffset = 0;
                c.destinationID = objectID;
                c.WalkingTo = true;
            }
            return;
        }
        int face = 0;
        int face2 = 0;
        int GateID = 1;
        ObjectDef def = ObjectDef.getObjectDef(objectID);

        //  if (!Region.canSeeObject(absX, absY, objectX, objectY, def.xLength(), def.yLength(), heightLevel)) {
        //       sendMessage("I cant see this.");
        // return;
        //  }
        if (Math.abs(c.getX() - objectX) > 25
                || Math.abs(c.getY() - objectY) > 25) {
            c.resetWalkingQueue();
        }
        c.getFarming().handleObjectClick(objectID, objectX, objectY, 1);
//highscores
        if(objectID == 3192)
        {
            c.highscores();
        }


        switch (objectID) {
            case ObjectIDs.ALTAR_2:
            case ObjectIDs.ALTAR_3:
            case ObjectIDs.ALTAR_4:
            case ObjectIDs.ALTAR_5:
            case ObjectIDs.ALTAR_6:
            case ObjectIDs.ALTAR_7:
            case ObjectIDs.ALTAR_8:
            case ObjectIDs.ALTAR_9:
            case ObjectIDs.ALTAR_10:
            case ObjectIDs.ALTAR_11:
            case ObjectIDs.ALTAR_12:
            case ObjectIDs.ALTAR_13:
            case ObjectIDs.ALTAR_14:
                c.destinationRange = 5;
                c.objectXOffset = 4;
                c.objectYOffset = 4;
                break;
            case ObjectIDs.YEW:
                c.destinationRange = 3;
                c.objectXOffset = 3;
                c.objectYOffset = 3;
                break;
            case ObjectIDs.OAK:
                c.destinationRange = 4;
                c.objectXOffset = 2;
                c.objectYOffset = 2;
                break;
            default:
                c.destinationRange = 2;
                c.objectXOffset = 1;
                c.objectYOffset = 1;
                break;
        }
        if (ObjectInteractionIds.isThievingStall(objectID)) {
            c.destinationRange = 2;
            c.objectXOffset = 0;
            c.objectYOffset = 0;
        } else if (ObjectInteractionIds.isBankObject(objectID)) {
            c.destinationRange = 1;
            c.objectXOffset = 0;
            c.objectYOffset = 0;
        }
        if(c.GoodDistance(objectX, objectY, c.absX, c.absY, c.destinationRange)) {
            c.viewTo(objectX, objectY);
            c.objectClick(objectID, objectX, objectY, 0, 0, 1);
        }
        else {
            c.ActionType = 1;
            c.destinationX = objectX;
            c.destinationY = objectY;
            c.destinationID = objectID;
            c.WalkingTo = true;
        }

        if (objectID == (5244)) { //Door to the east of the hellhounds
            if(c.playerHasItemAmount(4272, 1) == true) {
                c.teleportToX = 3374;
                c.teleportToY = 9811;
                c.deleteItem(4272, c.GetItemSlot(4272), 1);
                c.updateRequired = true;
                c.appearanceUpdateRequired = true;
                c.sendMessage("WTF?! You have been teleported to hell?!, seem there's no turn back!");
            } else {
                c.sendMessage("You need a bone key!");
            }
        }
        if (objectID == (4408)) {
            if(c.playerHasItemAmount(983, 1) == true) {
                c.teleportToX = 3098;
                c.teleportToY = 3844;
                c.deleteItem(983, c.GetItemSlot(983), 1);
                c.updateRequired = true;
                c.appearanceUpdateRequired = true;
                c.sendMessage("Kill those demons hurry!");
            } else {
                c.sendMessage("You need a Brass key!");
            }
        }
        if ((objectID == 75) && (objectX == 2610) && (objectY == 3265) && c.playerHasItemAmount(1944,5))
        {
            c.pEmote = 0x83D;
            c.addItem(ItemIDs.COINS,10000);
            c.addItem(1961,1);
            c.sendFrame126("You Beat The Minigame!", 4902);
            c.sendFrame126("Congradulations!", 4903);
            c.sendFrame126("Enjoy Your Time In [SERVER NAME]", 4904);
            c.sendFrame126("By [SERVER OWNER]", 4905);
            c.sendFrame126("", 4906);
            c.sendFrame75(198, 4901);
            c.sendFrame164(4900);
            c.pEmote = 0x83D;
            c.sendMessage("Here is a reward for your help.");
            c.deleteItem(1944, c.getItemSlot(1944), 5);
        }
        if (objectID == (2465)) {
            if(c.playerHasItemAmount(4078, 1) == true) {
                c.teleportToX = 3109;
                c.teleportToY = 3936;
                c.deleteItem(4078, c.GetItemSlot(4078), 1);
                c.updateRequired = true;
                c.appearanceUpdateRequired = true;
                c.sendMessage("OMFG, run for your soul, before koschei kill you!");
                c.sendMessage("or be a heroe, and save your soul and the ghost's");
            } else {
                c.sendMessage("You need a zealot's key!");
            }
        }
        if (objectID == (601)) {
            if(c.playerHasItemAmount(601, 1) == true) {
                c.teleportToX = 3349;
                c.teleportToY = 9757;
                c.deleteItem(601, c.GetItemSlot(601), 1);
                c.updateRequired = true;
                c.appearanceUpdateRequired = true;
                c.sendMessage("You killed Koschei, use your star amulet on the chest!");
            } else {
                c.sendMessage("You need a keep key!");
            }
        }
        if(objectID == 409){
            c.startAnimation(645);
            c.sendMessage("You recharge your prayer points.");
            c.playerLevel[5] = c.getLevelForXP(c.playerXP[5]);
            c.sendFrame126(""+c.playerLevel[5]+"", 4012);
        }
    }
}
