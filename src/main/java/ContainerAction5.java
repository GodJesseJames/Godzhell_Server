public class ContainerAction5 implements PacketType {
    @Override
    public void processPacket (client c, int packetType, int packetSize) {
        c.playerAssistant.sendAmountPromptFrame();
        int XremoveSlot = c.inStream.readSignedWordBigEndian();
        int XinterfaceID = c.inStream.readUnsignedWordA();
        int XremoveID = c.inStream.readSignedWordBigEndian();

        //println_debug("RemoveItem X: "+XremoveID +" InterID: "+XinterfaceID +" slot: "+XremoveSlot);

    }
}
