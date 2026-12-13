public final class IdlePacket implements PacketType {
    @Override
    public void processPacket(client player, int packetType, int packetSize) {
        // Idle packets only reset the timeout counter in the packet-processing loop.
    }
}