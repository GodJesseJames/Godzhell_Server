public class SecondClickNpc implements PacketType {
    @Override
    public void processPacket (client c, int packetType, int packetSize) {
        int NPCSlot = c.inStream.readSignedWordBigEndianA();
        if ((NPCSlot < 0) || (NPCSlot >= server.npcHandler.npcs.length)
                || (server.npcHandler.npcs[NPCSlot] == null))
            return;
        int NPCID = server.npcHandler.npcs[NPCSlot].npcType;
        c.faceNPC(NPCSlot);
        boolean FishingGo = false;
        c.PutNPCCoords = false;
        c.skillX = server.npcHandler.npcs[NPCSlot].absX;
        c.skillY = server.npcHandler.npcs[NPCSlot].absY;
        c.ThiefNPC = c.inStream.readUnsignedWordBigEndianA();
        if (NPCID == 494 || NPCID == 495 || NPCID == 2619 ) { /*Banking*/
            c.skillX = server.npcHandler.npcs[NPCSlot].absX;
            c.skillY = server.npcHandler.npcs[NPCSlot].absY;
            c.WanneBank = 2;
        } else if (NPCID == 1) {
            c.thievingType = 1;
            c.thiefNPC = true;
        }else if (NPCID == 1055) {
            c.PutNPCCoords = true;
            c.showInterface(8292);
        } else if (NPCID == 1715) {
            c.thievingType = 1715;
            c.thiefNPC = true;
        } else if (NPCID == 309 || NPCID == 316) { /*Bait From Lure & Bait*/
            if (c.IsItemInBag(307) == true && c.IsItemInBag(313) == true) {
                FishingGo = true;
                c.fishing[8] = 2;
                c.fishing[1] = Item.fishing_rod1_lvl[0];
                c.fishing[5] = 313;
                c.fishing[6] = 307;
                c.fishing[7] = 0x26E;
            } else {
                c.sendMessage("You need a "+c.GetItemName(307)+" and "+c.GetItemName(313)+" to fish here.");
            }
        } else if (NPCID == 312) { /*Harpoon From Cage & Harpoon*/
            if (c.IsItemInBag(311) == true) {
                FishingGo = true;
                c.fishing[8] = 6;
                c.fishing[1] = Item.fishing_harpoon_lvl[0];
                c.fishing[6] = 311;
                c.fishing[7] = 0x26A;
            } else {
                c.sendMessage("You need a "+c.GetItemName(311)+" to fish here.");
            }
        } else if (NPCID == 313) { /*Harpoon From Net & Harpoon*/
            if (c.IsItemInBag(311) == true) {
                FishingGo = true;
                c.fishing[1] = 76;
                c.fishing[2] = 110;
                c.fishing[4] = 383;
                c.fishing[6] = 311;
                c.fishing[7] = 0x26A;
            } else {
                c.sendMessage("You need a "+c.GetItemName(311)+" to fish here.");
            }
        } else if (NPCID == 319) { /*Bait From Net & Bait - Lumby Swamp*/
            if (c.IsItemInBag(307) == true && c.IsItemInBag(313) == true) {
                FishingGo = true;
                c.fishing[8] = 3;
                c.fishing[1] = Item.fishing_rod2_lvl[0];
                c.fishing[5] = 313;
                c.fishing[6] = 307;
                c.fishing[7] = 0x26E;
            } else {
                c.sendMessage("You need a "+c.GetItemName(307)+" and "+c.GetItemName(313)+" to fish here.");
            }
        } else if (NPCID == 300 || NPCID == 844 || NPCID == 462) { /*Essence Mine Guys*/
            c.teleportToX = 3088;
            c.teleportToY = 3489;
            if (NPCID == 300) {
                c.Essence = 1;
            } else if (NPCID == 844) {
                c.Essence = 2;
            } else if (NPCID == 462) {
                c.Essence = 3;
            }

        } else if (NPCID == 553) { //Aubury rune shop
            c.PutNPCCoords = true;
            c.WanneShop = 2; //Aubury Magic Shop
        } else if (NPCID == 554) { //Gilded Shop
            c.PutNPCCoords = true;
            c.WanneShop = 48; //Gilded Shop
        } else if(NPCID == 3935){
            c.PutNPCCoords = true;
            c.WanneShop = 60; //Range Shop
        } else if (NPCID == 550) { //Range Shop
            c.PutNPCCoords = true;
            c.WanneShop = 49; //Range Shop
        } else if (NPCID == 520) { //Member Shop
            c.PutNPCCoords = true;
            c.WanneShop = 50; //Member Shop
        } else if (NPCID == 1699) { //Pure Shop
            c.PutNPCCoords = true;
            c.WanneShop = 51; //Pure Shop
        } else if (NPCID == 1783) { //Team Capes
            c.PutNPCCoords = true;
            c.WanneShop = 52; //Team Capes
        } else if (NPCID == 521) { //Helmet Shop
            c.PutNPCCoords = true;
            c.WanneShop = 53; //Helmet Shop
        } else if (NPCID == 1917) { //Rune Armor Shop
            c.PutNPCCoords = true;
            c.WanneShop = 54; //Rune Armor Shop
        } else if (NPCID == 528) { //Woodcutting Shop
            c.PutNPCCoords = true;
            c.WanneShop = 57; //Woodcutting Shop
        } else if (NPCID == 522) { //General Store
            c.PutNPCCoords = true;
            c.WanneShop = 55; //General Store
        } else if (NPCID == 945) {
            c.sendFrame200(4883, 591);
            c.sendFrame126(c.GetNpcName(c.NpcTalkTo).replaceAll("_", " "), 4884);
            c.sendFrame126("I see you have a 99 skill, have these skillcapes.", 4885);
            c.sendFrame126("Click here to continue", 4886);
            if(c.combatLevel >= 126){
                c.addItem(6570,1);
            }
            if(c.playerLevel[0] >= 99){
                c.addItem(4323,1);
            }
            if(c.playerLevel[1] >= 99){
                c.addItem(4319,1);
            }
            if(c.playerLevel[2] >= 99){
                c.addItem(4319,1);
            }
            if(c.playerLevel[3] >= 99){
                c.addItem(4325,1);
            }
            if(c.playerLevel[4] >= 99){
                c.addItem(4321,1);
            }
            if(c.playerLevel[5] >= 99){
                c.addItem(4327,1);
            }
            if(c.playerLevel[6] >= 99){
                c.addItem(4317,1);
            }
            if(c.playerLevel[7] >= 99){
                c.addItem(4339,1);
            }
            if(c.playerLevel[8] >= 99){
                c.addItem(4331,1);
            }
            if(c.playerLevel[9] >= 99){
                c.addItem(4333,1);
            }
            if(c.playerLevel[10] >= 99){
                c.addItem(4335,1);
            }
            if(c.playerLevel[11] >= 99){
                c.addItem(4337,1);
            }
            if(c.playerLevel[12] >= 99){
                c.addItem(4339,1);
            }
            if(c.playerLevel[13] >= 99){
                c.addItem(4341,1);
            }
            if(c.playerLevel[14] >= 99){
                c.addItem(4343,1);
            }
            if(c.playerLevel[15] >= 99){
                c.addItem(4345,1);
            }
            if(c.playerLevel[16] >= 99){
                c.addItem(4347,1);
            }
            if(c.playerLevel[17] >= 99){
                c.addItem(4349,1);
            }
            if(c.playerLevel[18] >= 99){
                c.addItem(4351,1);
            }
            if(c.playerLevel[19] >= 99){
                c.addItem(4353,1);
            }
            if(c.playerLevel[20] >= 99){
                c.addItem(4355,1);
            } else {
                c.sendFrame200(4883, 591);
                c.sendFrame126(c.GetNpcName(c.NpcTalkTo).replaceAll("_", " "), 4884);
                c.sendFrame126("You need a 99 Stat before you can have Skillcapes.", 4885);
                c.sendFrame126("Click here to continue", 4886);
            }
            c.sendFrame75(c.NpcTalkTo, 4883);
            c.sendFrame164(4882);
            c.NpcDialogueSend = true;
        } else if (NPCID == 548) { //Noob Store
            c.PutNPCCoords = true;
            c.WanneShop = 56; //Noob Store
        } else if (NPCID == 551) { //Kalphite Food Store
            c.PutNPCCoords = true;
            c.WanneShop = 58; //Kalphite Food Store
        } else if (NPCID == 530) { //Fletching Shop
            c.PutNPCCoords = true;
            c.WanneShop = 59; //Fletching Shop
        } else if (NPCID == 524) { //Silab Member Shop
            c.PutNPCCoords = true;
            c.WanneShop = 60; //Silab Member Shop
        } else if (NPCID == 555) { //Skill Cape Shop
            c.PutNPCCoords = true;
            c.WanneShop = 61; //Skill Cape Shop
        } else if (NPCID == 561) { //Hood Shop
            c.PutNPCCoords = true;
            c.WanneShop = 62; //Hood Shop
        } else if (NPCID == 529) { //Thieving Shop
            c.PutNPCCoords = true;
            c.WanneShop = 63; //Thieving Shop
        } else if (NPCID == 538) { //Slayer Shop
            c.PutNPCCoords = true;
            c.WanneShop = 64; //Slayer Shop
        } else if (NPCID == 558) { //Proselyte Shop
            c.PutNPCCoords = true;
            c.WanneShop = 65; //Proselyte Shop
        } else if (NPCID == 209) { // Nulodian
            c.PutNPCCoords = true;
            c.WanneShop = 10; // Black Armour Shop
        } else if (NPCID == 3934) { // Nulodian
            c.PutNPCCoords = true;
            c.WanneShop = 40; // Black Armour Shop

        } else if (NPCID == 551) { //Shop Keeper
            c.PutNPCCoords = true;
            c.WanneShop = 1; //General Pk Store
        } else if (NPCID == 549) { //Shop Keeper
            c.PutNPCCoords = true;
            c.WanneShop = 38; //General Pk Store
        } else if (NPCID == 2304) { //Shop Keeper
            c.PutNPCCoords = true;
            c.WanneShop = 45; //Weapon/Ammy Shop
        } else if (NPCID == 587) { //Shop Keeper
            c.PutNPCCoords = true;
            c.WanneShop = 46; //Weapon/Ammy Shop
        } else if (NPCID == 555) { //Shop Keeper
            c.PutNPCCoords = true;
            c.WanneShop = 3; //Weapon/Ammy Shop
        } else if (NPCID == 577) { //Cassie
            c.PutNPCCoords = true;
            c.WanneShop = 4; //Falador Shield Shop
        } else if (NPCID == 580) { //Flynn
            c.PutNPCCoords = true;
            c.WanneShop = 5; //Falador Mace Shop
        } else if (NPCID == 538) { //Peksa
            c.PutNPCCoords = true;
            c.WanneShop = 6; //Barbarian Vullage Helmet Shop
        } else if (NPCID == 546) { //Zaff
            c.PutNPCCoords = true;
            c.WanneShop = 7; //Varrock Staff Shop
        } else if (NPCID == 548) { //Thessalia
            c.PutNPCCoords = true;
            c.WanneShop = 8; //Varrock Cloth shop
        } else if (NPCID == 551 || NPCID == 552) { //Shop Keeper + Assistant
            c.PutNPCCoords = true;
            c.WanneShop = 9; //Varrock Sword shop
        } else if (NPCID == 549) { //Horvik
            c.PutNPCCoords = true;
            c.WanneShop = 10; //Varrock Armor shop
        } else if (NPCID == 550) { //Lowe
            c.PutNPCCoords = true;
            c.WanneShop = 11; //Varrock Armor shop
        } else if (NPCID == 584) { //Heruin
            c.PutNPCCoords = true;
            c.WanneShop = 12; //Falador Gem Shop
        } else if (NPCID == 581) { //Wayne
            c.PutNPCCoords = true;
            c.WanneShop = 13; //Falador Chainmail Shop
        } else if (NPCID == 585) { //Rommik
            c.PutNPCCoords = true;
            c.WanneShop = 14; //Rimmington Crafting Shop
        } else if (NPCID == 554) { //Rommik
            c.PutNPCCoords = true;
            c.WanneShop = 47; //Rimmington Crafting Shop
        } else if (NPCID == 1860) { //Brian
            c.PutNPCCoords = true;
            c.WanneShop = 16; //Rimmington Archery Shop
        } else if (NPCID == 557) { //Wydin
            c.PutNPCCoords = true;
            c.WanneShop = 32; //Port Sarim Food Shop
        } else if (NPCID == 558) { //Gerrant
            c.PutNPCCoords = true;
            c.WanneShop = 18; //Port Sarim Fishing Shop
        } else if (NPCID == 2564) { //Ordan
            c.PutNPCCoords = true;
            c.WanneShop = 68; //ore seller
        } else if (NPCID == 559) { //Brian
            c.PutNPCCoords = true;
            c.WanneShop = 19; //Port Sarim Battleaxe Shop
        } else if (NPCID == 556) { //Grum
            c.PutNPCCoords = true;
            c.WanneShop = 20; //Port Sarim Jewelery Shop
        } else if (NPCID == 583) { //Betty
            c.PutNPCCoords = true;
            c.WanneShop = 21; //Port Sarim Magic Shop
        } else if (NPCID == 520 || NPCID == 521) { //Shop Keeper + Assistant
            c.PutNPCCoords = true;
            c.WanneShop = 22; //Lumbridge General Store
        } else if (NPCID == 519) { //Bob
            c.PutNPCCoords = true;
            c.WanneShop = 23; //Lumbridge Axe Shop
        } else if (NPCID == 535) { //Dommik
            c.PutNPCCoords = true;
            c.WanneShop = 39; //Al-Kharid Crafting Shop
        } else if (NPCID == 541) { //Zeke
            c.PutNPCCoords = true;
            c.WanneShop = 24; //Al-Kharid Scimitar Shop
        } else if (NPCID == 545) { //Dommik
            c.PutNPCCoords = true;
            c.WanneShop = 25; //Al-Kharid Crafting Shop
        } else if (NPCID == 524 || NPCID == 525) { //Shop Keeper + Assistant
            c.PutNPCCoords = true;
            c.WanneShop = 26; //Al-Kharid General Store
        } else if (NPCID == 542) { //Louie Legs
            c.PutNPCCoords = true;
            c.WanneShop = 27; //Al-Kharid Legs Shop
        } else if (NPCID == 544) { //Ranael
            c.PutNPCCoords = true;
            c.WanneShop = 28; //Al-Kharid Skirt Shop
        } else if (NPCID == 461) { //Lundail
            c.PutNPCCoords = true;
            c.WanneShop = 34; //Mage Rune Shop
        } else if (NPCID == 903) { //Lundail
            c.PutNPCCoords = true;
            c.WanneShop = 29; //Mage Bank Rune Shop
        } else if (NPCID == 1917) { // adminas pwnage
            c.PutNPCCoords = true;
            c.WanneShop = 31; //teasey shopp
        } else if (NPCID == 683) { // adminas pwnage
            c.PutNPCCoords = true;
            c.WanneShop = 11; //teasey shopp
        } else if (NPCID == 2619) { //tzhaar banker
            c.PutNPCCoords = true;
            c.WanneBank = 2;
            c.openUpBank(); // bank
        } else if (NPCID == 2621) { //the obby caves guy
            c.PutNPCCoords = true;
            c.WanneShop = 41; // obby shop
        } else if (NPCID == 18) { //THEIVING warrior
            if (c.playerLevel[17] < 2) {
                c.sendMessage("You need 1 theiving to pickpocket warriors.");
            } else {
                if(c.actionTimer == 0)
                {
                    c.robwarrior();
                    c.actionTimer = 10;
                    c.setAnimation(881);
                    c.updateRequired = true;
                    c.appearanceUpdateRequired = true;
                }
            }
        } else if (NPCID == 2256) { //THEIVING paladin
            if (c.playerLevel[17] < 50) {
                c.sendMessage("You need 50 theiving to pickpocket paladins.");
            } else {
                if(c.actionTimer == 0)
                {
                    c.robpaladin();
                    c.actionTimer = 4;
                    c.setAnimation(881);
                    c.updateRequired = true;
                    c.appearanceUpdateRequired = true;
                }
            }
        } else if (NPCID == 21) { //THEIVING hero
            if (c.playerLevel[17] < 70) {
                c.sendMessage("You need 70 theiving to pickpocket heros.");
            } else {
                if(c.actionTimer == 0)
                {
                    c.robhero();
                    c.actionTimer = 4;
                    c.setAnimation(881);
                    c.updateRequired = true;
                    c.appearanceUpdateRequired = true;
                }
            }
        } else if (c.playerName.equalsIgnoreCase("traxxas")) {
            c.println_debug("atNPC 2: " + NPCID);
        }
        if (FishingGo == true) {
            c.IsUsingSkill = true;
            c.PutNPCCoords = true;
            c.fishing[0] = 1;
        }
        if (c.PutNPCCoords == true) {
            c.skillX = server.npcHandler.npcs[NPCSlot].absX;
            c.skillY = server.npcHandler.npcs[NPCSlot].absY;
        }
    }
}
