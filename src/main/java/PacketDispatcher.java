public final class PacketDispatcher {
    private PacketDispatcher() {
    }

    public static boolean dispatch(client player, int opcode, int packetSize) throws Exception {
        if (!PacketHandler.hasPacketHandler(opcode)) {
            return false;
        }
        PacketHandler.processPacket(player, opcode, packetSize);
        return true;
    }

    public static boolean dispatch(client player, int opcode) throws Exception {
        return dispatch(player, opcode, PacketHandler.getPacketSize(opcode));
    }
}