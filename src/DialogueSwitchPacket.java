public final class DialogueSwitchPacket implements PacketHandler {
    @Override
    public void handle(client player) {
        player.handleDialogue(player);
    }
}