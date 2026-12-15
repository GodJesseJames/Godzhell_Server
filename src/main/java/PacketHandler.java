public final class PacketHandler {
    public static final int OPCODE_OUT_OF_RANGE_SIZE = -5000;
    public static final int[] PACKET_SIZES = {
            0, 0, 0, 1, -1, 0, 0, 0, 0, 0, //0
            0, 0, 0, 0, 8, 0, 6, 2, 2, 0,  //10
            0, 2, 0, 6, 0, 12, 0, 0, 0, 0, //20
            0, 0, 0, 0, 0, 8, 4, 0, 0, 2,  //30
            2, 6, 0, 6, 0, -1, 0, 0, 0, 0, //40
            0, 0, 0, 12, 0, 0, 0, 0, 8, 0, //50
            8, 8, 0, 0, 0, 0, 0, 0, 0, 0,  //60
            6, 0, 2, 2, 8, 6, 0, -1, 0, 6, //70
            0, 0, 0, 0, 0, 1, 4, 6, 0, 0,  //80
            0, 0, 0, 0, 0, 3, 0, 0, -1, 0, //90
            0, 13, 0, -1, 0, 0, 0, 0, 0, 0,//100
            0, 0, 0, 0, 0, 0, 0, 6, 0, 0,  //110
            1, 0, 6, 0, 0, 0, -1, 0, 2, 6, //120
            0, 4, 6, 8, 0, 6, 0, 0, 0, 2,  //130
            0, 0, 0, 0, 0, 6, 0, 0, 0, 0,  //140
            0, 0, 1, 2, 0, 2, 6, 0, 0, 0,  //150
            0, 0, 0, 0, -1, -1, 0, 0, 0, 0,//160
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0,  //170
            0, 8, 0, 3, 0, 2, 0, 0, 8, 1,  //180
            0, 0, 12, 0, 0, 0, 0, 0, 0, 0, //190
            2, 0, 0, 0, 0, 0, 0, 0, 4, 0,  //200
            4, 0, 0, 0, 7, 8, 0, 0, 10, 0, //210
            0, 0, 0, 0, 0, 0, -1, 0, 6, 0, //220
            1, 0, 0, 0, 6, 0, 6, 8, 1, 0,  //230
            0, 4, 0, 0, 0, 0, -1, 0, -1, 4,//240
            0, 0, 6, 6, 0, 0, 0            //250
    };

    private static final PacketType[] packetId = new PacketType[PACKET_SIZES.length];

    private PacketHandler() {
    }

    static {
        packetId[0] = new IdlePacket();
        packetId[40] = new DialogueSwitchPacket();
        packetId[202] = new IdleLogoutPacket();
        packetId[210] = new RegionLoadedPacket();
        packetId[121] = new MapRegionFinish();
        packetId[185] = new clickingMost();
        packetId[130] = new CloseInterfaces();
        packetId[41] = new WearItem();
        packetId[145] = new ContainerAction1();
        packetId[117] = new ContainerAction2();
        packetId[43] = new ContainerAction3();
        packetId[129] = new ContainerAction4();
        packetId[135] = new ContainerAction5();
        packetId[155] = new FirstClickNpc();
        packetId[17] = new SecondClickNpc();
        packetId[75] = new ItemOptionThree();
        packetId[16] = new ItemOptionTwo();
        packetId[122] = new ItemOptionOne();
        packetId[208] = new EnterAmountInput();
        packetId[87] = new DropItem();
        packetId[236] = new PickupItem();
        packetId[72] = new AttackNpc();
        packetId[74] = new RemoveIgnore();
        packetId[126] = new PrivateMessage();
        packetId[133] = new AddIgnore();
        packetId[215] = new RemoveFriend();
        packetId[188] = new AddFriend();
        packetId[95] = new UpdateChat();
        packetId[192] = new ItemonObject();
        packetId[101] = new ChangeAppearance();
        packetId[132] = new FirstObjectClick();
        packetId[VoiceChatProtocol.REQUEST_OPCODE] = new VoiceChatRequestPacket();
    }

    public static void processPacket(client player, int packetType, int packetSize) {
        if (packetType < 0 || packetType >= packetId.length) {
            return;
        }

        PacketType handler = packetId[packetType];
        if (handler != null) {
            handler.processPacket(player, packetType, packetSize);
        }
    }

    static boolean hasPacketHandler(int packetType) {
        return packetType >= 0 && packetType < packetId.length && packetId[packetType] != null;
    }

    public static int getPacketSize(int opcode) {
        if (opcode < 0 || opcode >= PACKET_SIZES.length) {
            return OPCODE_OUT_OF_RANGE_SIZE;
        }
        return PACKET_SIZES[opcode];
    }
}