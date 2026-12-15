public class ChangeAppearance implements PacketType {
    @Override
    public void processPacket (client c, int packetType, int packetSize) {
        int gender = c.inStream.readSignedByte();
        int head = c.inStream.readSignedByte();
        int jaw = c.inStream.readSignedByte();
        int torso = c.inStream.readSignedByte();
        int arms = c.inStream.readSignedByte();
        int hands = c.inStream.readSignedByte();
        int legs = c.inStream.readSignedByte();
        int feet = c.inStream.readSignedByte();
        int hairC = c.inStream.readSignedByte();
        int torsoC = c.inStream.readSignedByte();
        int legsC = c.inStream.readSignedByte();
        int feetC = c.inStream.readSignedByte();
        int skinC = c.inStream.readSignedByte();

        c.playerLook[0] = gender;
        c.pHead = head;
        c.pBeard = jaw;
        c.pTorso = torso;
        c.pArms = arms;
        c.pHands = hands;
        c.pLegs = legs;
        c.pFeet = feet;
        c.playerLook[1] = hairC;
        c.playerLook[2] = torsoC;
        c.playerLook[3] = legsC;
        c.playerLook[4] = feetC;
        c.playerLook[5] = skinC;
        c.apset = true;
        c.appearanceUpdateRequired = true;
    }
}
