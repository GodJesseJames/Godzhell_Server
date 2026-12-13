public final class DialogueSwitchPacket implements PacketType {
    @Override
    public void processPacket(client player, int packetType, int packetSize) {
        player.handleDialogue(player);
    }
}