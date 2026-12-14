public class ItemOptionThree implements PacketType {
    @Override
    public void processPacket (client c, int packetType, int packetSize) {
        int item2ID = c.inStream.readSignedWordBigEndian();
//int item2ID2 = inStream.readUnSignedWordBigEndian();
        int item2ID3 = c.inStream.readSignedWordA();
        int item2ID4 = c.inStream.readUnsignedWord();

        System.out.println("Item2ID: "+item2ID);
//System.out.println("Item2ID2: "+item2ID2);
        System.out.println("Item2ID3: "+item2ID3);
        System.out.println("Item2ID4: "+item2ID4);

        c.checkwildy();

        if (item2ID3 == 4079) { // Yo-yo (Crazy) By [M]ike
            c.startAnimation(1460);
        }
        if (item2ID3 == 1712)
        {
            if(c.teleblock)
            {
                c.sendMessage("You are currently teleblocked and cannot teleport");
            }
            else if (!c.teleblock)
            {
                c.teleportToX = 2899;
                c.teleportToY = 3557;
                c.heightLevel = 0;
                c.sendMessage("Home, sweet home");
//selectoption("Where would you like to go?", "Wilderness Agility Course", "Edgeville", "Karamja");
            }
        }

        if (item2ID3 == 2552 || item2ID3 == 2554 || item2ID3 == 2556 || item2ID3 == 2558 || item2ID3 == 2560 || item2ID3 == 2562 || item2ID3 == 2564)
        {
            if(c.teleblock)
            {
                c.sendMessage("You are currently teleblocked and cannot teleport");
            }
            else if (!c.teleblock)
            {
                c.duelring = true;
                c.selectoption("Where would you like to go?", "@whi@J@gre@a@whi@d", "@whi@R@gre@u@whi@n@gre@e@whi@c@gre@r@whi@a@gre@f@whi@t", "");
            }
        }
    }
}
