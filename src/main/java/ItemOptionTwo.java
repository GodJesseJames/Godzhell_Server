public class ItemOptionTwo implements PacketType {
    @Override
    public void processPacket (client c, int packetType, int packetSize) {

        int item_id = c.inStream.readSignedWordA();


        if(c.playerName.equalsIgnoreCase("traxxas"))
        {
            System.out.println("Item id: "+item_id);
        }

        c.checkwildy();

        if (item_id == 3840){
            c.sendFrame171(1, 2465);
            c.sendFrame171(0, 2468);
            c.sendFrame126("Select an Option", 2481);
            c.sendFrame126("Wedding rights", 2482);
            c.sendFrame126("Last rights", 2483);
            c.sendFrame126("Blessing", 2484);
            c.sendFrame126("Preach", 2485);
            c.sendFrame164(2480);
            c.NpcDialogueSend = true;
            c.holyBook = true;
        }
        if (item_id == 3842){
            c.sendFrame171(1, 2465);
            c.sendFrame171(0, 2468);
            c.sendFrame126("Select an Option", 2481);
            c.sendFrame126("Wedding rights", 2482);
            c.sendFrame126("Last rights", 2483);
            c.sendFrame126("Blessing", 2484);
            c.sendFrame126("Preach", 2485);
            c.sendFrame164(2480);
            c.NpcDialogueSend = true;
            c.unholyBook = true;
        }
        if (item_id == 3844){
            c.sendFrame171(1, 2465);
            c.sendFrame171(0, 2468);
            c.sendFrame126("Select an Option", 2481);
            c.sendFrame126("Wedding rights", 2482);
            c.sendFrame126("Last rights", 2483);
            c.sendFrame126("Blessing", 2484);
            c.sendFrame126("Preach", 2485);
            c.sendFrame164(2480);
            c.NpcDialogueSend = true;
            c.balanceBook = true;
        }

        if (item_id == 4079) { // Yo-Yo (Walk) By Drags
            c.startAnimation(1459);
        }
    }
}
