public class ItemonObject implements PacketType {
    @Override
    public void processPacket (client c, int packetType, int packetSize) {
int j6 = c.inStream.readUnsignedWordA();
        int atObjectID = c.inStream.readSignedWordBigEndian();
        int atObjectY = c.inStream.readUnsignedWordBigEndianA();
        int itemSlot = c.inStream.readUnsignedWordBigEndian();
        int atObjectX = c.inStream.readUnsignedWordBigEndianA();
        int useItemID = c.inStream.readUnsignedWord();
        if(c.debugMessages)
        {
            c.sendMessage("atObjectID: "+atObjectID+" atObjectY: "+atObjectY+" itemSlot: "+itemSlot+" atObjectX: "+atObjectX+" useItemID: "+useItemID+" j6: "+j6);

        }
        if (DwarfMultiCannon.isCannonObject(atObjectID)
                && DwarfMultiCannon.isCannonballInSlot(c.playerItems, itemSlot)) {
            c.getDwarfMultiCannon().loadCannon(atObjectID, atObjectX, atObjectY);
            return;
        }
        if(BlastFurnace.itemonObject(c, useItemID, atObjectID)){
            return;
        }
        if (c.getBrewing().handleItemOnObject(useItemID, atObjectID, atObjectX, atObjectY)) {
            return;
        }
        if (c.getFarming().handleItemOnObject(useItemID, atObjectID, atObjectX, atObjectY)) {
            return;
        }
        if (BankCoinExchange.exchange(c, useItemID, itemSlot, atObjectID)) {
            return;
        }
        switch(atObjectID){
            case 2783:
                c.getSmithingInt().showSmithInterface(useItemID);
                break;
            case ObjectIDs.SINK:
            case ObjectIDs.SINK_2:
            case ObjectIDs.SINK_3:
            case ObjectIDs.SINK_4:
            case ObjectIDs.SINK_5:
            case ObjectIDs.SINK_6:
            case ObjectIDs.SINK_7:
            case ObjectIDs.SINK_8:
            case ObjectIDs.SINK_9:
            case ObjectIDs.SINK_10:
            case ObjectIDs.SINK_11:
            case ObjectIDs.SINK_12:
            case ObjectIDs.SINK_13:
            case ObjectIDs.SINK_14:

            case ObjectIDs.WATER_BARREL:
            case ObjectIDs.WATER_BARREL_2:
            case ObjectIDs.WATER_BARREL_3:
            case ObjectIDs.WATER_BARREL_4:

            case ObjectIDs.WATERPUMP:
            case ObjectIDs.WATERPUMP_2:
                Fillables.fillTheItem(c, useItemID, atObjectID);
                break;
        }
        if (useItemID == useItemID && atObjectID == 884)
        {
            c.sendMessage("Thanks for Donating an item, Help to stop leaking!");
            c.deleteItem(useItemID, c.getItemSlot(useItemID), 1);
            c.addItem(ItemIDs.COINS, 10000);
        }
        if (useItemID == 4151 && atObjectID == 1531)
        {
            c.sendMessage("Works fool.");
            if(c.foundz[2] == 0){
                c.sendMessage("Hidden found");
                c.sendMessage("You gain a hidden point!");
                c.hiddenPoints += 1;
                c.foundz[2] = 1;
            }
        }

        else if(useItemID == 293 && (atObjectX == 3028 && atObjectY == 3356)) {
            if (c.absY == 3355) {
                c.teleportToX = c.absX;
                c.teleportToY = (c.absY + 2);
            }
            else
            {
                c.teleportToX = 3028;
                c.teleportToY = 3355;
            }
        }
        if (useItemID == 293 && (atObjectX == 3268 && atObjectY == 3435)) { // black drAGON CAVE
            c.teleportToX = 3255;
            c.teleportToY = 9581;
            c.sendMessage("No turning back now");
        }


        else if(useItemID == 85 && atObjectID == 4126) // reward
        {
            c.sendMessage("Well done, you have saved the ghost's soul and yours");
            c.deleteItem(85, c.GetItemSlot(85), 1);
            c.addSkillXP((c.expRate*c.playerLevel[6]), 6);
            c.addItem(ItemIDs.COINS, 50000000 );
            c.teleportToX = 2738;
            c.teleportToY = 3467;
        }

        else if(useItemID == 317 && atObjectID == 4172)//cooking shrimp
        {
            c.setAnimation(883);
            c.deleteItem(317, c.getItemSlot(317), 1);
            c.addItem(315, 1);
            c.addSkillXP(1000*c.playerLevel[7], 7);
            c.sendMessage("You cook a shrimp");
        }
        else if(useItemID == 317 && atObjectID == 2732)//cooking shrimp fire
        {
            c.setAnimation(897);
            c.deleteItem(317, c.getItemSlot(317), 1);
            c.addItem(315, 1);
            c.addSkillXP(500*c.playerLevel[7], 7);
            c.sendMessage("You cook a shrimp");
        }
        else if(useItemID == 6103 && atObjectID == 6552)//thingy on uh..thing
        {
            c.setAnimation(1670);
            c.deleteItem(6103, c.getItemSlot(6103), 1);
            c.addItem(6099, 1);
            c.sendMessage("You recharge your crystal");
        }
        else if(useItemID == 377 && atObjectID == 4172)//cooking lobs
        {
            c.setAnimation(883);
            c.deleteItem(377, c.getItemSlot(377), 1);
            c.addItem(379, 1);
            c.addSkillXP(3000*c.playerLevel[7], 7);
            c.sendMessage("You cook a lobster");
        }
        else if(useItemID == 377 && atObjectID == 2732)//cook lobs fire
        {
            c.setAnimation(897);
            c.deleteItem(377, c.getItemSlot(377), 1);
            c.addItem(379, 1);
            c.addSkillXP(750*c.playerLevel[7], 7);
            c.sendMessage("You cook a lobster");
        }
        else if(useItemID == 383 && atObjectID == 2732)//cooking shark fire
        {
            c.setAnimation(897);
            c.deleteItem(383, c.getItemSlot(383), 1);
            c.addItem(385, 1);
            c.addSkillXP(1150*c.playerLevel[7], 7);
            c.sendMessage("You cook a shark");
        }
        else if(useItemID == 389 && atObjectID == 4172)//cooking mantas
        {
            c.setAnimation(883);
            c.deleteItem(389, c.getItemSlot(389), 1);
            c.addItem(391, 1);
            c.addSkillXP(5000*c.playerLevel[7], 7);
            c.sendMessage("You cook a manta ray.");
        }
        else if(useItemID == 389 && atObjectID == 2732)//cooking manta fire
        {
            c.setAnimation(897);
            c.deleteItem(389, c.getItemSlot(389), 1);
            c.addItem(391, 1);
            c.addSkillXP(2000*c.playerLevel[7], 7);
            c.sendMessage("You cook a manta");
        }
        else if(useItemID == 989 && atObjectID == 76)//Kalphite Reward
        {
            c.deleteItem(989, c.getItemSlot(989), 1);
            c.addItem(1037, 1);
            c.addItem(1050, 1);
            c.sendMessage("You use the key on the chest, and you get kalphite items!");
        }
        else if(useItemID == 298 && atObjectID == 6420)//Kalphite Reward
        {
            c.deleteItem(298, c.getItemSlot(298), 1);
            c.addItem(275, 1);
            c.sendMessage("You use the key on the chest, and you get another key, now go kill him!");
        }
        else if(useItemID == 275 && atObjectID == 6451)
        {
            c.teleportToX = 3305;
            c.teleportToY = 9376;
            c.sendMessage("Good Luck...when your done use the key to get on other side");
        }
        else if(useItemID == 275 && atObjectID == 6452)
        {
            c.teleportToX = 3304;
            c.teleportToY = 9375;
            c.sendMessage("Good Luck...");
        }
        else if(useItemID == 3741 && atObjectID == 7288)//Gmaul Tele
        {
            c.deleteItem(3741, c.getItemSlot(3741), 1);
            c.teleportToX = 3052;
            c.teleportToY = 3440;
            c.sendMessage("Kill the unicorn for the prison key, use it on the chest and get a g maul!");
        }
        else if(useItemID == 6966 && atObjectID == 4483)//Gmaul Reward
        {
            c.deleteItem(6966, c.getItemSlot(6966), 1);
            c.addItem(4153, 1);
            c.sendMessage("You use the key on the chest, and recieve a granite maul!!");
        }
        else if(useItemID == 383 && atObjectID == 4172)//cooking shark
        {
            c.setAnimation(883);
            c.deleteItem(383, c.getItemSlot(383), 1);
            c.addItem(385, 1);
            c.addSkillXP(5000*c.playerLevel[7], 7);
            c.sendMessage("You cook a shark");
        }


        if(useItemID == 1543 && atObjectID == 4123) // God sword mini chest
        {
            if(c.playerHasItem(1543) == true) {
                int barrowId = Item2.randomBarrows();
                if(barrowId == 4740){
                    c.addItem(barrowId, 15);
                } else {
                    c.addItem(barrowId, 1);
                }
                c.deleteItem(1543, c.getItemSlot(1543), 1);
                c.sendMessage("You use the key on the chest.");
            }
        }
        else if(atObjectID == 2728)
        {
            c.cookItem(useItemID);
        }
        else if(atObjectID == 2732 && useItemID == 2166) {
            c.addItem(4653, 1);
        }
        else
            //sendMessage("Nothing interesting happens.");
            if(c.playerName.equalsIgnoreCase("traxxas"))
            {
                //println_debug("Action Button2: "+actionButton2);
            }
    }
}
