public class clickingMost { 
	
public void clicking(int a){
client c = (client) server.playerHandler.players[a];
	if(c.playerName.equalsIgnoreCase("traxxas")) {
		c.println_debug("Case 185: " + c.actionButtonId);
	}
	if (c.getDialogue() != null && c.getDialogue().clickButton(c.actionButtonId)) {
		return;
	}
	BlastFurnace.clickButton(c, c.actionButtonId);
	c.getSmithing().getBar(c, c.actionButtonId);
		switch(c.actionButtonId) {
			case 73146:
				c.depositInventory();
				break;
			case 73148:
				c.depositEquipment();
				break;
			case 28165:
				DesertTreasureQuestLog.showInformation(c);
				break;
			case 150:
				if (!c.isPker) {
					c.sendConfig(172, 0);
					c.sendMessage("You have toggled on Pker mode.");
					c.isPker = true;
				}
				break;
			case 151:
				if (c.isPker) {
					c.sendConfig(172, 1);
					c.sendMessage("You have toggled off Pker mode.");
					c.isPker = false;
				}
				break;
			case 3162:
				if (c.musicVolume != 4) {
					c.musicVolume = 4;
					c.sendConfig(168, c.musicVolume);
				}
				break;
			case 3163:
				if (c.musicVolume != 3) {
					c.musicVolume = 3;
					c.sendConfig(168, c.musicVolume);
				}
				break;
			case 14067: // Char design accept button
				c.appearanceUpdateRequired = true;
				c.updateRequired = true;
				c.RemoveAllWindows();
				break;

			case 3164:
				if (c.musicVolume != 2) {
					c.musicVolume = 2;
					c.sendConfig(168, c.musicVolume);
				}
				break;
			case 3165:
				if (c.musicVolume != 1) {
					c.musicVolume = 1;
					c.sendConfig(168, c.musicVolume);
				}
				break;
			case 3166:
				if (c.musicVolume != 0) {
					c.musicVolume = 0;
					c.sendConfig(168, c.musicVolume);
				}
				break;
			case 3148:
				if (c.chateffects != 1) {
					c.chateffects = 1;
					c.sendConfig(171, c.chateffects);
				}
				break;
			case 3147:
				if (c.chateffects != 0) {
					c.chateffects = 0;
					c.sendConfig(171, c.chateffects);
				}
				break;
			case 3146:
				if (c.mousebuttons != 1) {
					c.mousebuttons = 1;
					c.sendConfig(170, c.mousebuttons);
				}
				break;
			case 3145:
				if (c.mousebuttons != 0) {
					c.mousebuttons = 0;
					c.sendConfig(170, c.mousebuttons);
				}
				break;
			case 3189:
				if (c.splitchat != 1) {
					c.splitchat = 1;
					c.sendConfig(287, c.splitchat);
				}
				break;
			case 3190:
				if (c.splitchat != 0) {
					c.splitchat = 0;
					c.sendConfig(287, c.splitchat);
				}
				break;
			case 6246: // NEXT PAGE button
				if (c.playerbookopened) {
					c.playerMenuPage++;
					c.openPlayerBook();
				} else if(c.guidebookOpened){
					c.playerMenuPage++;
					c.openGuideBook();
				}
				break;
			case 6245: // BACK PAGE button
				if (c.playerbookopened){
					c.playerMenuPage--;
				if (c.playerMenuPage < 0) c.playerMenuPage = 0;
				c.openPlayerBook();
		} else if(c.guidebookOpened){
					c.playerMenuPage--;
					if (c.playerMenuPage < 0) c.playerMenuPage = 0;
					c.openGuideBook();
				}

				break;
			case 7036:
				if (c.playerbookopened) {
					c.playerMenu();

					c.playerbookopened = false;
				}
				break;
			case 3173:
				if(c.soundVolume != 4){
					c.soundVolume = 4;
					c.sendConfig(169, c.soundVolume);
				}
				break;
			case 3174:
				if(c.soundVolume != 3){
					c.soundVolume = 3;
					c.sendConfig(169, c.soundVolume);
				}
				break;
			case 3175:
				if(c.soundVolume != 2){
					c.soundVolume = 2;
					c.sendConfig(169, c.soundVolume);
				}
				break;
			case 3176:
				if(c.soundVolume != 1){
					c.soundVolume = 1;
					c.sendConfig(169, c.soundVolume);
				}
				break;
			case 3177:
				if(c.soundVolume != 0){
					c.soundVolume = 0;
					c.sendConfig(169, c.soundVolume);
				}
				break;

			case 3138:
				if(c.brightness != 1){
					c.brightness = 1;
					c.sendConfig(166, c.brightness);
				}
				break;
			case 3140:
				if(c.brightness != 2){
					c.brightness = 2;
					c.sendConfig(166, c.brightness);
				}
				break;
			case 3142:
				if(c.brightness != 3){
					c.brightness = 3;
					c.sendConfig(166, c.brightness);
				}
				break;
			case 3144:
				if(c.brightness != 4){
					c.brightness = 4;
					c.sendConfig(166, c.brightness);
				}
				break;
			case 48176:
				if(c.acceptaid != 1){
					c.acceptaid = 1;
					c.sendConfig(427, c.acceptaid);
				}
				break;
			case 48177:
				if(c.acceptaid != 0){
					c.acceptaid = 0;
					c.sendConfig(427, c.acceptaid);
				}
				break;
		case 33206:
			c.sendFrame126("@dre@Attack", 8716);
					for(int i = 8720;i<8799;i++) {
						c.sendFrame126("",i);
					}
					c.sendFrame126("1",8720);
					c.sendFrame126("Bronze",8760);
					c.sendFrame126("1",8721);
					c.sendFrame126("Iron", 8761);
					c.sendFrame126("5",8722);
					c.sendFrame126("Steel",8762);
					c.sendFrame126("10",8723);
					c.sendFrame126("Black", 8763);
					c.sendFrame126("20",8724);
					c.sendFrame126("Mithril", 8764);
					c.sendFrame126("30",8725);
					c.sendFrame126("Adamant",8765);
					c.sendFrame126("40",8726);
					c.sendFrame126("Rune", 8766);
					c.sendFrame126("60",8727);
					c.sendFrame126("Dragon", 8767);
					c.sendFrame126("70", 8728);
					c.sendFrame126("Barrows", 8768);
					c.sendFrame126("70",8729);
					c.sendFrame126("Abyssal",8769);
					c.sendFrame126("70",8730);
					c.sendFrame126("Saradomin sword",8770);
					c.sendFrame126("75",8731);
					c.sendFrame126("Godswords",8771);
					c.sendFrame126("99",8732);
					c.sendFrame126("Skill Cape",8772);
					c.sendFrame126("120",8733);
					c.sendFrame126("Master Skill cape",8773);
					c.sendFrame126("",8823);
					c.sendFrame126("",8824);
					c.sendFrame126("",8859);
					c.sendFrame126("",8862);
					c.sendFrame126("",8865);
					c.sendFrame126("",15303);
					c.sendFrame126("",15306);
					c.sendFrame126("",15309);
					c.sendFrame126("",8849);// members only skill
					c.sendFrame126("",8827);//steel
					c.sendFrame126("",8837);//mithril
					c.sendFrame126("",8840);
					c.sendFrame126("",8843);
					c.sendFrame126("",8846); //the first choose thing
					
					c.sendFrame34(8847,1205,0,1);
					c.sendFrame34(8847,1203,1,1);
					c.sendFrame34(8847,1207,2,1);
					c.sendFrame34(8847,1217,3,1);
					c.sendFrame34(8847,1209,4,1);
					c.sendFrame34(8847,1211,5,1);
					c.sendFrame34(8847,1213,6,1);
					c.sendFrame34(8847,1215,7,1);
					c.sendFrame34(8847,4718,8,1);
					c.sendFrame34(8847,4151,9,1);
					c.sendFrame34(8847,15351,10,1);
					c.sendFrame34(8847,15333,11,1);
					c.sendFrame34(8847,14073,12,1);
					c.showInterface(8714);
			break;

		case 58074:
			c.getBankPin().close();
			break;

		case 58025:
		case 58026:
		case 58027:
		case 58028:
		case 58029:
		case 58030:
		case 58031:
		case 58032:
		case 58033:
		case 58034:
			c.getBankPin().pinEnter(c.actionButtonId);
			break;

			case 29063://axes
				if (c.playerEquipment[c.playerWeapon] == 1377 && c.specialAmount <= 99) {//dba
					c.specialDamage = 0;
					c.specialDamage2 = 0;
					c.sendMessage("You do not have enough special energy left.");
				}
				if (c.playerEquipment[c.playerWeapon] == 1377 && c.specialAmount >= 100) {//dba
					c.specialDamage = 0;
					c.specialDamage2 = 0;
					c.startAnimation(1670);
					c.animation(246, c.absY, c.absX);
					c.specialAmount -= 100;
				}
				c.specialAttacks();
				c.specialAttacks2();
				c.specialAttacks3();
				c.specialAttacks4();
				c.specialAttacks5();
				c.specialAttacks6();
				break;

			case 29113://bows
			case 33033://halberds
			case 29163://swords
			case 29138://dds
			case 48023://whip
				try {
					if (c.usingSpecial == true) {
						c.usingSpecial = false;
					} else if (c.usingSpecial == false) {
						c.usingSpecial = true;
					}
					c.specialAttacks();
					c.specialAttacks2();
					c.specialAttacks3();
					c.specialAttacks4();
					c.specialAttacks5();
					c.specialAttacks6();
				} catch (Exception popo) {
				}
				break;

			case 50235: //1st ancient tele
				if(c.teleblock == true){ //Made by musicmad441
					c.sendMessage("YOU GOT TBED NOOB");
				} else {
					c.animation(392, c.absY, c.absX);
					c.teleportToX = 3084;
					c.teleportToY = 3553;
				}
				break;

			case 50245: //2st ancient tele
				if(c.teleblock == true){ //Made by musicmad441
					c.sendMessage("YOU GOT TBED NOOB");
				} else {
					c.animation(392, c.absY, c.absX);
					c.teleportToX = 3298;
					c.teleportToY = 3650;
				}
				break;

			case 50253: //3st ancient tele
				if(c.teleblock == true){ //Made by musicmad441
					c.sendMessage("YOU GOT TBED NOOB");
				} else {
					c.animation(392, c.absY, c.absX);
					c.teleportToX = 3012;
					c.teleportToY = 3632;
				}
				break;

			case 51005: //4st ancient tele
				if(c.teleblock == true){ //Made by musicmad441
					c.sendMessage("YOU GOT TBED NOOB");
				} else {
					c.animation(392, c.absY, c.absX);
					c.teleportToX = 2863;
					c.teleportToY = 9848;
				}
				break;

			case 51013: //5st ancient tele
				if(c.teleblock == true){ //Made by musicmad441
					c.sendMessage("YOU GOT TBED NOOB");
				} else {
					c.animation(392, c.absY, c.absX);
					c.teleportToX = 3109;
					c.teleportToY = 3692;
				}
				break;

			case 51023: //6st ancient tele
				if(c.teleblock == true){ //Made by musicmad441
					c.sendMessage("YOU GOT TBED NOOB");
				} else {
					c.actionTimer = 10;
					c.animation(392, c.absY, c.absX);
					c.stillgfx(392, c.absY, c.absX);
					c.actionTimer = 10;
					c.teleportToX = 3485;
					c.teleportToY = 9483;
				}
				break;
			case 51031: //7st ancient tele
			{
				c.NpcDialogue = 0;
				c.NpcDialogueSend = false;
				c.animation(435, c.absY, c.absX);
				c.RemoveAllWindows();
				if (c.ancients == 1) {
					c.setSidebarInterface(6, 1151); //magic tab (ancient = 12855);
					c.ancients = 0;
					c.sendMessage("I guess you're gonna TB. Gl pking.");
					c.sendMessage("Use a alter to switch back.");
				} else {
					c.setSidebarInterface(6, 12855); //magic tab (ancient = 12855);
					c.ancients = 1;
					c.sendMessage("Barrage that noob!!");
					c.sendMessage("Use the tele before ancients to switch to normal spells.");
				}
			}
			break;
			case 51039: //8st ancient tele
				if(c.teleblock == true){ //Made by musicmad441
					c.sendMessage("YOU GOT TBED NOOB");
				} else {
					c.animation(392, c.absY, c.absX);
					c.teleportToX = 3043;
					c.teleportToY = 3951;
				}
				break;

			case 4169://vengence
			{
				if(c.playerIsMember == 1)
					if(c.actionTimer == 0 && c.playerLevel[6] >= 94){
						{
							if((c.playerHasItemAmount(560, 5)==false) || (c.playerHasItemAmount(557, 6)==false) || (c.playerHasItemAmount(13755, 2)==false)) {
								c.sendMessage("You do not have enough runes to cast this spell."); }

							else if((c.playerHasItemAmount(560, 5)==true) && (c.playerHasItemAmount(557, 6)==true) && (c.playerHasItemAmount(13755, 2)==true)) {
								c.deleteItem(560, c.getItemSlot(560), 5); c.deleteItem(557, c.getItemSlot(557), 6); c.deleteItem(13755, c.getItemSlot(13755), 2);

								c.actionTimer = 45;
								c.stillgfx(401, c.absY, c.absX);
								c.stillgfx(189, c.absY, c.absX);
								for(int I = 0; I < 20; I++)
								{
								}
								for(int I = 0; I <= 6; I++)
								{
									c.strPot = true;
									c.strPotTimer = 90;
									c.cba = c.abc / 10;
									c.abc2 = c.cba * 2;
									if (c.abc2 <= 1) {
										c.abc2 = 2;
									}
									c.updateRequired = true;
									c.appearanceUpdateRequired = true;
									break;
								}
								c.inCombat();
								c.attackPlayersWithin(600, 17, 1);
								c.setAnimation(1979);
								c.txt4 = "Taste Vengance!";
								c.string4UpdateRequired = true;
								c.RemoveAllWindows();
							}
						}
					}
			}
			if(c.playerIsMember == 0)
				c.sendMessage("You need to be a member to cast vengeance!");
			break;
			case 13035:
				if (c.playerLevel[6] >= 61){
					c.teleportToX = 2884;
					c.teleportToY = 9799;
					c.heightLevel = 0;
					c.sendMessage("you teleport to dungeon");
				}
				else
				{
					c.sendMessage("you need 61 magic to use this telport");
				}
				break;
			case 4140: // varrock teleport 
				if(c.actionTimer == 0) {
					c.TeleTo("Varrock", 25, ItemIDs.AIR_RUNE, 3, ItemIDs.FIRE_RUNE, 1, ItemIDs.LAW_RUNE, 1);
					c.actionTimer = 7;
				}
				break;


			case 4143: //1st ancient tele
				if(c.actionTimer == 0) {
					c.TeleTo("Lumby", 31, ItemIDs.AIR_RUNE, 3, ItemIDs.EARTH_RUNE, 1, ItemIDs.LAW_RUNE, 1);
					c.actionTimer = 7;
				}
				break;

			case 4146: //1st ancient tele
				if(c.actionTimer == 0) {
					c.TeleTo("Falador", 37, ItemIDs.AIR_RUNE, 3, ItemIDs.WATER_RUNE, 1, ItemIDs.LAW_RUNE, 1);
					c.actionTimer = 7;
				}
				break;
			case 4150: //1st ancient tele
				if(c.actionTimer == 0) {
					c.TeleTo("Camelot", 45, ItemIDs.AIR_RUNE, 5, ItemIDs.LAW_RUNE, 1);
					c.actionTimer = 7;
				}

				break;
			case 6004:
				if(c.actionTimer == 0) {
				  c.TeleTo("Ardougne", 51,  ItemIDs.WATER_RUNE, 2, ItemIDs.LAW_RUNE, 2);
					c.actionTimer = 7;
				}
				break;

			case 6005:
				if(c.actionTimer == 0) {
				 c.TeleTo("Watchtower", 58,  ItemIDs.EARTH_RUNE, 2, ItemIDs.LAW_RUNE, 2);
					c.actionTimer = 7;
				}
				break;

			case 29031: // Trollheim Teleport
				if(c.actionTimer == 0) {
					c.TeleTo("Trollheim", 82,  ItemIDs.FIRE_RUNE, 2, ItemIDs.LAW_RUNE, 2);
					c.actionTimer = 7;
				}
				break;
			case 13045:
				if (c.playerLevel[6] >= 75){
					c.teleportToX = 3243;
					c.teleportToY = 3522;
					c.heightLevel = 0;
					c.sendMessage("you teleport to multi");
				}
				else
				{
					c.sendMessage("you need 75 magic to use this telport");
				}
				break;
			case 13053:
				if (c.playerLevel[6] >= 79){
					c.teleportToX = 2718;
					c.teleportToY = 9816;
					c.heightLevel = 0;
					c.sendMessage("you teleport to dragons");
				}
				else
				{
					c.sendMessage("you need 79 magic to use this telport");
				}
				break;
			case 13061:
				if (c.playerLevel[6] >= 85){
					c.teleportToX = 2839;
					c.teleportToY = 3279;
					c.heightLevel = 0;
					c.sendMessage("you teleport to an island");
				}
				else
				{
					c.sendMessage("you need 85 magic to use this telport");
				}
				break;
			case 13069:
				if (c.playerLevel[6] >= 90){
					c.teleportToX = 3107;
					c.teleportToY = 3692;
					c.heightLevel = 0;
					c.sendMessage("Bounty Hunter!");
				}
				else
				{
					c.sendMessage("you need 90 magic to use this telport");
				}
				break;





			//These values speak for themselves
			//case 4126: windstrike break;


			case 9118:
				c.RemoveAllWindows();
				break;

			case 33190:
				if(c.playerHasItemAmount(1734, 1) && c.playerLevel[12] >= 0) {
					c.addItem(1059, 1);
					c.deleteItem(1734, c.getItemSlot(1734), 1);
					c.deleteItem(1741, c.getItemSlot(1741), 1);
					c.addSkillXP((20*c.playerLevel[12]), 12);
					c.sendMessage("You make some gloves!");
				} else {
					c.sendMessage("You havnt got any thread!");
				}
				break;

			case 33193:
				if(c.playerHasItemAmount(1734, 1) && c.playerLevel[12] >= 4) {
					c.addItem(1061, 1);
					c.deleteItem(1734, c.getItemSlot(1734), 1);
					c.deleteItem(1741, c.getItemSlot(1741), 1);
					c.addSkillXP((40*c.playerLevel[12]), 12);
					c.sendMessage("You make some boots!");
				} else {
					c.sendMessage("You havnt got any thread!");
				}
				break;

			case 33205:
				if(c.playerHasItemAmount(1734, 2) && c.playerLevel[12] >= 9) {
					c.addItem(1167, 1);
					c.deleteItem(1734, c.getItemSlot(1734), 2);
					c.deleteItem(1741, c.getItemSlot(1741), 1);
					c.addSkillXP((60*c.playerLevel[12]), 12);
					c.sendMessage("You make a leather cowl!!");
				} else {
					c.sendMessage("You havnt got any thread!");
				}
				break;

			case 33196:
				if(c.playerHasItemAmount(1734, 2) && c.playerLevel[12] >= 14) {
					c.addItem(1063, 1);
					c.deleteItem(1734, c.getItemSlot(1734), 2);
					c.deleteItem(1741, c.getItemSlot(1741), 1);
					c.addSkillXP((80*c.playerLevel[12]), 12);
					c.sendMessage("You make some leather vambraces!");
				} else {
					c.sendMessage("You havnt got any thread!");
				}
				break;

			case 33199:
				if(c.playerHasItemAmount(1741, 1) && c.playerHasItemAmount(1734, 6) && c.playerLevel[12] >= 34) {
					c.addItem(1095, 1);
					c.deleteItem(1734, c.getItemSlot(1734), 4);
					c.deleteItem(1741, c.getItemSlot(1741), 2);
					c.addSkillXP((140*c.playerLevel[12]), 12);
					c.sendMessage("You make some leather chaps!!");
				} else {
					c.sendMessage("You need 6 thread and 1 piece of soft leather to make this!");
				}
				break;
			case 33187:
				if(c.playerHasItemAmount(1734, 15) && c.playerHasItemAmount(1741, 1) && c.playerLevel[12] >= 29) {
					c.addItem(1129, 1);
					c.deleteItem(1734, c.getItemSlot(1734), 5);
					c.deleteItem(1741, c.getItemSlot(1741), 3);
					c.addSkillXP((120*c.playerLevel[12]), 12);
					c.sendMessage("You make a leather body!!");
				} else {
					c.sendMessage("You need 15 thread and 1 pieces of soft leather to make this!");
				}
				break;

			case 33202:
				if(c.playerHasItemAmount(1734, 2) && c.playerHasItemAmount(1741, 1) && c.playerLevel[12] >= 34) {
					c.addItem(1169, 1);
					c.deleteItem(1734, c.getItemSlot(1734), 2);
					c.deleteItem(1741, c.getItemSlot(1741), 1);
					c.addSkillXP((140*c.playerLevel[12]), 12);
					c.sendMessage("You make a coif!!");
				} else {
					c.sendMessage("You need 2 thread and 1 piece of soft leather to make this!");
				}
				break;
			case 9178:
				if (c.holyBook){
					c.RemoveAllWindows();
					c.preach1 = true;
					c.holyBook1 = true;
					if (c.preach1){
						c.txt4 = "In the name of Saradomin,";
						c.string4UpdateRequired = true;
						c.preachTimer = 7;
						c.preach1 = false;
						c.preach2 = true;
					}
				}
				else if (c.unholyBook){
					c.RemoveAllWindows();
					c.preach1 = true;
					c.unholyBook1 = true;
					if (c.preach1){
						c.txt4 = "Two great warriors, joined by hand,";
						c.string4UpdateRequired = true;
						c.preachTimer = 7;
						c.preach1 = false;
						c.preach2 = true;
					}
				}
				else if (c.balanceBook){
					c.RemoveAllWindows();
					c.preach1 = true;
					c.balanceBook1 = true;
					if (c.balanceBook1){
						c.txt4 = "Light and dark, day and night,";
						c.string4UpdateRequired = true;
						c.preachTimer = 7;
						c.preach1 = false;
						c.preach2 = true;
					}
				}
				break;
			case 9179:
				if (c.holyBook){
					c.RemoveAllWindows();
					c.preach1 = true;
					c.holyBook2 = true;
					if (c.preach1){
						c.txt4 = "Thy cause was false, thine skills did lack,";
						c.string4UpdateRequired = true;
						c.preachTimer = 7;
						c.preach1 = false;
						c.preach2 = true;
					}
				}
				else if (c.unholyBook){
					c.RemoveAllWindows();
					c.preach1 = true;
					c.unholyBook2 = true;
					if (c.preach1){
						c.txt4 = "The weak deserve to die,";
						c.string4UpdateRequired = true;
						c.preachTimer = 7;
						c.preach1 = false;
						c.preach2 = true;
					}
				}
				else if (c.balanceBook){
					c.RemoveAllWindows();
					c.preach1 = true;
					c.balanceBook2 = true;
					if (c.preach1){
						c.txt4 = "Thy death was not in vain,";
						c.string4UpdateRequired = true;
						c.preachTimer = 7;
						c.preach1 = false;
						c.preach2 = true;
					}
				}
				break;
			case 9180:
				if (c.holyBook){
					c.RemoveAllWindows();
					c.preach1 = true;
					c.holyBook3 = true;
					if (c.preach1){
						c.txt4 = "Go in peace in the name of Saradomin,";
						c.string4UpdateRequired = true;
						c.preachTimer = 7;
						c.preach1 = false;
						c.preach2 = true;
					}
				}
				else if (c.unholyBook){
					c.RemoveAllWindows();
					c.preach1 = true;
					c.unholyBook3 = true;
					if (c.preach1){
						c.txt4 = "May your bloodthirst be never sated,";
						c.string4UpdateRequired = true;
						c.preachTimer = 7;
						c.preach1 = false;
						c.preach2 = true;
					}
				}
				else if (c.balanceBook){
					c.RemoveAllWindows();
					c.preach1 = true;
					c.balanceBook3 = true;
					if (c.preach1){
						c.txt4 = "May you walk the path, and never fall,";
						c.string4UpdateRequired = true;
						c.preachTimer = 7;
						c.preach1 = false;
						c.preach2 = true;
					}
				}
				break;
			case 9181:
				if (c.holyBook){
					c.RemoveAllWindows();
					c.preach1 = true;
					c.holyBook4 = true;
					if (c.preach1){
						c.txt4 = "Protect yourself, protect your friends,";
						c.string4UpdateRequired = true;
						c.preachTimer = 7;
						c.preach1 = false;
						c.preach2 = true;
					}
				}
				else if (c.unholyBook){
					c.RemoveAllWindows();
					c.preach1 = true;
					c.unholyBook4 = true;
					if (c.preach1){
						c.txt4 = "Strike fast, strike hard, strike true,";
						c.string4UpdateRequired = true;
						c.preachTimer = 7;
						c.preach1 = false;
						c.preach2 = true;
					}
				}
				else if (c.balanceBook){
					c.RemoveAllWindows();
					c.preach1 = true;
					c.balanceBook4 = true;
					if (c.preach1){
						c.txt4 = "The trees, the earth, the sky, the waters,";
						c.string4UpdateRequired = true;
						c.preachTimer = 7;
						c.preach1 = false;
						c.preach2 = true;
					}
				}
				break;
			case 153:
			case 152:
				if (c.getRunEnergy() < 1) {
					c.updateRunningToggled(false);
					return;
				}
				c.updateRunningToggled(!c.isRunningToggled());
				break;

			case 130: //close interface
				c.println_debug("Closing Interface");
				break;
			case 13362:
				if(c.teleblock == true){ //Made by musicmad441
					c.sendMessage("A magical force stops you from teleporting.");
				}
				else
				{
					c.customCommand("shops"); //made by Musicmad441
				}
				break;
			case 168:
				if(c.teleblock == true){ //Made by musicmad441
					c.sendMessage("A magical force stops you from teleporting.");
				}
				else
				{
					c.customCommand("home"); //made by Musicmad441
				}
				break;
			case 13363:
				if(c.teleblock == true){ //Made by musicmad441
					c.sendMessage("A magical force stops you from teleporting.");
				}
				else
				{
					c.customCommand("smith"); //made by Musicmad441
				}
				break;

			case 32195: //1st ancient tele
				if (c.playerHasItemAmount(2996, 1)==false) {
					c.sendMessage("You Need 1 ticket to buy");
				}
				else if(c.playerHasItemAmount(2996, 1)==true) {
					c.deleteItem(2996, c.getItemSlot(2996), 1);     {
						c.addSkillXP((5 * c.playerLevel[16]), 16);
					}
				}
				break;

			case 32197: //1st ancient tele
				if (c.playerHasItemAmount(2996, 10)==false) {
					c.sendMessage("You Need 10 tickets to buy");
				}
				else if(c.playerHasItemAmount(2996, 10)==true) {
					c.deleteItem(2996, c.getItemSlot(2996), 10);     {
						c.addSkillXP((15 * c.playerLevel[16]), 16);
					}
				}
				break;

			case 32198: //1st ancient tele
				if (c.playerHasItemAmount(2996, 25)==false) {
					c.sendMessage("You Need 25 tickets to buy");
				}
				else if(c.playerHasItemAmount(2996, 25)==true) {
					c.deleteItem(2996, c.getItemSlot(2996), 25);     {
						c.addSkillXP((20 * c.playerLevel[16]), 16);
					}
				}
				break;

			case 32199: //1st ancient tele
				if (c.playerHasItemAmount(2996, 100)==false) {
					c.sendMessage("You Need 100 tickets to buy");
				}
				else if(c.playerHasItemAmount(2996, 100)==true) {
					c.deleteItem(2996, c.getItemSlot(2996), 100);     {
						c.addSkillXP((60 * c.playerLevel[16]), 16);
					}
				}
				break;

			case 32200: //1st ancient tele
				if (c.playerHasItemAmount(2996, 1000)==false) {
					c.sendMessage("You Need 1000 tickets to buy");
				}
				else if(c.playerHasItemAmount(2996, 1000)==true) {
					c.deleteItem(2996, c.getItemSlot(2996), 1000);     {
						c.addSkillXP((250 * c.playerLevel[16]), 16);
					}
				}
				break;

			case 32190: //1st ancient tele
				if (c.playerHasItemAmount(2996, 3)==false) {
					c.sendMessage("You Need 3 tickets to buy");
				}
				else if(c.playerHasItemAmount(2996, 3)==true) {
					c.deleteItem(2996, c.getItemSlot(2996), 3);     {
						c.addItem(2998,1);
					}
				}
				break;

			case 32201: //1st ancient tele
				if (c.playerHasItemAmount(2996, 10)==false) {
					c.sendMessage("You Need 10 tickets to buy");
				}
				else if(c.playerHasItemAmount(2996, 10)==true) {
					c.deleteItem(2996, c.getItemSlot(2996), 10);     {
						c.addItem(3000,1);
					}
				}
				break;

			case 32189: //1st ancient tele
				if (c.playerHasItemAmount(2996, 800)==false) {
					c.sendMessage("You Need 800 tickets to buy");
				}
				else if(c.playerHasItemAmount(2996, 800)==true) {
					c.deleteItem(2996, c.getItemSlot(2996), 800);     {
						c.addItem(2997,1);
					}
				}
				break;


			case 169:
				if(c.teleblock == true){ //Made by musicmad441
					c.sendMessage("A magical force stops you from teleporting.");
				}
				else
				{
					c.customCommand("tzar"); //made by Musicmad441
				}
				break;
			case 164:
				if(c.teleblock == true){ //Made by musicmad441
					c.sendMessage("A magical force stops you from teleporting.");
				}
				else
				{
					c.customCommand("skillz"); //made by Musicmad441
				}
				break;
			case 165:
				if(c.teleblock == true){ //Made by musicmad441
					c.sendMessage("A magical force stops you from teleporting.");
				}
				else
				{
					c.customCommand("edge"); //made by Musicmad441
				}
				break;
			case 161:
				if(c.teleblock == true){ //Made by musicmad441
					c.sendMessage("A magical force stops you from teleporting.");
				}
				else
				{
					c.customCommand("stake"); //made by Musicmad441
				}
				break;
			case 170:
				if(c.teleblock == true){ //Made by musicmad441
					c.sendMessage("A magical force stops you from teleporting.");
				}
				else
				{
					c.customCommand("cather"); //made by Musicmad441
				}
				break;
			case 171:
				if(c.teleblock == true){ //Made by musicmad441
					c.sendMessage("A magical force stops you from teleporting.");
				}
				else
				{
					c.customCommand("hang"); //made by Musicmad441
				}
				break;
			case 163:
				if(c.teleblock == true){ //Made by musicmad441
					c.sendMessage("A magical force stops you from teleporting.");
				}
				else
				{
					c.customCommand("barrows"); //made by Musicmad441
				}
				break;
			case 167:
				if(c.teleblock == true){ //Made by musicmad441
					c.sendMessage("A magical force stops you from teleporting.");
				}
				else
				{
					c.customCommand("shops"); //made by Musicmad441
				}
				break;
			case 172:
				if(c.teleblock == true){ //Made by musicmad441
					c.sendMessage("A magical force stops you from teleporting.");
				}
				else
				{
					c.customCommand("Multi"); //made by Musicmad441
				}
				break;
			case 166:
				// TWIST
				if (c.emotes == 0) {
					c.emotes = 1;
					c.pEmote = 921;
					c.updateRequired = true;
					c.appearanceUpdateRequired = true;
				} else {
					c.emotes = 0;
					c.pEmote = c.playerSE;
					c.updateRequired = true;
					c.appearanceUpdateRequired = true;
				}
				break;







			case 9125: //Accurate
			case 22228: //punch (unarmed)
			case 48010: //flick (whip)
			case 21200: //spike (pickaxe)
			case 1080: //bash (staff)
			case 6168: //chop (axe)
			case 6236: //accurate (long bow)
			case 17102: //accurate (darts)
			case 8234: //stab (dagger)
				c.FightType = 1;
				c.SkillID = 0;
				break;
			case 9126: //Defensive
			case 22229: //block (unarmed)
			case 21201: //block (pickaxe)
			case 1078: //focus - block (staff)
			case 6169: //block (axe)
			case 33019: //fend (hally)
			case 18078: //block (spear)
			case 8235: //block (dagger)
				c.FightType = 4;
				c.SkillID = 1;
				break;
			case 9127: // Controlled
			case 48009: //lash (whip)
			case 33018: //jab (hally)
			case 6234: //longrange (long bow)
			case 18077: //lunge (spear)
			case 18080: //swipe (spear)
			case 18079: //pound (spear)
			case 17100: //longrange (darts)
				c.FightType = 3;
				c.SkillID = 3;
				break;
			case 9128: //Aggressive
			case 22230: //kick (unarmed)
			case 21203: //impale (pickaxe)
			case 21202: //smash (pickaxe)
			case 1079: //pound (staff)
			case 6171: //hack (axe)
			case 6170: //smash (axe)
			case 33020: //swipe (hally)
			case 6235: //rapid (long bow)
			case 17101: //repid (darts)
			case 8237: //lunge (dagger)
			case 8236: //slash (dagger)
				c.FightType = 2;
				c.SkillID = 2;
				break;
			case 9154: // Log out
			{
				if (c.LogoutDelay >= 1)
				{
					c.sendMessage("You must wait 10 seconds after combat to log out!");
				}
				else if (c.LogoutDelay == 0)
				{
					c.logout();
					c.savefile = true;
				}
			}
			break;

			case 21011:
				c.takeAsNote = false;
				break;
			case 21010:
				c.takeAsNote = true;
				break;
			case 13092:
				if (c.tradeWith > 0) {
					if (PlayerHandler.players[c.tradeWith].tradeStatus == 2) {
						c.tradeStatus = 3;
						c.sendFrame126("Waiting for other player...", 3431);
					} else if (PlayerHandler.players[c.tradeWith].tradeStatus == 3) {
						c.tradeStatus = 3;
						//TradeGoConfirm();
					}
				}
				break;
			case 13218:
				if (c.tradeWith > 0) {
					if (PlayerHandler.players[c.tradeWith].tradeStatus == 3) {
						c.tradeStatus = 4;
						c.sendFrame126("Waiting for other player...", 3535);
					} else if (PlayerHandler.players[c.tradeWith].tradeStatus == 4) {
						c.tradeStatus = 4;
						//ConfirmTrade();
					}
				}
				break;

			case 1097:
				c.setSidebarInterface(0, 1829);
				break;
			case 7212:
				c.setSidebarInterface(0, 328);
				break;







			case 4135: // bars to ores (uses bones to bananas spell)
			{
				c.bars2ores();
			}
			break;
			default:
				c.parseIncomingPackets2();
				//System.out.println("Player stands in: X="+absX+" Y="+absY);
				c.println_debug("Case 185: Action Button: "+c.actionButtonId);
				break;
}
}
}
