public final class VoiceChatRequestPacket implements PacketHandler {
    @Override
    public void handle(client player) {
        String configuration = VoiceChatServer.register(player);
        if (configuration == null) {
            player.sendMessage("Voice chat is currently unavailable.");
            return;
        }
        player.sendMessage(VoiceChatProtocol.CONFIG_PREFIX + configuration);
    }
}