public final class IdlePacket implements PacketHandler {
    @Override
    public void handle(client player) {
        // Idle packets only reset the timeout counter in the packet-processing loop.
    }
}