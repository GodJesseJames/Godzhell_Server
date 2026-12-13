public final class IdleLogoutPacket implements PacketType {
    @Override
    public void processPacket(client player, int packetType, int packetSize) {
        // Preserve the server's existing behavior: ignore idle logout packets.
    }
}