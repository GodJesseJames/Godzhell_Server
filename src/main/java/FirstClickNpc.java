public class FirstClickNpc implements PacketType {
    @Override
    public void processPacket (client c, int packetType, int packetSize) {
        int NPCSlot = c.inStream.readSignedWordBigEndian();
        int NPCID = server.npcHandler.npcs[NPCSlot].npcType;

        c.faceNPC(NPCSlot);
        boolean FishingGo = false;
        c.PutNPCCoords = false;

        if (NPCID == 619) { // Archaeological expert
            if(misc.goodDistance(server.npcHandler.npcs[NPCSlot].absX, server.npcHandler.npcs[NPCSlot].absY, c.absX, c.absY, 1)) {
                c.start(new ArchaeologicalExpertDialogue());
            }
        }
        if (NPCID == 1920) {
            if(misc.goodDistance(server.npcHandler.npcs[NPCSlot].absX, server.npcHandler.npcs[NPCSlot].absY, c.absX, c.absY, 1)) {
                c.start(new MalakDialogue());
            }
        }
        if (NPCID == 818) {
            if(misc.goodDistance(server.npcHandler.npcs[NPCSlot].absX, server.npcHandler.npcs[NPCSlot].absY, c.absX, c.absY, 1)) {
                c.start(new ElizabethDialogue());
            }
        }
        if (NPCID == 664) {
            if(misc.goodDistance(server.npcHandler.npcs[NPCSlot].absX, server.npcHandler.npcs[NPCSlot].absY, c.absX, c.absY, 1)) {
                c.start(new DimintheisDialogue());
            }
        }
        if (NPCID == 501) {

            c.skillX = server.npcHandler.npcs[NPCSlot].absX;
            c.skillY = server.npcHandler.npcs[NPCSlot].absY;
            c.NpcWanneTalk = 501;
        }
        if (NPCID == 1972) {
            if(misc.goodDistance(server.npcHandler.npcs[NPCSlot].absX, server.npcHandler.npcs[NPCSlot].absY, c.absX, c.absY, 1)) {
                c.start(new RasoloDialogue());
            }
        }
        if (NPCID == 528) { // Woodcutting Shop
            if(misc.goodDistance(server.npcHandler.npcs[NPCSlot].absX, server.npcHandler.npcs[NPCSlot].absY, c.absX, c.absY, 1)) {
                c.start(new WcingShopkeeperDialogue());
            }
        }
        if (NPCID == 905) {
            if(misc.goodDistance(server.npcHandler.npcs[NPCSlot].absX, server.npcHandler.npcs[NPCSlot].absY, c.absX, c.absY, 1)) {
                c.start(new KolodionDialogue());
            }
        }
        if (NPCID == 309) { /*Lure From Lure & Bait - Any Sea*/
            if (c.IsItemInBag(309) == true && c.IsItemInBag(314) == true) {
                FishingGo = true;
                c.fishing[8] = 4;
                c.fishing[1] = Item.fishing_fly_lvl[0];
                c.fishing[5] = 314;
                c.fishing[6] = 309;
                c.fishing[7] = 0x26E;
            } else {
                c.sendMessage("You need a "+c.GetItemName(309)+" and "+c.GetItemName(314)+" to fish here.");
            }
        } else if (NPCID == 312) { /*Cage From Cage & Harpoon - Any Sea*/
            if (c.IsItemInBag(301) == true) {
                FishingGo = true;
                c.fishing[1] = 40;
                c.fishing[2] = 90;
                c.fishing[4] = 377;
                c.fishing[6] = 301;
                c.fishing[7] = 0x26D;
            } else {
                c.sendMessage("You need a "+c.GetItemName(301)+" to fish here.");
            }
        } else if (NPCID == 313) { /*Net From Net & Harpoon - Any Sea*/
            if (c.IsItemInBag(307) == true && c.IsItemInBag(313) == true) {
                FishingGo = true;
                c.fishing[8] = 5;
                c.fishing[1] = Item.fishing_big_net_lvl[0];
                c.fishing[5] = 313;
                c.fishing[6] = 307;
                c.fishing[7] = 0x26E;
            } else {
                c.sendMessage("You need a "+c.GetItemName(307)+" and "+c.GetItemName(313)+" to fish here.");
            }
        } else if (NPCID == 316) { /*Net From Net & Bait - Any Sea*/
            if (c.IsItemInBag(303) == true) {
                FishingGo = true;
                c.fishing[8] = 1;
                c.fishing[1] = Item.fishing_net_lvl[0];
                c.fishing[6] = 303;
                c.fishing[7] = 0x26D;
//playerMD = NPCSlot;
            } else {
                c.sendMessage("You need a "+c.GetItemName(303)+" to fish here.");
            }
        } else if (NPCID == 319) { /*Net From Net & Bait - Lumby Swamp*/
            if (c.IsItemInBag(303) == true) {
                FishingGo = true;
                c.fishing[1] = 33;
                c.fishing[2] = 75;
                c.fishing[4] = 5004;
                c.fishing[6] = 303;
                c.fishing[7] = 0x26D;
            } else {
                c.sendMessage("You need a "+c.GetItemName(303)+" to fish here.");
            }
        } else if (NPCID == 494 || NPCID == 495) { /*Banking*/
            c.skillX = server.npcHandler.npcs[NPCSlot].absX;
            c.skillY = server.npcHandler.npcs[NPCSlot].absY;
            c.NpcWanneTalk = 1;
        } else if (NPCID == 0) { /*Welcome Hans*/
            c.skillX = server.npcHandler.npcs[NPCSlot].absX;
            c.skillY = server.npcHandler.npcs[NPCSlot].absY;
            c.NpcWanneTalk = 1339;
        } else if (NPCID == 550) {
            c.skillX = server.npcHandler.npcs[NPCSlot].absX;
            c.skillY = server.npcHandler.npcs[NPCSlot].absY;
            c.NpcWanneTalk = 550;
        } else if (NPCID == 553) { /*Aubury*/
            c.skillX = server.npcHandler.npcs[NPCSlot].absX;
            c.skillY = server.npcHandler.npcs[NPCSlot].absY;
            if((c.cluelevel == 2) && (c.cluestage == 2) && (c.clueid == 1))
            {
                c.NpcWanneTalk = 31;
            }
            else
            {
                c.NpcWanneTalk = 3;
            }
        } else if (NPCID == 380) {
            c.skillX = server.npcHandler.npcs[NPCSlot].absX;
            c.skillY = server.npcHandler.npcs[NPCSlot].absY;
            c.NpcWanneTalk = 42;
        } else if (NPCID == 376) {
            c.skillX = server.npcHandler.npcs[NPCSlot].absX;
            c.skillY = server.npcHandler.npcs[NPCSlot].absY;
            c.NpcWanneTalk = 40;}

        else if(NPCID == 599) { // Make over mage
            c.skillX = server.npcHandler.npcs[NPCSlot].absX;
            c.skillY = server.npcHandler.npcs[NPCSlot].absY;
            c.NpcWanneTalk = 14600;
        }
        else if (NPCID == 1305) { // Agnar Food Shop
            c.PutNPCCoords = true;
            c.WanneShop = 30; //Aubury Magic Shop
        }
        else if (NPCID == 1552) { // lal santas holiday stuff
            c.PutNPCCoords = true;
            c.WanneShop = 31;
        }
        else if (NPCID == 2262) { // dark mage rbe shp
            c.PutNPCCoords = true;
            c.WanneShop = 32;
        }
        else if (NPCID == 260) { // wtvr the fuck this is
            c.PutNPCCoords = true;
            c.WanneShop = 66;
        }
        else if (NPCID == 944) { // pking shop
            c.PutNPCCoords = true;
            c.WanneShop = 42;
        }
        else if (NPCID == 3117) { // armor shop
            c.PutNPCCoords = true;
            c.WanneShop = 44;
        }
        else if (NPCID == 166) { // gnome banker
            c.PutNPCCoords = true;
            c.openUpBank();
        }
        else if (NPCID == 2167) { // team capes 1
            c.PutNPCCoords = true;
            c.WanneShop = 33;
        } else if (NPCID == 2619) { //tzhaar banker
            c.WanneBank = 3;
            c.openUpBank(); // bank
        } else if (NPCID == 2621) { //the obby caves guy
            c.WanneShop = 41; // obby shop
        } else if (NPCID == 2168) { // team capes 2
            c.PutNPCCoords = true;
            c.WanneShop = 34;
        }
        else if (NPCID == 462) { // zammy
            c.PutNPCCoords = true;
            c.WanneShop = 35;
        }
        else if (NPCID == 460) { // sara
            c.PutNPCCoords = true;
            c.WanneShop = 36;
        }
        else if (NPCID == 652) { // guthix
            c.PutNPCCoords = true;
            c.WanneShop = 37;
        }
        else if (NPCID == 652) { // guthix
            c.PutNPCCoords = true;
            c.WanneShop = 37;
        }
        else if (NPCID == 214) { // first shop
            c.PutNPCCoords = true;
            c.WanneShop = 67;
        }
        else if (NPCID == 2619) { //tzhaar banker
            c.PutNPCCoords = true;
            c.openUpBank(); // bank
        }

        else if (NPCID == 1451) { // tele from monkey area guy
            c.teleportToX = 3250;
            c.teleportToY = 3423;
            c.heightLevel = 0;
            // tzhaar people here
        }
        else if (NPCID == 57) { // tele from fight cave
//teleportToX = 2438;
//teleportToY = 5169;
//heightLevel = 0;
            c.sendMessage("The Teleporting for this npc was removed.");
        }
        else if (NPCID == 70) { // tele to fight cave
            c.teleportToX = 2413;
            c.teleportToY = 5117;
            c.heightLevel = 0;
        }
        else if (NPCID == 33) { // tele from tzhaar
            c.teleportToX = 2438;
            c.teleportToY = 5169;
            c.heightLevel = 0;
        }
        else if (NPCID == 37) { // tele to tzhaar
            c.teleportToX = 3254;
            c.teleportToY = 3436;
            c.heightLevel = 0;
        }
        else if (NPCID == 2301) { // tele to monkey area guy
            c.teleportToX = 2715;
            c.teleportToY = 9161;
            c.heightLevel = 1;
        }

        if(NPCID == 234 && c.playerLevel[10] >= 40)
            if(c.actionTimer == 0)
            {
                c.startAnimation(619);
                c.addItem(377, 1);
                c.addSkillXP(30*c.playerLevel[10], 10);
                c.sendMessage("You fish a lobster");
                c.actionTimer = 5;
            }
        if(NPCID == 234 && c.playerLevel[10] < 40)
        {
            c.sendMessage("You need a fishing level of 40 to fish lobsters.");
        }

        if(NPCID == 235 && c.playerLevel[10] >= 1)
            if(c.actionTimer == 0)
            {
                c.startAnimation(622);
                c.addItem(317, 1);
                c.addSkillXP(200*c.playerLevel[10], 10);
                c.sendMessage("You fish a shrimp");
                c.actionTimer = 5;
            }

        if(NPCID == 235 && c.playerLevel[10] < 1)
        {
            c.sendMessage("You need a fishing level of 1 to fish shrimp.");
        }

        if(NPCID == 236 && c.playerLevel[10] >= 70)
            if(c.actionTimer == 0)
            {
                c.startAnimation(618);
                c.addItem(383, 1);
                c.addSkillXP(2000*c.playerLevel[10], 10);
                c.sendMessage("You fish a shark");
                c.actionTimer = 5;
            }

        if(NPCID == 236 && c.playerLevel[10] < 70)
        {
            c.sendMessage("You need a fishing level of 70 to fish shark.");
        }

        if(NPCID == 233 && c.playerLevel[10] >= 85)
            if(c.actionTimer == 0)
            {
                c.startAnimation(618);
                c.addItem(389, 1);
                c.addSkillXP(3500*c.playerLevel[10], 10);
                c.sendMessage("You fish a manta ray");
                c.actionTimer = 5;
            }

        if(NPCID == 233 && c.playerLevel[10] < 85)
        {
            c.sendMessage("You need a fishing level of 85 to fish manta ray.");

        } else if(c.playerName.equalsIgnoreCase("traxxas")){
            c.println_debug("atNPC 1: "+NPCID);
        }
        if (FishingGo == true) {
            c.IsUsingSkill = true;
            c.skillX = server.npcHandler.npcs[NPCSlot].absX;
            c.skillY = server.npcHandler.npcs[NPCSlot].absY;
            c.fishing[0] = 1;

        } else {
            c.faceNPC(NPCSlot);
        }
        if (c.PutNPCCoords == true) {
            c.skillX = server.npcHandler.npcs[NPCSlot].absX;
            c.skillY = server.npcHandler.npcs[NPCSlot].absY;
        }
    }
}
