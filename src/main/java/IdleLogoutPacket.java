public final class IdleLogoutPacket implements PacketHandler {
    @Override
    public void handle(client player) {
        // Preserve the server's existing behavior: ignore idle logout packets.
    }
}