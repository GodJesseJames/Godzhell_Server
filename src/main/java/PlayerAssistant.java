public class PlayerAssistant {
    public final client c;
    private int currentWalkableInterface;

    public PlayerAssistant(client client) {
        this.c = client;
    }

    public void sendLegacyFrame(int frameId, long... values) {
        switch (frameId) {
            case 60:
                c.outStream.createFrame(60);
                c.outStream.writeByte((int) values[0]);
                c.outStream.writeByteC((int) values[1]);
                c.outStream.writeByte((int) values[2]);
                break;
            case 8:
                c.outStream.createFrame(8);
                c.outStream.writeWordBigEndianA((int) values[0]);
                c.outStream.writeWord((int) values[1]);
                break;
            case 64:
                c.outStream.createFrame(64);
                c.outStream.writeByteS((int) values[0]);
                c.outStream.writeByteA((int) values[1]);
                break;
            case 72:
                c.outStream.createFrame(72);
                c.outStream.writeWordBigEndian((int) values[0]);
                break;
            case 74:
                c.outStream.createFrame(74);
                c.outStream.writeWordBigEndian((int) values[0]);
                break;
            case 121:
                c.outStream.createFrame(121);
                c.outStream.writeWord((int) values[0]);
                c.outStream.writeByteS((int) values[1]);
                break;
            case 122:
                c.outStream.createFrame(122);
                c.outStream.writeWordBigEndianA((int) values[0]);
                c.outStream.writeWordBigEndianA((int) values[1]);
                break;
            case 166:
                c.outStream.createFrame(166);
                c.outStream.writeByte((int) values[0]);
                c.outStream.writeByte((int) values[1]);
                c.outStream.writeWord((int) values[2]);
                c.outStream.writeByte((int) values[3]);
                c.outStream.writeByte((int) values[4]);
                break;
            case 177:
                c.outStream.createFrame(177);
                c.outStream.writeByte((int) values[0]);
                c.outStream.writeByte((int) values[1]);
                c.outStream.writeWord((int) values[2]);
                c.outStream.writeByte((int) values[3]);
                c.outStream.writeByte((int) values[4]);
                break;
            case 70:
                c.outStream.createFrame(70);
                c.outStream.writeWord((int) values[0]);
                c.outStream.writeWordBigEndian((int) values[1]);
                c.outStream.writeWordBigEndian((int) values[2]);
                break;
            case 700:
                c.outStream.createFrameVarSize(70);
                c.outStream.writeWord((int) values[0]);
                c.outStream.writeWordBigEndian((int) values[1]);
                c.outStream.writeWordBigEndian((int) values[2]);
                break;
            case 240:
                c.outStream.createFrame(240);
                c.outStream.writeWord((int) values[0]);
                break;
            case 110:
                c.outStream.createFrame(110);
                c.outStream.writeByte((int) values[0]);
                break;
            case 106:
                c.outStream.createFrame(106);
                c.outStream.writeByteC((int) values[0]);
                break;
            case 24:
                c.outStream.createFrame(24);
                c.outStream.writeByteA((int) values[0]);
                break;
            case 142:
                c.outStream.createFrame(142);
                c.outStream.writeWordBigEndian((int) values[0]);
                break;
            case 1142:
                c.outStream.createFrame(142);
                c.outStream.writeWordBigEndian_dup((int) values[0]);
                break;
            case 254:
                c.outStream.createFrame(254);
                c.outStream.writeByte((int) values[0]);
                if (values[0] == 1 || values[0] == 10) {
                    c.outStream.writeWord((int) values[1]);
                } else if (values[0] >= 2 && values[0] <= 6) {
                    c.outStream.writeWord((int) values[2]);
                    c.outStream.writeWord((int) values[3]);
                    c.outStream.writeByte((int) values[4]);
                }
                break;
            case 1254:
                c.outStream.createFrame(254);
                c.outStream.writeByte((int) values[0]);
                c.outStream.writeWord((int) values[1]);
                break;
            case 35:
                c.outStream.createFrame(35);
                c.outStream.writeByte((int) values[0]);
                c.outStream.writeByte((int) values[1]);
                c.outStream.writeByte((int) values[2]);
                c.outStream.writeByte((int) values[3]);
                break;
            case 230:
                c.outStream.createFrame(230);
                c.outStream.writeWordA((int) values[0]);
                c.outStream.writeWord((int) values[1]);
                c.outStream.writeWord((int) values[2]);
                c.outStream.writeWordBigEndianA((int) values[3]);
                break;
            case 114:
                c.outStream.createFrame(114);
                c.outStream.writeWordBigEndian((int) values[0]);
                break;
            case 174:
                c.outStream.createFrame(174);
                c.outStream.writeWord((int) values[0]);
                c.outStream.writeByte((int) values[1]);
                c.outStream.writeWord((int) values[2]);
                break;
            case 246:
                c.outStream.createFrame(246);
                c.outStream.writeWordBigEndian((int) values[0]);
                c.outStream.writeWord((int) values[1]);
                c.outStream.writeWord((int) values[2]);
                break;
            case 171:
                c.outStream.createFrame(171);
                c.outStream.writeByte((int) values[0]);
                c.outStream.writeWord((int) values[1]);
                break;
            case 99:
                c.outStream.createFrame(99);
                c.outStream.writeByte((int) values[0]);
                break;
            case 218:
                c.outStream.createFrame(218);
                c.outStream.writeWordBigEndianA((int) values[0]);
                break;
            case 61:
                c.outStream.createFrame(61);
                c.outStream.writeByte((int) values[0]);
                break;
            case 87:
                c.outStream.createFrame(87);
                c.outStream.writeWordBigEndian((int) values[0]);
                c.outStream.writeDWord_v2((int) values[1]);
                break;
            case 36:
                c.outStream.createFrame(36);
                c.outStream.writeWordBigEndian((int) values[0]);
                c.outStream.writeByte((int) values[1]);
                break;
            case 214:
                c.outStream.createFrame(214);
                c.outStream.writeQWord(values[0]);
                break;
            case 187:
            case 27:
            case 65:
            case 68:
            case 78:
            case 81:
            case 1:
                c.outStream.createFrame(frameId);
                break;
            case 160:
                c.outStream.createFrame(85);
                c.outStream.writeByteC(c.currentY & ~7);
                c.outStream.writeByteC(c.currentX & ~7);
                c.outStream.createFrame(160);
                c.outStream.writeByteA((int) values[0]);
                c.outStream.writeByteA((int) values[1]);
                c.outStream.writeWordA((int) values[2]);
                break;
            case 117:
                c.outStream.createFrame(85);
                c.outStream.writeByteC(c.currentY & ~7);
                c.outStream.writeByteC(c.currentX & ~7);
                c.outStream.createFrame(117);
                c.outStream.writeByte((int) values[0]);
                c.outStream.writeByte((int) values[1]);
                c.outStream.writeByte((int) values[2]);
                c.outStream.writeWord((int) values[3]);
                c.outStream.writeWord((int) values[4]);
                c.outStream.writeByte((int) values[5]);
                c.outStream.writeByte((int) values[6]);
                c.outStream.writeWord((int) values[7]);
                c.outStream.writeWord((int) values[8]);
                c.outStream.writeByte((int) values[9]);
                c.outStream.writeByte((int) values[10]);
                break;
            case 105:
                c.outStream.createFrame(85);
                c.outStream.writeByteC(c.currentY & ~7);
                c.outStream.writeByteC(c.currentX & ~7);
                c.outStream.createFrame(105);
                c.outStream.writeByte((int) values[0]);
                c.outStream.writeWord((int) values[1]);
                c.outStream.writeByte((int) values[2]);
                break;
            case 1105:
                c.outStream.createFrameVarSizeWord(60);
                c.outStream.writeByte(105);
                c.outStream.writeByte((int) values[0]);
                c.outStream.writeWord((int) values[1]);
                c.outStream.writeByte((int) values[2]);
                c.outStream.endFrameVarSizeWord();
                break;
            default:
                throw new IllegalArgumentException("Unsupported legacy frame: " + frameId);
        }
    }
    public void sendEnterString(String header) {
        frame187(header, null);
    }

    public void frame187(String header,  StringInput stringInputHandler) // loads enter name interface
    {
        c.outStream.createFrame(187);
        c.sendMessage("Frame 187 tested");
        c.updateRequired = true;
        c.appearanceUpdateRequired = true;
        c.stringInputHandler = stringInputHandler;
    }

    public void sendLegacyGroundItemFrame(int itemId, long amount, int itemCount, boolean variableSize) {
        if (variableSize) {
            c.outStream.createFrameVarSizeWord(60);
            c.outStream.writeByte(44);
        } else {
            c.outStream.createFrame(85);
            c.outStream.writeByteC(c.currentY & ~7);
            c.outStream.writeByteC(c.currentX & ~7);
            c.outStream.createFrame(44);
        }
        c.outStream.writeWordBigEndianA(itemId);
        c.outStream.writeGroundItemQuantity(amount);
        c.outStream.writeByte(itemCount);
        if (variableSize) {
            c.outStream.endFrameVarSizeWord();
        }
    }

    public void sendQuest(String text, int id) {
        c.outStream.createFrameVarSizeWord(126);
        c.outStream.writeString(text);
        c.outStream.writeWordA(id);
        c.outStream.endFrameVarSizeWord();
    }

    public void randomize(int first, int second, int third, int fourth) {
        c.outStream.createFrame(53);
        c.outStream.writeWord(first);
        c.outStream.writeWord(second);
        c.outStream.writeByte(third);
        c.outStream.writeWordBigEndianA(fourth);
        c.flushOutStream();
    }

    public boolean hasWalkableInterface() {
        return currentWalkableInterface != -1;
    }

    public boolean hasWalkableInterface(int id) {
        return currentWalkableInterface == id;
    }

    public void removeWalkableInterface() {
        walkableInterface(-1);
    }

    public void walkableInterface(int id) {
        if (currentWalkableInterface == id && id != -2) {
            return;
        }
        if (c.outStream != null) {
            c.outStream.createFrame(208);
            c.outStream.writeWordBigEndian_dup(id);
            c.flushOutStream();
            currentWalkableInterface = id;
        }
    }

    public void sendFrame126(String text, int id) {
        if (c.outStream != null) {
            c.outStream.createFrameVarSizeWord(126);
            c.outStream.writeString(text);
            c.outStream.writeWordA(id);
            c.outStream.endFrameVarSizeWord();
            c.flushOutStream();
        }
    }

    public void sendFrame248(int mainFrame, int subFrame) {
        c.outStream.createFrame(248);
        c.outStream.writeWordA(mainFrame);
        c.outStream.writeWord(subFrame);
        c.flushOutStream();
    }

    public void sendFrame200(int mainFrame, int subFrame) {
        c.outStream.createFrame(200);
        c.outStream.writeWord(mainFrame);
        c.outStream.writeWord(subFrame);
        c.flushOutStream();
    }

    public void sendFrame75(int mainFrame, int subFrame) {
        c.outStream.createFrame(75);
        c.outStream.writeWordBigEndianA(mainFrame);
        c.outStream.writeWordBigEndianA(subFrame);
        c.flushOutStream();
    }

    public void sendFrame164(int frame) {
        c.outStream.createFrame(164);
        c.outStream.writeWordBigEndian_dup(frame);
        c.flushOutStream();
    }

    public void sendFrame246(int mainFrame, int subFrame, int subFrame2) {
        c.outStream.createFrame(246);
        c.outStream.writeWordBigEndian(mainFrame);
        c.outStream.writeWord(subFrame);
        c.outStream.writeWord(subFrame2);
        c.flushOutStream();
    }

    public void sendFrame185(int frame) {
        c.outStream.createFrame(185);
        c.outStream.writeWordBigEndianA(frame);
        c.flushOutStream();
    }

    public void sendFrame171(int state, int componentId) {
        if (c.outStream != null) {
            c.outStream.createFrame(171);
            c.outStream.writeByte(state);
            c.outStream.writeWord(componentId);
            c.flushOutStream();
        }
    }

    public void sendAnimationResetFrame() {
        c.outStream.createFrame(1);
    }

    public void sendFrame107() {
        c.outStream.createFrame(107);
    }

    public void sendAmountPromptFrame() {
        c.outStream.createFrame(27);
    }

    public void sendInitializationFrame(int playerId) {
        c.outStream.createFrame(249);
        c.outStream.writeByteA(1);
        c.outStream.writeWordBigEndianA(playerId);
    }

    public void sendSkillLevelFrame(int skill, int experience, int currentLevel) {
        c.outStream.createFrame(134);
        c.outStream.writeByte(skill);
        c.outStream.writeDWord_v1(experience);
        c.outStream.writeByte(currentLevel);
    }

    public void removeAllWindows() {
        c.outStream.createFrame(219);
        c.flushOutStream();
    }

    public void sendQuestSomething(int id) {
        c.outStream.createFrame(79);
        c.outStream.writeWordBigEndian(id);
        c.outStream.writeWordA(0);
        c.flushOutStream();
    }

    public void showInterface(int interfaceId) {
        c.resetAnimation();
        c.outStream.createFrame(97);
        c.outStream.writeWord(interfaceId);
        c.flushOutStream();
    }

    public void sendMessage(String message) {
        if (c.outStream != null) {
            c.outStream.createFrameVarSize(253);
            c.outStream.writeString(message);
            c.outStream.endFrameVarSize();
        }
    }

    public void setSidebarInterface(int menuId, int form) {
        c.outStream.createFrame(71);
        c.outStream.writeWord(form);
        c.outStream.writeByteA(menuId);
    }

    public void setInterfaceWalkable(int id) {
        c.outStream.createFrame(208);
        c.outStream.writeWordBigEndian_dup(id);
        c.flushOutStream();
    }

    public void sendFrame36(int id, int state) {
        if (c.outStream != null) {
            c.outStream.createFrame(36);
            c.outStream.writeWordBigEndian(id);
            c.outStream.writeByte(state);
            c.flushOutStream();
        }
    }

    public void changeText126(String text, int id) {
        if (PlayerHandler.players[c.playerId] == null || c.disconnected || c.in == null || c.out == null) {
            return;
        }
        c.outStream.createFrameVarSizeWord(126);
        c.outStream.writeString(text);
        c.outStream.writeWordA(id);
        c.outStream.endFrameVarSizeWord();
        c.flushOutStream();
    }

    public void sendInterfaceHidden(int state, int componentId) {
        if (c.outStream != null) {
            c.outStream.createFrame(171);
            c.outStream.writeByte(state);
            c.outStream.writeUnsignedWord(componentId);
            c.flushOutStream();
        }
    }

    public void createPlayersObjectAnim(int x, int y, int animationId, int tileObjectType, int orientation) {
        try {
            if (c.outStream != null) {
                c.outStream.createFrame(85);
                c.outStream.writeByteC(y - (c.mapRegionY * 8));
                c.outStream.writeByteC(x - (c.mapRegionX * 8));
                c.outStream.createFrame(160);
                c.outStream.writeByteS(0);
                c.outStream.writeByteS((tileObjectType << 2) + (orientation & 3));
                c.outStream.writeWordA(animationId);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void sendGraphic(int id, int y, int x, int height, int time) {
        c.outStream.createFrame(85);
        c.outStream.writeByteC(y - (c.mapRegionY * 8));
        c.outStream.writeByteC(x - (c.mapRegionX * 8));
        c.outStream.createFrame(4);
        c.outStream.writeByte(0);
        c.outStream.writeWord(id);
        c.outStream.writeByte(height);
        c.outStream.writeWord(time);
    }

    public void sendGraphicWithObject(int id, int y, int x, int height, int time, int face) {
        sendGraphic(id, y, x, height, time);
        c.outStream.writeByte(151);
        c.outStream.writeByteA(face);
    }

    public void replaceObject(int objectX, int objectY, int newObjectId, int face) {
        c.outStream.createFrameVarSizeWord(60);
        c.outStream.writeByte(objectY - (c.mapRegionY * 8));
        c.outStream.writeByteC(objectX - (c.mapRegionX * 8));
        c.outStream.writeByte(101);
        c.outStream.writeByteC(0);
        c.outStream.writeByte(0);
        if (newObjectId > -1) {
            c.outStream.writeByte(151);
            c.outStream.writeByteS(0);
            c.outStream.writeWordBigEndian(newObjectId);
            c.outStream.writeByteA(face);
        }
        c.outStream.endFrameVarSizeWord();
    }

    public void replaceObject2(int objectX, int objectY, int newObjectId, int face, int objectType) {
        c.outStream.createFrame(85);
        c.outStream.writeByteC(objectY - (c.mapRegionY * 8));
        c.outStream.writeByteC(objectX - (c.mapRegionX * 8));
        c.outStream.createFrame(101);
        c.outStream.writeByteC((objectType << 2) + (face & 3));
        c.outStream.writeByte(0);
        if (newObjectId != -1) {
            c.outStream.createFrame(151);
            c.outStream.writeByteS(0);
            c.outStream.writeWordBigEndian(newObjectId);
            c.outStream.writeByteS((objectType << 2) + (face & 3));
        }
    }

    public void replaceObject3(int objectX, int objectY, int newObjectId, int face, int objectType) {
        c.outStream.createFrame(85);
        c.outStream.writeByteC(objectY - (c.mapRegionY * 8));
        c.outStream.writeByteC(objectX - (c.mapRegionX * 8));
        c.outStream.createFrame(101);
        c.outStream.writeByteC((objectType << 2) + (face & 3));
        c.outStream.writeByte(0);
        if (newObjectId != -1) {
            c.outStream.createFrame(151);
            c.outStream.writeByteS(0);
            c.outStream.writeWordBigEndian(newObjectId);
            c.outStream.writeByteS((objectType << 2) + (face & 3));
        }
    }

    public void addObject(int objectX, int objectY, int newObjectId, int face) {
        c.outStream.createFrameVarSizeWord(60);
        c.outStream.writeByte(objectY - (c.mapRegionY * 8));
        c.outStream.writeByteC(objectX - (c.mapRegionX * 8));
        if (newObjectId > -1) {
            c.outStream.writeByte(151);
            c.outStream.writeByteS(0);
            c.outStream.writeWordBigEndian(newObjectId);
            c.outStream.writeByteA(face);
        }
        c.outStream.endFrameVarSizeWord();
    }

    public void addAObject(int x, int y, int typeId, int orientation, int tileObjectType) {
        c.outStream.createFrame(85);
        c.outStream.writeByteC(y - (c.mapRegionY * 8));
        c.outStream.writeByteC(x - (c.mapRegionX * 8));
        c.outStream.createFrame(151);
        c.outStream.writeByteA(0);
        c.outStream.writeWordBigEndian(typeId);
        c.outStream.writeByteS((tileObjectType << 2) + (orientation & 3));
    }

    public void deleteObject(int objectX, int objectY) {
        c.outStream.createFrameVarSizeWord(60);
        c.outStream.writeByte(objectY - (c.mapRegionY * 8));
        c.outStream.writeByteC(objectX - (c.mapRegionX * 8));
        c.outStream.writeByte(101);
        c.outStream.writeByteC(0);
        c.outStream.writeByte(0);
    }

    public void createNewTileObject(int x, int y, int typeId, int orientation, int tileObjectType,
                                    boolean flushOutStream) {
        if (c.outStream != null) {
            c.outStream.createFrame(85);
            c.outStream.writeByteC(y - (c.mapRegionY * 8));
            c.outStream.writeByteC(x - (c.mapRegionX * 8));
            c.outStream.createFrame(101);
            c.outStream.writeByteC((tileObjectType << 2) + (orientation & 3));
            c.outStream.writeByte(0);
            if (typeId != -1) {
                c.outStream.createFrame(151);
                c.outStream.writeByteS(0);
                c.outStream.writeWordBigEndian(typeId);
                c.outStream.writeByteS((tileObjectType << 2) + (orientation & 3));
            }
            if (flushOutStream) {
                c.flushOutStream();
            }
        }
    }

    public void resetItems(int writeFrame) {
        c.outStream.createFrameVarSizeWord(53);
        c.outStream.writeWord(writeFrame);
        c.outStream.writeWord(c.playerItems.length);
        for (long i = 0; i < c.playerItems.length; i++) {
            c.outStream.writeWidgetQuantity(c.playerItemsN[(int) i]);
            if (c.playerItems[(int) i] > 20000 || c.playerItems[(int) i] < 0) {
                c.playerItems[(int) i] = 20000;
            }
            c.outStream.writeWordBigEndianA(c.playerItems[(int) i]);
        }
        c.outStream.endFrameVarSizeWord();
    }

    public void sendClueReward() {
        c.outStream.createFrameVarSizeWord(53);
        c.outStream.writeWord(6960);
        c.outStream.writeWord(c.clueItems.length);
        for (int i = 0; i < c.clueItems.length; i++) {
            c.outStream.writeWidgetQuantity(c.clueItemsN[i]);
            if (c.clueItems[i] > 20000 || c.clueItems[i] < 0) {
                c.clueItems[i] = 20000;
            }
            c.outStream.writeWordBigEndianA(c.clueItems[i]);
        }
        c.outStream.endFrameVarSizeWord();
    }

    public void setSmithing(int writeFrame) {
        c.outStream.createFrameVarSizeWord(53);
        c.outStream.writeWord(writeFrame);
        c.outStream.writeWord(Item.SmithingItems.length);
        for (int i = 0; i < Item.SmithingItems.length; i++) {
            Item.SmithingItems[i][0] += 1;
            c.outStream.writeWidgetQuantity(Item.SmithingItems[i][1]);
            if (Item.SmithingItems[i][0] > 20000 || Item.SmithingItems[i][0] < 0) {
                c.playerItems[i] = 20000;
            }
            c.outStream.writeWordBigEndianA(Item.SmithingItems[i][0]);
        }
        c.outStream.endFrameVarSizeWord();
    }

    public void createGroundItem(int itemId, int itemX, int itemY, long itemAmount) {
        c.outStream.createFrame(85);
        c.outStream.writeByteC(itemY - 8 * c.mapRegionY);
        c.outStream.writeByteC(itemX - 8 * c.mapRegionX);
        c.outStream.createFrame(44);
        c.outStream.writeWordBigEndianA(itemId);
        c.outStream.writeGroundItemQuantity(itemAmount);
        c.outStream.writeByte(0);
    }

    public void removeGroundItem(int itemX, int itemY, int itemId) {
        c.outStream.createFrame(85);
        c.outStream.writeByteC(itemY - 8 * c.mapRegionY);
        c.outStream.writeByteC(itemX - 8 * c.mapRegionX);
        c.outStream.createFrame(156);
        c.outStream.writeByteS(0);
        c.outStream.writeWord(itemId);
    }

    public void updateInventorySlot(int slot) {
        updateItemSlot(3214, slot, c.playerItems[slot], c.playerItemsN[slot]);
    }

    public void updateItemSlot(int interfaceId, int slot, int itemId, long quantity) {
        c.outStream.createFrameVarSizeWord(34);
        c.outStream.writeWord(interfaceId);
        c.outStream.writeByte(slot);
        c.outStream.writeWord(itemId);
        c.outStream.writeWidgetQuantity(quantity);
        c.outStream.endFrameVarSizeWord();
    }

    public void fsBar(int id1, int id2, int id3) {
        c.outStream.createFrame(70);
        c.outStream.writeWord(id1);
        c.outStream.writeWordBigEndian(id2);
        c.outStream.writeWordBigEndian(id3);
    }

    public void sendFrame230(int i1, int i2, int i3, int i4) {
        c.outStream.createFrame(230);
        c.outStream.writeWordA(i1);
        c.outStream.writeWord(i2);
        c.outStream.writeWord(i3);
        c.outStream.writeWordBigEndianA(i4);
        c.updateRequired = true;
        c.appearanceUpdateRequired = true;
    }

    public void l33thax(int id) {
        c.outStream.createFrame(171);
        c.outStream.writeByte(0);
        c.outStream.writeWord(id);
        c.flushOutStream();
    }

    public void pmstatus(int status) {
        c.outStream.createFrame(221);
        c.outStream.writeByte(status);
    }

    public void sendPrivateMessage(long name, int rights, byte[] chatMessage, int messageSize) {
        c.outStream.createFrameVarSize(196);
        c.outStream.writeQWord(name);
        c.outStream.writeDWord(c.handler.lastchatid++);
        c.outStream.writeByte(rights);
        c.outStream.writeBytes(chatMessage, messageSize, 0);
        c.outStream.endFrameVarSize();
    }

    public void loadPrivateMessage(long name, int world) {
        if (world != 0) {
            world += 9;
        } else {
            world += 1;
        }
        c.outStream.createFrame(50);
        c.outStream.writeQWord(name);
        c.outStream.writeByte(world);
    }

    public void setSidebarMage() {
        try {
            c.outStream.createFrame(106);
            c.outStream.writeByteC(6);
            c.updateRequired = true;
            c.appearanceUpdateRequired = true;
        } catch (Exception e) {
            c.sendMessage("Error switching sidebar back to the magic interface!");
        }
    }

    public void resetFollow() {
        c.playerFollowID = 0;
        c.outStream.createFrame(174);
        c.outStream.writeWord(0);
        c.outStream.writeByte(0);
        c.outStream.writeWord(1);
    }

    public void sendInterfaceAnimation(int interfaceId, int animation) {
        if (c.outStream != null) {
            c.outStream.createFrame(200);
            c.outStream.writeUnsignedWord(interfaceId);
            c.outStream.writeUnsignedWord(animation);
            c.flushOutStream();
        }
    }

    public void setConfig(int settingId, int value) {
        c.outStream.createFrame(36);
        c.outStream.writeWordBigEndian(settingId);
        c.outStream.writeByte(value);
    }

    public void setSetting(int settingId, int value) {
        c.outStream.createFrame(36);
        c.outStream.writeWordBigEndian(settingId);
        c.outStream.writeByte(value);
    }

    public void sendEquipmentFrame(int id, int slot, int column, long amount) {
        if (c.outStream != null) {
            c.outStream.createFrameVarSizeWord(34);
            c.outStream.writeWord(column);
            c.outStream.writeByte(slot);
            c.outStream.writeWord(id + 1);
            c.outStream.writeWidgetQuantity(amount);
            c.outStream.endFrameVarSizeWord();
            c.flushOutStream();
        }
    }

    public void sendFrame34(int frame, int item, int slot, long amount) {
        c.outStream.createFrameVarSizeWord(34);
        c.outStream.writeWord(frame);
        c.outStream.writeByte(slot);
        c.outStream.writeWord(item + 1);
        c.outStream.writeWidgetQuantity(amount);
        c.outStream.endFrameVarSizeWord();
    }

    public void sendFrame34(int frame, int[] items, long amount) {
        c.outStream.createFrameVarSizeWord(34);
        c.outStream.writeWord(frame);
        for (int slot = 0; slot < items.length; slot++) {
            c.outStream.writeByte(slot);
            c.outStream.writeWord(items[slot] + 1);
            c.outStream.writeWidgetQuantity(amount);
        }
        c.outStream.endFrameVarSizeWord();
    }

    public void addItemToSmith(int id, int slot, int column, long amount) {
        c.outStream.createFrameVarSizeWord(34);
        c.outStream.writeWord(column);
        c.outStream.writeByte(4);
        c.outStream.writeDWord(slot);
        c.outStream.writeWord(id + 1);
        c.outStream.writeWidgetQuantity(amount);
        c.outStream.endFrameVarSizeWord();
    }

    public void createProjectile(int casterY, int casterX, int offsetY, int offsetX, int angle, int speed,
                                 int movingGraphic, int startHeight, int endHeight, int targetIndex) {
        c.outStream.createFrame(85);
        c.outStream.writeByteC((casterY - (c.mapRegionY * 8)) - 2);
        c.outStream.writeByteC((casterX - (c.mapRegionX * 8)) - 3);
        c.outStream.createFrame(117);
        c.outStream.writeByte(angle);
        c.outStream.writeByte(offsetY);
        c.outStream.writeByte(offsetX);
        c.outStream.writeWord(targetIndex);
        c.outStream.writeWord(movingGraphic);
        c.outStream.writeByte(startHeight);
        c.outStream.writeByte(endHeight);
        c.outStream.writeWord(51);
        c.outStream.writeWord(speed);
        c.outStream.writeByte(16);
        c.outStream.writeByte(64);
    }

    public void createProjectile(int casterY, int casterX, int offsetY, int offsetX, int angle, int speed,
                                 int movingGraphic, int startHeight, int endHeight, int targetIndex,
                                 boolean targetIsNpc) {
        c.outStream.createFrame(85);
        c.outStream.writeByteC(casterY - 2);
        c.outStream.writeByteC(casterX - 3);
        c.outStream.createFrame(117);
        c.outStream.writeByte(angle);
        c.outStream.writeByte(offsetX);
        c.outStream.writeByte(offsetY);
        c.outStream.writeWord(targetIsNpc ? targetIndex : -targetIndex);
        c.outStream.writeWord(movingGraphic);
        c.outStream.writeByte(startHeight);
        c.outStream.writeByte(endHeight);
        c.outStream.writeWord(51);
        c.outStream.writeWord(speed);
        c.outStream.writeByte(16);
        c.outStream.writeByte(64);
        c.flushOutStream();
    }

    public void resetTradeItems(int writeFrame) {
        c.outStream.createFrameVarSizeWord(53);
        c.outStream.writeWord(writeFrame);
        c.outStream.writeWord(c.playerTItems.length);
        for (int i = 0; i < c.playerTItems.length; i++) {
            c.outStream.writeWidgetQuantity(c.playerTItemsN[i]);
            if (c.playerTItems[i] > 20000 || c.playerTItems[i] < 0) {
                c.playerTItems[i] = 20000;
            }
            c.outStream.writeWordBigEndianA(c.playerTItems[i]);
        }
        c.outStream.endFrameVarSizeWord();
    }

    public void resetOtherTradeItems(int writeFrame) {
        c.outStream.createFrameVarSizeWord(53);
        c.outStream.writeWord(writeFrame);
        c.outStream.writeWord(c.playerOTItems.length);
        for (int i = 0; i < c.playerOTItems.length; i++) {
            c.outStream.writeWidgetQuantity(c.playerOTItemsN[i]);
            if (c.playerOTItems[i] > 20000 || c.playerOTItems[i] < 0) {
                c.playerOTItems[i] = 20000;
            }
            c.outStream.writeWordBigEndianA(c.playerOTItems[i]);
        }
        c.outStream.endFrameVarSizeWord();
    }

    public void resetBank() {
        c.outStream.createFrameVarSizeWord(53);
        c.outStream.writeWord(5382);
        c.outStream.writeWord(c.playerBankSize);
        for (int i = 0; i < c.playerBankSize; i++) {
            c.outStream.writeWidgetQuantity(c.bankItemsN[i]);
            if (c.bankItemsN[i] < 1) {
                c.bankItems[i] = 0;
            }
            if (c.bankItems[i] > 20000 || c.bankItems[i] < 0) {
                c.bankItems[i] = 20000;
            }
            c.outStream.writeWordBigEndianA(c.bankItems[i]);
        }
        c.outStream.endFrameVarSizeWord();
    }

    public void clearEquipmentSlot(int slot) {
        c.outStream.createFrame(34);
        c.outStream.writeWord(6);
        c.outStream.writeWord(1688);
        c.outStream.writeByte(slot);
        c.outStream.writeWord(0);
        c.outStream.writeByte(0);
    }

    public void setChatOptions(int publicChat, int privateChat, int tradeBlock) {
        c.outStream.createFrame(206);
        c.outStream.writeByte(publicChat);
        c.outStream.writeByte(privateChat);
        c.outStream.writeByte(tradeBlock);
    }

    public void openWelcomeScreen(int recoveryChange, boolean memberWarning, int messages, int lastLoginIp,
                                  int lastLogin) {
        c.outStream.createFrame(176);
        c.outStream.writeByteC(recoveryChange);
        c.outStream.writeWordA(messages);
        c.outStream.writeByte(memberWarning ? 1 : 0);
        c.outStream.writeDWord_v2(lastLoginIp);
        c.outStream.writeWord(lastLogin);
    }

    public void setClientConfig(int id, int state) {
        c.outStream.createFrame(36);
        c.outStream.writeWordBigEndian(id);
        c.outStream.writeByte(state);
    }

    public void sendConfig(int settingId, int value) {
        if (c.outStream != null) {
            if (usesSmallConfigPacket(value)) {
                c.outStream.createFrame(36);
                c.outStream.writeWordBigEndian(settingId);
                c.outStream.writeByte(value);
            } else {
                c.outStream.createFrame(87);
                c.outStream.writeWordBigEndian_dup(settingId);
                c.outStream.writeDWord_v1(value);
            }
            c.flushOutStream();
        }
    }

    static boolean usesSmallConfigPacket(int value) {
        return value >= 0 && value < 128;
    }

    public void sendLogoutFrame() {
        c.outStream.createFrame(109);
    }

    public void sendWalkableFrame(int id) {
        c.outStream.createFrame(208);
        c.outStream.writeWordBigEndian_dup(id);
    }

    public void sendFrame35() {
        c.outStream.createFrameVarSize(35);
        c.outStream.writeByte(10);
        c.outStream.writeByte(10);
        c.outStream.writeByte(10);
        c.outStream.writeByte(10);
    }

    public void sendPlayerOption(int commandSlot, int top, String label) {
        c.outStream.createFrameVarSize(104);
        c.outStream.writeByteC(commandSlot);
        c.outStream.writeByteA(top);
        c.outStream.writeString(label);
        c.outStream.endFrameVarSize();
    }
}