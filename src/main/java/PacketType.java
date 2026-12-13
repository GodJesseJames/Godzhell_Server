public interface PacketType {
    void processPacket(client player, int packetType, int packetSize);
}