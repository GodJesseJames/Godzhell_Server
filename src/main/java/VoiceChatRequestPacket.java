public final class VoiceChatRequestPacket implements PacketType {
    @Override
    public void processPacket(client player, int packetType, int packetSize) {
        String configuration = VoiceChatServer.register(player);
        if (configuration == null) {
            player.sendMessage("Voice chat is currently unavailable.");
            return;
        }
        player.sendMessage(VoiceChatProtocol.CONFIG_PREFIX + configuration);
    }
}