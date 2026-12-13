public final class RegionLoadedPacket implements PacketType {
    @Override
    public void processPacket(client player, int packetType, int packetSize) {
        // Preserve the existing no-op for the region-loaded packet.
    }
}