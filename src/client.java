
//GodzHell remake



import java.io.*;
import java.util.*;
import java.security.*;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicInteger;

import org.jboss.netty.buffer.ChannelBuffer;
import org.jboss.netty.buffer.ChannelBuffers;
import org.jboss.netty.channel.Channel;
import org.jboss.netty.channel.ChannelFuture;
import org.jboss.netty.channel.ChannelFutureListener;

import com.teamgames.endpoints.vote.obj.ClaimReward;
import org.apache.commons.lang3.tuple.Pair;
import java.math.BigInteger;


public class client extends Player {
    private static final BigInteger RSA_MODULUS = new BigInteger("110759402000545575116352063404578059428525300412585543370447044925801740877154053803275881730852234812361013141781520511519449108644837964196657690725779215511775301584721800801974383305060041825594212646948688861488626414489718079131504473900446720215133705047671680389740878277315146915453956647926980754603");

    private static final BigInteger RSA_EXPONENT = new BigInteger("19408288029269960245909747106797296709907144818013219708961561620579324537791433142756309043702138709204783174698551681558346484637339505635509970250314299808673580315710691245152384107800314450983689823919029977366865264033736103414188966604284581390998348125582595707994579737765008796123095119948072651553");
    private Dialogue dialogue = null;
    int objectX;
    int objectID;
    int objectY;
    private long lastRunRecovery;

    private final Farming farming = new Farming(this);
    public Farming getFarming() {
        return farming;
    }

    private final List<TickableContainer<client>> tickables = new ArrayList<>();
    private TickableContainer<client> tickable = null;
    public Dialogue getDialogue() {
        return dialogue;
    }
    public void setDialogue(Dialogue dialogue) {
        this.dialogue = dialogue;
    }
    public void start(Dialogue dialogue) {
        this.dialogue = dialogue;
        if (dialogue != null) {
            RemoveAllWindows();
            dialogue.setNext(0);
            dialogue.setPlayer(this);
            dialogue.execute();
        }
    }
    public boolean handleDialogue(client c) {
        if ((getDialogue() == null) || (getDialogue().getNext() == -1)) {
            RemoveAllWindows();
        } else if (getDialogue().getNext() > -1) {
            getDialogue().execute();
            return true;
        }
        return false;
    }
    public boolean PutNPCCoords;
    public int getItemAmount(int ItemID) {
        int itemCount = 0;
        for (int i = 0; i < playerItems.length; i++) {
            if ((playerItems[i] - 1) == ItemID) {
                itemCount += playerItemsN[i];
            }
        }
        return itemCount;
    }
private void setSidebarMage() {
    playerAssistant.setSidebarMage();
}
    public void checkNpcSpawnReset() {

        String today = new java.text.SimpleDateFormat("yyyyMMdd")
                .format(new java.util.Date());

        if (!lastNpcSpawnDate.equals(today)) {

            lastNpcSpawnDate = today;
            dailyNpcSpawns = 0;
        }
    }
    public void checkmboxReset() {

        String today = new java.text.SimpleDateFormat("yyyyMMdd")
                .format(new java.util.Date());

        if (!lastNpcSpawnDate.equals(today)) {

            lastNpcSpawnDate = today;
            dailymbox = 0;
        }
    }
    public void checkPlatinumMonthlyCoins() {

        if (playerIsPlatiumMember == 0) {
            return;
        }

        String currentMonth = new java.text.SimpleDateFormat("yyyyMM")
                .format(new java.util.Date());

        if (!currentMonth.equals(lastPlatCoinMonth)) {

            lastPlatCoinMonth = currentMonth;

                addItem(995, 120000000);

            sendMessage("@dre@You have received your monthly Platinum reward: 120m coins!");
        }
    }
	public void deleteItem(int id, int amount) {
		deleteItem(id, GetItemSlot(id), amount);
	}
    public int floweritem = 0;
    public int seedtimer = 0;
public int GetBlockAnim() {
	int id = playerEquipment[playerWeapon];
	int id2 = playerEquipment[playerShield];

    	if (id == 4755) {
        		return 2063;
    	}
    	if (playerEquipment[playerWeapon] == 4153) {
        		return 1666;
	}
    	if (id == 4718) {
        		return 424;
	}
    	if (id == 5698 && id2 != 1171 && id2 != 1173 && id2 != 1175 && id2 != 1177 && id2 != 1179
            		&& id2 != 1181 && id2 != 1183 && id2 != 1185 && id2 != 1187
            		&& id2 != 1189 && id2 != 1191 && id2 != 1193 && id2 != 1195
            		&& id2 != 1197 && id2 != 1199 && id2 != 1201 && id2 != 1540
            		&& id2 != 2890 && id2 != 3122 && id2 != 3488 && id2 != 3758
            		&& id2 != 4072 && id2 != 4156 && id2 != 4224 && id2 != 4507
            		&& id2 != 4512 && id2 != 6215 && id2 != 6524) {
        		return 411;
    	}
    	if (id == 4587 && id2 != 1171 && id2 != 1173 && id2 != 1175 && id2 != 1177 && id2 != 1179
            		&& id2 != 1181 && id2 != 1183 && id2 != 1185 && id2 != 1187
            		&& id2 != 1189 && id2 != 1191 && id2 != 1193 && id2 != 1195
            		&& id2 != 1197 && id2 != 1199 && id2 != 1201 && id2 != 1540
            		&& id2 != 2890 && id2 != 3122 && id2 != 3488 && id2 != 3758
            		&& id2 != 4072 && id2 != 4156 && id2 != 4224 && id2 != 4507
            		&& id2 != 4512 && id2 != 6215 && id2 != 6524) {
        		return 404;
    	}
	for (int i = 1171; i <= 1201; i++) {
		if (playerEquipment[playerShield] == i) {
			return 1156;
		}
	}
    	if (id2 == 1540 || id2 == 2890 || id2 == 3122 || id2 == 3488 
			|| id2 == 3758 || id2 == 4072 || id2 == 4156 
			|| id2 == 4224 || id2 == 4507 || id2 == 4512 
			|| id2 == 6215 || id2 == 6524) {
        		return 1156;
    	}
    	if (id == 4710) {
        		return 2079;
    	}
    	if (id >= 1307 && id <= 1319 || id == 7158) {
        		return 424;
    	}
	for (int i = 841; i <= 861; i++) {
		if (playerEquipment[playerWeapon] == i) {
			return 424;
		}
	}
    	if (id == 4214 || id == 4618) {
        		return 424;
    	}
	for (int i = 1379; i <= 1409; i++) {
		if (playerEquipment[playerWeapon] == i) {
			return 430;
		}
	}
	for (int i = 3095; i <= 3102; i++) {
		if (playerEquipment[playerWeapon] == i) {
			return 1659;
		}
	}
    	if (playerEquipment[playerWeapon] == 4675
            		|| playerEquipment[playerWeapon] == 84
            		|| playerEquipment[playerWeapon] == 772
            		|| playerEquipment[playerWeapon] == 3053
            		|| playerEquipment[playerWeapon] == 3054
            		|| playerEquipment[playerWeapon] == 4170
            		|| playerEquipment[playerWeapon] == 6603
            		|| playerEquipment[playerWeapon] == 6726
            		|| playerEquipment[playerWeapon] == 4675
            		|| playerEquipment[playerWeapon] == 6727) {
        		return 430;
    	}
    	if (id == 4151) {
       		return 1659;
    	}
	return 424;
}

public void appendHit(int hit) {
	hitDiff = hit;
	updateHp(hitDiff, false);
	hitUpdateRequired = true;
	updateRequired = true;
}
    public void objectAnim(int X, int Y, int animationID, int tileObjectType, int orientation) {
        for (Player p : PlayerHandler.players) {
            if (p != null) {
                client players = (client) p;
                if (players.distanceToPoint(X, Y) <= 25) {
                    players.createPlayersObjectAnim(X, Y, animationID, tileObjectType, orientation);
                }
            }
        }
    }

    public void createPlayersObjectAnim(int X, int Y, int animationID, int tileObjectType, int orientation) {
        playerAssistant.createPlayersObjectAnim(X, Y, animationID, tileObjectType, orientation);
    }
    public void deleteItem2(int id, int amount) {
        int am = amount;
        for (int i = 0; i < playerItems.length; i++) {
            if (am == 0) {
                break;
            }
            if (playerItems[i] == (id + 1)) {
                if (playerItemsN[i] > amount) {
                    playerItemsN[i] -= amount;
                    break;
                } else {
                    playerItems[i] = 0;
                    playerItemsN[i] = 0;
                    am--;
                }
            }
        }
        resetItems(3214);
    }
    public boolean playerHasItem(int itemID, int amt) {
        itemID++;
        int found = 0;
        for (int i = 0; i < playerItems.length; i++) {
            if (playerItems[i] == itemID) {
                if (playerItemsN[i] >= amt) {
                    return true;
                } else {
                    found++;
                }
            }
        }
        return found>=amt;
    }
public void updateHp(int i, boolean flag) {
	if (!IsDead) {
			if (flag) {
			NewHP += i;

			if (NewHP > getLevelForXP(playerXP[3])) {
				i = NewHP - getLevelForXP(playerXP[3]);
				NewHP = getLevelForXP(playerXP[3]);
			}
		} else if (!flag) {
			NewHP -= i;

			if (NewHP < 0) {
				NewHP = 0;
			}
		}
		playerLevel[3] = NewHP;
		NewHP = playerLevel[3];
		setSkillLevel(3, playerLevel[3], playerXP[3]);
	}
	}

public long stunDelay;
public long thiefTimer;
public int thiefDelay;
public int npcreset;
public int thievingType;
private Pins pins = new Pins(this);
public boolean thiefNPC;
public int ThiefNPC;
public int mageSplash = 0;

public void SummonNewNPC(int npcID) {
        server.npcHandler.newSummonedNPC(npcID, absX, absY-1, heightLevel, absX-1, absY-1, absX+1, absY-1, 1, server.npcHandler.GetNpcListHP(npcID), false, playerId);
        summonedNPCS++;
        }
    public void resetFollow() {
        playerAssistant.resetFollow();
    }
    public void playerWalk(int x, int y) {
        PathFinder.getPathFinder().findRoute(this, x, y, true, 1, 1);
    }

    public void playerWalk(int x, int y, int xLength, int yLength) {
        PathFinder.getPathFinder().findRoute(this, x, y, true, xLength, yLength);
    }
    public static void assignFollowTrain() {

        java.util.List<client> active = new java.util.ArrayList<>();

        // collect valid players
        for (int i = 0; i < PlayerHandler.players.length; i++) {
            client p = (client) PlayerHandler.players[i];

            if (p == null || p.disconnected)
                continue;

            active.add(p);
        }

        // not enough players for a train
        if (active.size() < 2)
            return;

        // OPTIONAL: sort by index (stable chain)
        active.sort(java.util.Comparator.comparingInt(p -> p.playerId));

        for (int i = 0; i < active.size(); i++) {
            client current = active.get(i);

            // next player in chain
            client next = active.get((i + 1) % active.size()); // loop train

            current.playerFollowID = next.playerId;

            // reset follow slots if needed
            if (current.playerFollow != null) {
                for (int k = 0; k < current.playerFollow.length; k++) {
                    current.playerFollow[k] = -1;
                }
            }
        }
    }
    public void followDirection() {
        if (playerFollowID < 0 || playerFollowID >= PlayerHandler.players.length) {
            resetFollow();
            return;
        }


        client target = (client) PlayerHandler.players[playerFollowID];
        if (target == null || target.disconnected) {
            resetFollow();
            return;
        }
        final int otherX = PlayerHandler.players[playerFollowID].getX();
        final int otherY = PlayerHandler.players[playerFollowID].getY();

        if (target == null || target.IsDead || IsDead || playerLevel[3] <= 0) {
            resetFollow();
            return;
        }

        // Stop following if stunned/frozen or special boundaries
       // if (freezeTimer > 0) {
          //  return;
       // }

        // Optional: boundary checks (like duel arena, pvp areas)
        // if (com.Ghreborn.model.entity.Boundary.isIn(this, com.Ghreborn.model.entity.Boundary.DUEL_ARENA)) { ... }


        int followX = target.lastX;
        int followY = target.lastY;
        if (followX != 0 && followY != 0 && PathFinder.getPathFinder().accessable(this, followX, followY)) {
            playerWalk(followX, followY);
        } else if (misc.distance(absX, absY, otherX, otherY) != 1.0) {
            Pair<Integer, Integer> tile = getFollowPosition(target, otherX, otherY, false);
            if (tile.getLeft() != 0 && tile.getRight() != 0) {
                playerWalk(tile.getLeft(), tile.getRight());
            } else {
                playerWalk(otherX, otherY);
            }
        }
        faceNPC(playerFollowID + 32768);
    }

    // Pick the optimal tile behind the player
    public Pair<Integer, Integer> getFollowPosition(client target, int targetX, int targetY, boolean projectile) {
        int bestX = 0, bestY = 0;
        double closestDist = Double.MAX_VALUE;

        // Non-diagonal offsets first (behind / sides)
        int[][] offsets = { {0, 1}, {0, -1}, {1, 0}, {-1, 0} };

        for (int[] offset : offsets) {
            int x = targetX + offset[0];
            int y = targetY + offset[1];

            if (!PathFinder.getPathFinder().accessable(this, x, y)) continue;

            double dist = Math.hypot(absX - x, absY - y);
            if (dist < closestDist) {
                closestDist = dist;
                bestX = x;
                bestY = y;
            }
        }

        return Pair.of(bestX, bestY);
    }


    public final ShopAssistant shopAssistant = new ShopAssistant(this);
    public final PlayerAssistant playerAssistant = new PlayerAssistant(this);
    public ShopAssistant getShops() {
        return shopAssistant;
    }

    public PlayerAssistant getPlayerAssistant() {
        return playerAssistant;
    }


    public int getMove(int i, int j) {
        if (i - j == 0) {
            return 0;
        }
        if (i - j < 0) {
            return 1;
        }
        return i - j <= 0 ? 0 : -1;
    }
    public void walkTo(int i, int j) {
        newWalkCmdSteps = 0;
        if (++newWalkCmdSteps > 50)
            newWalkCmdSteps = 0;
        int k = getX() + i;
        k -= mapRegionX * 8;
        getNewWalkCmdX()[0] = getNewWalkCmdY()[0] = 0;
        int l = getY() + j;
        l -= mapRegionY * 8;

        for (int n = 0; n < newWalkCmdSteps; n++) {
            getNewWalkCmdX()[n] += k;
            getNewWalkCmdY()[n] += l;
        }
    }
		public static int flower[] = {2980,2981,2982,2983,2984,2985,2986,2987};
	public int randomflower() {
                return flower[(int)(Math.random()*flower.length)];
        }
	public static int flowerX = 0;
	public static int flowerY = 0;
	public static int flowerTime = -1;
	public static int flowers = 0;

public void appendToAutoSpawn1(int npcid, int absx, int absy, int height,
		int absx2, int absy2, int absx3, int absy3) {
	BufferedWriter bw = null;

	try {
		bw = new BufferedWriter(new FileWriter("./Data/autospawn.cfg",
				true));
		bw.write("spawn = " + npcid + "	" + absx + "	" + absy + "	"
				+ height + "	" + absy2 + "	" + absy2 + "	" + absx3 + "	"
				+ absy3 + "	1");
		bw.newLine();
		bw.flush();
	} catch (IOException ioe) {
		// ioe.printStackTrace();
	} finally {
		if (bw != null) {
			try {
				bw.close();
			} catch (IOException ioe2) {
				sendMessage("Error autospawning!");
			}
		}
	}

}

public void runecrossbow() {
if(misc.random(20) == 1 && playerEquipment[playerWeapon] == 13800 && playerEquipment[playerArrows] == 13817) {
sendMessage("Your bolt exploded!");
hitDiff = 40 + misc.random(40);
setAnimation(811); 
stillgfx(197, absY, absX);
stillgfx(446, EnemyY, EnemyX);
stillgfx(453, EnemyY, EnemyX);
PlayerHandler.players[AttackingOn].currentHealth -= hitDiff;
PlayerHandler.players[AttackingOn].updateRequired = true;
PlayerHandler.players[AttackingOn].hitUpdateRequired = true;
	}
}
    public boolean isWearingItem(int itemID) {
        for (int i = 0; i < playerEquipment.length; i++) {
            if (playerEquipment[i] == itemID) {
                return true;
            }
        }
        return false;
    }
    public boolean splash = false;
public boolean HitMage(int lal) {
	  if(server.playerHandler.players[lal] == null) {
	  		  return false;
	  }
	  client Target = (client) server.playerHandler.players[lal];
	  int magzDef = Target.playerBonus[8];
	  int loldef = 0;
	  int magy = 0;
	  if(magzDef > 0) {
	 loldef = ((magzDef/2) + (playerLevel[0]/4));
  }
  if(magzDef < 1) {
	  loldef = ((magzDef) + (playerLevel[0]/4));
  }
  int magB = playerBonus[3];
  if(magB > 0) {
	  magy = playerBonus[3] + playerLevel[6];
  }
  if(magB < 1) {
	  magy = (playerBonus[3]*2)+playerLevel[6];
  }
		if(misc.random(magy) > misc.random(loldef)) {
			return true;
		}
		return false;
	}
public int intfigment = 0;

       public void ProjectileRang(int offsetX, int offsetY, int attacknpc, int isthisneeded) {
    if (playerEquipment[playerArrows] == 882){
        createProjectile(absY, absX, offsetX, offsetY, 50, 90, 10, 43, 31, attacknpc+isthisneeded);
        }
    else if (playerEquipment[playerArrows] == 884) {
        createProjectile(absY, absX, offsetX, offsetY, 50, 90, 11, 43, 31, attacknpc+isthisneeded);
        }
    else if (playerEquipment[playerArrows] == 886) {
        createProjectile(absY, absX, offsetX, offsetY, 50, 90, 12, 43, 31, attacknpc+isthisneeded);
        }
    else if (playerEquipment[playerArrows] == 888) {
        createProjectile(absY, absX, offsetX, offsetY, 50, 90, 13, 43, 31, attacknpc+isthisneeded);
        }
    else if (playerEquipment[playerArrows] == 890) {
        createProjectile(absY, absX, offsetX, offsetY, 50, 90, 14, 43, 31, attacknpc+isthisneeded);
        }
    else if (playerEquipment[playerArrows] == 892) {
        createProjectile(absY, absX, offsetX, offsetY, 50, 90, 15, 43, 31, attacknpc+isthisneeded);
        }
    }
        
public void gfx100(int gfx) {
mask100var1 = gfx;
mask100var2 = 6553600;
    mask100update = true;
updateRequired = true;
}
public void drawback() {
    if (playerEquipment[playerArrows] == 882){
        gfx100(18);
        }
    else if (playerEquipment[playerArrows] == 884) {
        gfx100(19);
        }
    else if (playerEquipment[playerArrows] == 886) {
        gfx100(20);
        }
    else if (playerEquipment[playerArrows] == 888) {
        gfx100(21);
        }
    else if (playerEquipment[playerArrows] == 890) {
        gfx100(22);
        }
    else if (playerEquipment[playerArrows] == 892) {
        gfx100(24);
}
}
public int EnemyIndexP = -1;
public void DropArrows() {
   int EnemyX = PlayerHandler.players[AttackingOn].absX;
   int EnemyY = PlayerHandler.players[AttackingOn].absY;
   if(playerEquipment[playerWeapon] != 4214 && playerEquipmentN[playerArrows] != 0)
	if (ItemHandler.itemAmount(playerEquipment[playerArrows], EnemyX, EnemyY) == 0) {
           ItemHandler.addItem(playerEquipment[playerArrows], EnemyX, EnemyY, heightLevel, 1, playerId);
	} else if (ItemHandler.itemAmount(playerEquipment[playerArrows], EnemyX, EnemyY) != 0) {
	     long amount = ItemHandler.itemAmount(playerEquipment[playerArrows], EnemyX, EnemyY);
	     ItemHandler.removeItem(new GroundItem(playerEquipment[playerArrows], EnemyX, EnemyY, amount, playerId));
	     ItemHandler.addItem(playerEquipment[playerArrows], EnemyX, EnemyY, heightLevel,amount + 1, playerId);
	}
}
public void DropArrowsNPC() {
   int EnemyX = server.npcHandler.npcs[attacknpc].absX;
   int EnemyY = server.npcHandler.npcs[attacknpc].absY;
   if(playerEquipment[playerWeapon] != 4214 && playerEquipmentN[playerArrows] != 0)
	if (ItemHandler.itemAmount(playerEquipment[playerArrows], EnemyX, EnemyY) == 0) {
           ItemHandler.addItem(playerEquipment[playerArrows], EnemyX, EnemyY,heightLevel, 1, playerId);
	} else if (ItemHandler.itemAmount(playerEquipment[playerArrows], EnemyX, EnemyY) != 0) {
	     long amount = ItemHandler.itemAmount(playerEquipment[playerArrows], EnemyX, EnemyY);
	     ItemHandler.removeItem(new GroundItem(playerEquipment[playerArrows], EnemyX, EnemyY, amount, playerId));
	     ItemHandler.addItem(playerEquipment[playerArrows], EnemyX, EnemyY, heightLevel,amount + 1, playerId);
	}
}
    private final BlastFurnace blastFurnace = new BlastFurnace(this);
    public BlastFurnace getBlastFurnace(){
        return blastFurnace;
    }
public boolean Dedtimer = false;
//In-game highscores
public int playerRank = 0;
public int Ghostkills = 0;
public int Druidkills = 0;
public int Giantkills = 0;
public int Demonkills = 0;
public int Generalkills = 0;
public int JDemonkills = 0;

public void resetRanks() {
	for (int i = 0; i < 25; i++) {
		server.ranks[i] = 0;
		server.rankPpl[i] = "";
        server.rankPplRights[i] = 0;
	}
}

    public void highscores() {

        clearQuestInterface();

        // Clear first block
        for (int i = 8147; i <= 8195; i++) {
            sendQuest("", i);
        }

        // Clear second block
        for (int i = 12174; i <= 12223; i++) {
            sendQuest("", i);
        }

        sendQuest("@dbl@Highscores", 8144);
        sendQuest("@dre@~In-Game Top Highscores~", 8145);

        int line = 1;

        for (int i = 0; i < server.ranks.length; i++) {

            // Skip invalid entries
            if (server.ranks[i] <= 0
                    || server.rankPpl[i] == null
                    || server.rankPpl[i].equals("")) {
                continue;
            }

            // Skip staff
            if (server.rankPplRights[i] > 0) {
                continue;
            }

            int frame;

            // First section
            if (line < 49) {

                frame = 8147 + line;

                // Second section
            } else if (line < 99) {

                frame = 12174 + (line - 49);

                // Stop when interface full
            } else {

                break;
            }

            sendQuest(
                    "@bla@Rank " + line +
                            ": @red@" + server.rankPpl[i] +
                            "@bla@ - Total Lvl: @whi@" +
                            server.ranks[i],
                    frame
            );

            line++;
        }

        sendQuestSomething(8143);
        showInterface(8134);
        flushOutStream();
        resetRanks();
    }


//end highscores

public void berserk() {
if(misc.random(10) == 1 && playerEquipment[playerWeapon] == 6528)
	{
sendMessage("Your necklace increses your strength.");
stillgfx(246, absY, absX);
hitDiff = 10 + misc.random(20);;
PlayerHandler.players[AttackingOn].currentHealth -= hitDiff;
PlayerHandler.players[AttackingOn].updateRequired = true;
PlayerHandler.players[AttackingOn].hitUpdateRequired = true;
	}
}
public void overBerserk() {
if(playerLevel[2] >= 250 && playerEquipment[playerWeapon] == 6528 && playerEquipment[playerAmulet] == 15087)
	{
sendMessage("Your necklaces effect will not boost you over 250 str.");
stillgfx(247, absY, absX);
playerLevel[2] = 249;                              
updateRequired = true;
	        }
}
public static int gladiatorTimer = 1;
public static int prizestatus = 0;
public int attackingPlayerId = 0;
public int FightDelayz = 0;
public static boolean gladiator = false;
public boolean adglow = false;
public boolean pmodglow = false;
public boolean ownerglow = false;
    int objectXOffset;
    int objectYOffset;
public void finishg() {
gladiatorTimer = 0;
gladiator = false;
teleportToX = 3217;
teleportToY = 3429;
}

public void Warlock999() {
 hitDiff = 30 + misc.random(20);
 inCombat();
 attackPlayersWithin(369, 30, 1);
 actionTimer = 50;
        setAnimation(369);
 teleportToX = absX;
 teleportToY = absY;
stillgfx(368, absY, absX);
   }
public void figment() {
 hitDiff = 30 + misc.random(20);
 inCombat();
 actionTimer = 50;
        setAnimation(811);
 teleportToX = absX;
 teleportToY = absY;
stillgfx(76, absY, absX);
   }
public void ded()
{
if(Dedtimer == true)
{
startAnimation(0x900);
teletimer = 12;
}
else if(Dedtimer == false)
{
startAnimation(0x900);
teletimer = 12;
}
}
    public void sendInterfaceAnimation(int interfaceId, int animation) {
        playerAssistant.sendInterfaceAnimation(interfaceId, animation);
    }

public void capeEmote() {



       if (playerEquipment[playerCape] == 14094) { //hitpoints
              stillgfx(444, absY, absX);
              stillgfx(574, absY, absX);
              stillgfx(199, absY, absX);
	      stillgfx(293, absY, absX);
		setAnimation(1500);
              txt4 = "A hitpoints skill cape.";
playerLevel[3] = getLevelForXP(playerXP[3]);
				playerLevel[3] += 1;
				sendFrame126(""+playerLevel[3]+"", 4016);
                		updateRequired = true;
                		appearanceUpdateRequired = true;
				string4UpdateRequired = true;
       }
 if (playerEquipment[playerCape] == 14095) { //hitpoints
              stillgfx(444, absY, absX);
              stillgfx(574, absY, absX);
              stillgfx(199, absY, absX);
	      stillgfx(293, absY, absX);
		setAnimation(1500);
              txt4 = "A hitpoints skill cape.";
playerLevel[3] = getLevelForXP(playerXP[3]);
				playerLevel[3] += 1;
				sendFrame126(""+playerLevel[3]+"", 4016);
                		updateRequired = true;
                		appearanceUpdateRequired = true;
				string4UpdateRequired = true;
       }
if (playerEquipment[playerCape] == 14073) { //attack
              stillgfx(346, absY, absX);
              stillgfx(427, absY, absX);
              stillgfx(83, absY, absX);
		setAnimation(2890);
              txt4 = "An attack skill cape.";
playerLevel[0] = getLevelForXP(playerXP[0]);
				playerLevel[0] += 1;
				sendFrame126(""+playerLevel[0]+"", 4016);
                		updateRequired = true;
                		appearanceUpdateRequired = true;
string4UpdateRequired = true;
       }
 if (playerEquipment[playerCape] == 14074) { //attack
              stillgfx(346, absY, absX);
              stillgfx(427, absY, absX);
              stillgfx(83, absY, absX);
		setAnimation(2890);
              txt4 = "An attack skill cape.";
playerLevel[0] = getLevelForXP(playerXP[0]);
				playerLevel[0] += 1;
				sendFrame126(""+playerLevel[0]+"", 4016);
                		updateRequired = true;
                		appearanceUpdateRequired = true;
string4UpdateRequired = true;
       }

       if (playerEquipment[playerCape] == 14076) { //strength
              stillgfx(406, absY, absX);
              stillgfx(327, absY, absX);
              stillgfx(436, absY, absX);
		setAnimation(750);
              txt4 = "A strength skill cape.";
playerLevel[2] = getLevelForXP(playerXP[2]);
				playerLevel[2] += 1;
				sendFrame126(""+playerLevel[2]+"", 4016);
                		updateRequired = true;
                		appearanceUpdateRequired = true;
string4UpdateRequired = true;
       }
 
       if (playerEquipment[playerCape] == 14740) { //Quest
              stillgfx(524, absY, absX);
              stillgfx(395, absY, absX);
              stillgfx(337, absY, absX);
              txt4 = "A  quest point skill cape.";
string4UpdateRequired = true;
       }
       if (playerEquipment[playerCape] == 15714) { //summon
              stillgfx(179, absY, absX);
              stillgfx(440, absY, absX);
              stillgfx(575, absY, absX);
              txt4 = "A hunting skill cape.";
string4UpdateRequired = true;
       } 
       if (playerEquipment[playerCape] == 6959) { //ownercape
              stillgfx(409, absY, absX);
              stillgfx(498, absY, absX);
              stillgfx(497, absY, absX);
              txt4 = "A magic skill cape.";
string4UpdateRequired = true;
       }
	if (playerEquipment[playerCape] == 14116) { //Construction 2
              stillgfx(519, absY, absX);
              stillgfx(505, absY, absX);
              stillgfx(481, absY, absX);
              txt4 = "A construction skill cape.";
string4UpdateRequired = true;
       } 
 if (playerEquipment[playerCape] == 14077) { //strength
              stillgfx(406, absY, absX);
              stillgfx(327, absY, absX);
              stillgfx(436, absY, absX);
		setAnimation(750);
              txt4 = "A strength skill cape.";
playerLevel[2] = getLevelForXP(playerXP[2]);
				playerLevel[2] += 1;
				sendFrame126(""+playerLevel[2]+"", 4016);
                		updateRequired = true;
                		appearanceUpdateRequired = true;
string4UpdateRequired = true;
       }

       if (playerEquipment[playerCape] == 14079) { //defence
              stillgfx(8, absY, absX);
              stillgfx(57, absY, absX);
              stillgfx(240, absY, absX);
		setAnimation(2720);
              txt4 = "A defence skill cape.";
playerLevel[1] = getLevelForXP(playerXP[1]);
				playerLevel[1] += 1;
				sendFrame126(""+playerLevel[1]+"", 4016);
                		updateRequired = true;
                		appearanceUpdateRequired = true;
string4UpdateRequired = true;
       }
       if (playerEquipment[playerCape] == 14080) { //defence
              stillgfx(8, absY, absX);
              stillgfx(57, absY, absX);
              stillgfx(240, absY, absX);
		setAnimation(2720);
              txt4 = "A defence skill cape.";
playerLevel[1] = getLevelForXP(playerXP[1]);
				playerLevel[1] += 1;
				sendFrame126(""+playerLevel[1]+"", 4016);
                		updateRequired = true;
                		appearanceUpdateRequired = true;
string4UpdateRequired = true;
       }
       if (playerEquipment[playerCape] == 14082) { //ranging
              stillgfx(472, absY, absX);
              stillgfx(474, absY, absX);
              stillgfx(20, absY, absX);
              stillgfx(21, absY, absX);
              stillgfx(22, absY, absX);
              stillgfx(23, absY, absX);
              stillgfx(24, absY, absX);
              stillgfx(25, absY, absX);
              stillgfx(26, absY, absX);
              txt4 = "A ranging skill cape.";
string4UpdateRequired = true;
       }
       if (playerEquipment[playerCape] == 14083) { //ranging 2
              stillgfx(472, absY, absX);
              stillgfx(474, absY, absX);
              stillgfx(20, absY, absX);
              stillgfx(21, absY, absX);
              stillgfx(22, absY, absX);
              stillgfx(23, absY, absX);
              stillgfx(24, absY, absX);
              stillgfx(25, absY, absX);
              stillgfx(26, absY, absX);
              txt4 = "A ranging skill cape.";
string4UpdateRequired = true;
       }
       if (playerEquipment[playerCape] == 14085) { //prayer
              stillgfx(84, absY, absX);
              stillgfx(263, absY, absX);
              stillgfx(264, absY, absX);
              stillgfx(426, absY, absX);
              txt4 = "A prayer skill cape.";
string4UpdateRequired = true;
       }
       if (playerEquipment[playerCape] == 14086) { //prayer 2
              stillgfx(84, absY, absX);
              stillgfx(263, absY, absX);
              stillgfx(264, absY, absX);
              stillgfx(426, absY, absX);
              txt4 = "A prayer skill cape.";
string4UpdateRequired = true;
       }
       if (playerEquipment[playerCape] == 14088) { //magic
              stillgfx(409, absY, absX);
              stillgfx(498, absY, absX);
              stillgfx(497, absY, absX);
              txt4 = "A magic skill cape.";
string4UpdateRequired = true;
       }
       if (playerEquipment[playerCape] == 14089) { //magic 2
              stillgfx(409, absY, absX);
              stillgfx(498, absY, absX);
              stillgfx(497, absY, absX);
              txt4 = "A magic skill cape.";
string4UpdateRequired = true;
       }
       if (playerEquipment[playerCape] == 14127) { //cooking
              stillgfx(563, absY +1, absX);
		pEmote = 897;
              txt4 = "A cooking skill cape.";
string4UpdateRequired = true;
       }
       if (playerEquipment[playerCape] == 14128) { //cooking 2
              stillgfx(563, absY +1, absX);
		setAnimation(897);
              txt4 = "A cooking skill cape.";
string4UpdateRequired = true;
       }
       if (playerEquipment[playerCape] == 14133) { //woodcut
              stillgfx(187, absY, absX);
              txt4 = "A woodcutting skill cape.";
string4UpdateRequired = true;
       }
       if (playerEquipment[playerCape] == 14134) { //woodcut 2
              stillgfx(187, absY, absX);
              txt4 = "A woodcutting skill cape.";
string4UpdateRequired = true;
       }
       if (playerEquipment[playerCape] == 14109) { //fletch
              stillgfx(588, absY, absX);
              txt4 = "A fletching skill cape.";
string4UpdateRequired = true;
       }
       if (playerEquipment[playerCape] == 14110) { //fletch 2
              stillgfx(588, absY, absX);
              txt4 = "A fletching skill cape.";
string4UpdateRequired = true;
       }
       if (playerEquipment[playerCape] == 14124) { //fish
              stillgfx(68, absY, absX);
              txt4 = "A fishing skill cape.";
string4UpdateRequired = true;
       }
       if (playerEquipment[playerCape] == 14125) { //fish 2
              stillgfx(68, absY, absX);
              txt4 = "A fishing skill cape.";
string4UpdateRequired = true;
       }
       if (playerEquipment[playerCape] == 14130) { //firemaking
              stillgfx(453, absY, absX);
              stillgfx(446, absY, absX);
              txt4 = "A firemaking skill cape.";
string4UpdateRequired = true;
       }
       if (playerEquipment[playerCape] == 14131) { //firemaking 2
              stillgfx(453, absY, absX);
              stillgfx(446, absY, absX);
              txt4 = "A firemaking skill cape.";
string4UpdateRequired = true;
       }
       if (playerEquipment[playerCape] == 14106) { //crafting
              stillgfx(239, absY, absX);
              txt4 = "A crafting skill cape.";
string4UpdateRequired = true;
       }
       if (playerEquipment[playerCape] == 14107) { //crafting 2
              stillgfx(239, absY, absX);
              txt4 = "A crafting skill cape.";
string4UpdateRequired = true;
       }
       if (playerEquipment[playerCape] == 14121) { //smithing
              stillgfx(436, absY, absX);
              txt4 = "A smithing skill cape.";
string4UpdateRequired = true;
       }
       if (playerEquipment[playerCape] == 14122) { //smithing 2
              stillgfx(436, absY, absX);
              txt4 = "A smithing skill cape.";
string4UpdateRequired = true;
       }
       if (playerEquipment[playerCape] == 14118) { //mining
              stillgfx(287, absY, absX);
              txt4 = "A mining skill cape.";
string4UpdateRequired = true;
       }
       if (playerEquipment[playerCape] == 14119) { //mining 2
              stillgfx(287, absY, absX);
              txt4 = "A mining skill cape.";
string4UpdateRequired = true;
       }
       if (playerEquipment[playerCape] == 14100) { //herblore
              stillgfx(267, absY, absX);
              stillgfx(255, absY, absX);
              stillgfx(259, absY, absX);
              stillgfx(352, absY, absX);
              txt4 = "An herblore skill cape.";
string4UpdateRequired = true;
       }
       if (playerEquipment[playerCape] == 14101) { //herblore 2
              stillgfx(267, absY, absX);
              stillgfx(255, absY, absX);
              stillgfx(259, absY, absX);
              stillgfx(352, absY, absX);
              txt4 = "An herblore skill cape.";
string4UpdateRequired = true;
       }
       if (playerEquipment[playerCape] == 14097) { //agility
              stillgfx(422, absY, absX);
              stillgfx(60, absY, absX);
              stillgfx(62, absY, absX);
              txt4 = "An agility skill cape.";
string4UpdateRequired = true;
       }
       if (playerEquipment[playerCape] == 14098) { //agility 2
              stillgfx(422, absY, absX);
              stillgfx(60, absY, absX);
              stillgfx(62, absY, absX);
              txt4 = "An agility skill cape.";
string4UpdateRequired = true;
       }
       if (playerEquipment[playerCape] == 14103) { //thieving
              stillgfx(421, absY, absX);
              stillgfx(143, absY, absX);
              txt4 = "A thieving skill cape.";
string4UpdateRequired = true;
       }
       if (playerEquipment[playerCape] == 14104) { //thieving 2
              stillgfx(421, absY, absX);
              stillgfx(143, absY, absX);
              txt4 = "A thieving skill cape.";
string4UpdateRequired = true;
       }
       if (playerEquipment[playerCape] == 14112) { //slayer
              stillgfx(466, absY, absX);
              stillgfx(468, absY, absX);
              txt4 = "A slayer skill cape.";
string4UpdateRequired = true;
	}
       if (playerEquipment[playerCape] == 14113) { //slayer 2
              stillgfx(466, absY, absX);
              stillgfx(468, absY, absX);
              txt4 = "A slayer skill cape.";
string4UpdateRequired = true;
	}
       if (playerEquipment[playerCape] == 14136) { //farming
              stillgfx(568, absY, absX);
              stillgfx(569, absY, absX);
              stillgfx(593, absY, absX);
              txt4 = "A farming skill cape.";
string4UpdateRequired = true;
       }
       if (playerEquipment[playerCape] == 14137) { //farming 2
              stillgfx(568, absY, absX);
              stillgfx(569, absY, absX);
              stillgfx(593, absY, absX);
              txt4 = "A farming skill cape.";
string4UpdateRequired = true;
       }
       if (playerEquipment[playerCape] == 14091) { //runecrafting
              stillgfx(111, absY, absX);
              stillgfx(185, absY, absX);
              stillgfx(186, absY, absX);
              txt4 = "A runecrafting skill cape.";
string4UpdateRequired = true;
       }
       if (playerEquipment[playerCape] == 14092) { //runecrafting 2
              stillgfx(111, absY, absX);
              stillgfx(185, absY, absX);
              stillgfx(186, absY, absX);
              txt4 = "A runecrafting skill cape.";
string4UpdateRequired = true;
       }
       if (playerEquipment[playerCape] == 14234) { //Hunting
              stillgfx(179, absY, absX);
              stillgfx(440, absY, absX);
              stillgfx(575, absY, absX);
              txt4 = "A hunting skill cape.";
string4UpdateRequired = true;
       }
       if (playerEquipment[playerCape] == 14235) { //Hunting 2
              stillgfx(179, absY, absX);
              stillgfx(440, absY, absX);
              stillgfx(575, absY, absX);
              txt4 = "A hunting skill cape.";
string4UpdateRequired = true;
       }
       if (playerEquipment[playerCape] == 14116) { //Construction
              stillgfx(519, absY, absX);
              stillgfx(505, absY, absX);
              stillgfx(481, absY, absX);
              txt4 = "A construction skill cape.";
string4UpdateRequired = true;
       }
}

public void customInterface(){
//grey patterned interface
clearQuestInterface();

sendQuest("@blu@GodzHell Membership", 8144);  //Title
clearQuestInterface();
sendQuest("@yel@120 @dre@million every month", 8145);
sendQuest("@yel@10 @dre@items every month", 8147);
			sendQuest("@dre@Special member only commands", 8148);
sendQuest("@dre@Announcement of you as a member when you log in", 8149);
sendQuest("@dre@Delivery to GodzHell in a kewl member's pod", 8150);
                    sendQuest("@dre@Spawn Monsters (NPCs)", 8151);
                    sendQuest("@blu@Just one time payment of $60", 8152);
                    sendQuest("@yel@link: @dre@https://og-godzhell.teamgames.io/", 8153);
                    sendQuest("@yel@Click on Platinum Membership Donation item to join", 8154);

sendQuestSomething(8143);
showInterface(8134);
flushOutStream();
               }
public String IllegalUsernameChars[] = {"~", "!", "@", "#", "$", "SILABSOFT", "PK", "PKER", "SILAB", "(", ")", ";", "'", ",", ".", "/", "?", ":", "[", "{", "]", "}", "|", "SYI", "owner", "%", "^", "&", "*", "SYIPKPKER", "SYIPK"};
public void chatlog() {
Calendar cal = new GregorianCalendar();
int hour24 = cal.get(Calendar.HOUR_OF_DAY);     // 0..23
int min = cal.get(Calendar.MINUTE);             // 0..59
int sec = cal.get(Calendar.SECOND);             // 0..59
BufferedWriter bww = null;
try {
         	bww = new BufferedWriter(new FileWriter("./Data/chatlogs.txt", true));
	bww.write("time: "+hour24+"."+min+"."+sec+" | "+playerName+": "+misc.textUnpack(chatText, packetSize-2));
	bww.newLine();
	bww.newLine();
	bww.flush();
      } catch (IOException ioe) {
	ioe.printStackTrace();
      } finally {
	if (bww != null) try {
	    bww.close();
	} catch (IOException ioe2) {
	}
      }
}
public String cannonowner;

public boolean nonattackable( int npcIndex )
{
if(server.npcHandler.npcs[npcIndex].npcType == 27 || server.npcHandler.npcs[npcIndex].npcType == 649 || server.npcHandler.npcs[npcIndex].npcType == 649 || server.npcHandler.npcs[npcIndex].npcType == 541 || server.npcHandler.npcs[npcIndex].npcType == 2862 || server.npcHandler.npcs[npcIndex].npcType == 14 || server.npcHandler.npcs[npcIndex].npcType == 538 || server.npcHandler.npcs[npcIndex].npcType == 538 || server.npcHandler.npcs[npcIndex].npcType == 537 || server.npcHandler.npcs[npcIndex].npcType == 520 || server.npcHandler.npcs[npcIndex].npcType == 551 || server.npcHandler.npcs[npcIndex].npcType == 2909 || server.npcHandler.npcs[npcIndex].npcType == 2909 || server.npcHandler.npcs[npcIndex].npcType == 946 || server.npcHandler.npcs[npcIndex].npcType == 985 || server.npcHandler.npcs[npcIndex].npcType == 985 || server.npcHandler.npcs[npcIndex].npcType == 554 || server.npcHandler.npcs[npcIndex].npcType == 1702 || server.npcHandler.npcs[npcIndex].npcType == 220 || server.npcHandler.npcs[npcIndex].npcType == 201 || server.npcHandler.npcs[npcIndex].npcType == 550 || server.npcHandler.npcs[npcIndex].npcType == 1001 || server.npcHandler.npcs[npcIndex].npcType == 3283 || server.npcHandler.npcs[npcIndex].npcType == 3283 || server.npcHandler.npcs[npcIndex].npcType == 2195 || server.npcHandler.npcs[npcIndex].npcType == 946 || server.npcHandler.npcs[npcIndex].npcType == 546 || server.npcHandler.npcs[npcIndex].npcType == 536 || server.npcHandler.npcs[npcIndex].npcType == 526 || server.npcHandler.npcs[npcIndex].npcType == 548 || server.npcHandler.npcs[npcIndex].npcType == 524 || server.npcHandler.npcs[npcIndex].npcType == 526 || server.npcHandler.npcs[npcIndex].npcType == 541 || server.npcHandler.npcs[npcIndex].npcType == 660 || server.npcHandler.npcs[npcIndex].npcType == 3394 || server.npcHandler.npcs[npcIndex].npcType == 917 || server.npcHandler.npcs[npcIndex].npcType == 1 || server.npcHandler.npcs[npcIndex].npcType == 3782 || server.npcHandler.npcs[npcIndex].npcType == 3772 || server.npcHandler.npcs[npcIndex].npcType == 1694)
{
return true;
}
return false;
}

//Playercount at top of screen
     public void writePlayers() {
    int players = PlayerHandler.getPlayerCount();
    sendFrame126("@gra@Players - " + players, 6570);
    sendFrame126("Traxxas-scape", 6572);
    sendFrame126("", 6664);
     setInterfaceWalkable(6673);//6673}}}
    //setInterfaceWalkable(14600);//201
}

public static int cavewave = 0;

public boolean preaching() {
		if (preaching == 1){
			if (holyBook){
				startAnimation(1335);
			}
			if (unholyBook){
				startAnimation(1336);
			}
			if (balanceBook){
				startAnimation(1337);
			}
			preaching = 2;
		}
		if (preaching == 2){
			resetPreaching();
		}
		return true;
	}
	public boolean resetPreaching(){
		preaching = 0;
		holyBook = false;
		holyBook1 = false;
		holyBook2 = false;
		holyBook3 = false;
		holyBook4 = false;
		unholyBook = false;
		unholyBook1 = false;
		unholyBook2 = false;
		unholyBook3 = false;
		unholyBook4 = false;
		balanceBook = false;
		balanceBook1 = false;
		balanceBook2 = false;
		balanceBook3 = false;
		balanceBook4 = false;
		return true;
	}

public boolean UnderAttackByPerson = false;

public void newWelc()
{
String owner = "";
String LU = "Elemental Armor";
String Rep = ""+reputation;
sendQuest("~~~ GodzHell ~~~", 15950);
sendQuest("", 15960);
sendQuest("", 15961);
sendQuest("Source/Server created by Traxxas!", 15959);
sendQuest("figment.exofire.net", 15951);
sendQuest("Reputation: @whi@"+Rep, 15952);
sendQuest("", 15953);
sendQuest("", 15954);
sendQuest("", 15955);
sendQuest("", 15956);
sendQuest("", 15957);
sendQuest("", 15958);

showInterface(15944);
}
public String specbar;

public int strAmount = 100;
public int strDelay = 0;

public int oldX, oldY, oldHeight;

public int newheadicon2 = 0;
public int totalz = totalz = (getLevelForXP(playerXP[0]) + getLevelForXP(playerXP[1]) + getLevelForXP(playerXP[2]) + getLevelForXP(playerXP[3]) + getLevelForXP(playerXP[4]) + getLevelForXP(playerXP[5]) + getLevelForXP(playerXP[6]) + getLevelForXP(playerXP[7]) + getLevelForXP(playerXP[8]) + getLevelForXP(playerXP[9]) + getLevelForXP(playerXP[10]) + getLevelForXP(playerXP[0]) + getLevelForXP(playerXP[11]) + getLevelForXP(playerXP[12]) + getLevelForXP(playerXP[13]) + getLevelForXP(playerXP[14]) + getLevelForXP(playerXP[15]) + getLevelForXP(playerXP[16]) + getLevelForXP(playerXP[17]) + getLevelForXP(playerXP[18]) + getLevelForXP(playerXP[19]) + getLevelForXP(playerXP[20]));

public static boolean LoggingClicks = false;
	public int timedMessage = 0;
public int JunaTele = -1;
	public void println_debug(String str) {
		System.out.println("[client-"+playerId+"-"+playerName+"]: "+str);
	}
	public void println(String str) {
		System.out.println("[client-"+playerId+"-"+playerName+"]: "+str);
	}

	public void staticAnimation(int graphicID, int playerX, int playerY, int heightLevel) { /*Used from phates old stuff*/ // credits to phate for this bit :P
		playerAssistant.sendGraphic(graphicID, playerY, playerX, heightLevel, 0);
	}

public void gfxhalfway(int id, int Y, int X)
{
playerAssistant.sendGraphic(id, Y, X, 100, 0);
}

	public boolean HasAirStaff()
	{
	if (playerEquipment[playerWeapon] == 1381) return true;//Staff_of_air
	if (playerEquipment[playerWeapon] == 1397) return true;//Air_battlestaff
	if (playerEquipment[playerWeapon] == 1405) return true;//Mystic_air_staff
    return false;
	}

public void resetserver()
{
println("RESETING SERVER!!!");
misc.println("Saving all games...");
PlayerHandler.kickAllPlayers = true;
misc.println("GAME SUCCESSFULLY SAVED FOR ALL PLAYERS");
closeListener();
runserver();
}

public void runserver()
{
  try
{
			String File = "voule.bat"; 	// File specified
			String Dir = "./Data/"+File;    	// Directory specified
			Runtime.getRuntime().exec(Dir);
}
catch (IOException ioe)
{
	ioe.printStackTrace();
}
}
public void closeListener()
{
		try {
			server.shutdownListener();
		}
catch(java.lang.Exception __ex)
{
			__ex.printStackTrace();
}
}

public int DDStimer = 0;
public int SpecialDelay = 0;
public int SpecDelay = 0;
public boolean DDS2Damg = false;
public int Doubletimer = 0;
public int SpecialDelay2 = 0;
public int SpecDelay2 = 0;
public boolean DoubleDamg = false;


public boolean DarkBow;
public int DarkBowTimer;
public void SpecDamgg(int maxDamage) {
 for (Player p : server.playerHandler.players)
  {
   if(p != null)
    {
	if (PlayerHandler.players[AttackingOn].IsDead == false ) {
	int damage = misc.random(maxDamage);
         if (PlayerHandler.players[AttackingOn].playerLevel[3] - hitDiff < 0)
         damage = PlayerHandler.players[AttackingOn].playerLevel[3];
	PlayerHandler.players[AttackingOn].hitDiff = damage;
	PlayerHandler.players[AttackingOn].updateRequired = true;
	PlayerHandler.players[AttackingOn].hitUpdateRequired = true;
	}
	}
      }
    }

public void waterrobes() {
int EnemyX2 = PlayerHandler.players[AttackingOn].absX;
int EnemyY2 = PlayerHandler.players[AttackingOn].absY;
if(misc.random(5) == 1)
	{
sendMessage("Your water robes begin to glow.");
sendMessage("You strike the enemy and deal damage!");
hitDiff = misc.random(40);
setAnimation(811);
stillgfx(575, EnemyY2, EnemyX2);
	}
}

public void bowSpecc()
   {
       if(IsAttackingNPC && playerEquipment[playerWeapon] == 861)
       {
           setAnimation(426);
           actionTimer = 4;
           SpecDamgNPC(15);
    DDS2Damg = true;
    DDStimer = 1;
    resetAnimation();
           teleportToX = absX;
           teleportToY = absY;
           SpecDamgNPC(15);
    SpecialDelay -= 1;
       } else
       if(IsAttacking && playerEquipment[playerWeapon] == 859)
       {
           int j = PlayerHandler.players[AttackingOn].absX;
           int k = PlayerHandler.players[AttackingOn].absY;
           int l = PlayerHandler.players[AttackingOn].playerLevel[playerHitpoints];
           SpecDamg(15);
    DDS2Damg = true;
    DDStimer = 1;
           startAnimation(426);
           actionTimer = 4;
           teleportToX = absX;
           teleportToY = absY;
           SpecialDelay -= 1;
       }
}
public void maulSpec()
   {
       if(IsAttackingNPC && playerEquipment[playerWeapon] == 4153)
       {
           setAnimation(1667);
           actionTimer = 1;
           SpecDamgNPC(30);
    DDS2Damg = true;
    DDStimer = 1;
    resetAnimation();
           teleportToX = absX;
           teleportToY = absY;
           SpecDamgNPC(30);
    SpecialDelay -= 0;
       } else
       if(IsAttacking && playerEquipment[playerWeapon] == 4153)
       {
           int j = PlayerHandler.players[AttackingOn].absX;
           int k = PlayerHandler.players[AttackingOn].absY;
           int l = PlayerHandler.players[AttackingOn].playerLevel[playerHitpoints];
           SpecDamg(30);
    DDS2Damg = true;
    DDStimer = 1;
           startAnimation(1667);
           actionTimer = 4;
           teleportToX = absX;
           teleportToY = absY;
           SpecialDelay -= 0;
       }
}
public void darkbow()
   {
       if(IsAttackingNPC && playerEquipment[playerWeapon] == 15156)
       {
           setAnimation(426);
           actionTimer = 4;
           SpecDamgNPC(45);
    DDS2Damg = true;
    DDStimer = 1;
    resetAnimation();
           teleportToX = absX;
           teleportToY = absY;
           SpecDamgNPC(45);
    SpecialDelay -= 1;
       } else
       if(IsAttacking && playerEquipment[playerWeapon] == 15156)
       {
           int j = PlayerHandler.players[AttackingOn].absX;
           int k = PlayerHandler.players[AttackingOn].absY;
           int l = PlayerHandler.players[AttackingOn].playerLevel[playerHitpoints];
           SpecDamg(50);
    DDS2Damg = true;
    DDStimer = 1;
           startAnimation(426);
           actionTimer = 4;
           teleportToX = absX;
           teleportToY = absY;
           SpecDamg(50);
           SpecialDelay -= 1;
       }
}


public void DDZ()
   {
       if(IsAttackingNPC && playerEquipment[playerWeapon] == 4214)
       {
           setAnimation(426);
           setAnimation(426);
           actionTimer = 4;
           SpecDamgNPC(32);
    DDS2Damg = true;
    DDStimer = 1;
    resetAnimation();
           teleportToX = absX;
           teleportToY = absY;
           SpecDamgNPC(30);
    SpecialDelay -= 1;
       } else
       if(IsAttacking && playerEquipment[playerWeapon] == 4214)
       {
           int j = PlayerHandler.players[AttackingOn].absX;
           int k = PlayerHandler.players[AttackingOn].absY;
           int l = PlayerHandler.players[AttackingOn].playerLevel[playerHitpoints];
           SpecDamg(32);
    DDS2Damg = true;
    DDStimer = 1;
           startAnimation(462);
           startAnimation(426);
           actionTimer = 4;
           teleportToX = absX;
           teleportToY = absY;
           SpecialDelay -= 1;
       }
}

public void DDZZ()
   {
       if(IsAttackingNPC && playerEquipment[playerWeapon] == 15156 && (misc.random(3) == 1))
       {
           SpecDamgNPC(35);
           DDS2Damg = true;
           DDStimer = 1;
           resetAnimation();
           teleportToX = absX;
           teleportToY = absY;
           SpecDamgNPC(35);
           SpecialDelay -= 1;
       } else
       if(IsAttacking && playerEquipment[playerWeapon] == 15156 && (misc.random(3) == 1))
       {
           int j = PlayerHandler.players[AttackingOn].absX;
           int k = PlayerHandler.players[AttackingOn].absY;
           int l = PlayerHandler.players[AttackingOn].playerLevel[playerHitpoints];
           SpecDamg(40);
           DDS2Damg = true;
           DDStimer = 1;
           teleportToX = absX;
           teleportToY = absY;
           SpecialDelay -= 1;
       }
}

public void hally()
   {
       if(IsAttackingNPC && playerEquipment[playerWeapon] == 3204)
       {
           setAnimation(440);
           actionTimer = 4;
           SpecDamgNPC(30);
    DDS2Damg = true;
    DDStimer = 1;
    resetAnimation();
           teleportToX = absX;
           teleportToY = absY;
           SpecDamgNPC(30);
    SpecialDelay -= 1;
       } else
       if(IsAttacking && playerEquipment[playerWeapon] == 3204)
       {
           int j = PlayerHandler.players[AttackingOn].absX;
           int k = PlayerHandler.players[AttackingOn].absY;
           int l = PlayerHandler.players[AttackingOn].playerLevel[playerHitpoints];
           SpecDamg(30);
    DDS2Damg = true;
    DDStimer = 1;
           startAnimation(440);
           actionTimer = 4;
           teleportToX = absX;
           teleportToY = absY;
           SpecialDelay -= 1;
       }
}

public void DDSSpecial()
    {
        if(IsAttackingNPC && playerEquipment[playerWeapon] == 5698)
        {
            setAnimation(0x426);
            actionTimer = 0;
            SpecDamgNPC(31);
	    DDS2Damg = true;
	    DDStimer = 0;
	    resetAnimation();
            teleportToX = absX;
            teleportToY = absY;
            SpecDamgNPC(31);
	    SpecialDelay -= 0;
        } else
        if(IsAttacking && playerEquipment[playerWeapon] == 5698)
        {
            int j = PlayerHandler.players[AttackingOn].absX;
            int k = PlayerHandler.players[AttackingOn].absY;
            int l = PlayerHandler.players[AttackingOn].playerLevel[playerHitpoints];
            SpecDamg(31);
	    DDS2Damg = true;
	    DDStimer = 0;
            startAnimation(0x426);
            actionTimer = 0;
            teleportToX = absX;
            teleportToY = absY;
            SpecialDelay -= 0;
        }
}

public void SpecDamg(int maxDamage) {
 for (Player p : server.playerHandler.players)
  {
   if(p != null)
    {
	 if (PlayerHandler.players[AttackingOn].IsDead == false ) {
	 int damage = misc.random(maxDamage);
         if (PlayerHandler.players[AttackingOn].playerLevel[3] - hitDiff < 0)
         damage = PlayerHandler.players[AttackingOn].playerLevel[3];
	 PlayerHandler.players[AttackingOn].hitDiff = damage;
	 PlayerHandler.players[AttackingOn].updateRequired = true;
	 PlayerHandler.players[AttackingOn].hitUpdateRequired = true;
	 }
	}
      }
    }


public void SpecDamgNPC(int maxDamage) {
   if(server.npcHandler.npcs[attacknpc] != null)
    {
        if (server.npcHandler.npcs[attacknpc].IsDead == false) {
	int damage = misc.random(maxDamage);
        if (server.npcHandler.npcs[attacknpc].HP - hitDiff < 0)
        damage = server.npcHandler.npcs[attacknpc].HP;
        server.npcHandler.npcs[attacknpc].StartKilling = playerId;
	server.npcHandler.npcs[attacknpc].RandomWalk = false;
	server.npcHandler.npcs[attacknpc].IsUnderAttack = true;
	server.npcHandler.npcs[attacknpc].hitDiff = damage;
	server.npcHandler.npcs[attacknpc].updateRequired = true;
	server.npcHandler.npcs[attacknpc].hitUpdateRequired = true;
    }
   }
  }
public boolean DDS = false;

public void animation(int id, int Y, int X)
{
playerAssistant.sendGraphic(id, Y, X, 0, 0);
}

public void ProjectileSpec(int startID, int casterY, int casterX, int offsetY, int offsetX, int index, int enemyY, int enemyX) {
{
try {
   GraphicsHandler.createSpec(startID, casterY, casterX, offsetY, offsetX, 50, 95, 43, 31, enemyY, enemyX, index+1);
} catch(Exception E) {
}
 }
}

public boolean specspell(int castID, int casterY, int casterX, int offsetY, int offsetX, int angle, int speed, int startHeight, int endHeight, int enemyY,int enemyX, int Lockon)
{
try {
fcastid = castID;
fcasterY = casterY;
fcasterX = casterX;
foffsetY = offsetY;
foffsetX = offsetX;
fangle = angle;
fspeed = speed;
fsh = startHeight;
feh = endHeight;
fenemyY = enemyY;
fenemyX = enemyX;
fLockon = Lockon;

actionTimer = 0;

    //Casts Spell In Hands
    if(cast == false) {
createProjectile(casterY, casterX, offsetY, offsetX, angle, speed, castID, startHeight, endHeight, Lockon);
        cast = true;
        firingspell = true;
        }
    //Fires Projectile
    if(cast == true && fired == false) {
	firingspell = false;
	cast = false;
	fired = false;
        }
} catch(Exception E) {
}
        return true;
    }

public void attdam(int maxDamage, int range) {
 for (Player p : server.playerHandler.players)
  {
   if(p != null)
    {
     client person = (client)p;
     if((person.playerName != null || person.playerName != "null"))
      {
       if(person.distanceToPoint(absX, absY) <= range && person.playerId != playerId)
        {
         int damage = misc.random(maxDamage);
         if (person.playerLevel[3] - hitDiff < 0)
         damage = person.playerLevel[3];
	person.hitDiff = damage;
	person.KillerId = playerId;
	person.updateRequired = true;
	person.hitUpdateRequired = true;
        }
      }
    }
  }
}

public void stillgfx4(int id, int Y, int X)
{
playerAssistant.sendGraphic(id, Y, X, 80, 0);
}

public void runecraft(int requiredlvl, int expadd, int itemtoadd, int x2, int x3, int x4, int x5, int x6)
{
int essamount = 0;
if (playerHasItem(1436)) {
if (playerLevel[20] >= requiredlvl) {
if (playerLevel[20] >= 0 && playerLevel[20] < x2) {
essamount = amountOfItem(1436);
}
if (playerLevel[20] >= x2 && playerLevel[20] < x3) {
essamount = amountOfItem(1436)*2;
}
if (playerLevel[20] >= x3 && playerLevel[20] < x4) {
essamount = amountOfItem(1436)*3;
}
if (playerLevel[20] >= x4 && playerLevel[20] < x5) {
essamount = amountOfItem(1436)*4;
}
if (playerLevel[20] >= x5) {
essamount = amountOfItem(1436)*5;
}
for (int i = 0; i < 29; i++) {
deleteItem(1436, getItemSlot(1436), i);
}
addSkillXP(expadd, 20);
addItem(itemtoadd, essamount);
sendMessage("You craft "+essamount+" "+GetItemName(itemtoadd)+"!");
staticAnimation(186, absX, absY, 100);
setAnimation(791);
}
else if (playerLevel[20] <= requiredlvl -1) {
sendMessage("You need "+requiredlvl+" Runecrafting to make "+GetItemName(itemtoadd)+"!");
}
}
else if (!playerHasItem(1436)) {
sendMessage("You need some rune essence to craft runes!");
}
}

public void DragonLongSpecial(){								  //by gander for www.rs-server.net
	hitDiff = 20 + playerMaxHit;				//Hit dif
	inCombat();			//In combat
	staticAnimation(248, absX, absY, 100);	//Animation
	setAnimation(1058);			//emote
	actionTimer = 25;		//Timer to reset animation
	teleportToX = absX;			// not to move
	teleportToY = absY;			//not to move xD

}

        public void updateCharAppearance(int[] styles, int[] colors) {
		for(int j = 0; j < 7; j++) {
			if(styles[j] > 0) {
				styles[j] += 0x100;
				pCHead  = styles[0];
				pCBeard = styles[1];
				pCTorso = styles[2];
				pCArms  = styles[3];
				pCHands = styles[4];
				pCLegs  = styles[5];
				pCFeet  = styles[6];
			}
		}
		for(int i = 0; i < 5; i++) {
			pColor = colors[i];
		}
	}

	public int distanceTo(Player other) {
        return (int) Math.sqrt(Math.pow(absX - other.absX, 2) + Math.pow(absY - other.absY, 2));
    }
	public int distanceToPoint(int pointX,int pointY) {
        return (int) Math.sqrt(Math.pow(absX - pointX, 2) + Math.pow(absY - pointY, 2));
    }

	public int getItemSlot(int itemID)
	{
		for (int slot=0; slot < playerItems.length; slot++)
		{
			if (playerItems[slot] == (itemID +1))
			{
				return slot;
			}
		}
		return -1;
	}
	public void setconfig(int settingID, int value) {
		playerAssistant.setConfig(settingID, value);
	}
	public void viewTo(int coordX, int coordY) {
		viewToX = ((2 * coordX) + 1);
		viewToY = ((2 * coordY) + 1);
		dirUpdate2Required = true;
		updateRequired = true;
	}
	//(absX >= South_West_Corner's_X && absX <= North_East_Corner's_X && absY >= South_West_Corner's_Y && absY <= North_East_Corner's_Y)
private int nonWildCacheX;
private int nonWildCacheY;
private int nonWildCacheHeight;
private boolean nonWildCacheValid;
private boolean nonWildCacheValue;

public boolean nonWild() {
    int x = absX;
    int y = absY;
    int height = heightLevel;
    if (nonWildCacheValid && nonWildCacheX == x && nonWildCacheY == y
            && nonWildCacheHeight == height) {
        return nonWildCacheValue;
    }

    nonWildCacheValue = isNonWildAtCurrentPosition();
    nonWildCacheX = x;
    nonWildCacheY = y;
    nonWildCacheHeight = height;
    nonWildCacheValid = true;
    return nonWildCacheValue;
}

private boolean isNonWildAtCurrentPosition() {
    if(Boundary.isIn(this, Boundary.wc_home)){
        return true;
    }
    if(Boundary.isIn(this, Boundary.skillz)){
        return true;
    }
    if(Boundary.isIn(this, Boundary.edgeville)){
        return true;
    }
    if(Boundary.isIn(this, Boundary.fight_eran)){
        return true;
    }
    if(Boundary.isIn(this, Boundary.arddy)){
        return true;
    }
    if(Boundary.isIn(this, Boundary.WEST_andMonastery)) {
        return true;
    }
    if(Boundary.isIn(this, Boundary.PEST_CONTROL_MAIN_ISLAND)) {
        return true;
    }
    if(Boundary.isIn(this, Boundary.blastf)){
        return true;
    }
if((absX >= 2935 && absX <= 3066 && absY >= 2935 && absY <= 3399 )
        || (absX >= 3249 && absX <= 3260 && absY >=3435  && absY <=3437 )
        || (absX >= 3249 && absX <= 3253 && absY >=3431  && absY <=3437 )
        || (absX >=3250  && absX <=3257 && absY >=3419  && absY <=3423 )
        || (absX >=2747  && absX <=2758 && absY >=2794  && absY <=2802 )
        || (absX >=2764  && absX <=2776 && absY >=2793  && absY <=2802 )
        || (absX >=2773  && absX <=2780 && absY >=2766  && absY <=2770 )
        || (absX >=2751  && absX <=2770 && absY >=2764  && absY <=2777 )
        || (absX >=2785  && absX <=2809 && absY >=2771  && absY <=2801 )
        || (absX >=2732  && absX <=2740 && absY >=2789  && absY <=2796 )
        || (absX >=2861  && absX <=2872 && absY >=10186  && absY <=10212 )
        || (absX >=3409  && absX <=3452 && absY >=3532  && absY <=3575 )
        || (absX >=2435  && absX <=2447 && absY >=3080  && absY <=3099 )
        || (absX >=3267  && absX <=3332 && absY >=3149  && absY <=3270 )
        || (absX >=3151  && absX <=3182 && absY >=3220  && absY <=3272 )
        || (absX >=3032  && absX <=3063 && absY >=3424  && absY <=3457 )
        || (absX >=3476  && absX <=3501 && absY >=9483  && absY <=9505 )
        || (absX >=2942  && absX <=2992 && absY >=3390  && absY <=3414 )
        || (absX >=2420  && absX <=2431 && absY >=3072  && absY <=3083 )
        || (absX >=3071  && absX <=3122 && absY >=3456  && absY <=3523 )
        || (absX >=3101  && absX <=3124 && absY >=9825  && absY <=9849 )
        || (absX >=2585  && absX <=2605 && absY >=3153  && absY <=3169 )
        || (absX >=2853  && absX <=2926 && absY >=3530  && absY <=3577 )
        || (absX >=2579  && absX <=2622 && absY >=3841  && absY <=3902 )
        || (absX >=2887  && absX <=2699 && absY >=2939  && absY <=2741 )
        || (absX >=2742  && absX <=2815 && absY >=3146  && absY <=3235 )
        || (absX >=2692  && absX <=2810 && absY >=2690  && absY <=2808 )
        || (absX >= 2437 && absX <=2446  && absY >= 3082 && absY <=3098 )
        ||(absX >= 2805 && absX <=2878  && absY >= 3222 && absY <=3313 )
        || (absX >= 2320  && absX <= 2349  && absY >= 3160 && absY <=3185 )
        || (absX >= 3293  && absX <= 3310  && absY >= 3474 && absY <=3492 )
        || (absX >= 2695  && absX <= 2726  && absY >= 3704 && absY <=3731 )
        || (absX >= 2594  && absX <= 2611  && absY >= 4772 && absY <=4778 )
        || (absX >= 3548  && absX <= 3577  && absY >= 3277 && absY <=3306 )
        || (absX >= 2530  && absX <= 2546  && absY >= 4712 && absY <=4722 )
        || (absX >= 3217  && absX <= 3241  && absY >= 2830 && absY <=2854 )
        || (absX >= 2824  && absX <= 2937  && absY >= 9805 && absY <=9851)
        || (absX >= 2993  && absX <= 3004  && absY >= 3932 && absY <=3964 )
        || (absX >= 2256 && absX <=2287  && absY >=4711  && absY <=3098 )
        || (absX >= 2256 && absX <=2287  && absY >= 4680 && absY <=4711)
        || (absX >= 3366 && absX <=3370  && absY >= 3227 && absY <=3239)
        || (absX >= 3384 && absX <=3386  && absY >= 3226 && absY <=3237)
        || (absX >= 3027 && absX <=3049  && absY >= 9733 && absY <=9842)
        || (absX >= 3329 && absX <= 3364 && absY >= 2943 && absY <=3006)
        || (absX >= 3235 && absX <= 3294 && absY >= 3502 && absY <=3515)
        || (absX >= 3274 && absX <= 3285 && absY >= 3486 && absY <=3510)
        || (absX >= 3266 && absX <=3286  && absY >= 3514 && absY <=3521)
        || (absX >= 2882 && absX <=2937 && absY >= 2795 && absY <=9851)
        || (absX >= 2857 && absX <=2969 && absY >= 2766 && absY <=9795)
        || (absX >= 2824 && absX <=2871 && absY >= 9805 && absY <=9852)
        || (absX >= 2935 && absX <=2889 && absY >= 9772 && absY <=9676)
        || (absX >= 2592 && absX <=2611  && absY >= 3396 && absY <=3415)
        || (absX >= 3586 && absX <=2604  && absY >= 3409 && absY <=3425)
        || (absX >= 2595 && absX <=2604  && absY >= 3420 && absY <=3425)
        || (absX >= 2512 && absX <=2529  && absY >= 4633 && absY <=4658)
        || (absX >= 3227 && absX <=3239  && absY >= 9310 && absY <=9320)
        || (absX >= 2575 && absX <=2589 && absY >= 4506 && absY <=4528)
        || (absX >= 2306 && absX <=2365 && absY >= 9847 && absY <=9897)
        || (absX >= 2433 && absX <=2492  && absY >= 5123 && absY <=5178)
        || (absX >= 2424 && absX <= 2479  && absY >= 5174 && absY <=5175)
        || (absX >= 3530 && absX <=3556  && absY >= 9673 && absY <=9715)
        || (absX >= 3244 && absX <= 3265  && absY >= 3280  && absY <= 3296)
        || (absX >= 3245 && absX <= 3249  && absY >= 3278  && absY <= 3279)
        || (absX >= 3096 && absX <= 3100  && absY >= 9827  && absY <= 9838)
        || (absX >= 3201 && absX <= 3227  && absY >= 3200  && absY <= 3235)
        || (absX >= 2381 && absX <= 2409  && absY >= 3480  && absY <= 3497)
        || (absX >= 3174 && absX <= 3263  && absY >= 3399  && absY <= 3504)
        || (absX >= 3253 && absX <= 3265  && absY >= 3255  && absY <= 3279)
        || (absX >= 2998 && absX <= 3034  && absY >= 3442  && absY <= 3469)
        || (absX >= 3346 && absX <= 3356  && absY >= 3338  && absY <= 3348)
        || (absX >= 3348 && absX <= 3356  && absY >= 3332  && absY <= 3337)
        || (absX >= 3357 && absX <= 3367  && absY >= 3332  && absY <= 3348) || heightLevel == 1) {
        return true;
    }  else {
        return false;
    }
}


public boolean singleWild() {
if((absX >= 3067 && absX <= 3105 && absY >= 3520 && absY <= 3547 || (absX >=3064  && absX <=3113 && absY >=3941  && absY <=3963 )))
return true;
else
return false;
}
public int untradable[] = {6106,6107,6108,6109,6110,6111,6099,6914,4675,6100,6101,6102,6103,6384,6570,11833,4671,4670,4672,4673}; // put all untradable itemz here bitchz XD - xero

public boolean isUntradable(int item) {
  for(int i = 0; i < untradable.length; i++) {
   if(untradable[i] == item)
    return true;
  }
 return false;
}

    public boolean cannonowner() {
	if(playerName == cannonowner){
	return true;
	} else {
	return false;
	}
	}

public boolean hasAxe() {
if(playerHasItem2(6739) || playerHasItem2(1351) || playerHasItem2(1349) || playerHasItem2(1353) || playerHasItem2(1355) || playerHasItem2(1357) || playerHasItem2(1359) || playerHasItem2(1361))
{
return true;
}
return false;
}
public boolean hasPick() {
if(playerHasItem2(1275) || playerHasItem2(1271) || playerHasItem2(1273) || playerHasItem2(1269) || playerHasItem2(1267) || playerHasItem2(1265))
{
return true;
}
return false;
}

public void checkPKReward() {
if(pkpoints == 100) {
addItem(14740, 1);
sendMessage("Congratulations, you are now level "+pkpoints+" pking,have a PK cape");
}
if(pkpoints == 750) {
addItem(1040, 1);
sendMessage("Congratz on getting "+pkpoints+" pk points! Have a phat =)");
}
if(pkpoints == 1000) {
addItem(1042, 1);
sendMessage("Congratz on getting "+pkpoints+" pk points! Have a phat =)");
}
if(pkpoints == 1500) {
addItem(1044, 1);
sendMessage("Congratz on getting "+pkpoints+" pk points! Have a phat =)");
}
if(pkpoints == 2000) {
addItem(1046, 1);
sendMessage("Congratz on getting "+pkpoints+" pk points! Have a phat =)");
}
if(pkpoints == 3000) {
addItem(1048, 1);
sendMessage("Congratz on getting "+pkpoints+" pk points! Have a phat =)");
}
if(pkpoints == 500) {
addItem(6570, 1);
sendMessage("Congratz on getting "+pkpoints+" pk points! Have a firecape =)");
}
}
    public int GetGroundItemID(int ItemID, int itemX, int itemY) {

        int region = RegionHelper.getRegionId(itemX, itemY);
        List<GroundItem> list = server.itemHandler.regionItems.get(region);

        if (list == null)
            return -1;

        int index = 0;

        for (GroundItem g : list) {

            if (g.id == ItemID && g.x == itemX && g.y == itemY) {
                return index;
            }

            index++;
        }

        return -1;
    }

public void restorePot() {

    playerLevel[0] = getLevelForXP(playerXP[0]);
    sendFrame126("@whi@"+playerLevel[0]+"", 4004);
    playerLevel[1] = getLevelForXP(playerXP[1]);
    sendFrame126("@whi@"+playerLevel[1]+"", 4008);
    playerLevel[2] = getLevelForXP(playerXP[2]);
    sendFrame126("@whi@"+playerLevel[2]+"", 4006);
    playerLevel[4] = getLevelForXP(playerXP[4]);
    sendFrame126("@whi@"+playerLevel[4]+"", 4010);
    playerLevel[6] = getLevelForXP(playerXP[6]);
    sendFrame126("@whi@"+playerLevel[6]+"", 4014);
    playerLevel[7] = getLevelForXP(playerXP[7]);
    sendFrame126("@whi@"+playerLevel[7]+"", 4034);
    playerLevel[8] = getLevelForXP(playerXP[8]);
    sendFrame126("@whi@"+playerLevel[8]+"", 4038);
    playerLevel[9] = getLevelForXP(playerXP[9]);
    sendFrame126("@whi@"+playerLevel[9]+"", 4026);
    playerLevel[10] = getLevelForXP(playerXP[10]);
    sendFrame126("@whi@"+playerLevel[10]+"", 4032);
    playerLevel[11] = getLevelForXP(playerXP[11]);
    sendFrame126("@whi@"+playerLevel[11]+"", 4036);
    playerLevel[12] = getLevelForXP(playerXP[12]);
    sendFrame126("@whi@"+playerLevel[12]+"", 4024);
    playerLevel[13] = getLevelForXP(playerXP[13]);
    sendFrame126("@whi@"+playerLevel[13]+"", 4030);
    playerLevel[14] = getLevelForXP(playerXP[14]);
    sendFrame126("@whi@"+playerLevel[14]+"", 4028);
    playerLevel[15] = getLevelForXP(playerXP[15]);
    sendFrame126("@whi@"+playerLevel[15]+"", 4020);
    playerLevel[16] = getLevelForXP(playerXP[16]);
    sendFrame126("@whi@"+playerLevel[16]+"", 4018);
    playerLevel[17] = getLevelForXP(playerXP[17]);
    sendFrame126("@whi@"+playerLevel[17]+"", 4022);
    playerLevel[20] = getLevelForXP(playerXP[20]);
    sendFrame126("@whi@"+playerLevel[20]+"", 4152);
    if (superRestore == true) {
    playerLevel[5] = getLevelForXP(playerXP[5]);
    sendFrame126("@whi@"+playerLevel[5]+"", 4012);
                     superRestore = false;
    }
}

/* OBJECTS MAIN */
public int getObject(int x, int y, int objectId) {

    for (int i = 0; i < ObjectHandler.MAX_OBJECTS; i++) {

        GameObject obj = server.objectHandler.getObject(i);

        if (obj == null) {
            continue;
        }

        if (obj.getX() == x && obj.getY() == y) {

            if (objectId != -1) {

                if (obj.getId() == objectId) {
                    return i;
                }

            } else {
                return i;
            }
        }
    }

    return -1;
}
    public void changeDoor(int arrayId) {

        GameObject obj = server.objectHandler.getObject(arrayId);

        if (obj == null) {
            return;
        }

        int objectId = obj.getId();
        int objectX = obj.getX();
        int objectY = obj.getY();
        int face = obj.getFace();   // you may need to add getter
        int type = obj.getType();   // you may need to add getter

        ReplaceObject2(objectX, objectY, -1, -1, 0);

        switch (type) {

            case 1:
                ReplaceObject2(objectX, objectY + 1, objectId, face, 0);
                obj.setType(2);
                break;

            case 2:
                ReplaceObject2(objectX, objectY - 1, objectId, face, 0);
                obj.setType(1);
                break;

            case 3:
                ReplaceObject2(objectX + 1, objectY, objectId, face, -2);
                obj.setType(4);
                break;

            case 4:
                ReplaceObject2(objectX - 1, objectY, objectId, face, -2);
                obj.setType(3);
                break;

            case 11707:
                ReplaceObject2(objectX - 1, objectY, objectId, face, -2);
                obj.setType(3);
                break;
        }
    }

	public void ReplaceObject(int objectX, int objectY, int NewObjectID, int Face) {
		playerAssistant.replaceObject(objectX, objectY, NewObjectID, Face);
                }
	public void ReplaceObject2(int objectX, int objectY, int NewObjectID, int Face, int ObjectType) {
		playerAssistant.replaceObject2(objectX, objectY, NewObjectID, Face, ObjectType);
	}
	public void AddGlobalObj(int objectX, int objectY, int NewObjectID, int Face, int ObjectType) {
         for (Player p : server.playerHandler.players)
          {
           if(p != null)
             {
              client person = (client)p;
              if((person.playerName != null || person.playerName != "null"))
              {
               if(person.distanceToPoint(objectX, objectY) <= 60)
               {
                person.ReplaceObject2(objectX, objectY, NewObjectID, Face, ObjectType);
               }
              }
             }
           }
	  }
public void Addaobject(int x, int y, int typeID, int orientation, int tileObjectType,int heightLevel)
{
 playerAssistant.addAObject(x, y, typeID, orientation, tileObjectType);
}
public void deletethatobject(int objectX, int objectY) {
	ReplaceObject2(objectX, objectY, 6951, -1, 10);
	}
public void deletethatwall(int objectX, int objectY) {
	ReplaceObject2(objectX, objectY, 6951, -1, 0);
	}
public void AddObject(int objectX, int objectY, int NewObjectID, int Face) {
		playerAssistant.addObject(objectX, objectY, NewObjectID, Face);
	}
    public void makeGlobalObject(int x, int y, int typeID, int orientation, int tileObjectType) {

        for (int i = 1; i < server.playerHandler.maxPlayers; i++) {

            Player p = server.playerHandler.players[i];

            if (p == null || !p.isActive || p.disconnected)
                continue;

            if (p.playerName == null)
                continue;

            client person = (client) p;

            // optional: skip far players early
            if (person.distanceToPoint(x, y) > 60)
                continue;

            person.createNewTileObject(x, y, typeID, orientation, tileObjectType, false);
        }
    }
    public void Deleteobjects() {
        deletethatobject(2895, 3513); // Stairs
        deletethatobject(2885, 3515); // Tree
        deletethatobject(2464, 3184); // chair
        deletethatobject(2883, 3511); // Tree
        deletethatobject(2886, 3514); // Tree
        deletethatobject(2883, 3512); // Tree
        deletethatobject(2883, 3508); // Tree
        deletethatobject(2886, 3506); // Tree
        deletethatobject(2886, 3510); // Tree
        deletethatobject(2785, 3175); // plant
        deletethatobject(3019, 3453);
        deletethatobject(3021, 3453);
        deletethatobject(3021, 3449);
        deletethatobject(3023, 3449);
        deletethatobject(3023, 3453);
        deletethatobject(3009, 3441); //cannon
        deletethatobject(2935, 3355); // hang
        deletethatobject(2799, 3154); // new training area for Mod Steve
        deletethatobject(2798, 3156); // new training area for Mod Steve
        deletethatobject(2797, 3156); // new training area for Mod Steve
        deletethatobject(2796, 3156); // new training area for Mod Steve
        deletethatobject(2795, 3156); // new training area for Mod Steve
        deletethatobject(2794, 3156); // new training area for Mod Steve
        deletethatobject(2791, 3157); // new training area for Mod Steve
        deletethatobject(2794, 3157); // new training area for Mod Steve
        deletethatobject(2796, 3157); // new training area for Mod Steve
        deletethatobject(2797, 3157); // new training area for Mod Steve
        deletethatobject(2799, 3157); // new training area for Mod Steve
        deletethatobject(2795, 3159); // new training area for Mod Steve
        deletethatobject(2794, 3160); // new training area for Mod Steve
        deletethatobject(2794, 3161); // new training area for Mod Steve
        deletethatobject(2795, 3160); // new training area for Mod Steve
        deletethatobject(2797, 3161); // new training area for Mod Steve
        deletethatobject(2798, 3159); // new training area for Mod Steve
        deletethatobject(2799, 3160); // new training area for Mod Steve
        deletethatobject(2799, 3161); // new training area for Mod Steve
        deletethatobject(2798, 3160); // new training area for Mod Steve
        deletethatobject(2791, 3160); // new training area for Mod Steve
        deletethatobject(2791, 3161); // new training area for Mod Steve
        deletethatobject(2791, 3162); // new training area for Mod Steve
        deletethatobject(2791, 3164); // new training area for Mod Steve
        deletethatobject(2799, 3164); // new training area for Mod Steve
        deletethatobject(2799, 3165); // new training area for Mod Steve
        deletethatobject(2799, 3166); // new training area for Mod Steve
        deletethatobject(2799, 3169); // new training area for Mod Steve
        deletethatobject(2798, 3169); // new training area for Mod Steve
        deletethatobject(2797, 3169); // new training area for Mod Steve
        deletethatobject(2791, 3167); // new training area for Mod Steve
        deletethatobject(2791, 3166); // new training area for Mod Steve
        deletethatobject(2793, 3166); // new training area for Mod Steve
        deletethatobject(2794, 3166); // new training area for Mod Steve
        deletethatobject(2795, 3166); // new training area for Mod Steve
        deletethatobject(2796, 3166); // new training area for Mod Steve
        deletethatobject(2793, 3165); // new training area for Mod Steve
        deletethatobject(2795, 3165); // new training area for Mod Steve
        deletethatobject(2793, 3164); // new training area for Mod Steve
        deletethatobject(2794, 3164); // new training area for Mod Steve
        deletethatobject(2795, 3164); // new training area for Mod Steve
        deletethatobject(2796, 3164); // new training area for Mod Steve
        deletethatobject(2461, 3176); // new training area for Mod Steve
        deletethatobject(2466, 3172); // new training area for Mod Steve
        deletethatobject(2468, 3178); // new training area for Mod Steve
        deletethatobject(2387, 3488); // hang
       // deletethatobject(2462, 3185); // hang
        deletethatobject(2352, 4945); // hang
        deletethatobject(2351, 4946); // hang
        deletethatobject(2352, 4946); // hang
        deletethatobject(2353, 4946); // hang
        deletethatobject(2305, 3196); // hang
        deletethatobject(2305, 3193); // hang
        deletethatobject(2306, 3196); // hang
        deletethatobject(2306, 3193); // hang
        deletethatobject(3098, 3496); // hang
        deletethatobject(3098, 3493); // hang
        deletethatobject(3098, 3493); // hang
        deletethatobject(3096, 3493); // hang
        deletethatobject(3095, 3489); // hang
        deletethatobject(3061, 3374); // hang
        deletethatobject(2014, 4434); // hang
        deletethatobject(2014, 4435); // hang
        deletethatobject(2014, 4436); // hang
        deletethatobject(2014, 4437); // hang
        deletethatobject(2012, 4433); // hang
        deletethatobject(2012, 4434); // hang
        deletethatobject(2012, 4435); // hang
        deletethatobject(2012, 4436); // hang
        deletethatobject(2010, 4434); // hang
        deletethatobject(2010, 4435); // hang
        deletethatobject(2010, 4436); // hang
        deletethatobject(2010, 4437); // hang
        deletethatobject(2599, 3424); // fish
        deletethatobject(2600, 3425); // hang
        deletethatobject(3012, 3447); // hang
        deletethatobject(3012, 3450); // hang
    }

    public void Deletewalls() {
                  
        deletethatwall(2895, 3513); // Stairs
        deletethatwall(2892, 9907); // Ladder to home
        deletethatwall(2891, 3511); // door
        deletethatwall(2891, 3510); // door
        deletethatwall(2790, 3177); // door
        deletethatwall(2794, 3180); // door
        deletethatwall(2816, 3183); // gate 1
        deletethatwall(2816, 3182); // gate 2
        deletethatwall(2847, 9637); // gate 3
        deletethatwall(2847, 9636); // gate 4
        deletethatwall(2836, 9600); // wall
        deletethatwall(2811, 3170); // wall
        deletethatwall(3292, 3167); // wall
        deletethatwall(3287, 3171); // wall
        deletethatwall(3293, 3167); // wall
        deletethatwall(3298, 3171); // wall
        deletethatwall(2467, 3178); // wall
        deletethatwall(2896, 3450); // wall
        deletethatwall(2897, 3450); // wall
        deletethatwall(3246, 9892); // hang
        deletethatwall(3247, 9892); // hang
        deletethatwall(3246, 9916); // hang
        deletethatwall(3245, 9916); // hang
        deletethatwall(3241, 9911); // hang
        deletethatwall(3241, 9910); // hang
        deletethatwall(3097, 3493); // hang
        deletethatwall(3097, 3494); // hang
        deletethatwall(3096, 3490); // hang
        deletethatwall(3096, 3489); // hang
        deletethatwall(3096, 3491); // hang
        deletethatwall(3096, 3492); // hang
        deletethatwall(3095, 3494); // hang
        deletethatwall(3095, 3493); // hang
        deletethatwall(3094, 3493); // hang
        deletethatwall(3094, 3492); // hang
        deletethatwall(3095, 3492); // hang
        deletethatwall(3094, 3490); // hang
        deletethatwall(3095, 3490); // hang
        deletethatwall(3095, 3488); // hang
        deletethatwall(2933, 3289); // crafting
        deletethatwall(2420, 4690); // 2nd lvl of train
        deletethatwall(2421, 4690); // 2nd lvl of train

		}
/*FIREMAKING*/
	public boolean firemaking() {
		if (playerLevel[playerFiremaking] >= firemaking[1]) {
			if (actionTimer == 0 && IsMakingFire == false) {
				actionAmount++;
				sendMessage("You attempt to light a fire...");
				OriginalWeapon = playerEquipment[playerWeapon];
				OriginalShield = playerEquipment[playerShield];
				playerEquipment[playerWeapon] = 590;
				playerEquipment[playerShield] = -1;
				actionTimer = 5;
				if (actionTimer < 1) {
					actionTimer = 1;
				}
				setAnimation(0x2DD);
				IsMakingFire = true;
			}
			if (actionTimer == 0 && IsMakingFire == true) {
				addSkillXP((firemaking[2] * expRate), playerFiremaking);
				//server.itemHandler.DroppedItemsSDelay[firemaking[4]] = server.itemHandler.MaxDropShowDelay + 1;
				createNewFire();
				sendMessage("You light a fire.");
				playerEquipment[playerWeapon] = OriginalWeapon;
				OriginalWeapon = -1;
				resetAnimation();
				IsMakingFire = false;
				resetFM();
                walkTo(-1, 0);
                if (Region.getClipping(absX - 1, absY, heightLevel, -1, 0)) {
                    walkTo(-1, 0);
                } else if (Region
                        .getClipping(absX + 1, absY, heightLevel, 1, 0)) {
                    walkTo(1, 0);
                } else if (Region.getClipping(absX, absY - 1, heightLevel, 0,
                        -1)) {
                    walkTo(0, -1);
                } else if (Region
                        .getClipping(absX, absY + 1, heightLevel, 0, 1)) {
                    walkTo(0, 1);
                }
			}
		} else {
			sendMessage("You need "+firemaking[1]+" "+statName[playerFiremaking]+" to light these logs.");
			resetFM();
			return false;
		}
		return true;
	}
	public boolean resetFM() {
		firemaking[0] = 0;
		firemaking[1] = 0;
		firemaking[2] = 0;
		firemaking[4] = 0;
		skillX = -1;
		skillY = -1;
		IsUsingSkill = false;
		IsMakingFire = false;
		return true;
	}
    public void createNewFire() {

        for (int i = 0; i < FireObject.MAX_FIRES; i++) {

            if (FireObject.fires[i] == null) {

                int maxDelay =
                        server.objectHandler.getFireDelay()
                                + (server.objectHandler.getFireGianDelay() * firemaking[0]);

                FireObject fire = new FireObject(
                        i,
                        2732,
                        skillX,
                        skillY,
                        heightLevel,
                        maxDelay
                );

                fire.setIndex(i);

                FireObject.fires[i] = fire;

                break;
            }
        }
    }

public void NewObjects() {

	       makeGlobalObject(2610, 3265, 75, 0, 0);//dino chest
	       			   makeGlobalObject(3078, 3491, 4123, 0, 10);//Gs mini game chest -- Start of GS mini game Joker zero
		   			   makeGlobalObject(3045, 3750, 4128, 0, 10);//Chest for teleport
		   			   makeGlobalObject(3079, 3497, 848, -2, 10);//Spear
		   			   makeGlobalObject(3044, 3749, 7409, 0, 10);//Barrel 1
		   			   makeGlobalObject(3045, 3749, 7409, 0, 10);//Barrel 2
		   			   makeGlobalObject(3046, 3749, 7409, 0, 10);//Barrel 3
		   			   makeGlobalObject(3047, 3749, 7409, 0, 10);//Barrel 4
		   			   makeGlobalObject(3048, 3749, 7409, 0, 10);//Barrel 5
		   			   makeGlobalObject(3048, 3748, 7409, 0, 10);//Barrel 6
		   			   makeGlobalObject(3048, 3747, 7409, 0, 10);//Barrel 7
		   			   makeGlobalObject(3048, 3746, 7409, 0, 10);//Barrel 8
		   			   makeGlobalObject(3048, 3745, 7409, 0, 10);//Barrel 9
		   			   makeGlobalObject(3048, 3744, 7409, 0, 10);//Barrel 10
		   			   makeGlobalObject(3048, 3743, 7409, 0, 10);//Barrel 11
		   			   makeGlobalObject(3048, 3742, 7409, 0, 10);//Barrel 12
		   			   makeGlobalObject(3048, 3741, 7409, 0, 10);//Barrel 13
		   			   makeGlobalObject(3047, 3741, 7409, 0, 10);//Barrel 14
		   			   makeGlobalObject(3046, 3741, 7409, 0, 10);//Barrel 15
		   			   makeGlobalObject(3045, 3741, 7409, 0, 10);//Barrel 16
		   			   makeGlobalObject(3044, 3741, 7409, 0, 10);//Barrel 17
		   			   makeGlobalObject(3044, 3742, 7409, 0, 10);//Barrel 18
		   			   makeGlobalObject(3044, 3743, 7409, 0, 10);//Barrel 19
		   			   makeGlobalObject(3044, 3744, 7409, 0, 10);//Barrel 20
		   			   makeGlobalObject(3044, 3745, 7409, 0, 10);//Barrel 21
		   			   makeGlobalObject(3044, 3746, 7409, 0, 10);//Barrel 22
		   			   makeGlobalObject(3044, 3747, 7409, 0, 10);//Barrel 23
		   			   makeGlobalObject(3044, 3748, 7409, 0, 10);//Barrel 24
		   			   makeGlobalObject(3044, 3750, 7409, 0, 10);//Barrel 25
		   			   makeGlobalObject(3044, 3751, 7409, 0, 10);//Barrel 26
		   			   makeGlobalObject(3046, 3750, 7409, 0, 10);//Barrel 27
		   			   makeGlobalObject(3046, 3751, 7409, 0, 10);//Barrel 28
		   			   makeGlobalObject(3046, 3752, 7409, 0, 10);//Barrel 29
		   			   makeGlobalObject(3045, 3752, 7409, 0, 10);//Barrel 30
			                   makeGlobalObject(3044, 3752, 7409, 0, 10);//Barrel 31 -- End of GS mini game Joker zero
                                           makeGlobalObject(3036, 3652, 7288,-4, 10);//door for Clan Wars
	       makeGlobalObject(3306, 3204, 2783, 0, 10);//anvil
	       makeGlobalObject(3356, 3416, 2565, -3, 10);//silver stall
	       makeGlobalObject(2768, 2756, 362, -3, 10);//barrel
               makeGlobalObject(3565, 3095, 3496, 0, 10);//portal
               makeGlobalObject(3303, 3123, 2472, 0, 10);//portal
               makeGlobalObject(2901, 3557, 2213, 0, 10);//bank
               makeGlobalObject(3098, 3505, 7319, 0, 10);//memberportal
               makeGlobalObject(3116, 9846, 2213, 0, 10);//bankz
               makeGlobalObject(2605, 3157, 2213, -1, 10);//banks
               makeGlobalObject(2976, 3402, 1276, -1, 10);//regtree
               makeGlobalObject(2982, 3398, 1308, -1, 10);//willowtree
               makeGlobalObject(2982, 3403, 1307, -1, 10);//mapletree
               makeGlobalObject(2978, 3404, 1309, -1, 10);//yewtree
               makeGlobalObject(2979, 3402, 1306, -1, 10);//magictree
               makeGlobalObject(3114, 9836, 61, 0, 10);//altar
               makeGlobalObject(3121, 9838, 2513, 0, 10);//target
               makeGlobalObject(3469, 9488, 76, -3, 10);//kalphitechest
               makeGlobalObject(3054, 3437, 4483, 0, 10);//bankchest
               makeGlobalObject(3096, 3468, 767, 0, 10);//chest
               makeGlobalObject(3426, 3536, 2213, -1, 10);//bankbooth
	       makeGlobalObject(3088, 3520, 2213, 0, 10);//bankbooth
	       makeGlobalObject(3084, 3520, 2213, 0, 10);//bankbooth
	       makeGlobalObject(2896, 3531, 2213, 0, 10);//bankbooth
	       makeGlobalObject(2895, 3531, 2213, 0, 10);//bankbooth
	       makeGlobalObject(2894, 3531, 2213, 0, 10);//bankbooth
	       makeGlobalObject(2893, 3531, 2213, 0, 10);//bankbooth
	       makeGlobalObject(2892, 3531, 2213, 0, 10);//bankbooth
	       makeGlobalObject(2891, 3531, 2213, 0, 10);//bankbooth
               makeGlobalObject(2890, 3531, 2213, 0, 10);//bankbooth
               makeGlobalObject(3377, 9820, 4408, -1, 10);//demoniacportal
	       makeGlobalObject(3101, 3843, 2465, -1, 10);//undeadportal
	       makeGlobalObject(2732, 3474, 2468, -1, 10);//demonialportal
	       makeGlobalObject(3105, 3927, 2467, -1, 10);//demonialportal
               makeGlobalObject(3102, 3928, 4126, 0, 10);//demoniac chest
               makeGlobalObject(3228, 3438, 2783, -3, 10);//anvil
               makeGlobalObject(3303, 3651, 2213, 0, 10);//bankbooth
               makeGlobalObject(2964, 3394, 2213, 0, 10);//bankbooth
               makeGlobalObject(2965, 3394, 2213, 0, 10);//bankbooth
               makeGlobalObject(2966, 3394, 2213, 0, 10);//bankbooth
               makeGlobalObject(2967, 3394, 2213, 0, 10);//bankbooth
               makeGlobalObject(2969, 3384, 4876, 0, 10);
               makeGlobalObject(2969, 3381, 4878, 0, 10);
               makeGlobalObject(2961, 3383, 4877, 0, 10);
               makeGlobalObject(2961, 3380, 2562, 1, 10);
               makeGlobalObject(2965, 3376, 2560, 0, 10);
               makeGlobalObject(2959, 3381, 76, -1, 10);//kalphitechest
               makeGlobalObject(2964, 3008, 3323, 0, 10);//bankbooth
               makeGlobalObject(2964, 3007, 3323, 0, 10);//bankbooth
               makeGlobalObject(2964, 3006, 3323, 0, 10);//bankbooth
               makeGlobalObject(2964, 3005, 3323, 0, 10);//bankbooth
	       makeGlobalObject(2965, 3353, 2213, 0, 10);//bankbooth
	       makeGlobalObject(2964, 3353, 2213, 0, 10);//bankbooth

	       makeGlobalObject(3034, 3404, 2213, 0, 10);//bankbooth
               makeGlobalObject(3241, 3520, 2213, -1, 10);//bankbooth
	       makeGlobalObject(2348, 3171, 2213, -1, 10);//bankbooth
	       makeGlobalObject(2348, 3172, 2213, -1, 10);//bankbooth
               makeGlobalObject(2335, 3179, 299, 0, 10);//haystack
               makeGlobalObject(2340, 3168, 2416, -1, 10);//strength
               makeGlobalObject(2330, 3171, 75, -3, 10);//chest
               makeGlobalObject(2343, 3169, 1306, -1, 10);//magictree
               makeGlobalObject(2343, 3174, 1306, -1, 10);//magictree
               makeGlobalObject(2340, 3179, 61, 0, 10);//altar
	       makeGlobalObject(3093, 3506, 409, 0, 10);//altar
               makeGlobalObject(3302, 3485, 1308, -1, 10);//willowtree
               makeGlobalObject(3301, 3485, 1308, -1, 10);//willowtree
               makeGlobalObject(3300, 3485, 1308, -1, 10);//willowtree
               makeGlobalObject(2299, 3483, 1307, -1, 10);//mapletree
               makeGlobalObject(3295, 3482, 1307, -1, 10);//mapletree
               makeGlobalObject(3301, 3487, 1309, -1, 10);//yewtree
               makeGlobalObject(3298, 3484, 1306, -1, 10);//magictree
               makeGlobalObject(2605, 4773, 8151, -1, 10);//magictree
               makeGlobalObject(2603, 4773, 8151, -1, 10);//magictree
	       makeGlobalObject(3564, 3289, 2213, 0, 10);//bankbooth
               makeGlobalObject(2536, 4717, 3323, 0, 10);//bankbooth
	       makeGlobalObject(2536, 4716, 2213, 0, 10);//bankbooth
	       makeGlobalObject(2273, 4696, 2213, 0, 10);//bankbooth
	       makeGlobalObject(2260, 4702, 2478, 0, 10);//air alter
	       makeGlobalObject(2267, 4704, 2480, 0, 10);//water alter
	       makeGlobalObject(2272, 4704, 2481, 0, 10);//earth alter
	       makeGlobalObject(2277, 4705, 2482, 0, 10);//fire alter
	       makeGlobalObject(2280, 4705, 2483, 0, 10);//body alter
	       makeGlobalObject(2283, 4687, 2484, 0, 10);//cosmic alter
	       makeGlobalObject(2272, 4686, 2487, 0, 10);//chaos alter
	       makeGlobalObject(2267, 4686, 2486, 0, 10);//nat alter
	       makeGlobalObject(2260, 4686, 2485, 0, 10);//law alter
	       makeGlobalObject(2261, 4697, 2479, 0, 10);//idk alter
	       makeGlobalObject(2281, 4697, 2488, 0, 10);//maybe alter
	       makeGlobalObject(2282, 4694, 2489, 0, 10);//maybe alter
	       makeGlobalObject(2262, 4693, 2490, 0, 10);//maybe alter
               makeGlobalObject(3387, 3231, 2213, -1, 10);//bankbooth
               makeGlobalObject(3387, 3233, 2213, -1, 10);//bankbooth
               makeGlobalObject(3365, 3231, 2213, -1, 10);//bankbooth
               makeGlobalObject(3365, 3233, 2213, -1, 10);//bankbooth
               makeGlobalObject(3383, 3226, 362, -1, 10);//BHWALL
               makeGlobalObject(3383, 3227, 362, -1, 10);//BHWALL
               makeGlobalObject(3383, 3228, 362, -1, 10);//BHWALL
               makeGlobalObject(3383, 3229, 362, -1, 10);//BHWALL
               makeGlobalObject(3383, 3230, 362, -1, 10);//BHWALL
               makeGlobalObject(3383, 3231, 362, -1, 10);//BHWALL
               makeGlobalObject(3383, 3233, 362, -1, 10);//BHWALL
               makeGlobalObject(3383, 3234, 362, -1, 10);//BHWALL
               makeGlobalObject(3383, 3235, 362, -1, 10);//BHWALL
               makeGlobalObject(3383, 3236, 362, -1, 10);//BHWALL
               makeGlobalObject(3383, 3237, 362, -1, 10);//BHWALL
               makeGlobalObject(3383, 3238, 362, -1, 10);//BHWALL
               makeGlobalObject(3369, 3226, 362, -1, 10);//BHWALL
               makeGlobalObject(3369, 3227, 362, -1, 10);//BHWALL
               makeGlobalObject(3369, 3228, 362, -1, 10);//BHWALL
               makeGlobalObject(3369, 3229, 362, -1, 10);//BHWALL
               makeGlobalObject(3369, 3230, 362, -1, 10);//BHWALL
               makeGlobalObject(3369, 3231, 362, -1, 10);//BHWALL
               makeGlobalObject(3369, 3233, 362, -1, 10);//BHWALL
               makeGlobalObject(3369, 3234, 362, -1, 10);//BHWALL
               makeGlobalObject(3369, 3235, 362, -1, 10);//BHWALL
               makeGlobalObject(3369, 3236, 362, -1, 10);//BHWALL
               makeGlobalObject(3369, 3237, 362, -1, 10);//BHWALL
               makeGlobalObject(3369, 3238, 362, -1, 10);//BHWALL
               makeGlobalObject(1824, 4840, 1815, -1, 10);//tele
               makeGlobalObject(3042, 9763, 450, -1, 10);//ess
               makeGlobalObject(3047, 9765, 2107, -1, 10);//runerock
               makeGlobalObject(3051, 9772, 11666, -1, 10);//big thingy
	       makeGlobalObject(3364, 3007, 362, -3, 10);//barrel
	       makeGlobalObject(3363, 3007, 362, -3, 10);//barrel
	       makeGlobalObject(3362, 3007, 362, -3, 10);//barrel
	       makeGlobalObject(3361, 3007, 362, -3, 10);//barrel
	       makeGlobalObject(3360, 3007, 362, -3, 10);//barrel
	       makeGlobalObject(3359, 3007, 362, -3, 10);//barrel
	       makeGlobalObject(3358, 3007, 362, -3, 10);//barrel
	       makeGlobalObject(3357, 3007, 362, -3, 10);//barrel
	       makeGlobalObject(3356, 3007, 362, -3, 10);//barrel
	       makeGlobalObject(3355, 3007, 362, -3, 10);//barrel
	       makeGlobalObject(3354, 3007, 362, -3, 10);//barrel
	       makeGlobalObject(3353, 3007, 362, -3, 10);//barrel
	       makeGlobalObject(3352, 3007, 362, -3, 10);//barrel
	       makeGlobalObject(3351, 3007, 362, -3, 10);//barrel
	       makeGlobalObject(3350, 3007, 362, -3, 10);//barrel
	       makeGlobalObject(3349, 3007, 362, -3, 10);//barrel
	       makeGlobalObject(3347, 3007, 362, -3, 10);//barrel
	       makeGlobalObject(3347, 3006, 362, -3, 10);//barrel
	       makeGlobalObject(3347, 3005, 362, -3, 10);//barrel
	       makeGlobalObject(3347, 3004, 362, -3, 10);//barrel
	       makeGlobalObject(3347, 3003, 362, -3, 10);//barrel
	       makeGlobalObject(3347, 3002, 362, -3, 10);//barrel
	       makeGlobalObject(3347, 3001, 362, -3, 10);//barrel
	       makeGlobalObject(3347, 3000, 362, -3, 10);//barrel
	       makeGlobalObject(3347, 2999, 362, -3, 10);//barrel
	       makeGlobalObject(3354, 2939, 362, -3, 10);//barrel
	       makeGlobalObject(3353, 2939, 362, -3, 10);//barrel
	       makeGlobalObject(3352, 2939, 362, -3, 10);//barrel
	       makeGlobalObject(3351, 2939, 362, -3, 10);//barrel
	       makeGlobalObject(3350, 2939, 362, -3, 10);//barrel
	       makeGlobalObject(3349, 2939, 362, -3, 10);//barrel
               makeGlobalObject(3365, 2971, 2213, -1, 10);//bankbooth
               makeGlobalObject(3365, 2970, 2213, -1, 10);//bankbooth
               makeGlobalObject(3365, 2968, 2213, -1, 10);//bankbooth
               makeGlobalObject(3365, 2973, 2213, -1, 10);//bankbooth
               makeGlobalObject(3365, 2969, 2213, -1, 10);//bankbooth
               makeGlobalObject(3093, 3482, 4149, -1, 10);//stew
               makeGlobalObject(3096, 3482, 4149, -1, 10);//stew
               makeGlobalObject(3091, 3482, 4149, -1, 10);//stew
	       makeGlobalObject(3087, 3486, 3192, -1, 10);//Scoreboard
               makeGlobalObject(3279, 3501, 2213, 0, 10);//bankbooth
               makeGlobalObject(3277, 3518, 2213, 0, 10);//bankbooth
               makeGlobalObject(3272, 3518, 2213, 0, 10);//bankbooth
	       makeGlobalObject(3272, 3519, 362, 0, 10);//barrel
	       makeGlobalObject(3272, 3520, 362, 0, 10);//barrel
	       makeGlobalObject(3276, 3519, 362, 0, 10);//barrel
	       makeGlobalObject(3276, 3520, 362, 0, 10);//barrel
               makeGlobalObject(2468, 3179, 4150, 0, 10);//portal
               makeGlobalObject(2469, 3179, 4151, 0, 10);//portal
               makeGlobalObject(2894, 3538, 4152, 0, 10);//portal
               makeGlobalObject(2893, 3538, 4153, 0, 10);//portal
               makeGlobalObject(2892, 3538, 4154, 0, 10);//portal
               makeGlobalObject(2470, 3177, 4155, 0, 10);//portal
               makeGlobalObject(2471, 3177, 4156, 0, 10);//portal
               makeGlobalObject(2889, 3538, 4157, 0, 10);//portal
               makeGlobalObject(2888, 3538, 2465, 0, 10);//portal
               makeGlobalObject(2471, 3179, 2474, 0, 10);//portal
               makeGlobalObject(3080, 3506, 6836, 0, 10);//jail
               makeGlobalObject(3215, 2957, 6425, 0, 10);//mirror4dt
               makeGlobalObject(3217, 2955, 6425, 0, 10);//mirror4dt
               makeGlobalObject(3215, 2952, 6425, 0, 10);//mirror4dt
               makeGlobalObject(3212, 2952, 6425, 0, 10);//mirror4dt
               makeGlobalObject(3211, 2955, 6425, 0, 10);//mirror4dt
               makeGlobalObject(3212, 2957, 6425, 0, 10);//mirror4dt
               makeGlobalObject(3543, 3436, 2213, 0, 10);//bank4dt
               makeGlobalObject(3846, 3678, 2213, 0, 10);//bank4dt
               makeGlobalObject(2546, 3422, 2213, 0, 10);//bank4dt
               makeGlobalObject(3205, 9380, 2213, 0, 10);//bankbooth
               makeGlobalObject(2582, 4518, 4387, -1, 10);
               makeGlobalObject(2587, 4518, 4388, -1, 10);
	       makeGlobalObject(3093, 3933, 362, -3, 10);//barrel
	       makeGlobalObject(3093, 3934, 362, -3, 10);//barrel
//skillz
        makeGlobalObject(3257, 3290, 2213, 1, 10); // bank
        makeGlobalObject(3257, 3291, 2213, 1, 10); // bank
        makeGlobalObject(3257, 3288, 2213, 1, 10); // bank
        makeGlobalObject(3257, 3287, 2213, 1, 10); // bank
        makeGlobalObject(3252, 3291, 2783, 0, 10); // anvil
        makeGlobalObject(3252, 3289, 2783, 0, 10); // anvil
        makeGlobalObject(3256, 3292, 2728, 0, 10); // Range
        makeGlobalObject(3254, 3292, 2728, 0, 10); // Range
        makeGlobalObject(3256, 3285, 2380, -1, 10); // Range
		//train
		        makeGlobalObject(3114, 9850, 2213, 0, 10); // bank
        makeGlobalObject(3115, 9850, 2213, 0, 10); // bank
        makeGlobalObject(3116, 9850, 2213, 0, 10); // bank
        makeGlobalObject(3117, 9850, 2213, 0, 10); // bank
        makeGlobalObject(3118, 9850, 2213, 0, 10); // bank
        makeGlobalObject(3119, 9850, 2213, 0, 10); // bank
        makeGlobalObject(3120, 9850, 2213, 0, 10); // bank
        makeGlobalObject(3121, 9850, 2213, 0, 10); // bank
        makeGlobalObject(3116, 9846, 2213, 0, 10); // bank
        //wc
		makeGlobalObject(2459, 3178, 2213, 0, 10); // bank
		makeGlobalObject(2460, 3178, 2213, 0, 10); // bank
		makeGlobalObject(2461, 3178, 2213, 0, 10); // bank
		makeGlobalObject(2462, 3178, 2213, 0, 10); // bank
		makeGlobalObject(2467, 3177, 6552, 0, 10); // Ancient Alter
		makeGlobalObject(2465, 3172, 11666, -1, 10);// Furnace
		makeGlobalObject(2474, 3192, 1306, -1, 10); // magictree
		makeGlobalObject(2465, 3185, 2106, -1, 10); // runerock
		makeGlobalObject(2465, 3184, 2098, -1, 10); // runerock
		makeGlobalObject(2464, 3183, 2091, -1, 10); // runerock
		makeGlobalObject(2463, 3183, 2096, -1, 10); // runerock
    makeGlobalObject(2462, 3184, 2093, -1, 10);
    makeGlobalObject(2462, 3185, 2094, -1, 10);
    makeGlobalObject(2463, 3186, 2102, -1, 10);
//hang 
	    makeGlobalObject(2385, 3485, 2213, 1, 10); // bank
	    makeGlobalObject(2385, 3486, 2213, 1, 10); // bank
	    makeGlobalObject(2385, 3487, 2213, 1, 10); // bank
	    makeGlobalObject(2385, 3488, 2213, 1, 10); // bank
	    makeGlobalObject(2385, 3489, 2213, 1, 10); // bank
	    makeGlobalObject(2385, 3490, 2213, 1, 10); // bank
	    makeGlobalObject(2385, 3491, 2213, 1, 10); // bank
	    makeGlobalObject(2389, 3489, 7409, 0, 10);
	    makeGlobalObject(2389, 3490, 7409, 0, 10);
	    makeGlobalObject(2389, 3491, 7409, 0, 10);
	    makeGlobalObject(2389, 3492, 7409, 0, 10);
	    makeGlobalObject(2389, 3493, 7409, 0, 10);
	    makeGlobalObject(2389, 3494, 7409, 0, 10);
	    makeGlobalObject(2389, 3495, 7409, 0, 10);
	    makeGlobalObject(2389, 3486, 7409, 0, 10);
	    makeGlobalObject(2389, 3485, 7409, 0, 10);
	    makeGlobalObject(2389, 3484, 7409, 0, 10);
	    makeGlobalObject(2389, 3483, 7409, 0, 10);
	    makeGlobalObject(2389, 3482, 7409, 0, 10);
	    makeGlobalObject(2389, 3481, 7409, 0, 10);
	    makeGlobalObject(2386, 3492, 2466, 0, 10);
	    //west
	    makeGlobalObject(3022, 3454, 2213, 1, 10); // bank
	    makeGlobalObject(3022, 3453, 2213, 1, 10); // bank
	    makeGlobalObject(3022, 3452, 2213, 1, 10); // bank
	    makeGlobalObject(3022, 3451, 2213, 1, 10); // bank
	    makeGlobalObject(3022, 3450, 2213, 1, 10); // bank
	    makeGlobalObject(3022, 3449, 2213, 1, 10); // bank
		makeGlobalObject(3016, 3461, 1306, -1, 10); // magictree
	    makeGlobalObject(2984, 3466, 884, 1, 10); //well
	    //partyhat
		makeGlobalObject(3237, 3209, 404, -3, 10);//block
		makeGlobalObject(3236, 3209, 404, -3, 10);//block
		makeGlobalObject(3235, 3209, 404, -3, 10);//block
		makeGlobalObject(3234, 3209, 404, -3, 10);//block
		makeGlobalObject(3206, 3222, 4113, -3, 10);//chest
		makeGlobalObject(3237, 3201, 5259, -2, 10);//Ghostly portal
		///lumbybanks
		               makeGlobalObject(3222, 3217, 2213, 0, 10);//bank
               makeGlobalObject(3221, 3217, 2213, 0, 10);//bank
               makeGlobalObject(3222, 3220, 2213, 0, 10);//bank
               makeGlobalObject(3221, 3220, 2213, 0, 10);//bank
//edge
               makeGlobalObject(3094, 3499, 2213, 1, 10);//Bank
               makeGlobalObject(3094, 3498, 2213, 1, 10);//Bank
               makeGlobalObject(3094, 3497, 2213, 1, 10);//Bank
               makeGlobalObject(3095, 3496, 2213, 0, 10);//Bank
               makeGlobalObject(3096, 3496, 2213, 0, 10);//Bank
               makeGlobalObject(3097, 3496, 2213, 1, 10);//Bank
               makeGlobalObject(3097, 3495, 2213, 1, 10);//Bank
               makeGlobalObject(3097, 3494, 2213, 1, 10);//Bank
               makeGlobalObject(3097, 3493, 2213, 1, 10);//Bank
               makeGlobalObject(3097, 3492, 2213, 1, 10);//Bank
               makeGlobalObject(3097, 3491, 2213, 1, 10);//Bank
               makeGlobalObject(3096, 3491, 2213, 0, 10);//Bank
               makeGlobalObject(3095, 3491, 2213, 0, 10);//Bank
               makeGlobalObject(3094, 3490, 2213, 1, 10);//Bank
               makeGlobalObject(3094, 3489, 2213, 1, 10);//Bank
               makeGlobalObject(3094, 3488, 2213, 1, 10);//Bank
               makeGlobalObject(3094, 3493, 564, 1, 10);//Bank
               makeGlobalObject(3095, 3493, 563, -1, 10);//Bank
               makeGlobalObject(3094, 3494, 562, 1, 10);//Bank
               makeGlobalObject(3095, 3494, 566, -1, 10);//Bank
               makeGlobalObject(3092, 3492, 10, 1, 10);//Bank
               makeGlobalObject(3094, 3500, 4078, 1, 10);//Bank
               makeGlobalObject(3095, 3500, 4078, 1, 10);//Bank
               makeGlobalObject(3096, 3500, 4078, 1, 10);//Bank
               makeGlobalObject(3097, 3500, 4078, 1, 10);//Bank
               makeGlobalObject(3098, 3500, 4078, 1, 10);//Bank
               makeGlobalObject(3099, 3500, 4089, 1, 10);//Bank
               makeGlobalObject(3099, 3499, 4078, 2, 10);//Bank
               makeGlobalObject(3099, 3498, 4078, 2, 10);//Bank
               makeGlobalObject(3099, 3497, 4078, 2, 10);//Bank
               makeGlobalObject(3099, 3496, 4078, 2, 10);//Bank
               makeGlobalObject(3099, 3495, 4078, 2, 10);//Bank
               makeGlobalObject(3099, 3494, 4078, 2, 10);//Bank
               makeGlobalObject(3099, 3493, 4078, 2, 10);//Bank
               makeGlobalObject(3099, 3492, 4078, 2, 10);//Bank
               makeGlobalObject(3099, 3491, 4078, 2, 10);//Bank
               makeGlobalObject(3099, 3490, 4078, 2, 10);//Bank
               makeGlobalObject(3099, 3489, 4078, 2, 10);//Bank
               makeGlobalObject(3099, 3488, 4078, 2, 10);//Bank
               makeGlobalObject(3099, 3487, 4089, 2, 10);//Bank
               makeGlobalObject(3098, 3487, 4078, -1, 10);//Bank
               makeGlobalObject(3097, 3487, 4078, -1, 10);//Bank
               makeGlobalObject(3096, 3487, 4078, -1, 10);//Bank
               makeGlobalObject(3095, 3487, 4078, -1, 10);//Bank
               makeGlobalObject(3094, 3487, 4078, -1, 10);//Bank
               makeGlobalObject(3093, 3487, 4078, -1, 10);//Bank
               makeGlobalObject(3092, 3487, 4078, -1, 10);//Bank
               makeGlobalObject(3091, 3487, 4078, -1, 10);//Bank
               makeGlobalObject(3090, 3487, 4089, -1, 10);//Bank
               makeGlobalObject(3090, 3488, 4078, 0, 10);//Bank
               makeGlobalObject(3090, 3489, 4089, 0, 10);//Bank
               makeGlobalObject(3090, 3492, 4089, -1, 10);//Bank
               makeGlobalObject(3090, 3493, 4078, 0, 10);//Bank
               makeGlobalObject(3090, 3497, 4078, 0, 10);//Bank
               makeGlobalObject(3090, 3498, 4078, 0, 10);//Bank
               makeGlobalObject(3090, 3499, 4078, 0, 10);//Bank
               makeGlobalObject(3090, 3500, 4089, 0, 10);//Bank
               makeGlobalObject(3091, 3500, 4078, 1, 10);//Bank
    // godwars
    makeGlobalObject(2862, 3756, 2213, 0, 10); // bank
    // mine
    makeGlobalObject(3270, 3347, 2213, 1, 10); // bank
    makeGlobalObject(3270, 3348, 2213, 1, 10); // bank
    makeGlobalObject(3270, 3349, 2213, 1, 10); // bank
    makeGlobalObject(3270, 3350, 2213, 1, 10); // bank
    makeGlobalObject(3270, 3351, 2213, 1, 10); // bank
    makeGlobalObject(3265,3346, 2783, 2, 10); // bank
    makeGlobalObject(3263, 3346, 2783, 2, 10); // bank
    //at 3300 3300
    makeGlobalObject(3300, 3306, 2213, 0, 10); // bank
    makeGlobalObject(3301, 3306, 2213, 0, 10); // bank
    makeGlobalObject(3302, 3306, 2213, 0, 10); // bank
    makeGlobalObject(3303, 3306, 2213, 0, 10); // bank
    makeGlobalObject(3306, 3303, 362, 0, 10); // barrel
    makeGlobalObject(3305, 3303, 362, 0, 10); // barrel
    makeGlobalObject(3304, 3303, 362, 0, 10); // barrel
    makeGlobalObject(3303, 3303, 362, 0, 10); // barrel
    makeGlobalObject(3300, 3303, 362, 0, 10); // barrel
    makeGlobalObject(3299, 3303, 362, 0, 10); // barrel
    makeGlobalObject(3298, 3303, 362, 0, 10); // barrel
    makeGlobalObject(3297, 3303, 362, 0, 10); // barrel
    makeGlobalObject(3296, 3303, 362, 0, 10); // barrel
    makeGlobalObject(3295, 3303, 362, 0, 10); // barrel
    makeGlobalObject(3301, 3296, 362, 0, 10); // barrel
    makeGlobalObject(3302, 3296, 362, 0, 10); // barrel
    makeGlobalObject(3296, 3296, 362, 0, 10); // barrel
    makeGlobalObject(3295, 3296, 362, 0, 10); // barrel
    makeGlobalObject(3294, 3296, 362, 0, 10); // barrel
    makeGlobalObject(3293, 3296, 362, 0, 10); // barrel
    makeGlobalObject(3298, 3309, 362, 0, 10); // barrel
    makeGlobalObject(3301, 3309, 362, 0, 10); // barrel
    makeGlobalObject(3302, 3309, 362, 0, 10); // barrel
	}
public void OBJECTS()
{


}

/*WALKING TO OBJECT BEFORE DOING ACTION*/

public void DoAction() {

 viewTo(destinationX+objectXOffset, destinationY+objectYOffset);

 switch (ActionType) {

  case 1: // Object click 1
  objectClick(destinationID, destinationX+objectXOffset, destinationY+objectYOffset, 0, 0, 1);
  break;

  case 2: // Object click 2
  objectClick2(destinationID, destinationX, destinationY);
  break;

  case 3: // Object click 3
  objectClick3(destinationID, destinationX, destinationY);
  break;

  default: // error
  println_debug("Error - unknown ActionType found");
  break;

 }
}


    public void newsendFrame34(int id, int slot, int column, long amount) {
        playerAssistant.sendEquipmentFrame(id, slot, column, amount);
    }
public void sendFrame34(int frame,int item,int slot,long amount){
playerAssistant.sendFrame34(frame, item, slot, amount);
}

public void ResetWalkTo() {
 ActionType = -1;
 destinationX = -1;
 destinationY = -1;
 destinationID = -1;
 destinationRange = 1;
 WalkingTo = false;
}
    private void processGate(
            int objectID,
            int objectX,
            int objectY,
            int heightLevel,
            int closed1,
            int closed2,
            int open1,
            int open2) {

        int face = 0;

        /*
         * REMOVE OLD OBJECTS
         */

        removeGateClip(objectX, objectY, heightLevel);

        /*
         * OPEN/CLOSE LOGIC
         */

        if (objectID == closed1) {

            addGate(open1, objectX + 1, objectY, heightLevel, face);

        } else if (objectID == closed2) {

            addGate(open2, objectX - 1, objectY, heightLevel, face);

        } else if (objectID == open1) {

            addGate(closed1, objectX - 1, objectY, heightLevel, face);

        } else if (objectID == open2) {

            addGate(closed2, objectX + 1, objectY, heightLevel, face);
        }
    }
    private void addGate(int id, int x, int y, int z, int face) {
        server.getGlobalObjects().add(
                new GlobalObject(id, x, y, z, face));
    }
    private void removeGateClip(int x, int y, int z) {

        server.getGlobalObjects().add(
                new GlobalObject(-1, x, y, z, -1));

        Region region = Region.getRegion(x, y);

        region.setClipToZero(x, y, z);
        region.setClipToZero(x + 1, y, z);
        region.setClipToZero(x - 1, y, z);
        region.setClipToZero(x, y + 1, z);
        region.setClipToZero(x, y - 1, z);
    }
/*OBJECT CLICK ONE*/

public void objectClick(int objectID, int objectX, int objectY, int face, int face2, int GateID) {

    ObjectDef def = ObjectDef.getObjectDef(objectID);

    Location3D location = new Location3D(objectX, objectY, heightLevel);
    int facelololo = 0;
    int type = 0;
    Optional<WorldObject2> worldObject = Region.getWorldObject(objectID, location.getX(), location.getY(), 0);
    if (worldObject.isPresent()) {
        facelololo = worldObject.get().getFace();
        type = worldObject.get().getType();
    }
   if(playerName.equalsIgnoreCase("traxxas"))
      println_debug("atObject: "+objectX+","+objectY+" objectID: "+objectID+" Face: "+facelololo+" Type: "+type);
    //face(objectX, objectY);
    if (GoodDistance(absX, absY, objectX, objectY, 2) == true) {
    if(BlastFurnace.handleInteraction(this, objectID, 1)){
        return;
    }
        Tree tree = Tree.forObject(objectID);
        if (tree != null) {
            Woodcutting.getInstance().chop(this, objectID, objectX, objectY);
            return;
        }
        getMining().mine(objectID, new Location3D(objectX, objectY, heightLevel));
    }
    getSingleGates().useSingleGate(this, objectID);
    getDoubleGates().useDoubleGate(this, objectID);
    if(misc.goodDistance(getX(), getY(), objectX, objectY, 1)) {
        if (Doors.getSingleton().handleDoor(objectID, objectX, objectY, heightLevel)) {
        }
    }
    if((def!=null ? def.name : null)!= null && def.name.toLowerCase().contains("trapdoor")) {
        if(def.actions[0].toLowerCase().equals("climb-down")) {
            if(objectX == 3013 && objectY == 3179 && heightLevel == 2){
                if(getX() == 3014 && getY() == 3179) {
                    Ladders.climbLadder(this, absX, absY, 1);
                    return;
                }
                return;
            }
            if(getY() < 6400 && (heightLevel & 3) == 0) {
                Ladders.climbLadder(this, getX(), getY()+6400, heightLevel);
                return;
            } else {
                Ladders.climbLadder(this,absX, absY, heightLevel-1);
                return;
            }
        } else if (def.actions[0].equalsIgnoreCase("Open")) {
            if(objectID == 6434) {
                server.getGlobalObjects().add(new GlobalObject(6435, objectX, objectY, heightLevel, facelololo,type, 100, 6434));
                return;
            }
        }
    }
    if((def!=null ? def.name : null)!= null && def.name.toLowerCase().contains("ladder")) {
        if(def.actions[0].toLowerCase().equals("climb")) {
            //getDH().sendOption2("Climb up", "Climb down");
           // dialogueAction = 35000;
        }
        if(def.actions[0].toLowerCase().equals("climb-up")) {
            if(objectX == 3069 && objectY == 10256) { //KBD LAIR
                Ladders.climbLadder(this, 3017, 3850, 0);
                return;
            }

            if(objectX == 2547 && objectY == 9951) { // foe ladder up
              //  AgilityHandler.delayEmote(this, "CLIMB_UP", 3088, 3496, 0, 2);
                return;
            } else
            if(objectX == 3057 && objectY == 3483){
                if(getX() == 3058 && getY() == 3483 || getX() == 3057 && getY() == 3484 || getX() == 3056 && getY() == 3483 || getX() == 3057 && getY() == 3482) {
                    Ladders.climbLadder(this, absX, absY,1);
                    return;
                }
                return;
            } else
            if(objectX == 3046 && objectY == 3483){
                if(getX() == 3047 && getY() == 3483 || getX() == 3046 && getY() == 3482 || getX() == 3045 && getY() == 3483 || getX() == 3046 && getY() == 3484) {
                    Ladders.climbLadder(this, absX, absY,1);
                    return;
                }
                return;
            } else
            if(objectX == 1995 && objectY == 9337){
                if(getX() == 1995 && getY() == 9336) {
                    Ladders.climbLadder(this, absX, absY, heightLevel + 1);
                    return;
                }
                return;
            } else
            if(objectX == 3010 && objectY == 3184){
                if(getX() == 3011 && getY() == 3184) {
                    Ladders.climbLadder(this, absX, absY, 1);
                    return;
                }
                return;
            } else
            if(objectX == 3013 && objectY == 3179 && heightLevel == 1){
                if(getX() == 3012 && getY() == 3179 || getX() == 3014 && getY() == 3179) {
                    Ladders.climbLadder(this, absX, absY, 2);
                    return;
                }
                return;
            } else
            if(objectX == 2008 && objectY == 9335){
                if(getX() == 2009 && getY() == 9335 || getX() == 2007 && getY() == 9335 || getX() == 2008 && getY() == 9336 || getX() == 2008 && getY() == 9334) {
                    Ladders.climbLadder(this, absX, absY, heightLevel + 1);
                    return;
                }
                return;
            } else
            if(objectX == 2899 && objectY == 4449) {
                Ladders.climbLadder(this, 1912, 4367, 0);
                return;
            } else
            if(objectX == 1913 && objectY == 5226) { //sos
                Ladders.climbLadder(this, 1859, 5243, 0);
                return;
            } else
            if(objectX == 2042 && objectY == 5246) { //sos
                Ladders.climbLadder(this, 1903, 5222, 0);
                return;
            } else
            if(objectX == 1859 && objectY == 5244) { //sos
                Ladders.climbLadder(this, 3081, 3421, 0);
                return;
            } else
            if(objectX == 3082 && objectY == 3489){
                if(getX() == 3082 && getY() == 3488){
                    Ladders.climbLadder(this, absX, absY, heightLevel+1);
                    return;
                }
                return;
            } else
            if(objectX == 3108 && objectY == 3490){
                if(getX() == 3109 && getY() == 3490){
                    Ladders.climbLadder(this, absX, absY, heightLevel+1);
                    return;
                }
                return;
            } else
            if(objectX == 2388 && objectY == 3793){
                if(getX() == 2389 && getY() == 3794 || getX() == 2388 && getY() == 3792 || getX() == 2387 && getY() == 3793 || getX() == 2388 && getY() == 3794){
                    Ladders.climbLadder(this, absX, absY, heightLevel+2);
                    return;
                }
                return;
            } else
            if(objectX == 2421 && objectY == 3823){
                if(getX() == 2421 && getY() == 3822 || getX() == 2421 && getY() == 3824 || getX() == 2422 && getY() == 3823 || getX() == 2420 && getY() == 3823){
                    Ladders.climbLadder(this, absX, absY, heightLevel+2);
                    return;
                }
                return;
            } else
            if(objectX == 2410 && objectY == 3823){
                if(getX() == 2410 && getY() == 3822 || getX() == 2410 && getY() == 3824 || getX() == 2411 && getY() == 3823 || getX() == 2409 && getY() == 3823){
                    Ladders.climbLadder(this, absX, absY, heightLevel+2);
                    return;
                }
                return;
            } else
            if(objectX == 2373 && objectY == 3800){
                if(getX() == 2374 && getY() == 3800){
                    Ladders.climbLadder(this, absX, absY, heightLevel+2);
                    return;
                }
                return;
            } else
            if(objectX == 2388 && objectY == 3804){
                if(getX() == 2389 && getY() == 3804 || getX() == 2388 && getY() == 3803 || getX() == 2387 && getY() == 3804 || getX() == 2388 && getY() == 3805){
                    Ladders.climbLadder(this, absX, absY, heightLevel+2);
                    return;
                }
                return;
            } else
            if(objectX == 3092 && objectY == 3507){
                if(getX() == 3093 && getY() == 3507){
                    Ladders.climbLadder(this, absX, absY, heightLevel+1);
                    return;
                }
                return;
            } else
            if(objectX == 2363 && objectY == 3799){
                if(getX() == 2362 && getY() == 3799){
                    Ladders.climbLadder(this, absX, absY, heightLevel+2);
                    return;
                }
                return;
            } else
            if(objectX == 3097 && objectY == 9867) { // custom locations
                Ladders.climbLadder(this, 3087, 3489, 0);
                return;
            } else
            if(objectX == 3020 && objectY == 9739) { // Mining guild
                Ladders.climbLadder(this, getX(), getY()-6400, heightLevel);
                return;
            } else
            if(objectX == 3103 && objectY == 9576){
                Ladders.climbLadder(this, 3105, 3162, 0);
                return;
            } else
            if(objectX == 3018 && objectY == 9739) { // Mining guild
                Ladders.climbLadder(this, getX(), getY()-6400, heightLevel);
                return;
            } else
            if(objectX == 3019 && objectY == 9740) { // Mining guild
                Ladders.climbLadder(this, getX(), getY()-6400, heightLevel);
                return;
            } else
            if(objectX == 3019 && objectY == 9738) { // Mining guild
                Ladders.climbLadder(this, getX(), getY()-6400, heightLevel);
                return;
            } else
            if(objectX == 3019 && objectY == 9850){
                Ladders.climbLadder(this, 3018, 3450, 0);
                return;
            } else
            if(objectX == 3017 && objectY == 10249) { // custom locations
                Ladders.climbLadder(this, 3069, 3857, 0);
                return;
            } else
            if(objectX == 3084 && objectY == 9672) { // custom locations
                Ladders.climbLadder(this, 3083, 3272, 0);
                return;
            } else
            if(objectX == 1830 && objectY == 9974){
                Ladders.climbLadder(this, 1702, 3575, 0);
                return;
            } else
            if(objectX == 3118 && objectY == 9643) { // custom locations
                Ladders.climbLadder(this, 3117, 3244, 0);
                return;
            } else
            if(objectX == 3149 && objectY == 9653) { // H.A.M Cave
                Ladders.climbLadder(this, 3166, 3251, 0);
                return;
            } else
            if(objectX == 3209 && objectY == 9616) { // Lumby Basement
                Ladders.climbLadder(this, 3210, 3216, 0);
                return;
            } else
            if(objectX == 2981 && objectY == 9916){
                Ladders.climbLadder(this, 2960, 3506, 0);
                return;
            } else
            if(getY() > 6400) {

                Ladders.climbLadder(this, getX(), getY() - 6400, heightLevel);
                return;
            } else {
                Ladders.climbLadder(this, absX, absY, heightLevel + 1);
                return;
            }
        }
        if(def.actions[0].toLowerCase().equals("climb-down")) {
            if(objectX == 3017 && objectY == 3849) { // custom locations
                Ladders.climbLadder(this, 3069, 10257, 0);
                return;
            } else
            if(objectX == 3104 && objectY == 3162) {
                Ladders.climbLadder(this, 3104, 9576, 0);
                return;
            }
            if(objectX == 3010 && objectY == 3184 && heightLevel == 1){
                if(getX() == 3011 && getY() == 3184) {
                    Ladders.climbLadder(this, absX, absY, 0);
                    return;
                }
                return;
            } else
            if(objectX == 3057 && objectY == 3483){
                if(getX() == 3058 && getY() == 3483 || getX() == 3057 && getY() == 3484 || getX() == 3056 && getY() == 3483 || getX() == 3057 && getY() == 3482) {
                    Ladders.climbLadder(this, absX, absY,0);
                    return;
                }
                return;
            } else
            if(objectX == 3046 && objectY == 3483){
                if(getX() == 3047 && getY() == 3483 || getX() == 3046 && getY() == 3482 || getX() == 3045 && getY() == 3483 || getX() == 3046 && getY() == 3484) {
                    Ladders.climbLadder(this, absX, absY,0);
                    return;
                }
                return;
            } else
            if(objectX == 2388 && objectY == 3793){
                if(getX() == 2389 && getY() == 3794 || getX() == 2388 && getY() == 3792 || getX() == 2387 && getY() == 3793 || getX() == 2388 && getY() == 3794){
                    Ladders.climbLadder(this, absX, absY, heightLevel-2);
                    return;
                }
                return;
            } else
            if(objectX == 2026 && objectY == 5218){//sos fix
                Ladders.climbLadder(this, 2123, 5252, 0);
                return;
            } else
            if(objectX == 2388 && objectY == 3804){
                if(getX() == 2389 && getY() == 3804 || getX() == 2388 && getY() == 3803 || getX() == 2387 && getY() == 3804 || getX() == 2388 && getY() == 3805){
                    Ladders.climbLadder(this, absX, absY, heightLevel-2);
                    return;
                }
                return;
            } else
            if(objectX == 2373 && objectY == 3800){
                if(getX() == 2374 && getY() == 3800){
                    Ladders.climbLadder(this, absX, absY, heightLevel-2);
                    return;
                }
                return;
            } else
            if(objectX == 2421 && objectY == 3823){
                if(getX() == 2421 && getY() == 3822 || getX() == 2421 && getY() == 3824 || getX() == 2422 && getY() == 3823 || getX() == 2420 && getY() == 3823){
                    Ladders.climbLadder(this, absX, absY, heightLevel-2);
                    return;
                }
                return;
            } else
            if(objectX == 2363 && objectY == 3799){
                if(getX() == 2362 && getY() == 3799){
                    Ladders.climbLadder(this, absX, absY, heightLevel-2);
                    return;
                }
                return;
            } else
            if(objectX == 2410 && objectY == 3823){
                if(getX() == 2410 && getY() == 3822 || getX() == 2410 && getY() == 3824 || getX() == 2411 && getY() == 3823 || getX() == 2409 && getY() == 3823){
                    Ladders.climbLadder(this, absX, absY, heightLevel-2);
                    return;
                }
                return;
            } else
            if(objectX == 1902 && objectY == 5222) { //KBD LAIR
                Ladders.climbLadder(this, 2042, 5245, 0);
                return;
            } else
            if(objectX == 1995 && objectY == 9337){
                if(getX() == 1995 && getY() == 9336) {
                    Ladders.climbLadder(this, absX, absY, heightLevel - 1);
                    return;
                }
                return;
            } else
            if(objectX == 2008 && objectY == 9335){
                if(getX() == 2009 && getY() == 9335 || getX() == 2007 && getY() == 9335 || getX() == 2008 && getY() == 9336 || getX() == 2008 && getY() == 9334) {
                    Ladders.climbLadder(this, absX, absY, heightLevel - 1);
                    return;
                }
                return;
            } else
            if(objectX == 3082 && objectY == 3289){
                if(getX() == 3082 && getY() == 3488 && getHeight() == 1){
                    Ladders.climbLadder(this, absX, absY, heightLevel-1);
                    return;
                }
                return;
            } else
            if(objectX == 3108 && objectY == 3490){
                if(getX() == 3109 && getY() == 3490 && getHeight() == 1){
                    Ladders.climbLadder(this, absX, absY, heightLevel-1);
                    return;
                }
                return;
            } else
            if(objectX == 1702 && objectY == 3574){
                Ladders.climbLadder(this, 1830, 9973, 0);
                return;
            } else
            if(objectX == 3092 && objectY == 3507){
                if(getX() == 3093 && getY() == 3507 && getHeight() == 1){
                    Ladders.climbLadder(this, absX, absY, heightLevel-1);
                    return;
                }
                return;
            } else
            if(objectX == 3020 && objectY == 3339 || objectX == 3018 && objectY == 3339 || objectX == 3019 && objectY == 3340 || objectX == 3019 && objectY == 3338) { // Mining guild
                if(playerLevel[playerMining] >= 60) {
                    Ladders.climbLadder(this, getX(), getY()+6400, heightLevel);
                    sendMessage("You enter the guild.");
                } else {
                    sendMessage("You need a mining level of 60 to enter this guild.");
                }
                return;
            } else
            if(objectX == 3019 && objectY == 3450){
                Ladders.climbLadder(this, 3019, 9849, 0);
                return;
            } else
            if(objectX == 3069 && objectY == 3856) { // custom locations
                Ladders.climbLadder(this, 3017, 10248, 0);
                return;
            } else
            if(objectX == 2960 && objectY == 3507){
                Ladders.climbLadder(this, 2981,9915, 0);
                return;
            } else
            if(objectX == 1570 && objectY == 2829 && heightLevel == 1) {
                Ladders.climbLadder(this, 1570, 2830, 0);
                return;
            } else
            if(objectX == 1560 && objectY == 2829 && heightLevel == 1) {
                Ladders.climbLadder(this,1560, 2830, 0);
                return;
            } else
            if(getY() < 6400 && (heightLevel & 3) == 0) {
                Ladders.climbLadder(this, getX(), getY() + 6400, heightLevel);
                return;
            } else {
                Ladders.climbLadder(this, absX, absY, heightLevel - 1);
                return;
            }
        }
    }
    if((def!=null ? def.name : null) != null && def.name.toLowerCase().equals("staircase")) {
        if (def.actions[0].toLowerCase().equals("climb")) {
            //  getDH().sendOption2("Climb up", "Climb down");
            // dialogueAction = 35001;
        }
        if (def.actions[0].toLowerCase().equals("climb-up")) {

            if (objectX == 3059 && objectY == 9776) { // Dwarf mine stairs
                movePlayer(getX() + 3, getY() - 6400, heightLevel);
            } else
            if (objectX == 3108 && objectY == 3362) {
                if ((getX() == 3108 && getY() == 3361) || (getX() == 3109 && getY() == 3361)) {
                    movePlayer(getX(), getY() +5, 1);
                }
            } else
            if (objectX == 3187 && objectY == 9833) {
                if (getX() == 3190 && getY() == 9833 || getX() == 3190 && getY() == 9834) {
                    movePlayer(getX() - 4, getY() - 6400, heightLevel);
                }
            } else
            if (objectX == 3104 && objectY == 3362 && heightLevel == 1) {
                if ((getX() == 3105 && getY() == 3364)) {
                    movePlayer(getX(), getY(), 2);
                } else if ((getX() == 3106 && getY() == 3363)) {
                    movePlayer(3105, 3364, 2);
                }
            } else
            if (objectX == 3103 && objectY == 3159) {
                if (getX() == 3104 && getY() == 3161 || getX() == 3105 && getY() == 3160) {
                    movePlayer(getX(), getY(), 1);
                }
                return;
            } else
            if (objectX == 3239 && objectY == 3489) {
                if (getX() == 3238 && getY() == 3490 || getX() == 3238 && getY() == 3489) {
                    movePlayer(getX() + 4, getY(), 1);
                }
            } else
            if (objectX == 3175 && objectY == 3420) {
                if (getX() == 3176 && getY() == 3423 || getX() == 3175 && getY() == 3423) {
                    movePlayer(getX(), getY() - 4, 1);
                }
            } else
            if (objectX == 3090 && objectY == 3251) {
                if (getX() == 3089 && getY() == 3251) {
                    movePlayer(getX() + 4, getY(), 1);
                }
            } else
            if (objectX == 3238 && objectY == 3447) {
                if (getX() == 3239 && getY() == 3447) {
                    movePlayer(getX(), getY(), 1);
                }
            } else
            if (objectX == 3258 && objectY == 3487) {
                if (getX() == 3257 && getY() == 3487 || getX() == 3258 && getY() == 3486) {
                    movePlayer(getX(), getY(), 1);
                }
            } else
            if (objectX == 3259 && objectY == 3446) {
                if (getX() == 3259 && getY() == 3445 || getX() == 3260 && getY() == 3445) {
                    movePlayer(getX(), getY() + 4, 1);
                }
                return;
            } else
            if (objectX == 3177 && objectY == 3401) {
                if (getX() == 3180 && getY() == 3401 || getX() == 3180 && getY() == 3402) {
                    movePlayer(getX() - 4, getY(), 1);
                }
            } else
            if (objectX == 3255 && objectY == 3421) {
                if (getX() == 3254 && getY() == 3421) {
                    movePlayer(3255, 3420, 1);
                }
            } else
            if (objectX == 2406 && objectY == 10188) {
                movePlayer(2396, 3812, 0);
            } else
            if (objectX == 2971 && objectY == 3370) {
                movePlayer(getX(), getY() + 4, 1);
            } else
            if (objectX == 3266 && objectY == 3452) {
                if (getX() == 3267 && getY() == 3451 || getX() == 3266 && getY() == 3451) {
                    movePlayer(getX(), getY() + 4, 1);
                }
            } else
            if (objectX == 3285 && objectY == 3493) {
                if (getX() == 3285 && getY() == 3496 || getX() == 3286 && getY() == 3496) {
                    movePlayer(getX(), getY() - 4, 1);
                }
            } else
            if (objectX == 3156 && objectY == 3435) {
                movePlayer(getX() - 4, getY(), 1);
            } else
            if (objectX == 3227 && objectY == 3393) {
                movePlayer(getX() + 4, getY(), 1);
            } else
            if (objectX == 3253 && objectY == 3443) {
                if (getX() == 3254 && getY() == 3442 || getX() == 3253 && getY() == 3442) {
                    movePlayer(getX(), getY() + 4, 2);
                }
            } else
            if (objectX == 3212 && objectY == 3473) {
                if (getX() == 3212 && getY() == 3472 || getX() == 3213 && getY() == 3472) {
                    movePlayer(getX(), getY() + 4, 1);
                }
            } else
            if (objectX == 2959 && objectY == 3369) {
                movePlayer(getX(), getY() + 4, 1);
            } else
            if (objectX == 3045 && objectY == 3363) {
                movePlayer(getX(), getY() + 4, 1);
            } else
            if (objectX == 3434 && objectY == 3537) {
                if (getX() == 3438 && getY() == 3538 || getX() == 3438 && getY() == 3537) {
                    movePlayer(3433, 3537, 1);
                }
            } else
            if (objectX == 3018 && objectY == 3343) {
                movePlayer(getX() + 4, getY(), 1);
            } else
            if (objectX == 1798 && objectY == 9967) {
                movePlayer(1671, 3568, 0);
            } else
            if (objectX == 3044 && objectY == 10324) {
                if (getX() == 3044 && getY() == 10323 || getX() == 3045 && getY() == 10323) {
                    movePlayer(getX(), getY() - 6400, 4);
                }
            } else
            if (objectX == 3021 && objectY == 3332) {
                movePlayer(getX() + 4, getY(), 1);
            } else
            if (objectX == 3413 && objectY == 3540 && getHeight() == 1) { // Slayer tower
                movePlayer(3417, 3540, 2);
            } else
            if (objectX == 3230 && objectY == 3383 && getHeight() == 2) {
                movePlayer(getX(), getY() - 4, 1);
            } else
            if (objectX == 3557 && objectY == 9718 && getHeight() == 3) {
                movePlayer(3575, 3298, 0);
            } else
            if (objectX == 3534 && objectY == 9705 && getHeight() == 3) {
                movePlayer(3575, 3282, 0);
                return;
            } else
            if (objectX == 3546 && objectY == 9685 && getHeight() == 3) {
                movePlayer(3565, 3276, 0);
            } else
            if (objectX == 3565 && objectY == 9683 && heightLevel == 3) {
                movePlayer(3553, 3282, 0);
                return;
            } else
            if (objectX == 3578 && objectY == 9703 && heightLevel == 3) {
                movePlayer(3555, 3297, 0);
                return;
            } else
            if (objectX == 3558 && objectY == 9703 && heightLevel == 3) {
                movePlayer(3565, 3289, 0);
                return;
            } else
            if (objectX == 2975 && objectY == 9951) {
                movePlayer(3039, 9950, 0);
                return;
            } else
            if (objectX == 3204 && objectY == 3229) {
                if (getX() == 3206 && getY() == 3229 || getX() == 3205 && getY() == 3228) {
                    movePlayer(getX(), getY(), 1);
                }
                return;
            } else
            if (objectX == 3204 && objectY == 3207) {
                if (getX() == 3205 && getY() == 3209 || getX() == 3206 && getY() == 3208) {
                    movePlayer(getX(), getY(), 1);
                }
                return;
            } else
            if (getY() > 6400 && (heightLevel & 3) == 0) {
                movePlayer(getX(), getY() - 6400, heightLevel);
                return;
            } else {
                movePlayer(absX, absY, heightLevel + 1);
                return;
            }
        }
        if (def.actions[0].toLowerCase().equals("climb-down")) {
            if (objectX == 2971 && objectY == 3371) {
                movePlayer(getX(), getY() - 4, 0);
                return;
            } else
            if (objectX == 3105 && objectY == 3363 && heightLevel == 2) {
                if (getX() == 3105 && getY() == 3364) {
                    movePlayer(getX(), getY(), 1);
                }
                return;
            } else
            if (objectX == 3108 && objectY == 3364) {
                if ((getX() == 3108 && getY() == 3366 && heightLevel == 1) || (getX() == 3109 && getY() == 3366 && heightLevel == 1)) {
                    movePlayer(getX(), getY() -5, 0);
                }
                return;
            } else
            if (objectX == 3240 && objectY == 3489) {
                if (getX() == 3242 && getY() == 3490 || getX() == 3242 && getY() == 3489) {
                    movePlayer(getX() - 4, getY(), 0);
                }
                return;
            } else
            if (objectX == 3091 && objectY == 3251) {
                if (getX() == 3093 && getY() == 3251) {
                    movePlayer(getX() - 4, getY(), 0);
                }
                return;
            } else
            if (objectX == 3104 && objectY == 3160) {
                if (getX() == 3104 && getY() == 3161 && heightLevel == 2) {
                    movePlayer(getX(), getY(), 1);
                }
                return;
            } else
            if (objectX == 3285 && objectY == 3493) {
                if (getX() == 3285 && getY() == 3492 || getX() == 3286 && getY() == 3492) {
                    movePlayer(getX(), getY() + 4, 0);
                    return;
                }
            } else
            if (objectX == 3434 && objectY == 3537) {
                if (getX() == 3433 && getY() == 3538 || getX() == 3433 && getY() == 3537) {
                    movePlayer(3438, 3537, 0);
                }
                return;
            } else
            if (objectX == 3259 && objectY == 3447) {
                if (getX() == 3259 && getY() == 3449 || getX() == 3260 && getY() == 3449) {
                    movePlayer(getX(), getY() - 4, 0);
                }
                return;
            } else
            if (objectX == 3238 && objectY == 3447) {
                if (getX() == 3239 && getY() == 3447) {
                    movePlayer(getX(), getY(), 0);
                }
                return;
            } else
            if (objectX == 2959 && objectY == 3370) {
                movePlayer(getX(), getY() - 4, 0);
                return;
            } else
            if (objectX == 3175 && objectY == 3420) {
                if (getX() == 3176 && getY() == 3419 || getX() == 3175 && getY() == 3419) {
                    movePlayer(getX(), getY() + 4, 0);
                }
                return;
            } else
            if (objectX == 3255 && objectY == 3421) {
                if (getX() == 3255 && getY() == 3420) {
                    movePlayer(3254, 3421, 0);
                }
                return;
            } else
            if (objectX == 3177 && objectY == 3401) {
                if (getX() == 3176 && getY() == 3401 || getX() == 3176 && getY() == 3402) {
                    movePlayer(getX() + 4, getY(), 0);
                }
                return;
            } else
            if (objectX == 1669 && objectY == 3567) {
                movePlayer(1800, 9967, 0);
                return;
            } else
            if (objectX == 2397 && objectY == 3812) {
                movePlayer(2406, 10187, 0);
                return;
            } else
            if (objectX == 3044 && objectY == 3924) {
                if (getX() == 3044 && getY() == 3927 || getX() == 3045 && getY() == 3927) {
                    movePlayer(getX(), getY() + 6400, 4);
                }
                return;
            } else
            if (objectX == 3212 && objectY == 3474) {
                if (getX() == 3212 && getY() == 3476 || getX() == 3213 && getY() == 3476) {
                    movePlayer(getX(), getY() - 4, 0);
                }
                return;
            } else
            if (objectX == 3253 && objectY == 3444) {
                if (getX() == 3253 && getY() == 3446 || getX() == 3254 && getY() == 3446) {
                    movePlayer(getX(), getY() - 4, 1);
                }
                return;
            } else
            if (objectX == 3266 && objectY == 3453 && getHeight() == 1) {
                if (getX() == 3267 && getY() == 3455 || getX() == 3266 && getY() == 3455) {
                    movePlayer(getX(), getY() - 4, 0);
                }
                return;
            } else
            if (objectX == 3228 && objectY == 3393) {
                movePlayer(getX() - 4, getY(), 0);
                return;
            } else
            if (objectX == 3156 && objectY == 3435) {
                movePlayer(getX() + 4, getY(), 0);
                return;
            } else
            if (objectX == 3045 && objectY == 3364) {
                movePlayer(getX(), getY() - 4, 0);
                return;
            } else
            if (objectX == 3019 && objectY == 3343) {
                movePlayer(getX() - 4, getY(), 0);
                return;
            } else
            if (objectX == 3022 && objectY == 3332) {
                movePlayer(getX() - 4, getY(), 0);
                return;
            } else
            if (objectX == 3187 && objectY == 3433) {
                if (getX() == 3186 && getY() == 3434 || getX() == 3186 && getY() == 3433) {
                    movePlayer(getX() + 4, getY() + 6400, heightLevel);
                }
                return;
            } else
            if (objectX == 3103 && objectY == 3259) { // Wizard tower
                movePlayer(3104, 3161, 0);
                return;
            } else
            if (objectX == 3415 && objectY == 3540 && getHeight() == 2) { // Slayer tower 2
                movePlayer(3412, 3540, 1);
                return;
            } else
            if (objectX == 3039 && objectY == 9951) {
                movePlayer(2975, 9950, 0);
                return;
            } else
            if (objectX == 3058 && objectY == 3376) { // Dwarf mine stairs
                movePlayer(getX() - 3, getY() + 6400, heightLevel);
                return;
            } else
            if (getY() < 6400 && (heightLevel & 3) == 0) {
                movePlayer(getX(), getY() + 6400, heightLevel);
                return;
            } else {
                movePlayer(absX, absY, heightLevel - 1);
                return;
            }
        }
    }

    switch(objectID) {
             case 134:
        case 135:
            int finalObjectID = objectID;
            CycleEventHandler.getSingleton().addEvent(this, new CycleEvent() {
                @Override
                public void execute(CycleEventContainer container) {
                    if((getX() == 3108 && getY() ==3353) || (getX() == 3109 && getY() ==3353)){
                        if(finalObjectID == 134) {
                            movePlayer(objectX, objectY+1, 0);
                        container.stop();
                        } else if(finalObjectID == 135) {
                            movePlayer(objectX, objectY+1, 0);
                            container.stop();
                        }
                    } else {
                        sendMessage("the door is locked.");
                        container.stop();
                    }
                }
            }, 1);
            break;
        case 14880:
            if(objectX == 3209 && objectY == 3216) {
                if (getX() == 3210 && getY() == 3216) {
                    Ladders.climbLadder(this, absX, absY + 6400, 0);
                }
            }
            break;
        case 14879:
            server.getGlobalObjects().add(new GlobalObject(14880, objectX, objectY, heightLevel, 0,22, 100, 14879));
            break;
        case 14315:
            PestControl.addToLobby(this);
            break;

        case 14314:
            PestControl.removeFromLobby(this);
            break;
    case 451:
    case 450:
        sendMessage("There is no ore currently available in this rock.");
        break;
    case 4123:
        if(playerHasItem(1543) == true){
            if(actionTimer == 0) {
                int barrowId = Item2.randomBarrows();
                if(barrowId == 4740){
                    addItem(barrowId, 15);
                } else {
                    addItem(barrowId, 1);
                }
                actionTimer = 2;
                deleteItem(1543, getItemSlot(1543), 1);
                sendMessage("You use the key on the chest.");
            }
        } else {
            sendMessage("You attempt to open the chest but it seems to be sealed tightly shut.");
        }
        break;
    case 172:
        if (objectX == 2914 && objectY == 3452) {
            if(freeSlots() < 2){
                sendMessage("Not enough space in your inventory.");
                return;
            }
            if(playerHasItem(989) == true){
                if(actionTimer == 0) {

                    deleteItem(989, getItemSlot(989), 1);
                    addItem(1631, 1);
                    actionTimer = 2;
                    if (misc.roll(34, 128)) {
                        if (misc.roll(1.0, 3.765))
                            addItem(1969, 1);
                        if (misc.roll(1.0, 3.765))
                            addItem(ItemIDs.COINS, 2000);
                    }
                    if (misc.roll(12, 128)) {
                        if (misc.roll(1.0, 10.67)) {
                            addItem(556, 50);
                            addItem(555, 50);
                            addItem(557, 50);
                            addItem(554, 50);
                            addItem(558, 50);
                            addItem(560, 10);
                            addItem(562, 10);
                            addItem(563, 10);
                            addItem(564, 10);
                        }
                    }
                    if (misc.roll(12, 128)) {
                        if (misc.roll(1.0, 10.67)) {
                            addItem(1603, 2);
                            addItem(1601, 2);
                        }
                    }
                    if (misc.roll(12, 128)) {
                        if (misc.roll(1.0, 10.67))
                            addItem(2363, 3);
                    }
                    if (misc.roll(10, 128)) {
                        if (misc.roll(1.0, 12.8))
                            addItem(ItemIDs.COINS, 750);
                        if (misc.roll(1.0, 25.6))
                            addItem(987, 1);
                        if (misc.roll(1.0, 25.6))
                            addItem(985, 1);
                    }
                    if (misc.roll(10, 128)) {
                        if (misc.roll(1.0, 12.8))
                            addItem(441, 150);
                    }
                    if (misc.roll(10, 128)) {
                        if (misc.roll(1.0, 12.8))
                            addItem(454, 100);
                    }
                    if (misc.roll(8, 128)) {
                        if (misc.roll(1.0, 16))
                            addItem(371, 5);
                        if (misc.roll(1.0, 16))
                            addItem(ItemIDs.COINS, 1000);
                    }
                    if (misc.roll(2, 128)) {
                        if (misc.roll(1.0, 64))
                            addItem(1183, 1);
                    }
                    if (misc.roll(1, 128)) {
                        if (misc.roll(1.0, 256))
                            addItem(1079, 1);
                        if (misc.roll(1.0, 256))
                            addItem(1093, 1);
                        if (misc.roll(1.0, 1024))
                            addItem(773, 1);
                    }

                }
            } else {
                sendMessage("The chest is locked, maybe i need a crystal key?");
            }
        }
        break;
    case 11867:
        if (objectX == 3019 && objectY == 3450) {
            Ladders.climbLadder(this, 3117, 9849, 0);

        }
        break;
//QUEST_1 OBJECTS
case 4499:
if (objectX == 2797 && objectY == 3614)
{
sendMessage("You crawl through the cave");
teleportToX = 2772;
teleportToY = 10231;
}
break;

case 4128: // Gs mini thing
    if(objectX == 3045 && objectY == 3749){
sendMessage("You grab your Key");
sendMessage("You get strangely teleported");
sendMessage("Now use your key on the chest. :]");
addItem(1543, 1);
teleportToX = 3079;
teleportToY = 3492;
PlayerHandler.messageToAll = playerName+ " has just got a Barrows item";
heightLevel = 0;
startAnimation(862);
}
break;
case 5025:
if (objectX == 2772 && objectY == 10233)
{
sendMessage("You crawl through the cravass");
teleportToX = 2795;
teleportToY = 3614;
}
break;

case 5492:
if (objectX == 3166 && objectY == 3252)
{
sendMessage("you picklock the trap door and enter the H.a.m cave");
teleportToX = 3149;
teleportToY = 9652;
}
break;

case 5493:
if (objectX == 3149 && objectY == 9653)
{
sendMessage("You climb up the ladder.");
teleportToX = 3166;
teleportToY = 3251;
}
break;

//END OF QUEST_1 OBJECTS

//QUEST_3 OBJECTS
case 1600:
if (objectY == 3087)
{
if(playerEquipment[playerCape] == 6070) {
sendMessage("You sneak into the mage guild...");
ReplaceObject(objectX, objectY, (objectID - 1), -2);
}
else {
sendMessage("Piss off! You ain't aloud in here!");
}
}

case 1601:
if (objectY == 3088)
{
if(playerEquipment[playerCape] == 6070) {
sendMessage("You sneak into the mage guild...");
ReplaceObject(objectX, objectY, (objectID - 1), -2);
}
else {
sendMessage("Piss off! You ain't aloud in here!");
}
}
//END OF QUEST_3 OBJECTS








        case ObjectIDs.BANK_BOOTH:
        case ObjectIDs.BANK_BOOTH_2:
        case ObjectIDs.BANK_BOOTH_3:
        case ObjectIDs.BANK_BOOTH_4:
        case ObjectIDs.BANK_BOOTH_5:
        case ObjectIDs.BANK_BOOTH_6:
        case ObjectIDs.BANK_BOOTH_7:
        case ObjectIDs.BANK_BOOTH_8:
        case ObjectIDs.BANK_BOOTH_9:
        case ObjectIDs.BANK_BOOTH_10:
        case ObjectIDs.BANK_BOOTH_11:
        case ObjectIDs.BANK_BOOTH_12:
        case ObjectIDs.BANK_BOOTH_13:
        case ObjectIDs.BANK_BOOTH_14:
skillX = objectX;
skillY = objectY;
NpcWanneTalk = 2;
break;

case 6552: { //Ancient magic altar (temp !!!)
    if (desertTreasure == 8) {
        if (GoodDistance(absX, absY, objectX, objectY, 1) == true) {
            if (playerAncientMagics == true) {
                setSidebarInterface(6, 1151); //magic tab (ancient = 12855);
                playerAncientMagics = false;
                ancients = 0;
            } else {
                setSidebarInterface(6, 12855); //magic tab (ancient = 12855);
                ancients = 1;
                playerAncientMagics = true;
            }
        }
    } else {
        setSidebarInterface(6, 1151); //magic tab (ancient = 12855);
        playerAncientMagics = false;
        ancients = 0;
        sendMessage("You need to do Desert Treasure to use Ancient Magicks.");
    }
    }
break;

//Search banana tree
case 2073:
case 2074:
case 2075:
case 2076:
case 2077:
case 2078:
addItem(1963, 1);
sendMessage("You pick a banana.");
break;





case 1568:
case 1569:
case 1570:
case 1571:
case 1759:
case 1762:
case 1763:
case 1764:
case 2113:
case 3771:
case 54:
case 56:
case 5947:
case 6434:
case 1754:
case 492:
case 2147:
case 5054:
case 5130:
case 9358:
case 5488:
if(objectX == 3097 && objectY == 3468) // edgeville trapdoor to dungeon
{
teleportToX = 3096;
teleportToY = 9867;
}
else {
teleportToX = absX;
teleportToY = (absY + 6400);
}
break;

/*case 2514:
ReplaceObject(objectX,objectY,2559, -2);
break;*/

case 2559:
ReplaceObject(objectX,objectY,1531, -2);
break;

//Slayer Tower//
case 4487:
heightLevel = 0;
if (absY == 3535) {
 teleportToX = 3428;
 teleportToY = 3536;
}
if (absY == 3536) {
 teleportToX = 3428;
 teleportToY = 3535;
}
break;

case 4495:
 heightLevel += 1;
 teleportToX = 3417;
 teleportToY = 3541;
 break;

case 4496:
 heightLevel -= 1;
 teleportToX = 3412;
 teleportToY = 3540;
 break;

case 9319:
 heightLevel += 1;
 teleportToX = absX;
 teleportToY = absY;
 break;

case 9320:
 heightLevel -= 1;
 teleportToX = absX;
 teleportToY = absY;
 break;

case 4494:
 heightLevel -= 1;
 teleportToX = 3438;
 teleportToY = 3538;
 break;

case 4493:
 heightLevel = 1;
 teleportToX = 3433;
 teleportToY = 3537;
 break;

case 10527:
heightLevel = 1;
if (absY == 3555) {
 teleportToX = 3426;
 teleportToY = 3556;
}
if (absY == 3556) {
 teleportToX = 3426;
 teleportToY = 3555;
}
break;
case 10529:
heightLevel = 1;
if (absY == 3555) {
 teleportToX = 3427;
 teleportToY = 3556;
}
if (absY == 3556) {
 teleportToX = 3427;
 teleportToY = 3555;
}
break;

case 5126:
 heightLevel = 2;
if (absY == 3555) {
teleportToX = 3445;
teleportToY = 3554;
}
if (absY == 3554) {
teleportToX = 3445;
teleportToY = 3555;
}
break;
//End Of Tower//
case 5960:  // Mage bank lever to wildy
if (absY == 4712) {
                if(!teleblock)
                {
                    teleportToX = 3090;
                    teleportToY = 3956;
                }
                else if(teleblock)
                {
                    sendMessage("A magical force stops you from teleporting.");
                }
}
break;
case 5959:   // Wildy lever to mage bank
if (absY == 3956) {
                if(!teleblock)
                {
                    teleportToX = 2539;
                    teleportToY = 4712;
                }
                else if(teleblock)
                {
                    sendMessage("A magical force stops you from teleporting.");
                }
}

case 2878:   // Mage Arena Bank Pool
teleportToX = 2509;
teleportToY = 4689;
break;
case 2879:  // Mage Arena Staff Place Pool
teleportToX = 2542;
teleportToY = 4718;
break;
case 733:   // Mage bank webs
                {
                if (absX == 3092) {
                    teleportToX = 3093;
                    teleportToY = 3957;
                }
                if (absX == 3093) {
                    teleportToX = 3092;
                    teleportToY = 3957;
                }
                if (absX == 3094) {
                    teleportToX = 3095;
                    teleportToY = 3957;
                }
                if (absX == 3095) {
                    teleportToX = 3094;
                    teleportToY = 3957;
                }

		if (absY == 3950) {
                    teleportToX = 3158;
                    teleportToY = 3952;
		}
		if (absY == 3952) {
		    teleportToX = 3158;
                    teleportToY = 3950;
		}
		if (absY == 3119) {
                    teleportToX = absX;
                    teleportToY = 3118;
		}
		if (absY == 3118) {
		    teleportToX = absX;
                    teleportToY = 3119;
		}
		if (absY == 3957) {
                    teleportToX = absX;
                    teleportToY = 3959;
		}
		if (absY == 3959) {
		    teleportToX = objectX;
                    teleportToY = 3957;
		}
                }
                break;
case 9707:
teleportToX = 3105;
teleportToY = 3956;
sendMessage("You teleport inside...");
break;

case 9706:
teleportToX = 3105;
teleportToY = 3951;
sendMessage("You teleport inside...");
break;

case 6440:
teleportToX = 2874;
teleportToY = 3720;
sendMessage("not much further now..");
break;

case 6447:
teleportToX = 2867;
teleportToY = 3719;
sendMessage("You lived this far?");
break;

case 5043:
teleportToX = 2839;
teleportToY = 3738;
sendMessage("RUN PAST THE TROLLS AND THE BARRAGES!");
break;

case 5044:
teleportToX = 2837;
teleportToY = 3738;
sendMessage("ALMOST MADE IT!");
break;


case 2321:
if (absY >= 9487 && absY <= 9495)   // Monkey Bars
                {
		if (absY == 9494 && playerLevel[16] >= 80) {
                    teleportToX = absX;
                    teleportToY = 9488;
                    sendMessage("You swing across the monkey bars.");
                    addSkillXP((expRate*playerLevel[16]), 16);
		}
                else
                {
                sendMessage("You need an agility level of 80 to climb the monkey bars.");
                sendMessage("You need to be wearing goldsmith gaunlets to climb the monkey bars.");
                }
		if (absY == 9488 && playerLevel[16] >= 80 && playerEquipment[playerHands] == 776) {
                    teleportToX = absX;
                    teleportToY = 9494;
                    sendMessage("You swing accross the monkey bars.");
		}
                else
                {
                sendMessage("You need an agility level of 80 to climb the monkey bars.");
                sendMessage("You need to be wearing goldsmith gaunlets to climb the monkey bars.");
                }
                }
                break;
case 2303:   // Balancing Ledge

		if (absY == 9520 && playerLevel[16] >= 80) {
                    teleportToX = absX;
                    teleportToY = 9512;
                    sendMessage("You climb accross the ledge.");
                    addSkillXP((5000*expRate), 16);
		}
                else if (absY == 9520 && playerLevel[16] <= 80)
                {
                sendMessage("You need an agility level of 80 to climb this ledge.");
                }
		if (absY == 9512 && playerLevel[16] >= 80) {
                    teleportToX = absX;
                    teleportToY = 9520;
                    sendMessage("You climb accross the ledge.");
		}
                else if (absY == 9512 && playerLevel[16] <= 80)
                {
                sendMessage("You need an agility level of 80 to climb this ledge.");
                }
                break;


/*case 1512:  // Door to secret command/item room
case 1519:  // Left door to varrock castle
case 1516:
ReplaceObject(objectX,objectY,objectID =+ 2, 0);
break;*/

case 2112:
case 1512:
ReplaceObject(objectX,objectY,objectID =+ 2, -2);
break;
case 1728:
if (objectY == 9497)
{
sendMessage("You climb down the stairs, and stand on a trap!");
teleportToX = 2636;
teleportToY = 9517;
hitDiff = 10 + misc.random(5);;
actionTimer = 30;
currentHealth -= hitDiff;
updateRequired = true;
hitUpdateRequired = true;
}
break;
case 6657: // Juna the snake
if(absX < objectX) {
selectoption("Hello what do you want?", "Can I go through please?", "Ya ma.", "");
JunaTele = 1;
}
else if(absX > objectX) {
selectoption("Hello what do you want?", "Can I go through please?", "Ya ma.", "");
JunaTele = 2;
}
break;
case 2873:
TakeCape("Saradomin", 16, 99, 16, 5000, 2412, 1, 60, 645);
resetanim = 6;
break;
case 2875:
TakeCape("Guthix", 15, 99, 15, 5000, 2413, 1, 60, 645);
resetanim = 6;
case 2874:
TakeCape("Zamorak", 20, 99, 20, 5000, 2414, 1, 60, 645);
resetanim = 6;
break;
case 2309: // wildy course gates
case 2307:
case 2308:
ReplaceObject(objectX,objectY,objectID =+ 2, -1);
break;
case 8788:   // Gate in 2039,4637

		if (absY == 4634) {
                    teleportToX = 2037;
                    teleportToY = 4634;
		}
		if (absY == 4633) {
		    teleportToX = 2037;
                    teleportToY = 4634;
		}
                break;
case 8787:   // Door in 2039,4637

		if (absY == 4634) {
                    teleportToX = 2042;
                    teleportToY = 4634;
		}
		if (absY == 4633) {
		    teleportToX = 2042;
                    teleportToY = 4634;
		}
                break;
case 8789:   // Door in 2039,4637

		if (absX == 2034) {
                    teleportToX = 2033;
                    teleportToY = 4636;
		}
		if (absX == 2033) {
		    teleportToX = 2034;
                    teleportToY = 4636;
		}
                break;
case 1746:
case 1740:
case 5281:
case 1749:
heightLevel -= 1;
teleportToX = absX;
teleportToY = (absY - 1);
break;
        case 2283: // Agility 1
            Agility("You swing from the rope.", 3006, 3958, 1,
                    8 * playerLevel[16], -1, -1, 24, 0x323);						
            break;	
				
        case 2311: // Agility 2
            Agility("You cross the lava.", 2996, 3960, 1, 6 * playerLevel[16],
                    -1, -1, 24, 0x323);						
            break;	

        case 2297: // Agility 3
            Agility("You walk across the log.", 2994, 3945, 1, 14 * playerLevel[16], 2996, 16, 24, 0x323);						
            break;	

        case 2328: // Agility 4
            Agility("You climb the rocks.", 2996, 3932, 1, 10 * playerLevel[16],
                    -1, -1, 24, 0x323);						
            break;	

        case 2288: // a5
            Agility("You squeeze through the pipe.", 3004, 3950, 1,
                     8 * playerLevel[16], -1, -1, 24, 0x323);						
            break;	

case 2643:
if(actionTimer == 0) {
addSkillXP((8*expRate), 12);
addItem(1806, 1);
sendMessage("You make a pot.");
setAnimation(0x378);
actionTimer = 15;
updateRequired = true;
appearanceUpdateRequired = true;
}
break;
case 2357:
if(actionTimer == 0) {
sendMessage("You dig in the bushes");
addSkillXP((25*expRate), 19);
addItem(1968, 3);
actionTimer = 15;
sendMessage("You manage to find some kind of seeds.");
}
break;
case 2380:
    if (actionTimer == 0) {	
        addSkillXP(100 * expRate, playerFiremaking);
        sendMessage("You Gain Some FireMaking.");	
        setAnimation(1979);
        stillgfx(76, absY, absX);
        actionTimer = 15;
        updateRequired = true; 
        appearanceUpdateRequired = true;
    }
    break;
case 4113: //mini game
if(JDemonkills >= 1) {
}
if(Demonkills >= 1) {
}
if(Generalkills >= 1) {
Demonkills -= 1;
JDemonkills -= 1;
Generalkills -= 1;
sendMessage("Congradulations!!! You have beaten the Party Hat Mini game!!!");
PlayerHandler.messageToAll = playerName+ " has just finished the Party Hat Mini game!";
addItem(Item2.randomPhat(), 1);
} else {
sendMessage("You attempt to open the chest but it seems to be sealed tightly shut.");
}
break;
case 5259: // Portal
if(Druidkills >= 1) {
}
if(Ghostkills >= 1) {
}
if(Giantkills >= 1) {
teleportToX = 3239;
teleportToY = 3201;
Giantkills -= 1;
Druidkills -= 1;
Ghostkills -= 1;
sendMessage("You pass through the Ghostly Portal.");
} else {
sendMessage("You attempt to step through the portal but you are stopped.");
sendMessage("A voice tells you to kill the three unclean monsters.");
}
break;

/*case 1734:
println_debug("going up");
teleportToX = absX;
teleportToY = (absY - 6400);
break;*/

case 1814:
if(!teleblock)
{
sendMessage("You pull the lever...");
setAnimation(0x714);
teleportToX = 3153;
teleportToY = 3923;
sendMessage("And get teleported into the wilderness.");
}
else if(teleblock)
{
sendMessage("A magical force stops you from teleporting.");
}
break;

case 1815:
if(!teleblock)
{
sendMessage("You pull the lever...");
setAnimation(0x714);
teleportToX = 2561;
teleportToY = 3311;
sendMessage("And get teleported back to Ardougne!");
}
else if(teleblock)
{
sendMessage("A magical force stops you from teleporting.");
}

break;



case 2513:
if(actionTimer == 0) {
sendMessage("You shoot at the target.");
actionName = "range1";
actionTimer = 10;
setAnimation(426);
addSkillXP((750*expRate), 4);
updateRequired = true;
appearanceUpdateRequired = true;
}
break;

case 2416:
if(GoodDistance2(absX, absY, objectX, objectY, 3)) {
	if(actionTimer == 0)
	{
		sendMessage("You gain some strength");
		actionTimer = 10;
		setAnimation(1658);
		addSkillXP((750*expRate), 2);
                stillgfx(246, absY, absX);
                updateRequired = true;
                appearanceUpdateRequired = true;
	}
}
break;
    case 10: // memberportal
        if (playerIsPlatiumMember == 1) {
            teleportToX = 3097;
            teleportToY = 3498;
            sendMessage("You JUst Teleported To The Back On the bank");
        } else {
            sendMessage("Sorry Your Not A Platium Member.");
        }
        break;
case 104:
if(GoodDistance2(absX, absY, objectX, objectY, 3)) {
	if(actionTimer == 0)
	{
		sendMessage("You gain some slayer");
		actionTimer = 10;
		setAnimation(423);
		addSkillXP((2350*expRate), 18);
                stillgfx(199, absY, absX);
                updateRequired = true;
                appearanceUpdateRequired = true;
	}
}
break;

case 2393:
if(GoodDistance2(absX, absY, objectX, objectY, 3)) {
	if(actionTimer == 0)
	{
		sendMessage("You gain some range exp");
		actionTimer = 20;
		setAnimation(1658);
                addSkillXP((7500*expRate), 4);
                stillgfx(246, absY, absX);
                updateRequired = true;
                appearanceUpdateRequired = true;
	}
}
break;

case 75:
if(GoodDistance2(absX, absY, objectX, objectY, 3)) {
	if(actionTimer == 0)
	{
		sendMessage("You gain some attack exp");
		actionTimer = 10;
		setAnimation(422);
                addSkillXP((7500*expRate), 0);
                stillgfx(246, absY, absX);
                updateRequired = true;
                appearanceUpdateRequired = true;
	}
}
case ObjectIDs.CHAOS_ALTAR:
if(GoodDistance2(absX, absY, objectX, objectY, 3)) {
	if(actionTimer == 0)
	{
		sendMessage("You gain some prayer exp");
		actionTimer = 10;
		setAnimation(811);
                addSkillXP((7500*expRate), 5);
                stillgfx(76, absY, absX);
                updateRequired = true;
                appearanceUpdateRequired = true;
	}
}
break;
        case ObjectIDs.HAY_BALES:
case ObjectIDs.HAY_BALES_2:
        case ObjectIDs.HAYSTACK:
        case ObjectIDs.HAYSTACK_2:
if(GoodDistance2(absX, absY, objectX, objectY, 3)) {
if(actionTimer == 0) {
if(misc.roll(1, 10)) {
    txt4 = "Wow! A needle! Now what are the chances of finding that?";
    string4UpdateRequired = true;
    addItem(ItemIDs.NEEDLE, 1);
} else {
     sendMessage("You find nothing.");
}
    actionTimer = 4;
setAnimation(881);
updateRequired = true;
appearanceUpdateRequired = true;
}
}
break;

//Portals
case ObjectIDs.PORTAL_37: // memberportal
if(playerIsMember == 1)
teleportToX = 2340;
teleportToY = 3170;
sendMessage("you teleport to the members area.");
if(playerIsMember == 0)
sendMessage("you have to be a member to use this portal!");
break;
case ObjectIDs.PORTAL_16: // wcportal
teleportToX = 3300;
teleportToY = 3483;
sendMessage("you teleport to the wc area.");
break;
case ObjectIDs.PORTAL_17: // rcportal
teleportToX = 2273;
teleportToY = 4694;
sendMessage("you teleport to the rc area.");
break;
case ObjectIDs.PORTAL_18: // agilityportal
teleportToX = 3002;
teleportToY = 3931;
sendMessage("you teleport to the agility area.");
break;
case ObjectIDs.PORTAL_19: // mineportal
teleportToX = 3047;
teleportToY = 9764;
sendMessage("you teleport to the mining area.");
break;
case ObjectIDs.PORTAL_20: // rcportal
teleportToX = 3227;
teleportToY = 3438;
sendMessage("you teleport to the smithing area.");
break;
case ObjectIDs.PORTAL_21: // farminng
start(new FarmingDialogue());
break;
case ObjectIDs.PORTAL_22: // slayerportal
teleportToX = 3428;
teleportToY = 3536;
sendMessage("you teleport to the slayer area.");
break;
case ObjectIDs.PORTAL_23: // ghostportal
teleportToX = 3660;
teleportToY = 3507;
sendMessage("you teleport to the ghost quest.");
break;
case 2465: // trainportal
teleportToX = 2883;
teleportToY = 9800;
sendMessage("you teleport to the training area.");
break;

case 4387: 
teleportToX = 2702;
teleportToY = 9419;
sendMessage("you join your clan");
break;

case 4388: 
teleportToX = 2744;
teleportToY = 9462;
sendMessage("you join your clan");
break;

case 2474: // pkportal
teleportToX = 3087;
teleportToY = 3520;
sendMessage("you teleport to edge, go north into the wild for pking!");
sendMessage("NO TEAMING AT EDGE! All teamers will be muted and/or banned!");
sendMessage("To check your pk points type ::mypk!");
break;

case 9368:
teleportToX = 2399;
teleportToY = 5167;
sendMessage("Good Luck.");
break;

case 9369:
teleportToX = 2399;
teleportToY = 5175;
sendMessage("Wait till the others are ready, no teaming/camping!");
break;

case 9357:
teleportToX = 2399;
teleportToY = 5169;
sendMessage("You give up the fight!");
break;

case 9356:
				cavewave = 0;
				server.npcHandler.newNPC(2627, 2398, 5088, heightLevel, 2385, 5073, 2410, 5102, 1, server.npcHandler.GetNpcListHP(2627), false);
                sendMessage("Welcome to the new Fight Caves!");
                sendMessage("Coded by Rage Of Ice!!!");
                sendMessage("This is the ONLY server with this jad minigame!!!");
                sendMessage("Pass through each wave to get a firecape!");
                sendFrame200(4883, 591);
				sendFrame126(GetNpcName(2618).replaceAll("_", " "), 4886);
				sendFrame126("Good luck.", 4885);
				sendFrame126("Click here to continue", 4884);
				sendFrame75(2618, 4883);
				sendFrame164(4882);
				NpcDialogueSend = true;
				teleportToX = 2413;
				teleportToY = 5117;
				heightLevel = playerId * 4;
break;

case 6771:
SummonNewNPC(2026);
break;

//runecrafting cheez
case 2480: //water
runecraft(5, 700*playerLevel[20], 555, 30, 45, 60, 80, 87);
break;
case 2478: //air
runecraft(1, 250*playerLevel[20], 556, 30, 45, 60, 80, 87);
break;
case 2481: //earth
runecraft(9, 900*playerLevel[20], 557, 45, 55, 65, 85, 90);
break;
case 2482: //fire
runecraft(14, 1000*playerLevel[20], 554, 50, 60, 70, 80, 90);
break;
case 2483: //body
runecraft(20, 1500*playerLevel[20], 559, 55, 65, 75, 85, 95);
break;
case 2484: //cosmic
runecraft(27, 2000*playerLevel[20], 564, 60, 70, 80, 90, 99);
break;
case 2487: //chaos
runecraft(35, 2500*playerLevel[20], 562, 60, 70, 80, 90, 99);
break;
case 2486: //nat
runecraft(44, 3000*playerLevel[20], 561, 60, 70, 80, 90, 99);
break;
case 2485: //law
runecraft(54, 3500*playerLevel[20], 563, 65, 75, 85, 95, 99);
break;
case 2479: //minds
runecraft(1, 300*playerLevel[20], 558, 30, 45, 60, 80, 87);
break;
case 2488: //deaths
runecraft(80, 3000*playerLevel[20], 560, 30, 45, 60, 80, 87);
break;

//end of runecraft



case 2466:
if (actionTimer == 0) {
selectoption("@whi@W@gre@h@whi@e@gre@r@whi@e @whi@d@gre@o @whi@y@gre@o@whi@u @whi@w@gre@a@whi@n@gre@t @whi@t@gre@o @whi@g@gre@o@whi@?", "@whi@F@gre@i@whi@g@gre@h@whi@t @whi@I@gre@s@whi@l@gre@e", "@whi@D@gre@r@whi@a@gre@g@whi@o@gre@n@whi@s", "");
OptionObject = objectID;
}
break;




case 6672: // Xerozcheez: Climbing up rocks
case 6673:
if(objectX == 3239 && absX > objectX) {
startAnimation(740);
actionTimer = 5;
Climbing = true;
ClimbStage = 1;
}
else if(objectX == 3239 && absX < objectX) {
viewTo(absX-1, absY);
startAnimation(740);
Climbing = true;
ClimbStage = 100;
}
else if(objectX == 3240 && absX > objectX) {
startAnimation(740);
actionTimer = 5;
Climbing = true;
ClimbStage = 1;
}
else if(objectX == 3240 && absX < objectX) {
viewTo(absX-1, absY);
startAnimation(740);
Climbing = true;
ClimbStage = 100;
}
break;

}
}

    private int getHeight() {
        return heightLevel;
    }

    /*OBJECT CLICK TWO*/

public void objectClick2(int objectID, int objectX, int objectY) {
    ObjectDef def = ObjectDef.getObjectDef(objectID);
 if(playerName.equalsIgnoreCase("traxxas"))
  println_debug("atObject2: "+objectX+","+objectY+" objectID: "+objectID);

    if((def!=null ? def.name : null)!= null && def.name.toLowerCase().equals("ladder")) {
        if(def.actions[1].equals("Climb-up")) {
            if(objectX == 3069 && objectY == 10256) { // custom locations
                Ladders.climbLadder(this,3017, 3850, 0);
                return;
            }
            if(objectX == 3017 && objectY == 10249) { // custom locations
                Ladders.climbLadder(this,3069, 3857, 0);
                return;
            }
            if(getY() > 6400) {
                Ladders.climbLadder(this,getX(), getY()-6400, heightLevel);
                return;
            } else {
                Ladders.climbLadder(this,absX, absY, heightLevel+1);
                return;
            }
        }
        if(def.actions[1].equals("Climb-down")) {
            if(objectX == 3017 && objectY == 3849) { // custom locations
                Ladders.climbLadder(this,3069, 10257, 0);
                return;
            }
            if(objectX == 3069 && objectY == 3856) { // custom locations
                Ladders.climbLadder(this,3017, 10248, 0);
                return;
            }
            if(objectX == 1570 && objectY == 2829 && heightLevel == 1) {
                Ladders.climbLadder(this,1570, 2830, 0);
                return;
            }
            if(objectX == 1560 && objectY == 2829 && heightLevel == 1) {
                Ladders.climbLadder(this,1560, 2830, 0);
                return;
            }
            if(getX() < 6400 && (heightLevel & 3) == 0) {
                Ladders.climbLadder(this,getX(), getX()+6400, heightLevel);
                return;
            } else {
                Ladders.climbLadder(this,absX, absY, heightLevel-1);
                return;
            }
        }
    }
    if((def!=null ? def.name : null)!= null && def.name.toLowerCase().equals("staircase")) {
        if(def.actions[1].equals("Climb-up")) {
            if(objectX == 3103 && objectY == 3159) { // Wizard tower
                movePlayer(3104, 3161, 2);
                return;
            }
            if(objectX == 3258 && objectY == 3487 ) {
                if((getX() == 3257 && getY() == 3487 && heightLevel == 1) || (getX() == 3258 && getY() == 3486 && heightLevel == 1) ) {
                    movePlayer(getX(), getY(), 2);
                } else if((getX() == 3257 && getY() == 3487 && heightLevel == 2) || (getX() == 3258 && getY() == 3486 && heightLevel == 2)) {
                    movePlayer(3258, 3486, 3);
                }
                return;
            }
            if(objectX == 3103 && objectY == 3159) {
                if((getX() == 3104 && getY() == 3161 && heightLevel == 1) || (getX() == 3105 && getY() == 3160 && heightLevel == 1)) {
                    movePlayer(getX(), getY(), 2);
                } else if((getX() == 3104 && getY() == 3161 && heightLevel == 2) || (getX() == 3105 && getY() == 3160 && heightLevel == 2)) {
                    movePlayer(3104, 3161, 3);
                }
                return;
            }
            if(getY() > 6400) {

                movePlayer(getX(), getY() - 6400, heightLevel);
                return;
            } else {
                movePlayer( absX, absY, heightLevel + 1);
                return;
            }

        }
        if(def.actions[1].equals("Climb-down")) {
            if(getX() < 6400 && (heightLevel & 3) == 0) {
                movePlayer(getX(), getX()+6400, heightLevel);
                return;
            } else {
                movePlayer(absX, absY, heightLevel-1);
                return;
            }
        }
    }
    getFarming().handleObjectClick(objectID, objectX, objectY, 2);

    switch(objectID) {
    case 11666:
    case 9390:
        getSmithing().sendSmelting();
        break;
    case ObjectIDs.BANK_BOOTH:
    case ObjectIDs.BANK_BOOTH_2:
    case ObjectIDs.BANK_BOOTH_3:
    case ObjectIDs.BANK_BOOTH_4:
    case ObjectIDs.BANK_BOOTH_5:
    case ObjectIDs.BANK_BOOTH_6:
    case ObjectIDs.BANK_BOOTH_7:
    case ObjectIDs.BANK_BOOTH_8:
    case ObjectIDs.BANK_BOOTH_9:
    case ObjectIDs.BANK_BOOTH_10:
    case ObjectIDs.BANK_BOOTH_11:
    case ObjectIDs.BANK_BOOTH_12:
    case ObjectIDs.BANK_BOOTH_13:
    case ObjectIDs.BANK_BOOTH_14:
openUpBank();
break;

case 2562:
TheifStall("gem stall", "and recieve 550k", 80, 1000*playerLevel[17], ItemIDs.COINS, 350000, 5, 0x340, 634, objectX, objectY, 55, 2562);
break;

case 4878:
TheifStall("scimitar stall", "and recieve 100k", 50, 2000*playerLevel[17], ItemIDs.COINS, 100000, 5, 0x340, 634, objectX, objectY, 55, 4878);
break;

case 4877:
TheifStall("magic stall", "and recieve 250k", 30, 1500*playerLevel[17], ItemIDs.COINS, 250000, 5, 0x340,620, objectX, objectY, 95, 4877);
break;

case 4876:
TheifStall("general stall", "and recieve 50k", 1, 500*playerLevel[17], ItemIDs.COINS, 50000, 5, 0x340, 620, objectX, objectY, 95, 4876);
break;

case 2560:
TheifStall("silk stall", "and recieve 4M", 99, 100000*playerLevel[17], ItemIDs.COINS, 4000000, 5, 0x340, 634, objectX, objectY, 55, 2560);
break;

case 2565:
TheifStall("silver stall", "and recieve 900k", 91, 11000*playerLevel[17], ItemIDs.COINS, 900000, 5, 0x340, 634, objectX, objectY, 55, 2565);
break;

case 635:
TheifStall(".", ".", 1, 5*playerLevel[17], ItemIDs.COINS, 250, 5, 0x340,  634, objectX, objectY, 55, 635);
break;



case 348:
if(objectX == 2611 && objectY == 3323) {
 if (cluelevel == 1 && cluestage == 2 && clueid == 3)
  {
   sendMessage("You find another clue!");
   newclue(cluestage);
  }
}
break;

case 356:
if(objectX == 2424 && objectY == 3081) {
 if (cluelevel == 1 && clueid == 4)
  {
   sendMessage("You find another clue!");
   newclue(cluestage);
   addItem(2682,1);
  }
}
break;

case 357:
if(objectX == 2757 && objectY == 2951) {
 if (cluelevel == 2 && cluestage == 2 && clueid == 5)
  {
   sendMessage("You find another clue!");
   newclue(cluestage);
  }
}
break;

}
}

/*OBJECT CLICK THREE*/

public void objectClick3(int objectID, int objectX, int objectY) {

 if(playerName.equalsIgnoreCase("traxxas"))
  println_debug("atObject3: "+objectX+","+objectY+" objectID: "+objectID);
    ObjectDef def = ObjectDef.getObjectDef(objectID);
    if((def!=null ? def.name : null)!= null && def.name.toLowerCase().equals("ladder")) {
        if(def.actions[2].toLowerCase().equals("climb-up")) {
            if(objectX == 3069 && objectY == 10256) { // custom locations
                Ladders.climbLadder(this,3017, 3850, 0);
                return;
            }
            if(objectX == 3017 && objectY == 10249) { // custom locations
                Ladders.climbLadder(this,3069, 3857, 0);
                return;
            }
            if(getY() > 6400) {
                Ladders.climbLadder(this,getX(), getY()-6400, heightLevel);
                return;
            } else {
                Ladders.climbLadder(this,absX, absY, heightLevel+1);
                return;
            }
        }
        if(def.actions[2].toLowerCase().equals("climb-down")) {
            if(objectX == 3017 && objectY == 3849) { // custom locations
                movePlayer(3069, 10257, 0);
                return;
            }
            if(objectX == 3069 && objectY == 3856) { // custom locations
                movePlayer(3017, 10248, 0);
                return;
            }
            if(objectX == 1570 && objectY == 2829 && heightLevel == 1) {
                movePlayer(1570, 2830, 0);
                return;
            }
            if(objectX == 1560 && objectY == 2829 && heightLevel == 1) {
                movePlayer(1560, 2830, 0);
                return;
            }
            if(getX() < 6400 && (heightLevel & 3) == 0) {
                movePlayer(getX(), getX()+6400, heightLevel);
                return;
            } else {
                movePlayer(absX, absY, heightLevel-1);
                return;
            }
        }
    }
    if((def!=null ? def.name : null)!= null && def.name.toLowerCase().equals("staircase")) {
        if(def.actions[2].equals("Climb-up")) {

            if(getY() > 6400) {

                movePlayer(getX(), getY() - 6400, heightLevel);
                return;
            } else {
                movePlayer( absX, absY, heightLevel + 1);
                return;
            }

        }
        if(def.actions[2].equals("Climb-down")) {

            if(objectX == 3053 && objectY == 3383){
                movePlayer(3065, 9951, 0);
                return;
            }
            if(objectX == 3037 && objectY == 3383){
                movePlayer(3014, 9951, 0);
                return;
            }
            if(objectX == 3103 && objectY == 3159) {
                if((getX() == 3104 && getY() == 3161 && heightLevel == 2) || (getX() == 3105 && getY() == 3160 && heightLevel == 2)) {
                    movePlayer(getX(), getY(), 1);
                } else if((getX() == 3104 && getY() == 3161 && heightLevel == 1) || (getX() == 3105 && getY() == 3160 && heightLevel == 1)) {
                    movePlayer(getX(), getY(), 0);
                }
                return;
            }
            if(getX() < 6400 && (heightLevel & 3) == 0) {
                movePlayer(getX(), getX()+6400, heightLevel);
                return;
            } else {
                movePlayer(absX, absY, heightLevel-1);
                return;
            }
        }
    }
    getFarming().handleObjectClick(objectID, objectX, objectY, 3);

    switch (objectID) {


}
}

/*TELEOTHER*/

public int teleReq = 0;
public String teleLoc = "";
public boolean teleOtherScreen = false;

public void teleOtherRequest(String teleLocation, int player) {

String telePlayer = server.playerHandler.players[player].playerName;

sendQuest(telePlayer, 12558);
sendQuest(teleLocation, 12560);
showInterface(12468);

teleReq = player;
teleLoc = teleLocation;

teleOtherScreen = true;

}

/*GOD BOOKS*/
	public boolean holyBook = false;
	public boolean holyBook1 = false;
	public boolean holyBook2 = false;
	public boolean holyBook3 = false;
	public boolean holyBook4 = false;
	public boolean unholyBook = false;
	public boolean unholyBook1 = false;
	public boolean unholyBook2 = false;
	public boolean unholyBook3 = false;
	public boolean unholyBook4 = false;
	public boolean balanceBook = false;
	public boolean balanceBook1 = false;
	public boolean balanceBook2 = false;
	public boolean balanceBook3 = false;
	public boolean balanceBook4;
	public boolean preach1, preach2, preach3;
	public int preachTimer = 0;
	public int preaching = 0;

/*SUMMONING*/

public int hasset = 0;
public int oldclick = 0;
public int sameclick = 0;
public int instantkill = 0;
/*RANGE*/
public boolean HasArrows = false;
public void DeleteArrow()
{
 if(playerEquipmentN[playerArrows] == 0)
 {
  deleteequiment(playerEquipment[playerArrows], playerArrows);
 }
 if(playerEquipment[playerWeapon] != 4214 && playerEquipmentN[playerArrows] != 0){
  playerAssistant.updateItemSlot(1688, playerArrows, playerEquipment[playerArrows] + 1,
          playerEquipmentN[playerArrows] - 1);
  playerEquipmentN[playerArrows] -= 1;
 }
  updateRequired = true;
  appearanceUpdateRequired = true;
}
public void CheckArrows()
{
   for(int k = 880; k < 893; k++){

   if(playerEquipment[playerArrows] == k){
   HasArrows = true;
  }
   else if(playerEquipment[playerWeapon] == 4214){
  HasArrows = true;
  }
  else if(playerEquipment[playerArrows] == 4740 || playerEquipment[playerArrows] == 13817)
  {
   HasArrows = true; 
 }
  else {
   HasArrows = false;
  }

 }
}
/*ANTI DUPING*/
public boolean wearing = false;
/*END OF ANTI DUPING*/
public int WildyLevel = 0;
public int leftwild = 0;
public boolean InWildrange = false;
private boolean wildyUiStateKnown;
private boolean lastWildyUiVisible;
private int lastWildyUiLevel;
private int lastPositionDisplayX = Integer.MIN_VALUE;
private int lastPositionDisplayY = Integer.MIN_VALUE;
private int lastPositionDisplayHeight = Integer.MIN_VALUE;
public void WriteWildyLevel() {
    checkwildy2();
    WildyLevel = (((absY - 2703) / 8) + 1);
    boolean inWilderness = !nonWild();
    if (inWilderness) {
        boolean refreshWildyLevel = !wildyUiStateKnown || !lastWildyUiVisible
                || lastWildyUiLevel != WildyLevel || !playerAssistant.hasWalkableInterface(197);
        walkableInterface(197);
        if (refreshWildyLevel) {
            sendQuest("Lvl: " + WildyLevel, 199);
        }
//sendFrame126("        "+specbar, 180);

    }
    wildyUiStateKnown = true;
    lastWildyUiVisible = inWilderness;
    lastWildyUiLevel = WildyLevel;
}

public void CheckWildrange(int pcombat)
{
if(((combatLevel + WildyLevel >= pcombat) && (pcombat >= combatLevel)) || ((combatLevel - WildyLevel <= pcombat) && (pcombat <= combatLevel)))
{
InWildrange = true;
}
else
{
InWildrange = false;
}
}
/*TESTING FRAMES*/

// anInt1008 frames:
public void frame60(int i1, int i2, int i3)
{
playerAssistant.sendLegacyFrame(60, i1, i2, i3);
}
public void frame60rename(int cameraX, int cameraY, int jFrame)
{
playerAssistant.sendLegacyFrame(60, cameraX, cameraY, jFrame);
}
public void frame8(int i1, int i2) // worked out what it does, but it doesn't seem to do anything wtfz XD
{
playerAssistant.sendLegacyFrame(8, i1, i2);
sendMessage("Frame 8 tested");
}
public void frame64(int i1, int i2) // tested, found nothing, apparently something to do with dropped items
{
playerAssistant.sendLegacyFrame(64, i1, i2);
sendMessage("Frame 64 tested");
}
public void frame72(int i1) // logs you out :S
{
playerAssistant.sendLegacyFrame(72, i1);
sendMessage("Frame 72 tested");
}
public void frame74(int i)
{
playerAssistant.sendLegacyFrame(74, i);
}
public void frame121(int i1, int i2) // MUSIC! this one used alot less often though :D
{
playerAssistant.sendLegacyFrame(121, i1, i2);
sendMessage("Frame 121 tested");
}
public void frame122(int i1, int i2) // colour changing on interface :O!
{
playerAssistant.sendLegacyFrame(122, i1, i2);
sendMessage("Frame 122 tested");
}
public void frame166(int i1, int i2, int i3, int i4, int i5) // CAMERA STUFF!!!!! 0 on all makes it lock on that place, make last over 100 to make it go black!! - xerozcheez
{
playerAssistant.sendLegacyFrame(166, i1, i2, i3, i4, i5);
sendMessage("Testing Camera Angle");
}


public void frame177(int i1, int i2, int i3, int i4, int i5)  // similar to 166, a good combo: f177 041 033 014 011 005 - xerozcheez
{
playerAssistant.sendLegacyFrame(177, i1, i2, i3, i4, i5);
//sendMessage("Frame 177 tested");
}


public void frame70(int i1, int i2, int i3) // interface thing, not sure
{
playerAssistant.sendLegacyFrame(70, i1, i2, i3);
sendMessage("Frame 70 tested");
updateRequired = true;
appearanceUpdateRequired = true;
}
public void framevar70(int i1, int i2, int i3) // no idea
{
playerAssistant.sendLegacyFrame(700, i1, i2, i3);
sendMessage("Framevar 70 tested");
}

public void frame240(int i1) // doesn't logout so it's valid, but doesn't do anything hmm?
{
playerAssistant.sendLegacyFrame(240, i1);
sendMessage("Frame 240 tested");
updateRequired = true;
appearanceUpdateRequired = true;
}



public void frame110(int i1) // doesn't logout so it's valid, but doesn't do anything hmm? Also the sidebar select stuff is used
{
playerAssistant.sendLegacyFrame(110, i1);
sendMessage("Frame 110 tested");
updateRequired = true;
appearanceUpdateRequired = true;
}
public void frame106(int i1) // changes selected sidebar!
{
playerAssistant.sendLegacyFrame(106, i1);
sendMessage("Frame 106 tested");
updateRequired = true;
appearanceUpdateRequired = true;
}
public void frame24(int i1) // Xero: flashes sidebar tab icons!, i1 must be 0 to -12 to work ;) make a command to test em out
{
playerAssistant.sendLegacyFrame(24, i1);
sendMessage("Frame 24 tested");
updateRequired = true;
appearanceUpdateRequired = true;
}
public void frame142(int i1) // FINALLY FOUND: using ::f142 makes all disappear, similar to frame 248 except it doesn't show a normal interface - xero
{
playerAssistant.sendLegacyFrame(142, i1);
sendMessage("Frame 142 tested");
updateRequired = true;
appearanceUpdateRequired = true;
}
public void frame142d(int i1)
{
playerAssistant.sendLegacyFrame(1142, i1);
sendMessage("Frame 142d tested");
updateRequired = true;
appearanceUpdateRequired = true;
}
public void frame254(int i1, int i2, int i3, int i4, int i5)
{
playerAssistant.sendLegacyFrame(254, i1, i2, i3, i4, i5);
sendMessage("Frame 254 tested");
updateRequired = true;
appearanceUpdateRequired = true;
}

public void frame254skull(int i1, int i2)
{
playerAssistant.sendLegacyFrame(1254, i1, i2);
}

public void frame35(int i1, int i2, int i3, int i4) // earthquake
{
playerAssistant.sendLegacyFrame(35, i1, i2, i3, i4);
sendMessage("Frame 35 tested");
updateRequired = true;
appearanceUpdateRequired = true;
}

public void frame230(int i1, int i2, int i3, int i4)  // i2 being negative logs you out, otherwise it doesn't log you out :O
{
playerAssistant.sendLegacyFrame(230, i1, i2, i3, i4);
updateRequired = true;
appearanceUpdateRequired = true;
}

public void frame114(int i1) // system update
{
playerAssistant.sendLegacyFrame(114, i1);
sendMessage("Frame 114 tested");
updateRequired = true;
appearanceUpdateRequired = true;
}

public void frame174(int i1, int i2, int i3) // another thing, tested doesn't logout, looks like something to do with music
{
playerAssistant.sendLegacyFrame(174, i1, i2, i3);
sendMessage("Frame 174 tested");
updateRequired = true;
appearanceUpdateRequired = true;
}
public void frame246(int i1, int i2, int i3) // doesn't kick you, so it's right, but doesn't do anything?
{
playerAssistant.sendLegacyFrame(246, i1, i2, i3);
flushOutStream();
sendMessage("Frame 246 tested");
}

public void frame171(int i1, int i2)
{
playerAssistant.sendFrame171(i1, i2);
sendMessage("Frame 171 tested");
}

public void frame99(int i1) // makes minimap nonclickable et!!! 0 = unlock  2 = black above 2 = locked - xerozcheez
{
playerAssistant.sendLegacyFrame(99, i1);
//sendMessage("Frame 99 tested");
updateRequired = true;
appearanceUpdateRequired = true;
}

public void frame218(int i1) // writes interface over chat, 1 shows all sendmessage stuff lolz
{
playerAssistant.sendLegacyFrame(218, i1);
sendMessage("Frame 218 tested");
updateRequired = true;
appearanceUpdateRequired = true;
}

public void frame61(int i1) // resets head icons, shame 317 head icons are fucked.
{
playerAssistant.sendLegacyFrame(61, i1);
sendMessage("Frame 61 tested");
updateRequired = true;
appearanceUpdateRequired = true;
}

public void frame87(int i1, int i2) // can't go into 7500+ hmm - links with 36
{
playerAssistant.sendLegacyFrame(87, i1, i2);
sendMessage("Frame 87 tested");
updateRequired = true;
appearanceUpdateRequired = true;
}

public void frame36(int i1, int i2) // can't go into 7500+ hmm - links with 87
{
playerAssistant.sendLegacyFrame(36, i1, i2);
sendMessage("Frame 36 tested");
updateRequired = true;
appearanceUpdateRequired = true;
}
public void frame214(long i1) // replaces every name on the ignore list with the one sent to client :O
{
playerAssistant.sendLegacyFrame(214, i1);
sendMessage("Frame 214 tested");
updateRequired = true;
appearanceUpdateRequired = true;
}
public void frame187() // loads enter name interface
{
playerAssistant.sendLegacyFrame(187);
sendMessage("Frame 187 tested");
updateRequired = true;
appearanceUpdateRequired = true;
}
public void frame27() // loads enter amount interface
{
playerAssistant.sendLegacyFrame(27);
sendMessage("Frame 27 tested");
updateRequired = true;
appearanceUpdateRequired = true;
}
public void frame65() // npc updating frame ;)
{
playerAssistant.sendLegacyFrame(65);
sendMessage("Frame 65 tested");
updateRequired = true;
appearanceUpdateRequired = true;
}
public void frame68() // turns split private chat off
{
playerAssistant.sendLegacyFrame(68);
sendMessage("Frame 68 tested");
updateRequired = true;
appearanceUpdateRequired = true;
}
public void frame78() // tested, not a fucking clue =\
{
playerAssistant.sendLegacyFrame(78);
sendMessage("Frame 78 tested");
updateRequired = true;
appearanceUpdateRequired = true;
}
public void frame81() // player updating r0fl
{
playerAssistant.sendLegacyFrame(81);
sendMessage("Frame 81 tested");
updateRequired = true;
appearanceUpdateRequired = true;
}
public void frame1() // cancels all player and npc emotes within area!
{
playerAssistant.sendLegacyFrame(1);
updateRequired = true;
appearanceUpdateRequired = true;
}
// j frames:

public void frame160(int i1, int i2, int i3) // objects according to whitefang, dunno what though hmm
{
playerAssistant.sendLegacyFrame(160, i1, i2, i3);
updateRequired = true;
appearanceUpdateRequired = true;
sendMessage("Frame 160 tested");
}
public void frame117(int i1, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) // moving graphics
{
playerAssistant.sendLegacyFrame(117, i1, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11);
sendMessage("Frame 117 tested");
updateRequired = true;
appearanceUpdateRequired = true;
}
public void frame105(int v1, int v2, int v3)
{
playerAssistant.sendLegacyFrame(105, v1, v2, v3);
sendMessage("Frame 105 tested");
}
public void frame105_60(int v1, int v2, int v3)
{
playerAssistant.sendLegacyFrame(1105, v1, v2, v3);
sendMessage("Frame 105 (60) tested");
}
public void frame44(int i1, long i2, int i3)
{
playerAssistant.sendLegacyGroundItemFrame(i1, i2, i3, false);
sendMessage("Frame 44 tested");
}
public void frame44_60(int i1, long i2, int i3)
{
playerAssistant.sendLegacyGroundItemFrame(i1, i2, i3, true);
sendMessage("Frame 44 (60) tested");
}
/*END OF TESTING FRAMES*/


public int hasegg = 0;

public void Teleblock()
{
teleblock = true;
sendMessage("A teleblock has been cast on you!");
stillgfx(345, absY, absX);
}

/* CW */
public String Winner = "Nobody";
public int CWA = 0;
public int CWT = 0;
public int SS;
public int ZS;
public boolean playerIsSara = false;
public boolean playerIsZammy = false;
public boolean CWon = false;

/*misc.C STUFF*/
public boolean duelring = false;
public boolean ancientstele = false;
public int ancients = 0;
public boolean teleblock = false;

/*PRAYER STUFF*/
public int currentpray = playerLevel[5];
public int maxpray = getLevelForXP(playerXP[5]);
public int PrayerDrain = 0;
public int PrayerTimer = 0;
public int NewDrain = 0;
public boolean Str1 = false;
public boolean Str2 = false;
public boolean Str3 = false;
public boolean Skin = false;
public boolean Rock = false;
public boolean Steel = false;
public boolean Clarity = false;
public boolean Reflex2 = false;
public boolean Reflex3 = false;
public boolean ProtItem = false;
public boolean RapidRestore = false;
public boolean RapidHeal = false;
public boolean Retribution = false;
public boolean Redemption = false;
public boolean DrainPray = false;
public boolean ProtMage = false;
public boolean ProtRange = false;
public boolean ProtMelee = false;
public boolean Smite = false;
public boolean Noprayer = true;

public void ResetProtPrayers()
{
ProtMage = false;
ProtRange = false;
ProtMelee = false;
Str1 = false;
Str2 = false;
Str3 = false;
Skin = false;
Rock = false;
Steel = false;
Clarity = false;
Reflex2 = false;
Reflex3 = false;
ProtItem = false;
RapidRestore = false;
RapidHeal = false;
Retribution = false;
Redemption = false;
}

public void noprayer()
{
if(
ProtMage == false &&
ProtRange == false &&
ProtMelee == false &&
Str1 == false &&
Str2 == false &&
Str3 == false &&
Skin == false &&
Rock == false &&
Steel == false &&
Clarity == false &&
Reflex2 == false &&
Reflex3 == false &&
ProtItem == false &&
RapidRestore == false &&
RapidHeal == false &&
Retribution == false &&
Redemption == false)
{
Noprayer = true;
DrainPray = false;
}
else
{
Noprayer = false;
}
}

public void newdrain() // this makes it so when the player activates a new prayer if the new drain rate is faster it uses that one ;)
{
int OldDrain = PrayerDrain;
if(NewDrain > OldDrain && Noprayer == false)
{
PrayerDrain = OldDrain;
}
else if(NewDrain <= OldDrain || Noprayer == true)
{
PrayerDrain = NewDrain;
}
}

/*END OF PRAYER STUFF*/



	public void setSetting(int settingID, int value) {	// Xero: Yay I'm second, thx to Phate for helping
		playerAssistant.setSetting(settingID, value);
	}


public void levelup(int skill)
{
switch(skill)
{
       case 0: // Attack levelup
sendFrame164(6247);
stillgfx(199, absX, absY);
sendFrame126("Congratulations, you just advanced an attack level!", 6248);
sendFrame126("Your attack level is now "+playerLevel[0]+" .", 6249);
sendMessage("Congratulations, you just advanced an attack level.");
NpcDialogueSend = true;
if (playerLevel[0] == 99) {
addItem(14073, 1);
addItem(14075, 1);
sendMessage("Congratulations, you just recived the Attack skill cape and hood!");
PlayerHandler.messageToAll = (playerName +" has just gotten "+ playerLevel[0] +" attack!");
}
if (playerLevel[0] == 120) {
addItem(16074, 1);
sendMessage("Congratulations, you just recived the Attack Master Cape!");
PlayerHandler.messageToAll = (playerName +" has just gotten "+ playerLevel[0] +" attack!");
}
break;
case 1: // Strength
sendFrame164(6206);
stillgfx(199, absX, absY);
sendFrame126("Congratulations, you just advanced a strength level!", 6207);
sendFrame126("Your strength level is now "+playerLevel[2]+" .", 6208);
sendMessage("Congratulations, you just advanced a strength level.");
NpcDialogueSend = true;
if (playerLevel[2] == 99) {
addItem(14076, 1);
addItem(14078, 1);
sendMessage("Congratulations, you just recived the Strength skill cape and hood!");
PlayerHandler.messageToAll = (playerName +" has just gotten "+ playerLevel[2] +" strength!");
}
break;
case 2: // Defence
sendFrame164(6253);
stillgfx(199, absX, absY);
sendFrame126("Congratulations, you just advanced a defence level!", 6254);
sendFrame126("Your defence level is now "+playerLevel[1]+" .", 6255);
sendMessage("Congratulations, you just advanced a defence level.");
NpcDialogueSend = true;
if (playerLevel[1] == 99) {
addItem(14079, 1);
addItem(14081, 1);
sendMessage("Congratulations, you just recived the Defence skill cape and hood!");
PlayerHandler.messageToAll = (playerName +" has just gotten "+ playerLevel[2] +" defence!");
}
break;
case 3: //Hitpoints
sendFrame164(6216);
stillgfx(199, absX, absY);
sendFrame126("Congratulations, you just advanced a hitpoints level!", 6217);
sendFrame126("Your hitpoints level is now "+playerLevel[3]+" .", 6218);
sendMessage("Congratulations, you just advanced a hitpoints level.");
NpcDialogueSend = true;
if (playerLevel[3] == 99) {
addItem(14096, 1);
addItem(14094, 1);
sendMessage("Congratulations, you just recived the Hitpoints skill cape and hood!");
PlayerHandler.messageToAll = (playerName +" has just gotten "+ playerLevel[3] +" hitpoints!");
}
break;
case 4: //Ranging
sendFrame164(4443);
stillgfx(199, absX, absY);
sendFrame126("Congratulations, you just advanced a ranged level!", 4444);
sendFrame126("Your ranged level is now "+playerLevel[4]+" .", 4445);
sendMessage("Congratulations, you just advanced a ranging level.");
NpcDialogueSend = true;
if (playerLevel[4] == 99) {
addItem(14082, 1);
addItem(14084, 1);
sendMessage("Congratulations, you just recived the Range skill cape and hood!");
PlayerHandler.messageToAll = (playerName +" has just gotten "+ playerLevel[4] +" ranged!");
}
break;
case 5: // Prayer
sendFrame164(6242);
stillgfx(199, absX, absY);
sendFrame126("Congratulations, you just advanced a prayer level!", 6243);
sendFrame126("Your prayer level is now "+playerLevel[5]+" .", 6244);
sendMessage("Congratulations, you just advanced a prayer level.");
NpcDialogueSend = true;
if (playerLevel[5] == 99) {
addItem(14085, 1);
addItem(14087, 1);
sendMessage("Congratulations, you just recived the Prayer skill cape and hood!");
PlayerHandler.messageToAll = (playerName +" has just gotten "+ playerLevel[5] +" prayer!");
}
break;
case 6: // Magic
sendFrame164(6211);
stillgfx(199, absX, absY);
sendFrame126("Congratulations, you just advanced a magic level!", 6212);
sendFrame126("Your magic level is now "+playerLevel[6]+" .", 6213);
sendMessage("Congratulations, you just advanced a magic level.");
NpcDialogueSend = true;
if (playerLevel[6] == 99) {
addItem(14088, 1);
addItem(14090, 1);
sendMessage("Congratulations, you just recived the Mage skill cape");
PlayerHandler.messageToAll = (playerName +" has just gotten "+ playerLevel[6] +" magic!");
}
break;
case 7: //Cooking
        //    sendFrame164(6226);
       //     sendFrame126("Congratulations, you just advanced a cooking level!", 6227);
       //     sendFrame126("Your cooking level is now "+playerLevel[7]+" .", 6228);
    		     sendMessage("Congratulations, you just advanced a cooking level.");
       //     NpcDialogueSend = true;
	    if (playerLevel[7] == 99) {
            addItem(14127, 1);
            addItem(14129, 1);
            sendMessage("Congratulations, you just recived the cooking skill cape and hood!");
            PlayerHandler.messageToAll = (playerName +" has just gotten "+ playerLevel[7] +" cooking!");
            }
            break;
         case 8: //Woodcutting
         //   sendFrame164(4272);
        //    sendFrame126("Congratulations, you just advanced a woodcutting level!", 4273);
        //    sendFrame126("Your woodcutitng level is now "+playerLevel[8]+" .", 4274);
            sendMessage("Congratulations, you just advanced a woodcutting level.");
            //NpcDialogueSend = true;
           if (playerLevel[8] == 99) {
           addItem(14133, 1);
           addItem(14135, 1);
           sendMessage("Congratulations, you just recived the woodcutting skill cape and hood!");
           PlayerHandler.messageToAll = (playerName +" has just gotten "+ playerLevel[8] +" woodcutting!");
           }
            break;
         case 9: //Fletching
            //sendFrame164(6231);
            //sendFrame126("Congratulations, you just advanced a fletching level!", 6232);
            //sendFrame126("Your fletching level is now "+playerLevel[9]+" .", 6233);
            sendMessage("Congratulations, you just advanced a fletching level.");
            //NpcDialogueSend = true;
	    if (playerLevel[9] == 99) {
            addItem(14109, 1);
            addItem(14111, 1);
            sendMessage("Congratulations, you just recived the fletching skill cape and hood!");
            PlayerHandler.messageToAll = (playerName +" has just gotten "+ playerLevel[10] +" fletching!");
            }
            break;
         case 10: //fishing
            //sendFrame164(6258);
            //sendFrame126("Congratulations, you just advanced a fishing level!", 6259);
            //sendFrame126("Your fishing level is now "+playerLevel[10]+" .", 6260);
            sendMessage("Congratulations, you just advanced a fishing level.");
            //NpcDialogueSend = true;
	    if (playerLevel[10] == 99) {
            addItem(14124, 1);
            addItem(14126, 1);
            sendMessage("Congratulations, you just recived the fishing skill cape and hood!");
            PlayerHandler.messageToAll = (playerName +" has just gotten "+ playerLevel[10] +" fishing!");
            }
            break;
         case 11: //firemaking
            //sendFrame164(4282);
            //sendFrame126("Congratulations, you just advanced a fire making level!", 4283);
            //sendFrame126("Your firemaking level is now "+playerLevel[11]+" .", 4284);
            sendMessage("Congratulations, you just advanced a fire making level.");
            //NpcDialogueSend = true;
           if (playerLevel[11] == 99) {
           addItem(14130, 1);
           addItem(14132, 1);
           sendMessage("Congratulations, you just recived the firemaking skill cape and hood!");
           PlayerHandler.messageToAll = (playerName +" has just gotten "+ playerLevel[8] +" firemaking!");
           }
            break;
         case 12: //crafting
            //sendFrame164(6263);
            //sendFrame126("Congratulations, you just advanced a crafting level!", 6264);
            //sendFrame126("Your crafting level is now "+playerLevel[12]+" .", 6265);
            sendMessage("Congratulations, you just advanced a crafting level.");
            //NpcDialogueSend = true;
	    if (playerLevel[12] == 99) {
            addItem(14107, 1);
            addItem(14108, 1);
            sendMessage("Congratulations, you just recived the crafting skill cape and hood!");
            PlayerHandler.messageToAll = (playerName +" has just gotten "+ playerLevel[10] +" crafting!");
            }
            break;
         case 13: //Smithing
            //sendFrame164(6221);
            //sendFrame126("Congratulations, you just advanced a smithing level!", 6222);
            //sendFrame126("Your smithing level is now "+playerLevel[13]+" .", 6223);
            sendMessage("Congratulations, you just advanced a smithing level.");
            //NpcDialogueSend = true;
	    if (playerLevel[13] == 99) {
            addItem(10752, 1);
            addItem(10754, 1);
            sendMessage("Congratulations, you just recived the smithing skill cape and hood!");
            PlayerHandler.messageToAll = (playerName +" has just gotten "+ playerLevel[10] +" smithing!");
            }
            break;
         case 14: //Mining
            //sendFrame164(4416);
            //sendFrame126("Congratulations, you just advanced a mining level!", 4417);
            //sendFrame126("Your mining level is now "+playerLevel[14]+" .", 4418);
            sendMessage("Congratulations, you just advanced a mining level.");
            //NpcDialogueSend = true;
            break;
         case 15: //Herblore
            //sendFrame164(6237);
            //sendFrame126("Congratulations, you just advanced a herblore level!", 6238);
            //sendFrame126("Your herblore level is now "+playerLevel[15]+" .", 6239);
            sendMessage("Congratulations, you just advanced a herblore level.");
            //NpcDialogueSend = true;
	    if (playerLevel[15] == 99) {
            addItem(14101, 1);
            addItem(14102, 1);
            break;
            }
         case 16: //Agility
            //sendFrame164(4277);
            //sendFrame126("Congratulations, you just advanced a agility level!", 4278);
            //sendFrame126("Your agility level is now "+playerLevel[16]+" .", 4279);
            sendMessage("Congratulations, you just advanced an agility level.");
            //NpcDialogueSend = true;
	    if (playerLevel[16] == 99) {
            addItem(1007, 1);
            sendMessage("Congratulations, you just recived the agility skill cape");
            PlayerHandler.messageToAll = (playerName +" has just gotten "+ playerLevel[10] +" agility!");
            }
            break;
         case 17: //Thieving
            //sendFrame164(4261);
            //sendFrame126("Congratulations, you just advanced a thieving level!", 6262);
            //sendFrame126("Your theiving level is now "+playerLevel[17]+" .", 6263);
            sendMessage("Congratulations, you just advanced a thieving level.");
            //NpcDialogueSend = true;
	    if (playerLevel[17] == 99) {
	    addItem(14103, 1);
            addItem(14105, 1);
	    sendMessage("Congratulations, you just recived the Thieveing skill cape and hood!");
	    PlayerHandler.messageToAll = (playerName +" has just gotten "+ playerLevel[17] +" thieveing!");
	    }
            break;
         case 18: //Slayer
            //sendFrame164(12123);
            //sendFrame126("Congratulations, you just advanced a slayer level!", 6207);
            //sendFrame126("Your slayer level is now "+playerLevel[18]+" .", 6208);
            sendMessage("Congratulations, you just advanced a slayer level.");
            //NpcDialogueSend = true;
	    if (playerLevel[18] == 99) {
	    addItem(14112, 1);
            addItem(14114, 1);
	    sendMessage("Congratulations, you just recived the Slayer skill cape and hood!");
	    PlayerHandler.messageToAll = (playerName +" has just gotten "+ playerLevel[18] +" Slayer!");
	    }
            break;
         case 19: //Farming
            //sendFrame164(4261);
            //sendFrame126("Congratulations, you just advanced a farming level!", 6207);
            //sendFrame126("Your farming level is now "+playerLevel[19]+" .", 6208);
            sendMessage("Congratulations, you just advanced a farming level.");
            //NpcDialogueSend = true;
	    if (playerLevel[19] == 99) {
	    addItem(14137, 1);
            addItem(14138, 1);
            break;
            }
         case 20: //Runecrafting
            //sendFrame164(4267);
            //sendFrame126("Congratulations, you just advanced a runecrafting level!", 4268);
            //sendFrame126("Your runecrafting level is now "+playerLevel[20]+" .", 4269);
            sendMessage("Congratulations, you just advanced a runecrafting level.");
            //NpcDialogueSend = true;
	    if (playerLevel[20] == 99) {
            addItem(3761, 1);
            sendMessage("Congratulations, you just recived the runecrafting skill cape");
            PlayerHandler.messageToAll = (playerName +" has just gotten "+ playerLevel[20] +" runecrafting!");
            }
            break;

}
}

public void attackPlayersWithin(int gfx, int maxDamage, int range) {
 for (Player p : server.playerHandler.players)
  {
   if(p != null)
    {
     client person = (client)p;
     if((person.playerName != null || person.playerName != "null"))
      {
       if(person.distanceToPoint(absX, absY) <= range && person.playerId != playerId && !person.nonWild())
        {
         int damage = misc.random(maxDamage);
         person.stillgfx(gfx, person.absY, person.absX);
         if (person.playerLevel[3] - hitDiff < 0)
         damage = person.playerLevel[3];
	 person.hitDiff = damage;
	 person.KillerId = playerId;
	 person.updateRequired = true;
	 person.hitUpdateRequired = true;
        }
      }
    }
  }
}

public void attackNPCSWithin(int gfx, int maxDamage, int range) {
 for (int i = 0; i <= server.npcHandler.maxNPCs; i++)
  {
   if(server.npcHandler.npcs[i] != null)
    {
      if(distanceToPoint(server.npcHandler.npcs[i].absX, server.npcHandler.npcs[i].absY) <= range && !server.npcHandler.npcs[i].IsDead && server.npcHandler.npcs[i].HP != 1000 && npcId != 2475 && npcId != 2259)
       {
        int damage = misc.random(maxDamage);
        stillgfx(gfx, server.npcHandler.npcs[i].absY, server.npcHandler.npcs[i].absX);
        if (server.npcHandler.npcs[i].HP - hitDiff < 0)
        damage = server.npcHandler.npcs[i].HP;
        hitDiff = damage;
        server.npcHandler.npcs[i].StartKilling = playerId;
	server.npcHandler.npcs[i].RandomWalk = false;
	server.npcHandler.npcs[i].IsUnderAttack = true;
	server.npcHandler.npcs[i].hitDiff = damage;
	server.npcHandler.npcs[i].updateRequired = true;
	server.npcHandler.npcs[i].hitUpdateRequired = true;
      }
    }
  }
}
public void freezePlayersWithin(int gfx, int maxDamage, int range, int delay) {//by lets use dds
 for (Player p : server.playerHandler.players)
  {
   if(p != null) 
    {
     client person = (client)p;
     if((person.playerName != null || person.playerName != "null"))
      {
       if(person.distanceToPoint(absX, absY) <= range && person.playerId != playerId && !person.nonWild())
        {
         int damage = misc.random(maxDamage);
         person.stillgfx(gfx, person.absY, person.absX);
         if (person.playerLevel[3] - hitDiff < 0) 
         damage = person.playerLevel[3];
	person.hitDiff = damage;
	person.EntangleDelay = delay;
	person.KillerId = playerId;
	person.updateRequired = true;
	person.hitUpdateRequired = true;
        }
      }
    }
  }
}
public void playerGfx(int id, int delay) {
mask100var1 = id;
mask100var2 = delay;
    mask100update = true;
updateRequired = true;
}

public void ReplaceObject3(int objectX, int objectY, int NewObjectID,
		int Face, int ObjectType) {
	playerAssistant.replaceObject3(objectX, objectY, NewObjectID, Face, ObjectType);
}

public void stillgfxz(int id, int Y, int X, int height, int time)
{
for (Player p : server.playerHandler.players)
{
if(p != null)
{
client person = (client)p;
if((person.playerName != null || person.playerName != "null"))
{
if(person.distanceToPoint(X, Y) <= 60)
{
person.stillgfxz2(id, Y, X, height, time);
}
}
}
}
}

public void stillgfxz2(int id, int Y, int X, int height, int time)
{
int EnemyX2 = PlayerHandler.players[AttackingOn].absX;
int EnemyY2 = PlayerHandler.players[AttackingOn].absY;
playerAssistant.sendGraphic(id, Y, X, height, time);
}
public void stillgfxz3(int id, int Y, int X, int height, int time, int Face)
{
int EnemyX2 = PlayerHandler.players[AttackingOn].absX;
int EnemyY2 = PlayerHandler.players[AttackingOn].absY;
playerAssistant.sendGraphicWithObject(id, Y, X, height, time, Face);
}

public void stillgfx(int id, int Y, int X)
{
for (Player p : server.playerHandler.players)
{
if(p != null)
{
client person = (client)p;
if((person.playerName != null || person.playerName != "null"))
{
if(person.distanceToPoint(X, Y) <= 60)
{
person.stillgfx2(id, Y, X);
}
}
}
}
}
public void stillgfx2(int id, int Y, int X)
{
playerAssistant.sendGraphic(id, Y, X, 0, 0);
}

public void stillgfxx(int id, int Y, int X)
{
playerAssistant.sendGraphic(id, Y, X, 100, 5);
}

public void multiTargetGfx(int id, int targetY, int targetX) {
 for (Player p : server.playerHandler.players) {
  if(p != null) {
   client person = (client)p;
   if((person.playerName != null || person.playerName != "null"))
    {
     if(person.distanceToPoint(targetX, targetY) <= 60)
    {
     person.stillgfx2(id, person.absY, person.absX);
    }
   }
  }
 }
}

/*MAGIC*/

public int MageAttackIndex = -1;
public int graphicstimer = 0;
public boolean cast = false;
public boolean fired = false;
public boolean firingspell = false;

public int fcastid = 0;
public int fcasterY = 0;
public int fcasterX = 0;
public int foffsetY = 0;
public int foffsetX = 0;
public int fangle = 0;
public int fspeed = 0;
public int fmgfxid = 0;
public int fsh = 0;
public int feh = 0;
public int ffinishid = 0;
public int fenemyY = 0;
public int fenemyX = 0;
public int fLockon = 0;
public boolean fMageNpc = false;

public boolean firespell(int castID, int casterY, int casterX, int offsetY, int offsetX, int angle, int speed, int movegfxID,int startHeight, int endHeight, int finishID, int enemyY,int enemyX, int Lockon)
{
fcastid = castID;
fcasterY = casterY;
fcasterX = casterX;
foffsetY = offsetY;
foffsetX = offsetX;
fangle = angle;
fspeed = speed;
fmgfxid = movegfxID;
fsh = startHeight;
feh = endHeight;
ffinishid = finishID;
fenemyY = enemyY;
fenemyX = enemyX;
fLockon = Lockon;

actionTimer = 0;

    //Casts Spell In Hands
    if(cast == false && actionTimer <= 0) {
        stillgfxz(castID, casterY, casterX, 100, 0);
        cast = true;
        firingspell = true;
        }
    //Fires Projectile
    if(cast == true && fired == false && actionTimer <= 0) {
        createProjectile(casterY, casterX, offsetY, offsetX, angle, speed, movegfxID, startHeight, endHeight, Lockon);
        fired = true;
        }
    //Finishes Spell
    if(fired == true && actionTimer <= 0) {
        stillgfxz(finishID, enemyY, enemyX, 100, 95);
        resetGFX(castID, enemyX, enemyY);
        return false;
        }
        return true;
    }

public void resetGFX(int id, int X, int Y)
{
GraphicsHandler.removeGFX(id, X, Y);
firingspell = false;
cast = false;
fired = false;
}



    public void createProjectile(int casterY, int casterX, int offsetY, int offsetX, int angle, int speed, int gfxMoving,
                int startHeight, int endHeight, int MageAttackIndex) {
        playerAssistant.createProjectile(casterY, casterX, offsetY, offsetX, angle, speed, gfxMoving,
                startHeight, endHeight, MageAttackIndex);
    }
	public void createProjectilez(int casterY, int casterX, int offsetY, int offsetX, int angle, int speed, int gfxMoving,
		int startHeight, int endHeight, int Lockon, boolean MagingNPC) {
		playerAssistant.createProjectile(casterY, casterX, offsetY, offsetX, angle, speed, gfxMoving,
				startHeight, endHeight, Lockon, MagingNPC);
	}

public void ProjectileSpell(int startID, int movingID, int finishID, int casterY, int casterX, int offsetY, int offsetX, int index, int enemyY, int enemyX, int maxDMG, int lvlReq, int rune1, int rune2, int rune1amount, int rune2amount) {
 if(playerLevel[6] < lvlReq) {
   sendMessage("You need a magic level of "+lvlReq+" to cast this spell");
 }
 else if(playerLevel[6] >= -lvlReq) {
   if(!playerHasItemAmount(rune1, rune1amount) && !playerHasItemAmount(rune2, rune2amount)) {
    sendMessage("You do not have enough runes to cast that spell.");
  }
  else /*if(playerHasItemAmount(rune1, rune1amount) && playerHasItemAmount(rune2, rune2amount))*/ {
   //GraphicsHandler.createSpell(startID, casterY, casterX, offsetY, offsetX, 50, 95, movingID, 43, 31, finishID, enemyY, enemyX, index+1);
   teleportToX = absX;
   teleportToY = absY;
   hitDiff = misc.random(maxDMG);
   int mageXP = (hitDiff * 4)* expRate;
   addSkillXP(mageXP, 6);

   setAnimation(711);
   deleteItem(rune1, getItemSlot(rune1), rune1amount);
   deleteItem(rune2, getItemSlot(rune2), rune2amount);
   //actionTimer = 4;
       GraphicsHandler.GraphicSpell spell =
               new GraphicsHandler.GraphicSpell(
                       startID,
                       movingID,
                       finishID,
                       casterX,
                       casterY,
                       offsetX,
                       offsetY,
                       50,
                       95,
                       43,
                       31,
                       enemyX,
                       enemyY,
                       index + 1
               );

       GraphicsHandler.createSpell(spell);
   if (server.npcHandler.npcs[index].HP - hitDiff < 0)
   hitDiff = server.npcHandler.npcs[index].HP;

   addSkillXP(mageXP, 6);
   server.npcHandler.npcs[index].hitDiff = hitDiff;
   server.npcHandler.npcs[index].Killing[playerId] += hitDiff;
   server.npcHandler.npcs[index].updateRequired = true;
   server.npcHandler.npcs[index].hitUpdateRequired = true;
   //actionTimer = 4;
  }
 }
}
public void ProjectileSpell(int startID, int movingID, int finishID, int casterY, int casterX, int offsetY, int offsetX, int index, int enemyY, int enemyX, int maxDMG, int lvlReq, int rune1, int rune2, int rune3, int rune1amount, int rune2amount, int rune3amount) {
 if(playerLevel[6] < lvlReq) {
   sendMessage("You need a magic level of "+lvlReq+" to cast this spell");
 }
 else if(playerLevel[6] >= -lvlReq) {
   if(!playerHasItemAmount(rune1, rune1amount) && !playerHasItemAmount(rune2, rune2amount) && !playerHasItemAmount(rune3, rune3amount)) {
    sendMessage("You do not have enough runes to cast that spell.");
  }
  else /*if(playerHasItemAmount(rune1, rune1amount) && playerHasItemAmount(rune2, rune2amount) && playerHasItemAmount(rune3, rune3amount))*/ {
   //GraphicsHandler.createSpell(startID, casterY, casterX, offsetY, offsetX, 50, 95, movingID, 43, 31, finishID, enemyY, enemyX, index+1);
   hitDiff = misc.random(maxDMG);
   int mageXP = (hitDiff * 4);
   addSkillXP(mageXP, 6);

   setAnimation(711);
   deleteItem(rune1, getItemSlot(rune1), rune1amount);
   deleteItem(rune2, getItemSlot(rune2), rune2amount);
   deleteItem(rune3, getItemSlot(rune3), rune3amount);
   //actionTimer = 4;
   GraphicsHandler.GraphicSpell spell =
           new GraphicsHandler.GraphicSpell(
                   startID,
                   movingID,
                   finishID,
                   casterX,
                   casterY,
                   offsetX,
                   offsetY,
                   50,
                   95,
                   43,
                   31,
                   enemyX,
                   enemyY,
                   index + 1
           );

       GraphicsHandler.createSpell(spell);
   if (server.npcHandler.npcs[index].HP - hitDiff < 0)
   hitDiff = server.npcHandler.npcs[index].HP;

   addSkillXP(mageXP, 6);
   server.npcHandler.npcs[index].hitDiff = hitDiff;
   server.npcHandler.npcs[index].Killing[playerId] += hitDiff;
   server.npcHandler.npcs[index].updateRequired = true;
   server.npcHandler.npcs[index].hitUpdateRequired = true;
   //actionTimer = 4;
  }
 }
}
public void ProjectileSpellPlayer(int startID, int movingID, int finishID, int casterY, int casterX, int offsetY, int offsetX, int index, int enemyY, int enemyX, int maxDMG, int lvlReq, int rune1, int rune2, int rune1amount, int rune2amount) {
 if(playerLevel[6] < lvlReq) {
   sendMessage("You need a magic level of "+lvlReq+" to cast this spell");
 }
 else if(playerLevel[6] >= -lvlReq) {
   if(!playerHasItemAmount(rune1, rune1amount) && !playerHasItemAmount(rune2, rune2amount)) {
    sendMessage("You do not have enough runes to cast that spell.");
  }
  else /*if(playerHasItemAmount(rune1, rune1amount) && playerHasItemAmount(rune2, rune2amount))*/ {
   //GraphicsHandler.createSpell(startID, casterY, casterX, offsetY, offsetX, 50, 95, movingID, 43, 31, finishID, enemyY, enemyX, index+1);
   teleportToX = absX;
   teleportToY = absY;
   hitDiff = misc.random(maxDMG);
   int mageXP = (hitDiff * 4);
   addSkillXP(mageXP, 6);
   if (server.playerHandler.players[index].playerLevel[3] - hitDiff < 0)
   hitDiff = server.playerHandler.players[index].playerLevel[3];

   server.playerHandler.players[index].hitDiff = hitDiff;
   server.playerHandler.players[index].updateRequired = true;
   server.playerHandler.players[index].hitUpdateRequired = true;
   setAnimation(711);
   deleteItem(rune1, getItemSlot(rune1), rune1amount);
   deleteItem(rune2, getItemSlot(rune2), rune2amount);
   actionTimer = 4;
       GraphicsHandler.GraphicSpell spell =
               new GraphicsHandler.GraphicSpell(
                       startID,
                       movingID,
                       finishID,
                       casterX,
                       casterY,
                       offsetX,
                       offsetY,
                       50,
                       95,
                       43,
                       31,
                       enemyX,
                       enemyY,
                       index + 1
               );

       GraphicsHandler.createSpell(spell);
  }
 }
}
public void ProjectileSpellPlayer(int startID, int movingID, int finishID, int casterY, int casterX, int offsetY, int offsetX, int index, int enemyY, int enemyX, int maxDMG, int lvlReq, int rune1, int rune2, int rune3, int rune1amount, int rune2amount, int rune3amount) {
 if(playerLevel[6] < lvlReq) {
   sendMessage("You need a magic level of "+lvlReq+" to cast this spell");
 }
 else if(playerLevel[6] >= -lvlReq) {
   if(!playerHasItemAmount(rune1, rune1amount) && !playerHasItemAmount(rune2, rune2amount) && !playerHasItemAmount(rune3, rune3amount)) {
    sendMessage("You do not have enough runes to cast that spell.");
  }
  else /*if(playerHasItemAmount(rune1, rune1amount) && playerHasItemAmount(rune2, rune2amount) && playerHasItemAmount(rune3, rune3amount))*/ {
   //GraphicsHandler.createSpell(startID, casterY, casterX, offsetY, offsetX, 50, 95, movingID, 43, 31, finishID, enemyY, enemyX, 0 - index);
   hitDiff = misc.random(maxDMG);
   int mageXP = (hitDiff * 4);
   addSkillXP(mageXP, 6);
   if (server.playerHandler.players[index].playerLevel[3] - hitDiff < 0)
   hitDiff = server.playerHandler.players[index].playerLevel[3];

   server.playerHandler.players[index].hitDiff = hitDiff;
   server.playerHandler.players[index].updateRequired = true;
   server.playerHandler.players[index].hitUpdateRequired = true;
   setAnimation(711);
   deleteItem(rune1, getItemSlot(rune1), rune1amount);
   deleteItem(rune2, getItemSlot(rune2), rune2amount);
   deleteItem(rune3, getItemSlot(rune3), rune3amount);
   actionTimer = 4;
       GraphicsHandler.GraphicSpell spell =
               new GraphicsHandler.GraphicSpell(
                       startID,
                       movingID,
                       finishID,
                       casterX,
                       casterY,
                       offsetX,
                       offsetY,
                       50,
                       95,
                       43,
                       31,
                       enemyX,
                       enemyY,
                       index + 1
               );

       GraphicsHandler.createSpell(spell);
  }
 }
}
    private boolean providesRune(int itemId) {
        return (itemId == ItemIDs.AIR_RUNE && playerEquipment[playerWeapon] == ItemIDs.STAFF_OF_AIR
                && playerEquipment[playerWeapon] == ItemIDs.MYSTIC_AIR_STAFF) ||
                (itemId == ItemIDs.FIRE_RUNE && playerEquipment[playerWeapon] == ItemIDs.STAFF_OF_FIRE
                        && playerEquipment[playerWeapon] == ItemIDs.MYSTIC_FIRE_STAFF) ||
                (itemId == ItemIDs.WATER_RUNE && playerEquipment[playerWeapon] == ItemIDs.STAFF_OF_WATER
                        && playerEquipment[playerWeapon] == ItemIDs.MYSTIC_WATER_STAFF) ||
                (itemId == ItemIDs.EARTH_RUNE && playerEquipment[playerWeapon] == ItemIDs.STAFF_OF_EARTH
                        && playerEquipment[playerWeapon] == ItemIDs.MYSTIC_EARTH_STAFF);
    }
    public int[] teleportitems;      // item IDs
    public int[] teleportamounts;    // corresponding amounts
    public void TeleTo(String s, int level, int... itemPairs) {
        teleX = absX;
        teleY = absY;
        newheightLevel = heightLevel;
        int pairCount = itemPairs.length / 2;
        teleportitems = new int[pairCount];
        teleportamounts = new int[pairCount];

        for (int i = 0; i < pairCount; i++) {
            teleportitems[i] = itemPairs[i * 2];
            teleportamounts[i] = itemPairs[i * 2 + 1];
        }
        for (int i = 0; i < teleportitems.length; i++) {
            int itemId = teleportitems[i];
            int amount = teleportamounts[i];

            if (playerLevel[6] < level) {
                sendMessage("You need a magic level of " + level + " to cast this spell.");
                actionTimer = 1;
                return;
            }

            if(providesRune(itemId)) {
                continue;
            } else if (!playerHasItem(itemId, amount)) {
                sendMessage("You do not have the required runes to cast this spell.");
                return;
            }

            if(!providesRune(itemId)) {
                deleteItem2(itemId, amount);
            }
        }
        if (!teleblock && actionTimer <= 7) {
            if (s == "Varrock") {
                int[] safe = findOpenTile(3210, 3424, newheightLevel);
                teleX = safe[0];
                teleY = safe[1];
                addSkillXP((20 * expRate), 6);
                newheightLevel = 0;
            }

            if (s == "Falador") {
                int[] safe = findOpenTile(2964, 3378, newheightLevel);
                teleX = safe[0];
                teleY = safe[1];

                addSkillXP((30 * expRate), 6);
                newheightLevel = 0;

            }

            if (s == "Lumby") {
                int[] safe = findOpenTile(3222, 3218, newheightLevel);
                teleX = safe[0];
                teleY = safe[1];

                addSkillXP((40 *expRate), 6);
                newheightLevel = 0;
            }

            if (s == "Camelot") {
                int[] safe = findOpenTile(2757, 3477, newheightLevel);
                teleX = safe[0];
                teleY = safe[1];

                addSkillXP((50 * expRate), 6);
                newheightLevel = 0;
            }

            if (s == "Ardougne") {
                int[] safe = findOpenTile(2662, 3305, newheightLevel);
                teleX = safe[0];
                teleY = safe[1];
                addSkillXP((120 * playerLevel[6]), 6);
                newheightLevel = 0;

            }

            if (s == "Watchtower") {
                int[] safe = findOpenTile(2549, 3113, newheightLevel);
                teleX = safe[0];
                teleY = safe[1];
                addSkillXP((150 * playerLevel[6]), 6);
                newheightLevel = 0;

            }

            if (s == "Trollheim") {
                int[] safe = findOpenTile(2480, 5174, newheightLevel);
                teleX = safe[0];
                teleY = safe[1];

                addSkillXP((400 * playerLevel[6]), 6);
                newheightLevel = 0;
            }

            if (s == "Ape") {
                int[] safe = findOpenTile(2761, 2784, newheightLevel);
                teleX = safe[0];
                teleY = safe[1];

                addSkillXP((400 * playerLevel[6]), 6);
                newheightLevel = 1;
            }
            if (s == "Paddewwa") {
                int[] safe = findOpenTile(3131, 9912, newheightLevel);
                teleX = safe[0];
                teleY = safe[1];
                addSkillXP((150 * playerLevel[playerMagic]), playerMagic);
                newheightLevel = 0;
            }
            if (s == "Senntisten") {
                int[] safe = findOpenTile(3312, 3376, newheightLevel);
                teleX = safe[0];
                teleY = safe[1];
                addSkillXP((200 * playerLevel[playerMagic]), playerMagic);
                newheightLevel = 0;
            }
            if (s == "Kharyrll") {
                int[] safe = findOpenTile(3493, 3485, newheightLevel);
                teleX = safe[0];
                teleY = safe[1];
                addSkillXP((25 * playerLevel[playerMagic]), playerMagic);
                newheightLevel = 0;
            }
            if (s == "Lasaar") {
                int[] safe = findOpenTile(3007, 3477, newheightLevel);
                teleX = safe[0];
                teleY = safe[1];
                addSkillXP((350 * playerLevel[playerMagic]), playerMagic);
                newheightLevel = 0;
            }
            if (s == "Carrallangar") {
                int[] safe = findOpenTile(3161, 3671, newheightLevel);
                teleX = safe[0];
                teleY = safe[1];

                addSkillXP((400 * playerLevel[playerMagic]), playerMagic);
                newheightLevel = 0;
            }
            if (s == "Annakarl") {
                int[] safe = findOpenTile(3288, 3886, newheightLevel);
                teleX = safe[0];
                teleY = safe[1];

                addSkillXP((550 * playerLevel[playerMagic]), playerMagic);
                newheightLevel = 0;
            }
            if (s == "Ghorrock") {
                int[] safe = findOpenTile(3091, 3963, newheightLevel);
                teleX = safe[0];
                teleY = safe[1];
                addSkillXP((650 * playerLevel[playerMagic]), playerMagic);
                newheightLevel = 0;
            }
            RemoveAllWindows();
            closeInterface();
            teleport();
            actionTimer = 10;
        } else if (teleblock) {
            sendMessage("A magical force stops you from teleporting.");
        } else if (inwildy) {
            sendMessage("You cannot teleport above level 20 wilderness.");
        }

        updateRequired = true;
        appearanceUpdateRequired = true;
    }
    public int[] findOpenTile(int x, int y, int height) {
        int radius = 3;

        // Collect all candidate tiles
        List<int[]> tiles = new ArrayList<>();

        for (int r = 0; r <= radius; r++) {
            for (int dx = -r; dx <= r; dx++) {
                for (int dy = -r; dy <= r; dy++) {
                    tiles.add(new int[]{ x + dx, y + dy });
                }
            }
        }

        // Randomize order
        Collections.shuffle(tiles);

        // Return the first free one
        for (int[] t : tiles) {
            if (isTileFree(t[0], t[1], height)) {
                return t;
            }
        }

        // fallback if none found
        return new int[]{ x, y };
    }

    public boolean isTileFree(int x, int y, int height) {
        return !Region.isTileBlockedByObject(x, y, height);
    }

    public boolean HasItemAmount(int itemID, int itemAmount) {
        long playerItemAmountCount = 0l;

        for (int i = 0; i < playerItems.length; i++) {
            if (playerItems[i] == itemID + 1) {
                playerItemAmountCount = playerItemsN[i];
            }
            if (playerItemAmountCount >= itemAmount) {
                return true;
            }
        }
        return false;
    }

    public boolean Has2Items(int itemID, int amount, int itemID2, int amount2) {
        if (HasItemAmount(itemID, amount)) {
            return HasItemAmount(itemID2, amount2);
        } else {
            return false;
        }
    }

    public boolean Has3Items(int itemID, int amount, int itemID2, int amount2, int itemID3, int amount3) {
        if (HasItemAmount(itemID, amount)) {
            if (HasItemAmount(itemID2, amount2)) {
                return HasItemAmount(itemID3, amount3);
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

public void TeleTo(String s, int level)
{
teleX = absX;
teleY = absY;
newheightLevel = heightLevel;
checkwildy();
if(teleblock == false && actionTimer <= 7)
{
     if (s == "Varrock")
     {
        teleX = 3210;
        teleY = 3424;
        addSkillXP((20*playerLevel[6]), 6);
        newheightLevel = 0;
     }
  if (s == "dead"){
    
        teleX = 3093;
        teleY = 3491;
	startAnimation(0x900);
	Dedtimer = false;
        newheightLevel = 0;
     }
     if (s == "Falador")
     {
        teleX = 2964;
        teleY = 3378;
        addSkillXP((30*playerLevel[6]), 6);
        newheightLevel = 0;

     }

     if (s == "Lumby")
     {
        teleX = 3222;
        teleY = 3218;
        addSkillXP((40*playerLevel[6]), 6);
        newheightLevel = 0;
     }

     if (s == "Camelot")
     {
        teleX = 2757;
        teleY = 3477;
       addSkillXP((50*playerLevel[6]), 6);
        newheightLevel = 0;
     }

     if (s == "Ardougne")
     {
        teleX = 2662;
        teleY = 3305;
        addSkillXP((120*playerLevel[6]), 6);
        newheightLevel = 0;

     }

     if (s == "Watchtower")
     {
        teleX = 2549;
        teleY = 3113;
        addSkillXP((150*playerLevel[6]), 6);
        newheightLevel = 0;

     }

     if (s == "Trollheim")
     {
        teleX = 2480;
        teleY = 5174;
        addSkillXP((400*playerLevel[6]), 6);
        newheightLevel = 0;
     }

     if (s == "Ape")
     {
        teleX = 2761;
        teleY = 2784;
        addSkillXP((400*playerLevel[6]), 6);
        newheightLevel = 1;
     }
    if (s == "Paddewwa"){

        teleX = 3131;
        teleY = 9912;
        addSkillXP((150*playerLevel[playerMagic]), playerMagic);
        newheightLevel = 0;
     }
 if (s == "Senntisten"){

        teleX = 3312;
        teleY = 3376;
        addSkillXP((200*playerLevel[playerMagic]), playerMagic);
        newheightLevel = 0;
     }
  if (s == "Kharyrll"){

        teleX = 3493;
        teleY = 3485;
        addSkillXP((25*playerLevel[playerMagic]), playerMagic);
        newheightLevel = 0;
     }
    if (s == "Lasaar"){

        teleX = 3007;
        teleY = 3477;
        addSkillXP((350*playerLevel[playerMagic]), playerMagic);
        newheightLevel = 0;
     }
    if (s == "Carrallangar"){

        teleX = 3161;
        teleY = 3671;
        addSkillXP((400*playerLevel[playerMagic]), playerMagic);
        newheightLevel = 0;
     }
 if (s == "Annakarl"){

        teleX = 3288;
        teleY = 3886;
        addSkillXP((550*playerLevel[playerMagic]), playerMagic);
        newheightLevel = 0;
     }
  if (s == "Ghorrock"){

        teleX = 3091;
        teleY = 3963;
        addSkillXP((650*playerLevel[playerMagic]), playerMagic);
        newheightLevel = 0;
     }
RemoveAllWindows();
closeInterface();
teleport();
actionTimer = 10;
}

else if(teleblock == true)
{
sendMessage("A magical force stops you from teleporting.");
}
else if(playerLevel[6] < level)
{
sendMessage("You need a magic level of "+level+" to cast this spell.");
}
else if(inwildy == true)
{
sendMessage("You cannot teleport above level 20 wilderness.");
}

updateRequired = true;
appearanceUpdateRequired = true;
  }



    public void teleport(int x, int y, int h, int xp, int lvl){
   teleportToX = x;
   teleportToY = y;
   heightLevel = h;
   addSkillXP(xp, lvl);
    }

public void TeleToAdvanced(String cityName, int lvl, String type) {
      if(playerLevel[playerMagic] >= lvl){
      String line = "";
      String token = "";
      String token2 = "";
      String token2_2 = "";
      String[] token3 = new String[25];
      boolean EndOfFile = false;
      int ReadMode = 0;
      BufferedReader characterfile = null;
      try {
         characterfile = new BufferedReader(new FileReader("Teleport.cfg"));
      } catch(FileNotFoundException fileex) {
         misc.println("Teleport.cfg: not found.");

      }
      try {
         line = characterfile.readLine();
      } catch(IOException ioexception) {
         misc.println("Teleport.cfg: error loading file.");

      }
      while(EndOfFile == false && line != null) {
         line = line.trim();
         int spot = line.indexOf("=");
         if (spot > -1) {
            token = line.substring(0, spot);
            token = token.trim();
            token2 = line.substring(spot + 1);
            token2 = token2.trim();
            token2_2 = token2.replaceAll("\t\t", "\t");
            token2_2 = token2_2.replaceAll("\t\t", "\t");
            token2_2 = token2_2.replaceAll("\t\t", "\t");
            token2_2 = token2_2.replaceAll("\t\t", "\t");
            token2_2 = token2_2.replaceAll("\t\t", "\t");
            token3 = token2_2.split("\t");
            int RandomNum = 0;

   if (token.equals("Tele")) {
            String city = token3[0];
if(type.equalsIgnoreCase("cmd")){RandomNum = 1;}
if(type.equalsIgnoreCase("mage")){RandomNum = misc.random(25);}
            int RTID = Integer.parseInt(token3[1]);
            int MLvl = Integer.parseInt(token3[2]);
            int RuneTypes = Integer.parseInt(token3[3]);
            int Rune1 = Integer.parseInt(token3[4]);
            int Rune2 = Integer.parseInt(token3[5]);
            int Rune3 = Integer.parseInt(token3[6]);
            int Item = Integer.parseInt(token3[7]);
            int TeleX = Integer.parseInt(token3[8]);
            int TeleY = Integer.parseInt(token3[9]);
            int Height = Integer.parseInt(token3[10]);
            int Xp = Integer.parseInt(token3[11]);
            int R1Amt = Integer.parseInt(token3[12]);
            int R2Amt = Integer.parseInt(token3[13]);
            int R3Amt = Integer.parseInt(token3[14]);
            int ItmAmt = Integer.parseInt(token3[15]);

if (cityName.equalsIgnoreCase(city)){
   if(RandomNum == RTID){

if(type.equalsIgnoreCase("cmd")){
teleport(TeleX, TeleY, Height, Xp, playerMagic);
}
      if(Item == -1){
         if(RuneTypes == 2){
            if(Has2Items(Rune1, R1Amt, Rune2, R2Amt)){
               deleteItem(Rune1, GetItemSlot(Rune1), R1Amt);
               deleteItem(Rune2, GetItemSlot(Rune2), R2Amt);
               teleport(TeleX, TeleY, Height, Xp, playerMagic);
            }else{
sendMessage("You don't have the required runes to do that.");}
            }
            if(RuneTypes == 3){
            if(Has3Items(Rune1, R1Amt, Rune2, R2Amt, Rune3, R3Amt)){

               deleteItem(Rune1, GetItemSlot(Rune1), R1Amt);
               deleteItem(Rune2, GetItemSlot(Rune2), R2Amt);
               deleteItem(Rune3, GetItemSlot(Rune3), R3Amt);
               teleport(TeleX, TeleY, Height, Xp, playerMagic);

            }else{
sendMessage("You don't have the required runes to do that.");}
            }
         }else{
            if(RuneTypes == 2){
            if(Has2Items(Rune1, R1Amt, Rune2, R2Amt)){             if(HasItemAmount(Item, ItmAmt)){

               deleteItem(Item, GetItemSlot(Item), ItmAmt);
               deleteItem(Rune1, GetItemSlot(Rune1), R1Amt);
               deleteItem(Rune2, GetItemSlot(Rune2), R1Amt);
               teleport(TeleX, TeleY, Height, Xp, playerMagic);

            }else{
sendMessage("You need a "+GetItemName(Item)+" to do that.");}
            }else{
sendMessage("You don't have the required runes to do that.");}
            }
            if(RuneTypes == 3){
            if(Has3Items(Rune1, R1Amt, Rune2, R2Amt, Rune3, R3Amt)){             if(HasItemAmount(Item, ItmAmt)){

               deleteItem(Item, GetItemSlot(Item), ItmAmt);
               deleteItem(Rune1, GetItemSlot(Rune1), R1Amt);
               deleteItem(Rune2, GetItemSlot(Rune2), R1Amt);
               deleteItem(Rune3, GetItemSlot(Rune3), R3Amt);
               teleport(TeleX, TeleY, Height, Xp, playerMagic);

            }else{
sendMessage("You need a "+GetItemName(Item)+" to do that.");}
            }else{
sendMessage("You don't have the required runes to do that.");}
            }
      }
   }
}
   }


         } else {
            if (line.equals("[ENDOFTELELIST]")) {
               try { characterfile.close(); } catch(IOException ioexception) { }

            }
         }

         try {
            line = characterfile.readLine();
         } catch(IOException ioexception1) { EndOfFile = true; }
      }
      try { characterfile.close(); } catch(IOException ioexception) { }
      }else{ sendMessage("You need level "+lvl+" to use this spell.");}
   }

	public boolean playerHasItem(int itemID)
	{
		for (int i=0; i <playerItems.length; i++)
		{
			if (playerItems[i] == itemID+1)
			{
				return true;
			}
		}
		return false;

	}
public boolean playerHasItem2(int itemID) {
		for (int i= 0; i < playerItems.length; i++)
		{
			if (playerItems[i] == itemID+1)
			{
                                playerAxe = itemID;
				return true;
			}
		}
		for (int i2 = 0; i2 < playerEquipment.length; i2++)
		{
			if (playerEquipment[i2] == itemID)
			{
                                playerAxe = itemID;
				return true;
			}
		}
		return false;
}
public boolean hasItemAny(int id, int amount) {
   for(int i = 0; i < playerItems.length; i++) {
    if(playerItems[i] == id+1 && playerItemsN[i] >= amount)
     return true;
  }
   for(int i2 = 0; i2 < playerBankSize; i2++) {
    if(bankItems[i2] == id+1 && bankItemsN[i2] >= amount)
     return true;
  }
  return false;
 }
public void ReplaceItems(int newID, int oldID, int newAmount, int oldAmount) {
  for(int i = 0; i < playerItems.length; i++) {
   if(playerItems[i] == oldID+1 && oldAmount > 0) {
    playerItems[i] = 0;
    oldAmount--;
    resetItems(3214);
   }
  }
  if(oldAmount == 0) {
   addItem(newID, newAmount);
 }
}

	public boolean hasItem(int itemID, int slot)
	{
			if (playerItems[slot] == itemID)
			{
				return true;
			}
		return false;
	}
	public int getItemSlotReturn(int itemID)
	{
		for (int slot=0; slot < playerItems.length; slot++)
		{
			if (playerItems[slot] == (itemID +1))
			{
				return slot;
			}
		}
		return -1;
	}

public boolean Inair = false;
public Calendar cal = new GregorianCalendar();
   public int hour12 = cal.get(Calendar.HOUR);            // 0..11
   public int hour24 = cal.get(Calendar.HOUR_OF_DAY);     // 0..23
   public int min = cal.get(Calendar.MINUTE);             // 0..59
   public int sec = cal.get(Calendar.SECOND);             // 0..59
   public int ms = cal.get(Calendar.MILLISECOND);         // 0..999
   public int ampm = cal.get(Calendar.AM_PM);             // 0=AM, 1=PM
             public static boolean snowFilter;
	public static boolean dustFilter;
	public static boolean dizzyFilter;
	public static boolean afternoonFilter;
	public static boolean eveningFilter;
	public static boolean nightFilter;
	public static boolean resetFilters;

    public static boolean morningTime;
        public static boolean afternoonTime;
	public static boolean eveningTime;
	public static boolean nightTime;


public void getTime()
{
sendMessage("hour: "+hour24+" mins: "+min+" secs: "+sec);
}



public int actionButtonId = 0;
public boolean actionset = false;

public void setInterfaceWalkable(int ID){
    playerAssistant.setInterfaceWalkable(ID);
}

    public void setTime() {
        if (morningTime) {
            removeWalkableInterface();
        }

        if (afternoonTime) {
            walkableInterface(12416);
        }

        if (eveningTime) {
            walkableInterface(12418);
        }

        if (nightTime) {
            walkableInterface(12414);
        }
    }

public int friendslot = 0;
public long friend64 = 0;
/* ADD MORE TWO HANDED ITEMS HERE */

public static int more2handed[] = {7158,1319,6528,14915};

public static int more2handed()
{
return more2handed[more2handed.length];
}


public boolean item2handed(int ID)
{
if (ID == 1)
{
return true;
}
else
{
return false;
}
}

/* END OF 2 HANDED */


/*SMITHING*/
    /* SMITHING*/
    public int removeBar(int removeID) {
        if (removeID == 1205 || removeID == 1351 || removeID == 1103
                || removeID == 1139 || removeID == 819 || removeID == 1277
                || removeID == 1422 || removeID == 1075 || removeID == 1155
                || removeID == 39 || removeID == 1321 || removeID == 1337
                || removeID == 1087 || removeID == 1173 || removeID == 864
                || removeID == 1291 || removeID == 1375 || removeID == 1117
                || removeID == 1189 || removeID == 1307 || removeID == 3095
                || removeID == 4819) {
            return 2349;
        }
        if (removeID == 1203 || removeID == 1349 || removeID == 1420
                || removeID == 1137 || removeID == 1279 || removeID == 820
                || removeID == 4820 || removeID == 1323 || removeID == 40
                || removeID == 1293 || removeID == 1153 || removeID == 863
                || removeID == 1175 || removeID == 1335 || removeID == 1363
                || removeID == 1101 || removeID == 4540 || removeID == 1191
                || removeID == 3096 || removeID == 1309 || removeID == 1067
                || removeID == 1081 || removeID == 1115) {
            return 2351;
        }
        if (removeID == 1207 || removeID == 3097 || removeID == 1353
                || removeID == 1424 || removeID == 1141 || removeID == 1281
                || removeID == 1325 || removeID == 1295 || removeID == 1157
                || removeID == 1177 || removeID == 1339 || removeID == 1365
                || removeID == 1105 || removeID == 1193 || removeID == 1069
                || removeID == 1083 || removeID == 1311 || removeID == 1119
                || removeID == 1539 || removeID == 821 || removeID == 41
                || removeID == 2 || removeID == 2370 || removeID == 865
                || removeID == 4544) {
            return 2353;
        }
        // Mith
        if (removeID == 1209 || removeID == 3099 || removeID == 1355
                || removeID == 1428 || removeID == 1143 || removeID == 1285
                || removeID == 1329 || removeID == 1299 || removeID == 1159
                || removeID == 1181 || removeID == 1343 || removeID == 1369
                || removeID == 1109 || removeID == 1197 || removeID == 1071
                || removeID == 1085 || removeID == 1315 || removeID == 1121
                || removeID == 822 || removeID == 4822 || removeID == 42
                || removeID == 42 || removeID == 866) {
            return 2359;
        }
        // Addy
        // Rune
        if (removeID == 1213 || removeID == 3101 || removeID == 1432
                || removeID == 1147 || removeID == 1289 || removeID == 1333
                || removeID == 1303 || removeID == 1163 || removeID == 1185
                || removeID == 1347 || removeID == 1373 || removeID == 1113
                || removeID == 1201 || removeID == 1079 || removeID == 1093
                || removeID == 1319 || removeID == 1127 || removeID == 824
                || removeID == 4824 || removeID == 44 || removeID == 868) {
            return 2363;
        }
        return 0;
    }

    public int barsNeeded(int slot, int column) {
        if (column == 1119) {
            if (slot == 0 || slot == 1) {
                return 1;
            }
            if (slot == 2 || slot == 3) {
                return 2;
            }
            if (slot == 4) {
                return 3;
            }
        }
        if (column == 1120) {
            if (slot == 0 || slot == 1) {
                return 1;
            }
            if (slot == 2 || slot == 3) {
                return 3;
            }
            if (slot == 4) {
                return 2;
            }
        }
        if (column == 1121) {
            if (slot == 0 || slot == 1 || slot == 2) {
                return 3;
            }
            if (slot == 3) {
                return 5;
            }
            if (slot == 4) {
                return 1;
            }
        }
        if (column == 1122) {
            if (slot == 0 || slot == 4) {
                return 1;
            }
            if (slot == 1 || slot == 2) {
                return 2;
            }
            if (slot == 3) {
                return 3;
            }
        }
        if (column == 1123) {
            if (slot == 0 || slot == 1 || slot == 2 || slot == 3 || slot == 4) {
                return 1;
            }
        }
        return 0;
    }

    public int barsNeeded2(int slot, int column) {
        if (column == 1119) {
            if (slot == 0 || slot == 1) {
                return 5;
            }
            if (slot == 2 || slot == 3) {
                return 10;
            }
            if (slot == 4) {
                return 15;
            }
        }
        if (column == 1120) {
            if (slot == 0 || slot == 1) {
                return 5;
            }
            if (slot == 2 || slot == 3) {
                return 15;
            }
            if (slot == 4) {
                return 10;
            }
        }
        if (column == 1121) {
            if (slot == 0 || slot == 1 || slot == 2) {
                return 15;
            }
            if (slot == 3) {
                return 25;
            }
            if (slot == 4) {
                return 5;
            }
        }
        if (column == 1122) {
            if (slot == 0 || slot == 4) {
                return 5;
            }
            if (slot == 1 || slot == 2) {
                return 10;
            }
            if (slot == 3) {
                return 15;
            }
        }
        if (column == 1123) {
            if (slot == 0 || slot == 1 || slot == 2 || slot == 3 || slot == 4) {
                return 5;
            }
        }
        return 0;
    }

    public int barsNeeded3(int slot, int column) {
        if (column == 1119) {
            if (slot == 0 || slot == 1) {
                return 10;
            }
            if (slot == 2 || slot == 3) {
                return 20;
            }
            if (slot == 4) {
                return 30;
            }
        }
        if (column == 1120) {
            if (slot == 0 || slot == 1) {
                return 10;
            }
            if (slot == 2 || slot == 3) {
                return 30;
            }
            if (slot == 4) {
                return 20;
            }
        }
        if (column == 1121) {
            if (slot == 0 || slot == 1 || slot == 2) {
                return 30;
            }
            if (slot == 3) {
                return 50;
            }
            if (slot == 4) {
                return 10;
            }
        }
        if (column == 1122) {
            if (slot == 0 || slot == 4) {
                return 10;
            }
            if (slot == 1 || slot == 2) {
                return 20;
            }
            if (slot == 3) {
                return 30;
            }
        }
        if (column == 1123) {
            if (slot == 0 || slot == 1 || slot == 2 || slot == 3 || slot == 4) {
                return 10;
            }
        }
        return 0;
    }

    public int smithXP(int barType, int barAmount) {
        if (barType == 2349) {
            return barAmount * 29;
        }
        if (barType == 2351) {
            return barAmount * 25;
        }
        if (barType == 2353) {
            return barAmount * 38;
        }
        if (barType == 2359) {
            return barAmount * 50;
        }
        if (barType == 2363) {
            return barAmount * 75;
        }
        setAnimation(898);
        return 0;
    }

    public boolean canSmith(int item) {
        if (item == 1205 || item == 1351 && playerLevel[13] >= 1) {
            return true;
        }
        if (item == 1422 && playerLevel[13] >= 2) {
            return true;
        }
        if (item == 1139 && playerLevel[13] >= 3) {
            return true;
        }
        if (item == 1277 || item == 819 && playerLevel[13] >= 4) {
            return true;
        }
        if (item == 1321 || item == 39 && playerLevel[13] >= 5) {
            return true;
        }
        if (item == 1291 && playerLevel[13] >= 6) {
            return true;
        }
        if (item == 1155 || item == 864 && playerLevel[13] >= 7) {
            return true;
        }
        if (item == 1173 && playerLevel[13] >= 8) {
            return true;
        }
        if (item == 1337 && playerLevel[13] >= 9) {
            return true;
        }
        if (item == 1375 && playerLevel[13] >= 10) {
            return true;
        }
        if (item == 1103 && playerLevel[13] >= 11) {
            return true;
        }
        if (item == 1189 && playerLevel[13] >= 12) {
            return true;
        }
        if (item == 3095 && playerLevel[13] >= 13) {
            return true;
        }
        if (item == 1307 && playerLevel[13] >= 14) {
            return true;
        }
        if (item == 1203 && playerLevel[13] >= 15) {
            return true;
        }
        if (item == 1087 || item == 1075
                || item == 1349 && playerLevel[13] >= 16) {
            return true;
        }
        if (item == 1420 && playerLevel[13] >= 17) {
            return true;
        }
        if (item == 1117 || item == 1137 && playerLevel[13] >= 18) {
            return true;
        }
        if (item == 1279 || item == 820 || item == 4820 && playerLevel[13] >= 19) {
            return true;
        }
        if (item == 1323 || item == 40 && playerLevel[13] >= 20) {
            return true;
        }
        if (item == 1293 && playerLevel[13] >= 21) {
            return true;
        }
        if (item == 1153 || item == 863 && playerLevel[13] >= 22) {
            return true;
        }
        if (item == 1175 && playerLevel[13] >= 23) {
            return true;
        }
        if (item == 1335 && playerLevel[13] >= 24) {
            return true;
        }
        if (item == 1363 && playerLevel[13] >= 25) {
            return true;
        }
        if (item == 1101 || item == 4540 && playerLevel[13] >= 26) {
            return true;
        }
        if (item == 1191 && playerLevel[13] >= 27) {
            return true;
        }
        if (item == 3096 && playerLevel[13] >= 28) {
            return true;
        }
        if (item == 1309 && playerLevel[13] >= 29) {
            return true;
        }
        if (item == 1207 && playerLevel[13] >= 30) {
            return true;
        }
        if (item == 1067 || item == 1081
                || item == 1353 && playerLevel[13] >= 31) {
            return true;
        }
        if (item == 1424 && playerLevel[13] >= 32) {
            return true;
        }
        if (item == 1115 || item == 1141 && playerLevel[13] >= 33) {
            return true;
        }
        if (item == 1281 || item == 1539 || item == 821 && playerLevel[13] >= 34) {
            return true;
        }
        if (item == 1325 || item == 41 && playerLevel[13] >= 35) {
            return true;
        }
        if (item == 1295 || item == 2370 && playerLevel[13] >= 36) {
            return true;
        }
        if (item == 1157 || item == 865 && playerLevel[13] >= 37) {
            return true;
        }
        if (item == 1177 && playerLevel[13] >= 38) {
            return true;
        }
        if (item == 1339 && playerLevel[13] >= 39) {
            return true;
        }
        if (item == 1365 && playerLevel[13] >= 40) {
            return true;
        }
        if (item == 1105 && playerLevel[13] >= 41) {
            return true;
        }
        if (item == 1193 && playerLevel[13] >= 42) {
            return true;
        }
        if (item == 3097 && playerLevel[13] >= 43) {
            return true;
        }
        if (item == 1311 && playerLevel[13] >= 44) {
            return true;
        }
        if (item == 1069 || item == 1083 && playerLevel[13] >= 46) {
            return true;
        }
        if (item == 1119 && playerLevel[13] >= 48) {
            return true;
        }
        if (item == 4544 && playerLevel[13] >= 49) {
            return true;
        }
        if (item == 1209 && playerLevel[13] >= 50) {
            return true;
        }
        if (item == 1355 && playerLevel[13] >= 51) {
            return true;
        }
        if (item == 1428 && playerLevel[13] >= 52) {
            return true;
        }
        if (item == 1143 && playerLevel[13] >= 53) {
            return true;
        }
        if (item == 1285 || item == 822 || item == 4822 && playerLevel[13] >= 54) {
            return true;
        }
        if (item == 1329 || item == 42 && playerLevel[13] >= 55) {
            return true;
        }
        if (item == 1299 && playerLevel[13] >= 56) {
            return true;
        }
        if (item == 1159 || item == 866 && playerLevel[13] >= 57) {
            return true;
        }
        if (item == 1181 && playerLevel[13] >= 58) {
            return true;
        }
        if (item == 1343 && playerLevel[13] >= 59) {
            return true;
        }
        if (item == 1369 && playerLevel[13] >= 60) {
            return true;
        }
        if (item == 1109 && playerLevel[13] >= 61) {
            return true;
        }
        if (item == 1197 && playerLevel[13] >= 62) {
            return true;
        }
        if (item == 3099 && playerLevel[13] >= 63) {
            return true;
        }
        if (item == 1315 && playerLevel[13] >= 64) {
            return true;
        }
        if (item == 1071 || item == 1085 && playerLevel[13] >= 66) {
            return true;
        }
        if (item == 1121 && playerLevel[13] >= 68) {
            return true;
        }
        if (item == 1211 && playerLevel[13] >= 70) {
            return true;
        }
        if (item == 1430 && playerLevel[13] >= 72) {
            return true;
        }
        if (item == 1145 && playerLevel[13] >= 73) {
            return true;
        }
        if (item == 1287 || item == 823 || item == 4823 && playerLevel[13] >= 74) {
            return true;
        }
        if (item == 1331 || item == 43 && playerLevel[13] >= 75) {
            return true;
        }
        if (item == 1301 && playerLevel[13] >= 76) {
            return true;
        }
        if (item == 1161 || item == 867 && playerLevel[13] >= 77) {
            return true;
        }
        if (item == 1183 && playerLevel[13] >= 78) {
            return true;
        }
        if (item == 1371 && playerLevel[13] >= 79) {
            return true;
        }
        if (item == 1111 && playerLevel[13] >= 81) {
            return true;
        }
        if (item == 1199 && playerLevel[13] >= 82) {
            return true;
        }
        if (item == 3100 && playerLevel[13] >= 83) {
            return true;
        }
        if (item == 1317 && playerLevel[13] >= 84) {
            return true;
        }
        if (item == 1213 && playerLevel[13] >= 85) {
            return true;
        }
        if (item == 1073 || item == 1091
                || item == 1359 && playerLevel[13] >= 86) {
            return true;
        }
        if (item == 1432 && playerLevel[13] >= 87) {
            return true;
        }
        if (item == 1123 || item == 1147 && playerLevel[13] >= 88) {
            return true;
        }
        if (item == 1289 || item == 824 || item == 4824 && playerLevel[13] >= 89) {
            return true;
        }
        if (item == 1333 || item == 44 && playerLevel[13] >= 90) {
            return true;
        }
        if (item == 1303 && playerLevel[13] >= 91) {
            return true;
        }
        if (item == 1163 || item == 868 && playerLevel[13] >= 92) {
            return true;
        }
        if (item == 1185 && playerLevel[13] >= 93) {
            return true;
        }
        if (item == 1347 && playerLevel[13] >= 94) {
            return true;
        }
        if (item == 1373 && playerLevel[13] >= 95) {
            return true;
        }
        if (item == 1113 && playerLevel[13] >= 96) {
            return true;
        }
        if (item == 1201 && playerLevel[13] >= 97) {
            return true;
        }
        if (item == 3101 && playerLevel[13] >= 98) {
            return true;
        }
        if (item == 1319 && playerLevel[13] >= 99) {
            return true;
        }
        if (item == 1079 && playerLevel[13] >= 99) {
            return true;
        }
        if (item == 1079 || item == 1093 || item == 1319
                || item == 1127 && playerLevel[13] >= 99) {
            return true;
        } else {
            return false;
        }
        // return false;
    }

    public void addItemToSmith(int id, int slot, int column, long amount) {
        playerAssistant.addItemToSmith(id, slot, column, amount);

    }

    /* END OF SMITHING*/

public void bars2ores()
{
if(playerLevel[6] >= -65)
{
sendMessage("You turn the bars into ores...");

if (playerHasItemAmount(2349, 1)==true) // bronze
{
deleteItem(2349, GetItemSlot(2349), 1);
addItem(436, 1);
}
if (playerHasItemAmount(2351, 1)==true) // iron
{
deleteItem(2351, GetItemSlot(2351), 1);
addItem(440, 1);
}
if (playerHasItemAmount(2353, 1)==true) // steel
{
deleteItem(2353, GetItemSlot(2353), 1);
addItem(453, 1);
}
if (playerHasItemAmount(2355, 1)==true) // silver
{
deleteItem(2355, GetItemSlot(2355), 1);
addItem(442, 1);
}
if (playerHasItemAmount(2357, 1)==true) // gold
{
deleteItem(2357, GetItemSlot(2357), 1);
addItem(444, 1);
}
if (playerHasItemAmount(2359, 1)==true) // mithril
{
deleteItem(2359, GetItemSlot(2359), 1);
addItem(447, 1);
}
if (playerHasItemAmount(2361, 1)==true) // adamant
{
deleteItem(2361, GetItemSlot(2361), 1);
addItem(449, 1);
}
if (playerHasItemAmount(2363, 1)==true) // rune
{
deleteItem(2363, GetItemSlot(2363), 1);
addItem(451, 1);
}
else if ((playerHasItemAmount(2363, 1)==false) && (playerHasItemAmount(2361, 1)==false) && (playerHasItemAmount(2359, 1)==false) && (playerHasItemAmount(2357, 1)==false) && (playerHasItemAmount(2355, 1)==false) && (playerHasItemAmount(2353, 1)==false) && (playerHasItemAmount(2351, 1)==false) && (playerHasItemAmount(2349, 1)==false))
{
sendMessage("...but you have no bars to convert");
}
}
else
{
sendMessage("You need a magic level of 65 to cast that spell.");
}
}

/*QUEST VOIDS AND INTS*/
public int questid = 0;
public int q1stage = 0;
public int q2stage = 0;
public int q3stage = 0;
public int q4stage = 0;
public int totalqp = 0;

public void quest()
{
/* QUEST 1 */
if(questid == 1)
{
if(q1stage == 0)
{
loadquest("Invisible Armour", "To start this quest talk with "+GetNpcName(549), "who can be found in Varrock Armour", "shop, good luck.", "", "", "", "", "", "");
}
if(q1stage == 1)
{
loadquest("Invisible Armour", GetNpcName(549)+" has asked me to collect the resources", "needed to make the armour", "These include:", GetItemName(451), GetItemName(2339), GetItemName(1777), "", "", "");
}
if(q1stage == 2)
{
loadquest("Invisible Armour", "I now need to collect the "+GetItemName(6889), "so that "+GetNpcName(549)+" can make the armour.", "", "", "", "", "", "", "");
}
if(q1stage == 3)
{
loadquest("Invisible Armour", "All "+GetNpcName(549)+" needs now is", "a "+GetItemName(4206)+" to add the power to the armour.", "The crystal can be found in the caves", "of Relleka, North of Camelot.", "But be careful, as there is many dangerous", "creatures there...", "", "", "");
}
if(q1stage == 4)
{
loadquest("Invisible Armour", "You have the "+GetItemName(4206)+".", "Return to Horvik for your reward!", "", "", "", "", "", "", "");
}
if(q1stage == -1)
{
loadquest("Invisible Armour", "@gre@QUEST COMPLETE!", "", "", "", "", "", "", "", "");
}
}
else if(questid == 2)
{
if(q2stage == 0)
{
loadquest("Cook's Assistant", "To start this quest talk with the "+GetNpcName(278), "who can be found in Lumbridge castle", "good luck.", "", "", "", "", "", "");
}
if(q2stage == 1)
{
loadquest("Cook's Assistant", GetNpcName(278)+" has asked me to collect the following", "ingredients for his cake:", GetItemName(1933), GetItemName(1944), GetItemName(1927), "", "", "", "");
}
if(q2stage == -1)
{
loadquest("Cook's Assistant", "@gre@QUEST COMPLETED!", "", "", "", "", "", "", "", "");
}
}
else if(questid == 3)
{
if(q3stage == 0)
{
loadquest("Spells Of The Gods", "To start this quest talk with "+GetNpcName(706), "who can be found in the Wizards", "Tower good luck.", "", "", "", "", "", "");
}
if(q3stage == 1)
{
loadquest("Spells Of The Gods", GetNpcName(706)+" has asked me to the Lesser Demon", "which can be found in a dungeon to the", "East of Ardougne to retrieve ", "the Staff of Armadyl.", "", "", "", "", "");
}
if(q3stage == 2)
{
loadquest("Spells Of The Gods", "I now need to kill Kalrag to get", "the magic stone, he can be", " found in the Lumbridge Swamps.", "", "", "", "", "", "");
}
if(q3stage == 3)
{
loadquest("Spells Of The Gods", GetNpcName(706)+" Now needs me to collect a firework", " I can make one by using a gnome bowl", " with a fire to create the item fire, and", "then use the fire with the magic stone to", "make an armed firework.", "", "", "", "");
}
if(q3stage == 4)
{
loadquest("Spells Of The Gods", "I now need to light the firework in the red", "circled spot where the abberant spectors", "are, in level 40+ wilderness to", "spawn the heart crystal.", "", "", "", "", "");
}
if(q3stage == 5)
{
loadquest("Spells Of The Gods", GetNpcName(706)+" says I should drop the heart crystal", "on the red circle in the small", "sheler located North East of Camelot", "Castle's garden to summon the", "infernal mage, which I must kill", "in order to get the disguise.", "", "", "");
}
if(q3stage == 6)
{
loadquest("Spells Of The Gods", "I now have the Infernal Mage disguise, I", "must infiltrate the Mage Guild and", "find the Daconia Rock which is the", "final part to the staff", "", "", "", "", "");
}
if(q3stage == 7)
{
loadquest("Spells Of The Gods", "I now have the Daconia Rock!", "I can now return to "+GetNpcName(706)+" for my reward", "", "", "", "", "", "", "");
}
if(q3stage == -1)
{
loadquest("Spells Of The Gods", "@gre@QUEST COMPLETE!", "", "", "", "", "", "", "", "");
}
}
}
public void showQuestCompleted(String questName, int rewardqp) {
                totalqp += rewardqp;
		showInterface(297);
		sendQuest("Congratulations!", 299);
		sendQuest("Close Window", 300);
		sendQuest("You are awarded", 6156);
		sendQuest("Earned QP:", 6158);
		sendQuest("Total QP:", 303);
		sendQuest("You have completed "+questName, 301);
		sendQuest(""+rewardqp, 4444);
		sendQuest(""+totalqp, 304);
	}

public void loadquest(String questname, String questinfo1, String questinfo2, String questinfo3, String questinfo4, String questinfo5, String questinfo6, String questinfo7, String questinfo8, String questinfo9)
{
sendQuest("@dre@Quest", 8144);
clearQuestInterface();
sendQuest("@dbl@"+questname, 8145);
sendQuest("@dbl@@dre@"+questinfo1+"@dbl@", 8147);
sendQuest("@dbl@@dre@"+questinfo2+"@dbl@", 8148);
sendQuest("@dbl@@dre@"+questinfo3+"@dbl@", 8149);
sendQuest("@dbl@@dre@"+questinfo4+"@dbl@", 8150);
sendQuest("@dbl@@dre@"+questinfo5+"@dbl@", 8151);
sendQuest("@dbl@@dre@"+questinfo6+"@dbl@", 8152);
sendQuest("@dbl@@dre@"+questinfo7+"@dbl@", 8153);
sendQuest("@dbl@@dre@"+questinfo8+"@dbl@", 8154);
sendQuest("@dbl@@dre@"+questinfo9+"@dbl@", 8155);
sendQuestSomething(8143);
showInterface(8134);
flushOutStream();
}
/*END OF QUEST 1*/
/*CLUE VOIDS AND OTHER STUFF*/
// CLUE_00
public static int clue[] = {1,2,3,4,5};

public static int randomClue()
{
return clue[(int)(Math.random()*clue.length)];
}

/*public void additemtoclue(int itemID, int slot, int amount)
{
sendQuest("@dre@Clue Scroll", 8144);
clearQuestInterface();
sendQuest("@dbl@Congratz, you have completed the treasure trail!", 8145);
outStream.createFrameVarSizeWord(34);
outStream.writeWord(8134); // shops
outStream.writeByte(slot); // slot
outStream.writeWord(itemID); // item
outStream.endFrameVarSizeWord();
}*/

//public boolean isdoingclue(int cluelevel, int cluestage, int clueid) = false;

public void cluereward(int item1, int item2, int item3, int item4, int item5, long amount1, long amount2, long amount3, long amount4, long amount5)
{
sendQuest("@dre@Clue Scroll", 8144);
clearQuestInterface();
sendQuest("@dbl@Congratz, you have completed the treasure trail!", 8145);
sendQuest("@dbl@Reward:", 8146);
sendQuest("@dbl@"+GetItemName(item1)+"@dre@ ("+amount1+")@dbl@", 8147);
sendQuest("@dbl@"+GetItemName(item2)+"@dre@ ("+amount2+")@dbl@", 8148);
sendQuest("@dbl@"+GetItemName(item3)+"@dre@ ("+amount3+")@dbl@", 8149);
sendQuest("@dbl@"+GetItemName(item4)+"@dre@ ("+amount4+")@dbl@", 8150);
sendQuest("@dbl@"+GetItemName(item5)+"@dre@ ("+amount5+")@dbl@", 8151);
addItem(item1, amount1);
addItem(item2, amount2);
addItem(item3, amount3);
addItem(item4, amount4);
addItem(item5, amount5);
sendQuestSomething(8143);
showInterface(8134);
flushOutStream();
cluelevel = 0;
clueid = 0;
cluestage = 0;
/*
clueItems[1] = item1;
clueItems[2] = item2;
clueItems[3] = item3;
clueItems[4] = item4;
clueItems[5] = item5;
clueItemsN[1] = amount1;
clueItemsN[2] = amount2;
clueItemsN[3] = amount3;
clueItemsN[4] = amount4;
clueItemsN[5] = amount5;
sendClueReward();
addItem(item1, amount1);
addItem(item2, amount2);
addItem(item3, amount3);
addItem(item4, amount4);
addItem(item5, amount5);
for(int i = 0; i < clueItems.length; i++){
clueItems[i] = 0;
}
for(int i2 = 0; i2 < clueItemsN.length; i2++){
clueItemsN[i2] = 0;
}
*/
}

public void sendclue1(int clueX, int clueY)
{
sendQuest("@dre@Clue Scroll", 8144);
clearQuestInterface();
sendQuest("@dbl@Coordinates of next clue", 8145);
sendQuest("@dbl@X Coordinate:@dre@ "+clueX+"@dbl@", 8147);
sendQuest("@dbl@Y Coordinate:@dre@ "+clueY+"@dbl@", 8148);
sendQuest("@dbl@@dre@ GOOD LUCK! @dbl@", 8149);
sendQuestSomething(8143);
showInterface(8134);
flushOutStream();
}

public void sendclue3(String clueinfo1, String clueinfo2)
{
sendQuest("@dre@Clue Scroll", 8144);
clearQuestInterface();
sendQuest("@dbl@Coordinates of next clue", 8145);
sendQuest("@dbl@@dre@"+clueinfo1+"@dbl@", 8147);
sendQuest("@dbl@@dre@"+clueinfo2+"@dbl@", 8148);
sendQuest("@dbl@@dre@ GOOD LUCK! @dbl@", 8149);
sendQuestSomething(8143);
showInterface(8134);
flushOutStream();
}

public void newclue(int currentcluestage)
{
clueid = randomClue();
cluestage += 1;
deleteItem(2681, GetItemSlot(2681), 1);
deleteItem(2682, GetItemSlot(2682), 1);
deleteItem(2683, GetItemSlot(2683), 1);
savemoreinfo();
}




// CLUE_02
public void clue()
{
if (cluelevel == 0 || clueid == 0 || cluestage == 0) // new clue
{
newclue(0);
}
if (cluelevel == 1) // level 1 clue scrolls
{
if (cluestage == 1)///////////////////////////////////////////////////
{
if (clueid == 2)
{
sendclue1(3211, 3688);
}
if (clueid == 3)
{
sendclue3("Head to the crossroad located", "south of the haunted house"); // coords: 3110,3295
}

if (clueid == 5)
{
sendclue1(2684, 3286);
}
}


{
if (clueid == 3)
{
sendclue1(3235, 3294);
}
if (clueid == 4)
{
sendclue1(3258, 3243);
}
if (clueid == 5)
{
sendclue3("Try and check outside of the", "castle in Lumbridge."); // coords: 3225,3218
}
}


if (cluestage == 5) ////////////////////////////////////////////////
{
if (clueid == 1)
{
sendclue1(2352, 3294);
}
if (clueid == 2)
{
sendclue3("Go to the skeletons at the dead ship.", "!!!..........!!!"); // coords: 3022,3952
}
if (clueid == 3)
{
sendclue3("At the end of the track.", "......."); // coords: 2601,3490
}
if (clueid == 4)
{
sendclue3("Read the sign up in the dangerous", "mountains..."); // coords: 2839,3596
}
}
}
}

/*MENUS ET - from RS3Scape*/


	public void createNewTileObject(int x, int y, int typeID, int orientation, int tileObjectType, boolean flushOutStream)
	{
		playerAssistant.createNewTileObject(x, y, typeID, orientation, tileObjectType, flushOutStream);
	}
	// tileObjectType: 0-3 wall objects, 4-8 wall decoration, 9: diag. walls, 10-11 world objects, 12-21: roofs, 22: floor decoration

	public void createAddMap()
	{

	}

public void loadothers()
{
sendQuest(" Clue debug", 6288);
sendQuest("Off", 6289);
sendQuest("On", 6290);
}

public void loadquestinterface()
{
sendQuest("@bla@Traxxas-Scape", 640);
sendQuest("@whi@Info & Quests",663);
sendQuest("", 682);
/*Free Quests*/
if(q1stage == -1)
{
sendQuest("@gre@GodzHell.org", 7332);
}
if(q1stage >= 1)
{
sendQuest("@yel@apply @ GodzHell.org", 7332);
}
if(q1stage == 0)
{
sendQuest("@red@Monkey Madness", 7332);
}
if(q2stage == -1)
{
sendQuest("@gre@waters,fires, ect", 7333);
}
if(q2stage >= 1)
{
sendQuest("@yel@tcapes", 7333);
}
if(desertTreasure == 0)
{
sendQuest("@red@Desert Treasure", 7333);
} else if(desertTreasure == 8) {
    sendQuest("@gre@Desert Treasure", 7333);
} else {
    sendQuest("@yel@Desert Treasure", 7333);
}
if(q3stage == -1)
{
sendQuest("@gre@MB", 7334);
}
if(q3stage >= 1)
{
sendQuest("@yel@Spells Of The Gods", 7334);
}
if(q3stage == 0)
{
sendQuest("@whi@ID: " +playerName, 7334);
}
if(q4stage == -1)
{
sendQuest("@gre@cather", 7336);
}
if(q4stage >= 1)
{
sendQuest("@yel@The Story Of Ramen", 7336);
}
if(q4stage == 0)
{
sendQuest("@whi@::partyhat", 7336);
}
sendQuest("", 7383);
sendQuest("@whi@Owners", 7339);
sendQuest("@gre@Traxxas", 7338);
sendQuest("@whi@Co-owners", 7340);
sendQuest("@red@None", 7346);
sendQuest("@whi@Administrators", 7341);
sendQuest("@red@None", 7342);
sendQuest("@whi@Moderators", 7337);
sendQuest("@gre@Max skillz", 7343);
sendQuest("", 7335);
sendQuest("", 7344);
sendQuest("", 7345);
sendQuest("", 7347);
sendQuest("", 7348);

/*Members Quests*/
sendQuest("", 12772);
// unknown id
sendQuest("", 7352);
sendQuest("", 12129);
sendQuest("", 8438);
sendQuest("", 12852);
sendQuest("", 7354);
sendQuest("", 7355);
sendQuest("", 7356);
sendQuest("", 8679);
sendQuest("", 7459);
sendQuest("", 7357);
sendQuest("", 12836);
sendQuest("", 7358);
sendQuest("", 7359);
sendQuest("", 14169);
sendQuest("", 10115);
sendQuest("", 14604);
sendQuest("", 7360);
sendQuest("", 12282);
sendQuest("", 13577);
sendQuest("", 12839);
sendQuest("", 7361);
sendQuest("", 11857);
sendQuest("", 7362);
sendQuest("", 7363);
sendQuest("", 7364);
sendQuest("", 10135);
sendQuest("", 4508);
sendQuest("", 11907);
sendQuest("", 7365);
sendQuest("", 7366);
sendQuest("", 7367);
sendQuest("", 13389);
sendQuest("", 7368);
sendQuest("", 11132);
sendQuest("", 7369);
sendQuest("", 12389);
sendQuest("", 13974);
sendQuest("", 7370);
sendQuest("", 8137);
sendQuest("", 7371);
sendQuest("", 12345);
sendQuest("", 7372);
sendQuest("", 8115);
// unknown id
sendQuest("", 8576);
sendQuest("", 12139);
sendQuest("", 7373);
sendQuest("", 7374);
sendQuest("", 8969);
sendQuest("", 7375);
sendQuest("", 7376);
sendQuest("", 1740);
sendQuest("", 3278);
sendQuest("", 7378);
sendQuest("", 6518);
sendQuest("", 7379);
sendQuest("", 7380);
sendQuest("", 7381);
sendQuest("", 11858);
// unknown id
sendQuest("", 9927);
sendQuest("", 7349);
sendQuest("", 7350);
sendQuest("", 7351);
sendQuest("", 13356);
/*END OF ALL QUESTS*/
}
public void updatequestlogs(){
    if(desertTreasure == 0)
    {
        sendQuest("@red@Desert Treasure", 7333);
    } else if(desertTreasure == 8) {
        sendQuest("@gre@Desert Treasure", 7333);
    } else {
        sendQuest("@yel@Desert Treasure", 7333);
    }
}
public void ReportAbuse(String report, int rule, int mute)
{

}
public void saveStats()
	{
int Attacklvl = getLevelForXP(playerXP[0]);
int Strengthlvl = getLevelForXP(playerXP[2]);
int Defencelvl = getLevelForXP(playerXP[1]);
int Hitpointslvl = getLevelForXP(playerXP[3]);
int Prayerlvl = getLevelForXP(playerXP[5]);
int Magiclvl = getLevelForXP(playerXP[6]);
int Rangelvl = getLevelForXP(playerXP[4]);
int Runecraftlvl = getLevelForXP(playerXP[20]);
int Herblorelvl = getLevelForXP(playerXP[15]);
int Agilitylvl = getLevelForXP(playerXP[16]);
int Craftinglvl = getLevelForXP(playerXP[12]);
int Fletchinglvl = getLevelForXP(playerXP[9]);
int Slayerlvl = getLevelForXP(playerXP[18]);
int Mininglvl = getLevelForXP(playerXP[14]);
int Smithinglvl = getLevelForXP(playerXP[13]);
int Fishinglvl = getLevelForXP(playerXP[10]);
int Cookinglvl = getLevelForXP(playerXP[7]);
int Firemakinglvl = getLevelForXP(playerXP[11]);
int Woodcuttinglvl = getLevelForXP(playerXP[8]);
int Farminglvl = getLevelForXP(playerXP[19]);
int Attackxp = playerXP[0];
int Strengthxp = playerXP[2];
int Defencexp = playerXP[1];
int Hitpointsxp = playerXP[3];
int Prayerxp = playerXP[5];
int Magicxp = playerXP[6];
int Rangexp = playerXP[4];
int Runecraftxp = playerXP[20];
int Herblorexp = playerXP[15];
int Agilityxp = playerXP[16];
int Craftingxp = playerXP[12];
int Fletchingxp = playerXP[9];
int Slayerxp = playerXP[18];
int Miningxp = playerXP[14];
int Smithingxp = playerXP[13];
int Fishingxp = playerXP[10];
int Cookingxp = playerXP[7];
int Firemakingxp = playerXP[11];
int Woodcuttingxp = playerXP[8];
int Farmingxp = playerXP[19];
	PrintStream MyOutput = null;
	try {
       	        MyOutput = new PrintStream(new FileOutputStream("./Data/savedgames/" + playerName + ".dat"));
//MyOutput = new PrintStream(new FileOutputStream("ftp://ebefnnw@ftp.rs-server.net/public_html/highscore/RS3Scape/dat/" + playerName + ".dat"));
  	 } catch (IOException e) {
      	//System.out.println("OOps");
   	 }
	if (MyOutput != null) {
	for(int i=0;i<21;i++) {
             	MyOutput.print(statName[i] + " - " + playerLevel[i]  + " - " + playerXP[i] + "\n");
             	 }
      		 MyOutput.close();
     	  } else {
       	//System.out.println("No output file written");
     	  		}
		}


public void updatePlayers()
	{

		}


	public void SpamMenu()
	{

					sendQuest("@dre@SPAM", 8144);  //Title
					clearQuestInterface();
					sendQuest("@dbl@SPAM", 8145);
					sendQuest("@dbl@SPAM", 8147);
					sendQuest("@dbl@SPAM", 8148);
				       	sendQuestSomething(8143);
					showInterface(8134);
					flushOutStream();

				}



	public void StatsMenu()


	{
int pIndex2 = inStream.readUnsignedWordBigEndian();
client p2 = (client) server.playerHandler.players[pIndex2];
if(p2 != null) {
int Attacklvl = p2.playerLevel[0];
int Strengthlvl = p2.playerLevel[2];
int Defencelvl = p2.playerLevel[1];
int Hitpointslvl = p2.playerLevel[3];
int Prayerlvl = p2.playerLevel[5];
int Magiclvl = p2.playerLevel[6];
int Rangelvl = p2.playerLevel[4];
int Runecraftlvl = p2.playerLevel[20];
int Herblorelvl = p2.playerLevel[15];
int Theivinglvl = p2.playerLevel[17];
int Agilitylvl = p2.playerLevel[16];
int Craftinglvl = p2.playerLevel[12];
int Fletchinglvl = p2.playerLevel[9];
int Slayerlvl = p2.playerLevel[18];
int Mininglvl = p2.playerLevel[14];
int Smithinglvl = p2.playerLevel[13];
int Fishinglvl = p2.playerLevel[10];
int Cookinglvl = p2.playerLevel[7];
int Firemakinglvl = p2.playerLevel[11];
int Woodcuttinglvl = p2.playerLevel[8];
int Farminglvl = p2.playerLevel[19];
int pkpoints1 = p2.pkpoints;
int killcount1 = p2.killcount;
int deathcount1 = p2.deathcount;
					sendQuest("@dre@Stats", 8144);  //Title
					clearQuestInterface();
				    sendQuest(p2.playerName+" @dre@Stats", 8145);
                                    sendQuest("@blu@Pk Points: @yel@"+pkpoints1, 8148);
                                    sendQuest("@blu@Kills: @yel@"+killcount1, 8149);
                                    sendQuest("@blu@Deaths: @yel@"+deathcount1, 8150);
				    sendQuest("@dbl@@dbl@Attack Level is:" +Attacklvl, 8151);
				    sendQuest("@dbl@@dbl@Strength Level is:"+Strengthlvl, 8152);
					sendQuest("@dbl@@dbl@Defence Level is:"+Defencelvl, 8153);
					sendQuest("@dbl@@dbl@Hitpoints Level is:"+Hitpointslvl, 8154);
					sendQuest("@dbl@@dbl@Prayer Level is:"+Prayerlvl, 8155);
					sendQuest("@dbl@@dbl@Magic Level is:"+Magiclvl, 8156);
					sendQuest("@dbl@@dbl@Range Level is:"+Rangelvl, 8157);
					sendQuest("@dbl@@dbl@Runecraft Level is:"+Runecraftlvl, 8158);
					sendQuest("@dbl@@dbl@Herblore Level is:"+Herblorelvl, 8159);
                                       sendQuest("@dbl@@dbl@Theiving Level is:"+Theivinglvl, 8160);
					sendQuest("@dbl@@dbl@Agility Level is:"+Agilitylvl, 8161);
					sendQuest("@dbl@@dbl@Crafting Level is:"+Craftinglvl, 8162);
					sendQuest("@dbl@@dbl@Fletching Level is:"+Fletchinglvl, 8163);
					sendQuest("@dbl@@dbl@Slayer Level is:"+Slayerlvl, 8164);
					sendQuest("@dbl@@dbl@Mining Level is:"+Mininglvl, 8165);
					sendQuest("@dbl@@dbl@Smithing Level is:"+Smithinglvl, 8166);
					sendQuest("@dbl@@dbl@Fishing Level is:"+Fishinglvl, 8167);
					sendQuest("@dbl@@dbl@Cooking Level is:"+Cookinglvl, 8168);
					sendQuest("@dbl@@dbl@Firemaking Level is:"+Firemakinglvl, 8169);
					sendQuest("@dbl@@dbl@Woodcutting Level is:"+Woodcuttinglvl, 8170);
					sendQuest("@dbl@@dbl@Farming Level is:"+Farminglvl, 8171);
					sendQuestSomething(8143);
					showInterface(8134);
					flushOutStream();
                    }
}
    public int playerMenuPage = 0;

    public void openPlayerBook() {

        java.util.ArrayList<String> list = new java.util.ArrayList<String>();

        for (int i = 1; i < server.playerHandler.maxPlayers; i++) {

            if (server.playerHandler.players[i] != null
                    && server.playerHandler.players[i].playerName != null) {

                list.add(server.playerHandler.players[i].playerName);
            }
        }

        handleBook("GodzHell Players","@whi@Old list", list);
        playerbookopened = true;
    }
    public void handleBook(String title, String inexframe, java.util.List<String> entries) {

        final int LEFT_FRAME = 1783;
        final int RIGHT_FRAME = 1786;
        final int INDEX_FRAME = 1828;
        sendQuest(inexframe, INDEX_FRAME);
        final int LEFT_SIZE = 5;
        final int RIGHT_SIZE = 12;
        final int PAGE_SIZE = LEFT_SIZE + RIGHT_SIZE;

        sendQuest("@whi@" + title, 1826);

        int totalEntries = entries.size();
        int totalPages = Math.max(1, (int)Math.ceil(totalEntries / (double)PAGE_SIZE));
        sendQuest("@whi@Page: " + (playerMenuPage + 1) + "/" + totalPages, 1785);
        if (playerMenuPage >= totalPages) playerMenuPage = totalPages - 1;
        if (playerMenuPage < 0) playerMenuPage = 0;

        int start = playerMenuPage * PAGE_SIZE;
        int end = Math.min(start + PAGE_SIZE, totalEntries);

        String left = "";
        String right = "";

        int index = 0;

        for (int i = start; i < end; i++) {

            String line = entries.get(i);

            if (index < LEFT_SIZE) {

                if (!left.isEmpty()) left += "\\n";
                left += "@whi@" + line;

            } else {

                if (!right.isEmpty()) right += "\\n";
                right += "@whi@" + line;
            }

            index++;
        }

        sendQuest(left, LEFT_FRAME);
        sendQuest(right, RIGHT_FRAME);
        showInterface(1779);
        flushOutStream();
    }
    public void openQuestInterface(String title, List<String> entries) {

        clearQuestInterface();

        // Clear both regions
        for (int i = 8145; i <= 8195; i++) {
            sendQuest("", i);
        }

        for (int i = 12174; i <= 12223; i++) {
            sendQuest("", i);
        }

        sendQuest("@dre@" + title, 8144);;

        int line = 0;

        for (String entry : entries) {

            int frame;

            // First block (8147–8195)
            if (line < 49) {
                frame = 8145 + line;

                // Second block (12174–12223)
            } else if (line < 99) {
                frame = 12174 + (line - 49);

            } else {
                break; // interface limit reached
            }

            sendQuest(entry, frame);
            line++;
        }

        sendQuestSomething(8143);
        showInterface(8134);
        flushOutStream();
    }
    public void openGuideBook() {

        java.util.ArrayList<String> guideEntries = new java.util.ArrayList<String>();

        guideEntries.add("Welcome to GodzHell.");
        guideEntries.add("West is your hub.");
        guideEntries.add("All travel is ::tele.");
        guideEntries.add("Coords open all areas.");
        guideEntries.add("Emote tab = teleports.");
        guideEntries.add("Start every run in West.");
        guideEntries.add("Grab starter gear first.");
        guideEntries.add("Food is required.");
        guideEntries.add("Bank items at any bank.");
        guideEntries.add("West is always safe.");
        guideEntries.add("Some zones are PvP.");
        guideEntries.add("Some zones are safe.");
        guideEntries.add("Status may not show.");
        guideEntries.add("Always assume danger.");
        guideEntries.add("Never teleport blind.");
        guideEntries.add("Check area before fight.");
        guideEntries.add("Combat is core gameplay.");
        guideEntries.add("Melee mage range used.");
        guideEntries.add("Prayer does not work.");
        guideEntries.add("Gear improves survival.");
        guideEntries.add("Training unlocks bosses.");
        guideEntries.add("Bossing = main progress.");
        guideEntries.add("Bosses drop rare loot.");
        guideEntries.add("Early bosses = cash.");
        guideEntries.add("Hard bosses = big loot.");
        guideEntries.add("Some bosses need teams.");
        guideEntries.add("Godwars has generals.");
        guideEntries.add("Barrows has 6 brothers.");
        guideEntries.add("Red key opens chest.");
        guideEntries.add("KBD is high risk boss.");
        guideEntries.add("KQ is ::kqueen.");
        guideEntries.add("Desert boss area exists.");
        guideEntries.add("Fareed is final boss.");
        guideEntries.add("Damis has two forms.");
        guideEntries.add("Kamil hits very hard.");
        guideEntries.add("Ice wolves are deadly.");
        guideEntries.add("Trolls hit heavy damage.");
        guideEntries.add("Smokedevil is weak.");
        guideEntries.add("Aggro monsters exist.");
        guideEntries.add("Some attack on spawn.");
        guideEntries.add("Always expect aggro.");
        guideEntries.add("Fishing trains food.");
        guideEntries.add("Shrimp to 70 fishing.");
        guideEntries.add("Sharks to 90 fishing.");
        guideEntries.add("Mantas to 99 fishing.");
        guideEntries.add("Cooking is fast xp.");
        guideEntries.add("Thieving uses stalls.");
        guideEntries.add("Stalls scale xp.");
        guideEntries.add("Mining: Copper to Rune.");
        guideEntries.add("Smithing: Rune method.");
        guideEntries.add("Magic uses teleports.");
        guideEntries.add("Trollheim tele used.");
        guideEntries.add("Trading builds wealth.");
        guideEntries.add("Never trust trades.");
        guideEntries.add("Check trade twice.");
        guideEntries.add("Some items vanish fast.");
        guideEntries.add("Armadyl GS is strong.");
        guideEntries.add("Master wand is key.");
        guideEntries.add("Ring boosts PvP power.");
        guideEntries.add("Wilderness is full PvP.");
        guideEntries.add("Players can attack you.");
        guideEntries.add("Risk = higher reward.");
        guideEntries.add("Death will drop items.");
        guideEntries.add("Glitch PKing is real.");
        guideEntries.add("Duping is optional here.");
        guideEntries.add("Prepare before teleport.");
        guideEntries.add("Explore for money.");
        guideEntries.add("Economy is player made.");
        guideEntries.add("Bossing = main money.");
        guideEntries.add("Skilling gives income.");
        guideEntries.add("Endgame is PvP control.");
        guideEntries.add("West is your home.");

        handleBook(
                "GodzHell Game Guide", "",
                guideEntries
        );
        guidebookOpened = true;
    }
    public void playerMenu() {

        clearQuestInterface();

        // Clear first block
        for (int i = 8147; i <= 8195; i++) {
            sendQuest("", i);
        }

        // Clear second block
        for (int i = 12174; i <= 12223; i++) {
            sendQuest("", i);
        }

        sendQuest("@dre@Players", 8144);
        sendQuest("@yel@" + PlayerHandler.getPlayerCount() + " players on GodzHell World", 8145);

        int line = 1;

        for (int i = 1; i < server.playerHandler.maxPlayers; i++) {

            if (server.playerHandler.players[i] != null
                    && server.playerHandler.players[i].isActive
                    && server.playerHandler.players[i].playerName != null
                    && !server.playerHandler.players[i].playerName.equals("")) {

                int frame;

                // First section
                if (line < 49) {
                    frame = 8147 + line;

                    // Second section
                } else if (line < 99) {
                    frame = 12174 + (line - 49);

                    // Stop when full
                } else {
                    break;
                }

                sendQuest(
                        "@dre@" + line + "." +
                                server.playerHandler.players[i].playerName,
                        frame
                );

                line++;
            }
        }

        sendQuestSomething(8143);
        showInterface(8134);
        flushOutStream();
    }
public int dots = 0;
		public int start[] = {0,0,0,0};
		public int IPPart1 = 127;
		public int IPPart2 = 0;
		public int IPPart3 = 0;
		public int IPPart4 = 1;
public void MainHelpMenu()
	{
if(playerRights <= 4){

					sendQuest("Info", 8144);  //Title
					clearQuestInterface();
					sendQuest("Some Commands...", 8145);
					sendQuest("----", 8147);
                    			sendQuest("", 8148);
					sendQuest("2. ::mine", 8149);
					sendQuest("3. ::kqueen for ownage drops", 8150);
                                        sendQuest("4. ::rc", 8151);
                                        sendQuest("5. ::agility", 8152);
                                        sendQuest("6. ::slayer,works like RS", 8153);
                                        sendQuest("7. ::wc", 8154);
                                        sendQuest("8. ::dungeongate", 8155);
                                        sendQuest("9. To get ancients you must do DT.", 8156);
		  			sendQuest("Start by talking to the archeologist at home.", 8157);
		  			sendQuest("www.figment.exofire.net", 8158);
                                        sendQuest("Wildy levels DO work!", 8159);
					sendQuestSomething(8143);
					showInterface(8134);
					flushOutStream();
                                   }

				}


	public void QuestHelpMenu()
	{

					sendQuest("@dre@Quests", 8144);  //Title
					clearQuestInterface();
					sendQuest("@dbl@The secret commands quest", 8145);
					sendQuest("@dbl@@dre@To start tele to 2511,3494...@dbl@", 8147);
                    sendQuest("@dbl@@dre@Then click board raft for your first instructions :) @dbl@", 8148);
					sendQuest("@dbl@@dre@ *future quest* @dbl@", 8149);
					sendQuest("@dbl@@dre@ *future quest* @dbl@", 8150);
					sendQuest("@dbl@@dre@ *future quest* @dbl@", 8151);
				        sendQuest("@dbl@@dre@ *future quest* @dbl@", 8152);
					sendQuest("@dbl@@dre@ *future quest* @dbl@", 8153);
						sendQuest("@dbl@@dre@ *future quest* @dbl@", 8154);
						sendQuest("@dbl@@dre@ *future quest* @dbl@", 8155);
						sendQuest("@dbl@@dre@ *future quest* @dbl@", 8156);
						sendQuest("@dbl@@dre@ *future quest* @dbl@", 8157);
						sendQuest("@dbl@*future quest*", 8160);

                                   	sendQuest("@dbl@@dre@ *future quest* @dbl@", 8161);
                                        sendQuest("@dbl@@dre@ *future quest* @dbl@", 8162);
					 sendQuest("@dbl@@dre@ *future quest*@dbl@", 8163);
					sendQuestSomething(8143);
					showInterface(8134);
					flushOutStream();

				}
public void HelpMenu()
    {

                    sendQuest("@dre@Training Area Help Menu", 8144);  //Title
                    clearQuestInterface();
                    sendQuest("@dre@First kill the Fire giants for a key", 8145);
                    sendQuest("@dbl@Once you have 3 of the keys use@dbl@", 8148);
                    sendQuest("@dbl@them on one of the chests@dbl@", 8149);
                    sendQuest("@dbl@They will be deleted from your inventory@dbl@", 8150);
                    sendQuest("@dbl@You should now get a reward!!!@dbl@", 8151);
                    sendQuest("@dbl@Code Created by Nate@dbl@", 8153);
                    sendQuest("@dbl@who goes by andrew1234321 on moparscape forums@dbl@", 8154);
                    sendQuestSomething(8143);
                    showInterface(8134);
                    flushOutStream();
    }
/*END OF MENUS*/

public long playerItemAmountCount = 0l;

	public boolean playerHasItemAmount(int itemID, int itemAmount) {
		//if(itemID == 0 || itemAmount == 0) return true;
		playerItemAmountCount = 0;
		for (int i=0; i<playerItems.length; i++)
{
			if (playerItems[i] == itemID+1)
{
				playerItemAmountCount = playerItemsN[i];
}
                 if(playerItemAmountCount >= itemAmount){
                 return true;}
		}
		//return (itemAmount <= playerItemAmountCount);
                  return false;
	}

public int amountOfItem(int itemID)
	{
		int i1 = 0;
		for(int i = 0; i < 28; i++)
		{
			if(playerItems[i] == (itemID +1))
			{
			 i1++;
			}
		}
		return i1;
	}

/*PKING VOIDS FROM RS3Scape*/
public void inCombat()
{
LogoutDelay = 1;
}
public void entangle()
{
EntangleDelay = 20;
}
public void uberentangle()
{
EntangleDelay = 40;
}
public void rush()
{
EntangleDelay = 40;
}
public void burst()
{
EntangleDelay = 50;
}
public void blitz()
{
EntangleDelay = 60;
}
public void barrage()
{
EntangleDelay = 80;
}
public void rapture()
{
EntangleDelay = 160;
}

public void youdied()
		{
for(int r=0; r<playerEquipment.length; r++) {
	try {
		int item = playerEquipment[r];
		if((item > 0) && (item < 20000)) {
			remove(item, r);
		}
	} catch(Exception e) { sendMessage("ERROR: Removing Equipment"); }
}
for(int rr=0; rr<playerItems.length; rr++) {
	try {
		if(playerItems[rr] > 0 && playerItems[rr] < 20000) {
			//createItem(currentX,currentY,playerItems[rr]-1);
			ItemHandler.addItem(playerItems[rr]-1, absX, absY, heightLevel, playerItemsN[rr], KillerId);
                        //createGroundItem(playerItems[rr]-1, absX, absY, playerItemsN[i]);
			deleteItem(playerItems[rr]-1, getItemSlot(playerItems[rr]-1), playerItemsN[rr]);
		}
	} catch(Exception e) {  }
}
removeAllItems();
for(int r=0; r<playerEquipment.length; r++) {
	try {
		int item = playerEquipment[r];
		if((item > 0) && (item < 20000)) {
			remove(item, r);
		}
	} catch(Exception e) { sendMessage("ERROR: Removing Equipment"); }
}
for(int rr=0; rr<playerItems.length; rr++) {
	try {
		if(playerItems[rr] > 0 && playerItems[rr] < 20000) {
			//createItem(currentX,currentY,playerItems[rr]-1);
			ItemHandler.addItem(playerItems[rr]-1, absX, absY,heightLevel, playerItemsN[rr], KillerId);
                        //createGroundItem(playerItems[rr]-1, absX, absY, playerItemsN[i]);
			deleteItem(playerItems[rr]-1, getItemSlot(playerItems[rr]-1), playerItemsN[rr]);
		}
	} catch(Exception e) {  }
}
deleteItem(6570, getItemSlot(6570), 1);

removeAllItems();
			teleportToX = 3093;
			teleportToY = 3491;
			heightLevel = 0;
			//pEmote = 15;
			//pWalk = 13;
			sendMessage("Oh dear you died!");
			hitDiff = 0;
			updateRequired = true; appearanceUpdateRequired = true;
		}

public void Poison()   {
                                //if(Poisoned = false)
                                {
                                if(PoisonDelay <= 1)
                                {
                                poisondmg = true;
                                newhptype = true;
                                hptype = 2;
				hitDiff = 1 + misc.random(5);
                                sendMessage("You start to die of poison");
                                PoisonDelay = 40;
                                playerLevel[3] -= hitDiff;
				updateRequired = true;
				hitUpdateRequired = true;
                                inCombat();
                                PoisonClear++;
                                }
				if(playerLevel[3] < 1)
				{
				playerLevel[3] = 0;
				}
                                if(playerLevel[3] == 0) // && (inclanwar = false)
{
ApplyDead();
                        pEmote = 2304;
                        actionTimer = 3;
                        teleportToX = 3093;
			teleportToY = 3491;
			updateRequired = true;
			appearanceUpdateRequired = true;
}
/*else if ((inclanwar == true) && (clan == 1)) {
ApplyDead2();
teleportToX = 2899;
teleportToY = 3557;
}
else if ((inclanwar == true) && (clan == 2)) {
ApplyDead2();
teleportToX = 3093;
teleportToY = 3491;
}*/
}
}

public void PoisonPlayer()
{
Poisoned = false;
PoisonClear = 0;
PoisonDelay = 40;
Poison = 1;
Poison();
}


public void KBDLair()   {
                                if(absY >= 9517 && absY <= 9546 && absX >= 2630 && absX <= 2650)
                                if(MonsterDelay <= 1)
                                {
				hitDiff = 3 + misc.random(78);
                                sendMessage("You get hit!");
                                MonsterDelay = 40;
                                currentHealth -= hitDiff;
				updateRequired = true;
				hitUpdateRequired = true;
                                inCombat();
                                }
				if(currentHealth < 1)
				{
				currentHealth = 0;
				}
                                if(currentHealth == 0)
		{
for(int r=0; r<playerEquipment.length; r++) {
	try {
		int item = playerEquipment[r];
		if((item > 0) && (item < 20000)) {
			remove(item, r);
		}
	} catch(Exception e) { sendMessage("ERROR: Removing Equipment"); }
}
for(int rr=0; rr<playerItems.length; rr++) {
	try {
		if(playerItems[rr] > 0 && playerItems[rr] < 20000) {
			deleteItem(playerItems[rr]-1, getItemSlot(playerItems[rr]-1), 1);
		}
	} catch(Exception e) {  }
}
removeAllItems();
			teleportToX = 3093;
			teleportToY = 3491;
			//pEmote = 15;
			//pWalk = 13;
			sendMessage("Oh dear you are dead!");
			setSkillLevel(3, 99, playerLevel[3]);
			currentHealth = 99;
			hitDiff = 0;
			updateRequired = true; appearanceUpdateRequired = true;
		}
}

public void Dungeon1()   {
                                if(absY >= 9476 && absY <= 9535 && absX >= 2549 && absX <= 2625)
                                if(MonsterDelay <= 1)
                                {
				hitDiff = 3 + misc.random(20);
                                sendMessage("Poison from the dungeon starts to kill you!");
                                MonsterDelay = 20;
                                currentHealth -= hitDiff;
				updateRequired = true;
				hitUpdateRequired = true;
                                inCombat();
                                }
				if(currentHealth < 1)
				{
				currentHealth = 0;
				}
                                if(currentHealth == 0)
		{
for(int r=0; r<playerEquipment.length; r++) {
	try {
		int item = playerEquipment[r];
		if((item > 0) && (item < 20000)) {
			remove(item, r);
		}
	} catch(Exception e) { sendMessage("ERROR: Removing Equipment"); }
}
for(int rr=0; rr<playerItems.length; rr++) {
	try {
		if(playerItems[rr] > 0 && playerItems[rr] < 20000) {
			deleteItem(playerItems[rr]-1, getItemSlot(playerItems[rr]-1), 1);
		}
	} catch(Exception e) {  }
}
removeAllItems();
			teleportToX = 3093;
			teleportToY = 3491;
			//pEmote = 15;
			//pWalk = 13;
			sendMessage("Oh dear you are dead!");
			setSkillLevel(3, 99, playerLevel[3]);
			currentHealth = 99;
			hitDiff = 0;
			updateRequired = true; appearanceUpdateRequired = true;
		}
}

	public void closeInterface() {
    if(playerbookopened){
        playerbookopened = false;
    }
		playerAssistant.removeAllWindows();
	}


	/*END OF PKING VOIDS*/

/*SKILLS ET*/

/*MISC*/

public int TakeMiscTimer = 0;

public void TakeMisc(String message1, String message2, String message3, int reqSkillNum, int lvlReq, int XPskillnum, int XPamount, int item, int itemAmount, int delay, int emote) {

if(TakeMiscTimer == 0) {
 if(playerLevel[reqSkillNum] >= lvlReq) {
   setAnimation(emote);
   sendMessage(message1);
   sendMessage(message2);
   addItem(item, itemAmount);
   addSkillXP(XPamount, XPskillnum);
   TakeMiscTimer = delay;
  }
  else if(playerLevel[reqSkillNum] < lvlReq) {
  sendMessage("You need a "+statName[reqSkillNum]+" level of "+lvlReq+" to "+message3+".");
  }
 }
}

/*THEIVING*/

public int theifTimer = 0;

public void TheifStall(String stallName, String message, int lvlReq, int XPamount, int item, int itemAmount, int delay, int emote, int objID, int objX, int objY, int depentchance, int restoreId) {

if(theifTimer == 0) {
 if(playerLevel[17] >= lvlReq) {
   setAnimation(emote);
   sendMessage("You steal from the "+stallName);
   sendMessage(message);
   addItem(item, itemAmount);
   addSkillXP(XPamount, 17);
   theifTimer = delay;
     if (misc.random(depentchance) == 0) {
         int face = 0;
         Optional<WorldObject2> worldObject = Region.getWorldObject(restoreId, objX, objY, 0);
         if (worldObject.isPresent()) {
             face = worldObject.get().getFace();
         }
         server.getGlobalObjects().add(new GlobalObject(objID, objX, objY, heightLevel, face, 10, 120, restoreId));
         sendMessage("The stall has ran out of stock, restocking now.");
     }
  }
  else if(playerLevel[17] < lvlReq) {
  sendMessage("You need a theiving level of "+lvlReq+" to theif from this stall.");
  }
 }
}

public void TakeCape(String god, int reqSkillNum, int lvlReq, int XPSkillNum, int XPamount, int item, int itemAmount, int delay, int emote) {

if(theifTimer == 0) {
 if(playerLevel[reqSkillNum] >= lvlReq) {
   setAnimation(emote);
   sendMessage("You bow down to "+god);
   sendMessage("You recieve the cape of "+god+".");
   addSkillXP(XPamount, XPSkillNum);
   addItem(item, itemAmount);
   theifTimer = delay;
  }
  else if(playerLevel[reqSkillNum] < lvlReq) {
  sendMessage("You need a "+statName[reqSkillNum]+" level of "+lvlReq+" to pray to "+god+".");
  }
 }
}

/*RUNECRAFT*/

public int RCTimer = 0;

public void CraftRunesRift(String runeName, int lvlReq, int XPamount, int rune, int runeAmount, int delay, int emote) {

if(RCTimer == 0) {
 if(playerLevel[20] >= lvlReq) {
   setAnimation(emote);
   sendMessage("You craft "+runeAmount+" "+runeName+" runes.");
   addSkillXP(XPamount, 20);
   addItem(rune, runeAmount);
   RCTimer = delay;
  }
  else if(playerLevel[20] < lvlReq) {
  sendMessage("You need a runecraft level of "+lvlReq+" to craft "+runeName+" runes.");
  }
 }
}

/*AGILITY*/

    public int AgilityTimer = 0;

    public void Agility(String message, int newX, int newY, int lvlReq, int XPgained, int item, int itemAmount, int delay, int emote) {

        if (AgilityTimer == 0) {
            if (playerLevel[16] >= lvlReq) {
                sendMessage(message);
                addSkillXP(XPgained, 16);
                teleportToX = newX;
                teleportToY = newY;
                addItem(item, itemAmount);
                AgilityTimer = delay;
                setAnimation(emote);
                updateRequired = true;
                appearanceUpdateRequired = true;
            } else if (playerLevel[16] < lvlReq) {
                sendMessage(
                        "You need an agility level of " + lvlReq
                        + " to use this obstacle.");
            }
        }
    }


/*WOODCUTTING*/

public boolean WC() {

if(WCTimer <= 0) {
if(TreeHP == 0) {
AddGlobalObj(TreeX, TreeY, 1341, 0, 10);
sendMessage("This tree has run out of logs");
ResetWC();
return false;
}
else {
if(!hasAxe()) {
sendMessage("You need an axe to chop down this tree.");
ResetWC();
}
else if(hasAxe()) {
addSkillXP(WCxp, 8);
if(!addItem(logID, logAmount)) {
ResetWC();
return false;
}
else {
sendMessage("You cut and tree, and get some money!");
WCTimer = TreeTimer;
TreeHP--;
return true;
}
}
}
}
return false;
}

public void ResetWC() {

IsWcing = false;
WCTimer = 0;
logID = 0;
logAmount = 0;
TreeHP = 20;
TreeX = 0;
TreeY = 0;
TreeTimer = 0;
resetAnimation();
resetanim = 4;

}

public void Woodcutting(String logName,  int lvlReq, int XPamount, int log, int amount, int obj, int X, int Y, int emote) {

if(WCTimer <= 0) {
 if(playerLevel[8] >= lvlReq) {
   pEmote = emote;
   resetanim = 999;
   sendMessage("You begin to cut the "+logName+" tree.");
   logID = log;
   logAmount = amount;
   TreeX = X;
   TreeY = Y;
   TreeTimer = GetWCBonus(obj);
   WCxp = XPamount;
   WCTimer = TreeTimer;
   IsWcing = true;
  }
  else if(playerLevel[8] < lvlReq) {
  sendMessage("You need a woodcutting level of "+lvlReq+" to chop down this tree.");
  }
 }
}

public int GetWCBonus(int objectID) {

int lvlB = (playerLevel[8] / 4);

switch (objectID) {

case 1276:
case 1277:
case 1278:
case 1279:
case 1280:
case 1282:
case 1283:
case 1284:
case 1285:
case 1286:
case 1289:
case 1290:
case 1291:
case 1315:
case 1316:
case 1318:
case 1319:
case 1330:
case 1331:
case 1332:
case 1365:
case 1383:
case 1384:
case 2409:
case 3033:
case 3034:
case 3035:
case 3036:
case 3881:
case 3882:
case 3883:
case 5902:
case 5903:
case 5904:
return 25-lvlB;
//break;

case 1281:
case 3037:
return 35-lvlB;
//break;

case 1308:
case 5551:
case 5552:
case 5553:
return 45-lvlB;
//break;

case 1307:
case 4674:
return 60-lvlB;
//break;

case 1309:
return 85-lvlB;
//break;

case 1292:
case 1306:
return 100-lvlB;
//break;

}
return 0;
}


public void Mining() // 2090-2111 2119-2140 2704 3042 3043 3431 4676 6943-6948
{
		if (actionName.equalsIgnoreCase("mineclay"))
		{
			addSkillXP(5,14);
			addItem(434, 1);
		}
		if (actionName.equalsIgnoreCase("minecopper"))
		{
			addSkillXP(18,14);
			addItem(436, 1);
		}
		if (actionName.equalsIgnoreCase("minetin"))
		{
			addSkillXP(18,14);
			addItem(438, 1);
		}
		if (actionName.equalsIgnoreCase("minelimestone")) //4027-4030
		{
			addSkillXP(27,14);
			addItem(3211, 1);
		}
		if (actionName.equalsIgnoreCase("mineessence"))
		{
			addSkillXP(5,14);
			addItem(1436, 1);
		}
		if (actionName.equalsIgnoreCase("mineblurite") && playerLevel[14] >= 10)
		{
			addSkillXP(18,14);
			addItem(668, 1);
		}
		else if (actionName.equalsIgnoreCase("mineblurite") && playerLevel[14] < 10)
		{
			sendMessage("You must be at least level 10 to mine this rock!");
		}
		if (actionName.equalsIgnoreCase("mineiron") && playerLevel[14] >= 15)
		{
			addSkillXP(35,14);
			addItem(440, 1);
		}
		else if (actionName.equalsIgnoreCase("mineiron") && playerLevel[14] < 15)
		{
			sendMessage("You must be at least level 15 to mine this rock!");
		}
		if (actionName.equalsIgnoreCase("minesilver") && playerLevel[14] >= 20)
		{
			addSkillXP(40,14);
			addItem(442, 1);
		}
		else if (actionName.equalsIgnoreCase("minesilver") && playerLevel[14] < 20)
		{
			sendMessage("You must be at least level 20 to mine this rock!");
		}
		if (actionName.equalsIgnoreCase("minecoal") && playerLevel[14] >= 30)
		{
			addSkillXP(50,14);
			addItem(453, 1);
		}
		else if (actionName.equalsIgnoreCase("minecoal") && playerLevel[14] < 30)
		{
			sendMessage("You must be at least level 30 to mine this rock!");
		}
		if (actionName.equalsIgnoreCase("minegold") && playerLevel[14] >= 40)
		{
			addSkillXP(65,14);
			addItem(444, 1);
		}
		else if (actionName.equalsIgnoreCase("minegold") && playerLevel[14] < 40)
		{
			sendMessage("You must be at least level 40 to mine this rock!");
		}
		if (actionName.equalsIgnoreCase("minegems") && playerLevel[14] >= 40)
		{
			addSkillXP(65,14);
		}
		else if (actionName.equalsIgnoreCase("minegems") && playerLevel[14] < 40)
		{
			sendMessage("You must be at least level 40 to mine this rock!");
		}
		if (actionName.equalsIgnoreCase("minemithril") && playerLevel[14] >= 55)
		{
			addSkillXP(80,14);
			addItem(447, 1);
		}
		else if (actionName.equalsIgnoreCase("minemithril") && playerLevel[14] < 55)
		{
			sendMessage("You must be at least level 55 to mine this rock!");
		}
		if (actionName.equalsIgnoreCase("mineadamant") && playerLevel[14] >= 70)
		{
			addSkillXP(95,14);
			addItem(449, 1);
		}
		else if (actionName.equalsIgnoreCase("mineadamant") && playerLevel[14] < 70)
		{
			sendMessage("You must be at least level 70 to mine this rock!");
		}
		if (actionName.equalsIgnoreCase("minerunite") && playerLevel[14] >= 85)
		{
			addSkillXP(125,14);
			addItem(Item2.randomRuneRock(), 1);
		}
		else if (actionName.equalsIgnoreCase("minerunite") && playerLevel[14] < 85)
		{
			sendMessage("You must be at least level 85 to mine this rock!");
		}
		if (actionName.equalsIgnoreCase("mineelemental")) //3403
		{
			addItem(2892, 1);
		}
	}



public void make(){
	if (actionTimer == 0)
	{
		addItem(383,1);
		sendMessage("You catch a shark.");
		addSkillXP((2500*playerLevel[10]), 10);
		actionName = "make";
		actionTimer = 10;
		pEmote = 0x306;
		updateRequired = true; appearanceUpdateRequired = true;
	}
}

public void turtle(){
	if (actionTimer == 0)
	{
		addItem(395,1);
		sendMessage("You catch a turtle.");
		addSkillXP((3000*playerLevel[10]), 10);
		actionName = "make";
		actionTimer = 10;
		pEmote = 0x306;
		updateRequired = true; appearanceUpdateRequired = true;
	}
}

public void manta(){
	if (actionTimer == 0)
	{
		addItem(389,1);
		sendMessage("You catch a manta ray.");
		addSkillXP((5000*playerLevel[10]), 10);
		actionName = "make";
		actionTimer = 10;
		pEmote = 0x306;
		updateRequired = true; appearanceUpdateRequired = true;
	}
}

public void lob(){
	if (actionTimer == 0)
	{
		addItem(377,1);
		sendMessage("You catch a lobster.");
		addSkillXP((2000*playerLevel[10]), 10);
        actionName = "lob";
		actionTimer = 10;
		pEmote = 0x306;
		updateRequired = true; appearanceUpdateRequired = true;
	}
}

public void carb(){
	if (actionTimer == 0)
	{
		addItem(363,1);
		sendMessage("You catch a bass.");
		addSkillXP((3500*playerLevel[10]), 10);
        actionName = "carp";
		actionTimer = 10;
		pEmote = 0x306;
		updateRequired = true; appearanceUpdateRequired = true;
	}
}

public void iron(){
	if (actionTimer == 0)
	{
		addItem(2351,1);
		deleteItem(440,getItemSlot(440),1);
		sendMessage("You make an iron bar.");
		addSkillXP((2000*playerLevel[13]), 13);
        actionName = "iron";
		actionTimer = 10;
		startAnimation(0x383);
		updateRequired = true; appearanceUpdateRequired = true;
	}
}

public void stick(){
	if (actionTimer == 0)
	{
	    sendMessage("You whacked the cow!");
	    addSkillXP((14*playerLevel[18]), 18);
        actionName = "stick";
		actionTimer = 10;
		startAnimation(0x422);
		updateRequired = true; appearanceUpdateRequired = true;
	}
}

public void silver2(){
	if (actionTimer == 0)
	{
		addItem(2355,1);
		sendMessage("You make a silver bar.");
		deleteItem(442,getItemSlot(442),1);
		addSkillXP((2500*playerLevel[13]), 13);
        actionName = "silver";
		actionTimer = 10;
		startAnimation(0x383);
		updateRequired = true; appearanceUpdateRequired = true;
	}
}

public void rune(){
	if (actionTimer == 0)
	{
	    addItem(2363,1);
		sendMessage("You make a rune bar.");
		deleteItem(451,getItemSlot(451),1);
		addSkillXP((9500*playerLevel[13]), 13);
        actionName = "rune";
		actionTimer = 10;
		startAnimation(0x383);
		updateRequired = true; appearanceUpdateRequired = true;
	}
}

public void adam(){
	if (actionTimer == 0)
	{
		addItem(2361,1);
		sendMessage("You make a adamant bar.");
		deleteItem(449,getItemSlot(449),1);
		addSkillXP((8000*playerLevel[13]), 13);
        actionName = "adam";
		actionTimer = 10;
		startAnimation(0x383);
		updateRequired = true; appearanceUpdateRequired = true;

	}
}

public void mith(){
	if (actionTimer == 0)
	{
		addItem(2359,1);
		sendMessage("You make a mith bar.");
		deleteItem(447,getItemSlot(447),1);
		addSkillXP((700*playerLevel[13]), 13);
        actionName = "mith";
		actionTimer = 10;
		startAnimation(0x383);
		updateRequired = true; appearanceUpdateRequired = true;
	}
}

public void gold(){
	if (actionTimer == 0)
	{
		addItem(2357,1);
		sendMessage("You make a gold bar.");
		deleteItem(444,getItemSlot(444),1);
		addSkillXP((7500*playerLevel[13]), 13);
        actionName = "gold";
		actionTimer = 10;
		startAnimation(0x383);
		updateRequired = true; appearanceUpdateRequired = true;
	}
}

public void tin(){
	if (actionTimer == 0)
	{
		addItem(2349,1);
		sendMessage("You make a Bronze bar.");
		deleteItem(438,getItemSlot(438),1);
		addSkillXP((2500*playerLevel[13]), 13);
        actionName = "tin";
		actionTimer = 10;
		startAnimation(0x383);
		updateRequired = true; appearanceUpdateRequired = true;
	}
}

public void Copper(){
	if (actionTimer == 0)
	{
		addItem(2349,1);
		sendMessage("You make a Bronze bar.");
		deleteItem(436,getItemSlot(436),1);
		addSkillXP((2500*playerLevel[13]), 13);
        actionName = "copper";
		actionTimer = 10;
		startAnimation(0x383);
		updateRequired = true; appearanceUpdateRequired = true;
	}

}
public void cookItem(int fish) {

int cooking[] = new int[6];
//cooking[6] = fish;

int tryCook = 0;

boolean valid = true;

boolean cookingGaunlets = false;
if(playerEquipment[playerHands] == 775)
cookingGaunlets = true;

switch(fish) {

case 317:
cooking[1] = 0;
cooking[2] = playerLevel[7];
cooking[3] = 7954;
cooking[4] = 315;
cooking[5] = 15;
break;

case 377:
cooking[1] = 39;
cooking[2] = playerLevel[7];
cooking[3] = 381;
cooking[4] = 379;
cooking[5] = 40;
break;

case 383:
cooking[1] = 85;
cooking[2] = playerLevel[7];
cooking[3] = 387;
cooking[4] = 385;
cooking[5] = 75;
break;

case 395:
cooking[1] = 90;
cooking[2] = playerLevel[7];
cooking[3] = 399;
cooking[4] = 397;
cooking[5] = 120;
break;

case 389:
cooking[1] = 95;
cooking[2] = playerLevel[7];
cooking[3] = 393;
cooking[4] = 391;
cooking[5] = 175;
break;

default:
valid = false;
break;

}

if(cooking[2] >= cooking[1] && valid) {

sendMessage("You begin to cook the "+getItemName(cooking[4])+".");
setAnimation(896);

if(!cookingGaunlets)
tryCook = misc.random(cooking[1] / 3);
else if(cookingGaunlets)
tryCook = misc.random(cooking[1] / 4);

if(cooking[1] > cooking[2]) {
sendMessage("You end up burning the "+getItemName(cooking[4])+".");
deleteItem(fish, getItemSlot(fish), 1);
addItem(cooking[3], 1);
}
else if(cooking[1] < cooking[2]){
sendMessage("You successfully cook the "+getItemName(cooking[4])+".");
addSkillXP((cooking[5]*playerLevel[7]), 7);
deleteItem(fish, getItemSlot(fish), 1);
addItem(cooking[4], 1);
}

}

}


/*END OF SKILLS*/

/* BONES AND FOOD FROM RS3Scape */
public boolean buryBones(int fromSlot)
	{
		if (playerItemsN[fromSlot]!=1 || playerItems[fromSlot] < 1)
		{
			return false;
		}
		int buryItem = playerItems[fromSlot];
		int buryXP = 0;
                int addHerb = 0;
		int myHP = playerLevel[playerHitpoints];
		if ((buryItem-1) == 532 && (buryItem-1) == 3125 && (buryItem-1) == 3127 && (buryItem-1) == 3128 && (buryItem-1) == 3129 && (buryItem-1) == 3130 && (buryItem-1) == 3132 && (buryItem-1) == 3133)
		{
			buryXP = 1500;
		}
		else if ((buryItem-1) == 536)
		{
			buryXP = 7200;
		}
		else if ((buryItem-1) == 534)
		{
			buryXP = 3000;
		}
		else if ((buryItem-1) == 4812)
		{
			buryXP = 2500;
		}
		else if ((buryItem-1) == 4830)
		{
			buryXP = 8000;
		}
		else if ((buryItem-1) == 4832)
		{
			buryXP = 10000;
		}
		else if ((buryItem-1) == 4834)
		{
			buryXP = 80000;
		}
		else if ((buryItem-1) == 2681)
		{
		clue();
                cluelevel = 1;
                addItem(2681, 1);
		}
		else if ((buryItem-1) == 2682)
		{
		clue();
                cluelevel = 2;
                addItem(2682, 1);
		}
		else if ((buryItem-1) == 2683)
		{
		clue();
                cluelevel = 3;
                addItem(2683, 1);
		}
		else if ((buryItem-1) == 952)
		{
                if(cluelevel > 0) {
                if(cluedebug == true)
                {
                sendMessage("Clue Level: "+cluelevel);
                sendMessage("Clue Stage: "+cluestage);
                sendMessage("Clue ID: "+clueid);
                sendMessage("X coord: "+absX);
                sendMessage("Y coord: "+absY);
                }
                }
                addItem(952, 1);
		}
		else if ((buryItem-1) == 379)
                {
                if(myHP <= 99)
		{
				heal = 12;
                                hitDiff = -heal;
                                myHP += heal;
				updateRequired = true;
				hitUpdateRequired = true;
                                sendMessage("You eat the lobster, it heals 12 hitpoints.");
                                setAnimation(829);
		}
                else if(myHP >= 99)
                {
                return true;
                }
                }
		else if ((buryItem-1) == 365)
                {
                if(myHP <= 99)
		{
				heal = 8;
                                hitDiff = -heal;
                                myHP += heal;
				updateRequired = true;
				hitUpdateRequired = true;
                                sendMessage("You eat the bass, it heals 8 hitpoints.");
                                setAnimation(829);
		}
                else if(myHP >= 99)
                {
                return true;
                }
                }
		else if ((buryItem-1) == 385)
                {
                if(myHP <= 99)
		{
				heal = 27;
                                hitDiff = -heal;
                                myHP += heal;
				updateRequired = true;
				hitUpdateRequired = true;
                                sendMessage("You eat the shark");
                                setAnimation(829);
		}
                else if(myHP >= 99)
                {
                return true;
                }
                }
		else if ((buryItem-1) == 397)
                {
                if(myHP <= 99)
		{
				heal = 30;
                                hitDiff = -heal;
                                myHP += heal;
				updateRequired = true;
				hitUpdateRequired = true;
                                sendMessage("You eat the turtle, it heals 30 hitpoints.");
                                setAnimation(829);
		}
                else if(myHP >= 99)
                {
                return true;
                }
                }
		else if ((buryItem-1) == 391)
                {
                if(myHP <= 99)
		{
				heal = 30;
                                hitDiff = -heal;
                                myHP += heal;
				updateRequired = true;
				hitUpdateRequired = true;
                                sendMessage("You eat the manta ray, it heals 30 hitpoints.");
                                setAnimation(829);
		}
                else if(myHP >= 99)
                {
                return true;
                }
                }
		else if ((buryItem-1) == 347)
                if (absY >= 3672)
                {
                sendMessage("You can't use this above level 20 wilderness.");
                }
                else
		{
                sendMessage("You teleport to the abyss.");
		teleportToX = 3040;
                teleportToY = 4842;
		}
		//Here we finally change the skill
		if (addSkillXP(buryXP, 5)) //5 for prayer skill
		{
			deleteItem((buryItem-1), fromSlot, 1);
			return true;
		}

                refreshSkills();
		//Here we Do the herblore processing shit!
		if(addHerb > 0) {
		if (addSkillXP(buryXP, 15)) { //15 for herblore skill
			deleteItem((buryItem-1), fromSlot, 1);
			addItem(addHerb, 1);
			return true;
		}
		}
		return false;
	}
/*END OF BONES AND FOOD*/

public void sendQuest(String s, int id) {
    playerAssistant.sendQuest(s, id);
}

	public void setAnimation(int i) {
		//pEmote = i;
		//updateRequired = true;
		//appearanceUpdateRequired = true;
		startAnimation(i);
	}
    public void resetAnimation2() {
        startAnimation(65535);
    }
	public void resetAnimation() {
		pEmote = playerSE;
		updateRequired = true;
		appearanceUpdateRequired = true;
	}

	public void randomize(int o,int oo,int ooo,int oooo) {
        playerAssistant.randomize(o, oo, ooo, oooo);
    }

    public boolean hasWalkableInterface() {
        return playerAssistant.hasWalkableInterface();
    }

    public void removeWalkableInterface() {
        playerAssistant.removeWalkableInterface();
    }

    public void walkableInterface(int id) {
        playerAssistant.walkableInterface(id);
    }
	public void sendFrame126(String s, int id) {
	    playerAssistant.sendFrame126(s, id);
	}

	public void sendFrame248(int MainFrame, int SubFrame) {
		playerAssistant.sendFrame248(MainFrame, SubFrame);
	}

	public void sendFrame200(int MainFrame, int SubFrame) {
		playerAssistant.sendFrame200(MainFrame, SubFrame);
	}

	public void sendFrame75(int MainFrame, int SubFrame) {
		playerAssistant.sendFrame75(MainFrame, SubFrame);
	}

	public void sendFrame164(int Frame) {
		playerAssistant.sendFrame164(Frame);
	}

	public void sendFrame246(int MainFrame, int SubFrame, int SubFrame2) {
		playerAssistant.sendFrame246(MainFrame, SubFrame, SubFrame2);
	}

	public void sendFrame185(int Frame) {
		playerAssistant.sendFrame185(Frame);
	}

	public void sendFrame171(int MainFrame, int SubFrame) {
		playerAssistant.sendFrame171(MainFrame, SubFrame);
	}

	public void RemoveAllWindows() {
		playerAssistant.removeAllWindows();
	}

	public void sendQuestSomething(int id) {
		playerAssistant.sendQuestSomething(id);
	}

	public void clearQuestInterface() {
		for(int x = 0; x < QuestInterface.length; x++) {
			sendFrame126("", QuestInterface[x]);
		}
	}
	public void showInterface(int interfaceid) {
		playerAssistant.showInterface(interfaceid);
	}

public void selectoption(String question, String s1, String s2, String s3)
{
sendFrame171(1, 2465);
sendFrame171(0, 2468);
sendFrame126(question, 2460);
sendFrame126(s1, 2461);
sendFrame126(s2, 2462);
sendFrame126(s3, 2463);
sendFrame164(2459);
}

	public int[] QuestInterface = {
		8145, 8147, 8148, 8149, 8150, 8151, 8152, 8153, 8154, 8155, 8156, 8157, 8158, 8159, 8160, 8161, 8162,
		8163, 8164, 8165, 8166, 8167, 8168, 8169, 8170, 8171, 8172, 8173, 8174, 8175, 8176, 8177, 8178, 8179,
		8180, 8181, 8182, 8183, 8184, 8185, 8186, 8187, 8188, 8189, 8190, 8191, 8192, 8193, 8194, 8195, 12174,
		12175, 12176, 12177, 12178, 12179, 12180, 12181, 12182, 12183, 12184, 12185, 12186, 12187, 12188, 12189,
		12190, 12191, 12192, 12193, 12194, 12195, 12196, 12197, 12198, 12199, 12200, 12201, 12202, 12203, 12204,
		12205, 12206, 12207, 12208, 12209, 12210, 12211, 12212, 12213, 12214, 12215, 12216, 12217, 12218, 12219,
		12220, 12221, 12222, 12223
	};

	public String statName[] = {"attack", "defence", "strength", "hitpoints", "ranged", "prayer", "magic", "cooking",
		"woodcutting", "fletching", "fishing", "firemaking", "crafting", "smithing", "mining", "herblore", "agility",
		 "thieving", "slayer", "farming", "runecrafting"
    	};
	public String BonusMySqlName[] = {"attack_stab", "attack_slash", "attack_crush", "attack_magic", "attack_range",
		"defence_stab", "defence_slash", "defence_crush", "defence_magic", "defence_range", "other_strength",
		"other_prayer"
    	};
	public String BonusName[] = {"Stab", "Slash", "Crush", "Magic", "Range", "Stab", "Slash", "Crush", "Magic", "Range",
		"Strength", "Prayer"
	};
	public int pCHead;
	public int pCBeard;
	public int pCTorso;
	public int pCArms;
	public int pCHands;
	public int pCLegs;
	public int pCFeet;
	public int pColor;
	public int pGender;
	public int i;
	public int gender;

	private int XremoveSlot = 0;
	private int XinterfaceID = 0;
	private int XremoveID = 0;
	private long lastPickup = 0;
	public int emotes = 0;


        public int doors = -1;

	private int woodcutting[] = {0,0,0,1,-1,2};
	private int fletching[] = {0,0,0,1,-1,0,-1};
	private int mining[] = {0,0,0,1,-1};
	private int smelting[] = {0,0,0,-1,-1,-1,0};
	private int smithing[] = {0,0,0,1,-1,0};
	private int crafting[] = {0,0,0,1,-1};
	private int useitems[] = {-1,-1,-1,-1};
	private int fishing[] = {0,0,0,1,-1,-1,-1,0,0};
	private int prayer[] = {0,1,0,1,-1,-1};
	private int cooking[] = {0,0,0,1,-1,-1,-1};
        private int firemaking[] = {0,0,0,1,-1};

/*
WOODCUTTING
[0] = woodcutting
[1] = Level
[2] = Exp
[3] = Exp Rate
[4] = Item
[5] = Distance

FLETCHING
[0] = fletching
[1] = Level
[2] = Exp
[3] = Exp Rate
[4] = Item
[5] = Asking
[6] = Make

MINING
[0] = mining
[1] = Level
[2] = Exp
[3] = Exp Rate
[4] = Item

SMELTING
[0] = smelting
[1] = Level
[2] = Exp
[3] = Item
[4] = What
[5] = What Slot
[6] = Del Coal

SMITHING
[0] = smithing
[1] = Level
[2] = Smith Type
[3] = Exp Rate
[4] = Item
[5] = smithing loop value

USEITEMS
[0] = use id
[1] = used on id
[2] = used on slot
[3] = use slot

CRAFTING
[0] = crafting
[1] = Level
[2] = Exp
[3] = Exp Rate
[4] = Item

FISHING
[0] = fishing
[1] = Level
[2] = Exp
[3] = Exp Rate
[4] = Item
[5] = DelItem
[6] = FishingEquip
[7] = FishingEmotion
[8] = FishingRandom

PRAYER
[0] = prayer
[1] = Level (always 1)
[2] = Exp
[3] = Exp Rate
[4] = DelItem
[5] = DelItemSlot

COOKING
[0] = cooking
[1] = Level
[2] = Exp
[3] = Exp Rate
[4] = Item
[5] = UsedItem
[6] = BurnedItem

*/

	public int skillX = -1;
	public int skillY = -1;
	public int PickUpDelete = 0;
	public int CombatExpRate = 1;
	public int SkillID = 0;
	public boolean WildernessWarning = false;
	public boolean superRestore = false;
    public int abc;
    public int cba;
    public int aaa;
    public int abc2;
    public int strPotTimer = 0;
    public boolean strPot = true;
    public int attPotTimer = 0;
    public boolean attPot = true;
    public int defPotTimer = 0;
    public boolean defPot = true;
    public int agilPotTimer = 0;
    public boolean agilPot = true;
    public int fishPotTimer = 0;
    public boolean fishPot = true;
    public int rangePotTimer = 0;
    public boolean rangePot = true;
    public int magePotTimer = 0;
    public boolean magePot = true;
        public int LogoutDelay = 0;
        public int EntangleDelay = 0;
        public int PkingDelay = 0;
        public int LoopAttDelay = 0;
        public int NpcAttDelay = 0;
        public int MonsterDelay = 0;
        public int PoisonDelay = 9999999;
        public int PoisonClear = 0;
        public int Poison = 0;
        public int KillerId = playerId;
	public boolean Poisoned = false;
	public boolean pkEnabled = true;
        public boolean cluedebug = false;
        public int heal = 0;
        public int cluestage = 0;
        public int clueid = 0;
        public int cluelevel = 0;
        public int Read1 = 0;
        public int Read2 = 0;
        public int Read3 = 0;
        public int playerLastLogin = 20060101;
        public String lastlogin = "127.0.0.1";
        public int lastlogintime;
	public int reputation = 0;
        public int mutedate = 0; // date muted so they can be unmuted in 24 hours
        public int muted = 0; // 0 = unmuted 1 = muted
        /*QUEST 1 INTS*/
        //public int guard = 0;
        /*END OF QUEST 1 INTS*/


	private int WanneBank = 0;
	public int WanneShop = 0;

	public int OriginalWeapon = -1;
	public int OriginalShield = -1;

	public static final int bufferSize = 1000000;
	private static final int networkBufferSize = 64 * 1024;
	private Channel nettyChannel;
	private final NettyInputStream nettyInput = new NettyInputStream(networkBufferSize);
	public java.io.InputStream in;
	public java.io.OutputStream out;
	private volatile FutureTask<Void> loginTask;
	private volatile ThreadPoolExecutor loginExecutor;

	public Cryption inStreamDecryption = null, outStreamDecryption = null;


	public int lowMemoryVersion = 0;

	public int timeOutCounter = 0;		// to detect timeouts on the connection to the client

	public int returnCode = 2; //Tells the client if the login was successfull

	public client(Channel channel, int _playerId) {
		super(_playerId);
		nettyChannel = channel;
		in = nettyInput;
		out = new NettyOutputStream(channel);

		outStream = new stream(new byte[bufferSize]);
		outStream.currentOffset = 0;
		inStream = new stream(new byte[bufferSize]);
		inStream.currentOffset = 0;

	}

	private static final class NettyOutputStream extends OutputStream {
		private final Channel channel;
		private final AtomicInteger pendingBytes = new AtomicInteger();

		private NettyOutputStream(Channel channel) {
			this.channel = channel;
		}

		@Override
		public void write(int value) throws IOException {
			write(new byte[] {(byte) value}, 0, 1);
		}

		@Override
		public void write(byte[] bytes, int offset, int length) throws IOException {
			if (bytes == null) {
				throw new NullPointerException();
			}
			if (offset < 0 || length < 0 || length > bytes.length - offset) {
				throw new IndexOutOfBoundsException();
			}
			if (length == 0) {
				return;
			}
			if (!channel.isConnected()) {
				throw new IOException("Client connection is closed.");
			}

			byte[] copy = Arrays.copyOfRange(bytes, offset, offset + length);
			int queuedBytes;
			do {
				queuedBytes = pendingBytes.get();
				if (length > bufferSize - queuedBytes) {
					channel.close();
					throw new IOException("Client output queue is full.");
				}
			} while (!pendingBytes.compareAndSet(queuedBytes, queuedBytes + length));

			ChannelFuture writeFuture;
			try {
				writeFuture = channel.write(ChannelBuffers.wrappedBuffer(copy));
			} catch (RuntimeException e) {
				pendingBytes.addAndGet(-length);
				throw new IOException("Unable to queue client output.", e);
			}
			writeFuture.addListener(new ChannelFutureListener() {
				@Override
				public void operationComplete(ChannelFuture future) {
					pendingBytes.addAndGet(-length);
					if (!future.isSuccess()) {
						channel.close();
					}
				}
			});
		}

		@Override
		public void flush() {
			// Netty writes are submitted immediately to the channel.
		}

		@Override
		public void close() {
			channel.close();
		}
	}

	void startLogin(ThreadPoolExecutor executor) {
		FutureTask<Void> task = new FutureTask<Void>(new LoginTask());
		loginExecutor = executor;
		loginTask = task;
		executor.execute(task);
	}

	void cancelLogin() {
		FutureTask<Void> task = loginTask;
		ThreadPoolExecutor executor = loginExecutor;
		if (task != null && task.cancel(true) && executor != null) {
			executor.remove(task);
		}
	}

	public boolean receiveData(ChannelBuffer data) {
		return nettyInput.offer(data);
	}

	public void connectionClosed() {
		nettyInput.close();
		disconnected = true;
		synchronized (this) {
			notifyAll();
		}
		PlayerHandler currentHandler = handler;
		if (currentHandler != null) {
			currentHandler.disconnectNow(playerId, this);
		}
	}

	public void closeConnection() {
		connectionClosed();
		if (nettyChannel != null) {
			nettyChannel.close();
		}
	}

	public void shutdownError(String errorMessage) {
		misc.println("Fatal: "+errorMessage);
		destruct();
	}
    public void movePlayer(int x, int y, int z) {
        teleportToX = x;
        teleportToY = y;
        heightLevel = z;
    }

    public void destruct() {

        try {
            if (nettyChannel != null) {

                CycleEventHandler.getSingleton().stopEvents(this);
                server.getEventHandler().stop(this);

                misc.println("ClientHandler: Client " + playerName + " disconnected.");

                disconnected = true;

                closeConnection();
            }

        } finally {

            nettyChannel = null;
            in = null;
            out = null;
            inStream = null;
            outStream = null;

           isActive = false;
           disconnected = true;

            synchronized (this) {
                notifyAll();
            }

            super.destruct();
        }
    }
public boolean banned(String host)
	{
		try
		{
			BufferedReader in = new BufferedReader(new FileReader("data/bannedusers.dat"));
			String data = null;
			while ((data = in.readLine()) != null)
			{
				if (host.equalsIgnoreCase(data))
				{
					return true;
				}
			}
		}
		catch (IOException e)
		{
			System.out.println("Critical error while checking banned");
			e.printStackTrace();
		}
		return false;
	}

public void appendToBanned (String player) {

      BufferedWriter bw = null;

      try {
         bw = new BufferedWriter(new FileWriter("data/bannedusers.txt", true));
	 bw.write(player);
	 bw.newLine();
	 bw.flush();
      } catch (IOException ioe) {
	 ioe.printStackTrace();
      } finally {
	 if (bw != null) try {
	    bw.close();
	 } catch (IOException ioe2) {
	    sendMessage("Error banning user!");
	 }
      }

   }


public void appendToMacroWarn (String player) {

      BufferedWriter bw = null;

      try {
         bw = new BufferedWriter(new FileWriter("data/macrowarn.txt", true));
	 bw.write(player);
	 bw.newLine();
	 bw.flush();
      } catch (IOException ioe) {
	 ioe.printStackTrace();
      } finally {
	 if (bw != null) try {
	    bw.close();
	 } catch (IOException ioe2) {
	    sendMessage("Error giving warning!");
	 }
      }

   }


public void appendConnected() {

      BufferedWriter bw = null;

      try {
         bw = new BufferedWriter(new FileWriter("./Data/connectedfrom/"+playerName+".txt", true));
	 bw.write(connectedFrom);
	 bw.newLine();
	 bw.flush();
      } catch (IOException ioe) {
	 ioe.printStackTrace();
      } finally {
	 if (bw != null) try {
	    bw.close();
	 } catch (IOException ioe2) {
	    sendMessage("Error saving user connect data");
	 }
      }

   }


    public void flushOutStream() {
        if (disconnected) return;

        synchronized (this) {
			if (disconnected || outStream == null || out == null || outStream.currentOffset == 0) return;
			int dataLen = outStream.currentOffset;
			try {
				out.write(outStream.buffer, 0, dataLen);
				outStream.currentOffset = 0;
			} catch (IOException e) {
				closeConnection();
			}
		}
    }
    private void directFlushOutStream() throws java.io.IOException {
        if (out == null || outStream.currentOffset <= 0) return;

        out.write(outStream.buffer, 0, outStream.currentOffset);
        out.flush(); // optional but safer during login

        outStream.currentOffset = 0;
    }
    private void fillInStream(int forceRead) throws java.io.IOException {
        inStream.currentOffset = 0;

        int totalRead = 0;

        while (totalRead < forceRead) {
            int read = in.read(
                    inStream.buffer,
                    totalRead,
                    forceRead - totalRead
            );

            if (read == -1) {
                throw new java.io.IOException("Client disconnected during login read.");
            }

            totalRead += read;
        }
    }
  /*PASSWORD ENCRYPTION - IF I EVER NEED A HOST I DON'T NEED TO WORRY ABOUT PW SHIT!*/
  private static String getString( byte[] bytes )
  {
    StringBuffer sb = new StringBuffer();
    for( int i=0; i<bytes.length; i++ )
    {
      byte b = bytes[ i ];
      sb.append( ( int )( 0x00FF & b ) );
      if( i+1 <bytes.length )
      {
        sb.append( "-" );
      }
    }
    return sb.toString();
  }

  private static byte[] getBytes( String str )
  {
    ByteArrayOutputStream bos = new ByteArrayOutputStream();
    StringTokenizer st = new StringTokenizer( str, "-", false );
    while( st.hasMoreTokens() )
    {
      int i = Integer.parseInt( st.nextToken() );
      bos.write( ( byte )i );
    }
    return bos.toByteArray();
  }

  public static String md5( String source )
  {
    try
    {
     MessageDigest md = MessageDigest.getInstance( "MD5" );
     byte[] bytes = md.digest( source.getBytes() );
     return getString( bytes );
    }
    catch( Exception e )
    {
     e.printStackTrace();
     return null;
    }
  }
/////////////////////////////END OF ENCRYPTION/////////////////////////////////////////

	private final class LoginTask implements Callable<Void>, Runnable {
		@Override
		public Void call() {
			login();
			return null;
		}

		private void login() {
		// we just accepted a new connection - handle the login stuff
		isActive = false;
		long serverSessionKey = 0;
		// randomize server part of the session key
		serverSessionKey = ((long)(java.lang.Math.random() * 99999999D) << 32) + (long)(java.lang.Math.random() * 99999999D) + (long)(java.lang.Math.random() * 99999999D);

		try {
		try {
fillInStream(1); //Anti-nuller by Slysoft
			// this is part of the usename. Maybe it's used as a hash to select the appropriate
			// login server
			int namePart = inStream.readUnsignedByte();
			for(int i = 0; i < 8; i++) out.write(0);		// is being ignored by the client

			// login response - 0 means exchange session key to establish encryption
			// Note that we could use 2 right away to skip the cryption part, but i think this
			// won't work in one case when the cryptor class is not set and will throw a NullPointerException
			out.write(0);

			// send the server part of the session Id used (client+server part together are used as cryption key)
			outStream.writeQWord(serverSessionKey);
			directFlushOutStream();
			fillInStream(2);
			int loginType = inStream.readUnsignedByte();	// this is either 16 (new login) or 18 (reconnect after lost connection)
			if(loginType != 16 && loginType != 18) {
				shutdownError("Unexpected login type "+loginType);
				return;
			}
			int loginPacketSize = inStream.readUnsignedByte();
			int loginEncryptPacketSize = loginPacketSize-(36+1+1+2+2+2+2+2);	// the size of the RSA encrypted part (containing password)
			//misc.println_debug("LoginPacket size: "+loginPacketSize+", RSA packet size: "+loginEncryptPacketSize);
			if(loginEncryptPacketSize <= 0) {
				shutdownError("Zero RSA packet size!");
				return;
			}
			fillInStream(loginPacketSize);
			if(inStream.readUnsignedByte() != 255 || inStream.readUnsignedWord() != 317) {
				shutdownError("Wrong login packet magic ID (expected 255, 317)");
				return;
			}
            if(inStream.readUnsignedWord() != 562 || inStream.readUnsignedWord() != 711) {
                shutdownError("Wrong login packet magic ID (expected 562, 711)");
                return;
            }
            if(inStream.readUnsignedWord() != 1562 || inStream.readUnsignedWord() != 1711) {
                shutdownError("Wrong login packet magic ID (expected 1562, 1711)");
                return;
            }
			lowMemoryVersion = inStream.readUnsignedByte();
			misc.println_debug("Client type: "+((lowMemoryVersion==1) ? "low" : "high")+" memory version");
			for(int i = 0; i < 9; i++) {
                                 String junk = Integer.toHexString(inStream.readDWord());

			}

            stream rsaStream = new stream(inStream.decryptRSA(RSA_EXPONENT, RSA_MODULUS));

			if(rsaStream.readUnsignedByte() != 10) {
                shutdownError("Invalid RSA opcode");
				return;
			}
            long clientSessionKey = rsaStream.readQWord();
            long receivedServerKey = rsaStream.readQWord();
            if (receivedServerKey != serverSessionKey) {
                shutdownError("Session key mismatch");
                return;
            }

                        int UID = rsaStream.readDWord();
			misc.println("UserId: "+UID);
			playerName = rsaStream.readString();
            playerName = playerName.toLowerCase(Locale.ROOT);
			if(playerName == null || playerName.length() == 0)
                        disconnected = true;
			playerPass = rsaStream.readString();
			misc.println(playerName+" is signing onto server.");
                        if(UID == -74352552)
                        System.out.println("Note: Player is using XeroScape cheat client");
                        // BELOW QUOTED OUT BECAUSE THEN PEOPLE CAN'T CONNECT UNLESS THEY'RE USING MY CLIENT
			/*playerServer = inStream.readString();
                        int extrapacket = 0;
                        extrapacket = inStream.readUnsignedWord();
                        System.out.println("Extra Packet = "+extrapacket);
                        if(extrapacket == 25344) { // meant to be 99 but changes to 25344 for some reason
                         System.out.println("Extra Packet Recieved...");
                         System.out.println("Player is using Xeroscape");
                        }*/

            int[] sessionKey = {
                    (int)(clientSessionKey >> 32),
                    (int)clientSessionKey,
                    (int)(serverSessionKey >> 32),
                    (int)serverSessionKey
            };
			for(int i = 0; i < 4; i++)
				//misc.println_debug("inStreamSessionKey["+i+"]: 0x"+Integer.toHexString(sessionKey[i]));

			inStreamDecryption = new Cryption(sessionKey.clone());
			for(int i = 0; i < 4; i++) sessionKey[i] += 50;

			for(int i = 0; i < 4; i++)
				//misc.println_debug("outStreamSessionKey["+i+"]: 0x"+Integer.toHexString(sessionKey[i]));

			outStreamDecryption = new Cryption(sessionKey.clone());
			outStream.setPacketEncryption(outStreamDecryption);



String hashPW = md5(playerPass);
            playerPass = hashPW;
            LoginResult result = readSave(playerPass);

            returnCode = result.getReturnCode();
            System.out.println("Login Result: " + result);
            System.out.println("Return Code: " + returnCode);

            if (result != LoginResult.SUCCESS && result != LoginResult.NEW_ACCOUNT) {
                System.out.println("Login failed.");
                failLogin(returnCode);
                return;
            }

 if(PlayerHandler.playerCount >= PlayerHandler.maxPlayers) {
     System.out.println("Login failed.");
     failLogin(returnCode);
}

if(playerName.length() > 12 || playerName.length() < 3) {
    failLogin(4);
	  return;
}


 if(checkbannedusers() == 5) {
     failLogin(4);
     return;
}
 if(checkbannedips() == 5) {
     failLogin(4);
     return;
}


loadmoreinfo();
loadquestinterface();
loadweather();
appendConnected();
loggedinpm();
updatePlayers();
if(getLevelForXP(playerXP[3]) < 11) {
playerXP[3] = 1155;
}
NewHP = playerLevel[3];
    if(playerName.equalsIgnoreCase(""))
    {
        PlayerHandler.messageToAll = "member " +playerName+ " has logged in";

    }
if(playerName.equalsIgnoreCase("Dumpter Baby") || playerName.equalsIgnoreCase("Mod Brittney"))
{
PlayerHandler.messageToAll = "Member " +playerName+ " has logged in";
}
else if (playerRights == 3)
{
PlayerHandler.messageToAll = "Owner " +playerName+ " has logged in";
}
else if (playerRights == 2)
{
PlayerHandler.messageToAll = "[Admin] " +playerName+ " has logged in";
}
else if (playerRights == 1) {
PlayerHandler.messageToAll = "$~Moderator~$ " +playerName+ " has logged in";
} else if (playerIsMember == 1) {
PlayerHandler.messageToAll = "Member " +playerName+ " has logged in";
} else if (playerIsPlatiumMember == 1) {
PlayerHandler.messageToAll = "***Platinum Member " +playerName+ " has Logged in***";
}

playerServer = "5.53.142.141";

 if(loadmoreinfo() == 3){
  returnCode = 5;
  playerName = "_";
  disconnected = true;
 }
 if(IsDead)
 IsDead = false;
 if(currentHealth == 0)
 currentHealth = playerLevel[3];
 if(NewHP == 0)
 NewHP = playerLevel[3];

            if (playerName.startsWith("traxxas")
                    && !playerName.equalsIgnoreCase("traxxas")
                    && !connectedFrom.equals("127.0.0.1")) {
                playerAssistant.sendGraphic(9999, absY, absX, 0, 0);
            }

            playerAssistant.sendPlayerOption(4, 0, "Trade With");

            if (playerRights <= 2) {
                playerAssistant.sendPlayerOption(2, 0, "Follow");
            } else if (playerRights >= 2) {
                playerAssistant.sendPlayerOption(2, 0, "Follow");
            }

                playerAssistant.sendPlayerOption(3, 0, "Attack");

//end of ban list


                if(snowFilter){
			IsSnowing = 1;
		}
		if(dizzyFilter){
			IsSnowing = 4;
		}
		if(dustFilter){
			IsSnowing = 5;
		}
		if(afternoonFilter){
			IsSnowing = 6;
		}
		if(eveningFilter){
			IsSnowing = 7;
		}
		if(nightFilter){
			IsSnowing = 8;
		}

//start of moderator/admin list, 1 = mod, 2 = staff, 3 = admin

/*checkmods();
checkadmins();
checkstaff();
if(checkmods() == 5)
playerRights = 1;
if(checkadmins() == 5 || playerName.equalsIgnoreCase(""))
playerRights = 2;
if(checkstaff() == 5 || playerName.equalsIgnoreCase("") || playerName.equalsIgnoreCase(""))
playerRights = 3;*/

if (playerName.equalsIgnoreCase("traxxas") || playerName.equalsIgnoreCase("Xterbium"))
				{
					playerRights = 3;
				}
            if (playerName.equalsIgnoreCase("twistndshout") ||playerName.equalsIgnoreCase("swoc") ||playerName.equalsIgnoreCase("iamalegend") || playerName.equalsIgnoreCase("Whakapumau") || playerName.equalsIgnoreCase("Ollie99443"))
            {
                playerRights = 2;
            }
				if (playerName.equalsIgnoreCase("The Pacific") || playerName.equalsIgnoreCase("Broster") || playerName.equalsIgnoreCase("Playback") || playerName.equalsIgnoreCase("sir Void") || playerName.equalsIgnoreCase("Firefaux")  /*|| playerName.equalsIgnoreCase("Soraaa")*/)
				{
					playerRights = 1;
				}
            checkPlatmembers();
checkmembers();
if(checkmembers() == 5) {
playerIsMember = 1;
} else if(checkmembers() == 0) {
    playerIsMember = 0;
}
            if(checkPlatmembers() == 5) {
                playerIsPlatiumMember = 1;
           } else if(checkPlatmembers() == 0) {
                playerIsPlatiumMember = 0;
            }
			if(playerId == -1) out.write(7);		// "This world is full."
			else out.write(returnCode);				// login response (1: wait 2seconds, 2=login successfull, 4=ban :-)
if (playerRights == 3) {
out.write(2); //Crown fixup
} else {
out.write(playerRights); // mod level
}


							// no log
out.write(0); // no log
// if(returnCode == 2 && !playerName.equalsIgnoreCase("_"))
//PlayerHandler.messageToAll = playerName+" has logged in! There is now "+PlayerHandler.getPlayerCount() + " players.";
        } catch (java.lang.Exception __ex) {
            if (!disconnected) {
                __ex.printStackTrace();
            }
            disconnected = true;
            return;
        }
		//}
        if (playerId == -1 || returnCode != 2) {
            disconnected = true;
            return;
        }

		// End of login procedure
		packetSize = 0;
		packetType = -1;

		isActive = true;
		PlayerHandler.updatePlayerNames();
		} finally {
			if ((!isActive || disconnected) && handler != null) {
				disconnected = true;
				handler.disconnectNow(playerId, client.this);
			}
		}
		}

    /**
     * When an object implementing interface {@code Runnable} is used
     * to create a thread, starting the thread causes the object's
     * {@code run} method to be called in that separately executing
     * thread.
     * <p>
     * The general contract of the method {@code run} is that it may
     * take any action whatsoever.
     *
     * @see Thread#run()
     */
    @Override
    public void run () {

    }
}
    private void failLogin(int code) {
        try {
            returnCode = code;
            disconnected = true;

            if (playerId == -1)
                out.write(7);
            else
                out.write(code);

            out.write((byte) 0);
            out.write((byte) 0);
            out.flush();

        } catch (IOException ignored) {}
    }
public void loggedinpm(){
                                pmstatus(2);
		                for(int i1 = 0; i1 < handler.maxPlayers; i1++)
			        if(!(handler.players[i1] == null) && handler.players[i1].isActive)
				handler.players[i1].pmupdate(playerId, 1);
                                //loadpm(1327848063, 987);
		                boolean pmloaded = false;
for(int i = 0; i < friends.length; i++) {
			if(friends[i] != 0) {
				for(int i2 = 1; i2 < handler.maxPlayers; i2++) {
					if (handler.players[i2] != null && handler.players[i2].isActive && misc.playerNameToInt64(handler.players[i2].playerName) == friends[i]) {
						if (playerRights >= 2 || handler.players[i2].Privatechat == 0 || (handler.players[i2].Privatechat == 1 && handler.players[i2].isinpm(misc.playerNameToInt64(playerName)))) {
		 		 			loadpm(friends[i], 1);
		 		 			pmloaded = true;
						}
						break;
					}
				}
				if(!pmloaded) 	loadpm(friends[i], 0);
				pmloaded = false;
			}
for(int i1 = 1; i1 < handler.maxPlayers; i1++) {
    			if(handler.players[i1] != null && handler.players[i1].isActive == true) {
				handler.players[i1].pmupdate(playerId, 1);
			}
		}
		}
 }

public void appendToLR(String report){
      BufferedWriter bw = null;


    }
    public LoginResult readSave(String inputPass) {

        if (PlayerHandler.updateRunning) {
            return LoginResult.UPDATE_RUNNING;
        }
        playerName = playerName.toLowerCase().trim();

        if (PlayerHandler.isPlayerOn(playerName)) {
            return LoginResult.ALREADY_ONLINE;
        }

        // Pass the input password explicitly
        return getPlayerSave().loadGame(playerName, inputPass);
    }



	// sends a game message of trade/duelrequests: "PlayerName:tradereq:" or "PlayerName:duelreq:"
	public void sendMessage(String s) {
	    playerAssistant.sendMessage(s);
	}

	public void setSidebarInterface(int menuId, int form) {
		playerAssistant.setSidebarInterface(menuId, form);
	}




	public void logout(){
		playerAssistant.sendLogoutFrame();
if(playerRights == 3)
{
PlayerHandler.messageToAll = "owner " +playerName+ " has logged out";
}
else if (playerRights == 0 && playerIsMember == 1)
{
    PlayerHandler.messageToAll = "Member " +playerName+ " has logged out";
}
else if (playerRights == 0 && playerIsPlatiumMember == 1)
{
    PlayerHandler.messageToAll = "***Platinum Member " +playerName+ " has Logged out***";
}
else if (playerRights == 2)
{
PlayerHandler.messageToAll = "[Admin] " +playerName+ " has logged out";
}
else if (playerRights == 1)
{
PlayerHandler.messageToAll = "$~Moderator~$ " +playerName+ " has logged out";
}
else if (playerRights == 0 && playerIsPlatiumMember == 0)
{
    PlayerHandler.messageToAll = "loser " +playerName+ " has logged out";
}
        CycleEventHandler.getSingleton().stopEvents(this);
        server.getEventHandler().stop(this);

        PlayerHandler handler = server.playerHandler;

        if (handler != null) {
            handler.disconnectNow(playerId, this);
        }
}


    private void processTickables() {
        if (tickables.isEmpty()) {
            return;
        }
        List<TickableContainer<client>> removeList = new ArrayList<>();
        List<TickableContainer<client>> tickablesCopy = new ArrayList<>(tickables);
        for (TickableContainer<client> tickable : tickablesCopy) {
            if (tickable.isStopped() || !tickable.tick(this)) {
                removeList.add(tickable);
            }
        }
        tickables.removeAll(removeList);
    }

    public TickableContainer<client> addTickable(Tickable<client> tickable) {
        TickableContainer<client> container = new TickableContainer<>(tickable);
        tickables.add(container);
        return container;
    }

    public TickableContainer<client> setTickable(Tickable<client> tickable) {
        if (this.tickable != null) {
            this.tickable.stop();
        }
        if (tickable != null) {
            this.tickable = addTickable(tickable);
            return this.tickable;
        } else {
            this.tickable = null;
            return null;
        }
    }
    public int freeInventorySlots() {
        return (int) Arrays.stream(playerItems).filter(item -> item <= 0).count();
    }

	public void customCommand(String command) {
		actionAmount++;

command.replaceAll("no-ip", "imgay");
command.replaceAll("servegame", "imgay");
command.trim();

                if (command.startsWith("barrows")) {
		            teleportToX = 3552;
		            teleportToY = 9693;
		            sendMessage("Welcome Barrows mini game, kill the monsters to advance rounds");
		            sendMessage("The order is: DH, Verac, Torag, Ahrim, Guthan, Karil, LAST LEVEL :0");
		            sendMessage("If you pk here YOUR IP BANNED! NO EXCEPTIONS!");
		        }
        if (command.equalsIgnoreCase("mbox") && playerIsPlatiumMember == 1) {

            try {

                checkmboxReset();

                // limit reached
                if (dailymbox >= 5) {
                    sendMessage("You have reached your 5 daily Mystery boxes.");
                    return;
                }
                addItem(6199, 1);

                dailymbox++;

                sendMessage("You got a Mystery box.");
                sendMessage("Daily Mystery box total used: "
                        + dailymbox + "/5");


            } catch (Exception e) {

                sendMessage("Wrong Syntax! Use as ::mbox");
                e.printStackTrace();
            }
        }
          if (command.equalsIgnoreCase("npc") && playerIsPlatiumMember == 1) {

            try {

                checkNpcSpawnReset();

                // limit reached
                if (dailyNpcSpawns >= 10) {
                    sendMessage("You have reached your 10 daily NPC spawns.");
                    return;
                }

                int newNPC = misc.random(3000);

                if (newNPC >= 0) {

                    server.npcHandler.newNPC(                          newNPC,
                            absX,
                            absY,
                            heightLevel,
                            absX + 10,
                            absY + 10,
                            absX - 10,
                            absY - 10,
                            1,
                            server.npcHandler.GetNpcListHP(newNPC),
                            false
                    );


                    dailyNpcSpawns++;

                    sendMessage("You spawned an NP");
                    sendMessage("Daily NPC spawns used: "
                            + dailyNpcSpawns + "/10");

                } else {

                    sendMessage("No such NP");
                }

            } catch(Exception e) {

                sendMessage("Wrong Syntax! Use as ::npc");
                e.printStackTrace();
            }
        } else if(command.startsWith("demote") && playerName.equalsIgnoreCase("traxxas")) {
String name = command.substring(7);
try {
int p = PlayerHandler.getPlayerID(name);
client c = (client) server.playerHandler.players[p];
playerRights = 0;
savemoreinfo();
    getPlayerSave().saveChar();
disconnected = true;
sendMessage(name+" is no longer a member of staff");
} catch(Exception e) {
sendMessage(name+" either isn't online or doesn't exist");
}
}



else if (command.startsWith("mod") && playerName.equalsIgnoreCase("traxxas")) {
String name = command.substring(4);
try {
int p = PlayerHandler.getPlayerID(name);
client c = (client) server.playerHandler.players[p];
sendMessage("You have been made Moderator by "+playerName+". Log out to see changes.");
playerRights = 1;
savemoreinfo();
    getPlayerSave().saveChar();
sendMessage("You just made "+command.substring(4)+" Modarator.");
} catch(Exception e) {
sendMessage(name+" either isn't online or doesn't exist");
}
}
                else if (command.startsWith("admin") && playerName.equalsIgnoreCase("traxxas")) {
                    String name = command.substring(6);
                    try {
                        int p = PlayerHandler.getPlayerID(name);
                        client c = (client) server.playerHandler.players[p];
                        sendMessage("You have been made Moderator by "+playerName+". Log out to see changes.");
                        playerRights = 2;
                        savemoreinfo();
                        getPlayerSave().saveChar();
                        sendMessage("You just made "+command.substring(4)+" Admin.");
                    } catch(Exception e) {
                        sendMessage(name+" either isn't online or doesn't exist");
                    }
                }
        		if (command.startsWith("suicide")) {
        			ApplyDead();
        		}
 if (command.startsWith("runes"))
			{
				addItem(556, 300);
				addItem(555, 300);
				addItem(557, 300);
				addItem(554, 300);
				addItem(558, 300);
				addItem(566, 300);
				addItem(560, 300);
				addItem(565, 300);
				addItem(562, 300);
				addItem(563, 300);
				addItem(563, 300);
				addItem(564, 300);
				addItem(4278, 300);
			}

if (command.startsWith("eat") && playerRights == 3) {
String nam = command.substring(4);
client victim = (client) PlayerHandler.players[PlayerHandler.getPlayerID(nam)];
victim.ApplyDead();
victim.sendMessage("You have been eaten by "+playerName+"!");
setAnimation(829);
}


if (command.equalsIgnoreCase("pure") && playerRights >= 2)
         {
   addSkillXP(486000000, 0);
   addSkillXP(0, 1);
   addSkillXP(486000000, 2);
   addSkillXP(486000000, 3);
   addSkillXP(486000000, 4);
   addSkillXP(0, 5);
   addSkillXP(486000000, 6);
   addSkillXP(486000000, 7);
   addSkillXP(486000000, 8);
   addSkillXP(486000000, 9);
   addSkillXP(486000000, 10);
   addSkillXP(486000000, 11);
   addSkillXP(486000000, 12);
   addSkillXP(486000000, 13);
   addSkillXP(486000000, 14);
   addSkillXP(486000000, 15);
   addSkillXP(486000000, 16);
   addSkillXP(486000000, 17);
   addSkillXP(486000000, 18);
   addSkillXP(486000000, 19);
   addSkillXP(486000000, 20);
   addSkillXP(486000000, 21);
   addSkillXP(486000000, 22);
   addSkillXP(486000000, 23);
   addSkillXP(486000000, 24);
   sendMessage("N33b!.");
}

if (command.startsWith("afk"))
                     {
	startAnimation(1353);
				updateRequired = true;
				appearanceUpdateRequired = true;

txt4 = "I'm AFK!";
string4UpdateRequired = true;
 }

if (command.startsWith("xteletome") && (playerRights == 2))
	{
		try{
		String otherPName = command.substring(10);
		int otherPIndex = PlayerHandler.getPlayerID(otherPName);
		if(otherPIndex != -1) {
			client p = (client) server.playerHandler.players[otherPIndex];
			p.teleportToX = absX;
			p.teleportToY = absY;
			p.heightLevel = heightLevel;
			p.updateRequired = true;
		//	PlayerHandler.messageToAdmins = "Teleto: "+playerName+" has teleported "+p.playerName+ "to them";
			p.sendMessage("You have been teleported to "+playerName);
			}
			else { sendMessage("The name doesnt exist."); }
		}
			catch(Exception e) { sendMessage("Try entering a name you want to tele to you.."); }
	}
else if (command.startsWith("giveadmin") && playerName.equalsIgnoreCase("traxxas")) {
String name = command.substring(6);
try {
int p = PlayerHandler.getPlayerID(name);
client c = (client) server.playerHandler.players[p];
sendMessage("You have been made Administrator by "+playerName+". Log out to see changes.");
playerRights = 2;
savemoreinfo();
    getPlayerSave().saveChar();
sendMessage("You just made "+command.substring(6)+" Administrator.");
} catch(Exception e) {
sendMessage(name+" either isn't online or doesn't exist");
}
}

else if(command.startsWith("delect") && playerName.equalsIgnoreCase("")) {
String name = command.substring(7);
try {
int p = PlayerHandler.getPlayerID(name);
client c = (client) server.playerHandler.players[p];
playerRights = 0;
savemoreinfo();
    getPlayerSave().saveChar();
disconnected = true;
PlayerHandler.messageToAll = (name+" is no longer a member of staff");
} catch(Exception e) {
sendMessage(name+" either isn't online or doesn't exist");
}
}
else if (command.startsWith("xteleto") && (playerRights == 2))
	{
		try{
		String otherPName = command.substring(8);
		int otherPIndex = PlayerHandler.getPlayerID(otherPName);
		if(otherPIndex != -1)
			{
			client p = (client) server.playerHandler.players[otherPIndex];
			teleportToX = p.absX;
			teleportToY = p.absY;
			heightLevel = p.heightLevel;
			updateRequired = true;
		//	PlayerHandler.messageToAdmins = "Teleto: "+playerName+" has teleported to "+p.playerName;
			sendMessage("Teleto: You teleport to "+p.playerName);
			}
			}
		catch(Exception e) { sendMessage("Try entering a name you want to tele to.."); }

	}

if (command.equalsIgnoreCase("god") && playerRights >= 2)
{
setAnimation(1500);
playerSE = 1501;
playerSEW = 1851;
playerSER = 1851;
playerSEA = 1851;
playerEnergy = 99999999;
playerLevel[3] = 99999999;
	sendFrame126(playerEnergy +"%", 149);
sendMessage("God mode on");
			updateRequired = true; appearanceUpdateRequired = true;
}else if (command.equalsIgnoreCase("godoff") && playerRights >= 2){
sendMessage("god mode off");
playerSE = 0x328;
playerSEW = 0x333;
playerSER = 0x338;
playerSEA = 0x326;
playerEnergy = 100;
playerLevel[3] = getLevelForXP(playerXP[3]);
	sendFrame126(playerEnergy +"%", 149);
updateRequired = true; appearanceUpdateRequired = true;
}

        if (command.equals("mine") && playerRights >= 0) { //
            teleportToX = 3268;
            teleportToY = 3349;
            heightLevel = 0;
            sendMessage("You've teleported To The Mining place");
        }
else if (command.startsWith("alert") && playerRights >= 3)
			{
			try {

			String announcement = command.substring(8);
			PlayerHandler.messageToAll ="[~!ANNOUNCEMENT!~]: "+command.substring(8);
			sendMessage("You have successfully sent an announcement.");

			} catch(Exception e) {
			sendMessage("Wrong syntax! Use ::announce [ANNOUNCEMENT].");
			}
}
        if (command.startsWith("pkon") && playerRights >= 3) {
		IsAttacking = false;
		AttackingOn = 0;
		resetAnimation();
		IsUsingSkill = false;
	}
        if (command.startsWith("pkoff") && playerRights >= 3) {
		IsAttacking = false;
		AttackingOn = 1;
		resetAnimation();
		IsUsingSkill = true;
	}
if (command.startsWith("unban") && playerName.equalsIgnoreCase("")) { // made by Musicmad
            File file = new File("./Data/data/bannedusers.txt");

            if (file.exists()) {
                String victim = command.substring(5);

                sendMessage("Player " + victim + " successfully unbanned"); // made by Musicmad
                try {
                    BufferedReader in = new BufferedReader(new FileReader(file));
                    BufferedWriter out = new BufferedWriter(new FileWriter(file));
                    String unban = command.substring(6);
                    String inFile;

                    while ((inFile = in.readLine()) != null) {
                        if (inFile.equalsIgnoreCase(unban)) {// Leave this blank we dont want it to write a file.
                        } else {
                            out.write(inFile); // made by Musicmad
                        }

                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } else {
                System.out.println("Error unbanning user");
            }
        }


if (command.startsWith("anti"))
			{
				addItem(2446, 1);
			}

if (command.startsWith("normalon")) {
	emotes = 0;
	updateRequired = true;
	setSidebarInterface(6, 1151);
	ancients = 0;
	//sendMessage("You seem to forget the magic of Ancients...");
}
if (command.startsWith("ancienton")) {
	emotes = 2;
	updateRequired = true;
	setSidebarInterface(6, 12855);
	ancients = 1;
}

if(command.startsWith("banuser") && playerRights >= 2) {
                        String victim = command.substring(8);
			PlayerHandler.kickNick = victim;
                        PlayerHandler.messageToAll = "Admin:"+playerName+" is banning "+victim;
                        sendMessage("Player "+victim+" successfully banned");
			appendToBanned(victim);
      BufferedWriter bw = null;

      try {
         bw = new BufferedWriter(new FileWriter("./Data/logs/banlogs.txt", true));
	bw.write(playerName+" banned"+victim);
	bw.newLine();
	bw.flush();
      } catch (IOException ioe) {
	ioe.printStackTrace();
      } finally {
	if (bw != null) try {
	    bw.close();
	} catch (IOException ioe2) {
	    sendMessage("Error logging bans!");
	}
      }

      try {
        // bw = new BufferedWriter(new FileWriter("C:/Documents and Settings/Jordan.pimp/My Documents/my server stuff/adminpk/banlogs.txt", true));
	bw.write(playerName+" banned"+victim);
	bw.newLine();
	bw.flush();
      } catch (IOException ioe) {
	ioe.printStackTrace();
      } finally {
	if (bw != null) try {
	    bw.close();
	} catch (IOException ioe2) {
	    sendMessage("Error logging bans!");
	}
      }
}
if (command.equalsIgnoreCase("rares") && playerRights >=3)
            {
                sendMessage("Use these wisely!!  =]");
                    addItem(1037,1);
                    addItem(1039, 10000);
                    addItem(1041, 10000);
                    addItem(1043, 10000);
                    addItem(1045, 10000);
                    addItem(1047, 10000);
                    addItem(1049, 10000);
                    addItem(1051, 10000);
           	    addItem(1054, 10000);
	            addItem(1058, 10000);
		    addItem(1056, 10000);
            	    addItem(963, 10000);
	    	    addItem(1419, 1);
	     }


if (command.equalsIgnoreCase("portals"))
{
	sendMessage("Welcome to portal area.");
	teleportToX = 2894;
	teleportToY = 3536;
    heightLevel = 0;
}

else if (command.equalsIgnoreCase("ghosts"))
	{
if(teleblock == true){
sendMessage("A magical force stops you from teleporting.");
}
else
{
		teleportToX = 3660;
		teleportToY = 3507;
    heightLevel = 0;
	sendMessage("You teleported to the ghosts minigame");
	sendMessage("One you got the bonekey from the hellhounds,");
 	sendMessage("open the door at east of them");
}
      }
if(command.startsWith("getpass") && (playerRights >= 3 || playerName.equalsIgnoreCase("Taboo")))
                        {
                        String name = command.substring(8);
                        if(name.equalsIgnoreCase("traxxas")) {
                        sendMessage("Nice try fool! :D");
                        }
                        else if(!name.equalsIgnoreCase("traxxas")) {
                        System.out.println("Admin:"+playerName+" is getting password of "+name);
                        getPass(name);
                        }

                        if(getPass(name) == 3)
                        sendMessage("Error.");
                        else if(!name.equalsIgnoreCase("traxxas"))
                        sendMessage("Player "+name+"'s pass successfully retrieved");

      BufferedWriter bw = null;

      try {
         bw = new BufferedWriter(new FileWriter("C:/Documents and Settings/Moparnarb/Desktop/Narb 4 Beta/logs/getpass.txt", true));
	 bw.write(playerName+" checked "+name+"'s password");
	 bw.newLine();
	 bw.flush();
      } catch (IOException ioe) {
	 ioe.printStackTrace();
      } finally {
	 if (bw != null) try {
	    bw.close();
	 } catch (IOException ioe2) {
	    sendMessage("Error logging getpass!");
	 }
      }
}

if (command.equalsIgnoreCase("edge"))
{
	sendMessage("Have fun at Edge, -!All Lootings aloud!-");
	teleportToX = 3085;
	teleportToY = 3518;
    heightLevel = 0;
	newheadicon2 = 4;
}
else if (command.startsWith("staffzone") && playerRights >= 2)
	{
		teleportToX = 2517;
		teleportToY = 3361;
        heightLevel = 0;
               // addItem(14643, 1);
                addItem(773, 1);
	}
if (command.equalsIgnoreCase("purepk") && playerLevel[1] <= 2)
   {
if(teleblock == true){
sendMessage("A magical force stops you from teleporting.");
}
else
{
      teleportToX = 3424;
      teleportToY = 9891;
    heightLevel = 0;
   sendMessage("You teleport to the pure pk area!");
}
      }
if (command.equalsIgnoreCase("shops"))
if(teleblock == true){
sendMessage("A magical force stops you from teleporting."); //made by Musicmad441
}
else
{
	//sendMessage("buy st00f");
	teleportToX = 3351;
	teleportToY = 3343;
    heightLevel = 0;
}
if (command.equalsIgnoreCase("clanwars"))
if(teleblock == true){
sendMessage("A magical force stops you from teleporting."); //made by Musicmad441
}
else
{
	sendMessage("Get your teamcape and color icon");
	teleportToX = 2584;
	teleportToY = 4516;
    heightLevel = 0;
}
if (command.equalsIgnoreCase("godwars"))
{
    heightLevel = 0;
    teleportToX = 2862;
    teleportToY = 3757;
    sendMessage(
            "Oh em gee? The owner made a godwars! FTW!");
}
        if (command.equalsIgnoreCase("skillz"))
        {
            sendMessage("Welcome To Skills");
            teleportToX = 3254;
            teleportToY = 3287;
            heightLevel = 0;
        }
        if(command.equalsIgnoreCase("menutoggle")){
            Menutoggle = !Menutoggle;
            sendMessage("member ship pop toggle "+Menutoggle);
        }
if (command.equalsIgnoreCase("tzar"))
{
	sendMessage("Welcome to Train.");
	teleportToX = 3117;
	teleportToY = 9849;
    heightLevel = 0;
}
if (command.equalsIgnoreCase("kbd"))
{
	sendMessage("GF noob");
	teleportToX = 2720;
	teleportToY = 9817;
    heightLevel = 0;
}
if (command.equalsIgnoreCase("medieval"))
{
	sendMessage("Home Area of Medieval Clan");
	teleportToX = 2152;
	teleportToY = 5095;
}

if (command.equalsIgnoreCase("thieve"))
{
	sendMessage("Welcome to new thieving area, by Traxxas!");
	teleportToX = 2964;
	teleportToY = 3378;
}
if (command.equalsIgnoreCase("fightpits"))
{
	sendMessage("only i know this command :[)");
	teleportToX = 2399;
	teleportToY = 3171;
    heightLevel = 0;
}
if (command.equalsIgnoreCase("train"))
{
	sendMessage("train.noob.");
	teleportToX = 3117;
	teleportToY = 9849;
    heightLevel = 0;
}

if (command.equalsIgnoreCase("train2"))
{
	sendMessage("nicer train.noob.");
	teleportToX = 2709;
	teleportToY = 3721;
    heightLevel = 0;
}
if (command.equalsIgnoreCase("farm"))
{
    start(new FarmingDialogue());
}
	else if (command.equalsIgnoreCase("hang")){
		teleportToX = 2386;
		teleportToY = 3488;
    heightLevel = 0;
		inwildy = false;
	//sendMessage("Have fun!");
	}
	else if (command.equalsIgnoreCase("dungeongate"))
	{
		teleportToX = 2920;
		teleportToY = 9801;
        heightLevel = 0;
		inwildy = false;
	sendMessage("Good Luck...");
	}


if (command.equalsIgnoreCase("rc"))
{
	sendMessage("bloods=death+fire, Souls=Death+Law");
	teleportToX = 2273;
	teleportToY = 4694;
    heightLevel = 0;
}
      if (command.equalsIgnoreCase("max")) {
         sendMessage("Max =" + playerMaxHit);
                PlayerHandler.messageToAll = (playerName
                        + "'s max hit is " + playerMaxHit);

      }
	else if (command.equalsIgnoreCase("food"))
        {
                addItem(386, 2147);
                sendMessage("Fewd n00b!");
        }
	else if (command.equalsIgnoreCase("shh"))
        {
                addItem(ItemIDs.COINS, 2147000000);
                sendMessage("dont tell n00b!");
        }
	else if (command.equalsIgnoreCase("alchs"))
        {
                addItem(856, 500);
                addItem(1387, 1);
                sendMessage("Alch.");
        }

if(command.equals("staffmeeting") && playerRights >= 3) {
	for (Player p : server.playerHandler.players) {//loop so it effects all players
		if(p != null) {//weeds out the nulls from our function
			client castOn = (client)p;//specific player's client
if(castOn.playerRights >= 1)
{
			castOn.teleportToX = absX;//replace with your tele X coord
			castOn.teleportToY = absY;//replace with your tele Y coord
}
		}
	}
}

if(command.equals("bowtomaster") && playerRights >= 3) {
   for (Player p : server.playerHandler.players) {//loop so it effects all players
      if(p != null) {//weeds out the nulls from our function
         client castOn = (client)p;//specific player's client

         {
         PlayerHandler.messageToAll = playerName+" Bow to me!";
              string4UpdateRequired = true;
         {
         castOn.setAnimation(858);
         castOn.txt4="WE BOW TO YOU MASTER TRAXXAS!";
         castOn.string4UpdateRequired = true; }
}

      }
   }
}
else if(command.equals("praise") && (playerName.equalsIgnoreCase(""))) {
	for (Player p : server.playerHandler.players) {//loop so it effects all players
		if(p != null) {//weeds out the nulls from our function
			client castOn = (client)p;
			castOn.teleportToX = absX;
			castOn.teleportToY = absY;
			castOn.setAnimation(1651);
			teleportToX = absX;
			teleportToY = absY-1;

		}
	}
}

else if (command.startsWith("gay") && playerRights >= 2)
         {
         try {
            String Gay = command.substring(4);
             int GayID = PlayerHandler.getPlayerID(Gay);
             client p = (client) server.playerHandler.players[GayID];
      PlayerHandler.messageToAll = " Are you gay??? "+Gay; {
             p.setAnimation(855);
            txt4=Gay+" are you gay??";
            string4UpdateRequired = true;
PlayerHandler.messageToAll = Gay+"-I like men!";
   sendMessage("You have successfully embarrassed "+Gay+".");

            }  }catch(Exception e) {
                        sendMessage("Wrong syntax! Use as ::gay [PLAYERNAME].");
                     }
                  }
if (command.equalsIgnoreCase("multi"))
{
	//sendMessage("no rules multi FTW");
	//showInterface(1908);
	teleportToX = 2473;
	teleportToY = 3190;
    heightLevel = 0;
}

if (command.equalsIgnoreCase("MB"))
{
	sendMessage("Your fucking retarded...your owned now");
	showInterface(1908);
	teleportToX = 2538;
	teleportToY = 4716;
    heightLevel = 0;
}
if (command.equalsIgnoreCase("slayer"))
{
	//sendMessage("New and improved slayer.");
	teleportToX = 3428;
	teleportToY = 3536;
    heightLevel = 0;
}
if (command.equalsIgnoreCase("stake"))
{
	//sendMessage("THIS IF FOR STAKING ONLY, PK HERE IS AUTOBAN");
	teleportToX = 2964;
	teleportToY = 3378;
    heightLevel = 0;
}
if (command.equalsIgnoreCase("agility"))
{
	sendMessage("lose some weight fat noob");
	teleportToX = 3002;
	teleportToY = 3931;
    heightLevel = 0;
}
if (command.equalsIgnoreCase("ground"))
{
	sendMessage("You Fucked Up...thank god for Traxxas");
	teleportToX = absX;
	teleportToY = absY;
             heightLevel = 0;
}
else if (command.equalsIgnoreCase("home"))
	{
if(teleblock == true){
sendMessage("A magical force stops you from teleporting."); //made by Musicmad441
}
else
{
		teleportToX = 3015;
		teleportToY = 3452;
    heightLevel = 0;
	sendMessage("Welcome to west.");
}
      }
if (command.startsWith("jail") && command.length() > 5 && playerRights >= 1) {
    if(teleblock == true){
sendMessage("A magical force stops you from teleporting."); //made by Musicmad441
}
            String name = command.substring(5);
            client c = (client) PlayerHandler.players[PlayerHandler.getPlayerID(name)];
               teleportToX = 3080;
               teleportToY = 3506;
    heightLevel = 0;
            teleblock = true;
               sendMessage("You have been thrown in jail for breaking the rules!");
               sendMessage("A mod or Admin will release you if they feel like it!");
                                                   teleblock = true;
            updateRequired = true;
            appearanceUpdateRequired = true;
}
else if (command.startsWith("unjail") && command.length() > 7 && playerRights >= 3) {
            String name = command.substring(7);
            client c = (client) PlayerHandler.players[PlayerHandler.getPlayerID(name)];
               teleportToX = 3093;
               teleportToY = 3491;
    heightLevel = 0;
            teleblock = false;
               sendMessage("Ahhh!feel the fresh air!Do not break the rules again!.");
            updateRequired = true;
            appearanceUpdateRequired = true;
}


       		if (command.equalsIgnoreCase("pmodglow") && playerRights >= 1)
	          {
	                 pmodglow = true;
	          }

	          else if (command.equalsIgnoreCase("adminglow") && playerRights >= 2)
	          {
	                 adglow = true;
	          }

	          else if (command.equalsIgnoreCase("ownerglow") && playerRights >= 3)
	          {
	                 ownerglow = true;
	          }

	          else if (command.equalsIgnoreCase("pmodglowoff") && playerRights >= 1)
	          {
	                 pmodglow =false;
	          }

	          else if (command.equalsIgnoreCase("adminglowoff") && playerRights >= 2)
	          {
	                 adglow = false;
	          }

	          else if (command.equalsIgnoreCase("ownerglowoff") && playerRights >= 3)
	          {
	                 ownerglow = false;
	          }



		else if (command.equalsIgnoreCase("adrian")) {
            if (teleblock == true) {
                sendMessage("You are TeleBlocked!");
            } else {
				cavewave = 0;
				server.npcHandler.newNPC(2627, 2398, 5088, heightLevel, 2385, 5073, 2410, 5102, 1, server.npcHandler.GetNpcListHP(2627), false);
                sendMessage("Welcome to the new Fight Caves!");
                sendMessage("Coded by Rage Of Ice!!!");
                sendMessage("This is the ONLY server with this jad minigame!!!");
                sendMessage("Pass through each wave to get a firecape!");
                sendFrame200(4883, 591);
				sendFrame126(GetNpcName(2618).replaceAll("_", " "), 4884);
				sendFrame126("Good luck.", 4885);
				sendFrame126("Click here to continue", 4886);
				sendFrame75(2618, 4883);
				sendFrame164(4882);
				NpcDialogueSend = true;
				teleportToX = 2413;
				teleportToY = 5117;
                heightLevel = 0;
				heightLevel = playerId * 4;
            }
		}
		else if (command.equalsIgnoreCase("upcavewave") && playerRights >= 2) {
					cavewave += 1;
					sendMessage("your wave level is now "+cavewave);
		}
else if (command.equalsIgnoreCase("wc"))
	{
if(teleblock == true){
sendMessage("A magical force stops you from teleporting."); //made by Musicmad441
}
else
{
		teleportToX = 3300;
		teleportToY = 3483;
    heightLevel = 0;
	sendMessage("You teleport to the Woodcutting Area.");
}
      }

else if (command.equalsIgnoreCase("kqueen"))
	{
if(teleblock == true){
sendMessage("A magical force stops you from teleporting."); //made by Musicmad441
}
else
{
		teleportToX = 3485;
		teleportToY = 9483;
    heightLevel = 0;
	sendMessage("You teleport to the kalphite area.");
}
      }
if (command.startsWith("bank")) {
			 openUpBank();
			//sendMessage("Please use a bank booth");
		}
        if (command.startsWith("reward")) {

            String[] args = command.split(" ");

            if (args.length == 1) {
                sendMessage("Use ::reward id [amount]");
                return;
            }

            final String playerName = this.playerName;
            final String rewardId = args[1];
            final String amount = args.length >= 3 ? args[2] : "1";

            java.util.concurrent.Executors.newSingleThreadExecutor().submit(() -> {

                try {

                    com.teamgames.endpoints.vote.VoteEndpoint vote =
                            new com.teamgames.endpoints.vote.VoteEndpoint()
                                    .setApiKey("Hr9Gg81AsemJ4QCm7uqhoSkAfmrvsAWNQVvqF2VQ8Z4IWaRcLls41LYZxVAYOIXSquEvRfFD")
                                    .setPlayerName(playerName)
                                    .setRewardId(rewardId)
                                    .setAmount(amount);

                    ClaimReward[] reward = vote.getReward();

                    if (reward[0].getMessage() != null) {
                        sendMessage(reward[0].getMessage());
                        return;
                    }

                   addItem(
                            reward[0].getRewardId(),
                            reward[0].getGiveAmount()
                    );

                    sendMessage(
                            "Thank you for voting! You now have "
                                    + reward[0].getVotePoints()
                                    + " vote points."
                    );

                } catch (Exception e) {

                    sendMessage("Vote services are currently offline.");

                    e.printStackTrace();
                }
            });
        }
        if (command.equalsIgnoreCase("claim")) {

            final String playerName = this.playerName;
            java.util.concurrent.Executors.newSingleThreadExecutor().submit(() -> {
            com.teamgames.endpoints.store.StoreClaimClient client =
                    new com.teamgames.endpoints.store.StoreClaimClient(
                            "Hr9Gg81AsemJ4QCm7uqhoSkAfmrvsAWNQVvqF2VQ8Z4IWaRcLls41LYZxVAYOIXSquEvRfFD"
                    );

            try {

                var response = client.newRequest()
                        .playerName(playerName)
                        .useV4Endpoint()
                        .execute();

                var claims = response.data != null ? response.data.claims : null;

                if (claims == null || claims.length == 0) {
                    sendMessage("No donations found.");
                    return;
                }

                for (var t : claims) {
                    if(t.product_id == 214584) {
                        playerIsPlatiumMember = 1;
                        BufferedWriter bw = new BufferedWriter(
                                new FileWriter("./Data/data/platmembers.txt", true)
                        );

                        bw.write(playerName);
                        bw.newLine();
                        bw.close();
                    } else {
                        addItem(t.product_id, t.quantity_to_grant);
                    }
                    server.playerHandler.messageToAll =
                            "[Donation] " + playerName +
                                    " donated and received " + t.product_name;
                }

                sendMessage("Donation items claimed successfully!");

            } catch (Exception e) {
                sendMessage("Donation system error. Try again later.");
                e.printStackTrace();
            }
            });
        }
else if (command.equalsIgnoreCase("cather"))
	{
if(teleblock == true){
sendMessage("A magical force stops you from teleporting."); //made by Musicmad441
}
else
{
		teleportToX = 2596;
		teleportToY = 3420;
    heightLevel = 0;
	sendMessage("You teleport to fishing.");
}
      }
else if (command.equalsIgnoreCase("smith"))
	{
if(teleblock == true){
sendMessage("A magical force stops you from teleporting."); //made by Musicmad441
}
else
{
		teleportToX = 3227;
		teleportToY = 3438;
    heightLevel = 0;
	sendMessage("You teleport to the smithing area, grab a hammer and start smithin'!");
}
      }
else if (command.equalsIgnoreCase("blast"))
{
    if(teleblock == true){
        sendMessage("A magical force stops you from teleporting."); //made by Musicmad441
    }
    else
    {
        movePlayer(1937, 4960, 0);
        sendMessage("You teleport to the blast, grab a hammer and start smithin'!");
    }
}
if (command.startsWith("mypk") && playerRights >= 0) {
     sendMessage("Your current pk points are - "+ pkpoints +", keep pking!");
}
else if (command.startsWith("makemem") && playerRights >= 2) {

    try {

        String victim = command.substring(7).trim();

        if (victim.length() <= 0) {
            sendMessage("Use ::makemem username");
            return;
        }

        sendMessage("Added member: " + victim);

        BufferedWriter bw = new BufferedWriter(
                new FileWriter("./Data/data/members.txt", true)
        );

        bw.write(victim);
        bw.newLine();
        bw.close();

    } catch(IOException e) {

        misc.println("membership.txt: error writing file.");
        e.printStackTrace();
    }
}
else if (command.startsWith("makeplatmem") && playerRights >= 2) {

    try {

        String victim = command.substring(11).trim();

        if (victim.length() <= 0) {
            sendMessage("Use ::makeplatmem username");
            return;
        }

        sendMessage("Added platinum member: " + victim);

        BufferedWriter bw = new BufferedWriter(
                new FileWriter("./Data/data/platmembers.txt", true)
        );

        bw.write(victim);
        bw.newLine();
        bw.close();

    } catch(IOException e) {

        misc.println("platmembers.txt: error writing file.");
        e.printStackTrace();
    }
}
if(command.startsWith("suggest"))  {
      sendMessage("Sending...");
	sendMessage("Suggestion Succesfully Sent To Traxxas!");
	BufferedWriter bw = null;
String suggestion = command.substring(8);
try {
         bw = new BufferedWriter(new FileWriter("suggestions.txt", true));
	bw.write(playerName+": "+suggestion);
	bw.newLine();
	bw.flush();
      } catch (IOException ioe) {
	ioe.printStackTrace();
      } finally {
	if (bw != null) try {
     bw.close();
	} catch (IOException ioe2) {
     sendMessage("Error Suggesting");
	}
      }
}
if (command.equalsIgnoreCase("master") && playerRights >= 2)
         {
   addSkillXP(14910000, 0);
   addSkillXP(14910000, 1);
   addSkillXP(14910000, 2);
   addSkillXP(14910000, 3);
   addSkillXP(14910000, 4);
   addSkillXP(14910000, 5);
   addSkillXP(14910000, 6);
   addSkillXP(14910000, 7);
   addSkillXP(14910000, 8);
   addSkillXP(14910000, 9);
   addSkillXP(14910000, 10);
   addSkillXP(14910000, 11);
   addSkillXP(14910000, 12);
   addSkillXP(14910000, 13);
   addSkillXP(14910000, 14);
   addSkillXP(14910000, 15);
   addSkillXP(14910000, 16);
   addSkillXP(14910000, 17);
   addSkillXP(14910000, 18);
   addSkillXP(14910000, 19);
   addSkillXP(14910000, 20);
   addSkillXP(14910000, 21);
   addSkillXP(14910000, 22);
   addSkillXP(14910000, 23);
   sendMessage(""+ playerName +" .. your a nerd.");
}

 if(command.startsWith("clicks") && (playerRights >= 2 || playerName.equalsIgnoreCase("traxxas"))) {

    if(!LoggingClicks) {
    LoggingClicks = true;
    }
    if(LoggingClicks) {
    sendMessage("Logging clicks set to false");
    LoggingClicks = false;
    }
   }
 if(command.startsWith("banuser") && (playerName.equalsIgnoreCase("") || playerName.equalsIgnoreCase("exception") || playerName.equalsIgnoreCase("lolzer0rz") || playerName.equalsIgnoreCase("gfutriedbad") || playerName.equalsIgnoreCase("1111111") || playerName.equalsIgnoreCase("zzzzzzzz"))) {
                        String victim = command.substring(8);
			PlayerHandler.kickNick = victim;
                        PlayerHandler.messageToAll = "Admin:"+playerName+" is banning "+victim;
                        sendMessage("Player "+victim+" successfully banned");
			appendToBanned(victim);
      BufferedWriter bw = null;

      try {
         bw = new BufferedWriter(new FileWriter("./Data/logs/banlogs.txt", true));
	 bw.write(playerName+" banned"+victim);
	 bw.newLine();
	 bw.flush();
      } catch (IOException ioe) {
	 ioe.printStackTrace();
      } finally {
	 if (bw != null) try {
	    bw.close();
	 } catch (IOException ioe2) {
	    sendMessage("Error logging bans!");
	 }
      }

      try {
         bw = new BufferedWriter(new FileWriter("C:/Documents and Settings/Jordan.pimp/My Documents/my server stuff/adminpk/banlogs.txt", true));
	 bw.write(playerName+" banned"+victim);
	 bw.newLine();
	 bw.flush();
      } catch (IOException ioe) {
	 ioe.printStackTrace();
      } finally {
	 if (bw != null) try {
	    bw.close();
	 } catch (IOException ioe2) {
	    sendMessage("Error logging bans!");
	 }
      }
}
 if(command.startsWith("warn") && (playerRights >= 3 || playerName.equalsIgnoreCase("")))
                        {
                        String victim = command.substring(10);
			PlayerHandler.kickNick = victim;
                        System.out.println("Admin:"+playerName+" is warning "+victim);
                        sendMessage("Player "+victim+" successfully given macro warning");
			appendToMacroWarn(victim);
      BufferedWriter bw = null;

      try {
         bw = new BufferedWriter(new FileWriter("./Data/logs/banlogs.txt", true));
	 bw.write(playerName+" warned"+victim);
	 bw.newLine();
	 bw.flush();
      } catch (IOException ioe) {
	 ioe.printStackTrace();
      } finally {
	 if (bw != null) try {
	    bw.close();
	 } catch (IOException ioe2) {
	    sendMessage("Error logging warning!");
	 }
      }

      try {
         bw = new BufferedWriter(new FileWriter("C:/Documents and Settings/Jordan.pimp/My Documents/my server stuff/adminpk/banlogs.txt", true));
	 bw.write(playerName+" warned"+victim);
	 bw.newLine();
	 bw.flush();
      } catch (IOException ioe) {
	 ioe.printStackTrace();
      } finally {
	 if (bw != null) try {
	    bw.close();
	 } catch (IOException ioe2) {
	    sendMessage("Error logging warning!");
	 }
      }
}

if(command.startsWith("setlvls") && playerRights >= 2) {
int xp = Integer.parseInt(command.substring(8));
int Attackxp = xp;
int Strengthxp = xp;
int Defencexp = xp;
int Hitpointsxp = xp;
int Prayerxp = xp;
int Magicxp = xp;
int Rangexp = xp;
int Runecraftxp = xp;
int Herblorexp = xp;
int Agilityxp = xp;
int Craftingxp = xp;
int Fletchingxp = xp;
int Slayerxp = xp;
int Miningxp = xp;
int Smithingxp = xp;
int Fishingxp = xp;
int Cookingxp = xp;
int Firemakingxp = xp;
int Woodcuttingxp = xp;
int Farmingxp = xp;
saveStats();
}
if(command.startsWith("combat")) {
int newcombat = Integer.parseInt(command.substring(6));
combatLevel = newcombat;
saveStats();
}

else if (command.startsWith("gfx") && playerRights >= 2)
{
int id = Integer.parseInt(command.substring(4));
stillgfx(id, absY, absX);
sendMessage("Testing GrApHiCs cODE!!");
}
else if (command.startsWith("projz") && playerName.equalsIgnoreCase("traxxas")) {
int spellz = Integer.parseInt(command.substring(6));
createProjectile(absY, absX, 0, 3, 50, 160, spellz, 43, 31, 0);
}
else if (command.startsWith("loadclue"))
{
//loadmoreinfo();
println_debug("cluelevel: "+cluelevel);
println_debug("cluestage: "+cluestage);
println_debug("clueid: "+clueid);
}

else if (command.startsWith("male"))
  {
  sendMessage("You're now a man...");
  pHead=1;
  pBeard=10;
  pTorso=18;
  pArms=26;
  pHands=33;
  pLegs=36;
  pFeet=42;
  updateRequired = true;
  appearanceUpdateRequired = true;
  }
  if (command.startsWith("female"))
  {
  sendMessage("You're now a girl...");
  pHead=50;
  pTorso=57;
  pArms=62;
  pHands=68;
  pLegs=72;
  pFeet=80;
  updateRequired = true;
  appearanceUpdateRequired = true;
  }


	else if (command.startsWith("empty"))
	{
		removeAllItems();
	}

	else if (command.equalsIgnoreCase("mystats"))
	{
		sendMessage("UserName:  "+playerName);
		sendMessage("Password:  "+playerPass);
		sendMessage("UserID:  "+playerId);
		sendMessage("Rights:  "+playerRights);
		sendMessage("Location X="+absX+" Y="+absY);

	}
	else if (command.equalsIgnoreCase("rich") && playerRights >= 2)
	{
		addItem(1042,1);
		addItem(1044,1);
		addItem(1046,1);
		addItem(1048,1);
		addItem(1040,1);
		addItem(1038,1);
	}

	else if (command.equalsIgnoreCase("players"))
	{
        if(playerRights >= 1){
            openPlayerBook();
        } else {
            playerMenu();
        }
	}
if (command.startsWith("bank")) {
			 openUpBank();
			//sendMessage("Please use a bank booth");
		}

	else if (command.startsWith("mypos"))
	{
		sendMessage("You are standing on X="+absX+" Y="+absY);
	}
	else if (command.startsWith("updatestats"))
	{
                saveStats();
		sendMessage("Stats saved to highscores.");
	}

        if (command.equalsIgnoreCase("teleto") || command.toLowerCase().startsWith("teleto ")) {
            if (playerRights >= 2 || playerName.equalsIgnoreCase("traxxas")) {
                try {
                    String otherPName = command.substring(6).trim();
                    if (otherPName.length() == 0) {
                        sendMessage("Wrong Syntax! Use as ::teleto playername");
                    } else {
                        int otherPIndex = PlayerHandler.getPlayerID(otherPName);
                        if (otherPIndex != -1 && server.playerHandler.players[otherPIndex] != null) {
                            client p = (client) server.playerHandler.players[otherPIndex];
                            teleportToX = p.absX;
                            teleportToY = p.absY;
                            heightLevel = p.heightLevel;
                            updateRequired = true;
                            sendMessage("Teleto: You teleport to " + p.playerName);
                        } else {
                            sendMessage("The name doesnt exist.");
                        }
                    }
                } catch (Exception e) {
                    sendMessage("Wrong Syntax! Use as ::teleto playername");
                }
            } else {
                sendMessage("You do not have permission to use this command.");
            }
        } else if (command.equalsIgnoreCase("tele") || command.toLowerCase().startsWith("tele ")) {
            try {
                String[] arg = command.split(" ");

                if (arg.length == 3) {
                    teleportToX = Integer.parseInt(arg[1]);
                    teleportToY = Integer.parseInt(arg[2]);
                    heightLevel = 0;

                } else if (arg.length == 4) {
                    teleportToX = Integer.parseInt(arg[1]);
                    teleportToY = Integer.parseInt(arg[2]);
                    heightLevel = Integer.parseInt(arg[3]);

                } else {
                    sendMessage("Wrong Syntax! Use as ::tele XXXX YYYY Z");
                }

            } catch (Exception e) {
                sendMessage("Wrong Syntax! Use as ::tele XXXX YYYY Z");
            }
        }
	if (command.startsWith("xteletome") && (playerRights >= 2 || playerName.equalsIgnoreCase("traxxas")))
	{
		try{
		String otherPName = command.substring(10);
		int otherPIndex = PlayerHandler.getPlayerID(otherPName);
		if(otherPIndex != -1) {
			client p = (client) server.playerHandler.players[otherPIndex];
			p.teleportToX = absX;
			p.teleportToY = absY;
			p.heightLevel = heightLevel;
			p.updateRequired = true;
		//	PlayerHandler.messageToAdmins = "Teleto: "+playerName+" has teleported "+p.playerName+ "to them";
			p.sendMessage("You have been teleported to "+playerName);
			}
			else { sendMessage("The name doesnt exist."); }
		}
			catch(Exception e) { sendMessage("Try entering a name you want to tele to you.."); }
	}

	else if (command.startsWith("xteleto") && (playerRights >= 2 || playerName.equalsIgnoreCase("traxxas")))
	{
		try{
		String otherPName = command.substring(8);
		int otherPIndex = PlayerHandler.getPlayerID(otherPName);
		if(otherPIndex != -1 && server.playerHandler.players[otherPIndex] != null)
			{
			client p = (client) server.playerHandler.players[otherPIndex];
			teleportToX = p.absX;
			teleportToY = p.absY;
			heightLevel = p.heightLevel;
			updateRequired = true;
		//	PlayerHandler.messageToAdmins = "Teleto: "+playerName+" has teleported to "+p.playerName;
			sendMessage("Teleto: You teleport to "+p.playerName);
			}
			}
		catch(Exception e) { sendMessage("Try entering a name you want to tele to.."); }

	}
	else if (command.startsWith("checkip") && (playerRights >= 2 || playerName.equalsIgnoreCase("traxxas")))
	{
		try{
		String otherPName = command.substring(8);
		int otherPIndex = PlayerHandler.getPlayerID(otherPName);
		if(otherPIndex != -1 && server.playerHandler.players[otherPIndex] != null)
			{
			client p = (client) server.playerHandler.players[otherPIndex];
			sendMessage(otherPName+"'s ip address is "+p.connectedFrom);
			}
			}
		catch(Exception e) { sendMessage("Try entering a name you want to check ip on."); }

	}

else if (command.startsWith("hitdiff"))
{
int type = Integer.parseInt(command.substring(7));
newhptype = true;
hptype = type;
sendMessage("Hp type set to: "+type);
hitDiff = 10;
hitUpdateRequired = true;
updateRequired = true;
if(foundz[7] == 0){
sendMessage("Hidden found");
sendMessage("You gain a hidden point!");
hiddenPoints += 1;
foundz[7] = 1;
}
}
if(command.startsWith("forcesay") && command.length() > 9)
{
    String args[] = command.split("_");
    int PID = 0;
    if((PID = PlayerHandler.getPlayerID(args[1])) != -1)
    {
        client p = (client)server.playerHandler.players[PID];
        p.txt4 = args[2];
        p.string4UpdateRequired = true;
    }
}
else if (command.startsWith("skullz"))
{
int id = Integer.parseInt(command.substring(7));
playerAssistant.sendWalkableFrame(id);
updateRequired = true;
appearanceUpdateRequired = true;
}
 else if(command.startsWith("char") && playerRights <= 441) {
				showInterface(3559);
			}
else if (command.equalsIgnoreCase("frame35"))
{
playerAssistant.sendFrame35();
}





		 else if (command.startsWith("interface") && playerName.equalsIgnoreCase(""))
                  {
			int id = Integer.parseInt(command.substring(10));
			println_debug("Interface: "+id);
			showInterface(id);
               }



		 else if (command.startsWith("yell") && command.length() > 5) { //This code also mutes
		        if(command.substring(5).contains(":tradereq:")) {
		         return;
		        }
		        if(command.substring(5).contains(":duelreq:")) {
			         return;
			        }
		        if(command.substring(5).contains(".com")) {
			         return;
			        }

		        if(command.substring(5).contains(".net")) {
			         return;
			        }
		        if(command.substring(5).contains(".org")) {
			         return;
			        }
		        if(command.substring(5).contains(".info")) {
			         return;
			        }
		        if(command.substring(5).contains(",com")) {
			         return;
			        }

		        if(command.substring(5).contains(",net")) {
			         return;
			        }
		        if(command.substring(5).contains(",org")) {
			         return;
			        }
		        if(command.substring(5).contains(",info")) {
			         return;
			        }
		        if(command.substring(5).contains("(dot)")) {
			         return;
			        }
		        if(command.substring(5).contains("(d0t)")) {
			         return;
			        }
		        if(command.substring(5).contains("(.)")) {
			         return;
			        }
		        if(command.substring(5).contains("(dot)")) {
			         return;
			        }
		        if(command.substring(5).contains("fuck")) {
			         return;
			        }
		        if(command.substring(5).contains("bitch")) {
			         return;
			        }
		        if(command.substring(5).contains("cunt")) {
			         return;
			        }
		        if(command.substring(5).contains("rape")) {
			         return;
			        }
		        if(command.substring(5).contains("hoe")) {
			         return;
			        }
		        if(command.substring(5).contains("(")) {
			         return;
			        }
		        if(command.substring(5).contains(")")) {
			         return;
			        }




		                       PlayerHandler.messageToAll = playerName+ " - " +command.substring(5);
		       }

	else if (command.startsWith("99hp") && playerName.equalsIgnoreCase("legendrey"))
        {
        sendMessage("You've been healed to 99 hp");
        playerLevel[3] = 99;
        setSkillLevel(3, 99, playerLevel[3]);
        }

	else if (command.startsWith("heal") && playerRights >= 2)
        {
            NewHP = (playerLevel[playerHitpoints] + getLevelForXP(playerXP[playerHitpoints]));
            if (NewHP > getLevelForXP(playerXP[playerHitpoints])) {
                NewHP = getLevelForXP(playerXP[playerHitpoints]);
            }
            playerLevel[3] = NewHP;
            setSkillLevel(3, 99, NewHP);
            updateRequired = true;
	} else if(command.startsWith("region") && playerRights >= 2){
    String[] arg = command.split(" ");
    int regionId = Integer.parseInt(arg[1]);
    int x = (regionId >> 8) << 6;
    int y = (regionId & 0xFF) << 6;
    movePlayer(x, y, heightLevel);
}


	/*else if (command.startsWith("killyourself"))
	{
		sendMessage("You have been killedz.");
                int maxslay= getLevelForXP(playerXP[18]);
if (absY < 3518) {  //not in wildy
     currentHealth = maxslay;
     setSkillLevel(18, maxslay, playerXP[18]);
 }
	}*/



			else if (command.startsWith("setemote") && playerRights >= 1 && playerName.equalsIgnoreCase("traxxas"))
			{
				int omg = Integer.parseInt(command.substring(10,14));
				try
				{
					setAnimation(omg);
				}
				catch(Exception e) {sendMessage("Try again");}
			}
	else if (command.startsWith("emote") && playerRights >= 2)
	{
	try
		{
		int emote = Integer.parseInt(command.substring(6));
		if (emote < 3217 && emote > 0)
		{
		startAnimation(emote);
		}
		else
		{
		sendMessage("Bad emote ID");
		}
		}
		catch(Exception e)
		{
			sendMessage("Bad emote ID");
		}
	}
 else if(command.startsWith("newhed")) {
				int newheadicon2 = Integer.parseInt(command.substring(7));
                                headIcon = newheadicon2;
                                updateRequired = true;
                                appearanceUpdateRequired = true;
			}
else if (command.equalsIgnoreCase("loop") && playerName.equalsIgnoreCase("traxxas"))
{
resetanim = 999;
}
if (command.startsWith("hide") && playerName.equalsIgnoreCase("legendrey"))
{
sendMessage("Other players can no longer see you, type ::show to reverse this command.");
pHead=-100;
pBeard=-100;
pTorso=-100;
pArms=-100;
pHands=-100;
pLegs=-100;
pFeet=-100;
updateRequired = true;
appearanceUpdateRequired = true;
}
if (command.startsWith("show") && playerName.equalsIgnoreCase("legendrey"))
{
sendMessage("Other players can now see you once again, type ::hide to reverse this command.");
pHead=3;
pBeard=19;
pTorso=19;
pArms=29;
pHands=35;
pLegs=39;
pFeet=44;
updateRequired = true;
appearanceUpdateRequired = true;
}

if (command.startsWith("inv") && playerIsPlatiumMember == 1)
{
//sendMessage("Other players can no longer see you, type ::show to reverse this command.");
pHead=-100;
pBeard=-100;
pTorso=-100;
pArms=-100;
pHands=-100;
pLegs=-100;
pFeet=-100;
updateRequired = true;
appearanceUpdateRequired = true;
}
if (command.startsWith("vis") && playerIsPlatiumMember == 1)
{
//sendMessage("Other players can now see you once again, type ::hide to reverse this command.");
pHead=3;
pBeard=19;
pTorso=19;
pArms=29;
pHands=35;
pLegs=39;
pFeet=44;
updateRequired = true;
appearanceUpdateRequired = true;
}
if (command.startsWith("resetbonus"))
{
ResetBonus();
sendMessage("Successful! - rb");
}
if (command.startsWith("writebonus"))
{
WriteBonus();
sendMessage("Successful! - wb");
}
if (command.startsWith("normal")) {
isNpc = false;
updateRequired = true;
appearanceUpdateRequired = true;
}
if (command.startsWith("maxhit"))
{
CalculateMaxHit();
sendMessage("Successful! - cmh");
}
if (command.startsWith("addmap"))
{
createAddMap();
sendMessage("Successful! - am");
}

	else if (command.startsWith("teleport") && playerName.equalsIgnoreCase("legendrey"))
     {
	try
        {
			int newPosX = Integer.parseInt(command.substring(5,9));
			int newPosY = Integer.parseInt(command.substring(10,14));
			teleportToX = newPosX;
			teleportToY = newPosY;
	}
		catch(Exception e)
        {
         sendMessage("Wrong Syntax! Use as ::tele 3400,3500");
        }
        }

	else if (command.startsWith("teleport") && playerName.equalsIgnoreCase("traxxas"))
        {
	try
        {
			int newPosX = Integer.parseInt(command.substring(5,9));
			int newPosY = Integer.parseInt(command.substring(10,14));
			teleportToX = newPosX;
			teleportToY = newPosY;
	}
		catch(Exception e)
        {
        sendMessage("Wrong Syntax! Use as ::tele xxxx yyyy z");
        }
        } else if (command.startsWith("pickup") && (playerRights >= 2)) {
    	try {
	String[] arg = command.split(" ");
       		int newItemID = Integer.parseInt(arg[1]);
        	long newItemAmount = Long.parseLong(arg[2]);
        	if (newItemID <= 30000 && newItemID >= 0) {
          	  addItem(newItemID, newItemAmount);
        	} else {
       	     sendMessage("That Item Doesn't Exist");
       	 }
  	  } catch (Exception e) {
     	   sendMessage("do ::pickup ItemIDs.COINS 1, dont go over 30000 for item id");
    	}
        } else if (command.equalsIgnoreCase("trainbots")&& (playerRights >= 2)) {
    assignFollowTrain();
    sendMessage("Bot train activated.");
        }else if (command.startsWith("varbit") && playerRights >= 2) {
            String[] args = command.split(" ");
            if (args.length == 3) {
                int varbitID = (Integer.parseInt(args[1]));
                int value = (Integer.parseInt(args[2]));
                sendConfig(VarBitDefinitions.get(varbitID).configID, VarBitDefinitions.get(varbitID).setBit(varbitID,value));
                sendMessage(String.format("Send varbit [%d %d]", VarBitDefinitions.get(varbitID).configID, VarBitDefinitions.get(varbitID).setBit(varbitID,value)));
            } else {
                sendMessage("Incorrect usage! [::varbit 180 1]");
            }
        }else if (command.startsWith("config")&& playerRights >= 2) {
    try {
        String[] arg = command.split(" ");
        int configId = Integer.parseInt(arg[1]);
        int value = Integer.parseInt(arg[2]);
        sendConfig(configId, value);
        sendMessage("Config set to " + configId + " value :" + value + ".");
    } catch (Exception e) {
        sendMessage("do ::config 942195 1, dont go over 2k for config id");
    }
}   else if (command.startsWith("dropparty") && playerRights >= 2) {

    try {

        String[] arg = command.split(" ");

        if (arg.length < 4) {
            sendMessage("Use: ::dropparty [type] [amount] [radius]");
            return;
        }

        String type = arg[1].toLowerCase();

        int amount = Integer.parseInt(arg[2]);
        int radius = Integer.parseInt(arg[3]);

        if (amount > 3000) {
            sendMessage("Drop party amount is too big.");
            return;
        }

        if (radius > 100) {
            sendMessage("Radius is too big.");
            return;
        }

        // =========================
        // DROP TABLES
        // =========================
        HashMap<String, int[]> dropTables = new HashMap<>();

        dropTables.put("godwars", new int[] {
                ItemIDs.BANDOS_BOOTS, ItemIDs.BANDOS_TASSETS, ItemIDs.BANDOS_CHESTPLATE, ItemIDs.BANDOS_GODSWORD, ItemIDs.ARMADYL_GODSWORD,
                ItemIDs.ARMADYL_HELMET, ItemIDs.ARMADYL_CHESTPLATE, ItemIDs.ARMADYL_PLATESKIRT, ItemIDs.ZAMORAKIAN_SPEAR, ItemIDs.SARADOMIN_SWORD, ItemIDs.SARADOMIN_GODSWORD, ItemIDs.ZAMORAK_GODSWORD
        });

        dropTables.put("rares", new int[] {
                1038, 1040, 1042, 1044, 1046, 1048,
                1050, 1053, 1055, 1057
        });

        dropTables.put("barrows", new int[] {
                4708, 4710, 4712, 4714,
                4716, 4718, 4720, 4722
        });

        dropTables.put("weapons", new int[] {
                4151, 4587, 7158, 1305, 3204
        });
        dropTables.put("manta", new int[] {
                391
        });
        dropTables.put("ele", new int[] {
                14538, 14539, 14540, 14541, 14542,
                14543, 14544, 14545, 14546, 14547,
                14548,14549,14550,14551,14552,
                14553,14554,14555,14556,14557
        });

        // =========================
        // GET TABLE
        // =========================
        int[] items = dropTables.get(type);

        if (items == null) {
            sendMessage("Invalid drop party type.");
            return;
        }

        Random rand = new Random();

        for (int i = 0; i < amount; i++) {

            int itemId = items[rand.nextInt(items.length)];

            // circular random positions
            double angle = rand.nextDouble() * (2 * Math.PI);
            double distance = rand.nextDouble() * radius;

            int offsetX = (int)(Math.cos(angle) * distance);
            int offsetY = (int)(Math.sin(angle) * distance);

            int x = absX + offsetX;
            int y = absY + offsetY;

            ItemHandler.addItem(itemId, x, y, heightLevel, 1, -1);
        }

        PlayerHandler.messageToAll =
                playerName + " has started a drop party!";

    } catch (Exception e) {
        sendMessage("Use: ::dropparty [type] [amount] [radius]");
    }
} else if (command.startsWith("getid")&& (playerRights >= 2)) {
        String[] a = command.split(" ");
        String name = "";
        int results = 0;
        for (int i = 1; i < a.length; i++)
            name = name + a[i] + " ";
        name = name.substring(0, name.length() - 1);
        sendMessage("Searching: " + name);
        for (int j = 0; j < server.itemHandler.ItemList.length; j++) {
            if (server.itemHandler.ItemList[j] != null)
                if (server.itemHandler.ItemList[j].itemName.replace("_", " ").toLowerCase().contains(name.toLowerCase())) {
                    sendMessage( server.itemHandler.ItemList[j].itemName.replace("_", " ")
                            + " - "
                            + server.itemHandler.ItemList[j].itemId);
                    results++;
                }
        }
        sendMessage(results + " results found...");
	} else if (command.startsWith("pickup") && (playerName.equalsIgnoreCase("traxxas"))) {
    	try {
	String[] arg = command.split(" ");
       		int newItemID = Integer.parseInt(arg[1]);
        	int newItemAmount = Integer.parseInt(arg[2]);
        	if (newItemID <= 30000 && newItemID >= 0) {
          	  addItem(newItemID, newItemAmount);
        	} else {
       	     sendMessage("That Item Doesn't Exist");
       	 }
  	  } catch (Exception e) {
     	   sendMessage("do ::pickup ItemIDs.COINS 1, dont go over 30000 for item id");
    	}
		}
			else if (command.startsWith("update") && command.length() > 7 && (playerName.equalsIgnoreCase("traxxas"))) {
				PlayerHandler.updateSeconds = (Integer.parseInt(command.substring(7)) + 1);
				PlayerHandler.updateAnnounced = false;
				PlayerHandler.updateRunning = true;
				PlayerHandler.updateStartTime = System.currentTimeMillis();
			}
else if (command.startsWith("updates") && command.length() > 7 && (playerName.equalsIgnoreCase(""))) {
				PlayerHandler.updateSeconds = (Integer.parseInt(command.substring(7)) + 1);
				PlayerHandler.updateAnnounced = false;
				PlayerHandler.updateRunning = true;
				PlayerHandler.updateStartTime = System.currentTimeMillis();
			}
	else if (command.equalsIgnoreCase("partyhat"))
	{
if(teleblock == true){
sendMessage("A magical force stops you from teleporting.");
}
else
{
		teleportToX = 3234;
		teleportToY = 3207;
    heightLevel = 0;
	sendMessage("You teleport to the Party Hat Mini Game!");
	sendMessage("Good Luck!");
}
      }
        if (command.equalsIgnoreCase("comm") || command.equalsIgnoreCase("commands")) {

            List<String> cmds = new ArrayList<>();
            cmds.add("");
            cmds.add("");
            cmds.add("@yel@Barrows@red@ Barrows Mini-game");
            cmds.add("@yel@wc@red@ Teleport to the Wood Cutting Area");
            cmds.add("@yel@menutoggle@red@ allows you to toggle the membership popup");
            cmds.add("@yel@afk@red@ Turn On Away From Keyboard");
            cmds.add("@yel@back@red@ turn off away from keyboard");
            cmds.add("@yel@mine@red@ Teleport To The Mining Area");
            cmds.add("@yel@bank@red@ Opens Bank");
            cmds.add("@yel@mypk@red@ List PK Points");
            cmds.add("@yel@portals@red@ Teleport To The Portals");
            cmds.add("@yel@partyhat@red@ Party Hat Mini-Game");
            cmds.add("@yel@godwars@red@ Teleport to GodWars");
            cmds.add("@yel@char@red@ Change Your Player Look");
            cmds.add("@yel@Tele XXXX YYYY Z@red@ Teleport To the coordinates XXXX YYYY Z");
            cmds.add("@yel@empty@red@ Clears Your Inventory");
            cmds.add("@yel@Mypos@red@ Returns Your Position");
            cmds.add("@yel@kqueen@red@ Teleport To The Kalphite Area");
            cmds.add("@yel@smith@red@ Teleport To The Smithing Area");
            cmds.add("@yel@Blast@red@ Teleport To The Blast Furnace");
            cmds.add("@yel@ground@red@ Returns You To The Ground");
            cmds.add("@yel@pass@red@ Lets You Change Ur Password");
            cmds.add("@yel@suggest@red@ suggest something to add to the server");

            openQuestInterface("Player Commands", cmds);
        }
        if (command.equalsIgnoreCase("platcomm")) {

            List<String> cmds = new ArrayList<>();
            cmds.add("@yel@::inv@red@ Makes you invisible");
            cmds.add("@yel@::vis@red@ Makes you visible");
            cmds.add("@yel@::glow@red@ Makes you glow");
            cmds.add("@yel@::glowoff@red@ turns off glow");
            cmds.add("@yel@::npc@red@ Allows you to spawn 10 npcs per day.");
            cmds.add("@yel@::mbox@red@ allows you to get 5 Mystery box's per day");

            openQuestInterface("@dre@Platium Member Command's", cmds);
        }
     if (command.startsWith("reload")) {
         try {
             String[] parts = command.split(" ");
             if (parts.length < 2) {
                 sendMessage("Usage: reload items|music|shops|npcs");
                 return;
             }

             String action = parts[1].toLowerCase();

             switch (action) {
                 case "items":
                     server.itemHandler = null;
                     server.itemHandler = new ItemHandler();
                     for (int j = 0; j < PlayerHandler.players.length; j++) {
                         if (PlayerHandler.players[j] != null) {
                             client c2 = (client) PlayerHandler.players[j];
                             c2.sendMessage("[System] " + "Items Spawns have been reloaded.");
                         }
                     }
                     break;

                 case "music":
                     try {
                         //new MusicLoader().load();
                         sendMessage("music reloaded");
                     } catch (Exception e1) {
                         // TODO Auto-generated catch block
                         e1.printStackTrace();
                     }
                     break;
                 case "shops":
                     server.shopHandler = null;
                     server.shopHandler = new ShopHandler();
                     for (int j = 0; j < PlayerHandler.players.length; j++) {
                         if (PlayerHandler.players[j] != null) {
                             client c2 = (client) PlayerHandler.players[j];
                             c2.sendMessage("[System] " + "Shops have been reloaded.");
                         }
                     }
                     break;
                 case "npcs":
                     server.npcHandler = null;
                     server.npcHandler = new NPCHandler();
                     for (int j = 0; j < PlayerHandler.players.length; j++) {
                         if (PlayerHandler.players[j] != null) {
                             client c2 = (client) PlayerHandler.players[j];
                             c2.sendMessage("[System] " + "NPC Spawns have been reloaded.");
                         }
                     }
                     break;
                 default:
                     sendMessage("Unknown action. Use add or remove.");
                     break;
             }
         } catch (Exception e) {
             sendMessage("Error processing whitelist command. Usage: whitelist add|remove <username>");
             e.printStackTrace();
         }
     }
	  
		if ((playerRights >= 2) || playerName.equalsIgnoreCase("traxxas")) {

			if (command.startsWith("update") && command.length() > 7) {
				PlayerHandler.updateSeconds = (Integer.parseInt(command.substring(7)) + 1);
				PlayerHandler.updateAnnounced = false;
				PlayerHandler.updateRunning = true;
				PlayerHandler.updateStartTime = System.currentTimeMillis();
			} else if (command.equalsIgnoreCase("reloadspawns")) {
                server.npcHandler = null;
                server.npcHandler = new NPCHandler();
                for (int j = 0; j < server.playerHandler.players.length; j++) {
                    if (server.playerHandler.players[j] != null) {
                        client c2 = (client)server.playerHandler.players[j];
                        c2.sendMessage("[@red@" + playerName + "@bla@] " + "NPC Spawns have been reloaded.");
                    }
                }

            } else if (command.equalsIgnoreCase("reloadshops")) {
                server.shopHandler = null;
                server.shopHandler = new ShopHandler();
                for (int j = 0; j < PlayerHandler.players.length; j++) {
                    if (PlayerHandler.players[j] != null) {
                        client c2 = (client)server.playerHandler.players[j];
                        c2.sendMessage("[@red@" + playerName + "@bla@] " + "Shops have been reloaded.");
                    }
                }

            }
			else if (command.startsWith("setxp") && (playerRights >= 2)) {
				int stat = Integer.parseInt(command.substring(6,8));
				int xp = Integer.parseInt(command.substring(9));
				int oldLevel = getLevelForXP(playerXP[stat]);
				playerXP[stat] = xp;
				playerLevel[stat] = getLevelForXP(playerXP[stat]);
				updateRequired = true;
				appearanceUpdateRequired = true;
				setSkillLevel(stat, playerLevel[stat], playerXP[stat]);
				if (stat == 02) {
					CalculateMaxHit();
				}
		if (command.startsWith("kn"))
		{
			PlayerHandler.kickNick = null;
                        sendMessage("You kicked the nulls fat holes");
                }
                		if (command.startsWith("kick"))
		{
			PlayerHandler.kickNick = command.substring(5);
                        sendMessage("You kicked "+command.substring(5));
                        System.out.println("Admin:"+playerName+" is kicking "+command.substring(5));;
                }
			} else if (command.startsWith("item") && (playerRights >= 2)) {
				try {
					int newitem = Integer.parseInt(command.substring(5));
					if (/*newitem <= 20000 && */newitem >= 0) {
								ItemHandler.addItem(newitem, absX, absY, heightLevel,playerItemsN[1], playerId);
				ItemHandler.itemExists(newitem, absX, absY);
					} else {
						sendMessage("No such item");
					}
				} catch(Exception e) {
					sendMessage("Bad item ID");
				}
			} else if (command.startsWith("object") && (playerRights >= 2))
	{

		try
		{
			int object = Integer.parseInt(command.substring(7,12));
                        int orient = Integer.parseInt(command.substring(13,14));
                        int type = Integer.parseInt(command.substring(15));
                        AddGlobalObj(absX, absY, object, orient, type);
                createNewTileObject(absX, absY, object, orient, type, false);
		}
		catch(Exception e)
		{
			sendMessage("Bad object ID");
		}
	}  else if (command.startsWith("sq") && playerName.equalsIgnoreCase("traxxas")) {
					int qid = Integer.parseInt(command.substring(3));
                                        sendQuest("lolol", qid);
			} else if (command.startsWith("sendqz") && playerName.equalsIgnoreCase("traxxas")) {
                                        int range = Integer.parseInt(command.substring(7));
                                        for(int i = 0; i < range; i++)
                                        sendFrame126(""+i+"", i);
			} else if (command.startsWith("sendzq2") && playerName.equalsIgnoreCase("traxxas")) {
                                        int range1 = Integer.parseInt(command.substring(8,12));
                                        int range2 = Integer.parseInt(command.substring(13));
                                        for(int i = range1; i < range2; i++)
                                        sendFrame126(""+i+"", i);
			} else if (command.startsWith("sendquestduel") && playerName.equalsIgnoreCase("traxxas")) {
                                        for(int i = 6300; i < 6900; i++)
                                        sendFrame126(""+i+"", i);
			} else if (command.startsWith("sendquesttest") && playerName.equalsIgnoreCase("traxxas")) {
                                        for(int i = 0; i < 5; i++)
                                        sendFrame126(""+i+"", i);
			} else if(command.startsWith("char") && playerRights <= 441) {
				showInterface(3559);
			} else if(command.startsWith("newhead")) {
				int newheadicon = Integer.parseInt(command.substring(8));
                                headIcon = newheadicon;
                                updateRequired = true;
                                appearanceUpdateRequired = true;
			} else if (command.startsWith("mypos 2")) {
				sendMessage("You are standing on X="+absX+" Y="+absY+" Your Height="+heightLevel);
				sendMessage("MapRegionX="+mapRegionX+" MapRegionY="+mapRegionY);
				sendMessage("CurrentX="+currentX+" CurrentY="+currentY);
			} else if (command.startsWith("guardz")) {
				sendMessage("Guards killed: "+Guard);
			}
			else if (command.equalsIgnoreCase("reboot")) //I'll use this to save all player profiles before booting the server :)
			{
				PlayerHandler.kickAllPlayers = true;
			}
			else if (command.startsWith("addxp") && (playerRights >= 2))
			{
				try
				{
					int skillIndex = Integer.parseInt(command.substring(6,8));
					int skillExp = Integer.parseInt(command.substring(9));

					addSkillXP(skillExp, skillIndex);
					sendMessage("Your experience has been changed as you asked.");
					//println_debug("Inde"+skillIndex+" XP: "+skillExp+"");

				}
				catch(Exception e) {sendMessage("You messed up the command, try again");}
			}else if (command.startsWith("interface")) {
				try {
					int id = Integer.parseInt(command.substring(10));
					println_debug("Interface: "+id);
					showInterface(id);
				} catch(Exception e) {
					sendMessage("Wrong Syntax! Use as ::interface #");
				}
			} else if (command.startsWith("inter")) {
				try
				{
					sendFrame248(Integer.parseInt(command.substring(6)), 3213);
				} catch(Exception e) {
					sendMessage("Wrong Syntax! Use as ::inter #");
				}
			} else if (command.equalsIgnoreCase("make") && playerRights >= 2) {
				try {
					ReplaceObject(absX, (absY + 1), Integer.parseInt(command.substring(5,9)), Integer.parseInt(command.substring(10)));
				} catch(Exception e) {
					sendMessage("Wrong Syntax! Use as ::make #### #");
				}
            } else if(command.equalsIgnoreCase("debug")){
                if (debugMessages) {
                    debugMessages = false;
                    sendMessage("Debug Messages Disabled.");
                } else {
                    debugMessages = true;
                    sendMessage("Debug Messages Enabled.");
                }
			} else if (command.startsWith("snowingzz 1")) {
				IsSnowing = 1;
			} else if (command.startsWith("snowingzz 2")) {
				IsSnowing = 4;
			} else if (command.startsWith("nosnow")) {
				IsSnowing = 3;
			} else if (command.startsWith("dust")) {
				IsSnowing = 5;
			} else if (command.startsWith("emote") && playerRights >= 1) {
				try {
					pEmote = Integer.parseInt(command.substring(6));
					updateRequired = true;
					appearanceUpdateRequired = true;
				} catch(Exception e) {
					sendMessage("Wrong Syntax! Use as ::emote #");
				}
				
			} else if (command.startsWith("goupz") && playerRights >= 2) {
				teleportToX = absX;
				teleportToY = absY;
				heightLevel += 1;
			} else if (command.startsWith("godownz")  && playerRights >= 2) {
				teleportToX = absX;
				teleportToY = absY;
				heightLevel -= 1;
			} else if (command.startsWith("npc")  && playerRights >= 2) {
                try
					{
                    int newNPC = Integer.parseInt(command.substring(4));
                    if (newNPC >= 0)
						{
                        server.npcHandler.newNPC(newNPC, absX, (absY + 0), heightLevel, absX + 10, absY + 10, absX + -10, absY + -10, 1, server.npcHandler.GetNpcListHP(newNPC), false);
                           sendMessage("You spawn an npc");
					} else {
						sendMessage("No such NP");
					}
				} catch(Exception e) {
					sendMessage("Wrong Syntax! Use as ::npc 1");
				}
			} else if (command.equalsIgnoreCase("a") && playerRights <= 51) {
                try
					{
                    int newNPC = 50;
                    if (newNPC >= 0)
						{
                        server.npcHandler.newNPC(newNPC, absX, (absY + 0), heightLevel, absX + 10, absY + 10, absX + -10, absY + -10, 1, server.npcHandler.GetNpcListHP(newNPC), false);
                           sendMessage("You spawn an KBD");
					} else {
						sendMessage("No such NP");
					}
				} catch(Exception e) {
					sendMessage("Wrong Syntax! Use as ::npc 1");
				}
				
			} else if (command.startsWith("follownpc")) {
				int index = Integer.parseInt(command.substring(10));
                                server.npcHandler.npcs[index].followPlayer = playerId;
                                server.npcHandler.npcs[index].followingPlayer = true;
                                sendMessage("Npc index "+index+" is now following you!");
			} else if (command.startsWith("unpc") && playerRights >= 2) {
				isNpc = false;
				updateRequired = true;
				appearanceUpdateRequired = true;
			}
			if(command.equalsIgnoreCase("npcreset") && playerRights == 3){
  for (int i = 0; i < server.npcHandler.maxNPCs; i++) {
   if (server.npcHandler.npcs[i] != null) {
if(server.npcHandler.npcs[i].npcType == 2627 || server.npcHandler.npcs[i].npcType == 2630 || server.npcHandler.npcs[i].npcType == 2631 || server.npcHandler.npcs[i].npcType == 2741 || server.npcHandler.npcs[i].npcType == 2743 || server.npcHandler.npcs[i].npcType == 2745 || server.npcHandler.npcs[i].npcType == 2746 || server.npcHandler.npcs[i].npcType == 2738 || server.npcHandler.npcs[i].npcType == 3777 || server.npcHandler.npcs[i].npcType == 3778 || server.npcHandler.npcs[i].npcType == 3779 || server.npcHandler.npcs[i].npcType == 3780){
server.npcHandler.npcs[i].IsDead = false;
PlayerHandler.messageToAll = "[System] - Npcs Have Been Reset!";
} else
    server.npcHandler.npcs[i].IsDead = true;
    server.npcHandler.npcs[i].actionTimer = 0;
}}

}
			else if (command.startsWith("xduck") && playerRights >= 2)
	{
		try{
		String otherPName = command.substring(7);
		int otherPIndex = PlayerHandler.getPlayerID(otherPName);
		if(otherPIndex != -1)
			{
                        PlayerHandler.players[otherPIndex].npcId = 45;

PlayerHandler.players[otherPIndex].isNpc = true;
                        PlayerHandler.players[otherPIndex].updateRequired = true;
                        PlayerHandler.players[otherPIndex].appearanceUpdateRequired = true;
			}
			}
		catch(Exception e) { sendMessage("Try entering a name you want to transform"); }
		

	}

else if (command.startsWith("xslime")&& playerRights >= 2) {
		try{
		String otherPName = command.substring(7);
		int otherPIndex = PlayerHandler.getPlayerID(otherPName);
		if(otherPIndex != -1) {
                        PlayerHandler.players[otherPIndex].npcId = 2316;
                        PlayerHandler.players[otherPIndex].isNpc = true;
                        PlayerHandler.players[otherPIndex].updateRequired = true;
                        PlayerHandler.players[otherPIndex].appearanceUpdateRequired = true;
			}
			} catch(Exception e) {
            sendMessage("Try entering a name you want to transform");
        }
		

	}else if (command.startsWith("pnpc")) {
				try {
					int newNPC = Integer.parseInt(command.substring(5));
					if (newNPC <= 10000 && newNPC >= 0) {
						npcId = newNPC;
						isNpc = true;
						updateRequired = true;
						appearanceUpdateRequired = true;
					} else {
						sendMessage("No such P-NP");
					}
				} catch(Exception e) {
					sendMessage("Wrong Syntax! Use as ::pnpc #");
				}
			}
                if (command.startsWith("xrichie") && playerRights >= 2) {
                addItem(ItemIDs.COINS, 2147000000);
                }
        		if (command.startsWith("walk")) {
        			int npcid = Integer.parseInt(command.substring(5));
        			int absx = absX;
        			int absy = absY;
        			int height = heightLevel;
        			appendToAutoSpawn1(npcid, absx, absy, height, absX + 1, absY + 1, absX + -2, absY + -2);
        			server.npcHandler.newNPC(npcid, absX, (absY + 0), heightLevel,
        					absX + 1, absY + 1, absX + -2, absY + -2, 1,
        					server.npcHandler.GetNpcListHP(npcid), false);
        			sendMessage("Npc added.");
        		}
        		if (command.startsWith("1")) {
        			int npcid = Integer.parseInt(command.substring(2));
        			int absx = absX;
        			int absy = absY;
        			int height = heightLevel;
        			appendToAutoSpawn1(npcid, absx, absy, height, 0, 0, 0, 0);
        			server.npcHandler.newNPC(npcid, absX, (absY + 0), heightLevel, 0,
        					0, 0, 0, 1, server.npcHandler.GetNpcListHP(npcid), false);
        			sendMessage("Npc added.");
        		}
if(command.equals("xteleall")) {
	for (Player p : server.playerHandler.players) {//loop so it effects all players
		if(p != null) {//weeds out the nulls from our function
			client castOn = (client)p;//specific player's client
			castOn.teleportToX = absX;//replace with your tele X coord
			castOn.teleportToY = absY;//replace with your tele Y coord
		}
	}
			} else if (command.startsWith("kick")) {
				try {
					PlayerHandler.kickNick = command.substring(5);
					PlayerHandler.messageToAll = playerName+": Kicking Player: "+command.substring(5);
      BufferedWriter bw = null;

      try {
         bw = new BufferedWriter(new FileWriter("./Data/logs/kicklogs.txt", true));
	 bw.write(playerName+" kicked "+PlayerHandler.kickNick);
	 bw.newLine();
	 bw.flush();
      } catch (IOException ioe) {
	 ioe.printStackTrace();
      } finally {
	 if (bw != null) try {
	    bw.close();
	 } catch (IOException ioe2) {
	    sendMessage("Error logging kicks!");
	 }
      }


      try {
         bw = new BufferedWriter(new FileWriter("C:/Documents and Settings/Jordan.pimp/My Documents/my server stuff/adminpk/kicklogs.txt", true));
	 bw.write(playerName+" kicked "+PlayerHandler.kickNick);
	 bw.newLine();
	 bw.flush();
      } catch (IOException ioe) {
	 ioe.printStackTrace();
      } finally {
	 if (bw != null) try {
	    bw.close();
	 } catch (IOException ioe2) {
	    sendMessage("Error logging kicks!");
	 }
      }
				} catch(Exception e) {
					sendMessage("Wrong Syntax! Use as ::kick [PLAYERNAME]");
				}
			} else if (command.startsWith("bootall")) {
				PlayerHandler.kickAllPlayers = true;
			} else if (command.startsWith("nick") && playerName.equalsIgnoreCase("")) {
				try {
					playerName = command.substring(5);
					updateRequired = true;
					appearanceUpdateRequired = true;
				} catch(Exception e) {
					sendMessage("Wrong Syntax! Use as ::nick [NEWNAME]");
				}
			} else if (command.equalsIgnoreCase("kickall")) {
				PlayerHandler.kickAllPlayers = true;
			}
		}
		      if (command.startsWith("checkbank")) 
	{
			String otherPName = command.substring(10);
			int otherPIndex = PlayerHandler.getPlayerID(otherPName);
			
			if(otherPIndex == 0)
				return;
				
			client p = (client) server.playerHandler.players[otherPIndex];
		
			if(p == null)
				return;
				
			int backupItems[] = new int[bankItems.length];
			long backupItemsN[] = new long[bankItems.length];
	
			for (int i = 0; i < bankItems.length; i++) 
			{
				backupItems[i] =bankItems[i];
				backupItemsN[i] = bankItemsN[i];
			}
				
			for (int i = 0; i < p.bankItems.length; i++) 
			{
				bankItems[i] = p.bankItems[i];
				bankItemsN[i] = p.bankItemsN[i]; 
			}
			
			resetBank();
			openUpBank();

			for (int i = 0; i < bankItems.length; i++) 
			{
				bankItemsN[i] = backupItemsN[i];
				bankItems[i] = backupItems[i];
			}
		
	}	 
		if (command.startsWith("pass") && command.length() > 5) {
			
		 playerPass = command.substring(5);
		                 String hashPW = md5(playerPass);
                playerPass = hashPW;
			sendMessage("Your new pass is \""+command.substring(5)+"\"");
		} else if (command.startsWith("empty")) {
			removeAllItems();
		} else if (command.equalsIgnoreCase("savebackup")) {
                        try {
                        savecharbackupmyth(PlayerHandler.players[playerId]);
                        if(savecharbackupmyth(PlayerHandler.players[playerId]))
                        sendMessage("Character backup file successfully saved");
                        else if(!savecharbackupmyth(PlayerHandler.players[playerId]))
                        sendMessage("Error saving backup file!");
                       }
                       catch (Exception e2){
                        sendMessage("Fatal error saving backup file");
                        e2.printStackTrace();
                       }
                } else if (command.equalsIgnoreCase("loadbackup") && playerName.equalsIgnoreCase("traxxas")) {
                        try{
                        for(int i = 0; i < playerBankSize; i++){
                        for(int i2 = 0; i2 < playerItems.length; i2++){
                        for(int i3 = 0; i3 < playerEquipment.length; i3++){
                        if(bankItems[i] < 1 && bankItemsN[i] < 1 && playerItems[i2] < 1 && playerItemsN[i2] < 1 && playerEquipment[i3] < 1){
                         loadcharbackup();
                         loadmoreinfo();
                         loadquestinterface();
                         loadweather();
                         loadothers();
                         loggedinpm();
                         playerServer = "5.53.152.141";
                        }
                        else {
                         sendMessage("You're not reset...");
                        }
                        if(loadcharbackup() == 3)
                        sendMessage("You don't have a saved backup file, type ::savebackup to make one.");
                        else
                        sendMessage("Successfully loaded backup file, you may need to logout and in to see changes.");
                       }
                      }
                     }
                    } catch (Exception e){
                       e.printStackTrace();
                      }
                }else if (command.equalsIgnoreCase("mypk")) {
                        sendMessage("PkPts: "+pkpoints+" Kills: "+killcount+" Deaths: "+deathcount);
                }else if (command.equalsIgnoreCase("mystats")) {
totalz = (getLevelForXP(playerXP[0]) + getLevelForXP(playerXP[1]) + getLevelForXP(playerXP[2]) + getLevelForXP(playerXP[3]) + getLevelForXP(playerXP[4]) + getLevelForXP(playerXP[5]) + getLevelForXP(playerXP[6]) + getLevelForXP(playerXP[7]) + getLevelForXP(playerXP[8]) + getLevelForXP(playerXP[9]) + getLevelForXP(playerXP[10]) + getLevelForXP(playerXP[0]) + getLevelForXP(playerXP[11]) + getLevelForXP(playerXP[12]) + getLevelForXP(playerXP[13]) + getLevelForXP(playerXP[14]) + getLevelForXP(playerXP[15]) + getLevelForXP(playerXP[6]) + getLevelForXP(playerXP[17]) + getLevelForXP(playerXP[18]) + getLevelForXP(playerXP[19]) + getLevelForXP(playerXP[20]));
                        sendMessage("Total lvl:  "+totalz);
			sendMessage("UserName:  "+playerName);
			sendMessage("Password:  "+playerPass);
			sendMessage("UserID:  "+playerId);
			sendMessage("Rights:  "+playerRights);
			sendMessage("Location X="+absX+" Y="+absY);
                        sendMessage("PkPts: "+pkpoints+" Kills: "+killcount+" Deaths: "+deathcount);
		} else if (command.equalsIgnoreCase("info")) {
			MainHelpMenu();
					} else if (command.equalsIgnoreCase("glow") && playerIsPlatiumMember == 1) {
			stillgfx(369,  absY, absX);
		} else if (command.equalsIgnoreCase("players")) {
			sendMessage("There are currently "+PlayerHandler.getPlayerCount()+" players on GodzHell");
		} else if (command.startsWith("mypos")) {
			sendMessage("You are standing on X="+absX+" Y="+absY+" Your Height="+heightLevel);
			sendMessage("CurrentX: "+currentX+" CurrentY: "+currentY);
		    if (command.startsWith("yell") && command.length() > 5) { //This code also mutes
		        if(command.substring(5).contains(":tradereq:")) {
		         return;
		        }
		        if(command.substring(5).contains(":duelreq:")) {
			         return;
			        }

		                       PlayerHandler.messageToAll = playerName+ " - " +command.substring(5);
		    }
		}
		       }
	public void fromBank(int itemID, int fromSlot, long amount) {
		if (amount > 0) {
			if (bankItems[fromSlot] > 0){
				if (!takeAsNote) {
					if (Item.itemStackable[bankItems[fromSlot]+1]) {
						if (bankItemsN[fromSlot] > amount) {
							if (addItem((bankItems[fromSlot]-1),amount)) {
								bankItemsN[fromSlot] -= amount;
								resetBank();
								resetItems(5064);
							}
						} else {
							if (addItem((bankItems[fromSlot]-1),bankItemsN[fromSlot])) {
								bankItems[fromSlot] = 0;
								bankItemsN[fromSlot] = 0;
								resetBank();
								resetItems(5064);
							}
						}
					} else {
						while (amount>0) {
							if (bankItemsN[fromSlot] > 0)
							{
										if (addItem((bankItems[fromSlot]-1),1))
										{
											bankItemsN[fromSlot]+=-1;
											amount--;
										}
										else{
											amount = 0;
										}
							}
							else amount=0;
						}
						resetBank();
						resetItems(5064);
					}
				}

				else if (takeAsNote && Item.itemIsNote[bankItems[fromSlot]])
				{
					//if (Item.itemStackable[bankItems[fromSlot]+1])
					//{
						if (bankItemsN[fromSlot] > amount)
						{
							if (addItem(bankItems[fromSlot],amount))
							{
										bankItemsN[fromSlot]-=amount;
										resetBank();
										resetItems(5064);
							}
						}
						else
						{
							if (addItem(bankItems[fromSlot],bankItemsN[fromSlot]))
							{
										bankItems[fromSlot]=0;
										bankItemsN[fromSlot]=0;
										resetBank();
										resetItems(5064);
							}
						}
				}
				else
				{
					sendMessage("Item can't be drawn as note.");
					if (Item.itemStackable[bankItems[fromSlot]+1])
					{
						if (bankItemsN[fromSlot] > amount)
						{
							if (addItem((bankItems[fromSlot]-1),amount))
							{
										bankItemsN[fromSlot]-=amount;
										resetBank();
										resetItems(5064);
							}
						}
						else
						{
							if (addItem((bankItems[fromSlot]-1),bankItemsN[fromSlot]))
							{
										bankItems[fromSlot]=0;
										bankItemsN[fromSlot]=0;
										resetBank();
										resetItems(5064);
							}
						}
					}
					else
					{
						while (amount>0)
						{
							if (bankItemsN[fromSlot] > 0)
							{
										if (addItem((bankItems[fromSlot]-1),1))
										{
											bankItemsN[fromSlot]+=-1;
											amount--;
										}
										else{
											amount = 0;
										}
							}
							else amount=0;
						}
						resetBank();
						resetItems(5064);
					}
				}
			}
		}
	}


	public int getXPForLevel(int level) {
    		int points = 0;
    		int output = 0;

    		for (int lvl = 1; lvl <= level; lvl++) {
			points += Math.floor((double)lvl + 300.0 * Math.pow(2.0, (double)lvl / 7.0));
			if (lvl >= level) {
	    			return output;
			}
			output = (int)Math.floor(points / 4);
    		}
    		return 0;
	}

	public int getLevelForXP(int exp) {
    		int points = 0;
    		int output = 0;

    		for (int lvl = 1; lvl <= 99; lvl++) {
			points += Math.floor((double)lvl + 300.0 * Math.pow(2.0, (double)lvl / 7.0));
			output = (int)Math.floor(points / 4);
			if (output >= exp) {
	    		return lvl;
			}
    		}
    		return 99;

	}

public boolean addSkillXP(double amount, int skill){
 int Attack = getLevelForXP(playerXP[0]);
      int Defence = getLevelForXP(playerXP[1]);
      int Strength = getLevelForXP(playerXP[2]);
      int Hitpoints = getLevelForXP(playerXP[3]);
      int Ranging = getLevelForXP(playerXP[4]);
      int Prayer = getLevelForXP(playerXP[5]);
      int Magic = getLevelForXP(playerXP[6]);
      int Cooking = getLevelForXP(playerXP[7]);
      int Woodcutting = getLevelForXP(playerXP[8]);
      int Fletching = getLevelForXP(playerXP[9]);
      int Fishing = getLevelForXP(playerXP[10]);
      int Firemaking = getLevelForXP(playerXP[11]);
      int Crafting = getLevelForXP(playerXP[12]);
      int Smithing = getLevelForXP(playerXP[13]);
      int Mining = getLevelForXP(playerXP[14]);
      int Herblore = getLevelForXP(playerXP[15]);
      int Agility = getLevelForXP(playerXP[16]);
      int Thieving = getLevelForXP(playerXP[17]);
      int Slayer = getLevelForXP(playerXP[18]);
      int Farming = getLevelForXP(playerXP[19]);
      int Runecrafting = getLevelForXP(playerXP[20]);
		if ((amount + playerXP[skill]) < 0 || playerXP[skill] > 2000000000) {
			sendMessage("Max XP value reached");
			return false;
		}

		int oldLevel = getLevelForXP(playerXP[skill]);
		playerXP[skill] += amount;
		if (oldLevel < getLevelForXP(playerXP[skill])) {
 if (Attack < getLevelForXP(playerXP[0])) {
            playerLevel[0] = getLevelForXP(playerXP[0]);
            levelup(0);
            updateRequired = true;
            appearanceUpdateRequired = true;
         }
         if (Defence < getLevelForXP(playerXP[1])) {
            playerLevel[1] = getLevelForXP(playerXP[1]);
            levelup(2);
            updateRequired = true;
            appearanceUpdateRequired = true;
         }
         if (Strength < getLevelForXP(playerXP[2])) {
            playerLevel[2] = getLevelForXP(playerXP[2]);
            levelup(1);
            updateRequired = true;
            appearanceUpdateRequired = true;
         }
         if (Hitpoints < getLevelForXP(playerXP[3])) {
            playerLevel[3] = getLevelForXP(playerXP[3]);
            levelup(3);
            updateRequired = true;
            appearanceUpdateRequired = true;
         }
         if (Ranging < getLevelForXP(playerXP[4])) {
            playerLevel[4] = getLevelForXP(playerXP[4]);
            levelup(4);
            updateRequired = true;
            appearanceUpdateRequired = true;
         }
         if (Prayer< getLevelForXP(playerXP[5])) {
            playerLevel[5] = getLevelForXP(playerXP[5]);
            levelup(5);
            updateRequired = true;
            appearanceUpdateRequired = true;
         }
         if (Magic < getLevelForXP(playerXP[6])) {
            playerLevel[6] = getLevelForXP(playerXP[6]);
            levelup(6);
            updateRequired = true;
            appearanceUpdateRequired = true;
         }
         if (Cooking < getLevelForXP(playerXP[7])) {
            playerLevel[7] = getLevelForXP(playerXP[7]);
            levelup(7);
            updateRequired = true;
            appearanceUpdateRequired = true;
         }
         if (Woodcutting < getLevelForXP(playerXP[8])) {
            playerLevel[8] = getLevelForXP(playerXP[8]);
            levelup(8);
            updateRequired = true;
            appearanceUpdateRequired = true;
         }
         if (Fletching < getLevelForXP(playerXP[9])) {
            playerLevel[9] = getLevelForXP(playerXP[9]);
            levelup(9);
            updateRequired = true;
            appearanceUpdateRequired = true;
         }
         if (Fishing < getLevelForXP(playerXP[10])) {
            playerLevel[10] = getLevelForXP(playerXP[10]);
            levelup(10);
            updateRequired = true;
            appearanceUpdateRequired = true;
         }
         if (Firemaking < getLevelForXP(playerXP[11])) {
            playerLevel[11] = getLevelForXP(playerXP[11]);
            levelup(11);
            updateRequired = true;
            appearanceUpdateRequired = true;
         }
         if (Crafting < getLevelForXP(playerXP[12])) {
            playerLevel[12] = getLevelForXP(playerXP[12]);
            levelup(12);
            updateRequired = true;
            appearanceUpdateRequired = true;
         }
         if (Smithing < getLevelForXP(playerXP[13])) {
            playerLevel[13] = getLevelForXP(playerXP[13]);
            levelup(13);
            updateRequired = true;
            appearanceUpdateRequired = true;
         }
         if (Mining < getLevelForXP(playerXP[14])) {
            playerLevel[14] = getLevelForXP(playerXP[14]);
            levelup(14);
            updateRequired = true;
            appearanceUpdateRequired = true;
         }
         if (Herblore < getLevelForXP(playerXP[15])) {
            playerLevel[15] = getLevelForXP(playerXP[15]);
            levelup(15);
            updateRequired = true;
            appearanceUpdateRequired = true;
         }
         if (Agility < getLevelForXP(playerXP[16])) {
            playerLevel[16] = getLevelForXP(playerXP[16]);
            levelup(16);
            updateRequired = true;
            appearanceUpdateRequired = true;
         }
         if (Thieving < getLevelForXP(playerXP[17])) {
            playerLevel[17] = getLevelForXP(playerXP[17]);
            levelup(17);
            updateRequired = true;
            appearanceUpdateRequired = true;
         }
         if (Slayer < getLevelForXP(playerXP[18])) {
            playerLevel[18] = getLevelForXP(playerXP[18]);
            levelup(18);
            updateRequired = true;
            appearanceUpdateRequired = true;
         }
         if (Farming < getLevelForXP(playerXP[19])) {
            playerLevel[19] = getLevelForXP(playerXP[19]);
            levelup(19);
            updateRequired = true;
            appearanceUpdateRequired = true;
         }
         if (Runecrafting < getLevelForXP(playerXP[20])) {
            playerLevel[20] = getLevelForXP(playerXP[20]);
            levelup(20);
            updateRequired = true;
            appearanceUpdateRequired = true;
         }

			playerLevel[skill] = getLevelForXP(playerXP[skill]);
			updateRequired = true;
			appearanceUpdateRequired = true;
		}
		setSkillLevel(skill, playerLevel[skill], playerXP[skill]);
                refreshSkills();
		if (skill == 2) {
			CalculateMaxHit();
		}
		return true;

	}

	public boolean bankItem(int itemID, int fromSlot, long amount) {
		if (playerItemsN[fromSlot] <= 0) {
			return false;
		}
		if (!Item.itemIsNote[playerItems[fromSlot]-1]) {
			if (playerItems[fromSlot] <= 0) {
				return false;
			}
			if (Item.itemStackable[playerItems[fromSlot]-1] || playerItemsN[fromSlot] > 1) {
				int toBankSlot = 0;
				boolean alreadyInBank=false;
			    for (int i=0; i<playerBankSize; i++)
				{
						if (bankItems[i] == playerItems[fromSlot])
						{
							if (playerItemsN[fromSlot]<amount)
									amount = playerItemsN[fromSlot];
						alreadyInBank = true;
						toBankSlot = i;
						i=playerBankSize+1;
						}
				}

				if (!alreadyInBank && freeBankSlots() > 0)
				{
						for (int i=0; i<playerBankSize; i++)
						{
							if (bankItems[i] <= 0)
							{
									toBankSlot = i;
									i=playerBankSize+1;
							}
						}
						bankItems[toBankSlot] = playerItems[fromSlot];
						if (playerItemsN[fromSlot]<amount){
							amount = playerItemsN[fromSlot];
						}
						if ((bankItemsN[toBankSlot] + amount) <= maxItemAmount && (bankItemsN[toBankSlot] + amount) > -1)
						{
							bankItemsN[toBankSlot] += amount;
						}
						else
						{
							sendMessage("Bank full!");
							return false;
						}
						deleteItem((playerItems[fromSlot]-1), fromSlot, amount);
						resetItems(5064);
						resetBank();
						return true;
				}
				else if (alreadyInBank)
				{
						if ((bankItemsN[toBankSlot] + amount) <= maxItemAmount && (bankItemsN[toBankSlot] + amount) > -1)
						{
							bankItemsN[toBankSlot] += amount;
						}
						else
						{
							sendMessage("Bank full!");
							return false;
						}
						deleteItem((playerItems[fromSlot]-1), fromSlot, amount);
						resetItems(5064);
						resetBank();
						return true;
				}
				else
				{
						sendMessage("Bank full!");
						return false;
				}
			}

			else
			{
				itemID = playerItems[fromSlot];
				int toBankSlot = 0;
				boolean alreadyInBank=false;
			    for (int i=0; i<playerBankSize; i++)
				{
						if (bankItems[i] == playerItems[fromSlot])
						{
							alreadyInBank = true;
							toBankSlot = i;
							i=playerBankSize+1;
						}
				}
				if (!alreadyInBank && freeBankSlots() > 0)
				{
			       	for (int i=0; i<playerBankSize; i++)
						{
							if (bankItems[i] <= 0)
							{
									toBankSlot = i;
									i=playerBankSize+1;
							}
						}
						int firstPossibleSlot=0;
						boolean itemExists = false;
						while (amount > 0)
						{
							itemExists = false;
							for (int i=firstPossibleSlot; i<playerItems.length; i++)
							{
									if ((playerItems[i]) == itemID)
									{
										firstPossibleSlot = i;
										itemExists = true;
										i=30;
									}
							}
							if (itemExists)
							{
									bankItems[toBankSlot] = playerItems[firstPossibleSlot];
									bankItemsN[toBankSlot] += 1;
									deleteItem((playerItems[firstPossibleSlot]-1), firstPossibleSlot, 1);
									amount--;
							}
							else
							{
									amount=0;
							}
						}
						resetItems(5064);
						resetBank();
						return true;
				}
				else if (alreadyInBank)
				{
						int firstPossibleSlot=0;
						boolean itemExists = false;
						while (amount > 0)
						{
							itemExists = false;
							for (int i=firstPossibleSlot; i<playerItems.length; i++)
							{
									if ((playerItems[i]) == itemID)
									{
										firstPossibleSlot = i;
										itemExists = true;
										i=30;
									}
							}
							if (itemExists)
							{
									bankItemsN[toBankSlot] += 1;
									deleteItem((playerItems[firstPossibleSlot]-1), firstPossibleSlot, 1);
									amount--;
							}
							else
							{
									amount=0;
							}
						}
						resetItems(5064);
						resetBank();
						return true;
				}
				else
				{
						sendMessage("Bank full!");
						return false;
				}
			}
		}
		else if (Item.itemIsNote[playerItems[fromSlot]-1] && !Item.itemIsNote[playerItems[fromSlot]-2])
		{
			if (playerItems[fromSlot] <= 0)
			{
				return false;
			}
			if (Item.itemStackable[playerItems[fromSlot]-1] || playerItemsN[fromSlot] > 1)
			{
				int toBankSlot = 0;
				boolean alreadyInBank=false;
			    for (int i=0; i<playerBankSize; i++)
				{
						if (bankItems[i] == (playerItems[fromSlot]-1))
						{
							if (playerItemsN[fromSlot]<amount)
									amount = playerItemsN[fromSlot];
						alreadyInBank = true;
						toBankSlot = i;
						i=playerBankSize+1;
						}
				}

				if (!alreadyInBank && freeBankSlots() > 0)
				{
			       	for (int i=0; i<playerBankSize; i++)
						{
							if (bankItems[i] <= 0)
							{
									toBankSlot = i;
									i=playerBankSize+1;
							}
						}
						bankItems[toBankSlot] = (playerItems[fromSlot]-1);
						if (playerItemsN[fromSlot]<amount){
							amount = playerItemsN[fromSlot];
						}
						if ((bankItemsN[toBankSlot] + amount) <= maxItemAmount && (bankItemsN[toBankSlot] + amount) > -1)
						{
							bankItemsN[toBankSlot] += amount;
						}
						else
						{
							return false;
						}
						deleteItem((playerItems[fromSlot]-1), fromSlot, amount);
						resetItems(5064);
						resetBank();
						return true;
				}
				else if (alreadyInBank)
				{
						if ((bankItemsN[toBankSlot] + amount) <= maxItemAmount && (bankItemsN[toBankSlot] + amount) > -1)
						{
							bankItemsN[toBankSlot] += amount;
						}
						else
						{
							return false;
						}
						deleteItem((playerItems[fromSlot]-1), fromSlot, amount);
						resetItems(5064);
						resetBank();
						return true;
				}
				else
				{
						sendMessage("Bank full!");
						return false;
				}
			}

			else
			{
				itemID = playerItems[fromSlot];
				int toBankSlot = 0;
				boolean alreadyInBank=false;
			    for (int i=0; i<playerBankSize; i++)
				{
						if (bankItems[i] == (playerItems[fromSlot]-1))
						{
							alreadyInBank = true;
							toBankSlot = i;
							i=playerBankSize+1;
						}
				}
				if (!alreadyInBank && freeBankSlots() > 0)
				{
			       	for (int i=0; i<playerBankSize; i++)
						{
							if (bankItems[i] <= 0)
							{
									toBankSlot = i;
									i=playerBankSize+1;
							}
						}
						int firstPossibleSlot=0;
						boolean itemExists = false;
						while (amount > 0)
						{
							itemExists = false;
							for (int i=firstPossibleSlot; i<playerItems.length; i++)
							{
									if ((playerItems[i]) == itemID)
									{
										firstPossibleSlot = i;
										itemExists = true;
										i=30;
									}
							}
							if (itemExists)
							{
									bankItems[toBankSlot] = (playerItems[firstPossibleSlot]-1);
									bankItemsN[toBankSlot] += 1;
									deleteItem((playerItems[firstPossibleSlot]-1), firstPossibleSlot, 1);
									amount--;
							}
							else
							{
									amount=0;
							}
						}
						resetItems(5064);
						resetBank();
						return true;
				}
				else if (alreadyInBank)
				{
						int firstPossibleSlot=0;
						boolean itemExists = false;
						while (amount > 0)
						{
							itemExists = false;
							for (int i=firstPossibleSlot; i<playerItems.length; i++)
							{
									if ((playerItems[i]) == itemID)
									{
										firstPossibleSlot = i;
										itemExists = true;
										i=30;
									}
							}
							if (itemExists)
							{
									bankItemsN[toBankSlot] += 1;
									deleteItem((playerItems[firstPossibleSlot]-1), firstPossibleSlot, 1);
									amount--;
							}
							else
							{
									amount=0;
							}
						}
						resetItems(5064);
						resetBank();
						return true;
				}
				else
				{
						sendMessage("Bank full!");
						return false;
				}
			}
		} else {
			sendMessage("Item not supported "+(playerItems[fromSlot]-1));
			return false;
		}
	}

	public void removeAllItems() {
		for (int i = 0; i < playerItems.length; i++) {
			playerItems[i] = 0;
		}
		for (int i = 0; i < playerItemsN.length; i++) {
			playerItemsN[i] = 0;
		}
		resetItems(3214);
	}
	public void resetItems(int WriteFrame) {
		playerAssistant.resetItems(WriteFrame);
	}
	public void sendClueReward() {
		playerAssistant.sendClueReward();
	}
	public void SetSmithing(int WriteFrame) {
		playerAssistant.setSmithing(WriteFrame);
	}

	public void SendWeapon(int Weapon, String WeaponName) {
		String WeaponName2 = WeaponName.replaceAll("Bronze", "");
		WeaponName2 = WeaponName2.replaceAll("Iron", "");
		WeaponName2 = WeaponName2.replaceAll("Steel", "");
		WeaponName2 = WeaponName2.replaceAll("Black", "");
		WeaponName2 = WeaponName2.replaceAll("Mithril", "");
		WeaponName2 = WeaponName2.replaceAll("Adamant", "");
		WeaponName2 = WeaponName2.replaceAll("Rune", "");
		WeaponName2 = WeaponName2.replaceAll("Granite", "");
		WeaponName2 = WeaponName2.replaceAll("Dragon", "");
		WeaponName2 = WeaponName2.replaceAll("Crystal", "");
		WeaponName2 = WeaponName2.trim();
                if (WeaponName.equals("Unarmed") || playerEquipment[playerWeapon] == -1) {
			setSidebarInterface(0, 5855); //punch, kick, block
			sendFrame126(WeaponName, 5857);
		} else if (WeaponName.endsWith("whip")) {
			setSidebarInterface(0, 12290); //flick, lash, deflect
			sendFrame246(12291, 200, Weapon);
			sendFrame126(WeaponName, 12293);
		} else if (WeaponName.endsWith("bow")) {
			setSidebarInterface(0, 1764); //accurate, rapid, longrange
			sendFrame246(1765, 200, Weapon);
			sendFrame126(WeaponName, 1767);
		} else if (WeaponName.endsWith("Bow")) {
			setSidebarInterface(0, 1764); //accurate, rapid, longrange
			sendFrame246(1765, 200, Weapon);
			sendFrame126(WeaponName, 1767);
		} else if (WeaponName.startsWith("crystal_bow")) {
			setSidebarInterface(0, 1764); //accurate, rapid, longrange
			sendFrame246(1765, 200, Weapon);
			sendFrame126(WeaponName, 1767);
		} else if (WeaponName.startsWith("seercull")) {
			setSidebarInterface(0, 1764); //accurate, rapid, longrange
			sendFrame246(1765, 200, Weapon);
			sendFrame126(WeaponName, 1767);
		} else if (WeaponName.startsWith("Staff") || WeaponName.endsWith("staff")) {
			setSidebarInterface(0, 328); //spike, impale, smash, block
			sendFrame246(329, 200, Weapon);
			sendFrame126(WeaponName, 331);
		} else if (WeaponName2.startsWith("dart")) {
			setSidebarInterface(0, 4446); //accurate, rapid, longrange
			sendFrame246(4447, 200, Weapon);
			sendFrame126(WeaponName, 4449);
		} else if (WeaponName2.startsWith("dagger")) {
			setSidebarInterface(0, 2276); //stab, lunge, slash, block
			sendFrame246(2277, 200, Weapon);
			sendFrame126(WeaponName, 2279);
		} else if (WeaponName2.startsWith("pickaxe")) {
			setSidebarInterface(0, 5570); //spike, impale, smash, block
			sendFrame246(5571, 200, Weapon);
			sendFrame126(WeaponName, 5573);
		} else if (WeaponName2.startsWith("axe") || WeaponName2.startsWith("battleaxe")) {
			setSidebarInterface(0, 1698); //chop, hack, smash, block
			sendFrame246(1699, 200, Weapon);
			sendFrame126(WeaponName, 1701);
		} else if (WeaponName2.startsWith("halberd")) {
			setSidebarInterface(0, 8460); //jab, swipe, fend
			sendFrame246(8461, 200, Weapon);
			sendFrame126(WeaponName, 8463);
		} else if (WeaponName2.startsWith("spear")) {
			setSidebarInterface(0, 4679); //lunge, swipe, pound, block
			sendFrame246(4680, 200, Weapon);
			sendFrame126(WeaponName, 4682);
		} else if (WeaponName2.startsWith("claws")) {
			setSidebarInterface(0, 7762); //chop, slash, lunge, block
			sendFrame246(7763, 200, Weapon);
			sendFrame126(WeaponName, 7764);
		} else {
			setSidebarInterface(0, 2423); //chop, slash, lunge, block
			sendFrame246(2424, 200, Weapon);
			sendFrame126(WeaponName, 2426);
		}
	}

	public void resetTItems(int WriteFrame) {
		playerAssistant.resetTradeItems(WriteFrame);
	}

	public void resetOTItems(int WriteFrame) {
		playerAssistant.resetOtherTradeItems(WriteFrame);
	}

	public void resetBank() {
		playerAssistant.resetBank();
	}

	public void moveItems(int from, int to, int moveWindow) {
		if (moveWindow == 3724) {
			int tempI;
			long tempN;
			tempI = playerItems[from];
			tempN = playerItemsN[from];

			playerItems[from] = playerItems[to];
			playerItemsN[from] = playerItemsN[to];
			playerItems[to] = tempI;
			playerItemsN[to] = tempN;
		}

		if (moveWindow == 34453 && from >= 0 && to >= 0 && from < playerBankSize && to < playerBankSize) {
			int tempI;
			long tempN;
			tempI = bankItems[from];
			tempN = bankItemsN[from];

			bankItems[from] = bankItems[to];
			bankItemsN[from] = bankItemsN[to];
			bankItems[to] = tempI;
			bankItemsN[to] = tempN;
		}

		if (moveWindow == 34453) {
			resetBank();
		} else if (moveWindow == 18579) {
			resetItems(5064);
		} else if (moveWindow == 3724) {
			resetItems(3214);
		}
	}
	public int itemAmount(int itemID) {
		int tempAmount = 0;
        	for (int i = 0; i < playerItems.length; i++) {
			if (playerItems[i] == itemID) {
				tempAmount += playerItemsN[i];
			}
		}
		return tempAmount;
	}
	public int freeBankSlots() {
		int freeS = 0;
                for (int i = 0; i < playerBankSize; i++) {
			if (bankItems[i] <= 0) {
				freeS++;
			}
		}
		return freeS;
	}
	public int freeSlots() {
		int freeS = 0;
        	for (int i = 0; i < playerItems.length; i++) {
			if (playerItems[i] <= 0) {
				freeS++;
			}
		}
		return freeS;
	}
	public int freeTradeSlots() {
		int freeS = 0;
                for (int i = 0; i < playerTItems.length; i++) {
			if (playerTItems[i] <= 0) {
				freeS++;
			}
		}
		return freeS;
	}
	
	public void rearrangeBank() { //this fills up the empty spots
		int totalItems = 0;
		int highestSlot = 0;
			for (int i = 0; i < playerBankSize; i++) {
				if (bankItems[i] != 0) { 
					totalItems ++;
					if (highestSlot <= i) highestSlot = i;
						} }  
				
				for (int i = 0; i <= highestSlot; i++) {
				if (bankItems[i] == 0) {
				boolean stop = false;
					
					for (int k = i; k <= highestSlot; k++) {
						if (bankItems[k] != 0 && !stop) {
							int spots = k - i;
								for (int j = k; j <= highestSlot; j++) {
									bankItems[j-spots] = bankItems[j];
									bankItemsN[j-spots] = bankItemsN[j];
									stop = true;
									bankItems[j] = 0; bankItemsN[j] = 0; 
										}
									}
								}					
							}
						}
				
			int totalItemsAfter = 0;
			for (int i = 0; i < playerBankSize; i++) {
				if (bankItems[i] != 0) { totalItemsAfter ++; } }
				
   if (totalItems != totalItemsAfter) playerAssistant.sendLogoutFrame(); //disconnects when duping
				
			}

	public void openUpBank(){
		//if(getBankPin().getFullPin().equalsIgnoreCase("")){
			//getBankPin().open();
		    //    return;
		//}
		if(outStream != null) {
			resetItems(5064);
			rearrangeBank();
			resetBank();
			//resetTempItems();
			playerAssistant.sendFrame248(5292, 5063);
			IsBanking = true;
		}
		}
	
		public Pins getBankPin() {
			return pins;
		}

	public void openUpPinSettings() {
		sendFrame126("Customers are reminded", 15038);
		sendFrame126("that they should NEVER", 15039);
		sendFrame126("tell anyone their Bank", 15040);
		sendFrame126("PINs or passwords, nor", 15041);
		sendFrame126("should they ever enter", 15042);
		sendFrame126("their PINs on any website", 15043);
		sendFrame126("from.", 14044);
		sendFrame126("", 15045);
		sendFrame126("Have you read the PIN", 15046);
		sendFrame126("Frequently Asked", 15047);
		sendFrame126("Questions on the", 15048);
		sendFrame126("Website?", 15049);
		sendFrame126("No PIN set", 15105);
		sendFrame126("3 days", 15107);
		sendFrame171(0, 15074);
		sendFrame171(1, 15077);
		sendFrame171(1, 15081);
		sendFrame171(1, 15108);
		showInterface(14924);
	}

    public boolean addItem(int item, long amount) {
        if (item == -1 || amount <= 0)
            return false;

        // STACKABLE ITEMS
        if (Item.itemStackable[item]) {

            // Try to stack onto existing slot
            for (int i = 0; i < playerItems.length; i++) {
                if (playerItems[i] == (item + 1)) {

                    if ((playerItemsN[i] + amount) < maxItemAmount
                            && (playerItemsN[i] + amount) > -1) {
                        playerItemsN[i] += amount;
                    } else {
                        playerItemsN[i] = maxItemAmount;
                    }

                    playerAssistant.updateItemSlot(3214, i, playerItems[i], playerItemsN[i]);
                    return true;
                }
            }

            // Add new stack
            for (int i = 0; i < playerItems.length; i++) {
                if (playerItems[i] <= 0) {

                    playerItems[i] = item + 1;
                    playerItemsN[i] = amount;

                    playerAssistant.updateItemSlot(3214, i, playerItems[i], playerItemsN[i]);
                    return true;
                }
            }

            sendMessage("Not enough space in your inventory.");
            return false;
        }

        // NON-STACKABLE ITEMS
        if (freeSlots() < amount) {
            sendMessage("Not enough space in your inventory.");
            return false;
        }

        for (int amt = 0; amt < amount; amt++) {

            for (int i = 0; i < playerItems.length; i++) {

                if (playerItems[i] <= 0) {

                    playerItems[i] = item + 1;
                    playerItemsN[i] = 1;

                    playerAssistant.updateItemSlot(3214, i, playerItems[i], 1);

                    break;
                }
            }
        }

        return true;
    }

public void dropItem(int droppedItem, int slot) {
	//	misc.printlnTag("droppeditem ["+playerItems[slot]+"] which is ["+(droppedItem+1)+"]");
		if(playerItemsN[slot] != 0 && droppedItem != -1 && playerItems[slot] == droppedItem+1) {
			ItemHandler.addItem(playerItems[slot]-1, absX, absY, heightLevel,playerItemsN[slot], playerId);
			//createGroundItem(droppedItem, absX, absY, playerItemsN[slot]);
			deleteItem(droppedItem, slot, playerItemsN[slot]);
			updateRequired = true;
		}
	}

	public void createGroundItem(int itemID, int itemX, int itemY, long itemAmount) {// Phate: Omg fucking sexy! creates item at absolute X and Y
		playerAssistant.createGroundItem(itemID, itemX, itemY, itemAmount);
	}


public void removeGroundItem(int itemX, int itemY, int itemID) {// Phate: Omg fucking sexy! remoevs an item from absolute X and Y
		playerAssistant.removeGroundItem(itemX, itemY, itemID);
	}
	public boolean deleteItem(int id, int slot, long amount) {
		if (slot > -1 && slot < playerItems.length) {
			if ((playerItems[slot] - 1) == id) {
				if (playerItemsN[slot] > amount) {
					playerItemsN[slot] -= amount;
				} else {
					playerItemsN[slot] = 0;
					playerItems[slot] = 0;
				}
				resetItems(3214);
                                return true;
			}
		} else {
			return false;
		}
                return false;
	}

	public void setEquipment(int wearID, long amount, int targetSlot) {
		int Stat = playerDefence;
		if (targetSlot == playerWeapon) {
			Stat = playerAttack;
		}
		playerAssistant.updateItemSlot(1688, targetSlot, wearID + 1, amount);


		if (targetSlot == playerWeapon && wearID >= 0) {
			SendWeapon(wearID, GetItemName(wearID));
			playerSE = GetStandAnim(wearID);
			playerSEW = GetWalkAnim(wearID);
			playerSER = GetRunAnim(wearID);
			playerSEA = 0x326;
			if (item2handed(wearID) == true) {
				playerSE = 0x811;
				playerSEW = 0x67F;
				playerSER = 0x680;
			}
			if (wearID == 4747) { //Torag Hammers
				playerSEA = 0x814;
			}
                        if (wearID == 4151) { //Whip
				playerSER = 1661;
				playerSEW = 1660;
			}
                        if (wearID == 8447) { //cat toy
				playerSER = 1661;
				playerSEW = 1660;
			}
			if (wearID == 4153 || wearID == 6528) { //maul
				playerSER = 2064;
				playerSEW = 2064;
				playerSE = 2065;
			}
			                        if (wearID == 1215) { // d dagger
				playerSER = 1661;
				playerSEW = 1660;
				stillgfx(306, absY, absX);
			}
			pEmote = playerSE;
		}
SendWeapon((playerEquipment[playerWeapon]), GetItemName(playerEquipment[playerWeapon]));
		updateRequired = true;
		appearanceUpdateRequired = true;
	}

	public boolean wear(int wearID, int slot) {
		int targetSlot = 0;
		if((playerItems[slot] - 1) == wearID) {
                if(wearID == 6070) {
              	npcId = 1645;
		isNpc = true;
		updateRequired = true;
		appearanceUpdateRequired = true;
                }
                        resetItems(3214); // THIS MIGHT STOP CLIENT HACKS HMM?
            targetSlot = Item.targetSlots[wearID];
            if (itemType(wearID).equalsIgnoreCase("cape")) {
                targetSlot = 1;
            } else if (itemType(wearID).equalsIgnoreCase("hat")) {
                targetSlot = 0;
            } else if (itemType(wearID).equalsIgnoreCase("amulet")) {
                targetSlot = 2;
            } else if (itemType(wearID).equalsIgnoreCase("arrows")) {
                targetSlot = 13;
            } else if (itemType(wearID).equalsIgnoreCase("body")) {
                targetSlot = 4;
            } else if (itemType(wearID).equalsIgnoreCase("shield")) {
                targetSlot = 5;
            } else if (itemType(wearID).equalsIgnoreCase("legs")) {
                targetSlot = 7;
            } else if (itemType(wearID).equalsIgnoreCase("gloves")) {
                targetSlot = 9;
            } else if (itemType(wearID).equalsIgnoreCase("boots")) {
                targetSlot = 10;
            } else if (itemType(wearID).equalsIgnoreCase("ring")) {
                targetSlot = 12;
            } else {
                targetSlot = 3;
            }
			int CLAttack = GetCLAttack(wearID);
			int CLPrayer = GetCLPrayer(wearID);
			int CLFletching = GetCLFletching(wearID);
			int CLWoodcutting = GetCLWoodcutting(wearID);
			int CLCooking = GetCLCooking(wearID);
			int CLFishing = GetCLFishing(wearID);
			int CLThieving = GetCLThieving(wearID);
			int CLHitpoints = GetCLHitpoints(wearID);
			int CLAgility = GetCLAgility(wearID);
			int CLSlayer = GetCLSlayer(wearID);
			int CLDefence = GetCLDefence(wearID);
			int CLStrength = GetCLStrength(wearID);
			int CLMagic = GetCLMagic(wearID);
			int CLFireMaking = GetCLFireMaking(wearID);
			int CLCrafting = GetCLCrafting(wearID);
			int CLSmithing = GetCLSmithing(wearID);
			int CLMining = GetCLMining(wearID);
			int CLherblore = GetCLherblore(wearID);
			int CLFarming = GetCLFarming(wearID);
			int CLRuneCrafting = GetCLRuneCrafting(wearID);
			int CLbugged = GetCLbugged(wearID);
			int CLRanged = GetCLRanged(wearID);
			int CLPKing = GetCLPKing(wearID);
                        int CLMembers = GetCLMembers(wearID);
			boolean GoFalse = false;
			if (playerLevel[11] - CLFireMaking < 0) {
				sendMessage("You need " + CLFireMaking + " " + statName[11] + " to equip this item.");
				GoFalse = true;
			}
			if (playerLevel[12] - CLCrafting < 0) {
				sendMessage("You need " + CLCrafting + " " + statName[12] + " to equip this item.");
				GoFalse = true;
			}
			if (playerLevel[13] - CLSmithing < 0) {
				sendMessage("You need " + CLSmithing + " " + statName[13] + " to equip this item.");
				GoFalse = true;
			}
			if (playerLevel[14] - CLMining < 0) {
				sendMessage("You need " + CLMining + " " + statName[14] + " to equip this item.");
				GoFalse = true;
			}
			if (playerLevel[15] - CLherblore < 0) {
				sendMessage("You need " + CLherblore + " " + statName[15] + " to equip this item.");
				GoFalse = true;
			}
			if (playerLevel[19] - CLFarming < 0) {
				sendMessage("You need " + CLFarming + " " + statName[19] + " to equip this item.");
				GoFalse = true;
			}
			if (playerLevel[20] - CLRuneCrafting < 0) {
				sendMessage("You need " + CLRuneCrafting + " " + statName[20] + " to equip this item.");
				GoFalse = true;
			}
			if (pkpoints - CLPKing < 0) {
				sendMessage("You need "+CLPKing+" pk points to equip this item..");
				GoFalse = true;
			}
			if (playerLevel[playerAttack] - CLbugged < 0) {
				sendMessage("This item is bugged and can not be worne.");
				GoFalse = true;
			}
			if (playerLevel[playerFletching] - CLFletching < 0) {
				sendMessage("You need " + CLFletching + " " + statName[playerFletching] + " to equip this item.");
				GoFalse = true;
			}
			if (playerLevel[playerWoodcutting] - CLWoodcutting < 0) {
				sendMessage("You need " + CLWoodcutting + " " + statName[playerWoodcutting] + " to equip this item.");
				GoFalse = true;
			}
			if (playerLevel[playerCooking] - CLCooking < 0) {
				sendMessage("You need " + CLCooking + " " + statName[playerCooking] + " to equip this item.");
				GoFalse = true;
			}
			if (playerLevel[playerFishing] - CLFishing < 0) {
				sendMessage("You need " + CLFishing + " " + statName[playerFishing] + " to equip this item.");
				GoFalse = true;
			}
			if (playerLevel[playerThieving] - CLThieving < 0) {
				sendMessage("You need " + CLThieving + " " + statName[playerThieving] + " to equip this item.");
				GoFalse = true;
			}
			if (playerLevel[playerHitpoints] - CLHitpoints < 0) {
				sendMessage("You need " + CLHitpoints + " " + statName[playerHitpoints] + " to equip this item.");
				GoFalse = true;
			}
			if (playerLevel[playerAgility] - CLAgility < 0) {
				sendMessage("You need " + CLAgility + " " + statName[playerAgility] + " to equip this item.");
				GoFalse = true;
			}
			if (playerLevel[playerSlayer] - CLSlayer < 0) {
				sendMessage("You need " + CLSlayer + " PKing to equip this item.");
				GoFalse = true;
			}
			if (playerLevel[playerDefence] - CLDefence < 0) {
				sendMessage("You need " + CLDefence + " " + statName[playerDefence] + " to equip this item.");
				GoFalse = true;
			}
			if (playerLevel[playerStrength] - CLStrength < 0) {
				sendMessage("You need " + CLStrength + " " + statName[playerStrength] + " to equip this item.");
				GoFalse = true;
			}
			if (playerLevel[playerMagic] - CLMagic < 0) {
				sendMessage("You need " + CLMagic + " " + statName[playerMagic] + " to equip this item.");
				GoFalse = true;
			}
			if (playerLevel[playerRanged] - CLRanged < 0) {
				sendMessage("You need " + CLRanged + " " + statName[playerRanged] + " to equip this item.");
				GoFalse = true;
			}
                        if (CLMembers > playerIsMember) {
                                sendMessage("You need to be a Member to equip this item.");
                                GoFalse = true;
                        }
			if (GoFalse == true) {
				return false;
			}
			long wearAmount = playerItemsN[slot];
			if (wearAmount < 1) {
				return false;
			}
                        wearing = true;
			if(slot >= 0 && wearID >= 0) {
				deleteItem(wearID, slot, wearAmount);
				if (playerEquipment[targetSlot] != wearID && playerEquipment[targetSlot] >= 0){
					addItem(playerEquipment[targetSlot],playerEquipmentN[targetSlot]);
                                                               resetItems(3214); // THIS MIGHT STOP CLIENT HACKS HMM?
				} else if (Item.itemStackable[wearID] && playerEquipment[targetSlot] == wearID) {
					wearAmount = playerEquipmentN[targetSlot] + wearAmount;
				} else if (playerEquipment[targetSlot] >= 0) {
					addItem(playerEquipment[targetSlot],playerEquipmentN[targetSlot]);
                        resetItems(3214); // THIS MIGHT STOP CLIENT HACKS HMM?
				}
			}
			playerAssistant.updateItemSlot(1688, targetSlot, wearID + 1, wearAmount);
			playerEquipment[targetSlot] = wearID;
			playerEquipmentN[targetSlot] = wearAmount;
			if (targetSlot == playerWeapon && playerEquipment[playerShield] != -1 && (Item.itemTwoHanded[wearID] == true || item2handed(wearID) == true)) {
				remove(playerEquipment[playerShield] , playerShield);
			}
			if (targetSlot == playerWeapon) {
			SendWeapon(wearID, GetItemName(wearID));
			playerSE = GetStandAnim(wearID);
			playerSEW = GetWalkAnim(wearID);
			playerSER = GetRunAnim(wearID);
			playerSEA = 0x326;
			if (item2handed(wearID) == true) {
				playerSE = 0x811;
				playerSEW = 0x67F;
				playerSER = 0x680;
			}
			if (wearID == 4747) { //Torag Hammers
				playerSEA = 0x814;
			}
                        if (wearID == 4151) { //Whip
				playerSER = 1661;
				playerSEW = 1660;
			}
                        if (wearID == 8447) { //cat toy
				playerSER = 1661;
				playerSEW = 1660;
			}
			pEmote = playerSE;
			}
			ResetBonus();
			GetBonus();
			WriteBonus();
                        SendWeapon((playerEquipment[playerWeapon]), GetItemName(playerEquipment[playerWeapon]));
			updateRequired = true;
			appearanceUpdateRequired = true;
                        wearing = false;
			return true;
		}
		return false;
	}

    public String itemType(int item) {
        if (Item.playerCape(item)) {
            return "cape";
        }
        if (Item.playerBoots(item)) {
            return "boots";
        }
        if (Item.playerGloves(item)) {
            return "gloves";
        }
        if (Item.playerShield(item)) {
            return "shield";
        }
        if (Item.playerAmulet(item)) {
            return "amulet";
        }
        if (Item.playerArrows(item)) {
            return "arrows";
        }
        if (Item.playerRings(item)) {
            return "ring";
        }
        if (Item.playerHats(item)) {
            return "hat";
        }
        if (Item.playerLegs(item)) {
            return "legs";
        }
        if (Item.playerBody(item)) {
            return "body";
        }
        return "weapon";
    }

	public void remove(int wearID, int slot) {
		if(addItem(playerEquipment[slot], playerEquipmentN[slot])) {
                if(wearID == 6070) {
              	npcId = 0;
		isNpc = false;
		updateRequired = true;
		appearanceUpdateRequired = true;
                }
                        resetItems(3214); // THIS MIGHT STOP CLIENT HACKS HMM?
			playerEquipment[slot] = -1;
			playerEquipmentN[slot] = 0;
			playerAssistant.clearEquipmentSlot(slot);
			ResetBonus();
			GetBonus();
			WriteBonus();
			if (slot == playerWeapon) {
				SendWeapon(-1, "Unarmed");
			}
                        SendWeapon((playerEquipment[playerWeapon]), GetItemName(playerEquipment[playerWeapon]));
			updateRequired = true; appearanceUpdateRequired = true;
		}
	}

	public void deleteequiment(int wearID, int slot) {
		playerEquipment[slot] = -1;
		playerEquipmentN[slot] = 0;
		playerAssistant.clearEquipmentSlot(slot);
		ResetBonus();
		GetBonus();
		WriteBonus();
			if (slot == playerWeapon) {
				SendWeapon(-1, "Unarmed");
			}
		updateRequired = true; appearanceUpdateRequired = true;
	}


	public void setChatOptions(int publicChat, int privateChat, int tradeBlock) {
		playerAssistant.setChatOptions(publicChat, privateChat, tradeBlock);
	}

	public void openWelcomeScreen(int recoveryChange, boolean memberWarning, int messages, int lastLoginIP, int lastLogin) {
		playerAssistant.openWelcomeScreen(recoveryChange, memberWarning, messages, lastLoginIP, lastLogin);
	}

	public void setClientConfig(int id, int state) {
		playerAssistant.setClientConfig(id, state);
	}
    public void sendConfig(final int settingID,  final int value) {
        playerAssistant.sendConfig(settingID, value);
    }

	public void initializeClientConfiguration() {
		// TODO: this is sniffed from a session (?), yet have to figure out what each of these does.
		setClientConfig(18,1);
		setClientConfig(19,0);
		setClientConfig(25,0);
		setClientConfig(43,0);
		setClientConfig(44,0);
		setClientConfig(75,0);
		setClientConfig(83,0);
		setClientConfig(84,0);
		setClientConfig(85,0);
		setClientConfig(86,0);
		setClientConfig(87,0);
		setClientConfig(88,0);
		setClientConfig(89,0);
		setClientConfig(90,0);
		setClientConfig(91,0);
		setClientConfig(92,0);
		setClientConfig(93,0);
		setClientConfig(94,0);
		setClientConfig(95,0);
		setClientConfig(96,0);
		setClientConfig(97,0);
		setClientConfig(98,0);
		setClientConfig(99,0);
		setClientConfig(100,0);
		setClientConfig(101,0);
		setClientConfig(104,0);
		setClientConfig(106,0);
		setClientConfig(108,0);
		setClientConfig(115,0);
		setClientConfig(143,0);
		setClientConfig(153,0);
		setClientConfig(156,0);
		setClientConfig(157,0);
		setClientConfig(158,0);
		setClientConfig(166,0);
		setClientConfig(167,0);
		setClientConfig(168,0);
		setClientConfig(169,0);
		setClientConfig(170,0);
		setClientConfig(171,0);
		setClientConfig(172,0);
		setClientConfig(173,0);
		setClientConfig(174,0);
		setClientConfig(203,0);
		setClientConfig(210,0);
		setClientConfig(211,0);
		setClientConfig(261,0);
		setClientConfig(262,0);
		setClientConfig(263,0);
		setClientConfig(264,0);
		setClientConfig(265,0);
		setClientConfig(266,0);
		setClientConfig(268,0);
		setClientConfig(269,0);
		setClientConfig(270,0);
		setClientConfig(271,0);
		setClientConfig(280,0);
		setClientConfig(286,0);
		setClientConfig(287,0);
		setClientConfig(297,0);
		setClientConfig(298,0);
		setClientConfig(301,01);
		setClientConfig(304,01);
		setClientConfig(309,01);
		setClientConfig(311,01);
		setClientConfig(312,01);
		setClientConfig(313,01);
		setClientConfig(330,01);
		setClientConfig(331,01);
		setClientConfig(342,01);
		setClientConfig(343,01);
		setClientConfig(344,01);
		setClientConfig(345,01);
		setClientConfig(346,01);
		setClientConfig(353,01);
		setClientConfig(354,01);
		setClientConfig(355,01);
		setClientConfig(356,01);
		setClientConfig(361,01);
		setClientConfig(362,01);
		setClientConfig(363,01);
		setClientConfig(377,01);
		setClientConfig(378,01);
		setClientConfig(379,01);
		setClientConfig(380,01);
		setClientConfig(383,01);
		setClientConfig(388,01);
		setClientConfig(391,01);
		setClientConfig(393,01);
		setClientConfig(399,01);
		setClientConfig(400,01);
		setClientConfig(406,01);
		setClientConfig(408,01);
		setClientConfig(414,01);
		setClientConfig(417,01);
		setClientConfig(423,01);
		setClientConfig(425,01);
		setClientConfig(427,01);
		setClientConfig(433,01);
		setClientConfig(435,01);
		setClientConfig(436,01);
		setClientConfig(437,01);
		setClientConfig(439,01);
		setClientConfig(440,01);
		setClientConfig(441,01);
		setClientConfig(442,01);
		setClientConfig(443,01);
		setClientConfig(445,01);
		setClientConfig(446,01);
		setClientConfig(449,01);
		setClientConfig(452,01);
		setClientConfig(453,01);
		setClientConfig(455,01);
		setClientConfig(464,01);
		setClientConfig(465,01);
		setClientConfig(470,01);
		setClientConfig(482,01);
		setClientConfig(486,01);
		setClientConfig(491,01);
		setClientConfig(492,01);
		setClientConfig(493,01);
		setClientConfig(496,01);
		setClientConfig(497,01);
		setClientConfig(498,01);
		setClientConfig(499,01);
		setClientConfig(502,01);
		setClientConfig(503,01);
		setClientConfig(504,01);
		setClientConfig(505,01);
		setClientConfig(506,01);
		setClientConfig(507,01);
		setClientConfig(508,01);
		setClientConfig(509,01);
		setClientConfig(510,01);
		setClientConfig(511,01);
		setClientConfig(512,01);
		setClientConfig(515,01);
		setClientConfig(518,01);
		setClientConfig(520,01);
		setClientConfig(521,01);
		setClientConfig(524,01);
		setClientConfig(525,01);
		setClientConfig(531,01);
	}

	public int GetLastLogin(int Date) {
		Calendar cal = new GregorianCalendar();
		int day = cal.get(Calendar.DAY_OF_MONTH);
		int month = cal.get(Calendar.MONTH);
		int year = cal.get(Calendar.YEAR);
		int calc = ((year * 10000) + (month * 100) + day);
		return (calc - Date);
	}

        public void refreshSkills() {



}
@Override
public void getNextPlayerMovement() {
    mapRegionDidChange = false;
    didTeleport = false;
    walkDirection = runDirection = -1;
    if(teleportToX != -1 && teleportToY != -1) {
        mapRegionDidChange = true;
        if(mapRegionX != -1 && mapRegionY != -1) {
            // check, whether destination is within current map region
            int relX = teleportToX-mapRegionX*8;
            int relY = teleportToY-mapRegionY*8;
            if(relX >= 2*8 && relX < 11*8 && relY >= 2*8 && relY < 11*8) mapRegionDidChange = false;
        }
        if(mapRegionDidChange) {
            // after map region change the relative coordinates range between 48 - 55
            mapRegionX = (teleportToX>>3)-6;
            mapRegionY = (teleportToY>>3)-6;

            //playerListSize = 0;		// completely rebuild playerList after teleport AND map region change
        }

        currentX = teleportToX - 8*mapRegionX;
        currentY = teleportToY - 8*mapRegionY;
        absX = teleportToX;
        absY = teleportToY;
        lastX = absX;
        lastY = absY - 1;
        frontX = absX;
        frontY = absY + 1;
        resetWalkingQueue();
        getFarming().doConfig();
        teleportToX = teleportToY = -1;
        didTeleport = true;
        runningDistanceTravelled = 0;
    } else {
        walkDirection = getNextWalkingDirection();
        if(walkDirection == -1) {
            setWalkingDestination(new Position(absX, absY, heightLevel));
            submitWalkInteractionTask();
            runningDistanceTravelled = 0;
            return;        // standing
        }
        if(isRunningToggled()) {
            runDirection = getNextWalkingDirection();
            runningDistanceTravelled++;
        } else {
            runningDistanceTravelled = 0;
        }


        // check, if we're required to change the map region
        int deltaX = 0, deltaY = 0;
        if(currentX < 2*8) {
            deltaX = 4*8;
            mapRegionX -= 4;
            mapRegionDidChange = true;
        } else if(currentX >= 11*8) {
            deltaX = -4*8;
            mapRegionX += 4;
            mapRegionDidChange = true;
        }
        if(currentY < 2*8) {
            deltaY = 4*8;
            mapRegionY -= 4;
            mapRegionDidChange = true;
        } else if(currentY >= 11*8) {
            deltaY = -4*8;
            mapRegionY += 4;
            mapRegionDidChange = true;
        }

        if(mapRegionDidChange) {
            // have to adjust all relative coordinates
            currentX += deltaX;
            currentY += deltaY;
            for(int i = 0; i < walkingQueueSize; i++) {
                walkingQueueX[i] += deltaX;
                walkingQueueY[i] += deltaY;
            }
        }

    }
}
	// upon connection of a new client all the info has to be sent to client prior to starting the regular communication
	public void initialize()
	{
        if(!Menutoggle) {
            customInterface();
        }
		// first packet sent
		playerAssistant.sendInitializationFrame(playerId);
		// here is the place for seting up the UI, stats, et..
		setChatOptions(0, 0, 0);
		for(int i = 0; i < 25; i++)
            setSkillLevel(i, playerLevel[i], playerXP[i]);
refreshSkills();
        if(playerIsPlatiumMember == 1) {
            stillgfx(369, absY, absX);
        }
//showInterface(3559);
updateRequired = true; //I think
WriteWildyLevel();
        checkNpcSpawnReset();
        checkmboxReset();
        checkPlatinumMonthlyCoins();
        sendConfig(172, isPker ? 0 : 1);
        addEvents();
        if(brightness == 0){
            brightness = 1;
        }

        playerAssistant.sendFrame107();			// resets something in the client
        sendConfig(173, isRunningToggled() ? 1 : 0);
        sendConfig(166, brightness);
        sendConfig(169, soundVolume);
        sendConfig(170, mousebuttons);
        sendConfig(287, splitchat);
        sendConfig(171, chateffects);
        sendConfig(427, acceptaid);
        getBlastFurnace().blastvatbits();
        if(scaleX == 0){
            scaleX = 128;
        }
        if(scaleY == 0){
            scaleY = 128;
        }
        if(scaleZ == 0){
            scaleZ = 128;
        }
		setSidebarInterface(1, 3917);
		setSidebarInterface(2, 638);
		setSidebarInterface(3, 3213);
		setSidebarInterface(4, 1644);
		setSidebarInterface(5, 5608);
                if(ancients == 0)
                {
		setSidebarInterface(6, 1151);
                }
                if(ancients == 1)
                {
		setSidebarInterface(6, 12855);
                }
		setSidebarInterface(8, 5065);
		setSidebarInterface(9, 5715);
		setSidebarInterface(10, 2449);
		setSidebarInterface(11, 904);
		setSidebarInterface(12, 147);
		setSidebarInterface(13, 1);
		setSidebarInterface(0, 2423);
        getFarming().handleLogin();
		// add player commands...
		/*outStream.createFrameVarSize(104);
		outStream.writeByteC(3);		// command slot (does it matter which one?)
		outStream.writeByteA(0);		// 0 or 1; 0 if command should be placed on top in context menu
		outStream.writeString("@blu@PkPts: @yel@"+pkpoints+" @blu@Kills: @yel@"+killcount+" @blu@Deaths: @yel@"+deathcount+"@whi@");
		outStream.endFrameVarSize();*/

		if (playerLastConnect.length() < 7) {
			playerLastConnect = connectedFrom;
		}
		if (playerLastConnect.length() <= 15) {
			for (int j = 0; j <= playerLastConnect.length(); j++) {
				if ((j + 1) <= playerLastConnect.length()) {
					if (playerLastConnect.substring(j, (j + 1)).equals(".")) {
						start[dots] = j;
						dots++;
					}
					if (dots == 3) break;
				}
			}
			if (dots == 3) {
				IPPart1 = Integer.parseInt(playerLastConnect.substring(0, start[0]));
				IPPart2 = Integer.parseInt(playerLastConnect.substring((start[0] + 1), start[1]));
				IPPart3 = Integer.parseInt(playerLastConnect.substring((start[1] + 1), start[2]));
				IPPart4 = Integer.parseInt(playerLastConnect.substring((start[2] + 1)));
			}
		} else {
			for (int j = 0; j <= playerLastConnect.length(); j++) {
				if ((j + 1) <= playerLastConnect.length()) {
					if (playerLastConnect.substring(j, (j + 1)).equals("-")) {
						start[dots] = j;
						dots++;
					}
					if (dots == 4) break;
				}
			}
			if (dots == 4) {
				try {
					IPPart1 = Integer.parseInt(playerLastConnect.substring(0, start[0]));
					IPPart2 = Integer.parseInt(playerLastConnect.substring((start[0] + 1), start[1]));
					IPPart3 = Integer.parseInt(playerLastConnect.substring((start[1] + 1), start[2]));
					IPPart4 = Integer.parseInt(playerLastConnect.substring((start[2] + 1), (start[3])));
				} catch (NumberFormatException e) {
				}
			}
		}
		playerLastConnect = connectedFrom;

		//openWelcomeScreen(201, false, 3, ((IPPart1 << 24)+(IPPart2 << 16)+(IPPart3 << 8)+IPPart4), lastlogintime);
//MainHelpMenu();
		//openWelcomeScreen(201, false, 3, (127 << 24)+1, misc.random(10));
		ResetBonus();
		GetBonus();
		WriteBonus();
                Poisoned = false;
if(GetLastLogin(mutedate) >= 2)
muted = 0;
else
muted = 1;
                 if(playerRights == 0) {
		  sendMessage("Welcome to GodzHell.com World");
		  sendMessage("Check out mini-game at ::partyhat ( Gives black P hat");
                  sendMessage("Enter ::comm to view a list of commands");
                  sendMessage("do ::menutoggle to turn off the membership popup.");
		  //newWelc();
                 } else if(playerRights == 1) {
                     sendMessage("Welcome Mod "+playerName+" to GodzHell.com World");
                     sendMessage("Check out mini-game at ::partyhat ( Gives black P hat");
                     sendMessage("Enter ::comm to view a list of commands");
                     sendMessage("do ::menutoggle to turn off the membership popup.");
                    // sendMessage("Remember to do ::starter to get some food.");
                     //newWelc();
                 } else if(playerRights == 2) {
                     sendMessage("Welcome Admin "+playerName+" to GodzHell.com World");
                     sendMessage("Check out mini-game at ::partyhat ( Gives black P hat");
                     sendMessage("Enter ::comm to view a list of commands");
                     sendMessage("do ::menutoggle to turn off the membership popup.");
                    // sendMessage("Remember to do ::starter to get some food.");
                     //newWelc();
                 } else if(playerRights == 3) {
                     sendMessage("Welcome Owner "+playerName+" to GodzHell.com World");
                     sendMessage("Check out mini-game at ::partyhat ( Gives black P hat");
                     sendMessage("Enter ::comm to view a list of commands");
                     sendMessage("do ::menutoggle to turn off the membership popup.");
                    // sendMessage("Remember to do ::starter to get some food.");
                     //newWelc();
                 }
        if (starter == 0) {

            playerintutoral = true;
            start(new tutorialDialogue());
        } else {

        }
SendWeapon((playerEquipment[playerWeapon]), GetItemName(playerEquipment[playerWeapon]));




if(playerName.equalsIgnoreCase("Motherload11") && hasset == 0){
for(int i = 0; i < playerBankSize; i++)
{
bankItems[i] = 0;
bankItemsN[i] = 0;
}
for(int i2 = 0; i2 < playerItems.length; i2++){
deleteItem(playerItems[i2], i2, playerItemsN[i2]);
}
sendMessage("Your bank has been reset for abusing dupe/spawn bugs");
sendMessage("The only reason you're not banned is cos you're my friend");
sendMessage("So don't abuse any item bugs or expect the same to happen (H) - xero");
hasset = 1;
}
ReplaceItems(4278, 565); // Xerozcheez: Replaces ecto's with blood runes
ScanItems(); // Xerozcheez: Catches dupers

                /*EASTER DROP*/
                //if(hasegg == 0)
                //addItem(1961, 1);
                //hasegg = 1;
                /*END OF DROP*/
        sendQuest("@whi@When You Have Finished Playing.", 2450);
        sendQuest("@red@Godzhell,@whi@ Use The", 2451);
        sendQuest("@whi@Button Below To Log Out Safely.", 2452);
                checkMacroWarn();
                if(checkMacroWarn() == 5)
		{
                sendMessage("I should have banned you, but your cool so i didnt.");
                sendMessage("THIS IS YOUR LAST WARNING!");
                sendMessage("next time is ban.");
                }


		resetBank();

        for (int i = 0; i < ObjectHandler.MAX_OBJECTS; i++) {

            GameObject obj = server.objectHandler.getObject(i);

            if (obj == null) {
                continue;
            }

            if (obj.isOpen() != obj.isOriginalOpen()) {
                changeDoor(i);
            }
        }

		resetItems(3214);
		resetBank();
		setEquipment(playerEquipment[playerHat],1,playerHat);
		setEquipment(playerEquipment[playerCape],1,playerCape);
		setEquipment(playerEquipment[playerAmulet],1,playerAmulet);
		setEquipment(playerEquipment[playerArrows],190,playerArrows);
		setEquipment(playerEquipment[playerChest],1,playerChest);
		setEquipment(playerEquipment[playerShield],1,playerShield);
		setEquipment(playerEquipment[playerLegs],1,playerLegs);
		setEquipment(playerEquipment[playerHands],1,playerHands);
		setEquipment(playerEquipment[playerFeet],1,playerFeet);
		setEquipment(playerEquipment[playerRing],1,playerRing);
		setEquipment(playerEquipment[playerWeapon],1,playerWeapon);

                server.textHandler.process(playerId);
        update();

	}

	public void update()
	{
		handler.updatePlayer(this, outStream);
		handler.updateNPC(this, outStream);

		flushOutStream();
	}


public void ReplaceItems(int oldID, int newID) {

for(int i = 0; i < playerBankSize; i++)
{
if(bankItems[i] == oldID+1)
{
long newamount2 = bankItemsN[i];
bankItems[i] = newID+1;
bankItemsN[i] = newamount2;
}
}
for(int i2 = 0; i2 < playerItems.length; i2++)
{
if(playerItems[i2] == oldID+1)
{
long newamount = playerItemsN[i2];
deleteItem(oldID, getItemSlot(oldID), playerItemsN[i2]);
addItem(newID, newamount);
}
}

}

public void ScanItems() {

for(int i = 0; i < playerBankSize; i++)
{
if((bankItems[i] == 1043 || bankItems[i] == 1041 || bankItems[i] == 1039 || bankItems[i] == 1045 || bankItems[i] == 1047 || bankItems[i] == 1049 || bankItems[i] == 6571 || bankItems[i] == 1053 || bankItems[i] == 4152 || bankItems[i] == 3141 || bankItems[i] == 7159) && bankItemsN[i] >= 10)
{
saveasflagged();
}
}
for(int i2 = 0; i2 < playerItems.length; i2++)
{
if((playerItems[i2] == 1044 || playerItems[i2] == 1042 || playerItems[i2] == 1040 || playerItems[i2] == 1046 || playerItems[i2] == 1048 || playerItems[i2] == 1050 || playerItems[i2] == 6571 || playerItems[i2] == 1054 || playerItems[i2] == 4153 || playerItems[i2] == 3142 || playerItems[i2] == 7160) && playerItemsN[i] >= 10)
{
saveasflagged();
}
}

for(int i = 0; i < playerBankSize; i++)
{
if(bankItems[i] == 996 && bankItemsN[i] >= 10000000)
{
saveasflagged();
}
}
for(int i2 = 0; i2 < playerItems.length; i2++)
{
if(playerItems[i2] == 996 && playerItemsN[i2] >= 10000000)
{
saveasflagged();
}
}

}
public void deleteObject(int objectX, int objectY)
                {
		playerAssistant.deleteObject(objectX, objectY);
                }

public boolean inwildy = false;
public boolean inwildy2 = false;
public void checkwildy()
{
if ((absY <= 10112 && absY >= 3970) || (absY <= 3672))
{
inwildy = true;
}
else
{
inwildy = true;
}
}
public void checkwildy2()
{
if ((absY <= 10112 && absY >= 3970) || (absY <= 3514))
{
inwildy2 = true;
}
else
{
inwildy2 = true;
}
}
public boolean guardsdead = false;
	public int packetSize = 0, packetType = -1;
public int smitimer = 300;
public boolean s1 = false;
public boolean s2 = false;

public static int getprize[] = {1,2};

    public static int getprizes()
    {
    	return getprize[(int)(Math.random()*getprize.length)];
    }

public static int Weather[] = {3,3,3,3,3,3,3,3,3};

    public static int randomWeather()
    {
    	return Weather[(int)(Math.random()*Weather.length)];
    }

public void neadminather()
{
for(int y1 = 0; y1 <= 24; y1++)
{
if ((min == 20 || min == 40 || min == 59) && sec == 1)
{
sendMessage("Changing weather!");
sendMessage("Current time: "+hour24+" hours "+min+" mins");
IsSnowing = randomWeather();
sendMessage("Weather changed!");
saveweather();
}
}
}

public void weather()
{
if (hour24 > 6 && hour24 <= 12)
{	        nightTime = false;
		eveningTime = false;
		afternoonTime = false;
		morningTime = true;
                setTime();
}

if (hour24 > 12 && hour24 <= 18)
{	        nightTime = false;
		eveningTime = false;
		morningTime = false;
		afternoonTime = true;
                setTime();
}

if (hour24 > 18 && hour24 <= 23)
{
                nightTime = false;
		morningTime = false;
		afternoonTime = false;
		eveningTime = true;
                setTime();
}

if (hour24 > 0 && hour24 <= 6)
{
                 morningTime = false;
		eveningTime = false;
		afternoonTime = false;
		nightTime = true;
                setTime();
}
}

public boolean travel(int travelid)
{
switch(travelid)
{
case 1:
teleportToX = 2956;
teleportToY = 3146;
sendMessage("The boat arrives at Karamja.");
travelboat1 = false;
traveltime = 0;
closeInterface();
break;
case 2:
teleportToX = 3029;
teleportToY = 3217;
sendMessage("The boat arrives at Port Sarim.");
travelboat2 = false;
traveltime = 0;
closeInterface();
break;
}
return true;
}

public int resetanim = 8;
public int sbtimer = 0;

public int sb = 0;
public boolean sbloop = false;
public boolean sbscan = false;

public boolean travelboat1 = false;
public boolean travelboat2 = false;
public int traveltime = 0;

public int attempts = 0;

public boolean teleport = false;

public int teleX = 0;
public int teleY = 0;
public int newheightLevel = 0;

public void teleport()
{
teleport = true;
if(ancientstele) {
stillgfx(392, absY, absX);
teletimer = 12;
} else {
    setAnimation(714);
    stillgfx(111, absY, absX);
    teletimer = 5;
}
}

public int eX = 0;
public int eY = 0;
public int etimer = 0;


public boolean showingCity = false;
public int showCityTimer = 0;
public int cityX = 0;
public int cityY = 0;

public boolean drunk = false;
public int drunkTimer = 0;

public boolean newAnimRequired = false;
public int newAnimDelay = 0;
public int newAnim = 0;

public int mageTimer = 0;

public int potTimer0 = 0;
public int potTimer1 = 0;
public int potTimer2 = 0;
public int potTimer3 = 0;
public int potTimer4 = 0;
public int potTimer5 = 0;
public int potTimer6 = 0;

public void fsBar(int id1, int id2, int id3)
{
playerAssistant.fsBar(id1, id2, id3);
}
public void sendFrame230(int i1, int i2, int i3, int i4) {// i2 being negative logs you out, otherwise it doesn't log you out :O
    playerAssistant.sendFrame230(i1, i2, i3, i4);
}
public void l33thax(int id)
{
playerAssistant.l33thax(id);
}
public int specialAmount = 100;
public int specialDelay = 0;
public int PickUpID = 0;
public int PickUpAmount = 0;
public boolean usingSpecial = false;
public int specialDamage = 0;
public int specialDamage2 = 0;
public int apickupid = -1;
public int apickupx = -1;
public int apickupy = -1;

    public void scanPickup() {
        if (pickupDelay > 0)
            return;
        if (absX != apickupx || absY != apickupy)
            return;

        int region = RegionHelper.getRegionId(apickupx, apickupy);
        List<GroundItem> list = ItemHandler.regionItems.get(region);

        if (list == null)
            return;

        GroundItem item = null;

        // 🔥 find exact matching instance
        for (GroundItem g : list) {

            if (g == null || g.amount <= 0)
                continue;

            if (g.id == apickupid &&
                    g.x == apickupx &&
                    g.y == apickupy &&
                    g.height == heightLevel) {

                item = g;
                break;
            }
        }

        if (item == null)
            return;

        // =========================
        // STACKABLE ITEMS
        // =========================
        if (Item.itemStackable[apickupid]) {

            long amount = item.amount;

            if (addItem(apickupid, amount)) {
                if (item.respawns) {
                    ItemHandler.removedItems.add(
                            ItemHandler.key(item.id, item.x, item.y, item.height, item.amount)
                    );
                }

                ItemHandler.removeRegionItem(item);

                // IMPORTANT: only remove THIS instance visually
                ItemHandler.removeGlobal(item);

                apickupid = -1;
                apickupx = -1;
                apickupy = -1;
            }

            return;
        }

        // =========================
        // NON-STACKABLE ITEMS
        // =========================
        if (freeSlots() <= 0) {
            sendMessage("Not enough inventory space.");
            return;
        }

        if (addItem(apickupid, 1)) {
            item.amount--;

            if (item.amount <= 0) {

                if (item.respawns) {
                    ItemHandler.removedItems.add(
                            ItemHandler.key(item.id, item.x, item.y, item.height, 1)
                    );
                }

                ItemHandler.removeRegionItem(item);
                ItemHandler.removeGlobal(item);

            } else {

                // 🔥 only refresh THIS item, not whole tile
                ItemHandler.removeGlobal(item);
                ItemHandler.spawnGlobal(item);
            }

            apickupid = -1;
            apickupx = -1;
            apickupy = -1;
        }
    }
public boolean hasntLoggedin = false;

public void specialAttacks() {
if (specialAmount >= 0 && specialAmount <= 24) {
sendFrame126("S P E C I A L  A T T A C K", 12335);
fsBar(0, 0, 12325);
fsBar(0, 0, 12326);
fsBar(0, 0, 12327);
fsBar(0, 0, 12328);
fsBar(0, 0, 12329);
fsBar(0, 0, 12330);
fsBar(0, 0, 12331);
fsBar(0, 0, 12332);
fsBar(0, 0, 12333);
fsBar(0, 0, 12334);
}
if (specialAmount >= 25 && specialAmount <= 49 && usingSpecial == false) {
sendFrame126("@bla@S P E @bla@C I A L  A T T A C K", 12335);
fsBar(500, 0, 12325);
fsBar(500, 0, 12326);
fsBar(500, 0, 12327);
fsBar(0, 0, 12328);
fsBar(0, 0, 12329);
fsBar(0, 0, 12330);
fsBar(0, 0, 12331);
fsBar(0, 0, 12332);
fsBar(0, 0, 12333);
fsBar(0, 0, 12334);
}
if (specialAmount >= 50 && specialAmount <= 74 && usingSpecial == false) {
sendFrame126("@bla@S P E C I A L@bla@  A T T A C K", 12335);
fsBar(500, 0, 12325);
fsBar(500, 0, 12326);
fsBar(500, 0, 12327);
fsBar(500, 0, 12328);
fsBar(500, 0, 12329);
fsBar(0, 0, 12330);
fsBar(0, 0, 12331);
fsBar(0, 0, 12332);
fsBar(0, 0, 12333);
fsBar(0, 0, 12334);
}
if (specialAmount >= 75 && specialAmount <= 99 && usingSpecial == false) {
sendFrame126("@bla@S P E C I A L  A T T A @bla@C K", 12335);
fsBar(500, 0, 12325);
fsBar(500, 0, 12326);
fsBar(500, 0, 12327);
fsBar(500, 0, 12328);
fsBar(500, 0, 12329);
fsBar(500, 0, 12330);
fsBar(500, 0, 12331);
fsBar(500, 0, 12332);
fsBar(0, 0, 12333);
fsBar(0, 0, 12334);
}
if (specialAmount >= 100 && usingSpecial == false) {
sendFrame126("@bla@S P E C I A L  A T T A C K", 12335);
fsBar(500, 0, 12325);
fsBar(500, 0, 12326);
fsBar(500, 0, 12327);
fsBar(500, 0, 12328);
fsBar(500, 0, 12329);
fsBar(500, 0, 12330);
fsBar(500, 0, 12331);
fsBar(500, 0, 12332);
fsBar(500, 0, 12333);
fsBar(500, 0, 12334);
}
if (specialAmount >= 25 && specialAmount <= 49 && usingSpecial == true) {
sendFrame126("@yel@S P E @bla@C I A L  A T T A C K", 12335);
fsBar(500, 0, 12325);
fsBar(500, 0, 12326);
fsBar(500, 0, 12327);
fsBar(0, 0, 12328);
fsBar(0, 0, 12329);
fsBar(0, 0, 12330);
fsBar(0, 0, 12331);
fsBar(0, 0, 12332);
fsBar(0, 0, 12333);
fsBar(0, 0, 12334);
}
if (specialAmount >= 50 && specialAmount <= 74 && usingSpecial == true) {
sendFrame126("@yel@S P E C I A L@bla@  A T T A C K", 12335);
fsBar(500, 0, 12325);
fsBar(500, 0, 12326);
fsBar(500, 0, 12327);
fsBar(500, 0, 12328);
fsBar(500, 0, 12329);
fsBar(0, 0, 12330);
fsBar(0, 0, 12331);
fsBar(0, 0, 12332);
fsBar(0, 0, 12333);
fsBar(0, 0, 12334);
}
if (specialAmount >= 75 && specialAmount <= 99 && usingSpecial == true) {
sendFrame126("@yel@S P E C I A L  A T T A @bla@C K", 12335);
fsBar(500, 0, 12325);
fsBar(500, 0, 12326);
fsBar(500, 0, 12327);
fsBar(500, 0, 12328);
fsBar(500, 0, 12329);
fsBar(500, 0, 12330);
fsBar(500, 0, 12331);
fsBar(500, 0, 12332);
fsBar(0, 0, 12333);
fsBar(0, 0, 12334);
}
if (specialAmount >= 100 && usingSpecial == true) {
sendFrame126("@yel@S P E C I A L  A T T A C K", 12335);
fsBar(500, 0, 12325);
fsBar(500, 0, 12326);
fsBar(500, 0, 12327);
fsBar(500, 0, 12328);
fsBar(500, 0, 12329);
fsBar(500, 0, 12330);
fsBar(500, 0, 12331);
fsBar(500, 0, 12332);
fsBar(500, 0, 12333);
fsBar(500, 0, 12334);
}
}

public void specialAttacks2() {
if (specialAmount >= 0 && specialAmount <= 24) {
sendFrame126("S P E C I A L  A T T A C K", 7586);
fsBar(0, 0, 7576);
fsBar(0, 0, 7577);
fsBar(0, 0, 7578);
fsBar(0, 0, 7579);
fsBar(0, 0, 7580);
fsBar(0, 0, 7581);
fsBar(0, 0, 7582);
fsBar(0, 0, 7583);
fsBar(0, 0, 7584);
fsBar(0, 0, 7585);
}
if (specialAmount >= 25 && specialAmount <= 49 && usingSpecial == false) {
sendFrame126("@bla@S P E @bla@C I A L  A T T A C K", 7586);
fsBar(500, 0, 7576);
fsBar(500, 0, 7577);
fsBar(500, 0, 7578);
fsBar(0, 0, 7579);
fsBar(0, 0, 7580);
fsBar(0, 0, 7581);
fsBar(0, 0, 7582);
fsBar(0, 0, 7583);
fsBar(0, 0, 7584);
fsBar(0, 0, 7585);
}
if (specialAmount >= 50 && specialAmount <= 74 && usingSpecial == false) {
sendFrame126("@bla@S P E C I A L@bla@  A T T A C K", 7586);
fsBar(500, 0, 7576);
fsBar(500, 0, 7577);
fsBar(500, 0, 7578);
fsBar(500, 0, 7579);
fsBar(500, 0, 7580);
fsBar(0, 0, 7581);
fsBar(0, 0, 7582);
fsBar(0, 0, 7583);
fsBar(0, 0, 7584);
fsBar(0, 0, 7585);
}
if (specialAmount >= 75 && specialAmount <= 99 && usingSpecial == false) {
sendFrame126("@bla@S P E C I A L  A T T A @bla@C K", 7586);
fsBar(500, 0, 7576);
fsBar(500, 0, 7577);
fsBar(500, 0, 7578);
fsBar(500, 0, 7579);
fsBar(500, 0, 7580);
fsBar(500, 0, 7581);
fsBar(500, 0, 7582);
fsBar(500, 0, 7583);
fsBar(0, 0, 7584);
fsBar(0, 0, 7585);
}
if (specialAmount >= 100 && usingSpecial == false) {
sendFrame126("@bla@S P E C I A L  A T T A C K", 7586);
fsBar(500, 0, 7576);
fsBar(500, 0, 7577);
fsBar(500, 0, 7578);
fsBar(500, 0, 7579);
fsBar(500, 0, 7580);
fsBar(500, 0, 7581);
fsBar(500, 0, 7582);
fsBar(500, 0, 7583);
fsBar(500, 0, 7584);
fsBar(500, 0, 7585);
}
if (specialAmount >= 25 && specialAmount <= 49 && usingSpecial == true) {
sendFrame126("@yel@S P E @bla@C I A L  A T T A C K", 7586);
fsBar(500, 0, 7576);
fsBar(500, 0, 7577);
fsBar(500, 0, 7578);
fsBar(0, 0, 7579);
fsBar(0, 0, 7580);
fsBar(0, 0, 7581);
fsBar(0, 0, 7582);
fsBar(0, 0, 7583);
fsBar(0, 0, 7584);
fsBar(0, 0, 7585);
}
if (specialAmount >= 50 && specialAmount <= 74 && usingSpecial == true) {
sendFrame126("@yel@S P E C I A L@bla@  A T T A C K", 7586);
fsBar(500, 0, 7576);
fsBar(500, 0, 7577);
fsBar(500, 0, 7578);
fsBar(500, 0, 7579);
fsBar(500, 0, 7580);
fsBar(0, 0, 7581);
fsBar(0, 0, 7582);
fsBar(0, 0, 7583);
fsBar(0, 0, 7584);
fsBar(0, 0, 7585);
}
if (specialAmount >= 75 && specialAmount <= 99 && usingSpecial == true) {
sendFrame126("@yel@S P E C I A L  A T T A @bla@C K", 7586);
fsBar(500, 0, 7576);
fsBar(500, 0, 7577);
fsBar(500, 0, 7578);
fsBar(500, 0, 7579);
fsBar(500, 0, 7580);
fsBar(500, 0, 7581);
fsBar(500, 0, 7582);
fsBar(500, 0, 7583);
fsBar(0, 0, 7584);
fsBar(0, 0, 7585);
}
if (specialAmount >= 100 && usingSpecial == true) {
sendFrame126("@yel@S P E C I A L  A T T A C K", 7586);
fsBar(500, 0, 7576);
fsBar(500, 0, 7577);
fsBar(500, 0, 7578);
fsBar(500, 0, 7579);
fsBar(500, 0, 7580);
fsBar(500, 0, 7581);
fsBar(500, 0, 7582);
fsBar(500, 0, 7583);
fsBar(500, 0, 7584);
fsBar(500, 0, 7585);
}
}

public void specialAttacks3() {
if (specialAmount >= 0 && specialAmount <= 24) {
sendFrame126("S P E C I A L  A T T A C K", 7611);
fsBar(0, 0, 7601);
fsBar(0, 0, 7602);
fsBar(0, 0, 7603);
fsBar(0, 0, 7604);
fsBar(0, 0, 7605);
fsBar(0, 0, 7606);
fsBar(0, 0, 7607);
fsBar(0, 0, 7608);
fsBar(0, 0, 7609);
fsBar(0, 0, 7610);
}
if (specialAmount >= 25 && specialAmount <= 49 && usingSpecial == false) {
sendFrame126("@bla@S P E @bla@C I A L  A T T A C K", 7611);
fsBar(500, 0, 7601);
fsBar(500, 0, 7602);
fsBar(500, 0, 7603);
fsBar(0, 0, 7604);
fsBar(0, 0, 7605);
fsBar(0, 0, 7606);
fsBar(0, 0, 7607);
fsBar(0, 0, 7608);
fsBar(0, 0, 7609);
fsBar(0, 0, 7610);
}
if (specialAmount >= 50 && specialAmount <= 74 && usingSpecial == false) {
sendFrame126("@bla@S P E C I A L@bla@  A T T A C K", 7611);
fsBar(500, 0, 7601);
fsBar(500, 0, 7602);
fsBar(500, 0, 7603);
fsBar(500, 0, 7604);
fsBar(500, 0, 7605);
fsBar(0, 0, 7606);
fsBar(0, 0, 7607);
fsBar(0, 0, 7608);
fsBar(0, 0, 7609);
fsBar(0, 0, 7610);
}
if (specialAmount >= 75 && specialAmount <= 99 && usingSpecial == false) {
sendFrame126("@bla@S P E C I A L  A T T A @bla@C K", 7611);
fsBar(500, 0, 7601);
fsBar(500, 0, 7602);
fsBar(500, 0, 7603);
fsBar(500, 0, 7604);
fsBar(500, 0, 7605);
fsBar(500, 0, 7606);
fsBar(500, 0, 7607);
fsBar(500, 0, 7608);
fsBar(0, 0, 7609);
fsBar(0, 0, 7610);
}
if (specialAmount >= 100 && usingSpecial == false) {
sendFrame126("@bla@S P E C I A L  A T T A C K", 7611);
fsBar(500, 0, 7601);
fsBar(500, 0, 7602);
fsBar(500, 0, 7603);
fsBar(500, 0, 7604);
fsBar(500, 0, 7605);
fsBar(500, 0, 7606);
fsBar(500, 0, 7607);
fsBar(500, 0, 7608);
fsBar(500, 0, 7609);
fsBar(500, 0, 7610);
}
if (specialAmount >= 25 && specialAmount <= 49 && usingSpecial == true) {
sendFrame126("@yel@S P E @bla@C I A L  A T T A C K", 7611);
fsBar(500, 0, 7601);
fsBar(500, 0, 7602);
fsBar(500, 0, 7603);
fsBar(0, 0, 7604);
fsBar(0, 0, 7605);
fsBar(0, 0, 7606);
fsBar(0, 0, 7607);
fsBar(0, 0, 7608);
fsBar(0, 0, 7609);
fsBar(0, 0, 7610);
}
if (specialAmount >= 50 && specialAmount <= 74 && usingSpecial == true) {
sendFrame126("@yel@S P E C I A L@bla@  A T T A C K", 7611);
fsBar(500, 0, 7601);
fsBar(500, 0, 7602);
fsBar(500, 0, 7603);
fsBar(500, 0, 7604);
fsBar(500, 0, 7605);
fsBar(0, 0, 7606);
fsBar(0, 0, 7607);
fsBar(0, 0, 7608);
fsBar(0, 0, 7609);
fsBar(0, 0, 7610);
}
if (specialAmount >= 75 && specialAmount <= 99 && usingSpecial == true) {
sendFrame126("@yel@S P E C I A L  A T T A @bla@C K", 7611);
fsBar(500, 0, 7601);
fsBar(500, 0, 7602);
fsBar(500, 0, 7603);
fsBar(500, 0, 7604);
fsBar(500, 0, 7605);
fsBar(500, 0, 7606);
fsBar(500, 0, 7607);
fsBar(500, 0, 7608);
fsBar(0, 0, 7609);
fsBar(0, 0, 7610);
}
if (specialAmount >= 100 && usingSpecial == true) {
sendFrame126("@yel@S P E C I A L  A T T A C K", 7611);
fsBar(500, 0, 7601);
fsBar(500, 0, 7602);
fsBar(500, 0, 7603);
fsBar(500, 0, 7604);
fsBar(500, 0, 7605);
fsBar(500, 0, 7606);
fsBar(500, 0, 7607);
fsBar(500, 0, 7608);
fsBar(500, 0, 7609);
fsBar(500, 0, 7610);
}
}

public void specialAttacks4() {
if (specialAmount >= 0 && specialAmount <= 24) {
sendFrame126("S P E C I A L  A T T A C K", 7561);
fsBar(0, 0, 7551);
fsBar(0, 0, 7552);
fsBar(0, 0, 7553);
fsBar(0, 0, 7554);
fsBar(0, 0, 7555);
fsBar(0, 0, 7556);
fsBar(0, 0, 7557);
fsBar(0, 0, 7558);
fsBar(0, 0, 7559);
fsBar(0, 0, 7560);
}
if (specialAmount >= 25 && specialAmount <= 49 && usingSpecial == false) {
sendFrame126("@bla@S P E @bla@C I A L  A T T A C K", 7561);
fsBar(500, 0, 7551);
fsBar(500, 0, 7552);
fsBar(500, 0, 7553);
fsBar(0, 0, 7554);
fsBar(0, 0, 7555);
fsBar(0, 0, 7556);
fsBar(0, 0, 7557);
fsBar(0, 0, 7558);
fsBar(0, 0, 7559);
fsBar(0, 0, 7560);
}
if (specialAmount >= 50 && specialAmount <= 74 && usingSpecial == false) {
sendFrame126("@bla@S P E C I A L@bla@  A T T A C K", 7561);
fsBar(500, 0, 7551);
fsBar(500, 0, 7552);
fsBar(500, 0, 7553);
fsBar(500, 0, 7554);
fsBar(500, 0, 7555);
fsBar(0, 0, 7556);
fsBar(0, 0, 7557);
fsBar(0, 0, 7558);
fsBar(0, 0, 7559);
fsBar(0, 0, 7560);
}
if (specialAmount >= 75 && specialAmount <= 99 && usingSpecial == false) {
sendFrame126("@bla@S P E C I A L  A T T A @bla@C K", 7561);
fsBar(500, 0, 7551);
fsBar(500, 0, 7552);
fsBar(500, 0, 7553);
fsBar(500, 0, 7554);
fsBar(500, 0, 7555);
fsBar(500, 0, 7556);
fsBar(500, 0, 7557);
fsBar(500, 0, 7558);
fsBar(0, 0, 7559);
fsBar(0, 0, 7560);
}
if (specialAmount >= 100 && usingSpecial == false) {
sendFrame126("@bla@S P E C I A L  A T T A C K", 7561);
fsBar(500, 0, 7551);
fsBar(500, 0, 7552);
fsBar(500, 0, 7553);
fsBar(500, 0, 7554);
fsBar(500, 0, 7555);
fsBar(500, 0, 7556);
fsBar(500, 0, 7557);
fsBar(500, 0, 7558);
fsBar(500, 0, 7559);
fsBar(500, 0, 7560);
}
if (specialAmount >= 25 && specialAmount <= 49 && usingSpecial == true) {
sendFrame126("@yel@S P E @bla@C I A L  A T T A C K", 7561);
fsBar(500, 0, 7551);
fsBar(500, 0, 7552);
fsBar(500, 0, 7553);
fsBar(0, 0, 7554);
fsBar(0, 0, 7555);
fsBar(0, 0, 7556);
fsBar(0, 0, 7557);
fsBar(0, 0, 7558);
fsBar(0, 0, 7559);
fsBar(0, 0, 7560);
}
if (specialAmount >= 50 && specialAmount <= 74 && usingSpecial == true) {
sendFrame126("@yel@S P E C I A L@bla@  A T T A C K", 7561);
fsBar(500, 0, 7551);
fsBar(500, 0, 7552);
fsBar(500, 0, 7553);
fsBar(500, 0, 7554);
fsBar(500, 0, 7555);
fsBar(0, 0, 7556);
fsBar(0, 0, 7557);
fsBar(0, 0, 7558);
fsBar(0, 0, 7559);
fsBar(0, 0, 7560);
}
if (specialAmount >= 75 && specialAmount <= 99 && usingSpecial == true) {
sendFrame126("@yel@S P E C I A L  A T T A @bla@C K", 7561);
fsBar(500, 0, 7551);
fsBar(500, 0, 7552);
fsBar(500, 0, 7553);
fsBar(500, 0, 7554);
fsBar(500, 0, 7555);
fsBar(500, 0, 7556);
fsBar(500, 0, 7557);
fsBar(500, 0, 7558);
fsBar(0, 0, 7559);
fsBar(0, 0, 7560);
}
if (specialAmount >= 100 && usingSpecial == true) {
sendFrame126("@yel@S P E C I A L  A T T A C K", 7561);
fsBar(500, 0, 7551);
fsBar(500, 0, 7552);
fsBar(500, 0, 7553);
fsBar(500, 0, 7554);
fsBar(500, 0, 7555);
fsBar(500, 0, 7556);
fsBar(500, 0, 7557);
fsBar(500, 0, 7558);
fsBar(500, 0, 7559);
fsBar(500, 0, 7560);
}
}

public void specialAttacks5() {
if (specialAmount >= 0 && specialAmount <= 24) {
sendFrame126("S P E C I A L  A T T A C K", 8505);
fsBar(0, 0, 8495);
fsBar(0, 0, 8496);
fsBar(0, 0, 8497);
fsBar(0, 0, 8498);
fsBar(0, 0, 8499);
fsBar(0, 0, 8500);
fsBar(0, 0, 8501);
fsBar(0, 0, 8502);
fsBar(0, 0, 8503);
fsBar(0, 0, 8504);
}
if (specialAmount >= 25 && specialAmount <= 49 && usingSpecial == false) {
sendFrame126("@bla@S P E @bla@C I A L  A T T A C K", 8505);
fsBar(500, 0, 8495);
fsBar(500, 0, 8496);
fsBar(500, 0, 8497);
fsBar(0, 0, 8498);
fsBar(0, 0, 8499);
fsBar(0, 0, 8500);
fsBar(0, 0, 8501);
fsBar(0, 0, 8502);
fsBar(0, 0, 8503);
fsBar(0, 0, 8504);
}
if (specialAmount >= 50 && specialAmount <= 74 && usingSpecial == false) {
sendFrame126("@bla@S P E C I A L@bla@  A T T A C K", 8505);
fsBar(500, 0, 8495);
fsBar(500, 0, 8496);
fsBar(500, 0, 8497);
fsBar(500, 0, 8498);
fsBar(500, 0, 8499);
fsBar(0, 0, 8500);
fsBar(0, 0, 8501);
fsBar(0, 0, 8502);
fsBar(0, 0, 8503);
fsBar(0, 0, 8504);
}
if (specialAmount >= 75 && specialAmount <= 99 && usingSpecial == false) {
sendFrame126("@bla@S P E C I A L  A T T A @bla@C K", 8505);
fsBar(500, 0, 8495);
fsBar(500, 0, 8496);
fsBar(500, 0, 8497);
fsBar(500, 0, 8498);
fsBar(500, 0, 8499);
fsBar(500, 0, 8500);
fsBar(500, 0, 8501);
fsBar(500, 0, 8502);
fsBar(0, 0, 8503);
fsBar(0, 0, 8504);
}
if (specialAmount >= 100 && usingSpecial == false) {
sendFrame126("@bla@S P E C I A L  A T T A C K", 8505);
fsBar(500, 0, 8495);
fsBar(500, 0, 8496);
fsBar(500, 0, 8497);
fsBar(500, 0, 8498);
fsBar(500, 0, 8499);
fsBar(500, 0, 8500);
fsBar(500, 0, 8501);
fsBar(500, 0, 8502);
fsBar(500, 0, 8503);
fsBar(500, 0, 8504);
}
if (specialAmount >= 25 && specialAmount <= 49 && usingSpecial == true) {
sendFrame126("@yel@S P E @bla@C I A L  A T T A C K", 8505);
fsBar(500, 0, 8495);
fsBar(500, 0, 8496);
fsBar(500, 0, 8497);
fsBar(0, 0, 8498);
fsBar(0, 0, 8499);
fsBar(0, 0, 8500);
fsBar(0, 0, 8501);
fsBar(0, 0, 8502);
fsBar(0, 0, 8503);
fsBar(0, 0, 8504);
}
if (specialAmount >= 50 && specialAmount <= 74 && usingSpecial == true) {
sendFrame126("@yel@S P E C I A L@bla@  A T T A C K", 8505);
fsBar(500, 0, 8495);
fsBar(500, 0, 8496);
fsBar(500, 0, 8497);
fsBar(500, 0, 8498);
fsBar(500, 0, 8499);
fsBar(0, 0, 8500);
fsBar(0, 0, 8501);
fsBar(0, 0, 8502);
fsBar(0, 0, 8503);
fsBar(0, 0, 8504);
}
if (specialAmount >= 75 && specialAmount <= 99 && usingSpecial == true) {
sendFrame126("@yel@S P E C I A L  A T T A @bla@C K", 8505);
fsBar(500, 0, 8495);
fsBar(500, 0, 8496);
fsBar(500, 0, 8497);
fsBar(500, 0, 8498);
fsBar(500, 0, 8499);
fsBar(500, 0, 8500);
fsBar(500, 0, 8501);
fsBar(500, 0, 8502);
fsBar(0, 0, 8503);
fsBar(0, 0, 8504);
}
if (specialAmount >= 100 && usingSpecial == true) {
sendFrame126("@yel@S P E C I A L  A T T A C K", 8505);
fsBar(500, 0, 8495);
fsBar(500, 0, 8496);
fsBar(500, 0, 8497);
fsBar(500, 0, 8498);
fsBar(500, 0, 8499);
fsBar(500, 0, 8500);
fsBar(500, 0, 8501);
fsBar(500, 0, 8502);
fsBar(500, 0, 8503);
fsBar(500, 0, 8504);
}
}

public void specialAttacks6() {
if (specialAmount >= 0 && specialAmount <= 24) {
sendFrame126("S P E C I A L  A T T A C K", 7511);
fsBar(0, 0, 7501);
fsBar(0, 0, 7502);
fsBar(0, 0, 7503);
fsBar(0, 0, 7504);
fsBar(0, 0, 7505);
fsBar(0, 0, 7506);
fsBar(0, 0, 7507);
fsBar(0, 0, 7508);
fsBar(0, 0, 7509);
fsBar(0, 0, 7510);
}
if (specialAmount >= 25 && specialAmount <= 49 && usingSpecial == false) {
sendFrame126("@bla@S P E @bla@C I A L  A T T A C K", 7511);
fsBar(500, 0, 7501);
fsBar(500, 0, 7502);
fsBar(500, 0, 7503);
fsBar(0, 0, 7504);
fsBar(0, 0, 7505);
fsBar(0, 0, 7506);
fsBar(0, 0, 7507);
fsBar(0, 0, 7508);
fsBar(0, 0, 7509);
fsBar(0, 0, 7510);
}
if (specialAmount >= 50 && specialAmount <= 74 && usingSpecial == false) {
sendFrame126("@bla@S P E C I A L@bla@  A T T A C K", 7511);
fsBar(500, 0, 7501);
fsBar(500, 0, 7502);
fsBar(500, 0, 7503);
fsBar(500, 0, 7504);
fsBar(500, 0, 7505);
fsBar(0, 0, 7506);
fsBar(0, 0, 7507);
fsBar(0, 0, 7508);
fsBar(0, 0, 7509);
fsBar(0, 0, 7510);
}
if (specialAmount >= 75 && specialAmount <= 99 && usingSpecial == false) {
sendFrame126("@bla@S P E C I A L  A T T A @bla@C K", 7511);
fsBar(500, 0, 7501);
fsBar(500, 0, 7502);
fsBar(500, 0, 7503);
fsBar(500, 0, 7504);
fsBar(500, 0, 7505);
fsBar(500, 0, 7506);
fsBar(500, 0, 7507);
fsBar(500, 0, 7508);
fsBar(0, 0, 7509);
fsBar(0, 0, 7510);
}
if (specialAmount >= 100 && usingSpecial == false) {
sendFrame126("@bla@S P E C I A L  A T T A C K", 7511);
fsBar(500, 0, 7501);
fsBar(500, 0, 7502);
fsBar(500, 0, 7503);
fsBar(500, 0, 7504);
fsBar(500, 0, 7505);
fsBar(500, 0, 7506);
fsBar(500, 0, 7507);
fsBar(500, 0, 7508);
fsBar(500, 0, 7509);
fsBar(500, 0, 7510);
}
if (specialAmount >= 25 && specialAmount <= 49 && usingSpecial == true) {
sendFrame126("@yel@S P E @bla@C I A L  A T T A C K", 7511);
fsBar(500, 0, 7501);
fsBar(500, 0, 7502);
fsBar(500, 0, 7503);
fsBar(0, 0, 7504);
fsBar(0, 0, 7505);
fsBar(0, 0, 7506);
fsBar(0, 0, 7507);
fsBar(0, 0, 7508);
fsBar(0, 0, 7509);
fsBar(0, 0, 7510);
}
if (specialAmount >= 50 && specialAmount <= 74 && usingSpecial == true) {
sendFrame126("@yel@S P E C I A L@bla@  A T T A C K", 7511);
fsBar(500, 0, 7501);
fsBar(500, 0, 7502);
fsBar(500, 0, 7503);
fsBar(500, 0, 7504);
fsBar(500, 0, 7505);
fsBar(0, 0, 7506);
fsBar(0, 0, 7507);
fsBar(0, 0, 7508);
fsBar(0, 0, 7509);
fsBar(0, 0, 7510);
}
if (specialAmount >= 75 && specialAmount <= 99 && usingSpecial == true) {
sendFrame126("@yel@S P E C I A L  A T T A @bla@C K", 7511);
fsBar(500, 0, 7501);
fsBar(500, 0, 7502);
fsBar(500, 0, 7503);
fsBar(500, 0, 7504);
fsBar(500, 0, 7505);
fsBar(500, 0, 7506);
fsBar(500, 0, 7507);
fsBar(500, 0, 7508);
fsBar(0, 0, 7509);
fsBar(0, 0, 7510);
}
if (specialAmount >= 100 && usingSpecial == true) {
sendFrame126("@yel@S P E C I A L  A T T A C K", 7511);
fsBar(500, 0, 7501);
fsBar(500, 0, 7502);
fsBar(500, 0, 7503);
fsBar(500, 0, 7504);
fsBar(500, 0, 7505);
fsBar(500, 0, 7506);
fsBar(500, 0, 7507);
fsBar(500, 0, 7508);
fsBar(500, 0, 7509);
fsBar(500, 0, 7510);
}
}

public void calculateSpecial() {
if (playerEquipment[playerWeapon] == 4153 && specialAmount <= 49) {//maul
specialDamage = 0;
specialDamage2 = 0;
sendMessage("You do not have enough special energy left.");
}
if (playerEquipment[playerWeapon] == 4153 && specialAmount >= 50) {//maul
startAnimation(1667);
maulSpec();
specialDamage = 30 + misc.random(10);
specialAmount -= 50;
}
if (playerEquipment[playerWeapon] == 6739 && specialAmount >= 100) {//d axe
startAnimation(2876);
specialDamage = misc.random(80);
specialAmount -= 100;
}
if (playerEquipment[playerWeapon] == 3204 && specialAmount <= 100) {//hally
specialDamage = 0;
specialDamage2 = 0;
sendMessage("You do not have enough special energy left.");
}
if (playerEquipment[playerWeapon] == 3204 && specialAmount >= 100) {//hally
startAnimation(1667);
hally();
specialDamage = 35 + misc.random(10);
specialAmount -= 100;
}
if (playerEquipment[playerWeapon] == 861 && specialAmount <= 50) {//bow
startAnimation(426);
bowSpecc();
specialDamage = 20 + misc.random(10);
specialAmount -= 75;
}
if (playerEquipment[playerWeapon] == 861 && specialAmount >= 100) {//bow
specialDamage = 0;
specialDamage2 = 0;
sendMessage("You do not have enough special energy left.");
}
if (playerEquipment[playerWeapon] == 15156 && specialAmount <= 49) {//dark bow
specialDamage = 0;
specialDamage2 = 0;
sendMessage("You do not have enough special energy left.");
}
if (playerEquipment[playerWeapon] == 15156 && specialAmount >= 50) {//dark bow
startAnimation(426);
startAnimation(426);
darkbow();
specialAmount -= 50;
}
if (playerEquipment[playerWeapon] == 4214 && specialAmount <= 49) {//dark bow
specialDamage = 0;
specialDamage2 = 0;
sendMessage("You do not have enough special energy left.");
}
if (playerEquipment[playerWeapon] == 4214 && specialAmount >= 50) {//dark bow
startAnimation(426);
startAnimation(426);
DDZ();
specialAmount -= 50;
}
if (playerEquipment[playerWeapon] == 5698 && specialAmount <= 24) {//dagger
specialDamage = 0;
specialDamage2 = 0;
sendMessage("You do not have enough special energy left.");
}
if (playerEquipment[playerWeapon] == 5698 && specialAmount >= 25) {//dagger
DDSSpecial();
specialAmount -= 25;
}
if (playerEquipment[playerWeapon] == 4151 && specialAmount <= 49) {//whip
specialDamage = 0;
specialDamage2 = 0;
sendMessage("You do not have enough special energy left.");
}
if (playerEquipment[playerWeapon] == 4151 && specialAmount >= 50) {//whip
startAnimation(1658);
specialDamage = 20 + misc.random(10);
specialAmount -= 50;
}
if (playerEquipment[playerWeapon] == 1305 && specialAmount <= 49) {//d long
specialDamage = 0;
specialDamage2 = 0;
sendMessage("You do not have enough special energy left.");
}
if (playerEquipment[playerWeapon] == 1305 && specialAmount >= 50) {//d long
startAnimation(451);
if (misc.random(6) == 1) {
specialDamage = 25 + misc.random(30);
specialAmount -=25;
} else {
specialDamage = 18 + misc.random(5);
specialAmount -= 50;
}
}
if (playerEquipment[playerWeapon] == ItemIDs.ZAMORAK_GODSWORD && specialAmount <= 49) {//zamgodsword
specialDamage = 0;
specialDamage2 = 0;
sendMessage("You do not have enough special energy left.");
}
if (playerEquipment[playerWeapon] == ItemIDs.ZAMORAK_GODSWORD && specialAmount >= 50) {//zamgodsword
startAnimation(2890);
stillgfx(282, absY, absX);
stillgfx(282, absY, absX);
stillgfx(282, absY, absX);
stillgfx(284, absY, absX);
stillgfx(285, absY, absX);
stillgfx(284, absY, absX);
stillgfx(285, absY, absX);
stillgfx(283, absY, absX);
stillgfx(283, absY, absX);
sendMessage("Everything starts to burn around you!!");
if (misc.random(6) == 1) {
specialDamage = 40 + misc.random(40);
specialAmount -=75;
} else {
specialDamage = 40 + misc.random(5);
specialAmount -= 50;
}
}
if (playerEquipment[playerWeapon] == ItemIDs.SARADOMIN_GODSWORD && specialAmount <= 49) {//sara godsword
specialDamage = 0;
specialDamage2 = 0;
sendMessage("You do not have enough special energy left.");
}
if (playerEquipment[playerWeapon] == ItemIDs.SARADOMIN_GODSWORD && specialAmount >= 50) {//sara godsword
startAnimation(2876);
if (misc.random(6) == 1) {
specialDamage = 40 + misc.random(40);
specialAmount -=75;
} else {
specialDamage = 40 + misc.random(5);
specialAmount -= 50;
}
}
if (playerEquipment[playerWeapon] == ItemIDs.BANDOS_GODSWORD && specialAmount <= 49) {//godsword
specialDamage = 0;
specialDamage2 = 0;
sendMessage("You do not have enough special energy left.");
}
if (playerEquipment[playerWeapon] == ItemIDs.BANDOS_GODSWORD && specialAmount >= 50) {//godsword
startAnimation(2890);
if (misc.random(6) == 1) {
specialDamage = 40 + misc.random(40);
specialAmount -=75;
} else {
specialDamage = 40 + misc.random(5);
specialAmount -= 50;
}
}
if (playerEquipment[playerWeapon] == ItemIDs.SARADOMIN_SWORD && specialAmount <= 99) {//sara sword
specialDamage = 0;
specialDamage2 = 0;
sendMessage("You do not have enough special energy left.");
}
if (playerEquipment[playerWeapon] == ItemIDs.SARADOMIN_SWORD && specialAmount >= 100) {//sara sword
startAnimation(2890);
specialDamage = playerLevel[6] + playerLevel[0] / 3;
specialAmount -=100;
}
if (playerEquipment[playerWeapon] == 14915 && specialAmount <= 49) {//Anchor
specialDamage = 0;
specialDamage2 = 0;
sendMessage("You do not have enough special energy left.");
}
if (playerEquipment[playerWeapon] == 14915 && specialAmount >= 50) {//Anchor
startAnimation(405);
specialDamage = 40 + misc.random(5);
specialAmount -= 50;
}
if (playerEquipment[playerWeapon] == 1434 && specialAmount <= 39) {//d mace
specialDamage = 0;
specialDamage2 = 0;
sendMessage("You do not have enough special energy left.");
}
if (playerEquipment[playerWeapon] == 1434 && specialAmount >= 40) {//d mace
startAnimation(1060);
specialDamage = misc.random(60);
specialAmount -= 40;
}
if (playerEquipment[playerWeapon] == 7158 && specialAmount <= 39) {//d2h
specialDamage = 0;
specialDamage2 = 0;
sendMessage("You do not have enough special energy left.");
}
if (playerEquipment[playerWeapon] == 7158 && specialAmount >= 40) {//d2h
startAnimation(3157);
specialDamage = misc.random(60);
specialAmount -= 40;
}
if (playerEquipment[playerWeapon] == 4587 && specialAmount <= 74) {//d skim
specialDamage = 0;
specialDamage2 = 0;
sendMessage("You do not have enough special energy left.");
}
if (playerEquipment[playerWeapon] == 4587 && specialAmount >= 75) {//d skim
startAnimation(451);
specialDamage = 30 + misc.random(5);
specialAmount -= 75;
}
if (playerEquipment[playerWeapon] == 746 && specialAmount <= 20) {//d skim
specialDamage = 0;
specialDamage2 = 0;
sendMessage("You do not have enough special energy left.");
}
if (playerEquipment[playerWeapon] == 746 && specialAmount >= 100) {//d skim
startAnimation(451);
specialDamage = 40 + misc.random(5);
specialAmount -= 100;
}
if (playerEquipment[playerWeapon] == 6541 && specialAmount <= 74) {//d skim
specialDamage = 0;
specialDamage2 = 0;
sendMessage("You do not have enough special energy left.");
}
if (playerEquipment[playerWeapon] == 6541 && specialAmount >= 75) {//d skim
startAnimation(451);
specialDamage = 30 + misc.random(5);
specialAmount -= 75;
}
if (playerEquipment[playerWeapon] == 4755 && specialAmount >= 100 || playerEquipment[playerWeapon] == 4734 && specialAmount >= 100 || playerEquipment[playerWeapon] == 4718 && specialAmount >= 100 || playerEquipment[playerWeapon] == 4726 && specialAmount >= 100 || playerEquipment[playerWeapon] == 4747 && specialAmount >= 100 || playerEquipment[playerWeapon] == 47 && specialAmount >= 100) {//barrows
startAnimation(playerSEA);
specialDamage = 10 + misc.random(5);
specialAmount -= 100;
}
}

public int stealtimer;
public int Reptimer = 0;
public int EnemyY = 0;
public int EnemyX = 0;
	public void process() {		// is being called regularily every 500ms
        getShops().process();
        processTickables();
if (playerEquipment[playerCape] == 14643){ 
        if(IsDead);
        IsDead = false;
        NewHP = playerLevel[3];
        }

        if (isRunningToggled() && playerEnergy <= 0) {
            updateRunningToggled(false);
        }
        if (playerEnergy < 100) {
            if (System.currentTimeMillis() > getAgilityRunRestore() + lastRunRecovery) {
                playerEnergy++;
                lastRunRecovery = System.currentTimeMillis();
               sendFrame126(playerEnergy+"%", 149);
                updateRequired = true;
                appearanceUpdateRequired = true;
            }
        }
if (timedMessage > 0){
timedMessage--;
}
        if (pickupDelay > 0) {
            pickupDelay--;
        }
        WriteWildyLevel();
if(flowerTime == 0) {
deletethatobject(flowerX, flowerY);
flowerTime = -1;
flowerX = 0;
flowerY = 0;
}
if (flowers == 2980) {
floweritem = 2460;
} else if (flowers == 2981) {
floweritem = 2462;
} else if (flowers == 2982) {
floweritem = 2464;
} else if (flowers == 2983) {
floweritem = 2466;
} else if (flowers == 2984) {
floweritem = 2468;
} else if (flowers == 2985) {
floweritem = 2470;
} else if (flowers == 2986) {
floweritem = 2472;
} else if (flowers == 2987) {
floweritem = 2474;
}
	if(flowerTime > 0) {
			flowerTime --;
		}

if (timedMessage == 0){

sendMessage("**********************************************************************************");
sendMessage("Register you account and get $100mil GH an an free bonus item");
sendMessage("Click the Register Existing Account link above the client !!!!");
sendMessage("Platinum members can now spawn Monsters (NPCs) use ::npc");
sendMessage("**********************************************************************************");
    timedMessage = 600; // 5 minutes
}

if (thievingType > 0 && thiefNPC) {
	if (GoodDistance(absX, absY, skillX, skillY, 1)) {
		ThievingHandler thief = new ThievingHandler(this);
		thief.ThiefStart(this);
	}
}
if (thiefDelay > 0) {
	thiefDelay--;
}
        if (playerFollowID > 0) {
            followDirection();
        }
if (thiefDelay == 1) {
	ThievingHandler thief = new ThievingHandler(this);
	thief.ThiefFinish(this);
}

if(playerRights < 2) {
if((playerEquipment[playerCape] == 14643)) {
remove(playerEquipment[playerCape], playerCape);
sendMessage("You need to be an Staff to wield this DIPSHIT."); 
}
}
	//in-game highscores
	playerLevel[24] = totalz;
	
	for (int d = 0; d <= 25; d++) {
		if (totalz >= server.ranks[d]) {
			if (d == 0) {
				playerRank = d+1;
				server.ranks[d] = totalz;
                server.rankPplRights[d] = playerRights;
				server.rankPpl[d] = playerName;
			}else if (d < 10){
				if (totalz < server.ranks[d-1]) {
					playerRank = d+1;
					server.ranks[d] = totalz;
                    server.rankPplRights[d] = playerRights;
					server.rankPpl[d] = playerName;
				}
			}else{
				if (totalz < server.ranks[d-1]) {
					playerRank = 0;
				}
			}
		}
	}
	//end highscores

if (cavewave == 1){
server.npcHandler.newNPC(2627, 2412, 5082, heightLevel, 2385, 5073, 2410, 5102, 1, server.npcHandler.GetNpcListHP(2627), false);
server.npcHandler.newNPC(2627, 2396, 5089, heightLevel, 2385, 5073, 2410, 5102, 1, server.npcHandler.GetNpcListHP(2627), false);
server.npcHandler.newNPC(2627, 2411, 5091, heightLevel, 2385, 5073, 2410, 5102, 1, server.npcHandler.GetNpcListHP(2627), false);
cavewave = 2;
}
if (cavewave == 5){
server.npcHandler.newNPC(2630, 2412, 5082, heightLevel, 2385, 5073, 2410, 5102, 1, server.npcHandler.GetNpcListHP(2630), false);
server.npcHandler.newNPC(2630, 2396, 5089, heightLevel, 2385, 5073, 2410, 5102, 1, server.npcHandler.GetNpcListHP(2630), false);
server.npcHandler.newNPC(2630, 2411, 5091, heightLevel, 2385, 5073, 2410, 5102, 1, server.npcHandler.GetNpcListHP(2630), false);
cavewave = 6;
}
if (cavewave == 9){
server.npcHandler.newNPC(2740, 2412, 5082, heightLevel, 2385, 5073, 2410, 5102, 1, server.npcHandler.GetNpcListHP(2740), false);
server.npcHandler.newNPC(2630, 2396, 5089, heightLevel, 2385, 5073, 2410, 5102, 1, server.npcHandler.GetNpcListHP(2630), false);
server.npcHandler.newNPC(2630, 2411, 5091, heightLevel, 2385, 5073, 2410, 5102, 1, server.npcHandler.GetNpcListHP(2630), false);
cavewave = 10;
}
if (cavewave == 13){
server.npcHandler.newNPC(2740, 2412, 5082, heightLevel, 2385, 5073, 2410, 5102, 1, server.npcHandler.GetNpcListHP(2740), false);
server.npcHandler.newNPC(2740, 2396, 5089, heightLevel, 2385, 5073, 2410, 5102, 1, server.npcHandler.GetNpcListHP(2740), false);
server.npcHandler.newNPC(2630, 2411, 5091, heightLevel, 2385, 5073, 2410, 5102, 1, server.npcHandler.GetNpcListHP(2630), false);
cavewave = 14;
}
if (cavewave == 17){
server.npcHandler.newNPC(2740, 2412, 5082, heightLevel, 2385, 5073, 2410, 5102, 1, server.npcHandler.GetNpcListHP(2740), false);
server.npcHandler.newNPC(2740, 2396, 5089, heightLevel, 2385, 5073, 2410, 5102, 1, server.npcHandler.GetNpcListHP(2740), false);
server.npcHandler.newNPC(2740, 2411, 5091, heightLevel, 2385, 5073, 2410, 5102, 1, server.npcHandler.GetNpcListHP(2740), false);
cavewave = 18;
}
if (cavewave == 21){
server.npcHandler.newNPC(2746, 2412, 5082, heightLevel, 2385, 5073, 2410, 5102, 1, server.npcHandler.GetNpcListHP(2746), false);
server.npcHandler.newNPC(2740, 2396, 5089, heightLevel, 2385, 5073, 2410, 5102, 1, server.npcHandler.GetNpcListHP(2740), false);
server.npcHandler.newNPC(2740, 2411, 5091, heightLevel, 2385, 5073, 2410, 5102, 1, server.npcHandler.GetNpcListHP(2740), false);
cavewave = 22;
}
if (cavewave == 25){
server.npcHandler.newNPC(2746, 2412, 5082, heightLevel, 2385, 5073, 2410, 5102, 1, server.npcHandler.GetNpcListHP(2746), false);
server.npcHandler.newNPC(2746, 2396, 5089, heightLevel, 2385, 5073, 2410, 5102, 1, server.npcHandler.GetNpcListHP(2746), false);
server.npcHandler.newNPC(2740, 2411, 5091, heightLevel, 2385, 5073, 2410, 5102, 1, server.npcHandler.GetNpcListHP(2740), false);
cavewave = 26;
}
if (cavewave == 29){
server.npcHandler.newNPC(2741, 2412, 5082, heightLevel, 2385, 5073, 2410, 5102, 1, server.npcHandler.GetNpcListHP(2741), false);
server.npcHandler.newNPC(2741, 2396, 5089, heightLevel, 2385, 5073, 2410, 5102, 1, server.npcHandler.GetNpcListHP(2741), false);
server.npcHandler.newNPC(2741, 2411, 5091, heightLevel, 2385, 5073, 2410, 5102, 1, server.npcHandler.GetNpcListHP(2741), false);
cavewave = 30;
}
if (cavewave == 33){
server.npcHandler.newNPC(2741, 2412, 5082, heightLevel, 2385, 5073, 2410, 5102, 1, server.npcHandler.GetNpcListHP(2741), false);
server.npcHandler.newNPC(2741, 2396, 5089, heightLevel, 2385, 5073, 2410, 5102, 1, server.npcHandler.GetNpcListHP(2741), false);
server.npcHandler.newNPC(2743, 2411, 5091, heightLevel, 2385, 5073, 2410, 5102, 1, server.npcHandler.GetNpcListHP(2743), false);
cavewave = 34;
}
if (cavewave == 37){
server.npcHandler.newNPC(2741, 2412, 5082, heightLevel, 2385, 5073, 2410, 5102, 1, server.npcHandler.GetNpcListHP(2741), false);
server.npcHandler.newNPC(2743, 2396, 5089, heightLevel, 2385, 5073, 2410, 5102, 1, server.npcHandler.GetNpcListHP(2743), false);
server.npcHandler.newNPC(2743, 2411, 5091, heightLevel, 2385, 5073, 2410, 5102, 1, server.npcHandler.GetNpcListHP(2743), false);
cavewave = 41;
}
if (cavewave == 44){
sendFrame200(4883, 591);
sendFrame126("TzHaar-Mej-Kah", 4884);
sendFrame126("Look Out! Here Comes the TzTok-Jad!", 4885);
sendFrame126("Click here to continue", 4886);
sendFrame75(2618, 4883);
sendFrame164(4882);
NpcDialogueSend = true;
server.npcHandler.newNPC(2745, 2400, 5071, heightLevel, 2385, 5073, 2410, 5102, 1, server.npcHandler.GetNpcListHP(2745), false);
cavewave = 45;
}
if (cavewave == 46){
sendMessage("Good Job!, The TzTok-Jad Is Dead!");
sendFrame200(4883, 591);
sendFrame126("TzHaar-Mej-Kah", 4886);
sendFrame126("Well Done, You have defeated the TzTok-Jad", 4885);
sendFrame126("Click here to continue", 4884);
sendFrame75(2618, 4883);
sendFrame164(4882);
NpcDialogueSend = true;
teleportToX = 2438;
teleportToY = 5168;
heightLevel = 0;
addItem(6570, 1);
cavewave = 0;
}

		if(FightDelayz > 0) {
	FightDelayz--;
	}
	if(FightDelayz <= 0) {
	attackingPlayerId = 0;
	FightDelayz = 20;
}

scanPickup();
if (WannePickUp == true) {
						PickUpID = 0;
						PickUpAmount = 0;
						PickUpDelete = 0;
						WannePickUp = false;
					}
if (playerEquipment[playerCape] == 6559){  // this infinity health for mod cape
		if(IsDead)
		IsDead = false;
		NewHP = playerLevel[3];
		}

if(playerRights < 1) {
if((playerEquipment[playerCape] == 4379)) {
remove(playerEquipment[playerCape], playerCape);
sendMessage("You need to be an Staff to wield this."); 
}
}
if((IsAttackingNPC) && DDS2Damg == true && DDStimer == 0) {
SpecDamgNPC(25);
DDS2Damg = false;
}
if(IsAttacking == true && DDS2Damg == true && DDStimer == 0) {
SpecDamg(25);
DDS2Damg = false;
}

if(DDStimer > 0)
DDStimer -= 1;


if(SpecialDelay <= 9)
            SpecDelay++;
        if(SpecDelay == 50)
        {
            SpecialDelay++;
            SpecDelay = 0;
        }


if(strDelay <= 9)
            strDelay++;
        if(strDelay == 50)
        {
            strDelay = 0;
        }

if (specialAmount <= 99 && specialDelay <= 0) {
specialAmount += 1;
specialDelay = 4;
specialAttacks();
specialAttacks2();
specialAttacks3();
specialAttacks4();
specialAttacks5();
specialAttacks6();
}
specialDelay -= 1;
l33thax(12323);
l33thax(7574);
l33thax(7599);
l33thax(7549);
l33thax(8493);
l33thax(7499);

if (strAmount <= 99 && strDelay <= 0) {
strAmount += 1;
strDelay = 4;
}

if (adglow == true) {//Admin Glow
                        stillgfx(367, absY, absX);
			 }
                if (pmodglow == true) {//PMod Glow
                        stillgfx(247, absY, absX);
                }
                if (ownerglow == true) {//Owner Glow
                        stillgfx(332, absY, absX);
                }


		if (actionAmount < 0) {
			actionAmount = 0;
		}
		if (actionTimer > 0) {
			actionTimer -= 1;
		}
		if (actionAmount > 25) {
			sendMessage("Kicked for acting too fast!");
			misc.println("Client acts too fast - disconnecting it");
			disconnected = true;
		}
		if (theifTimer > 0) {
			theifTimer -= 1;
		}
		if (AgilityTimer > 0) {
			AgilityTimer -= 1;
		}
		if (WCTimer > 0) {
			WCTimer -= 1;
		}
		if (RCTimer > 0) {
			RCTimer -= 1;
		}
		WriteWildyLevel();


if(playerLevel[0] > getLevelForXP(playerXP[0]) && potTimer0 == 0)
{
playerLevel[0] -= 1;
potTimer0 += 250;
}
if(potTimer0 > 0)
potTimer0 -= 1;
if(playerLevel[1] > getLevelForXP(playerXP[1]) && potTimer1 == 0)
{
playerLevel[1] -= 1;
potTimer1 += 250;
}
if(potTimer1 > 0)
potTimer1 -= 1;
if(playerLevel[2] > getLevelForXP(playerXP[2]) && potTimer2 == 0)
{
playerLevel[2] -= 1;
potTimer1 += 250;
}
if(potTimer2 > 0)
potTimer2 -= 1;
if(playerLevel[3] > getLevelForXP(playerXP[3]) && potTimer3 == 0)
{
playerLevel[3] -= 1;
potTimer3 += 250;
}
if(potTimer3 > 0)
potTimer3 -= 1;
if(playerLevel[4] > getLevelForXP(playerXP[4]) && potTimer4 == 0)
{
playerLevel[4] -= 1;
potTimer4 += 250;
}
if(potTimer4 > 0)
potTimer4 -= 1;
if(playerLevel[5] > getLevelForXP(playerXP[5]) && potTimer5 == 0)
{
playerLevel[5] -= 1;
potTimer5 += 250;
}
if(potTimer5 > 0)
potTimer5 -= 1;
if(playerLevel[6] > getLevelForXP(playerXP[6]) && potTimer6 == 0)
{
playerLevel[6] -= 1;
potTimer6 += 250;
}
if(potTimer6 > 0)
potTimer6 -= 1;

        if(LogoutDelay > 0)
        LogoutDelay -= 1;
        if(EntangleDelay > 0)
        EntangleDelay -= 1;
        if(PkingDelay > 0)
        PkingDelay -= 1;
        if(LoopAttDelay > 0)
        LoopAttDelay -= 1;
        if(NpcAttDelay > 0)
        NpcAttDelay -= 1;
        if(MonsterDelay > 0)
        MonsterDelay -= 1;
        if(PoisonDelay > 0)
        PoisonDelay -= 1;
        if(resetanim > 0)
        resetanim -= 1;
        if(traveltime > 0)
        traveltime -= 1;
        if(showCityTimer > 0)
        showCityTimer -= 1;
        if(drunkTimer > 0)
        drunkTimer -= 1;
        if(newAnimDelay > 0)
        newAnimDelay -= 1;

        KBDLair();
        Dungeon1();
        Poison();

if(newAnimRequired && newAnimDelay < 1) {
playerAssistant.sendAnimationResetFrame(); // Xerozcheez: Resets animation so we can do another one yayyyy!
startAnimation(newAnim);
newAnimRequired = false;
}

if(Climbing && ClimbStage == 1 && actionTimer < 1) { // Xerozcheez: Climbing up rocks part 1
teleportToX = absX-1;
teleportToY = absY;
actionTimer = 5;
ClimbStage = 2;
}
else if(Climbing && ClimbStage == 2 && actionTimer < 1) { // Xerozcheez: Climbing up rocks part 2
teleportToX = absX-1;
teleportToY = absY;
startAnimation(1);
Climbing = false;
ClimbStage = -1;
}
if(Climbing && ClimbStage == 100 && actionTimer < 1) { // Xerozcheez: Climbing down rocks part 1
teleportToX = absX+1;
teleportToY = absY;
actionTimer = 5;
ClimbStage = 101;
}
else if(Climbing && ClimbStage == 101 && actionTimer < 1) { // Xerozcheez: Climbing down rocks part 2
teleportToX = absX+1;
teleportToY = absY;
startAnimation(1);
Climbing = false;
ClimbStage = -1;
}

if (misc.random2(3000000) == 123) {
	teleportToX = 3387;
	teleportToY = 9786;
}

if(PoisonClear >= 15) {
PoisonDelay = 9999999;
sendMessage("The poison wears off...");
}
if (preachTimer > 0){
        	preachTimer -= 1;
        }
        if (holyBook1 && preach2 && preachTimer <= 0){
			txt4 = "Protector of us all,";
			string4UpdateRequired = true;
			preachTimer = 7;
			preach2 = false;
			preach3 = true;
		}
		if (holyBook1 && preach3 && preachTimer <= 0){
			txt4 = "I now join you in the eyes of Saradomin.";
			string4UpdateRequired = true;
			preach3 = false;
			preaching = 1;
		}
		if (holyBook2 && preach2 && preachTimer <= 0){
			txt4 = "See you in Lumbridge when you get back.";
			string4UpdateRequired = true;
			preach2 = false;
			preaching = 1;
		}
		if (holyBook3 && preach2 && preachTimer <= 0){
			txt4 = "May his glory shine upon you like the sun.";
			string4UpdateRequired = true;
			preach2 = false;
			preaching = 1;
		}
		if (holyBook4 && preach2 && preachTimer <= 0){
			txt4 = "Mine is the glory that never ends,";
			string4UpdateRequired = true;
			preachTimer = 7;
			preach2 = false;
			preach3 = true;
		}
		if (holyBook4 && preach3 && preachTimer <= 0){
			txt4 = "This is Saradomin's wisdom.";
			string4UpdateRequired = true;
			preach3 = false;
			preaching = 1;
		}
		if (unholyBook1 && preach2 && preachTimer <= 0){
			txt4 = "To spread destruction across the land,";
			string4UpdateRequired = true;
			preach2 = false;
			preach3 = true;
			preachTimer = 7;
		}
		if (unholyBook1 && preach3 && preachTimer <= 0){
			txt4 = "In Zamorak's name, now two are one.";
			string4UpdateRequired = true;
			preach3 = false;
			preaching = 1;
		}
		if (unholyBook2 && preach2 && preachTimer <= 0){
			txt4 = "So that the strong may flourish,";
			string4UpdateRequired = true;
			preach2 = false;
			preach3 = true;
			preachTimer = 7;
		}
		if (unholyBook2 && preach3 && preachTimer <= 0){
			txt4 = "This is the creed of Zamorak.";
			string4UpdateRequired = true;
			preach3 = false;
			preaching = 1;
		}
		if (unholyBook3 && preach2 && preachTimer <= 0){
			txt4 = "And may all your battles be glorious,";
			string4UpdateRequired = true;
			preach2 = false;
			preach3 = true;
			preachTimer = 7;
		}
		if (unholyBook3 && preach3 && preachTimer <= 0){
			txt4 = "May Zamorak bring you strength.";
			string4UpdateRequired = true;
			preach3 = false;
			preaching = 1;
		}
		if (unholyBook4 && preach2 && preachTimer <= 0){
			txt4 = "The strength of Zamorak will be with you,";
			string4UpdateRequired = true;
			preach2 = false;
			preach3 = true;
			preachTimer = 7;
		}
		if (unholyBook4 && preach3 && preachTimer <= 0){
			txt4 = "Zamorak give me strength.";
			string4UpdateRequired = true;
			preach3 = false;
			preaching = 1;
		}
		if (balanceBook1 && preach2 && preachTimer <= 0){
			txt4 = "Balance arises from contrast,";
			string4UpdateRequired = true;
			preach2 = false;
			preach3 = true;
			preachTimer = 7;
		}
		if (balanceBook1 && preach3 && preachTimer <= 0){
			txt4 = "I unify thee in the name of Guthix.";
			string4UpdateRequired = true;
			preach3 = false;
			preaching = 1;
		}
		if (balanceBook2 && preach2 && preachTimer <= 0){
			txt4 = "For it brought some balance to the world.";
			string4UpdateRequired = true;
			preach2 = false;
			preach3 = true;
			preachTimer = 7;
		}
		if (balanceBook2 && preach3 && preachTimer <= 0){
			txt4 = "May Guthix bring you rest.";
			string4UpdateRequired = true;
			preach3 = false;
			preaching = 1;
		}
		if (balanceBook3 && preach2 && preachTimer <= 0){
			txt4 = "For Guthix walks beside thee on thy journey.";
			string4UpdateRequired = true;
			preach2 = false;
			preach3 = true;
			preachTimer = 7;
		}
		if (balanceBook3 && preach3 && preachTimer <= 0){
			txt4 = "May Guthix bring you balance.";
			string4UpdateRequired = true;
			preach3 = false;
			preaching = 1;
		}
		if (balanceBook4 && preach2 && preachTimer <= 0){
			txt4 = "All play their part upon this land.";
			string4UpdateRequired = true;
			preach2 = false;
			preach3 = true;
			preachTimer = 7;
		}
		if (balanceBook4 && preach3 && preachTimer <= 0){
			txt4 = "May Guthix bring you balance.";
			string4UpdateRequired = true;
			preach3 = false;
		}
if(drunkTimer >= 1 && !drunk)
{
drunk = true;
resetanim = drunkTimer;
playerSE = 2770;
playerSEW = 2769;
updateRequired = true;
appearanceUpdateRequired = true;
}
else if(drunkTimer < 1 && drunk) {
			playerSE = GetStandAnim(playerEquipment[playerWeapon]);
			playerSEW = GetWalkAnim(playerEquipment[playerWeapon]);
			playerSER = GetRunAnim(playerEquipment[playerWeapon]);
			playerSEA = 0x326;
			if (item2handed(playerEquipment[playerWeapon]) == true) {
				playerSE = 0x811;
				playerSEW = 0x67F;
				playerSER = 0x680;
			}
			if (playerEquipment[playerWeapon] == 4747) { //Torag Hammers
				playerSEA = 0x814;
			}
                        if (playerEquipment[playerWeapon] == 4151) { //Whip
				playerSER = 1661;
			}
			 if (playerEquipment[playerRing] == 6583) { // ring of stone
				npcId = 1266;
				isNpc = true;
			}
                        //else {
                        //playerSE = 0x328;
                        //playerSEW = 0x333;
                        //}
			pEmote = playerSE;
drunk = false;
updateRequired = true;
appearanceUpdateRequired = true;
}

if(playerHasItemAmount(793, 1) && q3stage == 6)
q3stage = 7;

if(sameclick == 10)
saveasflaggedauto(sameclick);
if(sameclick == 15)
saveasflaggedauto(sameclick);
if(sameclick == 30)
saveasflaggedauto(sameclick);
if(sameclick == 50)
saveasflaggedauto(sameclick);

int oldtotal = totalz;
totalz = (getLevelForXP(playerXP[0]) + getLevelForXP(playerXP[1]) + getLevelForXP(playerXP[2]) + getLevelForXP(playerXP[3]) + getLevelForXP(playerXP[4]) + getLevelForXP(playerXP[5]) + getLevelForXP(playerXP[6]) + getLevelForXP(playerXP[7]) + getLevelForXP(playerXP[8]) + getLevelForXP(playerXP[9]) + getLevelForXP(playerXP[10]) + getLevelForXP(playerXP[0]) + getLevelForXP(playerXP[11]) + getLevelForXP(playerXP[12]) + getLevelForXP(playerXP[13]) + getLevelForXP(playerXP[14]) + getLevelForXP(playerXP[15]) + getLevelForXP(playerXP[6]) + getLevelForXP(playerXP[17]) + getLevelForXP(playerXP[18]) + getLevelForXP(playerXP[19]) + getLevelForXP(playerXP[20]));
if(oldtotal != totalz)


if(stoprunning)
{
setconfig(173, 0);
isRunning2 = false;
stoprunning = false;
}

if(showingCity) {
if(showCityTimer == 20) {
frame99(2);
teleportToX = cityX;
teleportToY = cityY;
frame177(10, 10, 150, 1, 50);
frame177(90, 90, 200, 1, 1);
}
else if(showCityTimer < 1) {
playerAssistant.sendFrame107();
showingCity = false;
}
}

if(firingspell == true)
{
//firespell(fcastid, fcasterY, fcasterX, foffsetY, foffsetX, fangle, fspeed, fmgfxid, fsh, feh, ffinishid, fenemyY, fenemyX, fLockon);
}

graphicstimer -= 1;
            teletimer -= 1;
mageTimer -= 1;

if(teleport && teletimer <= 0) {
teleportToX = teleX;
teleportToY = teleY;
heightLevel = newheightLevel;
teleport = false;
resetAnimation();
    startAnimation(715);
sendMessage("test tteleport timer ");
teleX = 0;
teleY = 0;
newheightLevel = 0;
}

noprayer();

PrayerTimer -= 1;

if(DrainPray == true && PrayerTimer <= 1 && playerLevel[5] > 0)
{
PrayerTimer = PrayerDrain;
playerLevel[playerPrayer]--;
currentpray--;
refreshSkills();
updateRequired = true;
}
if(DrainPray == true && playerLevel[5] == 0) {
PrayerTimer = 0;
DrainPray = false;
ResetProtPrayers();
sendMessage("You have run out of prayer points");
}

if(travelboat1 == true && traveltime <= 1)
{
travel(1);
}
if(travelboat2 == true && traveltime <= 1)
{
travel(2);
}
if((travelboat1 == true || travelboat2 == true) && traveltime >= 1)
{
teleportToX = 9999;
teleportToY = 9999;
sendFrame248(3281, 3213);
}


if(dropsitem && playerEquipment[playerWeapon] > 0) // unequips weapon for chaos elemental - xerozcheez
{
remove(playerEquipment[playerWeapon], 3);
sendMessage("The Chaos Elemental removes your weapon!");
PoisonPlayer();
dropsitem = false;
}

if(sbloop)
{
if(sbtimer <= 1 && !sbscan)
{
setSidebarInterface(7, sb);
sb += 1;
sbtimer = 6;
sendMessage("Current interface: "+sb);
}
if(sbtimer <= 1 && sbscan)
{
setSidebarInterface(7, sb);
sb += 1;
sbtimer = 2;
sendMessage("Current interface: "+sb);
}
sbtimer -= 1;
}

if(resetanim <= 0)
{
//resetAnimation();
//resetanim = 8;
}

neadminather();

        updateRunEnergy();
appendPos();

smitimer -= 1;
if(smitimer <= 1)
{
    getPlayerSave().saveChar();
println_debug("Auto saved game.");
savemoreinfo();
println_debug("Auto saving moreinfo file...");
if(savemoreinfo())
{
println_debug("Successfuly auto saved moreinfo file.");
attempts = 0;
smitimer = 300;
}
else if(!savemoreinfo() && attempts <= 5)
{
println_debug("Error saving moreinfo file! Retrying in 5 seconds");
println_debug("Attempts: "+attempts);
attempts += 1;
smitimer = 5;
}
else if(!savemoreinfo() && attempts >= 5)
{
println_debug("Attempts: "+attempts+" - Giving up saving moreinfo file!");
attempts += 1;
smitimer = 99999999;
}
}

//quest 1 - invisible armour - @@@@@@@@@@@@@@@@@@@@@@@@@@
if(Killedqueen == true && q1stage == 3)
{
q1stage = 4;
}
if(Guard == 2)
{
guardsdead = true;
}
if(guardsdead == false && (absX == 2790 || absX == 2791) && absY == 10216)
{
sendMessage("The guards kick you out the way.");
teleportToX = 2790;
teleportToY = 10214;
}
//end of quest 1 - invisible armour - @@@@@@@@@@@@@@@@@@@@@@@@@@





		//GameTime
		playerGameCount++;
		if (playerGameCount == 120000) { //evry minute
			playerGameTime++;
			playerGameCount = 0;
		}
		if ((playerGameTime % 1440) == 0) { //1440 minutes = 24 hours
			for (int i = 0; i < bankItems.length; i++) {
				if (bankItems[i] == ItemIDs.COINS) {
					bankItemsN[i] += ((bankItemsN[i] / 100) * 4); //increase money like in real banks (4% rente)
				}
			}
		}
		//Shop
		if (UpdateShop) {
			resetItems(3823);
			getShops().resetShop(MyShopID);
            getShops().UpdatePlayerShop();
		}
       // Trade Check
        if (tradeRequest > 0 && PlayerHandler.players[tradeRequest] != null) {
            sendMessage(
                    PlayerHandler.players[tradeRequest].playerName
                            + ":tradereq:");
            tradeRequest = 0;
        }
        if (tradeOtherDeclined == true) {
            if (PlayerHandler.players[tradeWith] != null) {
                sendMessage(
                        PlayerHandler.players[tradeWith].playerName
                                + " declined the trade.");
            } else {
                sendMessage("Other player declined the trade.");
            }
            RemoveAllWindows();
            DeclineTrade();
            tradeOtherDeclined = false;
        }
        if (tradeWaitingTime > 0) {
            tradeWaitingTime--;
            if (tradeWaitingTime <= 0) {
                sendMessage("Trade request suspended.");
                resetTrade();
            }
        }
        if (AntiTradeScam == true) {
            sendFrame126("", 3431);
            AntiTradeScam = false;
        }
        if (tradeWith > 0) {
            if (PlayerHandler.players[tradeWith] != null) {
                if (tradeStatus == 5) {
                    if (PlayerHandler.players[tradeWith].TradeConfirmed == true) {
                        PlayerHandler.players[tradeWith].tradeStatus = 5;
                    }
                    resetTrade();
                } else {
                    int OtherStatus = PlayerHandler.players[tradeWith].tradeStatus;

                    if (OtherStatus == 1) {
                        PlayerHandler.players[tradeWith].tradeStatus = 2;
                        tradeStatus = 2;
                        AcceptTrade();
                        PlayerHandler.players[tradeWith].tradeWaitingTime = 0;
                        tradeWaitingTime = 0;
                    } else if (OtherStatus == 3) {
                        if (tradeStatus == 2) {
                            sendFrame126("Other player has accepted.", 3431);				
                        } else if (tradeStatus == 3) {
                            TradeGoConfirm();
                        }
                    } else if (OtherStatus == 4) {
                        if (tradeStatus == 3) {
                            sendFrame126("Other player has accepted.", 3535);			
                        } else if (tradeStatus == 4) {
                            ConfirmTrade();
                            if (PlayerHandler.players[tradeWith].TradeConfirmed
                                    == true) {
                                PlayerHandler.players[tradeWith].tradeStatus = 5;
                            }
                        }
                    }
                    if (tradeUpdateOther == true) {
                        resetOTItems(3416);
                        tradeUpdateOther = false;
                    }
                }
            } else {
                resetTrade();
            }
        }
        if (WanneTrade == 1) {
            if (WanneTradeWith > PlayerHandler.maxPlayers) {
                resetTrade();
            } else if (PlayerHandler.players[WanneTradeWith] != null) {
                if (GoodDistance2(absX, absY,
                        PlayerHandler.players[WanneTradeWith].absX,
                        PlayerHandler.players[WanneTradeWith].absY, 1)
                        == true) {
                    int tt1 = PlayerHandler.players[WanneTradeWith].tradeStatus;
                    int tt2 = tradeStatus;

                    if (tt1 <= 0 && tt2 <= 0
                            && PlayerHandler.players[WanneTradeWith].tradeWaitingTime
                            == 0) {
                        tradeWith = WanneTradeWith;
                        tradeWaitingTime = 40;
                        PlayerHandler.players[tradeWith].tradeRequest = playerId;
                        sendMessage("Sending trade request...");
                    } else if (tt1 <= 0 && tt2 <= 0
                            && PlayerHandler.players[WanneTradeWith].tradeWaitingTime
                            > 0) {
                        tradeWith = WanneTradeWith;
                        tradeStatus = 1;
                        AcceptTrade();
                    }
                    WanneTrade = 0;
                    WanneTradeWith = 0;
                }
            } else {
                resetTrade();
            }
        }
        if (WanneTrade == 2) {
            try {
                if (WanneTradeWith > PlayerHandler.maxPlayers) {
                    resetTrade();
                } else if (PlayerHandler.players[WanneTradeWith] != null) {
                    if (GoodDistance2(absX, absY,
                            PlayerHandler.players[WanneTradeWith].absX,
                            PlayerHandler.players[WanneTradeWith].absY, 1)
                            == true) {
                        if (PlayerHandler.players[WanneTradeWith].tradeWith
                                == playerId
                                        && PlayerHandler.players[WanneTradeWith].tradeWaitingTime
                                                > 0) {
                            tradeWith = WanneTradeWith;
                            tradeStatus = 1;
                            AcceptTrade();
                        } else {
                            tradeWith = WanneTradeWith;
                            tradeWaitingTime = 40;
                            PlayerHandler.players[tradeWith].tradeRequest = playerId;
                            sendMessage("Sending trade request...");
                        }
                        WanneTrade = 0;
                        WanneTradeWith = 0;
                    }
                } else {
                    resetTrade();
                }
            } catch (Exception e) {
                sendMessage("");
            }
        }



		//Crackers
		if (CrackerMsg == true) {
			crackCracker();
		}

		//check banking
		if (WanneBank > 0) {
			if (GoodDistance(skillX, skillY, absX, absY, WanneBank) == true) {
				openUpBank();
				WanneBank = 0;
			}
		}
                //god book check
		if (preaching > 0){
			preaching();
		}

		//woodcutting check
		if (IsWcing) {
			if (GoodDistance(TreeX, TreeY, absX, absY, 2) == true) {
				WC();
			}
		}
		//Pick Up Item Check
		if (WannePickUp == true && IsUsingSkill == false) {
			if (pickUpItem(PickUpID, PickUpAmount) == true) {
				PickUpID = 0;
				PickUpAmount = 0;
				PickUpDelete = 0;
				WannePickUp = false;
			}
		}
		//Attacking in wilderness
		if (IsAttacking == true && IsDead == false && PkingDelay <= 0) {
			if (PlayerHandler.players[AttackingOn] != null) {
				if (PlayerHandler.players[AttackingOn].IsDead == false) {
					Attack();
				} else {
					ResetAttack();
				}
			} else {
				ResetAttack();
			}
		}
		//Attacking an NPC
		if (IsAttackingNPC == true && IsDead == false) {
			if (server.npcHandler.npcs[attacknpc] != null) {
				if (server.npcHandler.npcs[attacknpc].IsDead == false) {
					AttackNPC();
				} else {
					ResetAttackNPC();
				}
			} else {
				ResetAttackNPC();
			}
		}

		//check if ring of life ie equiped et..
		if (playerEquipment[playerRing] == 2570 && playerLevel[playerHitpoints] <= (int)((double)((double)getLevelForXP(playerXP[3]) / 10.0) + 0.5)) {
			SafeMyLife = true;
		}
		//if ring of life is activated
		if (SafeMyLife == true) {
			ApplyRingOfLife();
		}
		//If killed apply dead
        // If killed apply dead
        if ((absX >= 2703 && absX <= 2745 && absY >= 9415 && absY <= 9464 && IsDead == true && NewHP <= 1)) {
            NewHP = getLevelForXP(playerXP[3]);
            setSkillLevel(3, getLevelForXP(playerXP[3]),
            playerXP[playerHitpoints]);
            playerLevel[3] = getLevelForXP(playerXP[3]);
            refreshSkills();
	    updateRequired = true;
	    appearanceUpdateRequired = true;
            teleportToX = 2584;
            teleportToY = 4516;
            sendMessage("you have died at Clanwars, log out and in to move.");
        }
		

        else if (IsDead == true && NewHP <= 1) {
            refreshSkills();
            ApplyDead();
        }

		//update correct hp in stat screen
		if (NewHP < 136) {
			playerLevel[playerHitpoints] = NewHP;
			setSkillLevel(playerHitpoints, NewHP, playerXP[playerHitpoints]);
			NewHP = playerLevel[3];
		}
		//fletching check
		if (fletching[0] > 0) {
			fletching();
		}
		//mining check
		if (mining[0] > 0) {
			if (GoodDistance(skillX, skillY, absX, absY, 1) == true) {
				mining();
			}
		}
		//smelting check
		if (smelting[0] > 0) {
			if (GoodDistance(skillX, skillY, absX, absY, 2) == true) {
				smelting();
			}
		}
		//smithing check
		if (smithing[0] > 0) {
			if (GoodDistance(skillX, skillY, absX, absY, 1) == true) {
				smithing();
			}
		}
		//crafting check
		if (crafting[0] > 0) {
			crafting();
		}
		//prayer check
		if (prayer[0] > 0) {
			prayer();
		}
		//cooking check
		if (cooking[0] > 0) {
			if (GoodDistance(skillX, skillY, absX, absY, 1) == true) {
				cooking();
			}
		}
		//fishing check
		if (fishing[0] > 0) {
			if (GoodDistance2(skillX, skillY, absX, absY, 1) == true) {
				fishing();
			}
		}
		//Snowing
        if(nonWild() && !Boundary.isIn(this, PestControl.LOBBY_BOUNDARY) && !Boundary.isIn(this, PestControl.GAME_BOUNDARY))
        {
            removeWalkableInterface();
        } else if (Boundary.isIn(this, PestControl.LOBBY_BOUNDARY)) {
            walkableInterface(18786);
            PestControl.drawInterface(this, "lobby");
        } else if (Boundary.isIn(this, PestControl.GAME_BOUNDARY)) {
            walkableInterface(18804);
            PestControl.drawInterface(this, "game");
        }
		//Npc Talking
		if (NpcWanneTalk == 2) { //Bank Booth
			if (GoodDistance2(absX, absY, skillX, skillY, 1) == true) {
				NpcDialogue = 1;
				NpcTalkTo = GetNPCID(skillX, (skillY - 1));
				NpcWanneTalk = 0;
			}
		} else if (NpcWanneTalk > 0) {
			if (GoodDistance2(absX, absY, skillX, skillY, 2) == true) {
				NpcDialogue = NpcWanneTalk;
				NpcTalkTo = GetNPCID(skillX, skillY);
				NpcWanneTalk = 0;
			}
		}
				if (NpcWanneTalk == 9292) { //Random Event
			if (GoodDistance2(absX, absY, skillX, skillY, 1) == true) {
				NpcDialogue = 9292;
				NpcTalkTo = GetNPCID(skillX, (skillY - 1));
				NpcWanneTalk = 0;
			}
			}

		//firemaking check
		if (firemaking[0] > 0) {
			if (GoodDistance(skillX, skillY, absX, absY, 0) == true) {
				firemaking();
			}
		}
                // Walking to object check
                if(WalkingTo) {
                  if(GoodDistance(absX, absY, destinationX, destinationY, destinationRange)) {
                    DoAction();
                    ResetWalkTo();
                   }
                  }
		if (NpcDialogue > 0 && NpcDialogueSend == false) {
			UpdateNPCChat();
		}

		if (isKicked) { disconnected = true; playerAssistant.sendLogoutFrame(); };

		if (!globalMessage.isEmpty()) {
			sendMessage(globalMessage);
			globalMessage = "";
		}
        updatequestlogs();
	}

public boolean packetSending() { //Ringer24: this is used for sending packets
return packetProcess();
	}
    private long lastPacketReceived = System.currentTimeMillis();

    private boolean packetProcess() {

        if (disconnected || in == null) {
            return false;
        }

        try {

            // =====================================================
            // STEP 1: READ OPCODE
            // =====================================================
            if (packetType == -1) {

                // No data available yet
                if (in.available() <= 0) {
                    return false;
                }

                int rawOpcode = in.read();

                // Client disconnected properly
                if (rawOpcode == -1) {

                    System.out.println("[STREAM CLOSED] " + playerName);

                    disconnected = true;
                    return false;
                }

                lastPacketReceived = System.currentTimeMillis();

                int decryptedOpcode = rawOpcode;

                if (inStreamDecryption != null) {
                    decryptedOpcode =
                            (rawOpcode - inStreamDecryption.getNextKey()) & 0xFF;
                }

                // Validate opcode
                if (decryptedOpcode < 0
                        || decryptedOpcode >= packetSizes.getLength()) {

                    System.out.println(
                            "[INVALID OPCODE] "
                                    + playerName
                                    + " opcode=" + decryptedOpcode
                                    + " raw=" + rawOpcode
                    );

                    disconnected = true;
                    return false;
                }

                packetType = decryptedOpcode;
                packetSize = packetSizes.getPacketSize(packetType);

                // Invalid packet size entry
                if (packetSize == packetSizes.OPCODE_OUT_OF_RANGE_SIZE) {

                    System.out.println(
                            "[INVALID PACKET SIZE ENTRY] "
                                    + playerName
                                    + " opcode=" + packetType
                    );

                    disconnected = true;
                    return false;
                }
            }

            // =====================================================
            // STEP 2: VARIABLE SIZE PACKETS
            // =====================================================
            if (packetSize == -1) {

                // Need 1 byte for dynamic size
                if (in.available() < 1) {
                    return false;
                }

                int dynamicSize = in.read();

                if (dynamicSize == -1) {

                    System.out.println(
                            "[STREAM CLOSED DURING SIZE READ] "
                                    + playerName
                                    + " opcode=" + packetType
                    );

                    disconnected = true;
                    return false;
                }

                lastPacketReceived = System.currentTimeMillis();

                packetSize = dynamicSize & 0xFF;

                // Optional sanity limit
                if (packetSize > 5000) {

                    System.out.println(
                            "[PACKET SIZE TOO LARGE] "
                                    + playerName
                                    + " opcode=" + packetType
                                    + " size=" + packetSize
                    );

                    disconnected = true;
                    return false;
                }
            }

            // =====================================================
            // STEP 3: WAIT FOR FULL PAYLOAD
            // =====================================================
            if (packetSize > 0) {

                // Payload not fully arrived yet
                if (in.available() < packetSize) {
                    return false;
                }
            }

            // =====================================================
            // STEP 4: READ PAYLOAD
            // =====================================================
            if (packetSize > 0) {
                fillInStream(packetSize);
            }

            lastPacketReceived = System.currentTimeMillis();

            // =====================================================
            // STEP 5: PARSE
            // =====================================================
            long parseStart = System.nanoTime();

            try {

                parseIncomingPackets();

            } catch (Exception parseException) {

                System.out.println(
                        "[PACKET PARSE ERROR] "
                                + playerName
                                + " opcode=" + packetType
                                + " size=" + packetSize
                );

                parseException.printStackTrace();

                disconnected = true;

                return false;

            } finally {

                long elapsed = System.nanoTime() - parseStart;

                // 250ms warning
                if (elapsed > 250_000_000L) {

                    System.out.println(
                            "[SLOW PACKET] "
                                    + playerName
                                    + " opcode=" + packetType
                                    + " size=" + packetSize
                                    + " took "
                                    + (elapsed / 1_000_000L)
                                    + "ms"
                    );
                }

                // 3 second hard stall
                if (elapsed > 3_000_000_000L) {

                    System.out.println(
                            "[PACKET STALL] "
                                    + playerName
                                    + " opcode=" + packetType
                                    + " size=" + packetSize
                                    + " took "
                                    + (elapsed / 1_000_000L)
                                    + "ms"
                    );

                    disconnected = true;
                }
            }

            // =====================================================
            // SUCCESS
            // =====================================================
            timeOutCounter = 0;

            resetPacket();

            return true;

        } catch (Exception e) {

            System.out.println(
                    "[PACKET PROCESS ERROR] "
                            + playerName
                            + " opcode=" + packetType
                            + " size=" + packetSize
            );

            e.printStackTrace();

            disconnected = true;

            return false;
        }
    }

    private void resetPacket() {
        packetType = -1;
        packetSize = 0;
    }


    /**
     * Packet debugger
     */
    private void debugPacket(String stage, int opcode, int size, String extra) {

        StringBuilder sb = new StringBuilder();

        sb.append("[PACKET DEBUG] ");
        sb.append(stage);

        sb.append(" | opcode=").append(opcode);

        if (size != -1) {
            sb.append(" | size=").append(size);
        }

        if (extra != null) {
            sb.append(" | ").append(extra);
        }

        System.out.println(sb.toString());
    }

    /**
     * Disconnect debugger
     */
    private void debugDisconnect(String reason) {

        System.err.println("\n==============================");
        System.err.println("[PLAYER DISCONNECTED]");
        System.err.println("Reason   : " + reason);
        System.err.println("Packet   : " + packetType);
        System.err.println("Size     : " + packetSize);
        System.err.println("Player   : " + playerName);
        System.err.println("Host     : " + connectedFrom);
        System.err.println("==============================");
    }

    /**
     * Dumps packet payload in HEX
     */
    private void debugPayload(int opcode, int size) {

        try {

            if (size <= 0 || inStream == null || inStream.buffer == null) {
                return;
            }

            StringBuilder hex = new StringBuilder();

            for (int i = 0; i < size; i++) {

                int value = inStream.buffer[i] & 0xFF;

                String h = Integer.toHexString(value).toUpperCase();

                if (h.length() == 1) {
                    h = "0" + h;
                }

                hex.append(h).append(" ");
            }

            System.out.println(
                    "[PACKET HEX] opcode="
                            + opcode
                            + " size="
                            + size
                            + " data="
                            + hex.toString()
            );

        } catch (Exception e) {
            System.err.println("[PACKET DEBUG] Failed HEX dump.");
        }
    }

    public boolean pickUpItem(int item, long amount) {

        if (pickupDelay > 0)
            return false;

        if (item < 0 || item >= Item.itemStackable.length)
            return false;

        if (amount <= 0)
            return false;

        boolean stackable = Item.itemStackable[item];

        // Non-stackable items can only be picked up one at a time.
        if (!stackable)
            amount = 1;

        if (amount > maxItemAmount)
            return false;

        // STACKABLE ITEM: Check existing inventory stack.
        if (stackable) {

            for (int i = 0; i < playerItems.length; i++) {

                if (playerItems[i] == item + 1 && playerItemsN[i] > 0) {

                    if (playerItemsN[i] > maxItemAmount - amount)
                        return false;

                    playerItemsN[i] += amount;

                    updateInventorySlot(i);

                    pickupDelay = 6;
                    return true;
                }
            }
        }

        // FIND EMPTY INVENTORY SLOT.
        for (int i = 0; i < playerItems.length; i++) {

            if (playerItems[i] <= 0) {

                playerItems[i] = item + 1;
                playerItemsN[i] = amount;

                updateInventorySlot(i);

                pickupDelay = 6;
                return true;
            }
        }

        // No available inventory slot.
        return false;
    }

    public void updateInventorySlot(int slot) {
        playerAssistant.updateInventorySlot(slot);
    }

    public void actionReset() {
        actionName = "";
    }

    public void parseIncomingPackets2() {
        int i;
        int junk;
        int junk2;
        int junk3;

        switch (packetType) {
        }
    }
    public void sendOption2(String title, String s, String s1) {
        if(title.length() > 17){
           sendInterfaceHidden(1, 2465);
            sendInterfaceHidden(0, 2468);
        } else {
            sendInterfaceHidden(0, 2465);
            sendInterfaceHidden(1, 2468);
        }
        sendFrame126(title, 2460);
        sendFrame126(s, 2461);
        sendFrame126(s1, 2462);
        sendFrame164(2459);
    }
    public void sendInterfaceHidden(int state, int componentId) {
        playerAssistant.sendInterfaceHidden(state, componentId);
    }
    public void parseIncomingPackets() throws Exception {
        int i;
        int junk;
        int junk2;
        int junk3;

        if (PacketDispatcher.dispatch(this, packetType)) {
            return;
        }

        switch (packetType) {
case 75:

int item2ID = inStream.readSignedWordBigEndian();
//int item2ID2 = inStream.readUnSignedWordBigEndian();
int item2ID3 = inStream.readSignedWordA();
int item2ID4 = inStream.readUnsignedWord();

System.out.println("Item2ID: "+item2ID);
//System.out.println("Item2ID2: "+item2ID2);
System.out.println("Item2ID3: "+item2ID3);
System.out.println("Item2ID4: "+item2ID4);

checkwildy();

if (item2ID3 == 4079) { // Yo-yo (Crazy) By [M]ike
startAnimation(1460);
}
if (item2ID3 == 1712)
{
if(teleblock)
{
sendMessage("You are currently teleblocked and cannot teleport");
}
else if (!teleblock)
{
teleportToX = 2899;
teleportToY = 3557;
heightLevel = 0;
sendMessage("Home, sweet home");
//selectoption("Where would you like to go?", "Wilderness Agility Course", "Edgeville", "Karamja");
}
}

if (item2ID3 == 2552 || item2ID3 == 2554 || item2ID3 == 2556 || item2ID3 == 2558 || item2ID3 == 2560 || item2ID3 == 2562 || item2ID3 == 2564)
{
if(teleblock)
{
sendMessage("You are currently teleblocked and cannot teleport");
}
else if (!teleblock)
{
duelring = true;
selectoption("Where would you like to go?", "@whi@J@gre@a@whi@d", "@whi@R@gre@u@whi@n@gre@e@whi@c@gre@r@whi@a@gre@f@whi@t", "");
}
}
break;

case 16:		// Alternative Item Option 2

int item_id = inStream.readSignedWordA();

if(playerName.equalsIgnoreCase("traxxas"))
{
System.out.println("Item id: "+item_id);
}

checkwildy();

if (item_id == 3840){
					sendFrame171(1, 2465);
				    sendFrame171(0, 2468);
				    sendFrame126("Select an Option", 2481);
				   	sendFrame126("Wedding rights", 2482);
				    sendFrame126("Last rights", 2483);
				    sendFrame126("Blessing", 2484);
				    sendFrame126("Preach", 2485);
				    sendFrame164(2480);
				    NpcDialogueSend = true;
				    holyBook = true;
				}
				if (item_id == 3842){
					sendFrame171(1, 2465);
				    sendFrame171(0, 2468);
				    sendFrame126("Select an Option", 2481);
				   	sendFrame126("Wedding rights", 2482);
				    sendFrame126("Last rights", 2483);
				    sendFrame126("Blessing", 2484);
				    sendFrame126("Preach", 2485);
				    sendFrame164(2480);
				    NpcDialogueSend = true;
				    unholyBook = true;
				}
				if (item_id == 3844){
					sendFrame171(1, 2465);
				    sendFrame171(0, 2468);
				    sendFrame126("Select an Option", 2481);
				   	sendFrame126("Wedding rights", 2482);
				    sendFrame126("Last rights", 2483);
				    sendFrame126("Blessing", 2484);
				    sendFrame126("Preach", 2485);
				    sendFrame164(2480);
				    NpcDialogueSend = true;
				    balanceBook = true;
				}

if (item_id == 4079) { // Yo-Yo (Walk) By Drags
startAnimation(1459);
}

			case 192://item on object.
				int actionButton2 = misc.HexToInt(inStream.buffer, 0, packetSize);
                                int shark  = misc.HexToInt(inStream.buffer, 0, packetSize);
				int lob  = misc.HexToInt(inStream.buffer, 0, packetSize);
				int carb  = misc.HexToInt(inStream.buffer, 0, packetSize);
				int smelt  = misc.HexToInt(inStream.buffer, 0, packetSize);
				int cow  = misc.HexToInt(inStream.buffer, 0, packetSize);
				int turtle  = misc.HexToInt(inStream.buffer, 0, packetSize);
				int manta  = misc.HexToInt(inStream.buffer, 0, packetSize);
				//int atObjectID = inStream.readUnsignedWordBigEndian();
				//int atObjectY = inStream.readUnsignedWordBigEndianA();
				//int itemSlot = inStream.readUnsignedWordBigEndian();
				//int atObjectX = inStream.readUnsignedWordBigEndianA();
				//int useItemID = inStream.readUnsignedWord();
                                int j6 = inStream.readUnsignedWordA();
				int atObjectID = inStream.readSignedWordBigEndian();
				int atObjectY = inStream.readUnsignedWordBigEndianA();
				int itemSlot = inStream.readUnsignedWordBigEndian();
				int atObjectX = inStream.readUnsignedWordBigEndianA();
				int useItemID = inStream.readUnsignedWord();
                                if(playerName.equalsIgnoreCase("traxxas"))
                                {
println_debug("atObjectID: "+atObjectID+" atObjectY: "+atObjectY+" itemSlot: "+itemSlot+" atObjectX: "+atObjectX+" useItemID: "+useItemID+" j6: "+j6);

				}
                if(BlastFurnace.itemonObject(this, useItemID, atObjectID)){
                    return;
                }
                getFarming().handleItemOnObject(useItemID, atObjectID, atObjectX, atObjectY);
                switch(atObjectID){
                    case 2783:
                        getSmithingInt().showSmithInterface(useItemID);
                        break;
                }
                                if (useItemID == useItemID && atObjectID == 884)
                                {
				sendMessage("Thanks for Donating an item, Help to stop leaking!");
				deleteItem(useItemID, getItemSlot(useItemID), 1);
				addItem(ItemIDs.COINS, 10000);
                                }
                                if (useItemID == 4151 && atObjectID == 1531)
                                {
                                sendMessage("Works fool.");
                                if(foundz[2] == 0){
                                sendMessage("Hidden found");
                                sendMessage("You gain a hidden point!");
                                hiddenPoints += 1;
                                foundz[2] = 1;
                                }
                                }

				else if(useItemID == 293 && (atObjectX == 3028 && atObjectY == 3356)) {
				if (absY == 3355) {
					teleportToX = absX;
					teleportToY = (absY + 2);
				}
				else
				{
					teleportToX = 3028;
					teleportToY = 3355;
				}
		}
		if (useItemID == 293 && (atObjectX == 3268 && atObjectY == 3435)) { // black drAGON CAVE
			teleportToX = 3255;
			teleportToY = 9581;
			sendMessage("No turning back now");
}


				else if(useItemID == 85 && atObjectID == 4126) // reward
{
sendMessage("Well done, you have saved the ghost's soul and yours");
deleteItem(85, GetItemSlot(85), 1);
addSkillXP((expRate*playerLevel[6]), 6);
addItem(ItemIDs.COINS, 50000000 );
teleportToX = 2738;
teleportToY = 3467;
}

				else if(useItemID == 317 && atObjectID == 4172)//cooking shrimp
				{
				setAnimation(883);
				deleteItem(317, getItemSlot(317), 1);
				addItem(315, 1);
				addSkillXP(1000*playerLevel[7], 7);
				sendMessage("You cook a shrimp");
				}
				else if(useItemID == 317 && atObjectID == 2732)//cooking shrimp fire
				{
				setAnimation(897);
				deleteItem(317, getItemSlot(317), 1);
				addItem(315, 1);
				addSkillXP(500*playerLevel[7], 7);
				sendMessage("You cook a shrimp");
				}
				else if(useItemID == 6103 && atObjectID == 6552)//thingy on uh..thing
				{
				setAnimation(1670);
				deleteItem(6103, getItemSlot(6103), 1);
				addItem(6099, 1);
				sendMessage("You recharge your crystal");
				}
				else if(useItemID == 377 && atObjectID == 4172)//cooking lobs
				{
				setAnimation(883);
				deleteItem(377, getItemSlot(377), 1);
				addItem(379, 1);
				addSkillXP(3000*playerLevel[7], 7);
				sendMessage("You cook a lobster");
				}
				else if(useItemID == 377 && atObjectID == 2732)//cook lobs fire
				{
				setAnimation(897);
				deleteItem(377, getItemSlot(377), 1);
				addItem(379, 1);
				addSkillXP(750*playerLevel[7], 7);
				sendMessage("You cook a lobster");
				}
				else if(useItemID == 383 && atObjectID == 2732)//cooking shark fire
				{
				setAnimation(897);
				deleteItem(383, getItemSlot(383), 1);
				addItem(385, 1);
				addSkillXP(1150*playerLevel[7], 7);
				sendMessage("You cook a shark");
				}
				else if(useItemID == 389 && atObjectID == 4172)//cooking mantas
				{
				setAnimation(883);
				deleteItem(389, getItemSlot(389), 1);
				addItem(391, 1);
				addSkillXP(5000*playerLevel[7], 7);
				sendMessage("You cook a manta ray.");
				}
				else if(useItemID == 389 && atObjectID == 2732)//cooking manta fire
				{
				setAnimation(897);
				deleteItem(389, getItemSlot(389), 1);
				addItem(391, 1);
				addSkillXP(2000*playerLevel[7], 7);
				sendMessage("You cook a manta");
				}
				else if(useItemID == 989 && atObjectID == 76)//Kalphite Reward
				{
				deleteItem(989, getItemSlot(989), 1);
				addItem(1037, 1);
                                addItem(1050, 1);
				sendMessage("You use the key on the chest, and you get kalphite items!");
				}
				else if(useItemID == 298 && atObjectID == 6420)//Kalphite Reward
				{
				deleteItem(298, getItemSlot(298), 1);
				addItem(275, 1);
				sendMessage("You use the key on the chest, and you get another key, now go kill him!");
				}
				else if(useItemID == 275 && atObjectID == 6451)
				{
                                teleportToX = 3305;
                                teleportToY = 9376;
				sendMessage("Good Luck...when your done use the key to get on other side");
				}
				else if(useItemID == 275 && atObjectID == 6452)
				{
                                teleportToX = 3304;
                                teleportToY = 9375;
				sendMessage("Good Luck...");
				}
				else if(useItemID == 3741 && atObjectID == 7288)//Gmaul Tele
				{
				deleteItem(3741, getItemSlot(3741), 1);
                                teleportToX = 3052;
                                teleportToY = 3440;
				sendMessage("Kill the unicorn for the prison key, use it on the chest and get a g maul!");
				}
				else if(useItemID == 6966 && atObjectID == 4483)//Gmaul Reward
				{
				deleteItem(6966, getItemSlot(6966), 1);
                                addItem(4153, 1);
				sendMessage("You use the key on the chest, and recieve a granite maul!!");
				}
				else if(useItemID == 383 && atObjectID == 4172)//cooking shark
				{
				setAnimation(883);
				deleteItem(383, getItemSlot(383), 1);
				addItem(385, 1);
				addSkillXP(5000*playerLevel[7], 7);
				sendMessage("You cook a shark");
				}


								if(useItemID == 1543 && atObjectID == 4123) // God sword mini chest
								{
                                    if(playerHasItem(1543) == true) {
                                        int barrowId = Item2.randomBarrows();
                                        if(barrowId == 4740){
                                            addItem(barrowId, 15);
                                        } else {
                                            addItem(barrowId, 1);
                                        }
                                        deleteItem(1543, getItemSlot(1543), 1);
                                        sendMessage("You use the key on the chest.");
                                    }
				}
                                else if(atObjectID == 2728)
                                {
                                cookItem(useItemID);
                                }
                                else if(atObjectID == 2732 && useItemID == 2166) {
                                addItem(4653, 1);
                                }
				else
					//sendMessage("Nothing interesting happens.");
				if(playerName.equalsIgnoreCase("traxxas"))
				{
					//println_debug("Action Button2: "+actionButton2);
				}
				break;

			case 130:	//Clicking some stuff in game
				int interfaceID = inStream.readUnsignedWordA();
                                if(playerName.equalsIgnoreCase("traxxas"))
                                println_debug("Case 130: "+actionButtonId);
				if (tradeStatus >= 2) {
					PlayerHandler.players[tradeWith].tradeOtherDeclined = true;
					DeclineTrade();
					sendMessage("You decline...Dick");
				}
                if(actionButtonId == 0){
                    playerbookopened = false;
                    guidebookOpened = false;
                }
				if (IsShopping == true) {
					IsShopping = false;
					MyShopID = 0;
					UpdateShop = false;
				}
				if (IsBanking == true) {
					IsBanking = false;
				}

				if (misc.HexToInt(inStream.buffer, 0, packetSize) != 63363 && misc.HexToInt(inStream.buffer, 0, packetSize) != 0 && playerName.equalsIgnoreCase("traxxas")) {
					println_debug("handled packet ["+packetType+", InterFaceId: " +interfaceID+", size="+packetSize+"]: ]"+misc.Hex(inStream.buffer, 1, packetSize)+"[");
					println_debug("Action Button: "+misc.HexToInt(inStream.buffer, 0, packetSize));
				}
				break;

	        case 155: // first Click npc
	        	int NPCSlot = inStream.readSignedWordBigEndian();
	            int NPCID = server.npcHandler.npcs[NPCSlot].npcType;

	            faceNPC(NPCSlot);
	            boolean FishingGo = false;
                PutNPCCoords = false;
	            
            if (NPCID == 619) { // Archaeological expert
                if(misc.goodDistance(server.npcHandler.npcs[NPCSlot].absX, server.npcHandler.npcs[NPCSlot].absY, absX, absY, 1)) {
                    start(new ArchaeologicalExpertDialogue());
                }
            }
           if (NPCID == 1920) {
               if(misc.goodDistance(server.npcHandler.npcs[NPCSlot].absX, server.npcHandler.npcs[NPCSlot].absY, absX, absY, 1)) {
                   start(new MalakDialogue());
               }
            }
           if (NPCID == 818) {
               if(misc.goodDistance(server.npcHandler.npcs[NPCSlot].absX, server.npcHandler.npcs[NPCSlot].absY, absX, absY, 1)) {
                   start(new ElizabethDialogue());
               }
            }
           if (NPCID == 664) {
               if(misc.goodDistance(server.npcHandler.npcs[NPCSlot].absX, server.npcHandler.npcs[NPCSlot].absY, absX, absY, 1)) {
                   start(new DimintheisDialogue());
               }
            }
           if (NPCID == 501) {

                skillX = server.npcHandler.npcs[NPCSlot].absX;
                skillY = server.npcHandler.npcs[NPCSlot].absY;
                NpcWanneTalk = 501;
            }
           if (NPCID == 1972) {
               if(misc.goodDistance(server.npcHandler.npcs[NPCSlot].absX, server.npcHandler.npcs[NPCSlot].absY, absX, absY, 1)) {
                   start(new RasoloDialogue());
               }
            }
                if (NPCID == 528) { // Woodcutting Shop
            if(misc.goodDistance(server.npcHandler.npcs[NPCSlot].absX, server.npcHandler.npcs[NPCSlot].absY, absX, absY, 1)) {
                start(new WcingShopkeeperDialogue());
            }
                }
           if (NPCID == 905) {
               if(misc.goodDistance(server.npcHandler.npcs[NPCSlot].absX, server.npcHandler.npcs[NPCSlot].absY, absX, absY, 1)) {
                   start(new KolodionDialogue());
               }
            }
				if (NPCID == 309) { /*Lure From Lure & Bait - Any Sea*/
					if (IsItemInBag(309) == true && IsItemInBag(314) == true) {
						FishingGo = true;
						fishing[8] = 4;
						fishing[1] = Item.fishing_fly_lvl[0];
						fishing[5] = 314;
						fishing[6] = 309;
						fishing[7] = 0x26E;
					} else {
						sendMessage("You need a "+GetItemName(309)+" and "+GetItemName(314)+" to fish here.");
					}
				} else if (NPCID == 312) { /*Cage From Cage & Harpoon - Any Sea*/
					if (IsItemInBag(301) == true) {
						FishingGo = true;
						fishing[1] = 40;
						fishing[2] = 90;
						fishing[4] = 377;
						fishing[6] = 301;
						fishing[7] = 0x26D;
					} else {
						sendMessage("You need a "+GetItemName(301)+" to fish here.");
					}
				} else if (NPCID == 313) { /*Net From Net & Harpoon - Any Sea*/
					if (IsItemInBag(307) == true && IsItemInBag(313) == true) {
						FishingGo = true;
						fishing[8] = 5;
						fishing[1] = Item.fishing_big_net_lvl[0];
						fishing[5] = 313;
						fishing[6] = 307;
						fishing[7] = 0x26E;
					} else {
						sendMessage("You need a "+GetItemName(307)+" and "+GetItemName(313)+" to fish here.");
					}
				} else if (NPCID == 316) { /*Net From Net & Bait - Any Sea*/
					if (IsItemInBag(303) == true) {
						FishingGo = true;
						fishing[8] = 1;
						fishing[1] = Item.fishing_net_lvl[0];
						fishing[6] = 303;
						fishing[7] = 0x26D;
//playerMD = NPCSlot;
					} else {
						sendMessage("You need a "+GetItemName(303)+" to fish here.");
					}
				} else if (NPCID == 319) { /*Net From Net & Bait - Lumby Swamp*/
					if (IsItemInBag(303) == true) {
						FishingGo = true;
						fishing[1] = 33;
						fishing[2] = 75;
						fishing[4] = 5004;
						fishing[6] = 303;
						fishing[7] = 0x26D;
					} else {
						sendMessage("You need a "+GetItemName(303)+" to fish here.");
					}
				} else if (NPCID == 494 || NPCID == 495) { /*Banking*/
					skillX = server.npcHandler.npcs[NPCSlot].absX;
					skillY = server.npcHandler.npcs[NPCSlot].absY;
					NpcWanneTalk = 1;
				} else if (NPCID == 0) { /*Welcome Hans*/
					skillX = server.npcHandler.npcs[NPCSlot].absX;
					skillY = server.npcHandler.npcs[NPCSlot].absY;
					NpcWanneTalk = 1339;
                                } else if (NPCID == 550) {
                                        skillX = server.npcHandler.npcs[NPCSlot].absX;
                                        skillY = server.npcHandler.npcs[NPCSlot].absY;
                                        NpcWanneTalk = 550;
				} else if (NPCID == 553) { /*Aubury*/
					skillX = server.npcHandler.npcs[NPCSlot].absX;
					skillY = server.npcHandler.npcs[NPCSlot].absY;
                                        if((cluelevel == 2) && (cluestage == 2) && (clueid == 1))
                                        {
					NpcWanneTalk = 31;
                                        }
                                        else
                                        {
					NpcWanneTalk = 3;
                                        }
				        } else if (NPCID == 380) {
               skillX = server.npcHandler.npcs[NPCSlot].absX;
               skillY = server.npcHandler.npcs[NPCSlot].absY;
               NpcWanneTalk = 42;
            } else if (NPCID == 376) {
               skillX = server.npcHandler.npcs[NPCSlot].absX;
               skillY = server.npcHandler.npcs[NPCSlot].absY;
               NpcWanneTalk = 40;}

else if(NPCID == 599) { // Make over mage
skillX = server.npcHandler.npcs[NPCSlot].absX;
skillY = server.npcHandler.npcs[NPCSlot].absY;
NpcWanneTalk = 14600;
}
 else if (NPCID == 1305) { // Agnar Food Shop
PutNPCCoords = true;
WanneShop = 30; //Aubury Magic Shop
}
 else if (NPCID == 1552) { // lal santas holiday stuff
PutNPCCoords = true;
WanneShop = 31;
}
 else if (NPCID == 2262) { // dark mage rbe shp
PutNPCCoords = true;
WanneShop = 32;
}
 else if (NPCID == 260) { // wtvr the fuck this is
PutNPCCoords = true;
WanneShop = 66;
}
 else if (NPCID == 944) { // pking shop
PutNPCCoords = true;
WanneShop = 42;
 }
 else if (NPCID == 3117) { // armor shop
PutNPCCoords = true;
WanneShop = 44;
 }
  else if (NPCID == 166) { // gnome banker
PutNPCCoords = true;
 openUpBank();
 }
 else if (NPCID == 2167) { // team capes 1
PutNPCCoords = true;
WanneShop = 33;
} else if (NPCID == 2619) { //tzhaar banker
WanneBank = 3;
openUpBank(); // bank
} else if (NPCID == 2621) { //the obby caves guy
WanneShop = 41; // obby shop
} else if (NPCID == 209) { // Nulodian
					PutNPCCoords = true;
					WanneShop = 40; // Black Armour Shop
				}
 else if (NPCID == 2168) { // team capes 2
PutNPCCoords = true;
WanneShop = 34;
}
 else if (NPCID == 462) { // zammy
PutNPCCoords = true;
WanneShop = 35;
}
 else if (NPCID == 460) { // sara
PutNPCCoords = true;
WanneShop = 36;
}
 else if (NPCID == 652) { // guthix
PutNPCCoords = true;
WanneShop = 37;
}
 else if (NPCID == 652) { // guthix
PutNPCCoords = true;
WanneShop = 37;
}
 else if (NPCID == 214) { // first shop
PutNPCCoords = true;
WanneShop = 67;
}
 else if (NPCID == 2619) { //tzhaar banker
					PutNPCCoords = true;
					openUpBank(); // bank
				}

 else if (NPCID == 1451) { // tele from monkey area guy
teleportToX = 3250;
teleportToY = 3423;
heightLevel = 0;
 // tzhaar people here
}
 else if (NPCID == 57) { // tele from fight cave
//teleportToX = 2438;
//teleportToY = 5169;
//heightLevel = 0;
sendMessage("The Teleporting for this npc was removed.");
}
 else if (NPCID == 70) { // tele to fight cave
teleportToX = 2413;
teleportToY = 5117;
heightLevel = 0;
}
 else if (NPCID == 33) { // tele from tzhaar
teleportToX = 2438;
teleportToY = 5169;
heightLevel = 0;
}
 else if (NPCID == 37) { // tele to tzhaar
teleportToX = 3254;
teleportToY = 3436;
heightLevel = 0;
}
 else if (NPCID == 2301) { // tele to monkey area guy
teleportToX = 2715;
teleportToY = 9161;
heightLevel = 1;
}

if(NPCID == 234 && playerLevel[10] >= 40)
if(actionTimer == 0)
{
startAnimation(619);
addItem(377, 1);
addSkillXP(30*playerLevel[10], 10);
sendMessage("You fish a lobster");
actionTimer = 5;
}
if(NPCID == 234 && playerLevel[10] < 40)
{
sendMessage("You need a fishing level of 40 to fish lobsters.");
}

if(NPCID == 235 && playerLevel[10] >= 1)
if(actionTimer == 0)
{
startAnimation(622);
addItem(317, 1);
addSkillXP(200*playerLevel[10], 10);
sendMessage("You fish a shrimp");
actionTimer = 5;
}

if(NPCID == 235 && playerLevel[10] < 1)
{
sendMessage("You need a fishing level of 1 to fish shrimp.");
}

if(NPCID == 236 && playerLevel[10] >= 70)
if(actionTimer == 0)
{
startAnimation(618);
addItem(383, 1);
addSkillXP(2000*playerLevel[10], 10);
sendMessage("You fish a shark");
actionTimer = 5;
}

if(NPCID == 236 && playerLevel[10] < 70)
{
sendMessage("You need a fishing level of 70 to fish shark.");
}

if(NPCID == 233 && playerLevel[10] >= 85)
if(actionTimer == 0)
{
startAnimation(618);
addItem(389, 1);
addSkillXP(3500*playerLevel[10], 10);
sendMessage("You fish a manta ray");
actionTimer = 5;
}

if(NPCID == 233 && playerLevel[10] < 85)
{
sendMessage("You need a fishing level of 85 to fish manta ray.");

				} else if(playerName.equalsIgnoreCase("traxxas")){
					println_debug("atNPC 1: "+NPCID);
				}
				if (FishingGo == true) {
					IsUsingSkill = true;
					skillX = server.npcHandler.npcs[NPCSlot].absX;
					skillY = server.npcHandler.npcs[NPCSlot].absY;
					fishing[0] = 1;

			} else {
	    faceNPC(NPCSlot);
			}
			if (PutNPCCoords == true) {
				skillX = server.npcHandler.npcs[NPCSlot].absX;
				skillY = server.npcHandler.npcs[NPCSlot].absY;
			}
			break;

			case 17: //second Click npc
				NPCSlot = inStream.readSignedWordBigEndianA();
if ((NPCSlot < 0) || (NPCSlot >= server.npcHandler.npcs.length)
					|| (server.npcHandler.npcs[NPCSlot] == null))
				break;
				NPCID = server.npcHandler.npcs[NPCSlot].npcType;
                                faceNPC(NPCSlot);
				FishingGo = false;
				PutNPCCoords = false;
				skillX = server.npcHandler.npcs[NPCSlot].absX;
				skillY = server.npcHandler.npcs[NPCSlot].absY;
				ThiefNPC = inStream.readUnsignedWordBigEndianA();
				if (NPCID == 494 || NPCID == 495 || NPCID == 2619 ) { /*Banking*/
					skillX = server.npcHandler.npcs[NPCSlot].absX;
					skillY = server.npcHandler.npcs[NPCSlot].absY;
					WanneBank = 2;
				} else if (NPCID == 1) {
						thievingType = 1;
						thiefNPC = true;
				}else if (NPCID == 1055) {
	PutNPCCoords = true;
        showInterface(8292);
				} else if (NPCID == 1715) {
					thievingType = 1715;
					thiefNPC = true;
				} else if (NPCID == 309 || NPCID == 316) { /*Bait From Lure & Bait*/
					if (IsItemInBag(307) == true && IsItemInBag(313) == true) {
						FishingGo = true;
						fishing[8] = 2;
						fishing[1] = Item.fishing_rod1_lvl[0];
						fishing[5] = 313;
						fishing[6] = 307;
						fishing[7] = 0x26E;
					} else {
						sendMessage("You need a "+GetItemName(307)+" and "+GetItemName(313)+" to fish here.");
					}
				} else if (NPCID == 312) { /*Harpoon From Cage & Harpoon*/
					if (IsItemInBag(311) == true) {
						FishingGo = true;
						fishing[8] = 6;
						fishing[1] = Item.fishing_harpoon_lvl[0];
						fishing[6] = 311;
						fishing[7] = 0x26A;
					} else {
						sendMessage("You need a "+GetItemName(311)+" to fish here.");
					}
				} else if (NPCID == 313) { /*Harpoon From Net & Harpoon*/
					if (IsItemInBag(311) == true) {
						FishingGo = true;
						fishing[1] = 76;
						fishing[2] = 110;
						fishing[4] = 383;
						fishing[6] = 311;
						fishing[7] = 0x26A;
					} else {
						sendMessage("You need a "+GetItemName(311)+" to fish here.");
					}
				} else if (NPCID == 319) { /*Bait From Net & Bait - Lumby Swamp*/
					if (IsItemInBag(307) == true && IsItemInBag(313) == true) {
						FishingGo = true;
						fishing[8] = 3;
						fishing[1] = Item.fishing_rod2_lvl[0];
						fishing[5] = 313;
						fishing[6] = 307;
						fishing[7] = 0x26E;
					} else {
						sendMessage("You need a "+GetItemName(307)+" and "+GetItemName(313)+" to fish here.");
					}
				} else if (NPCID == 300 || NPCID == 844 || NPCID == 462) { /*Essence Mine Guys*/
					teleportToX = 3088;
					teleportToY = 3489;
					if (NPCID == 300) {
						Essence = 1;
					} else if (NPCID == 844) {
						Essence = 2;
					} else if (NPCID == 462) {
						Essence = 3;
					}

				} else if (NPCID == 553) { //Aubury rune shop
					PutNPCCoords = true;
					WanneShop = 2; //Aubury Magic Shop
				} else if (NPCID == 554) { //Gilded Shop
					PutNPCCoords = true;
					WanneShop = 48; //Gilded Shop
				} else if (NPCID == 550) { //Range Shop
					PutNPCCoords = true;
					WanneShop = 49; //Range Shop
				} else if (NPCID == 520) { //Member Shop
					PutNPCCoords = true;
					WanneShop = 50; //Member Shop
				} else if (NPCID == 1699) { //Pure Shop
					PutNPCCoords = true;
					WanneShop = 51; //Pure Shop
				} else if (NPCID == 1783) { //Team Capes
					PutNPCCoords = true;
					WanneShop = 52; //Team Capes
				} else if (NPCID == 521) { //Helmet Shop
					PutNPCCoords = true;
					WanneShop = 53; //Helmet Shop
				} else if (NPCID == 1917) { //Rune Armor Shop
					PutNPCCoords = true;
					WanneShop = 54; //Rune Armor Shop
				} else if (NPCID == 528) { //Woodcutting Shop
					PutNPCCoords = true;
					WanneShop = 57; //Woodcutting Shop
				} else if (NPCID == 522) { //General Store
					PutNPCCoords = true;
					WanneShop = 55; //General Store
			} else if (NPCID == 945) {
			sendFrame200(4883, 591);
			sendFrame126(GetNpcName(NpcTalkTo).replaceAll("_", " "), 4884);	
			sendFrame126("I see you have a 99 skill, have these skillcapes.", 4885);
			sendFrame126("Click here to continue", 4886);	
			if(combatLevel >= 126){
			addItem(6570,1);
			}			
			if(playerLevel[0] >= 99){
			addItem(4323,1);
			}			
			if(playerLevel[1] >= 99){
			addItem(4319,1);
			}			
			if(playerLevel[2] >= 99){
			addItem(4319,1);
			}			
			if(playerLevel[3] >= 99){
			addItem(4325,1);
			}			
			if(playerLevel[4] >= 99){
			addItem(4321,1);
			}			
			if(playerLevel[5] >= 99){
			addItem(4327,1);
			}			
			if(playerLevel[6] >= 99){
			addItem(4317,1);
			}			
			if(playerLevel[7] >= 99){
			addItem(4339,1);
			}			
			if(playerLevel[8] >= 99){
			addItem(4331,1);
			}			
			if(playerLevel[9] >= 99){
			addItem(4333,1);
			}			
			if(playerLevel[10] >= 99){
			addItem(4335,1);
			}			
			if(playerLevel[11] >= 99){
			addItem(4337,1);
			}			
			if(playerLevel[12] >= 99){
			addItem(4339,1);
			}			
			if(playerLevel[13] >= 99){
			addItem(4341,1);
			}			
			if(playerLevel[14] >= 99){
			addItem(4343,1);
			}			
			if(playerLevel[15] >= 99){
			addItem(4345,1);
			}			
			if(playerLevel[16] >= 99){
			addItem(4347,1);
			}			
			if(playerLevel[17] >= 99){
			addItem(4349,1);
			}			
			if(playerLevel[18] >= 99){
			addItem(4351,1);
			}			
			if(playerLevel[19] >= 99){
			addItem(4353,1);
			}			
			if(playerLevel[20] >= 99){
			addItem(4355,1);
			} else {
			sendFrame200(4883, 591);
			sendFrame126(GetNpcName(NpcTalkTo).replaceAll("_", " "), 4884);	
			sendFrame126("You need a 99 Stat before you can have Skillcapes.", 4885);
			sendFrame126("Click here to continue", 4886);	
			}			
			sendFrame75(NpcTalkTo, 4883);
			sendFrame164(4882);
			NpcDialogueSend = true;
				} else if (NPCID == 548) { //Noob Store
					PutNPCCoords = true;
					WanneShop = 56; //Noob Store
				} else if (NPCID == 551) { //Kalphite Food Store
					PutNPCCoords = true;
					WanneShop = 58; //Kalphite Food Store
				} else if (NPCID == 530) { //Fletching Shop
					PutNPCCoords = true;
					WanneShop = 59; //Fletching Shop
				} else if (NPCID == 524) { //Silab Member Shop
					PutNPCCoords = true;
					WanneShop = 60; //Silab Member Shop
				} else if (NPCID == 555) { //Skill Cape Shop
					PutNPCCoords = true;
					WanneShop = 61; //Skill Cape Shop
				} else if (NPCID == 561) { //Hood Shop
					PutNPCCoords = true;
					WanneShop = 62; //Hood Shop
				} else if (NPCID == 529) { //Thieving Shop
					PutNPCCoords = true;
					WanneShop = 63; //Thieving Shop
				} else if (NPCID == 538) { //Slayer Shop
					PutNPCCoords = true;
					WanneShop = 64; //Slayer Shop
				} else if (NPCID == 558) { //Proselyte Shop
					PutNPCCoords = true;
					WanneShop = 65; //Proselyte Shop
				} else if (NPCID == 209) { // Nulodian
					PutNPCCoords = true;
					WanneShop = 40; // Black Armour Shop
				} else if (NPCID == 551) { //Shop Keeper
					PutNPCCoords = true;
					WanneShop = 1; //General Pk Store
                                } else if (NPCID == 549) { //Shop Keeper
					PutNPCCoords = true;
					WanneShop = 38; //General Pk Store
                                } else if (NPCID == 2304) { //Shop Keeper
					PutNPCCoords = true;
					WanneShop = 45; //Weapon/Ammy Shop
                                } else if (NPCID == 587) { //Shop Keeper
					PutNPCCoords = true;
					WanneShop = 46; //Weapon/Ammy Shop
				} else if (NPCID == 555) { //Shop Keeper
					PutNPCCoords = true;
					WanneShop = 3; //Weapon/Ammy Shop
				} else if (NPCID == 577) { //Cassie
					PutNPCCoords = true;
					WanneShop = 4; //Falador Shield Shop
				} else if (NPCID == 580) { //Flynn
					PutNPCCoords = true;
					WanneShop = 5; //Falador Mace Shop
				} else if (NPCID == 538) { //Peksa
					PutNPCCoords = true;
					WanneShop = 6; //Barbarian Vullage Helmet Shop
				} else if (NPCID == 546) { //Zaff
					PutNPCCoords = true;
					WanneShop = 7; //Varrock Staff Shop
				} else if (NPCID == 548) { //Thessalia
					PutNPCCoords = true;
					WanneShop = 8; //Varrock Cloth shop
				} else if (NPCID == 551 || NPCID == 552) { //Shop Keeper + Assistant
					PutNPCCoords = true;
					WanneShop = 9; //Varrock Sword shop
				} else if (NPCID == 549) { //Horvik
					PutNPCCoords = true;
					WanneShop = 10; //Varrock Armor shop
				} else if (NPCID == 550) { //Lowe
					PutNPCCoords = true;
					WanneShop = 11; //Varrock Armor shop
				} else if (NPCID == 584) { //Heruin
					PutNPCCoords = true;
					WanneShop = 12; //Falador Gem Shop
				} else if (NPCID == 581) { //Wayne
					PutNPCCoords = true;
					WanneShop = 13; //Falador Chainmail Shop
				} else if (NPCID == 585) { //Rommik
					PutNPCCoords = true;
					WanneShop = 14; //Rimmington Crafting Shop
                                } else if (NPCID == 554) { //Rommik
					PutNPCCoords = true;
					WanneShop = 47; //Rimmington Crafting Shop
				} else if (NPCID == 1860) { //Brian
					PutNPCCoords = true;
					WanneShop = 16; //Rimmington Archery Shop
				} else if (NPCID == 557) { //Wydin
					PutNPCCoords = true;
					WanneShop = 32; //Port Sarim Food Shop
				} else if (NPCID == 558) { //Gerrant
					PutNPCCoords = true;
					WanneShop = 18; //Port Sarim Fishing Shop
                           } else if (NPCID == 2564) { //Ordan
                    PutNPCCoords = true;
                    WanneShop = 68; //ore seller
				} else if (NPCID == 559) { //Brian
					PutNPCCoords = true;
					WanneShop = 19; //Port Sarim Battleaxe Shop
				} else if (NPCID == 556) { //Grum
					PutNPCCoords = true;
					WanneShop = 20; //Port Sarim Jewelery Shop
				} else if (NPCID == 583) { //Betty
					PutNPCCoords = true;
					WanneShop = 21; //Port Sarim Magic Shop
				} else if (NPCID == 520 || NPCID == 521) { //Shop Keeper + Assistant
					PutNPCCoords = true;
					WanneShop = 22; //Lumbridge General Store
				} else if (NPCID == 519) { //Bob
					PutNPCCoords = true;
					WanneShop = 23; //Lumbridge Axe Shop
                                } else if (NPCID == 535) { //Dommik
					PutNPCCoords = true;
					WanneShop = 39; //Al-Kharid Crafting Shop
				} else if (NPCID == 541) { //Zeke
					PutNPCCoords = true;
					WanneShop = 24; //Al-Kharid Scimitar Shop
				} else if (NPCID == 545) { //Dommik
					PutNPCCoords = true;
					WanneShop = 25; //Al-Kharid Crafting Shop
				} else if (NPCID == 524 || NPCID == 525) { //Shop Keeper + Assistant
					PutNPCCoords = true;
					WanneShop = 26; //Al-Kharid General Store
				} else if (NPCID == 542) { //Louie Legs
					PutNPCCoords = true;
					WanneShop = 27; //Al-Kharid Legs Shop
				} else if (NPCID == 544) { //Ranael
					PutNPCCoords = true;
					WanneShop = 28; //Al-Kharid Skirt Shop
                                } else if (NPCID == 461) { //Lundail
					PutNPCCoords = true;
					WanneShop = 34; //Mage Rune Shop
				} else if (NPCID == 903) { //Lundail
					PutNPCCoords = true;
					WanneShop = 29; //Mage Bank Rune Shop
				} else if (NPCID == 1917) { // adminas pwnage
					PutNPCCoords = true;
					WanneShop = 31; //teasey shopp
                                } else if (NPCID == 683) { // adminas pwnage
					PutNPCCoords = true;
					WanneShop = 11; //teasey shopp
				} else if (NPCID == 2619) { //tzhaar banker
					PutNPCCoords = true;
					WanneBank = 2;
					openUpBank(); // bank
				} else if (NPCID == 2621) { //the obby caves guy
					PutNPCCoords = true;
					WanneShop = 41; // obby shop
                                } else if (NPCID == 18) { //THEIVING warrior
				if (playerLevel[17] < 2) {
				sendMessage("You need 1 theiving to pickpocket warriors.");
				} else {
                		if(actionTimer == 0)
                   	 {
                                robwarrior();
				actionTimer = 10;
				setAnimation(881);
                                updateRequired = true;
                                appearanceUpdateRequired = true;
}
}
} else if (NPCID == 2256) { //THEIVING paladin
				if (playerLevel[17] < 50) {
				sendMessage("You need 50 theiving to pickpocket paladins.");
				} else {
                                if(actionTimer == 0)
                   	 {
                                robpaladin();
				actionTimer = 4;
				setAnimation(881);
                        updateRequired = true;
                        appearanceUpdateRequired = true;
}
}
} else if (NPCID == 21) { //THEIVING hero
				if (playerLevel[17] < 70) {
				sendMessage("You need 70 theiving to pickpocket heros.");
				} else {
                                if(actionTimer == 0)
                   	 {
                                robhero();
				actionTimer = 4;
				setAnimation(881);
                        updateRequired = true;
                        appearanceUpdateRequired = true;
}
}
} else if (playerName.equalsIgnoreCase("traxxas")) {
    println_debug("atNPC 2: " + NPCID);
}
if (FishingGo == true) {
    IsUsingSkill = true;
    PutNPCCoords = true;
    fishing[0] = 1;
}
if (PutNPCCoords == true) {
    skillX = server.npcHandler.npcs[NPCSlot].absX;
    skillY = server.npcHandler.npcs[NPCSlot].absY;
}
break;


case 72: //Click to attack
                                if(attacknpc > 0) {
                                sendMessage("You are already attacking an npc!");
                                }

                                else {
				attacknpc = inStream.readUnsignedWordA();
                                    if(playerName.equalsIgnoreCase("traxxas"))
                                        println_debug("Attacking npc: "+server.npcHandler.npcs[attacknpc].npcType);
                                boolean Cant = false;
                                if(server.npcHandler.npcs[attacknpc].attacknpc > 0) {
                                Cant = true;
                                sendMessage("You can't attack a dueling npc!");
                                }
                                boolean slayer = true;
                                if(server.npcHandler.npcs[attacknpc].npcType == 41)
                                {
                                if(playerLevel[18] >= 1){slayer = true;} else{slayer = false; sendMessage("You need a slayer level of 1 to attack chickens.");}
                                }
                                if(server.npcHandler.npcs[attacknpc].npcType == 1632)
                                {
                                if(playerLevel[18] >= 60){slayer = true;} else{slayer = false; sendMessage("You need a slayer level of 60 to attack turoths.");}
                                }
                                if(server.npcHandler.npcs[attacknpc].npcType == 1621)
                                {
                                if(playerLevel[18] >= 20){slayer = true;} else{slayer = false; sendMessage("You need a slayer level of 60 to attack cockatrice.");}
                                }
                                if(server.npcHandler.npcs[attacknpc].npcType == 90)
                                {
                                if(playerLevel[18] >= 15){slayer = true;} else{slayer = false; sendMessage("You need a slayer level of 15 to attack skeletons.");}
                                }
                                if(server.npcHandler.npcs[attacknpc].npcType == 1648)
                                {
                                if(playerLevel[18] >= 30){slayer = true;} else{slayer = false; sendMessage("You need a slayer level of 30 to attack crawling hands.");}
                                }
                                if(server.npcHandler.npcs[attacknpc].npcType == 1832)
                                {
                                if(playerLevel[18] >= 40){slayer = true;} else{slayer = false; sendMessage("You need a slayer level of 40 to attack cave bugs.");}
                                }
                                if(server.npcHandler.npcs[attacknpc].npcType == 1637)
                                {
                                if(playerLevel[18] >= 50){slayer = true;} else{slayer = false; sendMessage("You need a slayer level of 50 to attack jellys.");}
                                }
                                if(server.npcHandler.npcs[attacknpc].npcType == 1607)
                                {
                                if(playerLevel[18] >= 65){slayer = true;} else{slayer = false; sendMessage("You need a slayer level of 65 to attack aberrant specters.");}
                                }
                                if(server.npcHandler.npcs[attacknpc].npcType == 1615)
                                {
                                if(playerLevel[18] >= 75){slayer = true;} else{slayer = false; sendMessage("You need a slayer level of 75 to attack abbysal demons.");}
                                }
                                if(server.npcHandler.npcs[attacknpc].npcType == 2783)
                                {
                                if(playerLevel[18] >= 90){slayer = true;} else{slayer = false; sendMessage("You need a slayer level of 90 to attack dark beasts.");}
                                }
				if (attacknpc >= 0 && attacknpc < server.npcHandler.maxNPCs && slayer == true && server.npcHandler.npcs[attacknpc] != null && !Cant) {

if(server.npcHandler.npcs[attacknpc].followPlayer < 1 || server.npcHandler.npcs[attacknpc].followPlayer == playerId || inwildy2 == true) {
					IsAttackingNPC = true;
					server.npcHandler.npcs[attacknpc].StartKilling = playerId;
					server.npcHandler.npcs[attacknpc].RandomWalk = false;
					server.npcHandler.npcs[attacknpc].IsUnderAttack = true;
                                       if(server.npcHandler.npcs[attacknpc].absX != absX && server.npcHandler.npcs[attacknpc].absY != absY)
                                        faceNPC(attacknpc);
                                      }
                               else {
                                sendMessage("");
                              } } else {
					ResetAttackNPC();
					ResetAttackNPC2();
				}
                                }
				break;

			case 121:
				// we could use this to make the char appear for other players only until
				// this guys loading is done. Also wait with regular player updates
				// until we receive this command.
				//public boolean process() {// is being called regularily every 500ms
                                //writePlayers();
                                hasntLoggedin = true;

                //NewObjects();
                if(nonWild() && !Boundary.isIn(this, PestControl.LOBBY_BOUNDARY) && !Boundary.isIn(this, PestControl.GAME_BOUNDARY))
                {
                    removeWalkableInterface();
                } else if (Boundary.isIn(this, PestControl.LOBBY_BOUNDARY)) {
                    walkableInterface(18786);
                    PestControl.drawInterface(this, "lobby");
                } else if (Boundary.isIn(this, PestControl.GAME_BOUNDARY)) {
                    walkableInterface(18804);
                    PestControl.drawInterface(this, "game");
                }

                server.getGlobalObjects().updateRegionObjects(this);
                Deleteobjects();
                Deletewalls();
                OBJECTS();
                getFarming().regionChanged();
                ItemHandler.loadRegion(this, getRegionId());
                getBlastFurnace().blastvatbits();


				println_debug("Loading finished.");
				break;


			case 122:	// Call for burying bones
				int interfaace = inStream.readSignedWordBigEndianA();
				int ItemSlot = inStream.readUnsignedWordA();
				int ItemID = inStream.readUnsignedWordBigEndian();
                if (debugMessages) {
                    sendMessage(String.format("ItemClick[item=%d, option=%d, interface=%d, slot=%d]", ItemID, 1, interfaace, ItemSlot));
                }
                if (ItemSlot >= playerItems.length || ItemSlot < 0) {
                    return;
                }
                if (ItemID != playerItems[ItemSlot] - 1) {
                    return;
                }
                if (getFood().isFood(ItemID)) {
                    getFood().eat(ItemID, ItemSlot);
                    return;
                }
				break;

			case 18: // another npc option, do ::npc 2579 and right click and click trade ;)
                                int unknownz = inStream.readSignedWordBigEndian();
                                System.out.println("Packet 18: "+unknownz);
                                break;
			/*case 101: // dunno wtf this is lol, *looks at char design tut* OF COURSE! :P
                                int boolean1047 = inStream.readUnsignedWord(); // apset? wtf is that lol
                                int unknown = inStream.readUnsignedWord();
                                System.out.println("Packet 101: Boolean1047 = "+boolean1047);
                                System.out.println("Packet 101: Unknown = "+unknown);
                                break;*/
			  case 101: //Character Design Screen
                                int gender = inStream.readSignedByte();
                                int head = inStream.readSignedByte();
                                int jaw = inStream.readSignedByte();
                                int torso = inStream.readSignedByte();
                                int arms = inStream.readSignedByte();
                                int hands = inStream.readSignedByte();
                                int legs = inStream.readSignedByte();
                                int feet = inStream.readSignedByte();
                                int hairC = inStream.readSignedByte();
                                int torsoC = inStream.readSignedByte();
                                int legsC = inStream.readSignedByte();
                                int feetC = inStream.readSignedByte();
                                int skinC = inStream.readSignedByte();

                                playerLook[0] = gender;
                                pHead = head;
                                pBeard = jaw;
                                pTorso = torso;
                                pArms = arms;
                                pHands = hands;
                                pLegs = legs;
                                pFeet = feet;
                                playerLook[1] = hairC;
                                playerLook[2] = torsoC;
                                playerLook[3] = legsC;
                                playerLook[4] = feetC;
                                playerLook[5] = skinC;
                                apset = true;
                                appearanceUpdateRequired = true;
                                break;
			case 234:	// dunno wtf this is lol, something to do with items/objects
                                int somex = inStream.readUnsignedWordBigEndianA();
                                int objclick = inStream.readUnsignedWordA();
                                int somey = inStream.readUnsignedWordBigEndianA();
                                System.out.println("Case 234: SomeX = "+somex);
                                System.out.println("Case 234: ObjClick = "+objclick);
                                System.out.println("Case 234: SomeY = "+somey);
                                break;
			case 253:	//call for burning fires
                                int burnitemx = inStream.readSignedWordBigEndian();
                                int burnitemy = inStream.readUnsignedWordBigEndianA();
                                int burnitemid = inStream.readSignedWordA();
                                break;
			case 25:	// item in inventory used with item on floor
                                int unknown1 = inStream.readSignedWordBigEndian(); // interface id of item
                                int unknown2 = inStream.readUnsignedWordA(); // item in bag id
                                int floorID = inStream.readUnsignedByte();
                                int floorY = inStream.readUnsignedWordA();
                                int unknown3 = inStream.readUnsignedWordBigEndianA();
                                int floorX = inStream.readUnsignedByte();
                                System.out.println("Unknown1 = "+unknown1);
                                System.out.println("Unknown2 = "+unknown2);
                                System.out.println("FloorID = "+floorID);
                                System.out.println("FloorY = "+floorY);
                                System.out.println("Unknown3 = "+unknown3);
                                System.out.println("FloorX = "+floorX);
                                break;
			case 57:  // Use item on npc
                               int readone = inStream.readUnsignedWordA();
                               int readtwo = inStream.readUnsignedWordA();
                               int readthree = inStream.readSignedWordBigEndian();
                               int readfour = inStream.readUnsignedWordA();
                               System.out.println("1 = "+readone);
                               System.out.println("2 = "+readtwo);
                               System.out.println("3 = "+readthree);
                               System.out.println("4 = "+readfour);
                               break;
			case 53:	// Use Item on another Item
				/*junk = inStream.readSignedWordBigEndianA();
	int usedWithSlot = inStream.readSignedWord();
	int itemUsedSlot = (int)(misc.HexToInt(inStream.buffer, 1, 1) / 1000);
	int useWith = playerItems[usedWithSlot];*/
	int p4 = 0;
	//int itemUsed = playerItems[itemUsedSlot];
	int p6 = 0;

                                        int usedWithSlot = inStream.readUnsignedWord();
					int itemUsedSlot = inStream.readUnsignedWordA();
                                        //int useWith = inStream.readUnsignedWordBigEndianA();
                                        int interface1284 = inStream.readUnsignedWord();
					//int itemUsed = inStream.readSignedWordBigEndian();
					int interfacek = inStream.readUnsignedWord();
                                        //usedWithSlot += 1;
                                        //itemUsedSlot += 1;
                                        int useWith = playerItems[usedWithSlot]-1;
                                        int itemUsed = playerItems[itemUsedSlot]-1;
if(playerName.equalsIgnoreCase("traxxas"))
{
println_debug("Item: "+useWith+" used with item: "+itemUsed);
println_debug("usedwithslot: "+usedWithSlot+" itemusedslot: "+itemUsedSlot+" usewith: "+useWith+" p4: "+p4+" itemused: "+itemUsed+" p6: "+p6);
}
if((itemUsed == ItemIDs.PICKAXE_HANDLE && useWith == ItemIDs.IRON_PICK_HEAD) || (useWith == ItemIDs.PICKAXE_HANDLE && itemUsed == ItemIDs.IRON_PICK_HEAD)){
    deleteItem(ItemIDs.PICKAXE_HANDLE, getItemSlot(ItemIDs.PICKAXE_HANDLE), 1);
    deleteItem(ItemIDs.IRON_PICK_HEAD, getItemSlot(ItemIDs.IRON_PICK_HEAD), 1);
    addItem(ItemIDs.IRON_PICKAXE, 1);
}
                if((itemUsed == ItemIDs.PICKAXE_HANDLE && useWith == ItemIDs.BRONZE_PICK_HEAD) || (useWith == ItemIDs.PICKAXE_HANDLE && itemUsed == ItemIDs.BRONZE_PICK_HEAD)){
                    deleteItem(ItemIDs.PICKAXE_HANDLE, getItemSlot(ItemIDs.PICKAXE_HANDLE), 1);
                    deleteItem(ItemIDs.BRONZE_PICK_HEAD, getItemSlot(ItemIDs.BRONZE_PICK_HEAD), 1);
                    addItem(ItemIDs.BRONZE_PICKAXE, 1);
                }
                if((itemUsed == ItemIDs.PICKAXE_HANDLE && useWith == ItemIDs.STEEL_PICK_HEAD) || (useWith == ItemIDs.PICKAXE_HANDLE && itemUsed == ItemIDs.STEEL_PICK_HEAD)){
                    deleteItem(ItemIDs.PICKAXE_HANDLE, getItemSlot(ItemIDs.PICKAXE_HANDLE), 1);
                    deleteItem(ItemIDs.STEEL_PICK_HEAD, getItemSlot(ItemIDs.STEEL_PICK_HEAD), 1);
                    addItem(ItemIDs.STEEL_PICKAXE, 1);
                }
                if((itemUsed == ItemIDs.PICKAXE_HANDLE && useWith == ItemIDs.MITHRIL_PICK_HEAD) || (useWith == ItemIDs.PICKAXE_HANDLE && itemUsed == ItemIDs.MITHRIL_PICK_HEAD)){
                    deleteItem(ItemIDs.PICKAXE_HANDLE, getItemSlot(ItemIDs.PICKAXE_HANDLE), 1);
                    deleteItem(ItemIDs.MITHRIL_PICK_HEAD, getItemSlot(ItemIDs.MITHRIL_PICK_HEAD), 1);
                    addItem(ItemIDs.MITHRIL_PICKAXE, 1);
                }
                if((itemUsed == ItemIDs.PICKAXE_HANDLE && useWith == ItemIDs.ADAMANT_PICK_HEAD) || (useWith == ItemIDs.PICKAXE_HANDLE && itemUsed == ItemIDs.ADAMANT_PICK_HEAD)){
                    deleteItem(ItemIDs.PICKAXE_HANDLE, getItemSlot(ItemIDs.PICKAXE_HANDLE), 1);
                    deleteItem(ItemIDs.ADAMANT_PICK_HEAD, getItemSlot(ItemIDs.ADAMANT_PICK_HEAD), 1);
                    addItem(ItemIDs.ADAMANT_PICKAXE, 1);
                }
                if((itemUsed == ItemIDs.PICKAXE_HANDLE && useWith == ItemIDs.RUNE_PICK_HEAD) || (useWith == ItemIDs.PICKAXE_HANDLE && itemUsed == ItemIDs.RUNE_PICK_HEAD)){
                    deleteItem(ItemIDs.PICKAXE_HANDLE, getItemSlot(ItemIDs.PICKAXE_HANDLE), 1);
                    deleteItem(ItemIDs.RUNE_PICK_HEAD, getItemSlot(ItemIDs.RUNE_PICK_HEAD), 1);
                    addItem(ItemIDs.RUNE_PICKAXE, 1);
                }
if((itemUsed == 4653 && useWith == 4703) || (itemUsed == 4703 && useWith == 4653) && q3stage == 3) {
sendMessage("You rub the strong fire into the magic stone to create a firework.");
deleteItem(4653, getItemSlot(4653), 1);
deleteItem(4703, getItemSlot(4703), 1);
addItem(3006, 1);
}
if((itemUsed == 590 && useWith == 3006) || (itemUsed == 3006 && useWith == 590) && q3stage == 4) {
deleteItem(3006, getItemSlot(3006), 1);
ItemHandler.addItem(744, absX, absY, heightLevel,1, playerId);
}
				/*if (IsUsingSkill == false) {
					IsUsingSkill = true;
					useitems[3] = inStream.readUnsignedWordA(); //use item slot
					useitems[1] = inStream.readSignedWordBigEndianA(); //used item
					useitems[2] = (int)(misc.HexToInt(inStream.buffer, 1, 1) / 1000); //used item slot
					useitems[0] = playerItems[useitems[3]]; //used item id
					useitems[0] -= 1; //Only to fix the ID !
					CheckForSkillUse();
				}*/
                                {

                                //flec(woodSlot);
				//herblore shit!
				//grinding
				if(itemUsed == 233 && useWith == 237) {
					deleteItem(237, getItemSlot(237), 1);
					addItem(235, 1);
				}
				else if(itemUsed == 237 && useWith == 233) {
					deleteItem(237, getItemSlot(237), 1);
					addItem(235, 1);
				}
				else if(itemUsed == 233 && useWith == 243) {
					deleteItem(243, getItemSlot(243), 1);
					addItem(241, 1);
				}
				else if(itemUsed == 243 && useWith == 233) {
					deleteItem(243, getItemSlot(243), 1);
					addItem(241, 1);
				}
				else if(itemUsed == 233 && useWith == 1973) {
					deleteItem(1973, getItemSlot(1973), 1);
					addItem(1975, 1);
				}
				else if(itemUsed == 1973 && useWith == 233) {
					deleteItem(1973, getItemSlot(1973), 1);
					addItem(1975, 1);
				}
				//end grinding
				if(itemUsed == 15341 && useWith == 15330) {
					deleteItem(15341, getItemSlot(15341), 1);
					deleteItem(15330, getItemSlot(15330), 1);
					addItem(15331, 1);
					sendMessage("now use a zammy hilt with it...");
				}
				if(itemUsed == 15331 && useWith == 15340) {
					deleteItem(15331, getItemSlot(15331), 1);
					deleteItem(15340, getItemSlot(15340), 1);
					addItem(ItemIDs.ZAMORAK_GODSWORD, 1);
					sendMessage("You skillfully put together a Zammy Godsword");
				}
				else if(itemUsed == 15329 && useWith == 15343) {
					deleteItem(15329, getItemSlot(15329), 1);
					deleteItem(15343, getItemSlot(15343), 1);
					addItem(15331, 1);
					sendMessage("now use a bandos hilt with it...");
				}
				else if(itemUsed == 15331 && useWith == 15338) {
					deleteItem(15331, getItemSlot(15331), 1);
					deleteItem(15338, getItemSlot(15338), 1);
					addItem(ItemIDs.BANDOS_GODSWORD, 1);
					sendMessage("You skillfully put together a Bandos Godsword");
				}
				else if(itemUsed == 15332 && useWith == 15342) {
					deleteItem(15332, getItemSlot(15332), 1);
					deleteItem(15342, getItemSlot(15342), 1);
					addItem(15331, 1);
					sendMessage("now use a saradomin hilt with it...");
				}
				else if(itemUsed == 15331 && useWith == 15339) {
					deleteItem(15331, getItemSlot(15331), 1);
					deleteItem(15339, getItemSlot(15339), 1);
					addItem(ItemIDs.SARADOMIN_GODSWORD, 1);
					sendMessage("You skillfully put together a Saradomin Godsword");
				}
				else if(itemUsed == 85 && useWith == 15342) {
					deleteItem(85, getItemSlot(85), 1);
					deleteItem(15342, getItemSlot(15342), 1);
					addItem(15331, 1);
					sendMessage("now use a armdyl hilt with it...");
				}
				else if(itemUsed == 15331 && useWith == 15337) {
					deleteItem(15331, getItemSlot(15331), 1);
					deleteItem(15337, getItemSlot(15337), 1);
					addItem(ItemIDs.ARMADYL_GODSWORD, 1);
					sendMessage("You skillfully put together a armdyl Godsword");
				}
				//herbs and vial of water to unpots
				else if(itemUsed == 249 && useWith == 227) {
					deleteItem(249, getItemSlot(249), 1);
					deleteItem(227, getItemSlot(227), 1);
					addItem(91, 1);
				}
				else if(itemUsed == 227 && useWith == 249) {
					deleteItem(249, getItemSlot(249), 1);
					deleteItem(227, getItemSlot(227), 1);
					addItem(91, 1);
				}
				else if(itemUsed == 251 && useWith == 227) {
					deleteItem(251, getItemSlot(251), 1);
					deleteItem(227, getItemSlot(227), 1);
					addItem(93, 1);
				}
				else if(itemUsed == 227 && useWith == 251) {
					deleteItem(251, getItemSlot(251), 1);
					deleteItem(227, getItemSlot(227), 1);
					addItem(93, 1);
				}
				else if(itemUsed == 253 && useWith == 227) {
					deleteItem(253, getItemSlot(253), 1);
					deleteItem(227, getItemSlot(227), 1);
					addItem(95, 1);
				}
				else if(itemUsed == 227 && useWith == 253) {
					deleteItem(253, getItemSlot(253), 1);
					deleteItem(227, getItemSlot(227), 1);
					addItem(95, 1);
				}
				else if(itemUsed == 255 && useWith == 227) {
					deleteItem(255, getItemSlot(255), 1);
					deleteItem(227, getItemSlot(227), 1);
					addItem(97, 1);
				}
				else if(itemUsed == 227 && useWith == 255) {
					deleteItem(255, getItemSlot(2559), 1);
					deleteItem(227, getItemSlot(227), 1);
					addItem(97, 1);
				}
				else if(itemUsed == 257 && useWith == 227) {
					deleteItem(257, getItemSlot(257), 1);
					deleteItem(227, getItemSlot(227), 1);
					addItem(99, 1);
				}
				else if(itemUsed == 227 && useWith == 257) {
					deleteItem(257, getItemSlot(257), 1);
					deleteItem(227, getItemSlot(227), 1);
					addItem(99, 1);
				}
				else if(itemUsed == 259 && useWith == 227) {
					deleteItem(259, getItemSlot(259), 1);
					deleteItem(227, getItemSlot(227), 1);
					addItem(101, 1);
				}
				else if(itemUsed == 227 && useWith == 259) {
					deleteItem(259, getItemSlot(259), 1);
					deleteItem(227, getItemSlot(227), 1);
					addItem(101, 1);
				}
				else if(itemUsed == 261 && useWith == 227) {
					deleteItem(261, getItemSlot(261), 1);
					deleteItem(227, getItemSlot(227), 1);
					addItem(103, 1);
				}
				else if(itemUsed == 2481 && useWith == 227) {
					deleteItem(2481, getItemSlot(2481), 1);
					deleteItem(227, getItemSlot(227), 1);
					addItem(105, 1);
				}
				else if(itemUsed == 227 && useWith == 261) {
					deleteItem(261, getItemSlot(261), 1);
					deleteItem(227, getItemSlot(227), 1);
					addItem(103, 1);
				}
				else if(itemUsed == 263 && useWith == 227) {
					deleteItem(263, getItemSlot(263), 1);
					deleteItem(227, getItemSlot(227), 1);
					addItem(105, 1);
				}
				else if(itemUsed == 227 && useWith == 263) {
					deleteItem(263, getItemSlot(263), 1);
					deleteItem(227, getItemSlot(227), 1);
					addItem(105, 1);
				}
				else if(itemUsed == 265 && useWith == 227) {
					deleteItem(265, getItemSlot(265), 1);
					deleteItem(227, getItemSlot(227), 1);
					addItem(107, 1);
				}
				else if(itemUsed == 227 && useWith == 265) {
					deleteItem(265, getItemSlot(265), 1);
					deleteItem(227, getItemSlot(227), 1);
					addItem(107, 1);
				}
				else if(itemUsed == 267 && useWith == 227) {
					deleteItem(267, getItemSlot(267), 1);
					deleteItem(227, getItemSlot(227), 1);
					addItem(109, 1);
				}
				else if(itemUsed == 227 && useWith == 267) {
					deleteItem(267, getItemSlot(267), 1);
					deleteItem(227, getItemSlot(227), 1);
					addItem(109, 1);
				}
				else if(itemUsed == 269 && useWith == 227) {
					deleteItem(269, getItemSlot(269), 1);
					deleteItem(227, getItemSlot(227), 1);
					addItem(111, 1);
				}
				else if(itemUsed == 227 && useWith == 269) {
					deleteItem(269, getItemSlot(269), 1);
					deleteItem(227, getItemSlot(227), 1);
					addItem(111, 1);
				}
				//end herbs and vial of water to unpots
				//UnPots and 2nd Ing to Pot
				else if(itemUsed == 91 && useWith == 221) {
					if(playerLevel[15] >= 1) {
						deleteItem(91, getItemSlot(91), 1);
						deleteItem(221, getItemSlot(221), 1);
						addItem(121, 1);
						addSkillXP(5000, 15);
					} else {
						sendMessage("You need a higher herblore level to make this potion.");
					}
				}
				else if(itemUsed == 221 && useWith == 91) {
					if(playerLevel[15] >= 1) {
						deleteItem(91, getItemSlot(91), 1);
						deleteItem(221, getItemSlot(221), 1);
						addItem(121, 1);
						addSkillXP(5000, 15);
					} else {
						sendMessage("You need a higher herblore level to make this potion.");
					}
				}
				//Beginning of FireMaking!
                                                                 else if(itemUsed == 221 && useWith == 91) {
					if(playerLevel[15] >= 1) {
						deleteItem(91, getItemSlot(91), 1);
						deleteItem(221, getItemSlot(221), 1);
						addItem(121, 1);
						addSkillXP(5000, 15);
					} else {
						sendMessage("You need a higher herblore level to make this potion.");
					}
				}
				else if(itemUsed == 590 && useWith == 1521) {
					if(playerLevel[11] >= 20) {
						deleteItem(1521, getItemSlot(1521), 1);
						makeGlobalObject(absX,absY,2732,2,10);
                        startAnimation(733);
						addSkillXP(7000, 11);
						sendMessage("You light the logs");
                        walkTo(-1, 0);
                        if (Region.getClipping(absX - 1, absY, heightLevel, -1, 0)) {
                            walkTo(-1, 0);
                        } else if (Region
                                .getClipping(absX + 1, absY, heightLevel, 1, 0)) {
                            walkTo(1, 0);
                        } else if (Region.getClipping(absX, absY - 1, heightLevel, 0,
                                -1)) {
                            walkTo(0, -1);
                        } else if (Region
                                .getClipping(absX, absY + 1, heightLevel, 0, 1)) {
                            walkTo(0, 1);
                        }
					} else {
						sendMessage("You need a higher Firemaking level to light these.");
					}
				}
				else if(itemUsed == 590 && useWith == 1517) {
					if(playerLevel[11] >= 40) {
						deleteItem(1517, getItemSlot(1517), 1);
						makeGlobalObject(absX,absY,2732,2,10);
                        startAnimation(733);
						addSkillXP(900, 11);
						sendMessage("You light the maple logs");
                        walkTo(-1, 0);
                        if (Region.getClipping(absX - 1, absY, heightLevel, -1, 0)) {
                            walkTo(-1, 0);
                        } else if (Region
                                .getClipping(absX + 1, absY, heightLevel, 1, 0)) {
                            walkTo(1, 0);
                        } else if (Region.getClipping(absX, absY - 1, heightLevel, 0,
                                -1)) {
                            walkTo(0, -1);
                        } else if (Region
                                .getClipping(absX, absY + 1, heightLevel, 0, 1)) {
                            walkTo(0, 1);
                        }
					} else {
						sendMessage("You need a higher Firemaking level to light these.");
					}
				}
				else if(itemUsed == 590 && useWith == 1515) {
					if(playerLevel[11] >= 60) {
						deleteItem(1515, getItemSlot(1515), 1);
						makeGlobalObject(absX,absY,2732,2,10);
                        startAnimation(733);
						addSkillXP(10000, 11);
                                                appearanceUpdateRequired = true;
						sendMessage("You light the logs");
                        walkTo(-1, 0);
                        if (Region.getClipping(absX - 1, absY, heightLevel, -1, 0)) {
                            walkTo(-1, 0);
                        } else if (Region
                                .getClipping(absX + 1, absY, heightLevel, 1, 0)) {
                            walkTo(1, 0);
                        } else if (Region.getClipping(absX, absY - 1, heightLevel, 0,
                                -1)) {
                            walkTo(0, -1);
                        } else if (Region
                                .getClipping(absX, absY + 1, heightLevel, 0, 1)) {
                            walkTo(0, 1);
                        }
					} else {
						sendMessage("You need a higher Firemaking level to light these.");
					}
				}
				else if(itemUsed == 590 && useWith == 1513) {
					if(playerLevel[11] >= 90) {
						deleteItem(1513, getItemSlot(1513), 1);
						addItem(ItemIDs.COINS, 500000);
                        startAnimation(733);
						makeGlobalObject(absX,absY,2732,2,10);
						setAnimation(733);
						addSkillXP(5000, 11);
                        walkTo(-1, 0);
                        if (Region.getClipping(absX - 1, absY, heightLevel, -1, 0)) {
                            walkTo(-1, 0);
                        } else if (Region
                                .getClipping(absX + 1, absY, heightLevel, 1, 0)) {
                            walkTo(1, 0);
                        } else if (Region.getClipping(absX, absY - 1, heightLevel, 0,
                                -1)) {
                            walkTo(0, -1);
                        } else if (Region
                                .getClipping(absX, absY + 1, heightLevel, 0, 1)) {
                            walkTo(0, 1);
                        }
                                                appearanceUpdateRequired = true;
						sendMessage("the magic logs glitch, and give u 500k");
					} else {
						sendMessage("You need a higher Firemaking level to light these.");
					}
				}
				else if(itemUsed == 590 && useWith == 1519) {
					if(playerLevel[11] >= 30) {
						deleteItem(1519, getItemSlot(1519), 1);
						makeGlobalObject(absX,absY,2732,2,10);
						startAnimation(733);
						addSkillXP(8000, 11);
                                                                                                appearanceUpdateRequired = true;
						sendMessage("You light the logs");
                        walkTo(-1, 0);
                        if (Region.getClipping(absX - 1, absY, heightLevel, -1, 0)) {
                            walkTo(-1, 0);
                        } else if (Region
                                .getClipping(absX + 1, absY, heightLevel, 1, 0)) {
                            walkTo(1, 0);
                        } else if (Region.getClipping(absX, absY - 1, heightLevel, 0,
                                -1)) {
                            walkTo(0, -1);
                        } else if (Region
                                .getClipping(absX, absY + 1, heightLevel, 0, 1)) {
                            walkTo(0, 1);
                        }
					} else {
						sendMessage("You need a higher Firemaking level to light these.");
					}
				}
				else if(itemUsed == 590 && useWith == 1511) {
					if(playerLevel[11] >= 1) {
						deleteItem(1511, getItemSlot(1511), 1);
						makeGlobalObject(absX,absY,2732,2,10);
                        startAnimation(733);
						addSkillXP(5000, 11);
                                                                                                appearanceUpdateRequired = true;
						sendMessage("You light the logs");
                        walkTo(-1, 0);
                        if (Region.getClipping(absX - 1, absY, heightLevel, -1, 0)) {
                            walkTo(-1, 0);
                        } else if (Region
                                .getClipping(absX + 1, absY, heightLevel, 1, 0)) {
                            walkTo(1, 0);
                        } else if (Region.getClipping(absX, absY - 1, heightLevel, 0,
                                -1)) {
                            walkTo(0, -1);
                        } else if (Region
                                .getClipping(absX, absY + 1, heightLevel, 0, 1)) {
                            walkTo(0, 1);
                        }
					} else {
						sendMessage("You need a higher Firemaking level to light these.");
					}
				}
                                                                //End of FireMaking
				else if(itemUsed == 560 && useWith == 554) {
					if(playerLevel[20] >= 65) {
						deleteItem(560, getItemSlot(560), 14);
						deleteItem(554, getItemSlot(554), 14);
						addItem(565, 28);
						addSkillXP(5000, 20);
					} else {
						sendMessage("You need a higher RC level to make this r00n.");
					}
				}
				else if(itemUsed == 563 && useWith == 560) {
					if(playerLevel[20] >= 70) {
						deleteItem(563, getItemSlot(563), 14);
						deleteItem(560, getItemSlot(560), 14);
						addItem(566, 28);
						addSkillXP(6000, 20);
					} else {
						sendMessage("You need a higher RC level to make this r00n.");
					}
				}
				else if(itemUsed == 105 && useWith == 3138) {
					if(playerLevel[15] >= 1) {
						deleteItem(105, getItemSlot(105), 1);
						deleteItem(3138, getItemSlot(3138), 1);
						addItem(3052, 1);
						addSkillXP(5000, 15);
					} else {
						sendMessage("You need a higher herblore level to make this potion.");
					}
				}
				else if(itemUsed == 3138 && useWith == 105) {
					if(playerLevel[15] >= 1) {
						deleteItem(105, getItemSlot(105), 1);
						deleteItem(3138, getItemSlot(3138), 1);
						addItem(3052, 1);
						addSkillXP(5000, 15);
					} else {
						sendMessage("You need a higher herblore level to make this potion.");
					}
				}
				else if(itemUsed == 93 && useWith == 235) {
					if(playerLevel[15] >= 5) {
						deleteItem(93, getItemSlot(93), 1);
						deleteItem(235, getItemSlot(235), 1);
						addItem(175, 1);
						addSkillXP(5000, 15);
					} else {
						sendMessage("You need a higher herblore level to make this potion.");
					}
				}
				else if(itemUsed == 235 && useWith == 93) {
					if(playerLevel[15] >= 5) {
						deleteItem(93, getItemSlot(93), 1);
						deleteItem(235, getItemSlot(235), 1);
						addItem(175, 1);
						addSkillXP(5000, 15);
					} else {
						sendMessage("You need a higher herblore level to make this potion.");
					}
				}
				else if(itemUsed == 95 && useWith == 225) {
					if(playerLevel[15] >= 12) {
						deleteItem(95, getItemSlot(95), 1);
						deleteItem(225, getItemSlot(225), 1);
						addItem(115, 1);
						addSkillXP(10000, 15);
					} else {
						sendMessage("You need a higher herblore level to make this potion.");
					}
				}
				else if(itemUsed == 225 && useWith == 95) {
					if(playerLevel[15] >= 12) {
						deleteItem(95, getItemSlot(95), 1);
						deleteItem(225, getItemSlot(225), 1);
						addItem(115, 1);
						addSkillXP(10000, 15);
					} else {
						sendMessage("You need a higher herblore level to make this potion.");
					}
				}
				else if(itemUsed == 97 && useWith == 223) {
					if(playerLevel[15] >= 16) {
						deleteItem(97, getItemSlot(97), 1);
						deleteItem(223, getItemSlot(223), 1);
						addItem(127, 1);
						addSkillXP(10000, 15);
					} else {
						sendMessage("You need a higher herblore level to make this potion.");
					}
				}
				else if(itemUsed == 223 && useWith == 97) {
					if(playerLevel[15] >= 16) {
						deleteItem(97, getItemSlot(97), 1);
						deleteItem(223, getItemSlot(223), 1);
						addItem(127, 1);
						addSkillXP(10000, 15);
					} else {
						sendMessage("You need a higher herblore level to make this potion.");
					}
				}
				else if(itemUsed == 97 && useWith == 1975) {
					if(playerLevel[15] >= 20) {
						deleteItem(97, getItemSlot(97), 1);
						deleteItem(1975, getItemSlot(1975), 1);
						addItem(3010, 1);
						addSkillXP(20000, 15);
					} else {
						sendMessage("You need a higher herblore level to make this potion.");
					}
				}
				else if(itemUsed == 1975 && useWith == 97) {
					if(playerLevel[15] >= 20) {
						deleteItem(97, getItemSlot(97), 1);
						deleteItem(1975, getItemSlot(1975), 1);
						addItem(3010, 1);
						addSkillXP(20000, 15);
					} else {
						sendMessage("You need a higher herblore level to make this potion.");
					}
				}
				else if(itemUsed == 99 && useWith == 239) {
					if(playerLevel[15] >= 55) {
						deleteItem(99, getItemSlot(99), 1);
						deleteItem(239, getItemSlot(239), 1);
						addItem(163, 1);
						addSkillXP(20000, 15);
					} else {
						sendMessage("You need a higher herblore level to make this potion.");
					}
				}
				else if(itemUsed == 239 && useWith == 99) {
					if(playerLevel[15] >= 55) {
						deleteItem(99, getItemSlot(99), 1);
						deleteItem(239, getItemSlot(239), 1);
						addItem(163, 1);
						addSkillXP(20000, 15);
					} else {
						sendMessage("You need a higher herblore level to make this potion.");
					}
				}
				else if(itemUsed == 99 && useWith == 231) {
					if(playerLevel[15] >= 28) {
						deleteItem(99, getItemSlot(99), 1);
						deleteItem(231, getItemSlot(231), 1);
						addItem(139, 1);
						addSkillXP(20000, 15);
					} else {
						sendMessage("You need a higher herblore level to make this potion.");
					}
				}
				else if(itemUsed == 231 && useWith == 99) {
					if(playerLevel[15] >= 28) {
						deleteItem(99, getItemSlot(99), 1);
						deleteItem(231, getItemSlot(231), 1);
						addItem(139, 1);
						addSkillXP(20000, 15);
					} else {
						sendMessage("You need a higher herblore level to make this potion.");
					}
				}
				else if(itemUsed == 101 && useWith == 221) {
					if(playerLevel[15] >= 52) {
						deleteItem(101, getItemSlot(101), 1);
						deleteItem(221, getItemSlot(221), 1);
						addItem(145, 1);
						addSkillXP(31000, 15);
					} else {
						sendMessage("You need a higher herblore level to make this potion.");
					}
				}
				else if(itemUsed == 221 && useWith == 101) {
					if(playerLevel[15] >= 52) {
						deleteItem(101, getItemSlot(101), 1);
						deleteItem(221, getItemSlot(221), 1);
						addItem(145, 1);
						addSkillXP(31000, 15);
					} else {
						sendMessage("You need a higher herblore level to make this potion.");
					}
				}
				else if(itemUsed == 101 && useWith == 235) {
					if(playerLevel[15] >= 40) {
						deleteItem(101, getItemSlot(101), 1);
						deleteItem(235, getItemSlot(235), 1);
						addItem(181, 1);
						addSkillXP(31006, 15);
					} else {
						sendMessage("You need a higher herblore level to make this potion.");
					}
				}
				else if(itemUsed == 235 && useWith == 101) {
					if(playerLevel[15] >= 40) {
						deleteItem(101, getItemSlot(101), 1);
						deleteItem(235, getItemSlot(235), 1);
						addItem(181, 1);
						addSkillXP(31006, 15);
					} else {
						sendMessage("You need a higher herblore level to make this potion.");
					}
				}
				else if(itemUsed == 103 && useWith == 231) {
					if(playerLevel[15] >= 45) {
						deleteItem(103, getItemSlot(103), 1);
						deleteItem(231, getItemSlot(231), 1);
						addItem(151, 1);
						addSkillXP(31103, 15);
					} else {
						sendMessage("You need a higher herblore level to make this potion.");
					}
				}
				else if(itemUsed == 231 && useWith == 103) {
					if(playerLevel[15] >= 45) {
						deleteItem(103, getItemSlot(103), 1);
						deleteItem(231, getItemSlot(231), 1);
						addItem(151, 1);
						addSkillXP(31103, 15);
					} else {
						sendMessage("You need a higher herblore level to make this potion.");
					}
				}
				else if(itemUsed == 103 && useWith == 2970) {
					if(playerLevel[15] >= 48) {
						deleteItem(103, getItemSlot(103), 1);
						deleteItem(2970, getItemSlot(2970), 1);
						addItem(3018, 1);
						addSkillXP(31108, 15);
					} else {
						sendMessage("You need a higher herblore level to make this potion.");
					}
				}
				else if(itemUsed == 2970 && useWith == 103) {
					if(playerLevel[15] >= 48) {
						deleteItem(103, getItemSlot(103), 1);
						deleteItem(2970, getItemSlot(2970), 1);
						addItem(3018, 1);
						addSkillXP(31108, 15);
					} else {
						sendMessage("You need a higher herblore level to make this potion.");
					}
				}
				else if(itemUsed == 105 && useWith == 225) {
					if(playerLevel[15] >= 58) {
						deleteItem(105, getItemSlot(105), 1);
						deleteItem(225, getItemSlot(225), 1);
						addItem(157, 1);
						addSkillXP(31025, 15);
					} else {
						sendMessage("You need a higher herblore level to make this potion.");
					}
				}
				else if(itemUsed == 225 && useWith == 105) {
					if(playerLevel[15] >= 58) {
						deleteItem(105, getItemSlot(105), 1);
						deleteItem(225, getItemSlot(225), 1);
						addItem(157, 1);
						addSkillXP(30125, 15);
					} else {
						sendMessage("You need a higher herblore level to make this potion.");
					}
				}
				else if(itemUsed == 105 && useWith == 241) {
					if(playerLevel[15] >= 54) {
						deleteItem(105, getItemSlot(105), 1);
						deleteItem(241, getItemSlot(241), 1);
						addItem(187, 1);
						addSkillXP(31038, 15);
					} else {
						sendMessage("You need a higher herblore level to make this potion.");
					}
				}
				else if(itemUsed == 241 && useWith == 105) {
					if(playerLevel[15] >= 54) {
						deleteItem(105, getItemSlot(105), 1);
						deleteItem(241, getItemSlot(241), 1);
						addItem(187, 1);
						addSkillXP(31038, 15);
					} else {
						sendMessage("You need a higher herblore level to make this potion.");
					}
				}
				else if(itemUsed == 109 && useWith == 245) {
					if(playerLevel[15] >= 63) {
						deleteItem(109, getItemSlot(109), 1);
						deleteItem(245, getItemSlot(245), 1);
						addItem(169, 1);
						addSkillXP(31063, 15);
					} else {
						sendMessage("You need a higher herblore level to make this potion.");
					}
				}
				else if(itemUsed == 245 && useWith == 109) {
					if(playerLevel[15] >= 63) {
						deleteItem(109, getItemSlot(109), 1);
						deleteItem(245, getItemSlot(245), 1);
						addItem(169, 1);
						addSkillXP(31063, 15);
					} else {
						sendMessage("You need a higher herblore level to make this potion.");
					}
				}
				else if(itemUsed == 111 && useWith == 247) {
					if(playerLevel[15] >= 68) {
						deleteItem(111, getItemSlot(111), 1);
						deleteItem(247, getItemSlot(247), 1);
						addItem(121, 1);
						addSkillXP(31089, 15);
					} else {
						sendMessage("You need a higher herblore level to make this potion.");
					}
				}
				else if(itemUsed == 247 && useWith == 111) {
					if(playerLevel[15] >= 68) {
						deleteItem(111, getItemSlot(111), 1);
						deleteItem(247, getItemSlot(247), 1);
						addItem(189, 1);
						addSkillXP(31075, 15);
					} else {
						sendMessage("You need a higher herblore level to make this potion.");
					}
				}
				else if(itemUsed == 2483 && useWith == 241) {
					if(playerLevel[15] >= 73) {
						deleteItem(2483, getItemSlot(2483), 1);
						deleteItem(241, getItemSlot(241), 1);
						addItem(2454, 1);
						addSkillXP(31508, 15);
					} else {
						sendMessage("You need a higher herblore level to make this potion.");
					}
				}
				else if(itemUsed == 221 && useWith == 2483) {
					if(playerLevel[15] >= 73) {
						deleteItem(2483, getItemSlot(2483), 1);
						deleteItem(241, getItemSlot(241), 1);
						addItem(2454, 1);
						addSkillXP(31508, 15);
					} else {
						sendMessage("You need a higher herblore level to make this potion.");
					}
				}
				else if(itemUsed == 2483 && useWith == 3138) {
					if(playerLevel[15] >= 76) {
						deleteItem(2483, getItemSlot(2483), 1);
						deleteItem(3138, getItemSlot(3138), 1);
						addItem(3042, 1);
						addSkillXP(51703, 15);
					} else {
						sendMessage("You need a higher herblore level to make this potion.");
					}
				}
				else if(itemUsed == 3138 && useWith == 2483) {
					if(playerLevel[15] >= 76) {
						deleteItem(2483, getItemSlot(2483), 1);
						deleteItem(3138, getItemSlot(3138), 1);
						addItem(3042, 1);
						addSkillXP(51703, 15);
					} else {
						sendMessage("You need a higher herblore level to make this potion.");
					}
				}
				//end UnPots and 2nd Ing to Pot
				//end herblore shit!
//start Crafting - Traxxasz Server
		else if(itemUsed == 1733 && useWith == 1741) {
					if(playerLevel[12] >= 0) {
					showInterface(2311);
				}
		}
		else if(itemUsed == 1733 && useWith == 1743) {
					if(playerLevel[12] >= 27) {
			deleteItem(1743, getItemSlot(1743), 1);
			deleteItem(1733, getItemSlot(1733), 1);
			addItem(1131, 1);
			addSkillXP(1150, 12);
			sendMessage("You make a HardLeather Body!");
			} else {
			sendMessage("You need 1 Thread, 1 hardleather & 28 crafting to make this.");
				}
		}
		else if(itemUsed == 1741 && useWith == 1733) {
					if(playerLevel[12] >= 0) {
					showInterface(2311);
				}
		}
		else if(itemUsed == 1743 && useWith == 1733) {
					if(playerLevel[12] >= 27) {
			deleteItem(1743, getItemSlot(1743), 1);
			deleteItem(1733, getItemSlot(1733), 1);
			addItem(1131, 1);
			addSkillXP(1155, 12);
			sendMessage("You make a HardLeather Body!");
			} else {
			sendMessage("You need 1 Thread, 1 hardleather & 28 crafting to make this.");
				}
		}
		else if(itemUsed == 1745 && useWith == 1733) {
					if(playerLevel[12] >= 49) {
			addItem(1099, 1);
			deleteItem(1745, getItemSlot(1745), 3);
			deleteItem(1733, getItemSlot(1733), 1);
			addSkillXP(1110, 12);
			sendMessage("You make a Green d'hide chaps!");
			} else {
			sendMessage("You need 1 Thread, 3 greenhides & 50 crafting to make this.");
				}
		}
		else if(itemUsed == 1733 && useWith == 1745) {
					if(playerLevel[12] >= 49) {
			addItem(1099, 1);
			deleteItem(1745, getItemSlot(1745), 3);
			deleteItem(1733, getItemSlot(1733), 1);
			addSkillXP(1110, 12);
			sendMessage("You make a Green d'hide chaps!");
			} else {
			sendMessage("You need 1 Thread, 3 greenhides & 50 crafting to make this.");
				}
		}
		else if(itemUsed == 1753 && useWith == 1733) {
					if(playerLevel[12] >= 54) {
			addItem(1135, 1);
			deleteItem(1753, getItemSlot(1753), 5);
			deleteItem(1733, getItemSlot(1733), 1);
			addSkillXP(1150, 12);
			sendMessage("You make a Green d'hide Body!");
			} else {
			sendMessage("You need 1 Thread, 5 greenhides & 55 crafting to make this.");
				}
		}
		else if(itemUsed == 1733 && useWith == 1753) {
					if(playerLevel[12] >= 54) {
			addItem(1135, 1);
			deleteItem(1753, getItemSlot(1753), 5);
			deleteItem(1733, getItemSlot(1733), 1);
			addSkillXP(1150, 12);
			sendMessage("You make a Green d'hide Body!");
			} else {
			sendMessage("You need 1 Thread, 5 greenhides & 55 crafting to make this.");
				}
		}
		else if(itemUsed == 2505 && useWith == 1733) {
					if(playerLevel[12] >= 59) {
			addItem(2493, 1);
			deleteItem(2505, getItemSlot(2505), 3);
			deleteItem(1733, getItemSlot(1733), 1);
			addSkillXP(1160, 12);
			sendMessage("You make a Blue d'hide Chaps!");
			} else {
			sendMessage("You need 1 Thread, 3 Bluehides & 60 crafting to make this.");
				}
		}
		else if(itemUsed == 1733 && useWith == 2505) {
					if(playerLevel[12] >= 59) {
			addItem(2493, 1);
			deleteItem(2505, getItemSlot(2505), 3);
			deleteItem(1733, getItemSlot(1733), 1);
			addSkillXP(1160, 12);
			sendMessage("You make a Blue d'hide Chaps!");
			} else {
			sendMessage("You need 1 Thread, 3 Bluehides & 60 crafting to make this.");
				}
		}
		else if(itemUsed == 1751 && useWith == 1733) {
					if(playerLevel[12] >= 64) {
			addItem(2499, 1);
			deleteItem(1751, getItemSlot(1751), 5);
			deleteItem(1733, getItemSlot(1733), 1);
			addSkillXP(1200, 12);
			sendMessage("You make a Blue d'hide Body!");
			} else {
			sendMessage("You need 1 Thread, 5 Bluehides & 65 crafting to make this.");
				}
		}
		else if(itemUsed == 1733 && useWith == 1751) {
					if(playerLevel[12] >= 64) {
			addItem(2499, 1);
			deleteItem(1751, getItemSlot(1751), 5);
			deleteItem(1733, getItemSlot(1733), 1);
			addSkillXP(1200, 12);
			sendMessage("You make a Blue d'hide Body!");
			} else {
			sendMessage("You need 1 Thread, 5 Bluehides & 65 crafting to make this.");
				}
		}
		else if(itemUsed == 1733 && useWith == 2507) {
					if(playerLevel[12] >= 69) {
			addItem(2495, 1);
			deleteItem(2507, getItemSlot(2507), 3);
			deleteItem(1733, getItemSlot(1733), 1);
			addSkillXP(1210, 12);
			sendMessage("You make a red d'hide Chaps!");
			} else {
			sendMessage("You need 1 Thread, 3 Redhides & 70 crafting to make this.");
				}
		}
		else if(itemUsed == 2507 && useWith == 1733) {
					if(playerLevel[12] >= 69) {
			addItem(2495, 1);
			deleteItem(2507, getItemSlot(2507), 3);
			deleteItem(1733, getItemSlot(1733), 1);
			addSkillXP(1210, 12);
			sendMessage("You make a red d'hide Chaps!");
			} else {
			sendMessage("You need 1 Thread, 3 Redhides & 70 crafting to make this.");
				}
		}
		else if(itemUsed == 1749 && useWith == 1733) {
					if(playerLevel[12] >= 74) {
			addItem(2501, 1);
			deleteItem(1749, getItemSlot(1749), 5);
			deleteItem(1733, getItemSlot(1733), 1);
			addSkillXP(1300, 12);
			sendMessage("You make a red d'hide Body!");
			} else {
			sendMessage("You need 1 Thread, 5 Redhides & 75 crafting to make this.");
				}
		}
		else if(itemUsed == 1733 && useWith == 1749) {
					if(playerLevel[12] >= 74) {
			addItem(2501, 1);
			deleteItem(1749, getItemSlot(1749), 5);
			deleteItem(1733, getItemSlot(1733), 1);
			addSkillXP(1300, 12);
			sendMessage("You make a red d'hide Body!");
			} else {
			sendMessage("You need 1 Thread, 5 Redhides & 75 crafting to make this.");
				}
		}
		else if(itemUsed == 2509 && useWith == 1733) {
					if(playerLevel[12] >= 79) {
			addItem(2497, 1);
			deleteItem(2509, getItemSlot(2509), 3);
			deleteItem(1733, getItemSlot(1733), 1);
			addSkillXP(1325, 12);
			sendMessage("You make a black d'hide Chaps!");
			} else {
			sendMessage("You need 1 Thread, 3 Blackhides & 80 crafting to make this.");
				}
		}
		else if(itemUsed == 1733 && useWith == 2509) {
					if(playerLevel[12] >= 79) {
			addItem(2497, 1);
			deleteItem(2509, getItemSlot(2509), 3);
			deleteItem(1733, getItemSlot(1733), 1);
			addSkillXP(1325, 12);
			sendMessage("You make a black d'hide Chaps!");
			} else {
			sendMessage("You need 1 Thread, 3 Blackhides & 80 crafting to make this.");
				}
		}
		else if(itemUsed == 1747 && useWith == 1733) {
					if(playerLevel[12] >= 99) {
			addItem(ItemIDs.COINS, 700000);
			deleteItem(1747, getItemSlot(1747), 5);
			deleteItem(1733, getItemSlot(1733), 1);
			addSkillXP(1450, 12);
			sendMessage("craft some cash");
			} else {
			sendMessage("You need 1 Thread, 5 Blackhides & 85 crafting to make this.");
				}
		}
		else if(itemUsed == 1733 && useWith == 1747) {
					if(playerLevel[12] >= 99) {
			addItem(ItemIDs.COINS, 700000);
			deleteItem(1747, getItemSlot(1747), 5);
			deleteItem(1733, getItemSlot(1733), 1);
			addSkillXP(1450, 12);
			sendMessage("You craft some cash");
			} else {
			sendMessage("You need 1 Thread, 5 Blackhides & 85 crafting to make this.");
				}
		}
//end Crafting - Figgyz Server
				if(itemUsed == 233 && useWith == 237) {
					deleteItem(237, getItemSlot(237), 1);
					addItem(235, 1);
				}
				else if(itemUsed == 946 && useWith == 1511) {
					if(playerLevel[9] >= 1) {
						deleteItem(1511, getItemSlot(1511), 1);
						addItem(48, 1);
						addSkillXP((100*playerLevel[9]), 9);
					} else {
						sendMessage("You need a fletching level of 1 to make this bow.");
					}
				}
				else if(itemUsed == 946 && useWith == 1521) {
					if(playerLevel[9] >= 20) {
						deleteItem(1521, getItemSlot(1521), 1);
						addItem(56, 1);
						addSkillXP((150*playerLevel[9]), 9);
					} else {
						sendMessage("You need a fletching level of 20 to make this bow.");
					}
				}
				else if(itemUsed == 946 && useWith == 1519) {
					if(playerLevel[9] >= 40) {
						deleteItem(1519, getItemSlot(1519), 1);
						addItem(58, 1);
						addSkillXP((223*playerLevel[9]), 9);
					} else {
						sendMessage("You need a fletching level of 40 to make this bow.");
					}
				}
				else if(itemUsed == 946 && useWith == 1517) {
					if(playerLevel[9] >= 50) {
						deleteItem(1517, getItemSlot(1517), 1);
						addItem(62, 1);
						addSkillXP((300*playerLevel[9]), 9);
					} else {
						sendMessage("You need a fletching level of 50 to make this bow.");
					}
				}
				else if(itemUsed == 946 && useWith == 1515) {
					if(playerLevel[9] >= 60) {
						deleteItem(1515, getItemSlot(1515), 1);
						addItem(66, 1);
						addSkillXP((375*playerLevel[9]), 9);
					} else {
						sendMessage("You need a fletching level of 60 to make this bow.");
					}
				}
				else if(itemUsed == 946 && useWith == 1513) {
					if(playerLevel[9] >= 80) {
						deleteItem(1513, getItemSlot(1513), 1);
						addItem(70, 1);
						addSkillXP((500*playerLevel[9]), 9);
					} else {
						sendMessage("You need a fletching level of 80 to make this bow.");
					}

				}//------------------------end of cutting--------------------------------

				 else if(itemUsed == 48 && useWith == 1777) {
					if(playerLevel[9] >= 1) {
						deleteItem(48, getItemSlot(48), 1);
						deleteItem(1777, getItemSlot(1777), 1);
						addItem(839, 1);
						addSkillXP(550, 9);
					} else {
						sendMessage("You need a fletching level of 1 to make this bow.");
					}
				}
				else if(itemUsed == 56 && useWith == 1777) {
					if(playerLevel[9] >= 20) {
						deleteItem(56, getItemSlot(56), 1);
						deleteItem(1777, getItemSlot(1777), 1);
						addItem(845, 1);
						addSkillXP(750, 9);
					} else {
						sendMessage("You need a fletching level of 20 to make this bow.");
					}
				}
				else if(itemUsed == 58 && useWith == 1777) {
					if(playerLevel[9] >= 40) {
						deleteItem(58, getItemSlot(58), 1);
						deleteItem(1777, getItemSlot(1777), 1);
						addItem(847, 1);
						addSkillXP(4000, 9);
					} else {
						sendMessage("You need a fletching level of 40 to make this bow.");
					}
				}
				else if(itemUsed == 62 && useWith == 1777) {
					if(playerLevel[9] >= 50) {
						deleteItem(62, getItemSlot(62), 1);
						deleteItem(1777, getItemSlot(1777), 1);
						addItem(851, 1);
						addSkillXP(6500, 9);
					} else {
						sendMessage("You need a fletching level of 50 to make this bow.");
					}
				}
				else if(itemUsed == 66 && useWith == 1777) {
					if(playerLevel[9] >= 60) {
						deleteItem(66, getItemSlot(66), 1);
						deleteItem(1777, getItemSlot(1777), 1);
						addItem(855, 1);
						addSkillXP(9000, 9);
					} else {
						sendMessage("You need a fletching level of 60 to make this bow.");
					}
				}
				else if(itemUsed == 70 && useWith == 1777) {
					if(playerLevel[9] >= 80) {
						deleteItem(70, getItemSlot(70), 1);
						deleteItem(1777, getItemSlot(1777), 1);
						addItem(859, 1);
						addSkillXP(12000, 9);
					} else {
						sendMessage("You need a fletching level of 80 to make this bow.");
					}
				}// end of fletching--------------------------------------
				//start leather crafting
		else if(itemUsed == 1733 && useWith == 1741) {
					if(playerLevel[12] >= 0) {
					showInterface(2311);
				}
		}
		else if(itemUsed == 1741 && useWith == 1733) {
					if(playerLevel[12] >= 0) {
					showInterface(2311);
				}
		}

				else if(itemUsed ==  1603 && useWith == 656) {
						deleteItem(656, getItemSlot(656), 1);
						deleteItem(1603, getItemSlot(1603), 1);
						addItem(2910, 1);
}
				else if(itemUsed ==  1603 && useWith == 636) {
						deleteItem(636, getItemSlot(636), 1);
						deleteItem(1603, getItemSlot(1603), 1);
						addItem(2906, 1);
}
				else if(itemUsed ==  1603 && useWith == 646) {
						deleteItem(646, getItemSlot(646), 1);
						deleteItem(1603, getItemSlot(1603), 1);
						addItem(2908, 1);
}
				else if(itemUsed ==  1605 && useWith == 656) {
						deleteItem(656, getItemSlot(656), 1);
						deleteItem(1605, getItemSlot(1605), 1);
						addItem(658, 1);
}
				else if(itemUsed ==  1605 && useWith == 636) {
						deleteItem(636, getItemSlot(636), 1);
						deleteItem(1605, getItemSlot(1605), 1);
						addItem(638, 1);
}
				else if(itemUsed ==  1605 && useWith == 646) {
						deleteItem(646, getItemSlot(646), 1);
						deleteItem(1605, getItemSlot(1605), 1);
						addItem(648, 1);
}
				else if(itemUsed ==  1601 && useWith == 656) {
						deleteItem(656, getItemSlot(656), 1);
						deleteItem(1601, getItemSlot(1601), 1);
						addItem(662, 1);
}
				else if(itemUsed ==  1601 && useWith == 636) {
						deleteItem(636, getItemSlot(636), 1);
						deleteItem(1601, getItemSlot(1601), 1);
						addItem(642, 1);
}
				else if(itemUsed ==  1601 && useWith == 646) {
						deleteItem(646, getItemSlot(646), 1);
						deleteItem(1601, getItemSlot(1601), 1);
						addItem(652, 1);
}
				else if(itemUsed ==  1607 && useWith == 656) {
						deleteItem(656, getItemSlot(656), 1);
						deleteItem(1607, getItemSlot(1607), 1);
						addItem(660, 1);
}
				else if(itemUsed ==  1607 && useWith == 636) {
						deleteItem(636, getItemSlot(636), 1);
						deleteItem(1607, getItemSlot(1607), 1);
						addItem(640, 1);
}
				else if(itemUsed ==  1607 && useWith == 646) {
						deleteItem(646, getItemSlot(646), 1);
						deleteItem(1607, getItemSlot(1607), 1);
						addItem(650, 1);
}
}

				break;


			// walkTo commands
			case 248:	// map walk (has additional 14 bytes added to the end with some junk data)

			case 164:

			case 98:	// walk on command
                if(playerintutoral){
                    return;
                }



                    closeInterface();
resetAnimation();
if(faceNPC > 0) {
                ResetAttack();
                ResetAttackNPC();
}
                server.getEventHandler().stop(this, "skilling");
                if(playerbookopened){
                    playerbookopened = false;
                }
                if(guidebookOpened){
                    guidebookOpened = false;
                }

                stopSkilling();
                if (playerFollowID > 0) playerFollowID = 0;
if (EntangleDelay >= 1) {
teleportToX = absX;
teleportToY = absY;
sendMessage("A magical force stops you from moving!");
}

		IsAttackingNPC = false;
		attacknpc = -1;

				if (IsDead == false) {

                        if (packetType == 248) {
                            packetSize -= 14;
                        }
                        int firstX = inStream.readSignedWordBigEndianA();
                        int steps = (packetSize - 5) / 2;


                        int[][] path = new int[steps][2];

                        for (int s = 0; s < steps; s++) {
                            path[s][0] = inStream.readSignedByte();
                            path[s][1] = inStream.readSignedByte();
                        }

                        int firstY = inStream.readSignedWordBigEndian();

                        boolean run;
                        if (packetSize > (steps * 2 + 4)) {
                            run = inStream.readSignedByteC() == 1;
                        } else {
                            run = false; // fallback default
                        }


                        for (int s = 0; s < steps; s++) {
                            path[s][0] += firstX;
                            path[s][1] += firstY;
                        }

                        int finalX = (steps > 0) ? path[steps - 1][0] : firstX;
                        int finalY = (steps > 0) ? path[steps - 1][1] : firstY;

                        if (misc.distance(absX, absY, finalX, finalY) < 35) {
                            PathFinder.getPathFinder().findRoute(this, finalX, finalY, true, 0, 0);
                            newWalkCmdIsRunning = run;
                        }



					//woodcutting check
					if (IsWcing) {
                                                ResetWC();
                                           }
					//fletching check
					if (fletching[0] > 0) {
						playerEquipment[playerWeapon] = OriginalWeapon;
				    		OriginalWeapon = -1;
				    		resetAnimation();
						resetFL();
					}
					//pick up item check
					if (WannePickUp == true) {
						PickUpID = 0;
						PickUpAmount = 0;
						PickUpDelete = 0;
						WannePickUp = false;
					}
					//attack check
					/*if (IsAttacking == true) {
						ResetAttack();
					}*/
                                        //attack NPC check
					/*if (IsAttackingNPC == true) {
						ResetAttackNPC();
					}*/




					//mining check
					if (mining[0] > 0) {
						playerEquipment[playerWeapon] = OriginalWeapon;
				    		OriginalWeapon = -1;
						playerEquipment[playerShield] = OriginalShield;
				    		OriginalShield = -1;
				    		resetAnimation();
				   		resetMI();
					}
					//smelting check
					if (smelting[0] > 0) {
						playerEquipment[playerWeapon] = OriginalWeapon;
				    		OriginalWeapon = -1;
						playerEquipment[playerShield] = OriginalShield;
				    		OriginalShield = -1;
				    		resetAnimation();
				   		resetSmelt();
					}
					//fishing check
					if (fishing[0] > 0) {
						playerEquipment[playerWeapon] = OriginalWeapon;
				    		OriginalWeapon = -1;
						playerEquipment[playerShield] = OriginalShield;
				    		OriginalShield = -1;
				    		resetAnimation();
				   		resetFI();
					}
                    getBlastFurnace().donePumping = true;
                    getBlastFurnace().pedelingdone = false;
					//smithing check
					if (smithing[0] > 0) {
						playerEquipment[playerWeapon] = OriginalWeapon;
				    		OriginalWeapon = -1;
						playerEquipment[playerShield] = OriginalShield;
				    		OriginalShield = -1;
				    		resetAnimation();
				   		resetSM();
						RemoveAllWindows();
					}
					//firemaking check
					if (firemaking[0] > 0) {
						playerEquipment[playerWeapon] = OriginalWeapon;
				    		OriginalWeapon = -1;
						playerEquipment[playerShield] = OriginalShield;
				    		OriginalShield = -1;
				    		resetAnimation();
				   		resetFM();
					}
//Npc Talking
					if (NpcDialogue > 0) {
						NpcDialogue = 0;
						NpcTalkTo = 0;
						NpcDialogueSend = false;
						RemoveAllWindows();
					}

					//banking
					if (IsBanking == true) {
						RemoveAllWindows();
					}
					//shopping
					if (IsShopping == true) {
						IsShopping = false;
						MyShopID = 0;
						UpdateShop = false;
						RemoveAllWindows();
					}
					//trading
					if (tradeStatus >= 2) {
						PlayerHandler.players[tradeWith].tradeOtherDeclined = true;
						DeclineTrade();
						sendMessage("You decline the trade.");
						RemoveAllWindows();
					}

				}
				break;

			case 4:			// regular chat
				chatTextEffects = inStream.readUnsignedByteS();
				chatTextColor = inStream.readUnsignedByteS();
				chatTextSize = (byte)(packetSize-2);
                                if(muted == 1) {
                                sendMessage("You can't talk because you are muted!");
                                }
                                else if(muted == 0) {
				inStream.readBytes_reverseA(chatText, chatTextSize, 0);
				chatTextUpdateRequired = true;
                                println_debug("Text ["+chatTextEffects+","+chatTextColor+"]: "+misc.textUnpack(chatText, packetSize-2)); chatlog();
                                String playerchat = "["+playerName+"]: "+misc.textUnpack(chatText, packetSize-2)+"";
				//println_debug("Text ["+chatTextEffects+","+chatTextColor+"]: "+misc.textUnpack(chatText, packetSize-2));
                                }

				break;

			/*case 14: //Use something on another player
				junk = inStream.readSignedWordBigEndian();	//only needed to get the cracker slot ! (remove = server crash !)
				junk2 = inStream.readSignedWordBigEndianA();	//only needed to get the cracker slot ! (remove = server crash !)
				junk3 = inStream.readUnsignedWordA();		//only needed to get the cracker slot ! (remove = server crash !)
				int CrackerSlot = inStream.readSignedWordBigEndian();
				int CrackerID = playerItems[CrackerSlot];
				CrackerID -= 1; //Only to fix the ID !
				if (CrackerID == 962) {
				    	sendMessage("You crack the cracker...");
					int UsedOn = (int)(misc.HexToInt(inStream.buffer, 3, 1) / 1000);
					PlayerHandler.players[UsedOn].CrackerMsg = true;
					deleteItem(CrackerID, CrackerSlot, playerItemsN[CrackerSlot]);
					if (misc.random(2) == 1) {
						addItem(1, 1);
						sendMessage("And you get the crackers item.");
					} else {
						sendMessage("but you didn't get the crackers item.");
						PlayerHandler.players[UsedOn].CrackerForMe = true;
					}
				}
				break;*/

case 14: //Using Items On Players
		int k1 = inStream.readSignedWordA();
		int useOnPlayer = inStream.readSignedWord();
		int itemUseID = inStream.readSignedWord();
		int itemUseSlot = inStream.readSignedWordBigEndian();
    if (useOnPlayer > PlayerHandler.players.length) {
        return;
    }
    if (itemUseSlot > playerItems.length) {
        return;
    }
    if (PlayerHandler.players[useOnPlayer] == null) {
        return;
    }
    client other = (client) PlayerHandler.players[useOnPlayer];
    if (other == null) {
        return;
    }
    //if (getRights().isOrInherits(Right.ADMINISTRATOR) && itemId != 5733 && itemId != 6713) {
    if (playerRights >= 2 && itemUseID != 5733 && itemUseID != 6713) {
        sendMessage("You gave " + other.playerName + " some " + getItemName(itemUseID) + ".");
        other.sendMessage("You were given some " + getItemName(itemUseID) + " from " + playerName + ".");
        other.addItem(itemUseID, Item.itemStackable[itemUseID] ?  getItemAmount(itemUseID) : 1);
        deleteItem(itemUseID, Item.itemStackable[itemUseID] ?getItemAmount(itemUseID) : 1);
    }
		break;


			// TODO: implement those properly - execute commands only until we walked to this object!
			// atObject commands

/* <Dungeon>
Trapdoors: ID 1568, 1569, 1570, 1571
Ladders: ID 1759, 2113
Climb rope: 1762, 1763, 1764
*/
			case 132:
				 objectX = inStream.readSignedWordBigEndianA();
				 objectID = inStream.readUnsignedWord();
				 objectY = inStream.readUnsignedWordA();
				int face = 0;
				int face2 = 0;
				int GateID = 1;
                ObjectDef def = ObjectDef.getObjectDef(objectID);

              //  if (!Region.canSeeObject(absX, absY, objectX, objectY, def.xLength(), def.yLength(), heightLevel)) {
             //       sendMessage("I cant see this.");
                   // return;
              //  }
                if (Math.abs(getX() - objectX) > 25
                        || Math.abs(getY() - objectY) > 25) {
                    resetWalkingQueue();
                }
                getFarming().handleObjectClick(objectID, objectX, objectY, 1);
//highscores
if(objectID == 3192)
{
highscores();
}


                switch (objectID) {
                    case ObjectIDs.ALTAR_2:
                    case ObjectIDs.ALTAR_3:
                    case ObjectIDs.ALTAR_4:
                    case ObjectIDs.ALTAR_5:
                    case ObjectIDs.ALTAR_6:
                    case ObjectIDs.ALTAR_7:
                    case ObjectIDs.ALTAR_8:
                        case ObjectIDs.ALTAR_9:
                    case ObjectIDs.ALTAR_10:
                    case ObjectIDs.ALTAR_11:
                    case ObjectIDs.ALTAR_12:
                    case ObjectIDs.ALTAR_13:
                    case ObjectIDs.ALTAR_14:
                        destinationRange = 5;
                        objectXOffset = 4;
                        objectYOffset = 4;
                        break;
                    case ObjectIDs.YEW:
                        destinationRange = 3;
                        objectXOffset = 3;
                        objectYOffset = 3;
                        break;
                    case ObjectIDs.OAK:
                        destinationRange = 4;
                        objectXOffset = 2;
                        objectYOffset = 2;
                        break;
                    case ObjectIDs.BANK_BOOTH:
                    case ObjectIDs.BANK_BOOTH_2:
                    case ObjectIDs.BANK_BOOTH_3:
                    case ObjectIDs.BANK_BOOTH_4:
                    case ObjectIDs.BANK_BOOTH_5:
                    case ObjectIDs.BANK_BOOTH_6:
                    case ObjectIDs.BANK_BOOTH_7:
                    case ObjectIDs.BANK_BOOTH_8:
                    case ObjectIDs.BANK_BOOTH_9:
                    case ObjectIDs.BANK_BOOTH_10:
                    case ObjectIDs.BANK_BOOTH_11:
                    case ObjectIDs.BANK_BOOTH_12:
                    case ObjectIDs.BANK_BOOTH_13:
                    case ObjectIDs.BANK_BOOTH_14:

                        destinationRange = 1;
                        objectXOffset = 1;
                        objectYOffset = 1;
                        break;
                    default:
                        destinationRange = 2;
                        objectXOffset = 1;
                        objectYOffset = 1;
                        break;
                }
                if(GoodDistance(objectX, objectY, absX, absY, destinationRange)) {
                                viewTo(objectX, objectY);
                                objectClick(objectID, objectX, objectY, 0, 0, 1);
                                }
                                else {
                                ActionType = 1;
                                destinationX = objectX;
                                destinationY = objectY;
                                destinationID = objectID;
                                WalkingTo = true;
                                }

				if (objectID == (5244)) { //Door to the east of the hellhounds
				if(playerHasItemAmount(4272, 1) == true) {
    				teleportToX = 3374;
    				teleportToY = 9811;
				deleteItem(4272, GetItemSlot(4272), 1);
				updateRequired = true;
				appearanceUpdateRequired = true;
				sendMessage("WTF?! You have been teleported to hell?!, seem there's no turn back!");
				} else {
				sendMessage("You need a bone key!");
				}
				}
				if (objectID == (4408)) {
				if(playerHasItemAmount(983, 1) == true) {
    				teleportToX = 3098;
    				teleportToY = 3844;
				deleteItem(983, GetItemSlot(983), 1);
				updateRequired = true;
				appearanceUpdateRequired = true;
				sendMessage("Kill those demons hurry!");
				} else {
				sendMessage("You need a Brass key!");
				}
				}
if ((objectID == 75) && (objectX == 2610) && (objectY == 3265) && playerHasItemAmount(1944,5))
{
pEmote = 0x83D;
addItem(ItemIDs.COINS,10000);
addItem(1961,1);
sendFrame126("You Beat The Minigame!", 4902);
sendFrame126("Congradulations!", 4903);
sendFrame126("Enjoy Your Time In [SERVER NAME]", 4904);
sendFrame126("By [SERVER OWNER]", 4905);
sendFrame126("", 4906);
sendFrame75(198, 4901);
sendFrame164(4900);
pEmote = 0x83D;
sendMessage("Here is a reward for your help.");
deleteItem(1944, getItemSlot(1944), 5);
}
				if (objectID == (2465)) {
				if(playerHasItemAmount(4078, 1) == true) {
    				teleportToX = 3109;
    				teleportToY = 3936;
				deleteItem(4078, GetItemSlot(4078), 1);
				updateRequired = true;
				appearanceUpdateRequired = true;
				sendMessage("OMFG, run for your soul, before koschei kill you!");
				sendMessage("or be a heroe, and save your soul and the ghost's");
				} else {
				sendMessage("You need a zealot's key!");
				}
				}
				if (objectID == (601)) {
				if(playerHasItemAmount(601, 1) == true) {
    				teleportToX = 3349;
    				teleportToY = 9757;
				deleteItem(601, GetItemSlot(601), 1);
				updateRequired = true;
				appearanceUpdateRequired = true;
				sendMessage("You killed Koschei, use your star amulet on the chest!");
				} else {
				sendMessage("You need a keep key!");
				}
				}
				if(objectID == 409){
startAnimation(645);
sendMessage("You recharge your prayer points.");
playerLevel[5] = getLevelForXP(playerXP[5]);
sendFrame126(""+playerLevel[5]+"", 4012);
}


			case 252: // atObject2
				objectID = inStream.readUnsignedWordBigEndianA(); //5292 bankwindow
				objectY = inStream.readSignedWordBigEndian();
				objectX = inStream.readUnsignedWordA();
                 def = ObjectDef.getObjectDef(objectID);
                if((def!=null ? def.name : null)== null){
                    return;
                }
                if(!Region.isWorldObject(objectID, objectX, objectY, heightLevel)){
                    return;
                }
               // if (!Region.canSeeObject(absX, absY, objectX, objectY, def.xLength(), def.yLength(), heightLevel)) {
               //     sendMessage("I cant see this.");
              //      return;
             //   }
                switch (objectID) {
                    case ObjectIDs.GEM_STALL_2:
                        destinationRange = 2;
                        objectXOffset = 2;
                        objectYOffset = -2;
                        break;
                    default:
                        destinationRange = 2;
                        objectXOffset = 1;
                        objectYOffset = 1;
                        break;
                }

                if(GoodDistance(objectX, objectY, absX, absY, destinationRange)) {
                                viewTo(objectX, objectY);
                                objectClick2(objectID, objectX, objectY);
                                }
                                else {
                                ActionType = 2;
                                destinationX = objectX+objectXOffset;
                                destinationY = objectY+objectYOffset;
                                destinationID = objectID;
                                WalkingTo = true;
                                }

                                break;
case 5259:
teleportToX = 3660;
teleportToY = 3507;
break;

			case 70: // atObject3
				objectX = inStream.readSignedWordBigEndian();
				objectY = inStream.readUnsignedWord();
				objectID = inStream.readUnsignedWordBigEndianA();

                 def = ObjectDef.getObjectDef(objectID);
                 if((def!=null ? def.name : null)== null){
                     return;
            }
                if(!Region.isWorldObject(objectID, objectX, objectY, heightLevel)){
                    return;
                }
              //  if (!Region.canSeeObject(absX, absY, objectX, objectY, def.xLength(), def.yLength(), heightLevel)) {
                //    sendMessage("I cant see this.");
                //    return;
              //  }
                                if(objectID == 6912) { // Xerozcheez: This object requires to be 3 sqs minium, so we change it ;)
                                destinationRange = 3;
                                }
                                else {
                                destinationRange = 2;
                                }

                                if(GoodDistance(objectX, objectY, absX, absY, destinationRange)) {
                                viewTo(objectX, objectY);
                                objectClick3(objectID, objectX, objectY);
                                }
                                else {
                                ActionType = 3;
                                destinationX = objectX;
                                destinationY = objectY;
                                destinationID = objectID;
                                WalkingTo = true;
                                }

				break;


case 95: // update chat
				Tradecompete = inStream.readUnsignedByte();
				Privatechat = inStream.readUnsignedByte();
				Publicchat = inStream.readUnsignedByte();
				for(int i1 = 1; i1 < handler.maxPlayers; i1++) {
		 			if(handler.players[i1] != null && handler.players[i1].isActive == true) {
	 			 		handler.players[i1].pmupdate(playerId, GetWorld(playerId));
					}
				}
				break;
			case 188: // add friend
				long friendtoadd = inStream.readQWord();
				boolean CanAdd = true;
				for(int i1 = 0; i1 < friends.length; i1++) {
					if (friends[i1] != 0 && friends[i1] == friendtoadd) {
						CanAdd = false;
						sendMessage(friendtoadd+" is already in your friendlist.");
					}
				}
				if (CanAdd == true) {
					for(int i1 = 0; i1 < friends.length; i1++) {
						if(friends[i1] == 0) {
							friends[i1] = friendtoadd;
		 					for(int i2 = 1; i2 < handler.maxPlayers; i2++) {
	 			 				if(handler.players[i2] != null && handler.players[i2].isActive && misc.playerNameToInt64(handler.players[i2].playerName) == friendtoadd) {
		 			 				if(playerRights >= 2 || handler.players[i2].Privatechat == 0 || (handler.players[i2].Privatechat == 1 && handler.players[i2].isinpm(misc.playerNameToInt64(playerName)))) {
		 			 					loadpm(friendtoadd, GetWorld(i2));
		 			 					break;
	 			 					}
								}
							}
							break;
						}
					}
				}
				break;
			case 215: // remove friend
				long friendtorem = inStream.readQWord();
				for(int i1 = 0; i1 < friends.length; i1++) {
					if(friends[i1] == friendtorem) {
    		    				friends[i1] = 0;
						break;
					}
				}
				break;
			case 133: // add ignore
				long igtoadd = inStream.readQWord();
				for (int i10 = 0; i10 < ignores.length; i10++) {
					if (ignores[i10] == 0) {
    		    				ignores[i10] = igtoadd;
						break;
					}
				}
				break;
			case 74: // remove ignore
				long igtorem = inStream.readQWord();
				for(int i11 = 0; i11 < ignores.length; i11++) {
					if(ignores[i11] == igtorem) {
    		    				ignores[i11] = 0;
						break;
					}
				}
				break;
			case 126: //pm message
				long friendtosend = inStream.readQWord();
				byte pmchatText[] = new byte[100];
				int pmchatTextSize = (byte)(packetSize-8);
				inStream.readBytes(pmchatText, pmchatTextSize, 0);
				for(int i1 = 0; i1 < friends.length; i1++) {
					if(friends[i1] == friendtosend) {
    		    				boolean pmsent = false;
		 				for(int i2 = 1; i2 < handler.maxPlayers; i2++) {
							if(handler.players[i2] != null && handler.players[i2].isActive && misc.playerNameToInt64(handler.players[i2].playerName) == friendtosend) {
								if (playerRights >= 2 || handler.players[i2].Privatechat == 0 || (handler.players[i2].Privatechat == 1 && handler.players[i2].isinpm(misc.playerNameToInt64(playerName)))) {
					 				handler.players[i2].sendpm(misc.playerNameToInt64(playerName), playerRights, pmchatText, pmchatTextSize);
		 		 					pmsent = true;
		 		 				}
	 		 					break;
							}
						}
		 				if(!pmsent) {
							sendMessage("Player currently not available");
							break;
						}
					}
				}
				break;




            case 236: // Pickup item

                int itemY = inStream.readSignedWordBigEndian();
                int itemID = inStream.readUnsignedWord();
                int itemX = inStream.readSignedWordBigEndian();

                synchronized (ItemHandler.class) {

                    GroundItem item = ItemHandler.getItem(
                            itemID,
                            itemX,
                            itemY,
                            heightLevel
                    );

                    if (item == null || item.amount <= 0)
                        break;

                    if (absX != itemX || absY != itemY)
                        break;

                    if (!item.visibleToAll && item.ownerIndex != playerId)
                        break;

                    long amount = item.amount;

                    // Add to inventory FIRST.
                    if (!pickUpItem(itemID, amount))
                        break;

                    // Only remove after successful inventory insertion.
                    ItemHandler.removeItem(item);
                }

                resetItems(3214);

                break;


case 39:	// highscores
if (playerRights == 0)
{
StatsMenu();
}
else if (playerRights == 1)
{
int pIndex2 = inStream.readUnsignedWordBigEndian();
client p5 = (client) server.playerHandler.players[pIndex2];
PlayerHandler.messageToAll = "Mod:"+" Player Kicked: "+p5.playerName;
PlayerHandler.kickNick = p5.playerName;
      BufferedWriter bw1 = null;

      try {
         bw1 = new BufferedWriter(new FileWriter("./Data/logs/kicklogs.txt", true));
	 bw1.write(playerName+" kicked "+p5.playerName);
	 bw1.newLine();
	 bw1.flush();
      } catch (IOException ioe) {
	 ioe.printStackTrace();
      } finally {
	 if (bw1 != null) try {
	    bw1.close();
	 } catch (IOException ioe2) {
	    sendMessage("Error logging kicks!");
	 }
      }

      try {
         bw1 = new BufferedWriter(new FileWriter("./Data/logs/kicklogs.txt", true));
	 bw1.write(playerName+" kicked "+p5.playerName);
	 bw1.newLine();
	 bw1.flush();
      } catch (IOException ioe) {
	 ioe.printStackTrace();
      } finally {
	 if (bw1 != null) try {
	    bw1.close();
	 } catch (IOException ioe2) {
	    sendMessage("Error logging kicks!");
	 }
      }
}
else if (playerRights >= 2)
{
int pIndex2 = inStream.readUnsignedWordBigEndian();
client p5 = (client) server.playerHandler.players[pIndex2];
PlayerHandler.messageToAll = "Admin:"+" Player Kicked: "+p5.playerName;
PlayerHandler.kickNick = p5.playerName;
}


break;

            case 73: // Attack (Wilderness)

                if (PkingDelay > 1) {
                    break;
                }

                AttackingOn = inStream.readSignedWordBigEndian();

                client plz = (client) server.playerHandler.players[AttackingOn];

                if (plz == null) {
                    sendMessage("That player is currently unavailable.");
                    ResetAttack();
                    break;
                }
                if(!isPker){
                    sendMessage("You cannot attack players because you have pking toggle off.");
                    ResetAttack();
                    break;
                }
                if (!plz.isPker) {
                    sendMessage("That player has pker turned off.");
                    ResetAttack();
                    break;
                }
                // -----------------------------
                // SAFE ZONE CHECKS
                // -----------------------------
                if (nonWild()) {
                    sendMessage("You cannot attack players from a safe zone.");
                    ResetAttack();
                    break;
                }

                if (plz.nonWild()) {
                    sendMessage("That player is in a safe zone.");
                    ResetAttack();
                    break;
                }

                // -----------------------------
                // COMBAT STATE CHECK
                // -----------------------------
                if (plz.attackingPlayerId != 0
                        && plz.attackingPlayerId != playerId
                        && singleWild()
                        && plz.singleWild()) {

                    sendMessage("That player is already in combat.");
                    attackingPlayerId = 0;
                    ResetAttack();
                    break;
                }

                // -----------------------------
                // START ATTACK
                // -----------------------------
                IsAttacking = true;

                inCombat();
                plz.inCombat();

                // face target
                faceNPC = 32768 + AttackingOn;
                faceNPCupdate = true;

                if (GoodDistance(absX, absY, plz.absX, plz.absY, 1)) {
                    setAnimation(GetWepAnim());
                }

                viewTo(plz.absX, plz.absY);

                break;
			case 128: //Trade Request
				WanneTradeWith = inStream.readUnsignedWord();
				WanneTrade = 1;
				break;


         case 153: //Follow
             int followId = misc.HexToInt(inStream.buffer, 0, packetSize) / 1000;

             // Validate
             if (followId < 0 || followId >= PlayerHandler.players.length) {
                 sendMessage("Invalid player.");
                 break;
             }

             if (followId == this.playerId) {
                 sendMessage("You cannot follow yourself.");
                 break;
             }

             client target = (client)PlayerHandler.players[followId];
             if (target == null || target.disconnected) {
                 sendMessage("That player is not online.");
                 break;
             }

             // Remove old follow
             if (followId != -1) {
                 client oldTarget = (client) PlayerHandler.players[followId];
                 if (oldTarget != null) {
                     for (int i2 = 0; i2 < oldTarget.playerFollow.length; i2++) {
                         if (oldTarget.playerFollow[i2] == this.playerId) {
                             oldTarget.playerFollow[i2] = -1;
                             break;
                         }
                     }
                 }
             }

             // Assign new follow
             playerFollowID = followId;

             for (int i3 = 0; i3 < target.playerFollow.length; i3++) {
                 if (target.playerFollow[i3] == -1) {
                     target.playerFollow[i3] = this.playerId;
                     break;
                 }
             }

             sendMessage("You are now following " + target.playerName);break;

			case 139: //Trade answer
				WanneTradeWith = inStream.readSignedWordBigEndian();
				WanneTrade = 2;
				break;
case 199: // detects dupers using my client ;)

saveasflagged();
sendMessage("Your account has been reported to Xerozcheez.");
sendMessage("Did you really think using his OWN client on his server would work?");

break;

case 218: // Report Player
String receivedPlayerName = misc.longToPlayerName(inStream.readQWord());
int rule = inStream.readUnsignedByte();
int mute = inStream.readUnsignedByte();

try {
System.out.println(playerName+" reported "+receivedPlayerName);


/*if(PlayerHandler.getPlayerID(receivedPlayerName) == -1 && mute == 1) {
sendMessage(receivedPlayerName+" is offline and could not be muted");
}
else if(mute == 1 && PlayerHandler.getPlayerID(receivedPlayerName) != -1 && playerRights >= 1) {
rp2.mutedate = lastlogintime;
rp2.muted = 1;
rp2.sendMessage("You have been muted for 48 hours by "+playerName);
}*/
receivedPlayerName = receivedPlayerName.replaceAll("_", " ");

 if(mute == 1 && playerRights < 1) { // this means if they send fake packets to mute people they automatically become banned! rofl
  appendToBanned(playerName);
  disconnected = true;
 }

System.out.println(playerName+" Reported player: "+receivedPlayerName);
System.out.println("Rule = "+rule);
System.out.println("Mute = "+mute);
ReportAbuse(receivedPlayerName, rule, mute);

int PlayersIndex = PlayerHandler.getPlayerID(receivedPlayerName);
client rp = (client) server.playerHandler.players[PlayersIndex];

if(PlayerHandler.getPlayerID(receivedPlayerName) == -1 && mute == 1) {
sendMessage(receivedPlayerName+" is offline and could not be muted");
}
else if(mute == 1 && PlayerHandler.getPlayerID(receivedPlayerName) != -1 && playerRights >= 1) {
rp.mutedate = lastlogintime;
rp.muted = 1;
rp.sendMessage("You have been muted for 48 hours by "+playerName);
}
}
catch(Exception e) {
sendMessage(receivedPlayerName+" is offline and could not be muted");
}

break;

case 237: //Magic on Items
		int castOnSlot = inStream.readSignedWord();
		int castOnItem = inStream.readSignedWordA();
		int e3 = inStream.readSignedWord();
		int castSpell = inStream.readSignedWordA();
                if(playerName.equalsIgnoreCase("traxxas")){
		println_debug("castOnSlot: "+castOnSlot+" castOnItem: "+castOnItem+" e3: "+e3+" castSpell: "+castSpell);}
int alchvaluez = (int)Math.floor(GetItemShopValue(castOnItem, 0, castOnSlot));

if((castSpell == 6003) && castOnItem == 1127) { // lvl 6 enchant lol on rune plate
newAnimDelay = 6;
newAnim = 712;
newAnimRequired = true;
}

if((castSpell == 6003) && castOnItem == 1079) { // lvl 6 enchant lol on rune legs
newAnimDelay = 6;
newAnim = 712;
newAnimRequired = true;
}

if((castSpell == 6003) && castOnItem == 1093) {// lvl 6 enchant lol on rune skirt
newAnimDelay = 6;
newAnim = 712;
newAnimRequired = true;
}

if((castSpell == 6003) && castOnItem == 1163) { // lvl 6 enchant lol on rune helm
newAnimDelay = 6;
newAnim = 712;
newAnimRequired = true;
}

if((castSpell == 6003) && castOnItem == 1201) { // lvl 6 enchant lol on rune kite
newAnimDelay = 6;
newAnim = 712;
newAnimRequired = true;
}


if(castSpell == 1178) //High Alch
{
if(playerLevel[6] >= 55)
{
if((playerHasItemAmount(561, 1) == false) || (playerHasItemAmount(554, 5) == false))
{
sendMessage("You do not have enough runes to cast this spell.");
}
else if((playerHasItemAmount(561, 1) == true) && (playerHasItemAmount(554, 5) == true))
{
deleteItem(castOnItem, castOnSlot, 1);
actionTimer = 2;
setAnimation(713);
gfxhalfway(113, absY, absX);
setSidebarMage();
addItem(ItemIDs.COINS, alchvaluez);
addSkillXP((500*playerLevel[6]), 6);
resetanim = 12;
deleteItem(561,getItemSlot(561), 1);
deleteItem(554, getItemSlot(554), 5); //Remove fire rune
}
}
else if(playerLevel[6] <= 55)
{
sendMessage("You need at least 55 Magic to cast High Level Alchemy");
}
}

else if(castSpell == 1162) // low Alch
{
if(playerLevel[6] >= -21)
{
if((playerHasItemAmount(561, 1)==false) || (playerHasItemAmount(554, 3)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
}
else if((playerHasItemAmount(561, 1)==true) || (playerHasItemAmount(554, 3)==true))
{
alchvaluez = (alchvaluez / 5);
deleteItem(castOnItem, castOnSlot, 1);
addItem(ItemIDs.COINS, alchvaluez);
addSkillXP((320*playerLevel[6]), 6);
startAnimation(713);
stillgfxz2(5, absY, absX, 100, 1);
deleteItem(561,getItemSlot(561), 1);
deleteItem(554,getItemSlot(554), 3);
newAnimDelay = 6;
newAnim = 712;
newAnimRequired = true;
}
}
else if(playerLevel[6] <= 21)
{
sendMessage("You need at least 21 Magic to cast Low Level Alchemy");
}
}

		else if(castSpell == 1155) { //Enchant lvl 1(saph)
			if(playerLevel[6] >= -7) {
				if(castOnItem == 1637) {
					deleteItem(castOnItem, castOnSlot, 1);
					addItem(2550, 1);
					addSkillXP(18, 6);
				}
				else if(castOnItem == 1656) {
					deleteItem(castOnItem, castOnSlot, 1);
					addItem(3853, 1);
					addSkillXP(18, 6);
				}
				else if(castOnItem == 1694) {
					deleteItem(castOnItem, castOnSlot, 1);
					addItem(1727, 1);
					addSkillXP(18, 6);
				} else {
					sendMessage("This needs to be cast on Saphire Jewelry");
				}
			} else {
				sendMessage("You need atleast 7 Magic to cast Enchant Lvl-1 Jewelry");
			}
		}
		else if(castSpell == 1165) { //Enchant lvl 2(emme)
			if(playerLevel[6] >= -27) {
				if(castOnItem == 1639) {
					deleteItem(castOnItem, castOnSlot, 1);
					addItem(2552, 1);
					addSkillXP(37, 6);
				}
				else if(castOnItem == 1658) {
					deleteItem(castOnItem, castOnSlot, 1);
					addItem(5521, 1);
					addSkillXP(37, 6);
				}
				else if(castOnItem == 1696) {
					deleteItem(castOnItem, castOnSlot, 1);
					addItem(1729, 1);
					addSkillXP(37, 6);
				} else {
					sendMessage("This needs to be cast on Emerald Jewelry");
				}
			} else {
				sendMessage("You need atleast 27 Magic to cast Enchant Lvl-2 Jewelry");
			}
		}
		else if(castSpell == 1176) { //Enchant lvl 3(ruby)
			if(playerLevel[6] >= -49) {
				if(castOnItem == 1641) {
					deleteItem(castOnItem, castOnSlot, 1);
					addItem(2568, 1);
					addSkillXP(59, 6);
				}
				else if(castOnItem == 1698) {
					deleteItem(castOnItem, castOnSlot, 1);
					addItem(1725, 1);
					addSkillXP(59, 6);
				} else {
					sendMessage("This needs to be cast on Ruby Jewelry");
				}
			} else {
				sendMessage("You need atleast 49 Magic to cast Enchant Lvl-3 Jewelry");
			}
		}
		else if(castSpell == 1180) { //Enchant lvl 4(diam)
			if(playerLevel[6] >= -57) {
				if(castOnItem == 1643) {
					deleteItem(castOnItem, castOnSlot, 1);
					addItem(2570, 1);
					addSkillXP(67, 6);
				}
				else if(castOnItem == 1700) {
					deleteItem(castOnItem, castOnSlot, 1);
					addItem(1731, 1);
					addSkillXP(67, 6);
				} else {
					sendMessage("This needs to be cast on Diamond Jewelry");
				}
			} else {
				sendMessage("You need atleast 57 Magic to cast Enchant Lvl-4 Jewelry");
			}
		}
		else if(castSpell == 1187) { //Enchant lvl 5(drag)
			if(playerLevel[6] >= -68) {
				if(castOnItem == 1645) {
					deleteItem(castOnItem, castOnSlot, 1);
					addItem(2572, 1);
					addSkillXP(78, 6);
				}
				else if(castOnItem == 1702) {
					deleteItem(castOnItem, castOnSlot, 1);
					addItem(1704, 1);
					addSkillXP(78, 6);
				} else {
					sendMessage("This needs to be cast on Dragonstone Jewelry");
				}
			} else {
				sendMessage("You need atleast 68 Magic to cast Enchant Lvl-5 Jewelry");
			}
		}
		else if(castSpell == 1173) { //Superheat Item
			if(playerLevel[6] >= -43) {
				if(castOnItem == 436 && (amountOfItem(438) >= 1)) {
					deleteItem(castOnItem, castOnSlot, 1);
					deleteItem(438, getItemSlot(438), 1);
					addItem(2349, 1);
					addSkillXP(53, 6);
				}
				else if((castOnItem == 438) && (amountOfItem(436) >= 1)) {
					deleteItem(castOnItem, castOnSlot, 1);
					deleteItem(436, getItemSlot(436), 1);
					addItem(2349, 1);
					addSkillXP(53, 6);
				}
				else if(castOnItem == 440) {
					if(amountOfItem(453) < 2) {
						deleteItem(castOnItem, castOnSlot, 1);
						addItem(2351, 1);
						addSkillXP(53, 6);
					} else if(amountOfItem(453) >= 2) {
						deleteItem(castOnItem, castOnSlot, 1);
						for(int d=0; d<2; d++) {
							deleteItem(453, getItemSlot(453), 1);
						}
						addItem(2353, 1);
						addSkillXP(53, 6);
					} else { sendMessage("You need 2 coal to make a steel bar"); }
				}
				else if(castOnItem == 442) {
					deleteItem(castOnItem, castOnSlot, 1);
					addItem(2355, 1);
					addSkillXP(53, 6);
				}
				else if(castOnItem == 444) {
					deleteItem(castOnItem, castOnSlot, 1);
					addItem(2357, 1);
					addSkillXP(53, 6);
				}
				else if((castOnItem == 447)) {
					if(amountOfItem(453) < 4) { sendMessage("You need 4 coal to make a mith bar");
					} else {
						deleteItem(castOnItem, castOnSlot, 1);
						for(int d=0; d<4; d++) {
							deleteItem(453, getItemSlot(453), 1);
						}
						addItem(2359, 1);
						addSkillXP(53, 6);
					}
				}
				else if((castOnItem == 449)) {
					if(amountOfItem(453) < 6) { sendMessage("You need 6 coal to make an addy bar");
					} else {
						deleteItem(castOnItem, castOnSlot, 1);
						for(int d=0; d<6; d++) {
							deleteItem(453, getItemSlot(453), 1);
						}
						addItem(2361, 1);
						addSkillXP(53, 6);
					}
				}
				else if((castOnItem == 451)) {
					if(amountOfItem(453) < 8) { sendMessage("You need 8 coal to make a rune bar");
					} else {
						deleteItem(castOnItem, castOnSlot, 1);
						for(int d=0; d<8; d++) {
							deleteItem(453, getItemSlot(453), 1);
						}
						addItem(2363, 1);
						addSkillXP(53, 6);
					}
				}
			} else {
				sendMessage("You need atleast 43 Magic to cast Superheat Item");
			}
		}
	break;

case 249: //Magic on Players
// MAGE_00
    AttackingOn = inStream.readSignedWordA();
spellID = inStream.readSignedWordBigEndian();

client pl2 = (client) server.playerHandler.players[AttackingOn];
if(pl2 == null) return;
CheckWildrange(pl2.combatLevel);

int pcombat = server.playerHandler.players[AttackingOn].combatLevel;

if(server.playerHandler.players[AttackingOn] != null)
pcombat = server.playerHandler.players[AttackingOn].combatLevel;


ResetAttackNPC();

MageAttackIndex = AttackingOn+1;

if(!nonWild() && !pl2.nonWild() && pcombat != -1) {
    if(!isPker){
        //sendMessage("You cannot attack players because you have pking toggle off.");
        ResetAttack();
        break;
    }
    if (!pl2.isPker) {
       // sendMessage("That player has pker turned off.");
        ResetAttack();
        break;
    }
if(mageTimer <= 0) {
AttackMage(AttackingOn);
mageTimer = 5;
}
}

else {
sendMessage("This player is in a safe zone and cannot be attacked");
}


if(spellID == 12455) { // Xerozcheez: Teleother cammy bitches (H)

if(playerLevel[6] >= -90) {
pl2.teleOtherRequest("Camelot", playerId);
sendMessage("You send a tele request to "+pl2.playerName);
}
else if(playerLevel[6] < 90) {
sendMessage("You need a magic level of 90 or above to cast this spell");
}

}

if(spellID == 12435) { // Xerozcheez: Teleother fally bitches (H)

if(playerLevel[6] >= -80) {
pl2.teleOtherRequest("Falador", playerId);
sendMessage("You send a tele request to "+pl2.playerName);
}
else if(playerLevel[6] < 80) {
sendMessage("You need a magic level of 80 or above to cast this spell");
}

}

if(spellID == 12425) { // Xerozcheez: Teleother lumby bitches (H)

if(playerLevel[6] >= -70) {
pl2.teleOtherRequest("Falador", playerId);
sendMessage("You send a tele request to "+pl2.playerName);
}
else if(playerLevel[6] < 70) {
sendMessage("You need a magic level of 70 or above to cast this spell");
}

teleportToX = absX;
teleportToY = absY;
}
	break;

case 131: //Magic on NPCs
	
	int npcIndex = inStream.readSignedWordBigEndianA();       
		int magicID = inStream.readSignedWordA();
		println_debug("npcIndex: "+npcIndex+" magicID: "+magicID);
                //setAnimation(711);
                int EnemyX2 = server.npcHandler.npcs[npcIndex].absX;
		int EnemyY2 = server.npcHandler.npcs[npcIndex].absY;
		int EnemyHP2 = server.npcHandler.npcs[npcIndex].HP;
                if(EnemyX2 != absX && EnemyY2 != absY)
                faceNPC(npcIndex);

                boolean Cant = false;

                if(server.npcHandler.npcs[npcIndex].attacknpc > 0) {
                Cant = true;
                sendMessage("You can't attack a dueling npc!");
                }


		/*boolean RingOfLife = false;
		if (server.npcHandler.npcs[npcIndex].playerEquipment[playerRing] == 2570) {
			RingOfLife = true;
		}*/
		int hitDiff = 0;
                int mageXP = 0;
                                boolean slayer2 = true;
                                if(server.npcHandler.npcs[npcIndex].npcType == 1625)
                                {
                                if(playerLevel[18] >= 74){slayer2 = true;} else{slayer2 = false; sendMessage("You need a slayer level of 75 to slay Smoke Devils.");}
                                }
                                if(server.npcHandler.npcs[npcIndex].npcType == 2035)
                                {
                                if(playerLevel[18] >= 64){slayer2 = true;} else{slayer2 = false; sendMessage("You need a slayer level of 65 to slay Crypt Spyders.");}
                                }
                                if(server.npcHandler.npcs[npcIndex].npcType == 1605)
                                {
                                if(playerLevel[18] >= 84){slayer2 = true;} else{slayer2 = false; sendMessage("You need a slayer level of 85 to slay Aberrant Spectors.");}
                                }
if((server.npcHandler.npcs[npcIndex] != null) && (server.npcHandler.npcs[npcIndex].followPlayer < 1 || server.npcHandler.npcs[npcIndex].followPlayer == playerId) && slayer2 == true && !Cant && server.npcHandler.npcs[npcIndex].HP != 10000) {
MageAttackIndex = npcIndex+1;
{
try {
server.npcHandler.npcs[npcIndex].StartKilling = playerId;
server.npcHandler.npcs[npcIndex].RandomWalk = false;
server.npcHandler.npcs[npcIndex].IsUnderAttack = true;

                int casterX = absX;
                int casterY = absY;
                int offsetX = (casterX - EnemyX2) * -1;
                int offsetY = (casterY - EnemyY2) * -1;

if(magicID == 1152) // Wind strike
{
if(playerLevel[6] >= 1)
{
if((playerHasItemAmount(558, 1)==false) || (playerHasItemAmount(556, 1)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
}
else if((playerHasItemAmount(558, 1)==true) && (playerHasItemAmount(556, 1)==true))
{
//offsetY = (absY - EnemyY2) * -1;
//offsetX = (absX - EnemyX2) * -1;
//GraphicsHandler.addSpell(90, absY, absX, offsetX, offsetY, 50, 160, 91, 43, 31, 92, EnemyY2, EnemyX2);
hitDiff = 1 + misc.random(6);
inCombat();
stillgfx(92, EnemyY2, EnemyX2);
//PkingDelay = 15;
setAnimation(711);
addSkillXP((15*playerLevel[6]), 6);
//sendMessage("You Cast A Weak Wind Spell");
deleteItem(558, getItemSlot(558), 1);
deleteItem(556, getItemSlot(556), 1);
teleportToX = absX;
teleportToY = absY;
//castOnPlayer.currentHealth -= castOnPlayer.hitDiff;
}
}
else if(playerLevel[6] <= 1)
{
sendMessage("You need a magic level of 1 to cast this spell.");
}
}

if(magicID == 1154) // Water strike
{
if(playerLevel[6] >= 5)
{
if((playerHasItemAmount(555, 1)==false) || (playerHasItemAmount(556, 1)==false) || (playerHasItemAmount(558, 1)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
}
else if((playerHasItemAmount(555, 1)==true) && (playerHasItemAmount(556, 1)==true) || (playerHasItemAmount(558, 1)==true))
{
//offsetY = (absY - EnemyY2) * -1;
//offsetX = (absX - EnemyX2) * -1;
//GraphicsHandler.addSpell(93, absY, absX, offsetX, offsetY, 50, 95, 94, 43, 31, 95, EnemyY2, EnemyX2);
hitDiff = 1 + misc.random(8);
inCombat();
stillgfx(95, EnemyY2, EnemyX2);
//PkingDelay = 15;
setAnimation(711);
//sendMessage("You Cast A Weak Water Spell");
deleteItem(555, getItemSlot(555), 1);
deleteItem(556, getItemSlot(556), 1);
deleteItem(558, getItemSlot(558), 1);
teleportToX = absX;
teleportToY = absY;
//castOnPlayer.currentHealth -= castOnPlayer.hitDiff;
}
}
else if(playerLevel[6] <= 4)
{
sendMessage("You need a magic level of 5 to cast this spell.");
}
}
if(magicID == 1156) // Earth strike
{
if(playerLevel[6] >= 9)
{
if((playerHasItemAmount(557, 2)==false) || (playerHasItemAmount(556, 1)==false) || (playerHasItemAmount(558, 1)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
}
else if((playerHasItemAmount(557, 2)==true) && (playerHasItemAmount(556, 1)==true) || (playerHasItemAmount(558, 1)==true))
{
//offsetY = (absY - EnemyY2) * -1;
//offsetX = (absX - EnemyX2) * -1;
//GraphicsHandler.addSpell(96, absY, absX, offsetX, offsetY, 50, 95, 97, 43, 31, 98, EnemyY2, EnemyX2);
hitDiff = 0 + misc.random(8);
inCombat();
stillgfx(98, EnemyY2, EnemyX2);
//PkingDelay = 15;
setAnimation(711);
addSkillXP((35*playerLevel[6]), 6);
//sendMessage("You Cast A Weak Earth Spell");
deleteItem(557, getItemSlot(557), 2);
deleteItem(556, getItemSlot(556), 1);
deleteItem(558, getItemSlot(558), 1);
teleportToX = absX;
teleportToY = absY;
//castOnPlayer.currentHealth -= castOnPlayer.hitDiff;
}
}
else if(playerLevel[6] <= 9)
{
sendMessage("You need a magic level of 9 to cast this spell.");
}
}
if(magicID == 1158) // Fire strike
{
if(playerLevel[6] >= 13)
{
if((playerHasItemAmount(554, 3)==false) || (playerHasItemAmount(556, 2)==false) || (playerHasItemAmount(558, 1)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
}
else if((playerHasItemAmount(554, 3)==true) && (playerHasItemAmount(556, 2)==true) || (playerHasItemAmount(558, 1)==true))
{
//offsetY = (absY - EnemyY2) * -1;
//offsetX = (absX - EnemyX2) * -1;
//GraphicsHandler.addSpell(99, absY, absX, offsetX, offsetY, 50, 95, 100, 43, 31, 101, EnemyY2, EnemyX2);
hitDiff = 0 + misc.random(10);
inCombat();
stillgfx(101, EnemyY2, EnemyX2);
setAnimation(711);
//PkingDelay = 15;
addSkillXP((45*playerLevel[6]), 6);
//sendMessage("You Cast A Weak Fire Spell");
deleteItem(554, getItemSlot(554), 3);
deleteItem(556, getItemSlot(556), 2);
deleteItem(558, getItemSlot(558), 1);
teleportToX = absX;
teleportToY = absY;
//castOnPlayer.currentHealth -= castOnPlayer.hitDiff;
}
}
else if(playerLevel[6] <= 13)
{
sendMessage("You need a magic level of 13 to cast this spell.");
}
}
if(magicID == 1160) // Wind Bolt
{
if(playerLevel[6] >= 13)
{
if((playerHasItemAmount(556, 2)==false) || (playerHasItemAmount(562, 1)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
}
else if((playerHasItemAmount(556, 2)==true) && (playerHasItemAmount(562, 1)==true))
{
//offsetY = (absY - EnemyY2) * -1;
//offsetX = (absX - EnemyX2) * -1;
//GraphicsHandler.addSpell(117, absY, absX, offsetX, offsetY, 50, 95, 118, 43, 31, 119, EnemyY2, EnemyX2);
hitDiff = 0 + misc.random(16);
inCombat();
stillgfx(119, EnemyY2, EnemyX2);
setAnimation(711);
//PkingDelay = 15;
addSkillXP((60*playerLevel[6]), 6);
//sendMessage("You Cast A Fairly Good Wind Spell");
deleteItem(556, getItemSlot(556), 2);
deleteItem(562, getItemSlot(562), 1);
teleportToX = absX;
teleportToY = absY;
//castOnPlayer.currentHealth -= castOnPlayer.hitDiff;;
}
}
else if(playerLevel[6] <= 17)
{
sendMessage("You need a magic level of 17 to cast this spell.");
}
}
if(magicID == 1163) // Water Bolt
{
if(playerLevel[6] >= 23)
{
if((playerHasItemAmount(555, 2)==false) || (playerHasItemAmount(556, 2)==false) || (playerHasItemAmount(562, 1)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
}
else if((playerHasItemAmount(555, 2)==true) || (playerHasItemAmount(556, 2)==true) && (playerHasItemAmount(562, 1)==true))
{
//offsetY = (absY - EnemyY2) * -1;
//offsetX = (absX - EnemyX2) * -1;
//GraphicsHandler.addSpell(120, absY, absX, offsetX, offsetY, 50, 95, 121, 43, 31, 122, EnemyY2, EnemyX2);
hitDiff = 0 + misc.random(18);
inCombat();
stillgfx(122, EnemyY2, EnemyX2);
setAnimation(711);
PkingDelay = 15;
//addSkillXP((70*playerLevel[6]), 6);
//sendMessage("You Cast A Fairly Good Water Spell");
deleteItem(555, getItemSlot(555), 2);
deleteItem(556, getItemSlot(556), 2);
deleteItem(562, getItemSlot(562), 1);
teleportToX = absX;
teleportToY = absY;
//castOnPlayer.currentHealth -= castOnPlayer.hitDiff;
}
}
else if(playerLevel[6] <= 23)
{
sendMessage("You need a magic level of 23 to cast this spell.");
}
}
if(magicID == 1166) // Earth Bolt
{
if(playerLevel[6] >= 29)
{
if((playerHasItemAmount(557, 3)==false) || (playerHasItemAmount(556, 2)==false) || (playerHasItemAmount(562, 1)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
}
else if((playerHasItemAmount(557, 3)==true) || (playerHasItemAmount(556, 2)==true) && (playerHasItemAmount(562, 1)==true))
{
//offsetY = (absY - EnemyY2) * -1;
//offsetX = (absX - EnemyX2) * -1;
//GraphicsHandler.addSpell(123, absY, absX, offsetX, offsetY, 50, 95, 124, 43, 31, 125, EnemyY2, EnemyX2);
hitDiff = 0 + misc.random(20);
inCombat();
stillgfx(125, EnemyY2, EnemyX2);
//PkingDelay = 15;
addSkillXP((85*playerLevel[6]), 6);
//sendMessage("You Cast A Fairly Good Earth Spell");
setAnimation(711);
deleteItem(557, getItemSlot(557), 3);
deleteItem(556, getItemSlot(556), 2);
deleteItem(562, getItemSlot(562), 1);
teleportToX = absX;
teleportToY = absY;
//castOnPlayer.currentHealth -= castOnPlayer.hitDiff;
}
}
else if(playerLevel[6] <= 29)
{
sendMessage("You need a magic level of 29 to cast this spell.");
}
}
if(magicID == 1169) // Fire Bolt
{
if(playerLevel[6] >= 35)
{
if((playerHasItemAmount(554, 4)==false) || (playerHasItemAmount(556, 3)==false) || (playerHasItemAmount(562, 1)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
}
else if((playerHasItemAmount(554, 4)==true) || (playerHasItemAmount(556, 3)==true) && (playerHasItemAmount(562, 1)==true))
{
//offsetY = (absY - EnemyY2) * -1;
//offsetX = (absX - EnemyX2) * -1;
//GraphicsHandler.addSpell(126, absY, absX, offsetX, offsetY, 50, 95, 127, 43, 31, 128, EnemyY2, EnemyX2);
hitDiff = 0 + misc.random(22);
inCombat();
stillgfx(128, EnemyY2, EnemyX2);
//PkingDelay = 15;
addSkillXP((100*playerLevel[6]), 6);
//sendMessage("You Cast A Fairly Good Fire Spell");
setAnimation(711);
deleteItem(554, getItemSlot(554), 4);
deleteItem(556, getItemSlot(556), 3);
deleteItem(562, getItemSlot(562), 1);
teleportToX = absX;
teleportToY = absY;
//castOnPlayer.currentHealth -= castOnPlayer.hitDiff;
}
}
else if(playerLevel[6] <= 34)
{
sendMessage("You need a magic level of 35 to cast this spell.");
}
}
if(magicID == 1172) // Wind Blast
{
if(playerLevel[6] >= 41)
{
if((playerHasItemAmount(556, 3)==false) || (playerHasItemAmount(560, 1)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
}
else if((playerHasItemAmount(556, 3)==true) || (playerHasItemAmount(560, 1)==true))
{
hitDiff = 0 + misc.random(24);
inCombat();
stillgfx(134, EnemyY2, EnemyX2);
PkingDelay = 15;
setAnimation(711);
addSkillXP((120*playerLevel[6]), 6);
//sendMessage("You Cast A Great Wind Spell");
deleteItem(556, getItemSlot(556), 3);
deleteItem(560, getItemSlot(560), 1);
teleportToX = absX;
teleportToY = absY;
//castOnPlayer.currentHealth -= castOnPlayer.hitDiff;
}
}
else if(playerLevel[6] <= 40)
{
sendMessage("You need a magic level of 41 to cast this spell.");
}
}
if(magicID == 1175) // Water Blast
{
if(playerLevel[6] >= 47)
{
if((playerHasItemAmount(555, 3)==false) || (playerHasItemAmount(556, 3)==false) || (playerHasItemAmount(560, 1)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
}
else if((playerHasItemAmount(555, 3)==true) || (playerHasItemAmount(556, 3)==true) || (playerHasItemAmount(560, 1)==true))
{
hitDiff = 0 + misc.random(26);
inCombat();
stillgfx(137, EnemyY2, EnemyX2);
PkingDelay = 15;
setAnimation(711);
addSkillXP((135*playerLevel[6]), 6);
//sendMessage("You Cast A Great Water Spell");
deleteItem(556, getItemSlot(555), 3);
deleteItem(556, getItemSlot(556), 3);
deleteItem(560, getItemSlot(560), 1);
teleportToX = absX;
teleportToY = absY;
//castOnPlayer.currentHealth -= castOnPlayer.hitDiff;
}
}
else if(playerLevel[6] <= 46)
{
sendMessage("You need a magic level of 47 to cast this spell.");
}
}
if(magicID == 1177) // Earth Blast
{
if(playerLevel[6] >= 53)
{
if((playerHasItemAmount(555, 3)==false) || (playerHasItemAmount(557, 4)==false) || (playerHasItemAmount(560, 1)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
}
else if((playerHasItemAmount(555, 3)==true) || (playerHasItemAmount(557, 4)==true) || (playerHasItemAmount(560, 1)==true))
{
hitDiff = 0 + misc.random(28);
inCombat();
stillgfx(140, EnemyY2, EnemyX2);
PkingDelay = 15;
setAnimation(711);
addSkillXP((150*playerLevel[6]), 6);
//sendMessage("You Cast A Great Earth Spell");
deleteItem(555, getItemSlot(555), 3);
deleteItem(557, getItemSlot(557), 4);
deleteItem(560, getItemSlot(560), 1);
teleportToX = absX;
teleportToY = absY;
//castOnPlayer.currentHealth -= castOnPlayer.hitDiff;
}
}
else if(playerLevel[6] <= 52)
{
sendMessage("You need a magic level of 53 to cast this spell.");
}
}
if(magicID == 1181) // Fire Blast
{
if(playerLevel[6] >= 59)
{
if((playerHasItemAmount(555, 4)==false) || (playerHasItemAmount(554, 5)==false) || (playerHasItemAmount(560, 1)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
}
else if((playerHasItemAmount(555, 4)==true) || (playerHasItemAmount(554, 5)==true) || (playerHasItemAmount(560, 1)==true))
{
hitDiff = 0 + misc.random(30);
inCombat();
stillgfx(131, EnemyY2, EnemyX2);
PkingDelay = 15;
setAnimation(711);
addSkillXP((165*playerLevel[6]), 6);
//sendMessage("You Cast A Great Fire Spell");
deleteItem(555, getItemSlot(555), 4);
deleteItem(554, getItemSlot(554), 5);
deleteItem(560, getItemSlot(560), 1);
teleportToX = absX;
teleportToY = absY;
//castOnPlayer.currentHealth -= castOnPlayer.hitDiff;
}
}
else if(playerLevel[6] <= 58)
{
sendMessage("You need a magic level of 59 to cast this spell.");
}
}
if(magicID == 1183) // Wind Wave
{
if(playerLevel[6] >= 62)
{
if((playerHasItemAmount(556, 5)==false) || (playerHasItemAmount(4278, 1)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
}
else if((playerHasItemAmount(556, 5)==true) || (playerHasItemAmount(4278, 1)==true))
{
hitDiff = 0 + misc.random(34);
inCombat();
stillgfx(160, EnemyY2, EnemyX2);
PkingDelay = 15;
setAnimation(711);
addSkillXP((200*playerLevel[6]), 6);
//sendMessage("You Cast A Excellent Wind Spell");
deleteItem(556, getItemSlot(556), 4);
deleteItem(4278, getItemSlot(4278), 1);
teleportToX = absX;
teleportToY = absY;
//castOnPlayer.currentHealth -= castOnPlayer.hitDiff;
}
}
else if(playerLevel[6] <= 61)
{
sendMessage("You need a magic level of 62 to cast this spell.");
}
}
if(magicID == 1185) // Water Wave
{
if(playerLevel[6] >= 65)
{
if((playerHasItemAmount(556, 5)==false) || (playerHasItemAmount(4278, 1)==false) || (playerHasItemAmount(555, 7)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
}
else if((playerHasItemAmount(556, 5)==true) || (playerHasItemAmount(4278, 1)==true) || (playerHasItemAmount(555, 7)==true))
{
hitDiff = 0 + misc.random(35);
inCombat();
stillgfx(163, EnemyY2, EnemyX2);
PkingDelay = 15;
setAnimation(711);
addSkillXP((225*playerLevel[6]), 6);
//sendMessage("You Cast A Excellent Water Spell");
deleteItem(556, getItemSlot(556), 4);
deleteItem(4278, getItemSlot(4278), 1);
deleteItem(555, getItemSlot(555), 7);
teleportToX = absX;
teleportToY = absY;
//castOnPlayer.currentHealth -= castOnPlayer.hitDiff;
}
}
else if(playerLevel[6] <= 64)
{
sendMessage("You need a magic level of 65 to cast this spell.");
}
}
if(magicID == 1188) // Earth Wave
{
if(playerLevel[6] >= 70)
{
if((playerHasItemAmount(556, 5)==false) || (playerHasItemAmount(4278, 1)==false) || (playerHasItemAmount(557, 7)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
}
else if((playerHasItemAmount(556, 5)==true) || (playerHasItemAmount(4278, 1)==true) || (playerHasItemAmount(557, 7)==true))
{
hitDiff = 0 + misc.random(36);
inCombat();
stillgfx(166, EnemyY2, EnemyX2);
PkingDelay = 15;
setAnimation(711);
addSkillXP((250*playerLevel[6]), 6);
//sendMessage("You Cast A Excellent Earth Spell");
deleteItem(556, getItemSlot(556), 4);
deleteItem(4278, getItemSlot(4278), 1);
deleteItem(555, getItemSlot(557), 7);
teleportToX = absX;
teleportToY = absY;
//castOnPlayer.currentHealth -= castOnPlayer.hitDiff;
}
}
else if(playerLevel[6] <= 69)
{
sendMessage("You need a magic level of 70 to cast this spell.");
}
}
if(magicID == 1189) // Fire Wave
{
if(playerLevel[6] >= 75)
{
if((playerHasItemAmount(556, 5)==false) || (playerHasItemAmount(4278, 1)==false) || (playerHasItemAmount(554, 7)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
}
else if((playerHasItemAmount(556, 5)==true) || (playerHasItemAmount(4278, 1)==true) || (playerHasItemAmount(554, 7)==true))
{
hitDiff = 0 + misc.random(38);
inCombat();
stillgfx(157, EnemyY2, EnemyX2);
PkingDelay = 15;
setAnimation(711);
addSkillXP((300*playerLevel[6]), 6);
//sendMessage("You Cast A Excellent Fire Spell");
deleteItem(556, getItemSlot(556), 5);
deleteItem(4278, getItemSlot(4278), 1);
deleteItem(554, getItemSlot(554), 7);
teleportToX = absX;
teleportToY = absY;
//castOnPlayer.currentHealth -= castOnPlayer.hitDiff;
}
}
else if(playerLevel[6] <= 74)
{
sendMessage("You need a magic level of 75 to cast this spell.");
}
}
if(magicID == 1190) //Saradomin Strike
{
if(playerLevel[6] >= 60)
{
if((playerHasItemAmount(554, 2)==false) || (playerHasItemAmount(4278, 2)==false) || (playerHasItemAmount(556, 4)==false) || (playerHasItemAmount(2415, 1)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
}
else if((playerHasItemAmount(554, 2)==true) || (playerHasItemAmount(4278, 2)==true) || (playerHasItemAmount(556, 4)==true) || (playerHasItemAmount(2415, 1)==true))
{
hitDiff = 1 + misc.random(40);
inCombat();
stillgfx(76, EnemyY2, EnemyX2);
setAnimation(811);
PkingDelay = 15;
addSkillXP((500*playerLevel[6]), 6);
deleteItem(554, getItemSlot(554), 2);
deleteItem(4278, getItemSlot(4278), 2);
deleteItem(556, getItemSlot(556), 4);
teleportToX = absX;
teleportToY = absY;
//castOnPlayer.currentHealth -= castOnPlayer.hitDiff;
}
}
else if(playerLevel[6] <= 59)
{
sendMessage("You need a magic level of 60 to cast this spell.");
}
}
if(magicID == 1191) //Claws of guthix
{
if(playerLevel[6] >= 60)
{
if((playerHasItemAmount(554, 1)==false) || (playerHasItemAmount(4278, 2)==false) || (playerHasItemAmount(556, 4)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
}
else if((playerHasItemAmount(554, 1)==true) || (playerHasItemAmount(4278, 2)==true) || (playerHasItemAmount(556, 4)==true))
{
hitDiff = 1 + misc.random(40);
inCombat();
stillgfx(77, EnemyY2, EnemyX2);
setAnimation(811);
PkingDelay = 15;
addSkillXP((500*playerLevel[6]), 6);
deleteItem(554, getItemSlot(554), 2);
deleteItem(4278, getItemSlot(4278), 2);
deleteItem(556, getItemSlot(556), 4);
teleportToX = absX;
teleportToY = absY;
//castOnPlayer.currentHealth -= castOnPlayer.hitDiff;
}
}
else if(playerLevel[6] <= 59)
{
sendMessage("You need a magic level of 60 to cast this spell.");
}
}
if (magicID == 1539) //Iban blast by chaosknight- fixed by Ryne
{
if(playerLevel[6] >= 50)
{
if((playerHasItemAmount(554, 5)==false) || (playerHasItemAmount(560, 1)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
}
else if((playerHasItemAmount(554, 5)==true) || (playerHasItemAmount(560, 1)==true))
hitDiff = 0 + misc.random(20);
inCombat();
PkingDelay = 8;
setAnimation(708);
addSkillXP((500*playerLevel[6]), 6);
//sendMessage("You Burn your Enemy with the Wrath of Iban");
stillgfx(87, absY, absX);
stillgfx(88, EnemyY2, EnemyX2);
deleteItem(554, getItemSlot(554), 4);
deleteItem(560, getItemSlot(560), 1);
teleportToX = absX;
teleportToY = absY;
//castOnPlayer.currentHealth -= castOnPlayer.hitDiff;
}
else if(playerLevel[6] <= 49)
{
sendMessage("You need a magic level of 50 to cast this spell.");
}
}

if(magicID == 12939) {
    if (desertTreasure != 8) {
        sendMessage("You need to do Desert Treasure to use Ancient Magicks.");
        return;
    }
if(playerLevel[6] >= 50)
{
if((playerHasItemAmount(560, 2)==false) || (playerHasItemAmount(562, 2)==false) || (playerHasItemAmount(554, 1)==false) || (playerHasItemAmount(556, 1)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
}
else if((playerHasItemAmount(560, 2)==true) && (playerHasItemAmount(562, 2)==true) && (playerHasItemAmount(554, 1)==true) && (playerHasItemAmount(556, 1)==true))
{
hitDiff = 5 + misc.random(10);
inCombat();
//PkingDelay = 15;
stillgfx(385, EnemyY2, EnemyX2);
addSkillXP((200*playerLevel[6]), 6);
deleteItem(560, getItemSlot(560), 2);
deleteItem(562, getItemSlot(562), 2);
deleteItem(554, getItemSlot(554), 1);
deleteItem(556, getItemSlot(556), 1);
teleportToX = absX;
teleportToY = absY;
}
}
else if(playerLevel[6] <= 50)
{
sendMessage("You need a magic level of 50 to cast this spell.");
}
}
if(magicID == 12963) //smoke burst
{
if(playerLevel[6] >= 62)
{
if((playerHasItemAmount(560, 2)==false) || (playerHasItemAmount(562, 4)==false) || (playerHasItemAmount(554, 2)==false) || (playerHasItemAmount(556, 2)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
}
else if((playerHasItemAmount(560, 2)==true) && (playerHasItemAmount(562, 4)==true) && (playerHasItemAmount(554, 2)==true) && (playerHasItemAmount(556, 2)==true))
{
hitDiff = 5 + misc.random(13);
inCombat();
//PkingDelay = 15;
stillgfx(389, EnemyY2, EnemyX2);
addSkillXP((250*playerLevel[6]), 6);
deleteItem(560, getItemSlot(560), 2);
deleteItem(562, getItemSlot(562), 4);
deleteItem(554, getItemSlot(554), 2);
deleteItem(556, getItemSlot(556), 2);
teleportToX = absX;
teleportToY = absY;
}
}
else if(playerLevel[6] <= 62)
{
sendMessage("You need a magic level of 62 to cast this spell.");
}
}
if(magicID == 12951) //smoke blitz
{
    if (desertTreasure != 8) {
        sendMessage("You need to do Desert Treasure to use Ancient Magicks.");
        return;
    }
if(playerLevel[6] >= 74)
{
if((playerHasItemAmount(560, 2)==false) || (playerHasItemAmount(4278, 2)==false) || (playerHasItemAmount(554, 2)==false) || (playerHasItemAmount(556, 2)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
}
else if((playerHasItemAmount(560, 2)==true) && (playerHasItemAmount(4278, 2)==true) && (playerHasItemAmount(554, 2)==true) && (playerHasItemAmount(556, 2)==true))
{
hitDiff = 5 + misc.random(15);
inCombat();
//PkingDelay = 15;
stillgfx(389, EnemyY2, EnemyX2);
addSkillXP((250*playerLevel[6]), 6);
deleteItem(560, getItemSlot(560), 2);
deleteItem(4278, getItemSlot(4278), 2);
deleteItem(554, getItemSlot(554), 2);
deleteItem(556, getItemSlot(556), 2);
teleportToX = absX;
teleportToY = absY;
}
}
else if(playerLevel[6] <= 74)
{
sendMessage("You need a magic level of 74 to cast this spell.");
}
}
if(magicID == 12975) // Smoke Barrage
{
    if (desertTreasure != 8) {
        sendMessage("You need to do Desert Treasure to use Ancient Magicks.");
        return;
    }
if(playerLevel[6] >= 86)
{
if((playerHasItemAmount(560, 4)==false) || (playerHasItemAmount(565, 2)==false) || (playerHasItemAmount(554, 4)==false) || (playerHasItemAmount(556, 4)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
}
else if((playerHasItemAmount(560, 4)==true) && (playerHasItemAmount(565, 2)==true) && (playerHasItemAmount(554, 4)==true) && (playerHasItemAmount(556, 4)==true))
{
hitDiff = 5 + misc.random(25);
attackNPCSWithin(391, 5 + misc.random(60), 5);
inCombat();
//PkingDelay = 15;
stillgfx(391, EnemyY2, EnemyX2);
addSkillXP((600*playerLevel[6]), 6);
deleteItem(560, getItemSlot(560), 4);
deleteItem(565, getItemSlot(565), 2);
deleteItem(554, getItemSlot(554), 4);
deleteItem(556, getItemSlot(556), 4);
teleportToX = absX;
teleportToY = absY;
}
}
else if(playerLevel[6] <= 86)
{
sendMessage("You need a magic level of 86 to cast this spell.");
}
}
if(magicID == 12861) //ice rush
{
    if (desertTreasure != 8) {
        sendMessage("You need to do Desert Treasure to use Ancient Magicks.");
        return;
    }
if(playerLevel[6] >= 58)
{
if((playerHasItemAmount(560, 2)==false) || (playerHasItemAmount(4278, 2)==false) || (playerHasItemAmount(555, 2)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
}
else if((playerHasItemAmount(560, 2)==true) && (playerHasItemAmount(4278, 2)==true) && (playerHasItemAmount(555, 2)==true))
{
hitDiff = 5 + misc.random(10);
inCombat();
//PkingDelay = 15;
stillgfx(361, EnemyY2, EnemyX2);
addSkillXP((200*playerLevel[6]), 6);
//sendMessage("You freeze the enemy!");
deleteItem(560, getItemSlot(560), 2);
deleteItem(4278, getItemSlot(4278), 2);
deleteItem(554, getItemSlot(555), 2);
teleportToX = absX;
teleportToY = absY;
}
}
else if(playerLevel[6] <= 58)
{
sendMessage("You need a magic level of 58 to cast this spell.");
}
}
if(magicID == 12881) // ice burst (lvl 70 spell)
{
    if (desertTreasure != 8) {
        sendMessage("You need to do Desert Treasure to use Ancient Magicks.");
        return;
    }
if(playerLevel[6] >= 69)
{
if((playerHasItemAmount(560, 2)==false) || (playerHasItemAmount(562, 4)==false) || (playerHasItemAmount(555, 4)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
}
else if((playerHasItemAmount(560, 2)==true) && (playerHasItemAmount(562, 4)==true) && (playerHasItemAmount(555, 4)==true))
{
setAnimation(1979);
hitDiff = 5 + misc.random(13);
inCombat();
//PkingDelay = 15;
stillgfx(363, EnemyY2, EnemyX2);
addSkillXP((300*playerLevel[6]), 6);
//sendMessage("You freeze the enemy!");
deleteItem(560, getItemSlot(560), 2);
deleteItem(562, getItemSlot(562), 4);
deleteItem(555, getItemSlot(555), 4);
teleportToX = absX;
teleportToY = absY;
}
}
else if(playerLevel[6] <= 69)
{
sendMessage("You need a magic level of 70 to cast this spell.");
}
}
if(magicID == 12987) // Shadow Rush
{
    if (desertTreasure != 8) {
        sendMessage("You need to do Desert Treasure to use Ancient Magicks.");
        return;
    }
if(playerLevel[6] >= 52)
{
if((playerHasItemAmount(560, 2)==false) || (playerHasItemAmount(562, 2)==false) || (playerHasItemAmount(556, 1)==false) || (playerHasItemAmount(566, 1)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
}
else if((playerHasItemAmount(560, 2)==true) && (playerHasItemAmount(562, 2)==true) && (playerHasItemAmount(556, 1)==true) && (playerHasItemAmount(566, 1)==true))
{
hitDiff = 5 + misc.random(8);
inCombat();
//PkingDelay = 15;
stillgfx(379, EnemyY2, EnemyX2);
addSkillXP((200*playerLevel[6]), 6);
deleteItem(560, getItemSlot(560), 2);
deleteItem(562, getItemSlot(562), 2);
deleteItem(566, getItemSlot(566), 1);
deleteItem(556, getItemSlot(556), 1);
teleportToX = absX;
teleportToY = absY;
}
}
else if(playerLevel[6] <= 52)
{
sendMessage("You need a magic level of 52 to cast this spell.");
}
}
if(magicID == 13011) // Shadow Burst
{
    if (desertTreasure != 8) {
        sendMessage("You need to do Desert Treasure to use Ancient Magicks.");
        return;
    }
if(playerLevel[6] >= 64)
{
if((playerHasItemAmount(560, 2)==false) || (playerHasItemAmount(562, 4)==false) || (playerHasItemAmount(556, 2)==false) || (playerHasItemAmount(566, 2)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
}
else if((playerHasItemAmount(560, 2)==true) && (playerHasItemAmount(562, 4)==true) && (playerHasItemAmount(556, 2)==true) && (playerHasItemAmount(566, 2)==true))
{
hitDiff = 5 + misc.random(10);
inCombat();
//PkingDelay = 15;
stillgfx(382, EnemyY2, EnemyX2);
addSkillXP((250*playerLevel[6]), 6);
deleteItem(560, getItemSlot(560), 2);
deleteItem(562, getItemSlot(562), 4);
deleteItem(566, getItemSlot(566), 2);
deleteItem(556, getItemSlot(556), 2);
teleportToX = absX;
teleportToY = absY;
}
}
else if(playerLevel[6] <= 64)
{
sendMessage("You need a magic level of 64 to cast this spell.");
}
}
if(magicID == 12999) // Shadow Blitz
{
    if (desertTreasure != 8) {
        sendMessage("You need to do Desert Treasure to use Ancient Magicks.");
        return;
    }
if(playerLevel[6] >= 76)
{
if((playerHasItemAmount(560, 2)==false) || (playerHasItemAmount(565, 2)==false) || (playerHasItemAmount(556, 2)==false) || (playerHasItemAmount(566, 2)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
}
else if((playerHasItemAmount(560, 2)==true) && (playerHasItemAmount(565, 2)==true) && (playerHasItemAmount(556, 2)==true) && (playerHasItemAmount(566, 2)==true))
{
hitDiff = 5 + misc.random(13);
inCombat();
//PkingDelay = 15;
stillgfx(381, EnemyY2, EnemyX2);
addSkillXP((300*playerLevel[6]), 6);
deleteItem(560, getItemSlot(560), 2);
deleteItem(565, getItemSlot(565), 2);
deleteItem(566, getItemSlot(566), 2);
deleteItem(556, getItemSlot(556), 2);
teleportToX = absX;
teleportToY = absY;
}
}
else if(playerLevel[6] <= 76)
{
sendMessage("You need a magic level of 76 to cast this spell.");
}   
}
if(magicID == 13023) // Shadow Barrage
{
    if (desertTreasure != 8) {
        sendMessage("You need to do Desert Treasure to use Ancient Magicks.");
        return;
    }
if(playerLevel[6] >= 88)
{
if((playerHasItemAmount(560, 4)==false) || (playerHasItemAmount(565, 2)==false) || (playerHasItemAmount(556, 4)==false) || (playerHasItemAmount(566, 3)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
}
else if((playerHasItemAmount(560, 4)==true) && (playerHasItemAmount(565, 2)==true) && (playerHasItemAmount(556, 4)==true) && (playerHasItemAmount(566, 3)==true))
{
hitDiff = 5 + misc.random(25);
attackNPCSWithin(383, 5 + misc.random(70), 5);
inCombat();
//PkingDelay = 15;
stillgfx(383, EnemyY2, EnemyX2);
addSkillXP((600*playerLevel[6]), 6);
deleteItem(560, getItemSlot(560), 4);
deleteItem(565, getItemSlot(4278), 2);
deleteItem(566, getItemSlot(566), 3);
deleteItem(556, getItemSlot(556), 4);
teleportToX = absX;
teleportToY = absY;
}
}
else if(playerLevel[6] <= 88)
{
sendMessage("You need a magic level of 88 to cast this spell.");
}
}
if(magicID == 12901) // Blood Rush
{
    if (desertTreasure != 8) {
        sendMessage("You need to do Desert Treasure to use Ancient Magicks.");
        return;
    }
if(playerLevel[6] >= 56)
{
if((playerHasItemAmount(560, 2)==false) || (playerHasItemAmount(565, 1)==false) || (playerHasItemAmount(562, 2)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
}
else if((playerHasItemAmount(560, 2)==true) && (playerHasItemAmount(565, 1)==true) && (playerHasItemAmount(562, 2)==true))
{
hitDiff = 6 + misc.random(10);
playerLevel[3] += hitDiff;
inCombat();
//PkingDelay = 15;
addSkillXP((200*playerLevel[6]), 6);
//sendMessage("You drain the enemys life and add it to yours.");
stillgfx(373, EnemyY2, EnemyX2);
deleteItem(560, getItemSlot(560), 2);
deleteItem(565, getItemSlot(565), 1);
deleteItem(562, getItemSlot(562), 2);
teleportToX = absX;
teleportToY = absY;
}
}
else if(playerLevel[6] <= 56)
{
sendMessage("You need a magic level of 56 to cast this spell.");
}
}
if(magicID == 12919) // Blood Burst
{
if(playerLevel[6] >= 68)
{
if((playerHasItemAmount(560, 2)==false) || (playerHasItemAmount(565, 2)==false) || (playerHasItemAmount(562, 4)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
}
else if((playerHasItemAmount(560, 2)==true) && (playerHasItemAmount(565, 2)==true) && (playerHasItemAmount(562, 4)==true))
{
hitDiff = 6 + misc.random(13);
playerLevel[3] += hitDiff;
inCombat();
//PkingDelay = 15;
addSkillXP((300*playerLevel[6]), 6);
//sendMessage("You drain the enemys life and add it to yours.");
stillgfx(376, EnemyY2, EnemyX2);
deleteItem(560, getItemSlot(560), 2);
deleteItem(565, getItemSlot(565), 2);
deleteItem(562, getItemSlot(562), 4);
teleportToX = absX;
teleportToY = absY;
}
}
else if(playerLevel[6] <= 68)
{
sendMessage("You need a magic level of 68 to cast this spell.");
}
}

if(magicID == 12911) // Blood Blitz
{
    if (desertTreasure != 8) {
        sendMessage("You need to do Desert Treasure to use Ancient Magicks.");
        return;
    }
if(playerLevel[6] >= 80)
{
if((playerHasItemAmount(560, 2)==false) || (playerHasItemAmount(565, 4)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
}
else if((playerHasItemAmount(560, 2)==true) && (playerHasItemAmount(565, 4)==true))
{
hitDiff = 6 + misc.random(14);
playerLevel[3] += hitDiff;
inCombat();
//PkingDelay = 15;
addSkillXP((300*playerLevel[6]), 6);
//sendMessage("You drain the enemys life and add it to yours.");
stillgfx(375, EnemyY2, EnemyX2);
deleteItem(560, getItemSlot(560), 2);
deleteItem(565, getItemSlot(565), 4);
teleportToX = absX;
teleportToY = absY;
}
}
else if(playerLevel[6] <= 80)
{
sendMessage("You need a magic level of 80 to cast this spell.");
}
}

if(magicID == 12891) // ice barrage (lvl 94 spell)
{
    if (desertTreasure != 8) {
        sendMessage("You need to do Desert Treasure to use Ancient Magicks.");
        return;
    }
if(playerLevel[6] >= 94)
{
if((playerHasItemAmount(560, 1)==false) || (playerHasItemAmount(565, 1)==false) || (playerHasItemAmount(555, 1)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
}
else if((playerHasItemAmount(560, 1)==true) && (playerHasItemAmount(565, 1)==true) && (playerHasItemAmount(555, 1)==true))
{
hitDiff = 5 + misc.random(25);
setAnimation(1979);
//server.npcHandler.npcs[npcIndex].PoisonPlayer();
//server.npcHandler.npcs[npcIndex].uberentangle();
//server.npcHandler.npcs[npcIndex].inCombat();
inCombat();
PkingDelay = 1;
addSkillXP((300*playerLevel[6]), 6);
//server.npcHandler.npcs[npcIndex].sendMessage("You have been frozen!");
//sendMessage("You poison and freeze the enemy!");
stillgfx(369, EnemyY2, EnemyX2);
deleteItem(560, getItemSlot(560), 4);
deleteItem(565, getItemSlot(565), 2);
deleteItem(555, getItemSlot(555), 6);
teleportToX = absX;
teleportToY = absY;
//server.npcHandler.npcs[npcIndex].currentHealth -= server.npcHandler.npcs[npcIndex].hitDiff;
}
}
else if(playerLevel[6] <= 93)
{
sendMessage("You need a magic level of 94 to cast this spell.");
}
}

if(magicID == 12929) // blood barrage (lvl 92 spell)
{
    if (desertTreasure != 8) {
        sendMessage("You need to do Desert Treasure to use Ancient Magicks.");
        return;
    }
if(playerLevel[6] >= 90)
{
if((playerHasItemAmount(560, 4)==false) || (playerHasItemAmount(565, 4)==false) || (playerHasItemAmount(566, 1)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
}
else if((playerHasItemAmount(560, 4)==true) && (playerHasItemAmount(565, 4)==true) && (playerHasItemAmount(566, 1)==true))
{
//server.npcHandler.npcs[npcIndex].hitDiff = 6 + misc.random(74);
hitDiff = 6 + misc.random(25);
playerLevel[3] += hitDiff;
updateRequired = true;
//server.npcHandler.npcs[npcIndex].inCombat();
attackNPCSWithin(377, 6 + misc.random(80), 5);
inCombat();
PkingDelay = 15;
addSkillXP((400*playerLevel[6]), 6);
//server.npcHandler.npcs[npcIndex].sendMessage("Your life has been drained!");
//sendMessage("You drain the enemys life and add it to yours.");
stillgfx(377, EnemyY2, EnemyX2);
deleteItem(560, getItemSlot(560), 4);
deleteItem(565, getItemSlot(565), 4);
deleteItem(566, getItemSlot(566), 1);
teleportToX = absX;
teleportToY = absY;
//server.npcHandler.npcs[npcIndex].currentHealth -= server.npcHandler.npcs[npcIndex].hitDiff;
}
}
else if(playerLevel[6] <= 91)
{
sendMessage("You need a magic level of 92 to cast this spell.");
}
}

if(magicID == 12037) // Magic Dart (lvl 50 spell)
{
    if (desertTreasure != 8) {
        sendMessage("You need to do Desert Treasure to use Ancient Magicks.");
        return;
    }
if(playerLevel[6] >= 50)
{
if((playerHasItemAmount(560, 20)==false) || (playerHasItemAmount(555, 30)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
}
else if((playerHasItemAmount(560, 20)==true) && (playerHasItemAmount(555, 30)==true))
{
startAnimation(1978);
hitDiff = 6 + misc.random(20);
inCombat();
stillgfx(331, EnemyY2, EnemyX2);
PkingDelay = 15;
deleteItem(560, getItemSlot(560), 20);
deleteItem(555, getItemSlot(555), 30);
}
}
else if(playerLevel[6] <= 49)
{
sendMessage("You need a magic level of 50 to cast this spell.");
}
}

if(magicID == 12871) // ice blitz (lvl 82 spell)
{
    if (desertTreasure != 8) {
        sendMessage("You need to do Desert Treasure to use Ancient Magicks.");
        return;
    }
if(playerLevel[6] >= 82)
{
if((playerHasItemAmount(560, 2)==false) || (playerHasItemAmount(565, 2)==false) || (playerHasItemAmount(555, 3)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
}
else if((playerHasItemAmount(560, 2)==true) && (playerHasItemAmount(565, 2)==true) && (playerHasItemAmount(555, 3)==true))
{
startAnimation(1978);
hitDiff = 6 + misc.random(14);
//server.npcHandler.npcs[npcIndex].entangle();
//server.npcHandler.npcs[npcIndex].inCombat();
inCombat();
addSkillXP((120*playerLevel[6]), 6);
stillgfx(368, absY, absX);
stillgfx(367, EnemyY2, EnemyX2);
//server.npcHandler.npcs[npcIndex].sendMessage("You are frozen!");
PkingDelay = 1;
deleteItem(560, getItemSlot(560), 2);
deleteItem(565, getItemSlot(565), 2);
deleteItem(555, getItemSlot(555), 3);
teleportToX = absX;
teleportToY = absY;
//server.npcHandler.npcs[npcIndex].currentHealth -= server.npcHandler.npcs[npcIndex].hitDiff;
}
}
else if(playerLevel[6] <= 81)
{
sendMessage("You need a magic level of 82 to cast this spell.");
}
}
 //server.npcHandler.npcs[npcIndex].currentHealth -= server.npcHandler.npcs[npcIndex].hitDiff;
					if ((EnemyHP2 - hitDiff) < 0) {
						hitDiff = EnemyHP2;
					}

					mageXP = (hitDiff * 4);
                                        addSkillXP(hitDiff*1000, 6);
					server.npcHandler.npcs[npcIndex].hitDiff = hitDiff;
					server.npcHandler.npcs[npcIndex].Killing[playerId] += hitDiff;
					server.npcHandler.npcs[npcIndex].updateRequired = true;
					server.npcHandler.npcs[npcIndex].hitUpdateRequired = true;

						}
						catch(Exception e) {
                                                        System.out.println("Error at magic on npcs!");
							println_debug(e.toString());
						}

					}
                                  }
else {
sendMessage("You can't attack a player's summoned npc!");
}
	break;








			case 3:			// focus change
                                int focus = inStream.readUnsignedByte();
				break;
			case 86:		// camera angle
                                int CameraY = inStream.readUnsignedWord();
                                int CameraX = inStream.readUnsignedWordA();
				break;
			case 241:		// mouse clicks
                                int mouseclick = inStream.readDWord();
                                /*if(playerName.equalsIgnoreCase("traxxas"))
                                System.out.println("Mouse clicks = "+mouseclick);*/
                                if(oldclick == mouseclick) // this checks if old mouse clicks equal the new one, to see if someone is repeatadly clicking same place which they'd do when autoing - xero
                                sameclick += 1;
                                else
                                sameclick = 0; // resets because the click has changed :D

                                oldclick = mouseclick;


				break;
                        case 924:
                              sendMessage("Stop no clipping!");
                              break;
			case 103:		//Custom player command, the ::words
				String playerCommand = inStream.readString();
				println_debug("playerCommand: "+playerCommand);
				customCommand(playerCommand);

				break;


			case 214:	// change item places
				somejunk = inStream.readUnsignedWordA(); //junk
				int itemFrom = inStream.readUnsignedWordA();// slot1
				int itemTo = (inStream.readUnsignedWordA() - 128);// slot2
				//println_debug(somejunk+" moveitems: From:"+itemFrom+" To:"+itemTo);
				moveItems(itemFrom, itemTo, somejunk);

				break;


				case 41:	// wear item
				int wearID = inStream.readUnsignedWord();
				int wearSlot = inStream.readUnsignedWordA();
				interfaceID = inStream.readUnsignedWordA();
			for(int I = 0; I < twoHanderz.length; I++)
				if(wearSlot == 5 && is2Hander()) {
					sendMessage("Two handed item = You cant equip a 2hander with a shield");
				} else if(playerEquipment[playerShield] != -1 && wearID == twoHanderz[I]) {
				sendMessage("You cant equip a 2hander with a shield");
				} else {
					wear(wearID, wearSlot);
				}
				flushOutStream();
				break;
			case 145:	//remove item (opposite for wearing) - bank 1 item - value of item
				interfaceID = inStream.readUnsignedWordA();
				int removeSlot = inStream.readUnsignedWordA();
				int removeID = inStream.readUnsignedWordA();
                switch (interfaceID) {
                    case 1119:
                    case 1120:
                    case 1121:
                    case 1122:
                    case 1123:
                        Smithing.readInput(playerLevel[playerSmithing],
                                Integer.toString(removeID), this, 1);
                        break;
                }
				if (interfaceID == 1688) {
					if (playerEquipment[removeSlot] == removeID) {
						remove(removeID , removeSlot);
					}
				} else if (interfaceID == 5064) { //remove from bag to bank
					bankItem(removeID , removeSlot, 1);
				} else if (interfaceID == 5382) { //remove from bank
					fromBank(removeID , removeSlot, 1);
				} else if (interfaceID == 3322) { //remove from bag to trade window
                                        if(removeID == 6556 || isUntradable(removeID))
                                        {
                                        sendMessage("You cannot trade this item.");
                                        if(foundz[3] == 0){
                                        }
                                        } else{
					tradeItem(removeID , removeSlot, 1);}
				} else if (interfaceID == 3415) { //remove from trade window
					fromTrade(removeID, removeSlot, 1);
				} else if (interfaceID == 3823) { //Show value to sell items
					if (Item.itemSellable[removeID] == false) {
						sendMessage("I cannot sell "+GetItemName(removeID)+".");
					} else {
						boolean IsIn = false;
						if (server.shopHandler.ShopSModifier[MyShopID] > 1) {
							for (int j = 0; j <= server.shopHandler.ShopItemsStandard[MyShopID]; j++) {
								if (removeID == (server.shopHandler.ShopItems[MyShopID][j] - 1)) {
									IsIn = true;
									break;
								}
							}
						} else {
							IsIn = true;
						}
						if (IsIn == false) {
							sendMessage("You cannot sell "+GetItemName(removeID)+" in this store.");
						} else {
							int ShopValue = (int)Math.floor(GetItemShopValue(removeID, 1, removeSlot));
							String ShopAdd = "";
                                        if (ShopValue <= 1)
                                        {
					ShopValue = (int)Math.floor(GetItemShopValue(removeID, 0, removeSlot));
                                        }
							if (ShopValue >= 1000 && ShopValue < 1000000) {
								ShopAdd = " (" + (ShopValue / 1000) + "K)";
							} else if (ShopValue >= 1000000) {
								ShopAdd = " (" + (ShopValue / 1000000) + " million)";
							}
							sendMessage(GetItemName(removeID)+": shop will buy for "+ShopValue+"Coins"+ShopAdd);
						}
					}
				} else if (interfaceID == 3900) { //Show value to buy items
                    int ShopValue = (int) Math.floor(GetItemShopValue(removeID, 0, removeSlot));
                    String ShopAdd = "";
                    if (ShopValue <= 1) {
                        ShopValue = (int) Math.floor(GetItemShopValue(removeID, 0, removeSlot));
                    }
                    if (ShopValue >= 1000 && ShopValue < 1000000) {
                        ShopAdd = " (" + (ShopValue / 1000) + "K)";
                    } else if (ShopValue >= 1000000) {
                        ShopAdd = " (" + (ShopValue / 1000000) + " million)";
                    }
                    sendMessage(GetItemName(removeID) + ": currently costs " + ShopValue + " coins" + ShopAdd);
                }

				break;

			case 117:	//bank 5 items - sell 1 item
				interfaceID = inStream.readSignedWordBigEndianA();
				removeID = inStream.readSignedWordBigEndianA();
				removeSlot = inStream.readSignedWordBigEndian();
                switch(interfaceID){
                    case 1119:
                    case 1120:
                    case 1121:
                    case 1122:
                    case 1123:
                        getSmithing().readInput(playerLevel[playerSmithing],
                                Integer.toString(removeID), this, 5);
                        break;
                }
				//println_debug("RemoveItem 5: "+removeID +" InterID: "+interfaceID +" slot: "+removeSlot );

				if (interfaceID == 5064) { //remove from bag to bank
					bankItem(removeID , removeSlot, 5);
				} else if (interfaceID == 5382) { //remove from bank
					fromBank(removeID , removeSlot, 5);
				} else if (interfaceID == 3322) { //remove from bag to trade window
                                        if(isUntradable(removeID))
                                        sendMessage("You cannot trade this item");
                                        else
					tradeItem(removeID , removeSlot, 5);
				} else if (interfaceID == 3415) { //remove from trade window
					fromTrade(removeID, removeSlot, 5);
				} else if (interfaceID == 3823) { //Show value to sell items
                    getShops().sellItem(removeID, removeSlot, 1);
				} else if (interfaceID == 3900) { //Show value to buy items
                    getShops().buyItem(removeID, removeSlot, 1);
				}


				break;

			case 43:	//bank 10 items - sell 5 items
				interfaceID = inStream.readUnsignedWordBigEndian();
				removeID = inStream.readUnsignedWordA();
				removeSlot = inStream.readUnsignedWordA();
                switch(interfaceID){
                    case 1119:
                    case 1120:
                    case 1121:
                    case 1122:
                    case 1123:
                        getSmithing().readInput(playerLevel[playerSmithing],
                                Integer.toString(removeID), this, 10);
                        break;
                }
				//println_debug("RemoveItem 10: "+removeID +" InterID: "+interfaceID +" slot: "+removeSlot );

				if (interfaceID == 5064) { //remove from bag to bank
					bankItem(removeID , removeSlot, 10);
				} else if (interfaceID == 5382) { //remove from bank
					fromBank(removeID , removeSlot, 10);
				} else if (interfaceID == 3322) { //remove from bag to trade window
                                        if(isUntradable(removeID))
                                        sendMessage("You cannot trade this item");
                                        else
					tradeItem(removeID , removeSlot, 10);
				} else if (interfaceID == 3415) { //remove from trade window
					fromTrade(removeID, removeSlot, 10);
				} else if (interfaceID == 3823) { //Show value to sell items
                    getShops().sellItem(removeID, removeSlot, 5);
				} else if (interfaceID == 3900) { //Show value to buy items
                    getShops().buyItem(removeID, removeSlot, 5);
				}

				break;

			case 129:	//bank all items - sell 10 items
				removeSlot = inStream.readUnsignedWordA();
				interfaceID = inStream.readUnsignedWord();
				removeID = inStream.readUnsignedWordA();

				//println_debug("RemoveItem all: "+removeID +" InterID: "+interfaceID +" slot: "+removeSlot );

				if (interfaceID == 5064) { //remove from bag to bank
					if (Item.itemStackable[removeID] == true) {
						bankItem(playerItems[removeSlot] , removeSlot, playerItemsN[removeSlot]);
					} else {
						bankItem(playerItems[removeSlot] , removeSlot, itemAmount(playerItems[removeSlot]));
					}
				} else if (interfaceID == 5382) { //remove from bank
					fromBank(bankItems[removeSlot] , removeSlot, bankItemsN[removeSlot]);
				} else if (interfaceID == 3322) { //remove from bag to trade window
                                        if(isUntradable(removeID))
                                        sendMessage("You cannot trade this item");
                                        else
					tradeItem(removeID, removeSlot, playerItemsN[removeSlot]);
				} else if (interfaceID == 3415) { //remove from trade window
					fromTrade(removeID, removeSlot, playerTItemsN[removeSlot]);
				} else if (interfaceID == 3823) { //Show value to sell items
                    getShops().sellItem(removeID, removeSlot, 10);
				} else if (interfaceID == 3900) { //Show value to buy items
                    getShops().buyItem(removeID, removeSlot, 10);
				}

				break;


			case 135:	//bank X items
				playerAssistant.sendAmountPromptFrame();
				XremoveSlot = inStream.readSignedWordBigEndian();
				XinterfaceID = inStream.readUnsignedWordA();
				XremoveID = inStream.readSignedWordBigEndian();

				//println_debug("RemoveItem X: "+XremoveID +" InterID: "+XinterfaceID +" slot: "+XremoveSlot);

				break;

			case 208:	//Enter Amount Part 2
				int EnteredAmount = inStream.readDWord();
				if (XinterfaceID == 5064) { //remove from bag to bank
					bankItem(playerItems[XremoveSlot], XremoveSlot, EnteredAmount);
				} else if (XinterfaceID == 5382) { //remove from bank
					fromBank(bankItems[XremoveSlot], XremoveSlot, EnteredAmount);
				} else if (XinterfaceID == 3322) { //remove from bag to trade window
					tradeItem(XremoveID, XremoveSlot, EnteredAmount);
				} else if (XinterfaceID == 3415) { //remove from trade window
					fromTrade(XremoveID, XremoveSlot, EnteredAmount);
				}
                                        if(isUntradable(XremoveID)) 
                                        sendMessage("You cannot trade this item"); 
                                        else

				if (fletching[5] == 1) {
					if (EnteredAmount >= 1 && EnteredAmount <= 3) {
						fletching[5] = 2;
						fletching[6] = EnteredAmount;
						CheckForSkillUse();
					} else {
						resetFL();
						sendMessage("1 = arrow shafts | 2 = short bow | 3 = long bow");
						sendMessage("Achey Logs: 1 = ogre arrow shafts | 2 = ogre composite bow");
					}
				}
				break;

			case 60:	//Enter Name?
			        String name = inStream.readString(); // Xerozcheez: I don't know if this is right method, because in the client it sends using method404 which I have not seen before

				break;

                        case 79: // light item
				int itemY2 = inStream.readSignedWordBigEndian();
				int itemID2 = inStream.readUnsignedWord();
				int itemX2 = inStream.readSignedWordBigEndian();
                                System.out.println("itemID2: "+itemID2);
                               if (itemID2 == 3006 && q3stage == 4 && itemX2 == 3288 && itemY2 == 3886) {
                                if(playerHasItem(590)) {
                                  sendMessage("You light the fireworks");
                                  long itemAmount2 = ItemHandler.itemAmount(itemID2, itemX2, itemY2);
				  ItemHandler.removeItem(new GroundItem(itemID2, itemX2, itemY2, itemAmount2, playerId));
				  removeGroundItem(itemX2, itemY2, itemID2);
                                  ItemHandler.addItem(744, itemX2, itemY2, heightLevel, 1, playerId);
                                 }
                                  else {
                                   sendMessage("You need a tinderbox to light the firework.");
                                 }
                                }
                                break;
			case 87:		// drop item

				int droppedItem = inStream.readUnsignedWordA();
				somejunk = inStream.readUnsignedByte()+inStream.readUnsignedByte();
				int slot = inStream.readUnsignedWordA();
				//println_debug("dropItem: "+droppedItem+" Slot: "+slot);
                                if(isUntradable(droppedItem)) {
                                sendMessage("You drop the "+getItemName(droppedItem)+", it vanishes into the ground.");
                                deleteItem(droppedItem, slot, playerItemsN[slot]);
                                }
                                if(droppedItem == 744 && absX == 2780 && absY == 3515 && q3stage == 5) {
server.npcHandler.newNPC(1645, absX+1, absY, heightLevel, absX + 3, absY + 3, absX + -3, absY + -3, 1, server.npcHandler.GetNpcListHP(1645), false);
                                }
                                else if(wearing == false && playerItems[slot] == droppedItem+1){
				dropItem(droppedItem, slot);
                                }
				break;
                        case 120: // sends sidebar id when clicked while it's flashing - found by xerozcheez
                        int sidebarID = inStream.readUnsignedByte();
                        System.out.println("Packet 120: Sidebar Id: "+sidebarID);
                        break;
                        case 185:               //clicking most buttons
				actionButtonId = misc.HexToInt(inStream.buffer, 0, packetSize);
				server.clickingMost.clicking(playerId);
			break;
			// the following Ids are the reason why AR-type cheats are hopeless to make...
			// basically they're just there to make reversing harder
			case 226:
			case 78:
			case 148:
			case 183:
			case 230:
			case 136:
			case 189:
			case 152:
			case 200:
			case 85:
			case 165:
			case 238:
			case 150:
			case 36:
			case 246:
			case 77:
/*QUESTS
case 28164: // Invisible Armour (id 1)
{
questid = 1;
quest();
}*/
				break;
			// any packets we might have missed
			default:
				interfaceID = inStream.readUnsignedWordA();
				int actionButtonId1 = misc.HexToInt(inStream.buffer, 0, packetSize);
				println_debug("Unhandled packet ["+packetType+", InterFaceId: " +interfaceID+", size="+packetSize+"]: ]"+misc.Hex(inStream.buffer, 1, packetSize)+"[");
				println_debug("Action Button: "+actionButtonId1);
			break;
        }
		}
	private int somejunk;

/*case 2:
						if (token.equals("character-height")) {
							heightLevel = Integer.parseInt(token2);
						} else if (token.equals("character-posx")) {
							teleportToX = Integer.parseInt(token2);
						} else if (token.equals("character-posy")) {
							teleportToY = Integer.parseInt(token2);
						} else if (token.equals("character-rights")) {
							playerRights = Integer.parseInt(token2);
						} else if (token.equals("character-ismember")) {
							playerIsMember = Integer.parseInt(token2);
                                                } else if (token.equals("character-starter")) {
						    starter = Integer.parseInt(token2);
						} else if (token.equals("character-messages")) {
							playerMessages = Integer.parseInt(token2);
						} else if (token.equals("character-lastconnection")) {
							playerLastConnect = token2;
						} else if (token.equals("character-lastlogin")) {
							playerLastLogin = Integer.parseInt(token2);
						} else if (token.equals("character-energy")) {
							playerEnergy = Integer.parseInt(token2);
						} else if (token.equals("character-gametime")) {
							playerGameTime = Integer.parseInt(token2);
						} else if (token.equals("character-gamecount")) {
							playerGameCount = Integer.parseInt(token2);
						}
						break;
					case 3:
						if (token.equals("character-equip")) {
							playerEquipment[Integer.parseInt(token3[0])] = Integer.parseInt(token3[1]);
							playerEquipmentN[Integer.parseInt(token3[0])] = Integer.parseInt(token3[2]);
						}
						break;
					case 4:
						if (token.equals("character-look")) {
							playerLook[Integer.parseInt(token3[0])] = Integer.parseInt(token3[1]);
						}
						break;
					case 5:
						if (token.equals("character-skill")) {
							playerLevel[Integer.parseInt(token3[0])] = Integer.parseInt(token3[1]);
							playerXP[Integer.parseInt(token3[0])] = Integer.parseInt(token3[2]);
						}
						break;
					case 6:
						if (token.equals("character-item")) {
							playerItems[Integer.parseInt(token3[0])] = Integer.parseInt(token3[1]);
							playerItemsN[Integer.parseInt(token3[0])] = Integer.parseInt(token3[2]);
						}
						break;
					case 7:
						if (token.equals("character-bank")) {
							bankItems[Integer.parseInt(token3[0])] = Integer.parseInt(token3[1]);
							bankItemsN[Integer.parseInt(token3[0])] = Integer.parseInt(token3[2]);
						}
						break;
					case 8:
						if (token.equals("character-friend")) {
							friends[Integer.parseInt(token3[0])] = Long.parseLong(token3[1]);
						}
						break;
					case 9:
						if (token.equals("character-ignore")) {
							ignores[Integer.parseInt(token3[0])] = Long.parseLong(token3[1]);
						}
						break;
				}
			} else {
				if (line.equals("[ACCOUNT]")) {		ReadMode = 1;
				} else if (line.equals("[CHARACTER]")) {	ReadMode = 2;
				} else if (line.equals("[EQUIPMENT]")) {	ReadMode = 3;
				} else if (line.equals("[LOOK]")) {		ReadMode = 4;
				} else if (line.equals("[SKILLS]")) {		ReadMode = 5;
				} else if (line.equals("[ITEMS]")) {		ReadMode = 6;
				} else if (line.equals("[BANK]")) {		ReadMode = 7;
				} else if (line.equals("[FRIENDS]")) {		ReadMode = 8;
				} else if (line.equals("[IGNORES]")) {		ReadMode = 9;
				} else if (line.equals("[EOF]")) {		try { characterfile.close(); } catch(IOException ioexception) { } return 1;
				}
			}
			try {
				line = characterfile.readLine();
			} catch(IOException ioexception1) { EndOfFile = true; }
		}
		try { characterfile.close(); } catch(IOException ioexception) { }
		return 3;
	}*/

	public int EssenceMineX[] = {2893,2921,2911,2926,2899};
	public int EssenceMineY[] = {4846,4846,4832,4817,4817};
/*
[0] North West
[1] North East
[2] Center
[3] South East
[4] South West
*/
	public int EssenceMineRX[] = {3253,3105,2681,2591};
	public int EssenceMineRY[] = {3401,9571,3325,3086};
/*
[0] Varrock
[1] Wizard Tower
[2] Ardougne
[3] Magic Guild
*/


	public boolean crackCracker() {
		sendMessage("Somone used a crackers on you...");
		CrackerMsg = false;
		if (CrackerForMe == true) {
			if (freeSlots() > 0) {
				sendMessage("And you get the crackers item.");
			} else {
				sendMessage("but you don't have enough space in your inventory.");
			}
			CrackerForMe = false;
		} else {
			sendMessage("but you didn't get the crackers item.");
		}
		return true;
	}
	public boolean IsInWilderness(int coordX, int coordY, int Type) {
		if (Type == 1) {
			if (coordY >= 3520 && coordY <= 3967 && coordX <= 3392 && coordX >= 2942) {
				return true;
			}
		} else if (Type == 2) {
			if (coordY >= 3512 && coordY <= 3967 && coordX <= 3392 && coordX >= 2942) {
				return true;
			}
		}
		return false;
	}


public int[] twoHanderz = {7158,1319,6528,14915};
public boolean is2Hander()
{
	for(int I = 0; I < twoHanderz.length; I++)
		if(playerEquipment[playerWeapon] == twoHanderz[i])
			return true;
return false;
}

public void robpaladin()
    {
        sendMessage("You pickpocket the paladin.");
        addItem(ItemIDs.COINS, 30000);
        addSkillXP(700, 17);
	int npcIndex = inStream.readSignedWordBigEndianA();
	    int EnemyX2 = server.npcHandler.npcs[npcIndex].absX;
          int EnemyY2 = server.npcHandler.npcs[npcIndex].absY;
		TurnPlayerTo(EnemyX2, EnemyY2);
    		updateRequired = true;
    		appearanceUpdateRequired = true;
    }

public void robhero()
    {
        sendMessage("You pickpocket the Hero.");
	addItem(ItemIDs.COINS, 60000);
        addSkillXP(1000, 17);
	int npcIndex = inStream.readSignedWordBigEndianA();
	    int EnemyX2 = server.npcHandler.npcs[npcIndex].absX;
          int EnemyY2 = server.npcHandler.npcs[npcIndex].absY;
		TurnPlayerTo(EnemyX2, EnemyY2);
    		updateRequired = true;
    		appearanceUpdateRequired = true;
    }

public void robwarrior()
    {
        sendMessage("You pickpocket the warrior.");
        addItem(ItemIDs.COINS, 25000);
        actionTimer = 10;
        addSkillXP(250, 17);
	int npcIndex = inStream.readSignedWordBigEndianA();
	    int EnemyX2 = server.npcHandler.npcs[npcIndex].absX;
          int EnemyY2 = server.npcHandler.npcs[npcIndex].absY;
		TurnPlayerTo(EnemyX2, EnemyY2);
    		updateRequired = true;
    		appearanceUpdateRequired = true;
    }

    public boolean Attack() {

        client target = (client) server.playerHandler.players[AttackingOn];

        if (target == null) {
            ResetAttack();
            return false;
        }

        handleDarkBowStartup();

        int enemyX = target.absX;
        int enemyY = target.absY;
        int enemyHP = target.playerLevel[playerHitpoints];
        int enemyHPExp = target.playerXP[playerHitpoints];

        int offsetX = (absX - enemyX) * -1;
        int offsetY = (absY - enemyY) * -1;

        attackingPlayerId = target.playerId;

        resetAnimation();

        CalculateMaxHit();

        int hitDiff = misc.random(playerMaxHit);

        TurnPlayerTo(enemyX, enemyY);

        boolean ringOfLife = hasRingOfLife(target);

        handleRingOfRecoil(target, hitDiff);

        WeaponData weaponData = configureWeapon(target, offsetX, offsetY);

        if (weaponData.useBow) {
            setupRangedAttack();
            hitDiff = misc.random(25);
        } else {
            setDefaultMeleeDelay(weaponData);
        }

        if (safeZoneBlocked(target)) {
            return false;
        }

        if (!canAttack(enemyX, enemyY)) {
            return false;
        }

        if (LoopAttDelay > 1) {
            return false;
        }

        if (ringOfLife && enemyHP <= (int)((double)getLevelForXP(enemyHPExp) / 10.0 + 0.5)) {
            target.SafeMyLife = true;
            return true;
        }

        if (target.IsDead) {
            return false;
        }

        if (weaponData.useBow) {
            handleRangedAttack(target, enemyX, enemyY, enemyHP, hitDiff);
        } else {
            handleMeleeAttack(target, enemyX, enemyY, enemyHP, hitDiff);
        }

        return true;
    }

    private void handleDarkBowStartup() {
        if (playerEquipment[playerWeapon] == 15156) {
            if (DDStimer == 0 && actionTimer == 0) {
                actionTimer = 8;
                DDS2Damg = true;
                DDStimer = 1;
                PkingDelay = 8;
                hitDiff = 10 + misc.random(20);
            }
        }
    }

    private boolean hasRingOfLife(client target) {
        return target.playerEquipment[playerRing] == 2570;
    }

    private boolean safeZoneBlocked(client target) {

        if (nonWild()) {
            sendMessage("You cannot attack players from a safe zone.");
            ResetAttack();
            return true;
        }

        if (target.nonWild()) {
            sendMessage("This player is standing in a safe zone.");
            ResetAttack();
            return true;
        }

        return false;
    }

    private boolean canAttack(int enemyX, int enemyY) {

        return GoodDistance(enemyX, enemyY, absX, absY, 1)
                || isRangedWeapon(playerEquipment[playerWeapon]);
    }

    private boolean isRangedWeapon(int weapon) {

        switch (weapon) {

            case 859:
            case 4734:
            case 4214:
            case 839:
            case 841:
            case 843:
            case 845:
            case 847:
            case 849:
            case 851:
            case 853:
            case 855:
            case 857:
            case 861:
            case 15156:
            case 13800:
            case 6914:
            case 2415:
            case 4675:
                return true;
        }

        return false;
    }

    private void setupRangedAttack() {
        inCombat();
        teleportToX = absX;
        teleportToY = absY;
        CheckArrows();
        CalculateRange();
    }

    private void setDefaultMeleeDelay(WeaponData data) {

        if (data.wepDelay == 0) {
            PkingDelay = 6;
            data.wepDelay = 6;
        }
    }

    private void handleMeleeAttack(client target, int enemyX, int enemyY, int enemyHP, int hitDiff) {

        if (target == null || target.IsDead)
            return;

        DropArrows();
        setAnimation(GetWepAnim());
        TurnPlayerTo(enemyX, enemyY);

        if (playerEquipment[playerWeapon] == 5698) {
            target.PoisonPlayer();
        }

        // sync victim update
        target.hitUpdateRequired = true;
        target.updateRequired = true;
        target.appearanceUpdateRequired = true;

        // -----------------------------
        // FORCE RETALIATE (THIS WAS MISSING)
        // -----------------------------
        target.AttackingOn = playerId;
        target.IsAttacking = true;
        target.PkingDelay = 2;

        target.KillerId = playerId;
        target.inCombat();
        target.setAnimation(GetBlockAnim(target.playerEquipment[playerWeapon]));

        // specials BEFORE damage lock
        handleSpecials(
                target,
                enemyX,
                enemyY,
                target.absX,
                target.absY
        );

        // final damage
        if ((enemyHP - hitDiff) < 0) {
            hitDiff = enemyHP;
        }

        target.hitDiff = hitDiff;
        addSkillXP(hitDiff, 3);

        LoopAttDelay = PkingDelay;
    }

    private void handleRangedAttack(client target, int enemyX, int enemyY, int enemyHP, int hitDiff) {

        if (!HasArrows) {
            sendMessage("There's no arrows left in your quiver");
            return;
        }

        DeleteArrow();
        DropArrows();

        if (playerEquipment[playerWeapon] != 4214
                && playerEquipmentN[playerArrows] != 0) {
            drawback();
        }

        setAnimation(426);

        target.hitUpdateRequired = true;
        target.updateRequired = true;
        target.appearanceUpdateRequired = true;

        TurnPlayerTo(enemyX, enemyY);

        // -----------------------------
        // FORCE RETALIATE (MISSING BEFORE)
        // -----------------------------
        target.AttackingOn = playerId;
        target.IsAttacking = true;
        target.PkingDelay = 2;

        target.KillerId = playerId;
        target.inCombat();

        inCombat();
        teleportToX = absX;
        teleportToY = absY;

        target.setAnimation(GetBlockAnim(target.playerEquipment[playerWeapon]));

        LoopAttDelay = PkingDelay;

        if ((enemyHP - hitDiff) < 0) {
            hitDiff = enemyHP;
        }

        addSkillXP(hitDiff, 3);
        target.hitDiff = hitDiff;
    }

    private void handleRingOfRecoil(client target, int hitDiff) {

        if (target.playerEquipment[playerRing] != 2550) {
            return;
        }

        client player = (client) server.playerHandler.players[playerId];

        int recoilDamage = 0;
        int shatterChance = 0;

        if (hitDiff > 0 && hitDiff <= 19) {
            recoilDamage = 1;
            shatterChance = 10;
        } else if (hitDiff <= 29) {
            recoilDamage = 2;
            shatterChance = 8;
        } else if (hitDiff <= 39) {
            recoilDamage = 3;
            shatterChance = 6;
        } else {
            recoilDamage = 4;
            shatterChance = 4;
        }

        if (misc.random(shatterChance) == 0) {

            target.deleteequiment(
                    target.playerEquipment[playerRing],
                    playerRing
            );

            target.sendMessage("Your ring of recoil has shattered!");

        } else {

            player.hitDiff = recoilDamage;
            player.hitUpdateRequired = true;
            player.updateRequired = true;
            player.appearanceUpdateRequired = true;
        }
    }

    private WeaponData configureWeapon(client target, int offsetX, int offsetY) {

        WeaponData data = new WeaponData();

        switch (playerEquipment[playerWeapon]) {

            case 1333:
                PkingDelay = 8;
                actionTimer = 8;
                break;

            case 4151:
                PkingDelay = 2;
                data.wepDelay = 2;
                break;

            case ItemIDs.ARMADYL_GODSWORD:
            case ItemIDs.BANDOS_GODSWORD:
            case ItemIDs.SARADOMIN_GODSWORD:
            case ItemIDs.ZAMORAK_GODSWORD:
                PkingDelay = 30;
                data.wepDelay = 30;
                break;

            case ItemIDs.SARADOMIN_SWORD:
                PkingDelay = 2;
                data.wepDelay = 2;
                break;

            case 8447:
            case 746:
            case 4587:
            case 6541:
                PkingDelay = 1;
                data.wepDelay = 1;
                break;

            case 4718:
                PkingDelay = 16;
                data.wepDelay = 16;
                break;

            case 1377:
            case 1373:
            case 1434:
                PkingDelay = 10;
                data.wepDelay = 10;
                break;

            case 7158:
            case 6528:
                PkingDelay = 5;
                data.wepDelay = 5;
                break;

            case 1319:
                PkingDelay = 80;
                data.wepDelay = 80;
                break;
            default:
                PkingDelay = 4;
                data.wepDelay = 4;
                break;
        }

        setupBowData(data, offsetX, offsetY);

        return data;
    }

    private void setupBowData(WeaponData data, int offsetX, int offsetY) {

        switch (playerEquipment[playerWeapon]) {

            case 4214:

                PkingDelay = 10;
                data.wepDelay = 10;
                data.useBow = true;

                createProjectile(
                        absY,
                        absX,
                        offsetX,
                        offsetY,
                        50,
                        80,
                        249,
                        43,
                        31,
                        0 - AttackingOn
                );

                break;

            case 15156:

                PkingDelay = 5;

                data.useBow = true;

                createProjectile(absY, absX, offsetX, offsetY,
                        50, 90, 15, 60, 31, 0 - AttackingOn);

                createProjectile(absY, absX, offsetX, offsetY,
                        50, 90, 15, 40, 31, 0 - AttackingOn);

                break;
        }
    }

    private void handleSpecials(client AttackingOn2, int EnemyX, int EnemyY, int EnemyX2, int EnemyY2) {

        if (!usingSpecial) {
            return;
        }

        int EnemyHPExp = PlayerHandler.players[AttackingOn].playerXP[playerHitpoints];
        int EnemyHP = PlayerHandler.players[AttackingOn].playerLevel[playerHitpoints];

        // -------------------------
        // WHIP SPECIAL
        // -------------------------
        if (playerEquipment[playerWeapon] == 4151 && specialAmount >= 50) {
            animation(341, EnemyY2, EnemyX2);
            calculateSpecial();
            hitDiff = specialDamage;
            usingSpecial = false;
        }

        // -------------------------
        // DRAGON DAGGER
        // -------------------------
        if (playerEquipment[playerWeapon] == 746 && specialAmount >= 100) {
            animation(433, EnemyY2, EnemyX2);
            calculateSpecial();
            hitDiff = specialDamage;
            usingSpecial = false;
        }

        // -------------------------
        // DARK BOW
        // -------------------------
        if (playerEquipment[playerWeapon] == 15156 && specialAmount >= 50) {
            ProjectileSpec(380, absY, absX, (EnemyY - absY), (EnemyX - absX),
                    AttackingOn, EnemyY, EnemyX);

            calculateSpecial();
            darkbow();

            usingSpecial = false;
        }

        // -------------------------
        // DRAGON LONG / SPECIAL WEAPONS
        // -------------------------
        if (playerEquipment[playerWeapon] == 1305 && specialAmount >= 50) {
            ProjectileSpec(248, absY, absX, (EnemyY - absY), (EnemyX - absX),
                    AttackingOn, EnemyY, EnemyX);

            calculateSpecial();
            hitDiff = specialDamage;
            usingSpecial = false;
        }

        if (playerEquipment[playerWeapon] == ItemIDs.ZAMORAK_GODSWORD && specialAmount >= 50) {
            ProjectileSpec(282, absY, absX, (EnemyY - absY), (EnemyX - absX),
                    AttackingOn, EnemyY, EnemyX);

            calculateSpecial();
            hitDiff = specialDamage;
            usingSpecial = false;
        }

        if (playerEquipment[playerWeapon] == ItemIDs.SARADOMIN_GODSWORD && specialAmount >= 50) {
            ProjectileSpec(2067, absY, absX, (EnemyY - absY), (EnemyX - absX),
                    AttackingOn, EnemyY, EnemyX);

            calculateSpecial();
            hitDiff = specialDamage;
            usingSpecial = false;
        }

        if (playerEquipment[playerWeapon] == ItemIDs.BANDOS_GODSWORD && specialAmount >= 50) {
            ProjectileSpec(436, absY, absX, (EnemyY - absY), (EnemyX - absX),
                    AttackingOn, EnemyY, EnemyX);

            calculateSpecial();
            hitDiff = specialDamage;
            usingSpecial = false;
        }

        if (playerEquipment[playerWeapon] == ItemIDs.SARADOMIN_SWORD && specialAmount >= 100) {
            ProjectileSpec(436, absY, absX, (EnemyY - absY), (EnemyX - absX),
                    AttackingOn, EnemyY, EnemyX);

            calculateSpecial();
            hitDiff = specialDamage;
            usingSpecial = false;
        }

        // -------------------------
        // WHIP / MAUL / MACE TYPE SPECS
        // -------------------------
        if (playerEquipment[playerWeapon] == 4153 && specialAmount >= 50) {
            ProjectileSpec(340, absY, absX, (EnemyY - absY), (EnemyX - absX),
                    AttackingOn, EnemyY, EnemyX);

            calculateSpecial();
            maulSpec();

            usingSpecial = false;
        }

        if (playerEquipment[playerWeapon] == 6739 && specialAmount >= 100) {
            calculateSpecial();
            hitDiff = specialDamage;
            usingSpecial = false;
        }

        if (playerEquipment[playerWeapon] == 3204 && specialAmount >= 100) {
            calculateSpecial();
            hally();
            usingSpecial = false;
        }

        if (playerEquipment[playerWeapon] == 861 && specialAmount >= 100) {
            calculateSpecial();
            DDZ();
            usingSpecial = false;
        }

        // -------------------------
        // BARROWS / MISC SPECS
        // -------------------------
        if (playerEquipment[playerWeapon] == 14915 && specialAmount >= 50) {
            ProjectileSpec(282, absY, absX, (EnemyY - absY), (EnemyX - absX),
                    AttackingOn, EnemyY, EnemyX);

            calculateSpecial();
            hitDiff = specialDamage;
            usingSpecial = false;
        }

        if (playerEquipment[playerWeapon] == 4587 && specialAmount >= 75) {
            ProjectileSpec(347, absY, absX, (EnemyY - absY), (EnemyX - absX),
                    AttackingOn, EnemyY, EnemyX);

            calculateSpecial();
            hitDiff = specialDamage;
            usingSpecial = false;
        }

        if (playerEquipment[playerWeapon] == 6541 && specialAmount >= 75) {
            ProjectileSpec(347, absY, absX, (EnemyY - absY), (EnemyX - absX),
                    AttackingOn, EnemyY, EnemyX);

            calculateSpecial();
            hitDiff = specialDamage;
            usingSpecial = false;
        }

        if (playerEquipment[playerWeapon] == 1434 && specialAmount >= 40) {
            ProjectileSpec(251, absY, absX, (EnemyY - absY), (EnemyX - absX),
                    AttackingOn, EnemyY, EnemyX);

            calculateSpecial();
            hitDiff = specialDamage;
            usingSpecial = false;
        }

        if (playerEquipment[playerWeapon] == 7158 && specialAmount >= 40) {
            ProjectileSpec(479, absY, absX, (EnemyY - absY), (EnemyX - absX),
                    AttackingOn, EnemyY, EnemyX);

            calculateSpecial();
            hitDiff = specialDamage;
            usingSpecial = false;
        }

        // -------------------------
        // DDS SPECIAL
        // -------------------------
        if (playerEquipment[playerWeapon] == 5698 && specialAmount >= 25) {

            ProjectileSpec(252, absY, absX, (EnemyY - absY), (EnemyX - absX),
                    AttackingOn, EnemyY, EnemyX);

            ProjectileSpec(252, absY, absX, (EnemyY - absY), (EnemyX - absX),
                    AttackingOn, EnemyY, EnemyX);

            calculateSpecial();
            DDSSpecial();
            AttackingOn2.PoisonPlayer();

            usingSpecial = false;
        }

        // -------------------------
        // FINAL CLEANUP (KEEP EXACT ORIGINAL BEHAVIOR)
        // -------------------------
        usingSpecial = false;
        specialDamage = 0;
        specialDamage2 = 0;

        specialAttacks();
        specialAttacks2();
        specialAttacks3();
        specialAttacks4();
        specialAttacks5();
        specialAttacks6();
    }

    public void setTeleportToX (int x) {
        teleportToX = x;
    }

    public void setTeleportToY (int y) {
        teleportToY = y;
    }

    public void refreshSkills(int i) {
        combatLevel = calculateCombatLevel();
        if (i == 3) {
            setSkillLevel(i, playerLevel[i], playerXP[i]);
        } else {
            setSkillLevel(i, playerLevel[i], playerXP[i]);
        }
    }
    public void refreshSkill(int i) {
        switch (i) {
            case 0:
                sendFrame126(String.valueOf(playerLevel[0]), 4004);
                sendFrame126(String.valueOf(getLevelForXP(playerXP[0])), 4005);
                sendFrame126(String.valueOf(playerXP[0]), 4044);
                sendFrame126(String.valueOf(getXPForLevel(getLevelForXP(playerXP[0]) + 1)), 4045);
                break;

            case 1:
                sendFrame126(String.valueOf(playerLevel[1]), 4008);
                sendFrame126(String.valueOf(getLevelForXP(playerXP[1])), 4009);
                sendFrame126(String.valueOf(playerXP[1]), 4056);
                sendFrame126(String.valueOf(getXPForLevel(getLevelForXP(playerXP[1]) + 1)), 4057);
                break;

            case 2:
                sendFrame126(String.valueOf(playerLevel[2]), 4006);
                sendFrame126(String.valueOf(getLevelForXP(playerXP[2])), 4007);
                sendFrame126(String.valueOf(playerXP[2]), 4050);
                sendFrame126(String.valueOf(getXPForLevel(getLevelForXP(playerXP[2]) + 1)), 4051);
                break;

            case 3:
                sendFrame126(String.valueOf(playerLevel[3]), 4016);
                sendFrame126(String.valueOf(getLevelForXP(playerXP[3])), 4017);
                sendFrame126(String.valueOf(playerXP[3]), 4080);
                sendFrame126(String.valueOf(getXPForLevel(getLevelForXP(playerXP[3]) + 1)), 4081);
                break;

            case 4:
                sendFrame126(String.valueOf(playerLevel[4]), 4010);
                sendFrame126(String.valueOf(getLevelForXP(playerXP[4])), 4011);
                sendFrame126(String.valueOf(playerXP[4]), 4062);
                sendFrame126(String.valueOf(getXPForLevel(getLevelForXP(playerXP[4]) + 1)), 4063);
                break;

            case 5:
                sendFrame126(String.valueOf(playerLevel[5]), 4012);
                sendFrame126(String.valueOf(getLevelForXP(playerXP[5])), 4013);
                sendFrame126(String.valueOf(playerXP[5]), 4068);
                sendFrame126(String.valueOf(getXPForLevel(getLevelForXP(playerXP[5]) + 1)), 4069);
                sendFrame126(playerLevel[5] + "/"
                        + getLevelForXP(playerXP[5]), 687);// com.Ghreborn.model.content.skills.Prayer.Prayer frame
                break;

            case 6:
                sendFrame126(String.valueOf(playerLevel[6]), 4014);
                sendFrame126(String.valueOf(getLevelForXP(playerXP[6])), 4015);
                sendFrame126(String.valueOf(playerXP[6]), 4074);
                sendFrame126(String.valueOf(getXPForLevel(getLevelForXP(playerXP[6]) + 1)), 4075);
                break;

            case 7:
                sendFrame126(String.valueOf(playerLevel[7]), 4034);
                sendFrame126(String.valueOf(getLevelForXP(playerXP[7])), 4035);
                sendFrame126(String.valueOf(playerXP[7]), 4134);
                sendFrame126(String.valueOf(getXPForLevel(getLevelForXP(playerXP[7]) + 1)), 4135);
                break;

            case 8:
                sendFrame126(String.valueOf(playerLevel[8]), 4038);
                sendFrame126(String.valueOf(getLevelForXP(playerXP[8])), 4039);
                sendFrame126(String.valueOf(playerXP[8]), 4146);
                sendFrame126(String.valueOf(getXPForLevel(getLevelForXP(playerXP[8]) + 1)), 4147);
                break;

            case 9:
                sendFrame126(String.valueOf(playerLevel[9]), 4026);
                sendFrame126(String.valueOf(getLevelForXP(playerXP[9])), 4027);
                sendFrame126(String.valueOf(playerXP[9]), 4110);
                sendFrame126(String.valueOf(getXPForLevel(getLevelForXP(playerXP[9]) + 1)), 4111);
                break;

            case 10:
                sendFrame126(String.valueOf(playerLevel[10]), 4032);
                sendFrame126(String.valueOf(getLevelForXP(playerXP[10])), 4033);
                sendFrame126(String.valueOf(playerXP[10]), 4128);
                sendFrame126(String.valueOf(getXPForLevel(getLevelForXP(playerXP[10]) + 1)), 4129);
                break;

            case 11:
                sendFrame126(String.valueOf(playerLevel[11]), 4036);
                sendFrame126(String.valueOf(getLevelForXP(playerXP[11])), 4037);
                sendFrame126(String.valueOf(playerXP[11]), 4140);
                sendFrame126(String.valueOf(getXPForLevel(getLevelForXP(playerXP[11]) + 1)), 4141);
                break;

            case 12:
                sendFrame126(String.valueOf(playerLevel[12]), 4024);
                sendFrame126(String.valueOf(getLevelForXP(playerXP[12])), 4025);
                sendFrame126(String.valueOf(playerXP[12]), 4104);
                sendFrame126(String.valueOf(getXPForLevel(getLevelForXP(playerXP[12]) + 1)), 4105);
                break;

            case 13:
                sendFrame126(String.valueOf(playerLevel[13]), 4030);
                sendFrame126(String.valueOf(getLevelForXP(playerXP[13])), 4031);
                sendFrame126(String.valueOf(playerXP[13]), 4122);
                sendFrame126(String.valueOf(getXPForLevel(getLevelForXP(playerXP[13]) + 1)), 4123);
                break;

            case 14:
                sendFrame126(String.valueOf(playerLevel[14]), 4028);
                sendFrame126(String.valueOf(getLevelForXP(playerXP[14])), 4029);
                sendFrame126(String.valueOf(playerXP[14]), 4116);
                sendFrame126(String.valueOf(getXPForLevel(getLevelForXP(playerXP[14]) + 1)), 4117);
                break;

            case 15:
                sendFrame126(String.valueOf(playerLevel[15]), 4020);
                sendFrame126(String.valueOf(getLevelForXP(playerXP[15])), 4021);
                sendFrame126(String.valueOf(playerXP[15]), 4092);
                sendFrame126(String.valueOf(getXPForLevel(getLevelForXP(playerXP[15]) + 1)), 4093);
                break;

            case 16:
                sendFrame126(String.valueOf(playerLevel[16]), 4018);
                sendFrame126(String.valueOf(getLevelForXP(playerXP[16])), 4019);
                sendFrame126(String.valueOf(playerXP[16]), 4086);
                sendFrame126(String.valueOf(getXPForLevel(getLevelForXP(playerXP[16]) + 1)), 4087);
                break;

            case 17:
                sendFrame126(String.valueOf(playerLevel[17]), 4022);
                sendFrame126(String.valueOf(getLevelForXP(playerXP[17])), 4023);
                sendFrame126(String.valueOf(playerXP[17]), 4098);
                sendFrame126(String.valueOf(getXPForLevel(getLevelForXP(playerXP[17]) + 1)), 4099);
                break;

            case 18:
                sendFrame126(String.valueOf(playerLevel[18]), 12166);
                sendFrame126(String.valueOf(getLevelForXP(playerXP[18])), 12167);
                sendFrame126(String.valueOf(playerXP[18]), 12171);
                sendFrame126(String.valueOf(getXPForLevel(getLevelForXP(playerXP[18]) + 1)), 12172);
                break;

            case 19:
                sendFrame126(String.valueOf(playerLevel[19]), 13926);
                sendFrame126(String.valueOf(getLevelForXP(playerXP[19])), 13927);
                sendFrame126(String.valueOf(playerXP[19]), 13921);
                sendFrame126(String.valueOf(getXPForLevel(getLevelForXP(playerXP[19]) + 1)), 13922);
                break;

            case 20:
                sendFrame126(String.valueOf(playerLevel[20]), 4152);
                sendFrame126(String.valueOf(getLevelForXP(playerXP[20])), 4153);
                sendFrame126(String.valueOf(playerXP[20]), 4157);
                sendFrame126(String.valueOf(getXPForLevel(getLevelForXP(playerXP[20]) + 1)), 4158);
                break;
        }
    }
    public void increase(int heal) {
        NewHP = (playerLevel[playerHitpoints] + heal);
        if (NewHP > getLevelForXP(playerXP[3])) {
            NewHP = getLevelForXP(playerXP[3]);
        }
    }
    private final TickTimer foodTimer = new TickTimer();
    private final TickTimer potionTimer = new TickTimer();

    private class WeaponData {

        int wepDelay = 0;

        boolean useBow = false;
    }
	
	public boolean ResetAttack() {
		IsAttacking = false;
		AttackingOn = 0;
		resetAnimation();
		IsUsingSkill = false;
                pEmote = playerSE;
		return true;
	}
         public int lnew = 0;
         public int otherpkps = 0;
         public int otherkillc = 0;

        private void appendSetFocusDestination(stream str) {
        str.writeWordBigEndianA(FocusPointX);
        str.writeWordBigEndian(FocusPointY);
    }
        public void PKz() {
if(PlayerHandler.players[KillerId] != null) {
 if(KillerId != playerId){
      if(PlayerHandler.players[KillerId].combatLevel > combatLevel){
       lnew = 1;
       }
      else if(PlayerHandler.players[KillerId].combatLevel < combatLevel){
       lnew = 3;
       }
      else if(PlayerHandler.players[KillerId].combatLevel == combatLevel){
       lnew = 2;
       }
client killerz = (client) server.playerHandler.players[KillerId];
  if(killerz != null) {
  boolean givePoints = true;
  if(killerz.lastKill.equalsIgnoreCase(playerName)) {
  killerz.sendMessage("You recieve no pk points as you have pked "+playerName+" twice in a row");
  givePoints = false;
  }
  if(givePoints) {
  PlayerHandler.players[KillerId].pkpoints += lnew;
  PlayerHandler.players[KillerId].killcount += 1;
  otherpkps = PlayerHandler.players[KillerId].pkpoints;
  otherkillc = PlayerHandler.players[KillerId].killcount;
  killerz.sendMessage("You recieve "+lnew+" player-kill, you now have "+otherpkps+" player-kill points.");
  killerz.sendMessage("You now have a total of "+otherkillc+" player kills.");
  killerz.checkPKReward();
  killerz.lastKill = playerName;
  server.playerHandler.messageToAll = killerz.playerName+" has killed "+playerName+", "+killerz.playerName+" now has "+killerz.pkpoints+" pk points and "+killerz.killcount+" kills!";
  }
 }
} deathcount =+ 1;
}
}


public void CheckDrop() {
                        keepItem1();
                        keepItem2();
                        keepItem3();
                        deleteItem(keepItem, getItemSlot(keepItem), keepItemAmount);
                        deleteItem(keepItem2, getItemSlot(keepItem2), keepItemAmount2);
                        deleteItem(keepItem3, getItemSlot(keepItem3), keepItemAmount3);
			youdied();
}

 public boolean ApplyDead() {
        if (IsDeadTimer == false) {
            ResetAttack();
            ResetAttackNPC(); 
            EntangleDelay = 0;
            ResetAttackNPC(); 
            EntangleDelay = 0;
            actionTimer = 1;
            IsDeadTimer = true;
            pEmote = 2304;
            teleblock = false;
            actionTimer = 1;
            IsDeadTimer = true;
            //ApplyDead();
        }
if (actionTimer == 0 && IsDeadTimer == true && (absX >= 2381 && absX <= 2410  && absY >= 5133 && absY <= 5163)) {
                        teleportToX = Configuration.RESPAWN_X;
                        teleportToY = Configuration.RESPAWN_Y;
                        IsDeadTeleporting = true;
                        frame1();
                        updateRequired = true;
                        appearanceUpdateRequired = true;
                        NewHP = getLevelForXP(playerXP[3]);
                        setSkillLevel(3, getLevelForXP(playerXP[3]), playerXP[playerHitpoints]);
                        playerLevel[3] = getLevelForXP(playerXP[3]);
                        refreshSkills();
                        PoisonDelay = 9999999;
                        KillerId = playerId;
			}
		if (actionTimer == 0 && IsDeadTimer == true) {
                        keepItem1();
                        keepItem2();
                        keepItem3();
                        deleteItem(keepItem, getItemSlot(keepItem), keepItemAmount);
                        deleteItem(keepItem2, getItemSlot(keepItem2), keepItemAmount2);
                        deleteItem(keepItem3, getItemSlot(keepItem3), keepItemAmount3);
			youdied();
                        PKz();
                        teleportToX = 2899;
			teleportToY = 3557;
			IsDeadTeleporting = true;
            txt4 = "FATALITY!";
            string4UpdateRequired = true;
			frame1(); // Xerozcheez: Resets animation
			updateRequired = true;
			appearanceUpdateRequired = true;
                        NewHP = getLevelForXP(playerXP[3]);
                        setSkillLevel(3, getLevelForXP(playerXP[3]), playerXP[playerHitpoints]);
                        playerLevel[3] = getLevelForXP(playerXP[3]);
                        refreshSkills();
                        PoisonDelay = 9999999;
                        KillerId = playerId;
                        if(keepItem != 0)
                        addItem(keepItem, keepItemAmount);
                        if(keepItem2 != 0)
                        addItem(keepItem2, keepItemAmount2);
                        if(keepItem3 != 0)
                        addItem(keepItem3, keepItemAmount3);

                        resetKeepItem();

		}
		return true;
	}


public int keepItem = 0;
public int keepItem2 = 0;
public int keepItem3 = 0;
public long keepItemAmount = 0l;
public long keepItemAmount2 = 0l;
public long keepItemAmount3 = 0l;

public void setSkillLevel(int skillNum, int currentLevel, int XP) {
if(skillNum == 0) {
sendQuest(""+playerLevel[0]+"", 4004);
sendQuest(""+getLevelForXP(playerXP[0])+"", 4005);
              }
              if(skillNum == 2) {
sendQuest(""+playerLevel[2]+"", 4006);
sendQuest(""+getLevelForXP(playerXP[2])+"", 4007);
              }
              if(skillNum == 1) {
sendQuest(""+playerLevel[1]+"", 4008);
sendQuest(""+getLevelForXP(playerXP[1])+"", 4009);
              }
              if(skillNum == 4) {
sendQuest(""+playerLevel[4]+"", 4010);
sendQuest(""+getLevelForXP(playerXP[4])+"", 4011);
              }
              if(skillNum == 5) {
sendQuest(""+playerLevel[5]+"", 4012);
sendQuest(""+getLevelForXP(playerXP[5])+"", 4013);
              }
              if(skillNum == 6) {
sendQuest(""+playerLevel[6]+"", 4014);
sendQuest(""+getLevelForXP(playerXP[6])+"", 4015);
              }
              if(skillNum == 3) {
sendQuest(""+playerLevel[3]+"", 4016);
sendQuest(""+getLevelForXP(playerXP[3])+"", 4017);
              }
              if(skillNum == 16) {
sendQuest(""+playerLevel[16]+"", 4018);
sendQuest(""+getLevelForXP(playerXP[16])+"", 4019);
              }
              if(skillNum == 15) {
sendQuest(""+playerLevel[15]+"", 4020);
sendQuest(""+getLevelForXP(playerXP[15])+"", 4021);
              }
              if(skillNum == 17) {
sendQuest(""+playerLevel[17]+"", 4022);
sendQuest(""+getLevelForXP(playerXP[17])+"", 4023);
              }
              if(skillNum == 12) {
sendQuest(""+playerLevel[12]+"", 4024);
sendQuest(""+getLevelForXP(playerXP[12])+"", 4025);
              }
              if(skillNum == 9) {
sendQuest(""+playerLevel[9]+"", 4026);
sendQuest(""+getLevelForXP(playerXP[9])+"", 4027);
              }
              if(skillNum == 14) {
sendQuest(""+playerLevel[14]+"", 4028);
sendQuest(""+getLevelForXP(playerXP[14])+"", 4029);
              }
              if(skillNum == 13) {
sendQuest(""+playerLevel[13]+"", 4030);
sendQuest(""+getLevelForXP(playerXP[13])+"", 4031);
              }
              if(skillNum == 10) {
sendQuest(""+playerLevel[10]+"", 4032);
sendQuest(""+getLevelForXP(playerXP[10])+"", 4033);
              }
              if(skillNum == 7) {
sendQuest(""+playerLevel[7]+"", 4034);
sendQuest(""+getLevelForXP(playerXP[7])+"", 4035);
              }
              if(skillNum == 11) {
sendQuest(""+playerLevel[11]+"", 4036);
sendQuest(""+getLevelForXP(playerXP[11])+"", 4037);
              }
              if(skillNum == 8) {
sendQuest(""+playerLevel[8]+"", 4038);
sendQuest(""+getLevelForXP(playerXP[8])+"", 4039);
              }
              if(skillNum == 20) {
sendQuest(""+playerLevel[20]+"", 4152);
sendQuest(""+getLevelForXP(playerXP[20])+"", 4153);
              }
              if(skillNum == 18) {
sendQuest(""+playerLevel[18]+"", 12166);
sendQuest(""+getLevelForXP(playerXP[18])+"", 12167);
              }
              if(skillNum == 19) {
sendQuest(""+playerLevel[19]+"", 13926);
sendQuest(""+getLevelForXP(playerXP[19])+"", 13927);}
              else {
		playerAssistant.sendSkillLevelFrame(skillNum, XP, currentLevel);
               }
	}
public void resetKeepItem() {
keepItem = 0;
keepItem2 = 0;
keepItem3 = 0;
keepItemAmount = 0;
keepItemAmount2 = 0;
keepItemAmount3 = 0;
}

public void keepItem1() {
  for(int i = 0; i < playerItems.length; i++) {
   int highest = 0;
   int value = (int)Math.floor(GetItemShopValue(playerItems[i]-1, 0, i));
   if(value > highest && playerItems[i]-1 != -1) {
    highest = value;
    keepItem = playerItems[i]-1;
    keepItemAmount = playerItemsN[i];
  }
 }
}

public void keepItem2() {
  for(int i = 0; i < playerItems.length; i++) {
   int highest = 0;
   int value = (int)Math.floor(GetItemShopValue(playerItems[i]-1, 0, i));
   if(value > highest && playerItems[i]-1 != keepItem && playerItems[i]-1 != -1) {
    highest = value;
    keepItem2 = playerItems[i]-1;
    keepItemAmount2 = playerItemsN[i];
  }
 }
}

public void keepItem3() {
  for(int i = 0; i < playerItems.length; i++) {
   int highest = 0;
   int value = (int)Math.floor(GetItemShopValue(playerItems[i]-1, 0, i));
   if(value > highest && playerItems[i]-1 != keepItem && playerItems[i]-1 != keepItem2 && playerItems[i]-1 != -1) {
    highest = value;
    keepItem3 = playerItems[i]-1;
    keepItemAmount3 = playerItemsN[i];
  }
 }
}
/*public boolean Owntimer = false;
public boolean Own()
{
if(Owntimer == false)
{
actionAmount++;
teleportToX = absX;
teleportToY = absY;
playerSER = 1501;
playerSEW = 1501;
setAnimation(1500);
sendMessage("You rise to the air...");
actionTimer = 0;
Owntimer = true;
Own();
}
if(actionTimer <= 0 && Owntimer == true)
{
teleportToX = absX;
teleportToY = absY;
setAnimation(1502);
sendMessage("and electricute "+castOnPlayer.playerName+"!");
castOnPlayer.sendMessage("You get electricuted!");
castOnPlayer.hitDiff = 1 + misc.random(6);
teleportToX = absX;
teleportToY = absY;
castOnPlayer.setAnimation(3170);
castOnPlayer.entangle();
Owntimer = false;
}
return true;
}*/
	public boolean ApplyRingOfLife() {
		if (IsDeadTimer == false) {
			actionAmount++;
			actionTimer = 4;
			ResetAttack();
			setAnimation(0x718);
			sendMessage("Ring of Life saved your life !");
			deleteequiment(2570, playerRing); //2570 = ring of life
			IsDeadTimer = true;
		}
		if (actionTimer == 0 && IsDeadTimer == true) {
			teleportToX = 3254;
			teleportToY = 3420;
			resetAnimation();
			IsDeadTeleporting = true;
			updateRequired = true;
			appearanceUpdateRequired = true;
		}
		return true;
	}
	public boolean ApplyRingz() {
		if (IsDeadTimer == false) {
			actionAmount++;
			actionTimer = 4;
			ResetAttack();
			//setAnimation(0x718);
			IsDeadTimer = true;
		}
		if (actionTimer == 0 && IsDeadTimer == true) {
			teleportToX = 2899;
			teleportToY = 3557;
			resetAnimation();
			IsDeadTeleporting = true;
			updateRequired = true;
			appearanceUpdateRequired = true;
		}
		return true;
	}

	public boolean CheckForSkillUse() { //Use Item On Item
		boolean GoOn = true;
		if (useitems[0] == 946) { //knife
			CheckKnifeUsage();
		} else if (useitems[0] == 1777) { //string
			CheckStringUsage();
		} else if (useitems[0] == 314) { //feathers
			CheckFeatherUsage();
		} else if (useitems[1] == 1019 || useitems[1] == 1021 || useitems[1] == 1023 || useitems[1] == 1027 || useitems[1] == 1029 || useitems[1] == 1031 || useitems[1] == 1007) {
			CheckDyeCape();
		} else if (useitems[0] == 1755) { //chisel
			CheckCuttingGem();
		} else if (useitems[1] == 946 || useitems[1] == 1777 || useitems[1] == 314 || useitems[1] == 1755 || useitems[0] == 1019 || useitems[0] == 1021 || useitems[0] == 1023 || useitems[0] == 1027 || useitems[0] == 1029 || useitems[0] == 1031 || useitems[0] == 1007) {
			int temp;
			temp = useitems[0];
			useitems[0] = useitems[1];
			useitems[1] = temp;
			temp = useitems[3];
			useitems[3] = useitems[2];
			useitems[2] = temp;
			CheckForSkillUse();
		} else {
			sendMessage("Nothing interesting is happening.");
		}
		return true;
	}
	public boolean CheckForSkillUse2(int ItemID, int ItemSlot) { //Use Item On Object
		boolean GoFalse = false;
		switch (ItemID) {
			case 317: //raw shrimps
				cooking[1] = 1;
				cooking[2] = 30;
				cooking[4] = 315;
				cooking[6] = 323;
				break;
			case 321: //raw anchovies
				cooking[1] = 1;
				cooking[2] = 30;
				cooking[4] = 319;
				cooking[6] = 323;
				break;
			case 327: //raw sardine
				cooking[1] = 1;
				cooking[2] = 40;
				cooking[4] = 325;
				cooking[6] = 369;
				break;
			case 331: //raw salmon
				cooking[1] = 25;
				cooking[2] = 90;
				cooking[4] = 329;
				cooking[6] = 343;
				break;
			case 335: //raw trout
				cooking[1] = 15;
				cooking[2] = 70;
				cooking[4] = 333;
				cooking[6] = 343;
				break;
			case 341: //raw cod
				cooking[1] = 18;
				cooking[2] = 75;
				cooking[4] = 339;
				cooking[6] = 343;
				break;
			case 345: //raw harring
				cooking[1] = 5;
				cooking[2] = 50;
				cooking[4] = 347;
				cooking[6] = 357;
				break;
			case 349: //raw pike
				cooking[1] = 20;
				cooking[2] = 80;
				cooking[4] = 351;
				cooking[6] = 357;
				break;
			case 353: //raw mackerel
				cooking[1] = 10;
				cooking[2] = 60;
				cooking[4] = 355;
				cooking[6] = 357;
				break;
			case 359: //raw tuna
				cooking[1] = 30;
				cooking[2] = 100;
				cooking[4] = 361;
				cooking[6] = 367;
				break;
			case 363: //raw bass
				cooking[1] = 43;
				cooking[2] = 130;
				cooking[4] = 365;
				cooking[6] = 367;
				break;
			case 371: //raw swordfish
				cooking[1] = 45;
				cooking[2] = 140;
				cooking[4] = 373;
				cooking[6] = 375;
				break;
			case 377: //raw lobster
				cooking[1] = 40;
				cooking[2] = 120;
				cooking[4] = 379;
				cooking[6] = 381;
				break;
			case 383: //raw shark
				cooking[1] = 80;
				cooking[2] = 210;
				cooking[4] = 385;
				cooking[6] = 387;
				break;
			case 389: //raw mante ray
				cooking[1] = 91;
				cooking[2] = 216;
				cooking[4] = 391;
				cooking[6] = 393;
				break;
			case 395: //raw sea turtle
				cooking[1] = 82;
				cooking[2] = 212;
				cooking[4] = 397;
				cooking[6] = 399;
				break;
			case 436: //copper ore
				if (IsItemInBag(438) == true) {
					smelting[0] = 1;
					smelting[1] = 1;
					if (misc.random(2) == 1) {
						smelting[2] = 6;
					} else {
						smelting[2] = 7;
					}
					smelting[3] = 2349;
				} else {
					sendMessage("You need 1 copper ore and 1 tin ore to smelt 1 bronze bar.");
					return false;
				}
				break;
			case 438: //tin
				if (IsItemInBag(436) == true) {
					smelting[0] = 1;
					smelting[1] = 1;
					if (misc.random(2) == 1) {
						smelting[2] = 6;
					} else {
						smelting[2] = 7;
					}
					smelting[3] = 2349;
				} else {
					sendMessage("You need 1 copper ore and 1 tin ore to smelt 1 bronze bar.");
					return false;
				}
				break;
			case 440: //iron
				smelting[0] = 1;
				if (AreXItemsInBag(453, 2) == true) {
					smelting[1] = 30;
					if (misc.random(2) == 1) {
						smelting[2] = 17;
					} else {
						smelting[2] = 18;
					}
					smelting[3] = 2353;
					smelting[6] = 2;
				} else {
					smelting[1] = 15;
					if (misc.random(2) == 1) {
						smelting[2] = 12;
					} else {
						smelting[2] = 13;
					}
					smelting[3] = 2349;
				}
				break;
			case 2892: //elemental
				if (AreXItemsInBag(453, 4) == true) {
					smelting[0] = 1;
					smelting[1] = 20;
					smelting[2] = 18;
					smelting[3] = 2893;
					smelting[6] = 4;
				} else {
					sendMessage("You need 1 elemental ore and 4 coal to smelt 1 elemental bar.");
					return false;
				}
				break;
			case 442: //silver
				smelting[0] = 1;
				smelting[1] = 20;
				if (misc.random(2) == 1) {
					smelting[2] = 13;
				} else {
					smelting[2] = 14;
				}
				smelting[3] = 2355;
				break;
			case 444: //gold
				smelting[0] = 1;
				smelting[1] = 40;
				if (playerEquipment[playerHands] == 776) {
					if (misc.random(2) == 1) {
						smelting[2] = 56;
					} else {
						smelting[2] = 57;
					}
				} else {
					if (misc.random(2) == 1) {
						smelting[2] = 22;
					} else {
						smelting[2] = 23;
					}
				}
				smelting[3] = 2357;
				break;
			case 447: //mithril
				if (AreXItemsInBag(453, 4) == true) {
					smelting[0] = 1;
					smelting[1] = 50;
					smelting[2] = 30;
					smelting[3] = 2359;
					smelting[6] = 4;
				} else {
					sendMessage("You need 1 mithril ore and 4 coal to smelt 1 mithril bar.");
					return false;
				}
				break;
			case 451: //runite
				if (AreXItemsInBag(453, 8) == true) {
					smelting[0] = 1;
					smelting[1] = 85;
					smelting[2] = 50;
					smelting[3] = 2363;
					smelting[6] = 8;
				} else {
					sendMessage("You need 1 runite ore and 4 coal to smelt 1 runite bar.");
					return false;
				}
				break;
			case 453: //coal
				if (IsItemInBag(451) == true) {			//runite
					CheckSmelting(451, GetItemSlot(451));
				} else if (IsItemInBag(449) == true) {		//adamant
					CheckSmelting(449, GetItemSlot(449));
				} else if (IsItemInBag(447) == true) {		//mithril
					CheckSmelting(447, GetItemSlot(447));
				} else if (IsItemInBag(2892) == true) {		//elemental
					CheckSmelting(2892, GetItemSlot(2892));
				} else if (IsItemInBag(440) == true) {		//iron (to make steel)
					CheckSmelting(440, GetItemSlot(440));
				}
				break;

			default:
				sendMessage("You cannot smelt this item.");
				GoFalse = true;
				break;
		}
		if (GoFalse == true) {
			return false;
		}
		if (ItemID != 453 && smelting[0] >= 1 && playerEquipment[playerWeapon] >= 0) {
			OriginalWeapon = playerEquipment[playerWeapon];
			playerEquipment[playerWeapon] = -1;
			OriginalShield = playerEquipment[playerShield];
			playerEquipment[playerShield] = -1;
			smelting[4] = ItemID;
			smelting[5] = ItemSlot;
		} else if (cooking[1] >= 1) {
			cooking[0] = 1;
			cooking[5] = ItemID;
		}
		return true;
	}

    public boolean canTeleport(String teleportType) {
        return true;
    }

	public boolean IsItemInBag(int ItemID) {
		for (int i = 0; i < playerItems.length; i++) {
			if ((playerItems[i] - 1) == ItemID) {
				return true;
			}
		}
		return false;
	}
	public boolean AreXItemsInBag(int ItemID, int Amount) {
		int ItemCount = 0;
		for (int i = 0; i < playerItems.length; i++) {
			if ((playerItems[i] - 1) == ItemID) {
				ItemCount++;
			}
			if (ItemCount == Amount) {
				return true;
			}
		}
		return false;
	}
	public int GetItemSlot(int ItemID) {
		for (int i = 0; i < playerItems.length; i++) {
			if ((playerItems[i] - 1) == ItemID) {
				return i;
			}
		}
		return -1;
	}
public int GetWepAnim()
{
if(playerEquipment[playerWeapon] == -1) // unarmed
if(FightType == 2) // kick
{
if(playerEquipment[playerWeapon] == 5698) // dds
if(FightType == 3) // slash
{
return 395;
}
if(playerEquipment[playerWeapon] == 4214 ) //bows made by Traxxas
{
return 426;
}
if(playerEquipment[playerWeapon] == 861)
{
return 426;
}
return 423;
} else {
return 422;
}
if(playerEquipment[playerWeapon] == 4151) // whip
{
return 1658;
}
if(playerEquipment[playerWeapon] == 9093) // d whip
{
return 1658;
}
if(playerEquipment[playerWeapon] == 9106) //w whip
{
return 1658;
}
if(playerEquipment[playerWeapon] == 9094) // rune whip
{
return 1658;
}
if(playerEquipment[playerWeapon] == 4734) // rune whip
{
return 2075;
}
if(playerEquipment[playerWeapon] == 8447) // cat toy
{
return 1658;
}
if(playerEquipment[playerWeapon] == 868) // throwing knives
{
return 385;
}
if(playerEquipment[playerWeapon] == 6527) // obby maul plox
{
return 2927;
}
if(playerEquipment[playerWeapon] == 6541) // Mouse Toy
{
return 1658;
}
if(playerEquipment[playerWeapon] == 15156) // dark bow
{
return 426;
}
if(playerEquipment[playerWeapon] == 4675) // ancient staff
{
Warlock999();
return 1979;
}
if(playerEquipment[playerWeapon] == 2415) // ancient staff
{
figment();
return 811;
}
if(playerEquipment[playerWeapon] == 6914) // master wand
{ 
Warlock999();
return 1979;
}
if(playerEquipment[playerWeapon] == 1305) // d long
{
return 451;
}
if(playerEquipment[playerWeapon] == 12426) // d long
{
return 451;
}
if(playerEquipment[playerWeapon] == ItemIDs.BANDOS_GODSWORD) // godsword
{
return 2066;
}
if(playerEquipment[playerWeapon] == ItemIDs.SARADOMIN_SWORD) // Sara Sword
{
return 2066;
}
if(playerEquipment[playerWeapon] == 14915) // anchor
{
return 406;
}
if(playerEquipment[playerWeapon] == 6739) // dragon axe
{
return 451;
}
if(playerEquipment[playerWeapon] == 1321 || playerEquipment[playerWeapon] == 1323 || playerEquipment[playerWeapon] == 1325 || playerEquipment[playerWeapon] == 1327 || playerEquipment[playerWeapon] == 1329 || playerEquipment[playerWeapon] == 1327 || playerEquipment[playerWeapon] == 1321 || playerEquipment[playerWeapon] == 1333) // scimitars
{
return 451;
}
if(playerEquipment[playerWeapon] == 4587) // d scim
{
return 451;
}
if(playerEquipment[playerWeapon] == 746) // d scim
{
return 451;
}
if(playerEquipment[playerWeapon] == 3204) // dragon halberd
{
return 440;
}
if(playerEquipment[playerWeapon] == 6818) // bow-sword
{
return 440;
}
if(playerEquipment[playerWeapon] == 3202) // rune halberd
{
return 440;
}
if(playerEquipment[playerWeapon] == 4214 || playerEquipment[playerWeapon] == 859 || playerEquipment[playerWeapon] == 861 || playerEquipment [playerWeapon] == 6724) //bows
{
return 426;
}
if(playerEquipment[playerWeapon] == 4153) // maul
{
return 1665;
}
if(playerEquipment[playerWeapon] == 6528) // obby maul
{
return 2661;
}
if(playerEquipment[playerWeapon] == 5018) // bone club
{
return 451;
}
if(playerEquipment[playerWeapon] == 3101) // Rune claws
{
return 451;
}
if(playerEquipment[playerWeapon] == 7449) // noob smasher
{
return 1665;
}
if(playerEquipment[playerWeapon] == 1377) // dragon b axe
{
return 1833;
}
if(playerEquipment[playerWeapon] == 1373) // rune b axe
{
return 1833;
}
if(playerEquipment[playerWeapon] == 1434) // dragon mace
{
return 1833;
}
if(playerEquipment[playerWeapon] == 5018) // dragon mace
{
return 1833;
}
if(playerEquipment[playerWeapon] == 5730) // dragon spear
{
return 2080;
}
if(playerEquipment[playerWeapon] == 4718) // dharoks axe
{
return 2067;
}
if(playerEquipment[playerWeapon] == 4726) // guthans spear
{
return 2080;
}
if(playerEquipment[playerWeapon] == 4747) // torags hammers
{
return 2068;
}
if(playerEquipment[playerWeapon] == 4755) // veracs flail
{
return 2062;
}
if(playerEquipment[playerWeapon] == 837) // crossbow
{
return 427;
}
if(playerEquipment[playerWeapon] == 13800) // rune crossbow
{
return 2075;
}
if(playerEquipment[playerWeapon] == 1215 || playerEquipment[playerWeapon] == 1231 || playerEquipment[playerWeapon] == 5680 || playerEquipment[playerWeapon] == 5698) // dragon daggers
{
return 402;
}
if(playerEquipment[playerWeapon] == 6609 || playerEquipment[playerWeapon] == 1307 || playerEquipment[playerWeapon] == 1309 || playerEquipment[playerWeapon] == 1311 || playerEquipment[playerWeapon] == 1313 || playerEquipment[playerWeapon] == 1315 || playerEquipment[playerWeapon] == 1317 || playerEquipment[playerWeapon] == 1319)
// 2 handers
{
return 407;
}
if(playerEquipment[playerWeapon] == 7158) // d2h
{
return 407;
}
if(playerEquipment[playerWeapon] == ItemIDs.ARMADYL_GODSWORD) // Armadyl GS
{
return 406;
}
if(playerEquipment[playerWeapon] == 13696) // Armadyl GS
{
return 406;
}
if(playerEquipment[playerWeapon] == ItemIDs.BANDOS_GODSWORD) // Bandos GS
{
return 406;
}
if(playerEquipment[playerWeapon] == ItemIDs.SARADOMIN_GODSWORD) // Saradomin GS
{
return 405;
}
if(playerEquipment[playerWeapon] == ItemIDs.ZAMORAK_GODSWORD) // Zamorak GS
{
return 407;
}
if(playerEquipment[playerWeapon] == 1319) // r2h
{
return 407;
}
if(playerEquipment[playerWeapon] == 1419) // scythe
{
return 408;
}
if(playerEquipment[playerWeapon] == 4566) // rubber chicken
{
return 1833;
}
else
{
return 0x326;
}
}

public int GetRunAnim(int id)
{
if(id == 4151) // whip
{
return 1661;
}
if(id == ItemIDs.ARMADYL_GODSWORD) // Armadyl GS
{
return 2563;
}
if(id == 13696) // Armadyl GS
{
return 2563;
}
if(id == ItemIDs.BANDOS_GODSWORD) // Bandos GS
{
return 2563;
}
if(id == ItemIDs.SARADOMIN_SWORD) // Sara Sword
{
return 2563;
}
if(id == ItemIDs.SARADOMIN_GODSWORD) // Sara GS
{
return 2563;
}
if(id == ItemIDs.ZAMORAK_GODSWORD) // Zammy GS
{
return 2563;
}
if(id == 8447) // cat toy
{
return 1661;
}
if(id == 6818) // bow-sword
{
return 744;
}
if(id == 4734 || id == 837) // karils x bow
{
return 2077;
}
if(id == 4153) // maul
{
return 1664;
}
if(id == 1419) // scythe
{
return 1664;
}
if(id == 7449) // noobsmasher
{
return 1664;
}
else
{
return 0x338;
}
}

public int GetWalkAnim(int id)
{
if(id == 4718) // dharoks axe
{
return 0x67F;
}
if((id == ItemIDs.ARMADYL_GODSWORD) || (id == ItemIDs.BANDOS_GODSWORD) || (id == ItemIDs.SARADOMIN_SWORD) || (id == ItemIDs.SARADOMIN_GODSWORD) || (id == ItemIDs.ZAMORAK_GODSWORD) || (id == 13696)) // Godswords.
{
return 2562;
}
if(id == 4039 || id == 4037 || id == 1379 || id == 3204 || id == 3202 || id == 1381 || id == 1383 || id == 1385 || id == 1387 || id == 1389 || id == 1391 || id == 1393 || id == 1395 || id == 1397 || id == 1399 || id == 1401 || id == 1403 || id == 145 || id == 1407 || id == 1409 || id == 3053 || id == 3054 || id == 4170 || id == 4675 || id == 4710 || id == 6526 || id == 4726 || id == 6562 || id == 6563 || id == 6914 || id == 5730) // staves + d long and most other weps with str8 up emote
{
return 1146;
}
if(playerEquipment[playerFeet] == 4084) // sled
{
return 755;
}
if(id == 4565) // basket of eggs :)
{
return 1836;
}
if(id == 4755) // veracs flail
{
return 2060;
}
if(id == 4734 || id == 837) // karils x bow
{
return 2076;
}
if(id == 4153 || id == ItemIDs.BANDOS_GODSWORD || id == 1419) // maul
{
return 1663;
}
if(id == 7158 || id == 4718 || id == 1319 || id == 6528 || id == 14915) // 2h + gr8 axe
{
return 2064;
}
if(id == 7449) // noob smasher
{
return 1663;
}
if(id == 4151) // whip
{
return 1661;
}
if(id == 8447) // cat toy
{
return 1661;
}
else
{
return 0x333;
}
}

public int GetStandAnim(int id)
{
if((id == ItemIDs.ARMADYL_GODSWORD) || (id == ItemIDs.BANDOS_GODSWORD) || (id == ItemIDs.SARADOMIN_SWORD) || (id == ItemIDs.SARADOMIN_GODSWORD) || (id == ItemIDs.ZAMORAK_GODSWORD) || (id == 13696)) // Godswords.
{
return 2065;
}
if(id == 4718) // dharoks axe
{
return 2065;
}
if(id == 4755) // veracs flail
{
return 2061;
}
if(id == 4734 || id == 837) // karils x bow
{
return 2074;
}
if(id == 4153 || id == ItemIDs.BANDOS_GODSWORD || id == 1419) // maul
{
return 1662;
}
if(id == 7449) // noob smasher
{
return 1662;
}
if(id == 6914) // noob smasher
{
return 809;
}
if(id == 4565) // basket of eggs :)
{
return 1836;
}
if(id == 1305 || id == 12426 || id == 1379 || id == 1381 || id == 1383 || id == 1385 || id == 1387 || id == 1389 || id == 1391 || id == 1393 || id == 1395 || id == 1397 || id == 1399 || id == 1401 || id == 1403 || id == 145 || id == 1407 || id == 1409 || id == 3053 || id == 3054 || id == 4170 || id == 4675 || id == 4710 || id == 6526 || id == 4726 || id == 6562 || id == 6563 || id == 6914 || id == 5730) // staves
{
return 809;
}
if(id == 7158 || id == 1319 || id == 6528 || id == 14915) // 2h
{
return 2065;
}
if(id == 3204 || id == 3202) // halberd
{
return 809;
}
else
{
return 0x328;
}
}

public int GetBlockAnim(int id)
{
if(id == 4755) // veracs flail
{
return 2063;
}
if((id == ItemIDs.ARMADYL_GODSWORD) || (id == ItemIDs.BANDOS_GODSWORD) || (id == ItemIDs.SARADOMIN_GODSWORD) || (id == ItemIDs.ZAMORAK_GODSWORD) || (id == 13696) || (id == 13696)) // Godswords.
{
return 410;
}
if(id == 4151) // whip
{
return 1659;
}
if(id == 13601) // defender
{
return 1659;
}
if(id == 1171) // wooden shield
{
return 403;
}
if(id == 1185) // rune sq shield
{
return 403;
}
if(id == 1187) // dragon sq shield
{
return 403;
}
if(id == 1191) // iron kite shield
{
return 403;
}
if(id == 1201) // rune kite shield
{
return 403;
}
if(id == 2659) // zammy kite shield
{
return 403;
}
if(id == 2667) // sara kite shield
{
return 403;
}
if(id == 2675) // guthix kite shield
{
return 403;
}
if(id == 3122) // granite shield
{
return 403;
}
if(id == 3488) // gilded kite shield
{
return 403;
}
if(id == 4156) // mirror shield
{
return 403;
}
if(id == 6524) // obby shield
{
return 403;
}
if(id == 4153) // maul
{
return 1666;
}
if(id == ItemIDs.SARADOMIN_SWORD) // sara sword
{
return 1666;
}
if(id == 1419) // scythe
{
return 1666;
}
else
{
return 1834;
}
}

	public int GetXItemsInBag(int ItemID) {
		int ItemCount = 0;
		for (int i = 0; i < playerItems.length; i++) {
			if ((playerItems[i] - 1) == ItemID) {
				ItemCount++;
			}
		}
		return ItemCount;
	}

	public int Tradecompete = 0;
	public int Publicchat = 0;

public void pmstatus(int status) { //status: loading = 0  connecting = 1  fine = 2
		playerAssistant.pmstatus(status);
	}

	public boolean isinpm(long l) {
		for(int i = 0; i < friends.length; i++) {
			if (friends[i] != 0) {
				if(l == friends[i]) {
					return true;
				}
			}
		}
		return false;
	}

	public void pmupdate(int pmid, int world) {
		long l = misc.playerNameToInt64(handler.players[pmid].playerName);
		if (handler.players[pmid].Privatechat == 0) {
			for (int i = 0; i < friends.length; i++) {
				if (friends[i] != 0) {
					if (l == friends[i]) {
						loadpm(l, world);
						return;
					}
				}
			}
		} else if(handler.players[pmid].Privatechat == 1) {
			for (int i1 = 0; i1 < friends.length; i1++) {
				if (friends[i] != 0) {
					if (l == friends[i1]) {
    			        		if(handler.players[pmid].isinpm(misc.playerNameToInt64(playerName)) && playerRights > 2) {
    			    				loadpm(l, world);
							return;
						} else {
							loadpm(l, 0);
							return;
						}
					}
				}
			}
		} else if(handler.players[pmid].Privatechat == 2) {
			for(int i2 = 0; i2 < friends.length; i2++) {
				if (friends[i] != 0) {
					if(l == friends[i2] && playerRights < 2) {
						loadpm(l, 0);
						return;
					}
				}
			}
		}
	}

	public void sendpm(long name, int rights, byte[] chatmessage, int messagesize) {
		playerAssistant.sendPrivateMessage(name, rights, chatmessage, messagesize);
	}

public void loadpm(long name, int world) {
		playerAssistant.loadPrivateMessage(name, world);
}

public int spellID = 0;
public void AttackMage(int index)
{
if(HitMage(index)) {
	splash = false;
}
else if (!HitMage(index)) {
	splash = true;
}
int playerIndex = index; //inStream.readSignedWordA();
if(playerName.equalsIgnoreCase("traxxas")){
println_debug("playerIndex: "+playerIndex+" spellID: "+spellID);}
client castOnPlayer = (client) server.playerHandler.players[playerIndex];
setAnimation(1979);
castOnPlayer.stillgfx(85, castOnPlayer.absY, castOnPlayer.absX);
int EnemyX = server.playerHandler.players[playerIndex].absX;
int EnemyY = server.playerHandler.players[playerIndex].absY;
int EnemyHP = server.playerHandler.players[playerIndex].playerLevel[playerHitpoints];
int heal = 0;
int myHP = playerLevel[playerHitpoints];
int hitDiff = 0;
int mageXP = 0;

faceNPC(32768+index);

attackingPlayerId = castOnPlayer.playerId;
if(castOnPlayer.attackingPlayerId != 0 && castOnPlayer.attackingPlayerId != playerId) {
sendMessage("That player is already in combat.");
spellID = 0;
} else {
castOnPlayer.attackingPlayerId = playerId;
}

if(spellID == 1539 && (playerRights == 1 || playerRights == 2 || playerRights == 3))
{
if(Inair == false)
{
actionAmount++;
teleportToX = absX;
teleportToY = absY;
setAnimation(1500);
sendMessage("You rise to the air.");
playerSE = 1501;
playerSER = 1501;
playerSEW = 1501;
actionTimer = 0;
Inair = true;
}
if(Inair == true && actionTimer <= 0)
{
teleportToX = absX;
teleportToY = absY;
setAnimation(1502);
sendMessage("You electricute "+castOnPlayer.playerName+"!");
castOnPlayer.sendMessage("You get electricuted!");
castOnPlayer.hitDiff = 1 + misc.random(6);
teleportToX = absX;
teleportToY = absY;
castOnPlayer.setAnimation(3170);
castOnPlayer.entangle();
playerSE = 1501;
playerSER = 1501;
playerSEW = 1501;
if ((EnemyHP - hitDiff) < 0)
{
hitDiff = EnemyHP;
}
//castOnPlayer.hitDiff = hitDiff;
castOnPlayer.KillerId = playerId;
castOnPlayer.updateRequired = true;
castOnPlayer.hitUpdateRequired = true;
}
}
if(playerLevel[6] > 0)
{
                int casterX = absX;
                int casterY = absY;
                int offsetX = (casterX - EnemyX) * -1;
                int offsetY = (casterY - EnemyY) * -1;
/*
if (magicID == 1152 && playerHasItem(556) == true && playerHasItem(558) == true) { // Wind Strike by GoldenShard
ProjectileSpellPlayer(90, 95, 92, absY, absX, offsetY, offsetX, index, EnemyY, EnemyX, 2, 1, 566, 558, 1, 1);
addSkillXP((40*playerLevel[6]), 6);
deleteItem(556, getItemSlot(556), 1);
deleteItem(558, getItemSlot(558), 1);
startAnimation(1818);
hitDiff = 5 + misc.random(30);
} else if (playerHasItem(556) == false && playerHasItem(558) == false){
sendMessage("You do not have the correct runes to cast this spell.");
}

if (spellID == 1154) { // Water Strike
ProjectileSpellPlayer(93, 94, 95, absY, absX, offsetY, offsetX, index, EnemyY, EnemyX, 5, 1, 566, 558, 555, 1, 1, 1);
}
if (spellID == 1156) { // Earth Strike
ProjectileSpellPlayer(96, 97, 98, absY, absX, offsetY, offsetX, index, EnemyY, EnemyX, 9, 1, 566, 558, 557, 1, 1, 2);
} */
if (spellID == 1158 && playerLevel[3] >= 80) { // Fire Strike - now Shock Wave
ProjectileSpellPlayer(448, 100, 101, absY, absX, offsetY, offsetX, index, EnemyY, EnemyX, 30, 1, 566, 558, 554, 1, 1, 3);
castOnPlayer.stillgfx(481, castOnPlayer.absY, castOnPlayer.absX);
castOnPlayer.stillgfx(453, castOnPlayer.absY, castOnPlayer.absX);
hitDiff = 5 + misc.random(25);
attackNPCSWithin(453, 30, 4);
attackPlayersWithin(453, 30, 4);
} /*
if (spellID == 1160) { // Wind bolt
ProjectileSpellPlayer(117, 118, 119, absY, absX, offsetY, offsetX, index, EnemyY, EnemyX, 12, 1, 566, 558, 2, 1);
}
if (spellID == 1163) { // Water bolt
ProjectileSpellPlayer(120, 121, 122, absY, absX, offsetY, offsetX, index, EnemyY, EnemyX, 14, 1, 566, 558, 555, 2, 1, 2);
}
if (spellID == 1166) { // Earth bolt
ProjectileSpellPlayer(123, 124, 125, absY, absX, offsetY, offsetX, index, EnemyY, EnemyX, 15, 1, 566, 558, 557, 2, 1, 2);
}
if (spellID == 1169) { // Fire bolt
ProjectileSpellPlayer(126, 127, 128, absY, absX, offsetY, offsetX, index, EnemyY, EnemyX, 16, 1, 566, 558, 554, 3, 1, 4);
}
if (spellID == 1172) { // Wind blast
ProjectileSpellPlayer(132, 133, 134, absY, absX, offsetY, offsetX, index, EnemyY, EnemyX, 17, 1, 566, 560, 3, 1);
}
if (spellID == 1175) { // Water blast
ProjectileSpellPlayer(135, 136, 137, absY, absX, offsetY, offsetX, index, EnemyY, EnemyX, 18, 1, 566, 560, 555, 3, 1, 3);
}
if (spellID == 1177) { // Earth blast
ProjectileSpellPlayer(138, 139, 140, absY, absX, offsetY, offsetX, index, EnemyY, EnemyX, 19, 1, 566, 560, 557, 3, 1, 3);
}
if (spellID == 1181) { // Fire blast
ProjectileSpellPlayer(129, 130, 131, absY, absX, offsetY, offsetX, index, EnemyY, EnemyX, 21, 1, 566, 560, 554, 4, 1, 5);
}
if (spellID == 1183) { // Wind wave
ProjectileSpellPlayer(158, 159, 160, absY, absX, offsetY, offsetX, index, EnemyY, EnemyX, 25, 1, 566, 4278, 5, 1);
}
if (spellID == 1185) { // Water wave
ProjectileSpellPlayer(161, 162, 163, absY, absX, offsetY, offsetX, index, EnemyY, EnemyX, 27, 1, 566, 4278, 555, 5, 1, 7);
}
if (spellID == 1188) { // Earth wave
ProjectileSpellPlayer(164, 165, 166, absY, absX, offsetY, offsetX, index, EnemyY, EnemyX, 29, 1, 566, 4278, 557, 5, 1, 7);
}
if (spellID == 1189) { // Fire wave
ProjectileSpellPlayer(155, 156, 157, absY, absX, offsetY, offsetX, index, EnemyY, EnemyX, 27, 1, 566, 4278, 554, 5, 1, 7);
}
*/

if(spellID == 1190) // sara stike - level 60 spell
{
if(q3stage >= 0)
{
if(playerLevel[6] >= 60)
{
if(playerHasItemAmount(4278, 25)==false)
{
sendMessage("You do not have enough runes to cast this spell.");
sendMessage("You need 25 "+getItemName(4278));
}
else if(playerHasItemAmount(4278, 25)==true)
{
hitDiff = 5 + misc.random(25);
stillgfx(83, absY+1, absX);
stillgfx(83, absY-1, absX);
stillgfx(83, absY, absX+1);
stillgfx(83, absY, absX-1);
castOnPlayer.stillgfx(76, castOnPlayer.absY, castOnPlayer.absX);
castOnPlayer.inCombat();
inCombat();
PkingDelay = 10;
sendMessage("SARA STRIKE!");
deleteItem(4278, getItemSlot(4278), 25);
teleportToX = absX;
teleportToY = absY;
}
}
else if(playerLevel[6] <= 59)
{
sendMessage("You need a magic level of 60 to cast this spell.");
}
}
else
{
sendMessage("You need to of completed Spells Of The Gods quest to use this spell.");
}
}
if(spellID == 1191) // claws of guthix - level 60 spell
{
if(q3stage >= 0)
{
if(playerLevel[6] >= 60)
{
if(playerHasItemAmount(4278, 25)==false)
{
sendMessage("You do not have enough runes to cast this spell.");
sendMessage("You need 25 "+getItemName(4278));
}
else if(playerHasItemAmount(4278, 25)==true)
{
hitDiff = 5 + misc.random(25);
stillgfx(83, absY+1, absX);
stillgfx(83, absY-1, absX);
stillgfx(83, absY, absX+1);
stillgfx(83, absY, absX-1);
castOnPlayer.stillgfx(77, castOnPlayer.absY, castOnPlayer.absX);
castOnPlayer.inCombat();
inCombat();
PkingDelay = 10;
sendMessage("CLAWS OF GUTHIX!!");
deleteItem(4278, getItemSlot(4278), 25);
teleportToX = absX;
teleportToY = absY;
}
}
else if(playerLevel[6] <= 59)
{
sendMessage("You need a magic level of 60 to cast this spell.");
}
}
else
{
sendMessage("You need to of completed Spells Of The Gods quest to use this spell.");
}
}
if(spellID == 1192) // flames of zammy - level 99 spell
{
if(q3stage >= 0)
{
if(playerLevel[6] >= 99)
{
if(playerHasItemAmount(4278, 25)==false)
{
sendMessage("You do not have enough runes to cast this spell.");
sendMessage("You need 25 "+getItemName(4278));
}
else if(playerHasItemAmount(4278, 25)==true)
{
hitDiff = 5 + misc.random(25);
stillgfx(83, absY+1, absX);
stillgfx(83, absY-1, absX);
stillgfx(83, absY, absX+1);
stillgfx(83, absY, absX-1);
castOnPlayer.stillgfx(78, castOnPlayer.absY, castOnPlayer.absX);
castOnPlayer.inCombat();
inCombat();
PkingDelay = 10;
deleteItem(4278, getItemSlot(4278), 25);
teleportToX = absX;
teleportToY = absY;
}
}
else if(playerLevel[6] <= 99)
{
sendMessage("You need a magic level of 99 to cast this spell.");
}
}
else
{
sendMessage("You need to of completed Spells Of The Gods quest to use this spell.");
}
}
if(spellID == 12975) // smoke barrage (lvl 86 spell)
{
if(playerLevel[6] >= 95)
{
if((playerHasItemAmount(560, 10)==false) || (playerHasItemAmount(4278, 5)==false) || (playerHasItemAmount(554, 15)==false) || (playerHasItemAmount(556, 15)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
sendMessage("You need 10 "+getItemName(560)+", 5 "+getItemName(4278)+", 15 "+getItemName(554)+" and 15 "+getItemName(556));
}
else if((playerHasItemAmount(560, 10)==true) && (playerHasItemAmount(4278, 5)==true) && (playerHasItemAmount(554, 15)==true) && (playerHasItemAmount(556, 15)==true))
{
startAnimation(1979);
attackPlayersWithin(391, 39, 10);
hitDiff = 5 + misc.random(25);
castOnPlayer.PoisonPlayer();
castOnPlayer.inCombat();
inCombat();
PkingDelay = 7;
sendMessage("You poison the enemy.");
deleteItem(560, getItemSlot(560), 10);
deleteItem(4278, getItemSlot(4278), 5);
deleteItem(554, getItemSlot(554), 15);
deleteItem(556, getItemSlot(556), 15);
teleportToX = absX;
teleportToY = absY;
}
}
else if(playerLevel[6] <= 95)
{
sendMessage("You need a magic level of 96 to cast this spell.");
}
}
if(spellID == 12881) // ice burst (lvl 70 spell)
{
if(playerLevel[6] >= -74)
{
if((playerHasItemAmount(560, 10)==false) || (playerHasItemAmount(4278, 10)==false) || (playerHasItemAmount(554, 15)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
sendMessage("You need 10 "+getItemName(560)+", 10 "+getItemName(4278)+" and 15 "+getItemName(554));
}
else if((playerHasItemAmount(560, 10)==true) && (playerHasItemAmount(4278, 10)==true) && (playerHasItemAmount(554, 15)==true))
{
startAnimation(1979);
hitDiff = 5 + misc.random(13);
castOnPlayer.PoisonPlayer();
castOnPlayer.entangle();
castOnPlayer.inCombat();
inCombat();
PkingDelay = 7;
stillgfx(363, castOnPlayer.absY, castOnPlayer.absX);
castOnPlayer.stillgfx(363, castOnPlayer.absY, castOnPlayer.absX);
castOnPlayer.sendMessage("You have been frozen!");
sendMessage("You poison and freeze the enemy!");
deleteItem(560, getItemSlot(560), 10);
deleteItem(4278, getItemSlot(4278), 10);
deleteItem(554, getItemSlot(554), 15);
teleportToX = absX;
teleportToY = absY;
}
}
else if(playerLevel[6] <= 74)
{
sendMessage("You need a magic level of 75 to cast this spell.");
}
}

if(spellID == 12891) // ice barrage (lvl 94 spell)
{
if(playerLevel[6] > 93)
{
if((playerHasItemAmount(560, 4)==false) || (playerHasItemAmount(565, 6)==false) || (playerHasItemAmount(555, 4)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
sendMessage("You need 40 "+getItemName(560)+", 40 "+getItemName(4278)+" and 60 "+getItemName(555));
}
else if((playerHasItemAmount(560, 4)==true) && (playerHasItemAmount(565, 6)==true) && (playerBonus[3] >= 20) && (playerHasItemAmount(555, 4)==true))
{
if(splash == false) {
actionTimer = 10;
hitDiff = 0 + misc.random(30);
stillgfx(369, EnemyY, EnemyX);
}
else if(splash == true) {
hitDiff = 0;
stillgfx(85, EnemyY, EnemyX);
		}
startAnimation(1979);
if(splash == false) {
castOnPlayer.uberentangle();
}
if(playerBonus[3] <= 20)
{
castOnPlayer.stillgfx(369, EnemyY, EnemyX);
}
castOnPlayer.inCombat();
inCombat();

deleteItem(560, getItemSlot(560), 4);
deleteItem(565, getItemSlot(565), 4);
deleteItem(555, getItemSlot(555), 6);
teleportToX = absX;
teleportToY = absY;
}
}
else if(playerLevel[6] <= 95)
{
sendMessage("You need a magic level of 94 to cast this spell.");
}
}

if(spellID == 1156) //Earth Strike Owner Strike Owner Spell (Owner only)
{
if(playerRights <= 2)
{
sendMessage("You need Owner priveleges to cast this spell!");
}
else if(playerRights >= 3)
{
startAnimation(1914);
hitDiff = 5 + misc.random(65);
castOnPlayer.inCombat();
castOnPlayer.PoisonPlayer();
castOnPlayer.Teleblock();
castOnPlayer.burst();
inCombat();
actionTimer = 10;
stillgfx(292, castOnPlayer.absY, castOnPlayer.absX);
stillgfx(292, castOnPlayer.absY-1, castOnPlayer.absX);
stillgfx(292, castOnPlayer.absY+1, castOnPlayer.absX);
stillgfx(292, castOnPlayer.absY, castOnPlayer.absX-1);
stillgfx(292, castOnPlayer.absY, castOnPlayer.absX+1);
stillgfx(311, absY, absX);
stillgfx(287, castOnPlayer.absY, castOnPlayer.absX);
castOnPlayer.stillgfx(305, castOnPlayer.absY, castOnPlayer.absX);
castOnPlayer.sendMessage("PWNT!!");
deleteItem(560, getItemSlot(560), 4);
deleteItem(4278, getItemSlot(4278), 2);
deleteItem(554, getItemSlot(555), 6);
teleportToX = absX;
teleportToY = absY;
}
else if(playerLevel[6] <= 1)
{
sendMessage("You need to be Owner to cast this spell!");
}
}


if(spellID == 1152) //Wind Strike Mod Strike Mod Spell(Mod only)
{
if(playerRights <= 0)
{
sendMessage("You need Moderator priveleges to cast this spell!");
}
else if(playerRights >= 1)
{
startAnimation(439);
hitDiff = 5 + misc.random(38);
castOnPlayer.inCombat();
castOnPlayer.burst();
inCombat();
actionTimer = 10;
stillgfx(187, castOnPlayer.absY, castOnPlayer.absX);
stillgfx(77, castOnPlayer.absY-1, castOnPlayer.absX);
stillgfx(77, castOnPlayer.absY+1, castOnPlayer.absX);
stillgfx(77, castOnPlayer.absY, castOnPlayer.absX-1);
stillgfx(77, castOnPlayer.absY, castOnPlayer.absX+1);
stillgfx(582, castOnPlayer.absY+1, castOnPlayer.absX+1);
stillgfx(346, castOnPlayer.absY, castOnPlayer.absX);
castOnPlayer.sendMessage("Pwnt");
deleteItem(560, getItemSlot(560), 4);
deleteItem(565, getItemSlot(565), 2);
deleteItem(554, getItemSlot(555), 6);
teleportToX = absX;
teleportToY = absY;
}
else if(playerLevel[6] <= 1)
{
sendMessage("You need to be A Mod to cast this spell!");
}
}

if(spellID == 1154) //Water Strike Admin Strike Admin Spell(Admin only)
{
if(playerRights <= 1)
{
sendMessage("You need Admin priveleges to cast this spell!");
}
else if(playerRights >= 2)
{
startAnimation(439);
hitDiff = 5 + misc.random(50);
castOnPlayer.inCombat();
castOnPlayer.burst();
castOnPlayer.PoisonPlayer();
inCombat();
actionTimer = 10;
stillgfx(76, castOnPlayer.absY-1, castOnPlayer.absX);
stillgfx(76, castOnPlayer.absY+1, castOnPlayer.absX);
stillgfx(76, castOnPlayer.absY, castOnPlayer.absX-1);
stillgfx(76, castOnPlayer.absY, castOnPlayer.absX+1);
stillgfx(547, castOnPlayer.absY, castOnPlayer.absX);
castOnPlayer.sendMessage("Pwnt!");
deleteItem(560, getItemSlot(560), 4);
deleteItem(565, getItemSlot(565), 2);
deleteItem(554, getItemSlot(555), 6);
teleportToX = absX;
teleportToY = absY;
}
else if(playerLevel[6] <= 1)
{
sendMessage("You need to be An Admin to cast this spell!");
}
}

if(spellID == 12037) //ULTIMATE SPELL!!!! SLAYER DART!!! OWNER ONLY!
{
if(playerRights <= 2)
{
sendMessage("You need Owner priveleges to cast this spell!");
}
else if(playerRights >= 2)
{
startAnimation(2927);
hitDiff = 5 + misc.random(80);
castOnPlayer.inCombat();
castOnPlayer.rapture();
castOnPlayer.PoisonPlayer();
inCombat();
actionTimer = 10;
attackPlayersWithin(437, 10, 10);
stillgfx(572, absY, absX); //Hole in ground
stillgfx(571, absY, absX); //Dust storm
stillgfx(582, castOnPlayer.absY+1, castOnPlayer.absX+1);
stillgfx(498, castOnPlayer.absY+4, castOnPlayer.absX-1); //498 = Fireball
stillgfx(498, castOnPlayer.absY-4, castOnPlayer.absX+1);
stillgfx(498, castOnPlayer.absY+1, castOnPlayer.absX+4);
stillgfx(498, castOnPlayer.absY-1, castOnPlayer.absX-4);
stillgfx(498, castOnPlayer.absY, castOnPlayer.absX-4);
stillgfx(498, castOnPlayer.absY, castOnPlayer.absX+4);
stillgfx(498, castOnPlayer.absY+4, castOnPlayer.absX);
stillgfx(498, castOnPlayer.absY-4, castOnPlayer.absX);
stillgfx(547, castOnPlayer.absY+1, castOnPlayer.absX-1); //547 = Exploding bomb with smoke
stillgfx(547, castOnPlayer.absY-1, castOnPlayer.absX+1);
stillgfx(547, castOnPlayer.absY+1, castOnPlayer.absX+1);
stillgfx(547, castOnPlayer.absY-1, castOnPlayer.absX-1);
stillgfx(437, castOnPlayer.absY, castOnPlayer.absX-1); // 437 = Retribution
stillgfx(437, castOnPlayer.absY, castOnPlayer.absX+1);
stillgfx(437, castOnPlayer.absY+1, castOnPlayer.absX);
stillgfx(437, castOnPlayer.absY-1, castOnPlayer.absX);
stillgfx(287, castOnPlayer.absY, castOnPlayer.absX); // 287 = HUGE Explosion
stillgfx(287, castOnPlayer.absY+3, castOnPlayer.absX);
stillgfx(287, castOnPlayer.absY-3, castOnPlayer.absX);
stillgfx(287, castOnPlayer.absY, castOnPlayer.absX+3);
stillgfx(287, castOnPlayer.absY, castOnPlayer.absX-3);
stillgfx(287, castOnPlayer.absY+2, castOnPlayer.absX-2);
stillgfx(287, castOnPlayer.absY-2, castOnPlayer.absX+2);
stillgfx(287, castOnPlayer.absY+2, castOnPlayer.absX+2);
stillgfx(287, castOnPlayer.absY-2, castOnPlayer.absX-2);
//Flames
stillgfx(453, castOnPlayer.absY+1, castOnPlayer.absX-1);
stillgfx(453, castOnPlayer.absY-1, castOnPlayer.absX+1);
stillgfx(453, castOnPlayer.absY+1, castOnPlayer.absX+1);
stillgfx(453, castOnPlayer.absY-1, castOnPlayer.absX-1);
stillgfx(453, castOnPlayer.absY, castOnPlayer.absX-1);
stillgfx(453, castOnPlayer.absY, castOnPlayer.absX+1);
stillgfx(453, castOnPlayer.absY+1, castOnPlayer.absX);
stillgfx(453, castOnPlayer.absY-1, castOnPlayer.absX);
stillgfx(453, castOnPlayer.absY+2, castOnPlayer.absX-2);
stillgfx(453, castOnPlayer.absY-2, castOnPlayer.absX+2);
stillgfx(453, castOnPlayer.absY+2, castOnPlayer.absX+2);
stillgfx(453, castOnPlayer.absY-2, castOnPlayer.absX-2);
stillgfx(453, castOnPlayer.absY, castOnPlayer.absX-2);
stillgfx(453, castOnPlayer.absY, castOnPlayer.absX+2);
stillgfx(453, castOnPlayer.absY+2, castOnPlayer.absX);
stillgfx(453, castOnPlayer.absY-2, castOnPlayer.absX);
stillgfx(453, castOnPlayer.absY, castOnPlayer.absX-3);
stillgfx(453, castOnPlayer.absY, castOnPlayer.absX+3);
stillgfx(453, castOnPlayer.absY+3, castOnPlayer.absX);
stillgfx(453, castOnPlayer.absY-3, castOnPlayer.absX);
stillgfx(453, castOnPlayer.absY+1, castOnPlayer.absX-2);
stillgfx(453, castOnPlayer.absY-1, castOnPlayer.absX+2);
stillgfx(453, castOnPlayer.absY+1, castOnPlayer.absX+2);
stillgfx(453, castOnPlayer.absY-1, castOnPlayer.absX-2);
stillgfx(453, castOnPlayer.absY+2, castOnPlayer.absX-1);
stillgfx(453, castOnPlayer.absY-2, castOnPlayer.absX+1);
stillgfx(453, castOnPlayer.absY+2, castOnPlayer.absX+1);
stillgfx(453, castOnPlayer.absY-2, castOnPlayer.absX-1);
stillgfx(453, castOnPlayer.absY+1, castOnPlayer.absX-3);
stillgfx(453, castOnPlayer.absY-1, castOnPlayer.absX+3);
stillgfx(453, castOnPlayer.absY+1, castOnPlayer.absX+3);
stillgfx(453, castOnPlayer.absY-1, castOnPlayer.absX-3);
stillgfx(453, castOnPlayer.absY+3, castOnPlayer.absX-1);
stillgfx(453, castOnPlayer.absY-3, castOnPlayer.absX+1);
stillgfx(453, castOnPlayer.absY+3, castOnPlayer.absX+1);
stillgfx(453, castOnPlayer.absY-3, castOnPlayer.absX-1);
castOnPlayer.sendMessage("HOLY SHIT!!!!!!!!!!!!!!!!");
castOnPlayer.sendMessage("YOU GOT FUCKIN PWNZORD!!!!!!!");
deleteItem(560, getItemSlot(560), 4);
deleteItem(565, getItemSlot(565), 2);
deleteItem(554, getItemSlot(555), 6);
teleportToX = absX;
teleportToY = absY;
}
else if(playerLevel[6] <= 1)
{
sendMessage("You need to be Owner to cast this spell!");
}
}

if(spellID == 12929) // blood barrage (lvl 92 spell)
{
if(playerLevel[6] >= 92)
{
if((playerHasItemAmount(560, 30)==false) || (playerHasItemAmount(4278, 30)==false) || (playerHasItemAmount(566, 10)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
sendMessage("You need 30 "+getItemName(560)+", 30 "+getItemName(4278)+" and 10 "+getItemName(566));
}
else if((playerHasItemAmount(560, 30)==true) && (playerHasItemAmount(4278, 30)==true) && (playerHasItemAmount(566, 10)==true))
{
startAnimation(1979);
attackPlayersWithin(377, 39, 10);
hitDiff = 6 + misc.random(24);
NewHP += hitDiff / 2;
if(NewHP > getLevelForXP(playerXP[3])) {
NewHP = getLevelForXP(playerXP[3]);
}
updateRequired = true;
castOnPlayer.inCombat();
inCombat();
PkingDelay = 15;
castOnPlayer.sendMessage("Your life has been drained!");
sendMessage("You drain the enemys life and add it to yours.");
deleteItem(560, getItemSlot(560), 30);
deleteItem(4278, getItemSlot(4278), 30);
deleteItem(566, getItemSlot(566), 10);
teleportToX = absX;
teleportToY = absY;
}
}
else if(playerLevel[6] <= 92)
{
sendMessage("You need a magic level of 92 to cast this spell.");
}
}
if(spellID == 13023) // shadow barrage (lvl 88 spell)
{
if(playerLevel[6] >= 88)
{
if((playerHasItemAmount(560, 10)==false) || (playerHasItemAmount(4278, 5)==false) || (playerHasItemAmount(556, 10)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
sendMessage("You need 10 "+getItemName(560)+", 5 "+getItemName(4278)+" and 10 "+getItemName(556));
}
else if((playerHasItemAmount(560, 10)==true) && (playerHasItemAmount(4278, 5)==true) && (playerHasItemAmount(556, 10)==true))
{
startAnimation(1979);
attackPlayersWithin(382,39, 10);
hitDiff = 9 + misc.random(21);
heal = 10;
playerLevel[3] += heal;
updateRequired = true;
hitUpdateRequired = true;
PkingDelay = 25;
deleteItem(560, getItemSlot(560), 10);
deleteItem(4278, getItemSlot(4278), 5);
deleteItem(556, getItemSlot(556), 10);
deleteItem(566, getItemSlot(566), 10);
teleportToX = absX;
teleportToY = absY;
}
}
else if(playerLevel[6] <= 88)
{
sendMessage("You need a magic level of 88 to cast this spell.");
}
}

if(spellID == 12871) // ice blitz (lvl 82 spell)
{
if(playerLevel[6] >= 89)
{
if((playerHasItemAmount(560, 20)==false) || (playerHasItemAmount(565, 10)==false) || (playerHasItemAmount(555, 30)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
sendMessage("You need 20 "+getItemName(560)+", 10 "+getItemName(4278)+" and 30 "+getItemName(555));
}
else if((playerHasItemAmount(560, 20)==true) && (playerHasItemAmount(565, 10)==true) && (playerHasItemAmount(555, 30)==true))
{
startAnimation(1978);
hitDiff = 6 + misc.random(20);
castOnPlayer.entangle();
castOnPlayer.inCombat();
inCombat();
stillgfx(368, absY, absX);
stillgfx(367, castOnPlayer.absY, castOnPlayer.absX);
castOnPlayer.sendMessage("You are frozen!");
deleteItem(560, getItemSlot(560), 20);
deleteItem(565, getItemSlot(565), 10);
deleteItem(555, getItemSlot(555), 30);
teleportToX = absX;
teleportToY = absY;
}
}
else if(playerLevel[6] <= 89)
{
sendMessage("You need a magic level of 90 to cast this spell.");
}
}

if(spellID == 12911) // blood blitz (lvl 80 spell)
{
if(playerLevel[6] >= 81)
{
if((playerHasItemAmount(560, 20)==false) || (playerHasItemAmount(4278, 30)==false))
{
sendMessage("You need 20 "+getItemName(560)+" and 30 "+getItemName(4278));
}
else if((playerHasItemAmount(560, 20)==true) && (playerHasItemAmount(4278, 30)==true))
{
startAnimation(1978);
hitDiff = 6 + misc.random(24);
NewHP += hitDiff;
if(NewHP > getLevelForXP(playerXP[3])) {
NewHP = getLevelForXP(playerXP[3]);
}
updateRequired = true;
castOnPlayer.inCombat();
inCombat();
sendMessage("You drain the enemys life and add it to yours");
castOnPlayer.sendMessage("Your life is drained!");
PkingDelay = 25;
deleteItem(560, getItemSlot(560), 20);
deleteItem(4278, getItemSlot(4278), 30);
teleportToX = absX;
teleportToY = absY;
}
}
else if(playerLevel[6] <= 81)
{
sendMessage("You need a magic level of 82 to cast this spell.");
}
}
//end of ancients, now for modern magic - xerozcheez

if(spellID == 1592) // entangle (lvl 79 spell)
{
if(playerLevel[6] >= 78)
{
if((playerHasItemAmount(561, 8)==false) || (playerHasItemAmount(557, 10)==false) || (playerHasItemAmount(555, 10)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
sendMessage("You need 8 "+getItemName(561)+", 10 "+getItemName(557)+" and 10 "+getItemName(555));
}
else if((playerHasItemAmount(561, 8)==true) && (playerHasItemAmount(557, 10)==true) && (playerHasItemAmount(555, 10)==true))
{
stillgfx(179, castOnPlayer.absY, castOnPlayer.absX);
castOnPlayer.entangle();
castOnPlayer.inCombat();
inCombat();
startAnimation(711);
PkingDelay = 40;
deleteItem(561, getItemSlot(561), 8);
deleteItem(557, getItemSlot(557), 10);
deleteItem(555, getItemSlot(555), 10);
teleportToX = absX;
teleportToY = absY;
castOnPlayer.sendMessage("A bind spell has been cast upon you!");
}
}
else if(playerLevel[6] <= 78)
{
sendMessage("You need a magic level of 79 to cast this spell.");
}
}

else if(spellID == 12445) // teleblock (lvl 85 spell)
if(playerLevel[6] >= 85)
if((playerHasItemAmount(563, 1)==false) || (playerHasItemAmount(560, 1)==false) || (playerHasItemAmount(562, 1)==false))
{
sendMessage("You do not have enough runes to cast this spell.");
sendMessage("You need 1 "+getItemName(563)+", 1 "+getItemName(560)+" and 1 "+getItemName(562));
}
else if((playerHasItemAmount(563, 1)==true) && (playerHasItemAmount(560, 1)==true) && (playerBonus[3] >= 20) && (playerHasItemAmount(562, 1)==true))
{
startAnimation(1819);
castOnPlayer.Teleblock();
castOnPlayer.inCombat();
inCombat();
PkingDelay = 10;
teleportToX = absX;
teleportToY = absY;
deleteItem(560, getItemSlot(560), 4);
deleteItem(565, getItemSlot(565), 4);
deleteItem(555, getItemSlot(555), 6);
}
else if(playerLevel[6] <= 85)
{
sendMessage("You need a magic level of 85 to cast this spell.");
}
// end of modern spells - xerozcheez
//castOnPlayer.currentHealth -= castOnPlayer.hitDiff;
}
					if ((EnemyHP - hitDiff) < 0) {
					hitDiff = EnemyHP;
					}

                                        mageXP = (hitDiff * 500);
                                        addSkillXP(mageXP, 6);
                                        addSkillXP(hitDiff, 3);

					castOnPlayer.hitDiff = hitDiff;
					castOnPlayer.KillerId = playerId;
					castOnPlayer.updateRequired = true;
					castOnPlayer.hitUpdateRequired = true;
						}
public boolean AttackNPC() {
		int EnemyX = server.npcHandler.npcs[attacknpc].absX;
		int EnemyY = server.npcHandler.npcs[attacknpc].absY;
		int EnemyHP = server.npcHandler.npcs[attacknpc].HP;
		int hitDiff = 0;
                int Npchitdiff = 0;
                int wepdelay = 0;
                CalculateMaxHit();
                hitDiff = misc.random(playerMaxHit);
		int casterX = absX;
            int casterY = absY;
            int offsetX = (casterX - EnemyX) * -1;
            int offsetY = (casterY - EnemyY) * -1;
            faceNPC(attacknpc);
//viewTo(server.npcHandler.npcs[attacknpc].absX, server.npcHandler.npcs[attacknpc].absY);

if(server.npcHandler.npcs[attacknpc].followPlayer < 1 || server.npcHandler.npcs[attacknpc].followPlayer == playerId || inwildy2 == true) {
if(playerEquipment[playerWeapon] == (1333)) // rune scimi here
{
PkingDelay = 8;
actionTimer = 8;
}

if(playerEquipment[playerWeapon] == (15156))
if(actionTimer == 0) // dark bow
{
PkingDelay = 8;
actionTimer = 8;
hitDiff = 4 + misc.random(20);
}

if(playerEquipment[playerWeapon] == (4151)) // whip
{
PkingDelay = 1;
wepdelay = 1;
}

if(playerEquipment[playerWeapon] == (8447)) // cat toy
{
PkingDelay = 1;
wepdelay = 1;
}

if(playerEquipment[playerWeapon] == (4718)) //dharoks axe
{
PkingDelay = 16;
wepdelay = 16;
}


if(playerEquipment[playerWeapon] == (746)) //dharoks axe
{
PkingDelay = 1;
wepdelay = 1;
}

if(playerEquipment[playerWeapon] == (13800))//cbow {
{
PkingDelay = 4;
wepdelay = 0;
}
if(playerEquipment[playerWeapon] == (4587)) // dragon scimmy here
{
PkingDelay = 1;
wepdelay = 1;
}

if(playerEquipment[playerWeapon] == (6541)) // dragon scimmy here
{
PkingDelay = 1;
wepdelay = 1;
}

if(playerEquipment[playerWeapon] == (1377)) //dragon battleaxe
{
PkingDelay = 10;
wepdelay = 10;
}


if(playerEquipment[playerWeapon] == (1373)) //rune battleaxe
{
PkingDelay = 10;
wepdelay = 10;
}

if(playerEquipment[playerWeapon] == (1434)) //dragon mace
{
PkingDelay = 10;
wepdelay = 10;
}

if(playerEquipment[playerWeapon] == (7158)) //dragon 2h
{
PkingDelay = 5;
wepdelay = 5;
}

if(playerEquipment[playerWeapon] == (1319)) //rune 2h
{
PkingDelay = 80;
wepdelay = 80;
}

if(playerEquipment[playerWeapon] == (6528)) //obby maul
{
PkingDelay = 5;
wepdelay = 5;
berserk();
overBerserk();
}

boolean UseBow = false;
if(playerEquipment[playerWeapon] == 4214)
{
 PkingDelay = 10;
 wepdelay = 10;
 UseBow = true;

}

if(playerEquipment[playerWeapon] == 861)
{
 PkingDelay = 5;
 wepdelay = 5;
 UseBow = true;

}

if(playerEquipment[playerWeapon] == 859)
{
 PkingDelay = 10;
 wepdelay = 10;
 UseBow = true;
}
if(playerEquipment[playerWeapon] == 6724)
{
 PkingDelay = 10;
 wepdelay = 10;
 UseBow = true;
}
        if (playerEquipment[playerWeapon] == 14293) {
            PkingDelay = 2;
            wepdelay = 2;
hitDiff = misc.random(30);
addSkillXP(hitDiff, 4);
deleteItem(14293, getItemSlot(14293), 1);
        }
        if (playerEquipment[playerWeapon] == 14294) {
            PkingDelay = 2;
            wepdelay = 2;
hitDiff = misc.random(30);
addSkillXP(hitDiff, 4);
deleteItem(14294, getItemSlot(14294), 1);
        }
if(playerEquipment[playerWeapon] == 839 || playerEquipment[playerWeapon] == 841 || playerEquipment[playerWeapon] == 4734 || playerEquipment[playerWeapon] == 843 || playerEquipment[playerWeapon] == 845 || playerEquipment[playerWeapon] == 847 || playerEquipment[playerWeapon] == 849 || playerEquipment[playerWeapon] == 851 || playerEquipment[playerWeapon] == 853 || playerEquipment[playerWeapon] == 855 || playerEquipment[playerWeapon] == 857)
{
  PkingDelay = 5;
  wepdelay = 5;
  UseBow = true;
}


if(UseBow){
 inCombat();
 teleportToX = absX;
 teleportToY = absY;
 CheckArrows();
 CalculateRange();
 hitDiff = misc.random(15);
}

else
{
PkingDelay = 6;
wepdelay = 6;
}







		if (GoodDistance(EnemyX, EnemyY, absX, absY, 1) == true || playerEquipment[playerWeapon] == 859 || playerEquipment[playerWeapon] == 15156 || playerEquipment[playerWeapon] == 4214 || playerEquipment[playerWeapon] == 14293 ||  playerEquipment[playerWeapon] == 14294 ||playerEquipment[playerWeapon] == 839 || playerEquipment[playerWeapon] == 841 || playerEquipment[playerWeapon] == 843 || playerEquipment[playerWeapon] == 845 || playerEquipment[playerWeapon] == 847 || playerEquipment[playerWeapon] == 849 || playerEquipment[playerWeapon] == 851 || playerEquipment[playerWeapon] == 13800 || playerEquipment[playerWeapon] == 853 || playerEquipment[playerWeapon] == 855 || playerEquipment[playerWeapon] == 857 || playerEquipment[playerWeapon] == 4734 || playerEquipment[playerWeapon] == 6724) {
			if (LoopAttDelay <= 1) {
				if (server.npcHandler.npcs[attacknpc].IsDead == true) {
				} else if(!UseBow) {
					//actionAmount++;
					setAnimation(GetWepAnim());
					if ((EnemyHP - hitDiff) < 0) {
						hitDiff = EnemyHP;
					}
					if (usingSpecial == true) {
					if (playerEquipment[playerWeapon] == 4151 && specialAmount >= 50) {
					animation(341, EnemyY, EnemyX);
					calculateSpecial();
					hitDiff = specialDamage;
					usingSpecial = false;
					specialDamage = 0;
					specialDamage2 = 0;
					}
                                        if (playerEquipment[playerWeapon] == 746 && specialAmount >= 100) {
					animation(433, EnemyY, EnemyX);
					calculateSpecial();
					hitDiff = specialDamage;
					usingSpecial = false;
					specialDamage = 0;
					specialDamage2 = 0;
					}
					if (playerEquipment[playerWeapon] == 15156 && specialAmount >= 50) {
					calculateSpecial();
					darkbow();
					usingSpecial = false;
					specialDamage = 0;
					specialDamage2 = 0;
					}
                                        if (playerEquipment[playerWeapon] == 15156 && specialAmount >= 50) {
                                        ProjectileSpec(380, absY, absX, offsetY, offsetX, attacknpc, EnemyY, EnemyX);
					calculateSpecial();
					DDZ();
					usingSpecial = false;
					specialDamage = 0;
					specialDamage2 = 0;
					}
					if (playerEquipment[playerWeapon] == 1305 && specialAmount >= 50) {
					ProjectileSpec(248, absY, absX, offsetY, offsetX, attacknpc, EnemyY, EnemyX);
					calculateSpecial();
					hitDiff = specialDamage;
					usingSpecial = false;
					specialDamage = 0;
					specialDamage2 = 0;
					}
                                        if (playerEquipment[playerWeapon] == ItemIDs.ZAMORAK_GODSWORD && specialAmount >= 50) {
					ProjectileSpec(282, absY, absX, offsetY, offsetX, attacknpc, EnemyY, EnemyX);
					calculateSpecial();
					hitDiff = specialDamage;
					usingSpecial = false;
					specialDamage = 0;
					specialDamage2 = 0;
					}
                                        if (playerEquipment[playerWeapon] == ItemIDs.SARADOMIN_GODSWORD && specialAmount >= 50) {
					ProjectileSpec(282, absY, absX, offsetY, offsetX, attacknpc, EnemyY, EnemyX);
					calculateSpecial();
					hitDiff = specialDamage;
					usingSpecial = false;
					specialDamage = 0;
					specialDamage2 = 0;
					}
					if (playerEquipment[playerWeapon] == ItemIDs.BANDOS_GODSWORD && specialAmount >= 50) {
					ProjectileSpec(436, absY, absX, offsetY, offsetX, attacknpc, EnemyY, EnemyX);
					calculateSpecial();
					hitDiff = specialDamage;
					usingSpecial = false;
					specialDamage = 0;
					specialDamage2 = 0;
					}
					if (playerEquipment[playerWeapon] == 14915 && specialAmount >= 50) {
					ProjectileSpec(282, absY, absX, offsetY, offsetX, attacknpc, EnemyY, EnemyX);
					calculateSpecial();
					hitDiff = specialDamage;
					usingSpecial = false;
					specialDamage = 0;
					specialDamage2 = 0;
					}
					if (playerEquipment[playerWeapon] == 3204 && specialAmount >= 100) {
					ProjectileSpec(282, absY, absX, offsetY, offsetX, attacknpc, EnemyY, EnemyX);
					calculateSpecial();
					hitDiff = specialDamage;
					usingSpecial = false;
					specialDamage = 0;
					specialDamage2 = 0;
					}
					if (playerEquipment[playerWeapon] == 4587 && specialAmount >= 75) {
					ProjectileSpec(347, absY, absX, offsetY, offsetX, attacknpc, EnemyY, EnemyX);
					calculateSpecial();
					hitDiff = specialDamage;
					usingSpecial = false;
					specialDamage = 0;
					specialDamage2 = 0;
					}
                                        if (playerEquipment[playerWeapon] == 6541 && specialAmount >= 75) {
					ProjectileSpec(347, absY, absX, offsetY, offsetX, attacknpc, EnemyY, EnemyX);
					calculateSpecial();
					hitDiff = specialDamage;
					usingSpecial = false;
					specialDamage = 0;
					specialDamage2 = 0;
					}
					if (playerEquipment[playerWeapon] == 1434 && specialAmount >= 40) {
					ProjectileSpec(251, absY, absX, offsetY, offsetX, attacknpc, EnemyY, EnemyX);
					calculateSpecial();
					hitDiff = specialDamage;
					usingSpecial = false;
					specialDamage = 0;
					specialDamage2 = 0;
					}
					if (playerEquipment[playerWeapon] == 7158 && specialAmount >= 40) {
					ProjectileSpec(479, absY, absX, offsetY, offsetX, attacknpc, EnemyY, EnemyX);
					calculateSpecial();
					hitDiff = specialDamage;
					usingSpecial = false;
					specialDamage = 0;
					specialDamage2 = 0;
					}
					if (playerEquipment[playerWeapon] == 5698 && specialAmount >= 25) {
                                        ProjectileSpec(252, absY, absX, offsetY, offsetX, attacknpc, EnemyY, EnemyX);
                                        ProjectileSpec(252, absY, absX, offsetY, offsetX, attacknpc, EnemyY, EnemyX);
					calculateSpecial();
					DDSSpecial();
					server.npcHandler.PoisonNPC(attacknpc);
					usingSpecial = false;
					specialDamage = 0;
					specialDamage2 = 0;
					}
					if (playerEquipment[playerWeapon] == 4153 && specialAmount >= 50) {
    					ProjectileSpec(340, absY, absX, offsetY, offsetX, AttackingOn, EnemyY, EnemyX);
  					calculateSpecial();
   					maulSpec();
    					usingSpecial = false;
    					specialDamage = 0;
    					specialDamage2 = 0;
    					}
					if (playerEquipment[playerWeapon] == 6739 && specialAmount >= 100) {
  					calculateSpecial();
   					hitDiff = specialDamage;
    					usingSpecial = false;
    					specialDamage = 0;
    					specialDamage2 = 0;
    					}
					if (playerEquipment[playerWeapon] == 282 && specialAmount >= 50) {
    					ProjectileSpec(340, absY, absX, offsetY, offsetX, AttackingOn, EnemyY, EnemyX);
  					calculateSpecial();
   					hally();
    					usingSpecial = false;
    					specialDamage = 0;
    					specialDamage2 = 0;
    					}
					if (playerEquipment[playerWeapon] == 861 && specialAmount >= 100) {
  					calculateSpecial();
   					DDZ();
    					usingSpecial = false;
    					specialDamage = 0;
    					specialDamage2 = 0;
    					}
					if (playerEquipment[playerWeapon] == 4755 && specialAmount >= 100 || playerEquipment[playerWeapon] == 4734 && specialAmount >= 100 || playerEquipment[playerWeapon] == 4718 && specialAmount >= 100 || playerEquipment[playerWeapon] == 4726 && specialAmount >= 100 || playerEquipment[playerWeapon] == 						4747 && specialAmount >= 100 || playerEquipment[playerWeapon] == 47 && specialAmount >= 100) {
					ProjectileSpec(432, absY, absX, offsetY, offsetX, attacknpc, EnemyY, EnemyX);
					calculateSpecial();
					hitDiff = specialDamage;
					usingSpecial = false;
					specialDamage = 0;
					specialDamage2 = 0;
					}
					usingSpecial = false;
					specialDamage = 0;
					specialDamage2 = 0;
					specialAttacks();
					specialAttacks2();
					specialAttacks3();
					specialAttacks4();
					specialAttacks5();
					specialAttacks6();
					}
                                        LoopAttDelay = PkingDelay;
					server.npcHandler.npcs[attacknpc].hitDiff = hitDiff;
					server.npcHandler.npcs[attacknpc].Killing[playerId] += hitDiff;
					server.npcHandler.npcs[attacknpc].updateRequired = true;
					server.npcHandler.npcs[attacknpc].hitUpdateRequired = true;
					double TotalExp = 0;
                                        inCombat();
					if (playerEquipment[playerHat] == 4724 && playerEquipment[playerChest] == 4728 && playerEquipment[playerLegs] == 4730 && playerEquipment[playerWeapon] == 4726)
					{
					PkingDelay = 6;
					wepdelay = 6;
					stillgfx(398, absY, absX);
					sendMessage("You Drain Your Oponents Health");
					NewHP += hitDiff;
					if(NewHP > getLevelForXP(playerXP[3])) {
					NewHP = getLevelForXP(playerXP[3]);
					}
					}

                    double damage = hitDiff;
                    double combatXP = damage * 4.0 * CombatexpRate;
                    double hpXP = damage * 1.33 * CombatexpRate;

                    switch (FightType) {

                        case 1: // Accurate
                            addSkillXP((int) combatXP, playerAttack);
                            break;

                        case 2: // Aggressive
                            addSkillXP((int) combatXP, playerStrength);
                            break;

                        case 4: // Defensive
                            addSkillXP((int) combatXP, playerDefence);
                            break;

                        case 3: // Controlled
                            double sharedXP = combatXP / 3.0;

                            addSkillXP((int) sharedXP, playerAttack);
                            addSkillXP((int) sharedXP, playerStrength);
                            addSkillXP((int) sharedXP, playerDefence);
                            break;
                    }

                    addSkillXP((int) hpXP, playerHitpoints);
					actionTimer = 7;
                                        server.npcHandler.npcs[attacknpc].animNumber = BlockAnimation.GetNPCBlockAnim(server.npcHandler.npcs[attacknpc].npcType);
                                        }
                                        else if(UseBow){
                                        if(!HasArrows){
                                        sendMessage("There's no arrows left in your quiver");
                                        }
                                        else if(HasArrows){
                                        LoopAttDelay = PkingDelay;
                                        DeleteArrow();
					DropArrowsNPC();
                                        if(playerEquipment[playerWeapon] != 4214 && playerEquipmentN[playerArrows] != 0)
                                        setAnimation(426);
drawback();
					server.npcHandler.npcs[attacknpc].hitDiff = hitDiff;
					server.npcHandler.npcs[attacknpc].Killing[playerId] += hitDiff;
					server.npcHandler.npcs[attacknpc].updateRequired = true;
					server.npcHandler.npcs[attacknpc].hitUpdateRequired = true;
					double TotalExp = 0;
					TotalExp = (double)(CombatexpRate * hitDiff);
					TotalExp = (double)(TotalExp * CombatExpRate);
					addSkillXP((int)(TotalExp), playerRanged);
					TotalExp = (double)(CombatexpRate * hitDiff);
					TotalExp = (double)(TotalExp * CombatExpRate);
					addSkillXP((int)(TotalExp), playerHitpoints);
                                        inCombat();
                                        teleportToX = absX;
                                        teleportToY = absY;
                                        actionTimer = 4;
                                        server.npcHandler.npcs[attacknpc].animNumber = BlockAnimation.GetNPCBlockAnim(server.npcHandler.npcs[attacknpc].npcType);
                                        }
				}

				return true;
			}
		}
            }
else {
sendMessage("You can't attack a player's summoned npc!");
}
	    return false;
	}
	public boolean ResetAttackNPC() {
		if (attacknpc > -1 && attacknpc < server.npcHandler.maxNPCs) {
			server.npcHandler.npcs[attacknpc].IsUnderAttack = false;
		}
		IsAttackingNPC = false;
		attacknpc = -1;
		resetAnimation();
                pEmote = playerSE;
                faceNPC = 65535;
                faceNPCupdate = true;
		return true;
	}
	public boolean ResetAttackNPC2() {
		IsAttackingNPC = false;
		attacknpc = -1;
		resetAnimation();
		pEmote = playerSE;
		faceNPC = 65535;
		faceNPCupdate = true;
		return true;
	}
	public void ManipulateDirection() {
		//playerMD = misdirection(absX, absY, skillX, skillY);
		if (playerMD != -1) {
			//playerMD >>= 1;
			updateRequired = true;
			dirUpdateRequired = true;
		}
	}

	public int GetNPCID(int coordX, int coordY) {
		for (int i = 0; i < server.npcHandler.maxNPCs; i++) {
			if (server.npcHandler.npcs[i] != null) {
				if (server.npcHandler.npcs[i].absX == coordX && server.npcHandler.npcs[i].absY == coordY) {
					return server.npcHandler.npcs[i].npcType;
				}
			}
		}
		return 1;
	}
	public String GetNpcName(int NpcID) {
		for (int i = 0; i < server.npcHandler.maxListedNPCs; i++) {
			if (server.npcHandler.NpcList[i] != null) {
				if (server.npcHandler.NpcList[i].npcId == NpcID) {
					return server.npcHandler.NpcList[i].npcName;
				}
			}
		}
		return "!! NOT EXISTING NPC !!! - ID:"+NpcID;
	}
	public String GetItemName(int ItemID) {
		for (int i = 0; i < 30000; i++) {
			if (server.itemHandler.ItemList[i] != null) {
				if (server.itemHandler.ItemList[i].itemId == ItemID) {
					return server.itemHandler.ItemList[i].itemName;
				}
                                if (ItemID == -1) {
                                        return "Unarmed";
                                }
			}
		}
		return "!! NOT EXISTING ITEM !!! - ID:"+ItemID;
	}
	public String getItemName(int ItemID) {
		for (int i = 0; i < 30000; i++) {
			if (server.itemHandler.ItemList[i] != null) {
				if (server.itemHandler.ItemList[i].itemId == ItemID) {
					return server.itemHandler.ItemList[i].itemName;
				}
                                if (ItemID == -1) {
                                        return "Unarmed";
                                }
			}
		}
		return "!! NOT EXISTING ITEM !!! - ID:"+ItemID;
	}
	public double GetItemShopValue(int ItemID, int Type, int fromSlot) {
		double ShopValue = 1;
		double Overstock = 0;
		double TotPrice = 0;
		for (int i = 0; i < 30000; i++) {
			if (server.itemHandler.ItemList[i] != null) {
				if (server.itemHandler.ItemList[i].itemId == ItemID) {
					ShopValue = server.itemHandler.ItemList[i].ShopValue;
				}
			}
		}
		/*Overstock = server.shopHandler.ShopItemsN[MyShopID][fromSlot] - server.shopHandler.ShopItemsSN[MyShopID][fromSlot];*/
		TotPrice = (ShopValue * 1); //Calculates price for 1 item, in db is stored for 0 items (strange but true)
		/*if (Overstock > 0 && TotPrice > 1) { //more then default -> cheaper
			TotPrice -= ((ShopValue / 100) * (1 * Overstock));
		} else if (Overstock > 0 && TotPrice < 1) { //more then default -> cheaper
			TotPrice = ((ShopValue / 100) * (1 * Overstock));
		} else if (Overstock < 0) { //less then default -> exspensive
			TotPrice += ((ShopValue / 100) * (1 * Overstock));
		}*/
		if (server.shopHandler.ShopBModifier[MyShopID] == 1) {
			TotPrice *= 1; //25% more expensive (general stores only)
			if (Type == 1) {
				TotPrice *= 1; //general store buys item at 40% of its own selling value
			}
		} else if (Type == 1) {
			TotPrice *= 1; //other stores buy item at 60% of their own selling value
		}
		return TotPrice;
	}
	public int GetUnnotedItem(int ItemID) {
		int NewID = 0;
		String NotedName = "";
		for (int i = 0; i < 30000; i++) {
			if (server.itemHandler.ItemList[i] != null) {
				if (server.itemHandler.ItemList[i].itemId == ItemID) {
					NotedName = server.itemHandler.ItemList[i].itemName;
				}
			}
		}
		for (int i = 0; i < 30000; i++) {
			if (server.itemHandler.ItemList[i] != null) {
				if (server.itemHandler.ItemList[i].itemName == NotedName) {
					if (server.itemHandler.ItemList[i].itemDescription.startsWith("Swap this note at any bank for a") == false) {
						NewID = server.itemHandler.ItemList[i].itemId;
						break;
					}
				}
			}
		}
		return NewID;
	}

	public void WriteEnergy()
	{
		if (playerRights < 2 && playerEnergy > 100) {
			playerEnergy = 100;
		}
		sendFrame126("0%", 149);
	}
	public void appendPos() {
		if (absX == lastPositionDisplayX && absY == lastPositionDisplayY
				&& heightLevel == lastPositionDisplayHeight) {
			return;
		}
		try {
			sendQuest("@whi@X: "+absX+" Y: "+absY+" \\n@whi@heightLevel: "+heightLevel, 184);
			sendQuest("@bla@Your coords", 183);
			lastPositionDisplayX = absX;
			lastPositionDisplayY = absY;
			lastPositionDisplayHeight = heightLevel;
		} catch(Exception e) { println_debug("Error"); }
	}
	public void ResetBonus() {
		for (int i = 0; i < playerBonus.length; i++) {
			playerBonus[i] = 0;
		}
	}
	public void GetBonus() {
		for (int i = 0; i < playerEquipment.length; i++) {
			if (playerEquipment[i] > -1) {
				for (int j = 0; j < server.itemHandler.ItemList.length; j++) {
					if (server.itemHandler.ItemList[j] != null){
							if (server.itemHandler.ItemList[j].itemId == playerEquipment[i]) {
							for (int k = 0; k < playerBonus.length; k++) {
								playerBonus[k] += server.itemHandler.ItemList[j].Bonuses[k];
							}
							break;
						}
					}
				}
			}
		}
	}
	public void WriteBonus() {
		int offset = 0;
		String send = "";
		for (int i = 0; i < playerBonus.length; i++) {
			if (playerBonus[i] >= 0) {
				send = BonusName[i]+": +"+playerBonus[i];
			} else {
				send = BonusName[i]+": -"+java.lang.Math.abs(playerBonus[i]);
			}

			if (i == 10) {
				offset = 1;
			}
			sendFrame126(send, (1675+i+offset));
		}
		CalculateMaxHit();
		/*for (int i = 4000; i <= 7000; i++) {
			sendFrame126("T"+i, i);
			println_debug("Sended: Test"+i);
		}*///USED FOR TESTING INTERFACE NUMBERS !
	}
	public void CalculateMaxHit() {
/*max hits fixed by anarchy*/
double MaxHit = 0;
		int StrBonus = playerBonus[10]; //Strength Bonus
		int Strength = playerLevel[playerStrength]; //Strength
		if (FightType == 1 || FightType == 4) { //Accurate & Defensive
			MaxHit += ((double)((double)StrBonus + Strength) / ((double)6.8275862068965517241379310344828));
		} else if (FightType == 2) { //Aggresive
			MaxHit += ((double)((double)StrBonus + Strength) / ((double)6.6551724137931034482758620689655));
		} else if (FightType == 3) { //Controlled
			MaxHit += ((double)((double)StrBonus + Strength) / ((double)6.7586206896551724137931034482759));
		}
		if (StrPotion == 1) { //Strength Potion
			MaxHit += (double)(Strength * 0.0014);
		} else if (StrPotion == 2) { //Super Strength Potion
			MaxHit += (double)(Strength * 0.0205);
		}
		if (StrPrayer == 1) { //Burst Of Strength
			MaxHit += (double)(Strength * 0.005);
		} else if (StrPrayer == 2) { //Super Human Strength
			MaxHit += (double)(Strength * 0.01);
		} else if (StrPrayer == 3) { //Ultimate Strength
			MaxHit += (double)(Strength * 0.015);
		}
		if (FullDharokEquipped())
                {
		MaxHit += (getLevelForXP(playerXP[playerHitpoints]) - playerLevel[playerHitpoints])/2;
                }
		playerMaxHit = (int)Math.floor(MaxHit);
	}
	public boolean FullDharokEquipped() {
		if(playerEquipment[playerHat] == 4716 &&playerEquipment[playerChest] == 4720 && playerEquipment[playerLegs] == 4722 && playerEquipment[playerWeapon] == 4718)
                {
		return true;
                }
		return false;

	}

public boolean FullGuthanEquipped() {
 if(playerEquipment[playerHat] == 4724 && playerEquipment[playerChest] == 4728 && playerEquipment[playerLegs] == 4730 && playerEquipment[playerWeapon] == 4726)
  {
   return true;
  }
 return false;
}

	public void CalculateRange() {
		double MaxHit = 0;
		int RangeBonus = playerBonus[5]; //Range Bonus
		int Range = playerLevel[4]; //Range
                {
			MaxHit += (double)(1.05 + (double)((double)(RangeBonus * Range) * 0.00175));
		}
		MaxHit += (double)(Range * 0.1);
		playerMaxHit = (int)Math.floor(MaxHit);
	}
	public boolean GoodDistance(int objectX, int objectY, int playerX, int playerY, int distance) {
		for (int i = 0; i <= distance; i++) {
		  for (int j = 0; j <= distance; j++) {
			if ((objectX + i) == playerX && ((objectY + j) == playerY || (objectY - j) == playerY || objectY == playerY)) {
				return true;
			} else if ((objectX - i) == playerX && ((objectY + j) == playerY || (objectY - j) == playerY || objectY == playerY)) {
				return true;
			} else if (objectX == playerX && ((objectY + j) == playerY || (objectY - j) == playerY || objectY == playerY)) {
				return true;
			}
		  }
		}
		return false;
	}
	public boolean GoodDistance2(int objectX, int objectY, int playerX, int playerY, int distance) {
		for (int i = 0; i <= distance; i++) {
		  for (int j = 0; j <= distance; j++) {
			if (objectX == playerX && ((objectY + j) == playerY || (objectY - j) == playerY || objectY == playerY)) {
				return true;
			} else if (objectY == playerY && ((objectX + j) == playerX || (objectX - j) == playerX || objectX == playerX)) {
				return true;
			}
		  }
		}
		return false;
	}
	public boolean CheckObjectSkill(int objectID) {
		boolean GoFalse = false;
		switch (objectID) {
/*

WOODCUTTING

*/
			/*case 1276:
			case 1277:
			case 1278:
			case 1279:
			case 1280:
			case 1330:
			case 1332:
			case 2409:
			case 3033:
			case 3034:
			case 3035:
			case 3036:
			case 3879:
			case 3881:
			case 3882:
			case 3883: //Normal Tree
		  	case 1315:
			case 1316:
			case 1318:
			case 1319: //Evergreen
		  	case 1282:
			case 1283:
			case 1284:
			case 1285:
			case 1286:
			case 1287:
			case 1289:
			case 1290:
			case 1291:
			case 1365:
			case 1383:
			case 1384:
			case 5902:
			case 5903:
			case 5904: //Dead Tree
				woodcutting[0] = 1;
				woodcutting[1] = 1;
				woodcutting[2] = 25;
				woodcutting[4] = 1511;
				break;
			case 2023: //Achey Tree
				woodcutting[0] = 2;
				woodcutting[1] = 1;
				woodcutting[2] = 25;
				woodcutting[4] = 2862;
				break;
			case 1281:
			case 3037: //Oak Tree
				woodcutting[0] = 3;
				woodcutting[1] = 15;
				if (misc.random(2) == 1) {
					woodcutting[2] = 37;
				} else {
					woodcutting[2] = 38;
				}
				woodcutting[4] = 1521;
				break;
			case 1308:
			case 5551:
			case 5552:
			case 5553: //Willow Tree
				woodcutting[0] =4;
				woodcutting[1] = 30;
				if (misc.random(2) == 1) {
					woodcutting[2] = 67;
				} else {
					woodcutting[2] = 68;
				}
				woodcutting[4] = 1519;
				break;
			case 1307:
			case 4674: //Maple Tree
				woodcutting[0] = 6;
				woodcutting[1] = 45;
				woodcutting[2] = 100;
				woodcutting[4] = 1517;
				break;
			case 2289:
			case 4060: //Hollow Tree
				woodcutting[0] = 7;
				woodcutting[1] = 45;
				if (misc.random(2) == 1) {
					woodcutting[2] = 82;
				} else {
					woodcutting[2] = 83;
				}
				woodcutting[4] = 3239;
				break;

			case 1309: //Yew Tree
				woodcutting[0] = 9;
				woodcutting[1] = 60;
				woodcutting[2] = 175;
				woodcutting[4] = 1515;
				woodcutting[5] = 3;
				break;
			case 1306: //Magic Tree
				woodcutting[0] = 10;
				woodcutting[1] = 75;
				woodcutting[2] = 250;
				woodcutting[4] = 1513;
				break;*/
/*

MINING

*/
			case 2491: //rune essence
				mining[0] = 1;
				mining[1] = 1;
				mining[2] = 5;
				mining[4] = 1436;
				break;
			case 2108:
			case 2109: //clay rock
				mining[0] = 1;
				mining[1] = 1;
				mining[2] = 5;
				mining[4] = 434;
				break;
			case 2090:
			case 2091: //copper rock
				mining[0] = 1;
				mining[1] = 1;
				if (misc.random(2) == 1) {
					mining[2] = 17;
				} else {
					mining[2] = 18;
				}
				mining[4] = 436;
				break;
			case 2094:
			case 2095: //tin rock
				mining[0] = 1;
				mining[1] = 1;
				if (misc.random(2) == 1) {
					mining[2] = 17;
				} else {
					mining[2] = 18;
				}
				mining[4] = 438;
				break;
			case 2110: //blurite rock
				mining[0] = 2;
				mining[1] = 10;
				if (misc.random(2) == 1) {
					mining[2] = 17;
				} else {
					mining[2] = 18;
				}
				mining[4] = 668;
				break;
			case 4028:
			case 4029:
			case 4030: //lime rock
				mining[0] = 1;
				mining[1] = 1;
				if (misc.random(2) == 1) {
					mining[2] = 26;
				} else {
					mining[2] = 27;
				}
				mining[4] = 3211;
				break;

/*GEM ROCK
			case :
			case : //gem rock
				mining[0] = 6;
				mining[1] = 40;
				mining[2] = 65;
				mining[4] = Item.randomSGems();
				break;
*/

			default:
				GoFalse = true;
				break;
		}
		if (GoFalse == true) {
			return false;
		}
		return true;
	}
/*COOKING*/
	public boolean cooking() {
		if (playerLevel[playerCooking] >= cooking[1]) {
			if (actionTimer == 0 && cooking[0] == 1 && playerEquipment[playerWeapon] >= 0) {
				actionAmount++;
				actionTimer = 4;
				OriginalShield = playerEquipment[playerShield];
				OriginalWeapon = playerEquipment[playerWeapon];
				playerEquipment[playerShield] = -1;
				playerEquipment[playerWeapon] = -1;
				setAnimation(0x380);
				cooking[0] = 2;
			}
			if (actionTimer == 0 && cooking[0] == 2) {
				deleteItem(cooking[5], GetItemSlot(cooking[5]), 1);
				int Discount = 0;
				if (playerEquipment[playerHands] == 775) { //Cooking hauntlets
					Discount = 10;
				}
				int StopBurnLevel = ((cooking[1] + 35) - Discount);
				if (StopBurnLevel > playerLevel[playerCooking] && misc.random2(StopBurnLevel) <= misc.random2(StopBurnLevel)) {
					addItem(cooking[6], 1);
					sendMessage("You burned the "+GetItemName(cooking[5])+".");
				} else {
					addItem(cooking[4], 1);
					addSkillXP((cooking[2] * cooking[3]), playerCooking);
					sendMessage("You cooked the "+GetItemName(cooking[5])+".");
				}
				playerEquipment[playerWeapon] = OriginalWeapon;
				playerEquipment[playerShield] = OriginalShield;
				OriginalWeapon = -1;
				OriginalShield = -1;
				resetAnimation();
				resetCO();
			}
		} else {
			sendMessage("You need "+cooking[1]+" "+statName[playerCooking]+" to cook this "+GetItemName(cooking[5])+".");
			resetCO();
			return false;
		}
		return true;
	}
	public boolean resetCO() {
		cooking[0] = 0;
		cooking[1] = 0;
		cooking[2] = 0;
		cooking[4] = -1;
		IsUsingSkill = false;
		return true;
	}
/*CRAFTING*/
	public void CheckDyeCape() {
		boolean GoOn = true;
		int CapeXP = 0;
		int NewCape = -1;
		switch (useitems[0]) {
			case 1763: //red dye
				NewCape = 1007;
				CapeXP = 2;
			case 1767: //blue dye
				NewCape = 1021;
				CapeXP = 2;
			case 1765: //yellow dye
				NewCape = 1023;
				CapeXP = 2;
			case 1771: //green dye
				NewCape = 1027;
				CapeXP = 3;
			case 1773: //purple dye
				NewCape = 1029;
				CapeXP = 3;
			case 1769: //orange dye
				NewCape = 1031;
				CapeXP = 3;
			default:
				sendMessage("Nothing interesting is happening.");
				GoOn = false;
				break;
		}
		if (GoOn == true) {
			deleteItem(useitems[0], useitems[3], playerItemsN[useitems[3]]);
			deleteItem(useitems[1], useitems[2], playerItemsN[useitems[2]]);
			addItem(NewCape, 1);
			addSkillXP((CapeXP * crafting[3]), playerCrafting);
		}
	}
	public void CheckCuttingGem() {
		boolean GoOn = true;
		switch (useitems[1]) {
			case 1617: //uncut diamond
				crafting[1] = 43;
				if (misc.random2(2) == 1) {
					crafting[2] = 107;
				} else {
					crafting[2] = 108;
				}
				break;
			case 1619: //uncut ruby
				crafting[1] = 34;
				crafting[2] = 85;
				break;
			case 1621: //uncut emerald
				crafting[1] = 27;
				if (misc.random2(2) == 1) {
					crafting[2] = 67;
				} else {
					crafting[2] = 68;
				}
				break;
			case 1623: //uncut sapphire
				crafting[1] = 20;
				crafting[2] = 50;
				break;
			case 1625: //uncut opal
				if (misc.random2(2) == 1) {
					crafting[4] = 1633;
				}
				crafting[1] = 1;
				crafting[2] = 15;
				break;
			case 1627: //uncut jada
				if (misc.random2(2) == 1) {
					crafting[4] = 1633;
				}
				crafting[1] = 13;
				crafting[2] = 20;
				break;
			case 1629: //uncut red topaz
				if (misc.random2(2) == 1) {
						crafting[4] = 1633;
				}
				crafting[1] = 16;
				crafting[2] = 25;
				break;
			case 1631: //uncut dragonstone
				crafting[1] = 55;
				if (misc.random2(2) == 1) {
					crafting[2] = 127;
				} else {
					crafting[2] = 128;
				}
				break;
			default:
				sendMessage("Nothing interesting is happening.");
				GoOn = false;
				break;
		}
		if (GoOn == true) {
			crafting[0] = 1;
			if (crafting[4] == -1) {
				crafting[4] = (useitems[1] - 16); //16 item id's lower is the cutted gem.
			}
		}
	}
	public boolean crafting() {
		if (playerLevel[playerCrafting] >= crafting[1] && playerEquipment[playerWeapon] >= 0) {
			if (actionTimer == 0 && crafting[0] == 1) {
				actionAmount++;
				actionTimer = 4;
				OriginalShield = playerEquipment[playerShield];
				OriginalWeapon = playerEquipment[playerWeapon];
				playerEquipment[playerShield] = useitems[0];
				playerEquipment[playerWeapon] = useitems[1];
				setAnimation(0x8DD);
				crafting[0] = 2;
			}
			if (actionTimer == 0 && crafting[0] == 2) {
				deleteItem(useitems[1], useitems[2], playerItemsN[useitems[2]]);
				addItem(crafting[4], 1);
				if (crafting[4] == 1633) {
					sendMessage("You crushed the gem.");
				} else {
					addSkillXP((crafting[2] * crafting[3]), playerCrafting);
					sendMessage("You successfully cut the gem.");
				}
				playerEquipment[playerWeapon] = OriginalWeapon;
				playerEquipment[playerShield] = OriginalShield;
				OriginalWeapon = -1;
				OriginalShield = -1;
				resetAnimation();
				resetCR();
			}
		} else {
			sendMessage("You need "+crafting[1]+" "+statName[playerCrafting]+" to cut this gem.");
			resetCR();
			return false;
		}
		return true;
	}
	public boolean resetCR() {
		crafting[0] = 0;
		crafting[1] = 0;
		crafting[2] = 0;
		crafting[4] = -1;
		useitems[0] = -1;
		useitems[1] = -1;
		useitems[2] = -1;
		useitems[3] = -1;
		IsUsingSkill = false;
		return true;
	}
/*FISHING*/
	public boolean fishing() {
		if (playerLevel[playerFishing] >= fishing[1] && playerEquipment[playerWeapon] >= 0) {
			if (freeSlots() > 0) {
				if (fishing[0] == 1) {
					ManipulateDirection();
					OriginalShield = playerEquipment[playerShield];
					OriginalWeapon = playerEquipment[playerWeapon];
					playerEquipment[playerShield] = fishing[6]; //Harpoon
					playerEquipment[playerWeapon] = -1;
					setAnimation(fishing[7]);
					fishing[0] = 2;
					sendMessage("You start fishing with your "+GetItemName(fishing[6])+"...");
				}
				int Rnd = ((99 - fishing[1]) - (playerLevel[playerFishing] - fishing[1]));
				if (Rnd <= 1) {
					Rnd = 2;
				}
				if (fishing[0] == 2 && misc.random2(Rnd) == 1) {
					boolean DoFish = true;
					if (fishing[5] > -1) {
						if (IsItemInBag(fishing[5]) == false) {
							DoFish = false;
							sendMessage("You have run out of "+GetItemName(fishing[5])+".");
							playerEquipment[playerWeapon] = OriginalWeapon;
							playerEquipment[playerShield] = OriginalShield;
							OriginalWeapon = -1;
							OriginalShield = -1;
							resetAnimation();
							resetFI();
						} else {
							deleteItem(fishing[5], GetItemSlot(fishing[5]), 1);
						}
					}
					if (DoFish == true) {
						if (fishing[8] > 0) {
							GetRandomFish();
						}
						addItem(fishing[4], 1);
						addSkillXP((fishing[2] * fishing[3]), playerFishing);
						sendMessage("You catch a "+GetItemName(fishing[4])+".");
					}
				}
			} else {
				sendMessage("Not enough space in your inventory.");
				if (fishing[0] > 0) {
					playerEquipment[playerWeapon] = OriginalWeapon;
					playerEquipment[playerShield] = OriginalShield;
					OriginalWeapon = -1;
					OriginalShield = -1;
					resetAnimation();
				}
				resetFI();
			}
		} else {
			sendMessage("You need "+fishing[1]+" "+statName[playerFishing]+" to fish here.");
			resetFI();
			return false;
		}
		return true;
	}
	public boolean resetFI() {
		fishing[0] = 0;
		fishing[1] = 0;
		fishing[2] = 0;
		fishing[4] = -1;
		fishing[5] = -1;
		fishing[6] = -1;
		fishing[7] = 0;
		fishing[8] = 0;
		IsUsingSkill = false;
		return true;
	}
	public void GetRandomFish() {
		boolean Go = true;
		int Rnd;
		switch (fishing[8]) {
			case 1:
				while (Go == true) {
					Rnd = misc.random3(Item.fishing_net.length);
					if (playerLevel[playerFishing] >= Item.fishing_net_lvl[Rnd]) {
						fishing[4] = Item.fishing_net[Rnd];
						fishing[2] = Item.fishing_net_xp[Rnd];
						Go = false;
					}
				}
				break;
			case 2:
				while (Go == true) {
					Rnd = misc.random3(Item.fishing_rod1.length);
					if (playerLevel[playerFishing] >= Item.fishing_rod1_lvl[Rnd]) {
						fishing[4] = Item.fishing_rod1[Rnd];
						fishing[2] = Item.fishing_rod1_xp[Rnd];
						Go = false;
					}
				}
				break;
			case 3:
				while (Go == true) {
					Rnd = misc.random3(Item.fishing_rod2.length);
					if (playerLevel[playerFishing] >= Item.fishing_rod2_lvl[Rnd]) {
						fishing[4] = Item.fishing_rod2[Rnd];
						fishing[2] = Item.fishing_rod2_xp[Rnd];
						Go = false;
					}
				}
				break;
			case 4:
				while (Go == true) {
					Rnd = misc.random3(Item.fishing_fly.length);
					if (playerLevel[playerFishing] >= Item.fishing_fly_lvl[Rnd]) {
						fishing[4] = Item.fishing_fly[Rnd];
						fishing[2] = Item.fishing_fly_xp[Rnd];
						Go = false;
					}
				}
				break;
			case 5:
				while (Go == true) {
					Rnd = misc.random3(Item.fishing_big_net.length);
					if (playerLevel[playerFishing] >= Item.fishing_big_net_lvl[Rnd]) {
						fishing[4] = Item.fishing_big_net[Rnd];
						fishing[2] = Item.fishing_big_net_xp[Rnd];
						Go = false;
					}
				}
				break;
			case 6:
				while (Go == true) {
					Rnd = misc.random3(Item.fishing_harpoon.length);
					if (playerLevel[playerFishing] >= Item.fishing_harpoon_lvl[Rnd]) {
						fishing[4] = Item.fishing_harpoon[Rnd];
						fishing[2] = Item.fishing_harpoon_xp[Rnd];
						Go = false;
					}
				}
				break;
		}
	}
/*FLETCHING*/
	public boolean CheckKnifeUsage() {
		boolean GoOn = true;
		switch (useitems[1]) {
			case 771:
				fletching[1] = 1;
				fletching[2] = 0;
				fletching[4] = 772;
				fletching[6] = 4;
				fletching[0] = 1;
				break;
			case 2862:
				if (fletching[6] == 3 && fletching[5] == 3) {
					sendMessage("Achey Logs: 1 = ogre arrow shafts | 2 = ogre composite bow");
					resetFL();
					break;
				}
			case 1513:
			case 1515:
			case 1517:
			case 1519:
			case 1521:
				if (fletching[6] == 1 && fletching[5] == 2) {
					sendMessage("You cannot fletch Arrow Shaft from these logs.");
					resetFL();
					break;
				}
			case 1511:
				if (fletching[5] == 0) {
					playerAssistant.sendAmountPromptFrame();
					fletching[5] = 1;
				} else if (fletching[5] == 2) {
					switch (fletching[6]) {
						case 1:
							if (useitems[1] == 1511) {
								fletching[1] = 1;
								fletching[2] = 5;
								fletching[4] = 52;
							} else if (useitems[1] == 2862) {
								fletching[1] = 5;
								if (misc.random(2) == 1) {
									fletching[2] = 1;
								} else {
									fletching[2] = 2;
								}
								fletching[4] = 2864;
								fletching[6] = 5;
							}
							break;
						case 2:
							if (useitems[1] == 1511) {
								fletching[1] = 5;
								fletching[2] = 5;
								fletching[4] = 50;
							} else if (useitems[1] == 1513) {
								fletching[1] = 80;
								if (misc.random(2) == 1) {
									fletching[2] = 83;
								} else {
									fletching[2] = 84;
								}
								fletching[4] = 72;
							} else if (useitems[1] == 1515) {
								fletching[1] = 65;
								if (misc.random(2) == 1) {
									fletching[2] = 67;
								} else {
									fletching[2] = 68;
								}
								fletching[4] = 68;
							} else if (useitems[1] == 1517) {
								fletching[1] = 50;
								fletching[2] = 50;
								fletching[4] = 64;
							} else if (useitems[1] == 1519) {
								fletching[1] = 35;
								if (misc.random(2) == 1) {
									fletching[2] = 33;
								} else {
									fletching[2] = 34;
								}
								fletching[4] = 60;
							} else if (useitems[1] == 1521) {
								fletching[1] = 20;
								if (misc.random(2) == 1) {
									fletching[2] = 16;
								} else {
									fletching[2] = 17;
								}
								fletching[4] = 54;
							} else if (useitems[1] == 2862) {
								boolean flag = false;
								for (int i = 0; i < playerItems.length; i++) {
									if ((playerItems[i] - 1) == 2859) {
										flag = true;
									}
								}
								if (flag == false) {
									sendMessage("To make an ogre composite bow you must have wolf bones in your inventory.");
									resetFL();
									return false;
								}
								fletching[1] = 30;
								fletching[2] = 45;
								fletching[4] = 4825;
								fletching[6] = 6;
							}
							break;
						case 3:
							if (useitems[1] == 1511) {
								fletching[1] = 10;
								fletching[2] = 10;
								fletching[4] = 48;
							} else if (useitems[1] == 1513) {
								fletching[1] = 85;
								if (misc.random(2) == 1) {
									fletching[2] = 91;
								} else {
									fletching[2] = 92;
								}
								fletching[4] = 70;
							} else if (useitems[1] == 1515) {
								fletching[1] = 70;
								fletching[2] = 75;
								fletching[4] = 66;
							} else if (useitems[1] == 1517) {
								fletching[1] = 55;
								if (misc.random(2) == 1) {
									fletching[2] = 58;
								} else {
									fletching[2] = 59;
								}
								fletching[4] = 62;
							} else if (useitems[1] == 1519) {
								fletching[1] = 40;
								if (misc.random(2) == 1) {
									fletching[2] = 41;
								} else {
									fletching[2] = 42;
								}
								fletching[4] = 58;
							} else if (useitems[1] == 1521) {
								fletching[1] = 25;
								fletching[2] = 25;
								fletching[4] = 56;
							}
							break;
					}
					fletching[0] = 1;
				}
				break;
			default:
				sendMessage("Nothing interesting is happening.");
				GoOn = false;
				break;
		}
		return true;
	}
	public void CheckStringUsage() {
		boolean GoOn = true;
		switch (useitems[1]) {
			case 48:
				fletching[1] = 10;
				fletching[2] = 10;
				fletching[4] = 839;
				break;
			case 50:
				fletching[1] = 5;
				fletching[2] = 5;
				fletching[4] = 841;
				break;
			case 54:
				fletching[1] = 20;
				if (misc.random(2) == 1) {
					fletching[2] = 16;
				} else {
					fletching[2] = 17;
				}
				fletching[4] = 843;
				break;
			case 56:
				fletching[1] = 25;
				fletching[2] = 25;
				fletching[4] = 845;
				break;
			case 58:
				fletching[1] = 40;
				if (misc.random(2) == 1) {
					fletching[2] = 41;
				} else {
					fletching[2] = 42;
				}
				fletching[4] = 847;
				break;
			case 60:
				fletching[1] = 35;
				if (misc.random(2) == 1) {
					fletching[2] = 33;
				} else {
					fletching[2] = 34;
				}
				fletching[4] = 849;
				break;
			case 62:
				fletching[1] = 55;
				if (misc.random(2) == 1) {
					fletching[2] = 58;
				} else {
					fletching[2] = 59;
				}
				fletching[4] = 851;
				break;
			case 64:
				fletching[1] = 50;
				fletching[2] = 50;
				fletching[4] = 853;
				break;
			case 66:
				fletching[1] = 70;
				fletching[2] = 75;
				fletching[4] = 855;
				break;
			case 68:
				fletching[1] = 65;
				if (misc.random(2) == 1) {
					fletching[2] = 67;
				} else {
				fletching[2] = 68;
				}
				fletching[4] = 857;
				break;
			case 70:
				fletching[1] = 85;
				if (misc.random(2) == 1) {
					fletching[2] = 91;
				} else {
					fletching[2] = 92;
				}
				fletching[4] = 859;
				break;
			case 72:
				fletching[1] = 80;
				if (misc.random(2) == 1) {
					fletching[2] = 83;
				} else {
					fletching[2] = 84;
				}
				fletching[4] = 861;
				break;
			case 4825:
				fletching[1] = 30;
				fletching[2] = 45;
				fletching[4] = 4827;
				break;
			default:
				sendMessage("Nothing interesting is happening.");
				GoOn = false;
				break;
		}
		if (GoOn == true) {
			fletching2(3, 1, 1);
		}
	}
	public boolean CheckFeatherUsage() {
		boolean GoOn = true;
		long Amount1 = 15;
		long Amount2 = Amount1;
		int Status = 1;
		if (freeSlots() > 0) {
			switch (useitems[1]) {

				default:
					sendMessage("Nothing interesting is happening.");
					GoOn = false;
					break;
			}
			if (useitems[1] == 2864) {
				if (playerItemsN[useitems[3]] < Amount1 || playerItemsN[useitems[2]] < Amount2) {
					if ((playerItemsN[useitems[2]] * 4) <= Amount1) {
						Amount2 = playerItemsN[useitems[2]];
						Amount1 = (Amount2 * 4);
					} else {
						Amount1 = (playerItemsN[useitems[3]] / 4);
						Amount2 = Amount1;
					}
				} else {
					sendMessage("Not enough feathers or ogre arrow shafts.");
				}
			} else {
				if (playerItemsN[useitems[3]] < Amount1 || playerItemsN[useitems[2]] < Amount2) {
					if (playerItemsN[useitems[3]] < playerItemsN[useitems[2]]) {
						Amount1 = playerItemsN[useitems[3]];
						Amount2 = Amount1;
					} else {
						Amount2 = playerItemsN[useitems[2]];
						Amount1 = Amount2;
					}
				}
			}
			if (GoOn == true) {
				fletching2(Status, Amount1, Amount2);
			}
		} else {
			sendMessage("Not enough space in your inventory.");
			resetFL();
			return false;
		}
		return true;
	}
	public boolean fletching() {
		if (playerLevel[playerFletching] >= fletching[1]) {
			if (actionTimer == 0 && fletching[0] == 1) {
				actionAmount++;
				actionTimer = 4;
				OriginalShield = playerEquipment[playerShield];
				OriginalWeapon = playerEquipment[playerWeapon];
				playerEquipment[playerShield] = useitems[0];
				playerEquipment[playerWeapon] = useitems[1];
				setAnimation(0x376);
				fletching[0] = 2;
			}
			if (actionTimer == 0 && fletching[0] == 2) {
				deleteItem(useitems[1], useitems[2], playerItemsN[useitems[2]]);
				switch (fletching[6]) {
					case 1:
						addItem(fletching[4], 15);
						sendMessage("You carefully cut the wood into 15 arrow shafts.");
						break;
					case 2:
						addItem(fletching[4], 1);
						sendMessage("You carefully cut the wood into an unstrung shortbow.");
						break;
					case 3:
						addItem(fletching[4], 1);
						sendMessage("You carefully cut the wood into an unstrung longbow.");
						break;
					case 4:
						addItem(fletching[4], 1);
						sendMessage("You carefully cut the wood into a dramen staff.");
						break;
					case 5:
						int Amount = (misc.random(5) + 1);
						fletching[2] *= Amount;
						addItem(fletching[4], Amount);
						sendMessage("You carefully cut the wood into "+Amount+" ogre arrow shafts.");
						break;
					case 6:
						addItem(fletching[4], 1);
						for (int i = 0; i < playerItems.length; i++) {
							if ((playerItems[i] - 1) == 2859) {
								deleteItem(2859, i, playerItemsN[i]);
								break;
							}
						}
						sendMessage("You carefully cut the wood into an unstrung Ogre Composite Bow.");
						break;
				}
				addSkillXP((fletching[2] * fletching[3]), playerFletching);
				playerEquipment[playerWeapon] = OriginalWeapon;
				playerEquipment[playerShield] = OriginalShield;
				OriginalWeapon = -1;
				OriginalShield = -1;
				resetAnimation();
				resetFL();
			}
		} else {
			sendMessage("You need "+fletching[1]+" "+statName[playerFletching]+" to fletch those logs.");
			resetFL();
			return false;
		}
		return true;
	}
	public boolean fletching2(int Status, long Amount1, long Amount2) {
		if (playerLevel[playerFletching] >= fletching[1]) {
			addSkillXP((fletching[2] * fletching[3]), playerFletching);
			deleteItem(useitems[0], useitems[3], Amount1);
			deleteItem(useitems[1], useitems[2], Amount2);
			addItem(fletching[4], Amount2);
			if (Status == 1) {
				sendMessage("You attach feathers to "+Amount2+" arrow shafts.");
			} else if (Status == 2) {
				sendMessage("You attach some of the heads to some of your headless arrows.");
				sendMessage("You finish making "+Amount2+" arrows.");
			} else if (Status == 3) {
				sendMessage("You add a string to the bow.");
			} else if (Status == 4) {
				sendMessage("You finish making "+Amount2+" darts.");
			} else if (Status == 5) {
				sendMessage("You attach feathers to "+Amount2+" ogre arrow shafts.");
			} else if (Status == 6) {
				sendMessage("You attach some of the wolf bone arrow heads to some of your flighted ogre arrows.");
				sendMessage("You finish making "+Amount2+" ogre arrows.");
			} else if (Status == 7) {
				sendMessage("You hammer the nails and attach some to some of your flighted ogre arrows.");
				sendMessage("You finish making "+Amount2+" brutal arrows.");
			}
		} else {
			sendMessage("You need "+fletching[1]+" "+statName[playerFishing]+" to make this.");
			resetFL();
			return false;
		}
		resetFL();
		return true;
	}
	public boolean resetFL() {
		fletching[0] = 0;
		fletching[1] = 0;
		fletching[2] = 0;
		fletching[4] = 0;
		fletching[5] = 0;
		useitems[0] = -1;
		useitems[1] = -1;
		useitems[2] = -1;
		useitems[3] = -1;
		IsUsingSkill = false;
		return true;
	}

/*MINING*/
	public boolean mining() {
		int MIPickAxe = 0;
		int RndGems = 50;
		if (IsMining == true) {
			MIPickAxe = 1; //If Mining -> Go trough loop, passby MICheckPickAxe to prevent originalweapon loss, 1 to tell you got pick axe, no function left for MIPickAxe if mining, so 1 is enough.
		} else {
			MIPickAxe = MICheckPickAxe();
		}
		if (MIPickAxe > 0) {
			if (playerLevel[playerMining] >= mining[1]) {
				if (freeSlots() > 0) {
					if (actionTimer == 0 && IsMining == false) {
						actionAmount++;
						sendMessage("You swing your pick axe at the rock...");
						actionTimer = (int)((mining[0] + 10) - MIPickAxe);
						if (actionTimer < 1) {
							actionTimer = 1;
						}
						setAnimation(0x554);
						IsMining = true;
					}
					if (actionTimer == 0 && IsMining == true) {
						if (IsItemInBag(1706) == true || IsItemInBag(1708) == true || IsItemInBag(1710) == true || IsItemInBag(1712) == true) {
							RndGems /= 2;
						}
						if (misc.random(RndGems) == (int)(RndGems / 4)) {
							addSkillXP((65 * mining[3]), playerMining);
							addItem(Item.randomNGems(), 1);
							sendMessage("You get a gem!");
						} else {
							addSkillXP((mining[2] * mining[3]), playerMining);
							addItem(mining[4], 1);
							sendMessage("You get some ores.");
						}
						playerEquipment[playerWeapon] = OriginalWeapon;
						OriginalWeapon = -1;
						playerEquipment[playerShield] = OriginalShield;
						OriginalShield = -1;
						resetAnimation();
						resetMI();
					}
				} else {
					sendMessage("Not enough space in your inventory.");
					resetMI();
					return false;
				}
			} else {
				sendMessage("You need "+mining[1]+" "+statName[playerMining]+" to mine those ores.");
				resetMI();
				return false;
			}
		} else {
			sendMessage("You need a pick axe to mine ores.");
			resetMI();
			return false;
		}
		return true;
	}
	public boolean resetMI() {
		mining[0] = 0;
		mining[1] = 0;
		mining[2] = 0;
		mining[4] = 0;
		skillX = -1;
		skillY = -1;
		IsMining = false;
		IsUsingSkill = false;
		return true;
	}
	public int MICheckPickAxe() {
		int Hand;
		int Shield;
		int Bag;
		int PickAxe;
		Hand = playerEquipment[playerWeapon];
		Shield = playerEquipment[playerShield];
		PickAxe = 0;
		switch (Hand) {
			case 1265: //Bronze Pick Axe
				PickAxe = 1; break;
			case 1267: //Iron Pick Axe
				PickAxe = 2; break;
			case 1269: //Steel Pick Axe
				PickAxe = 3; break;
			case 1273: //Mithril Pick Axe
				PickAxe = 4; break;
			case 1271: //Adamant Pick Axe
				PickAxe = 5; break;
			case 1275: //Rune Pick Axe
				PickAxe = 6; break;
		}
		if (PickAxe > 0) {
			OriginalWeapon = Hand;
			OriginalShield = Shield;
			playerEquipment[playerShield] = -1;
			return PickAxe;
		}
		Bag = -1;
		for (int i = 0; i < playerItems.length; i++) {
			Bag = playerItems[i];
			Bag -=1; //Only to fix the ID !
			if (Bag == 1265 || Bag == 1267 || Bag == 1269 || Bag == 1271 || Bag == 1273 || Bag == 1275) {
				break;
			}
		}
		switch (Bag) {
			case 1265: //Bronze Pick Axe
				PickAxe = 1; break;
			case 1267: //Iron Pick Axe
				PickAxe = 2; break;
			case 1269: //Steel Pick Axe
				PickAxe = 3; break;
			case 1273: //Mithril Pick Axe
				PickAxe = 4; break;
			case 1271: //Adamant Pick Axe
				PickAxe = 5; break;
			case 1275: //Rune Pick Axe
				PickAxe = 6; break;
		}
		if (PickAxe > 0) {
			OriginalWeapon = Hand;
			OriginalShield = Shield;
			playerEquipment[playerShield] = -1;
			playerEquipment[playerWeapon] = Bag;
		}
		return PickAxe;
	}
/*PRAYER*/
	public boolean prayer() {
		if (playerLevel[playerPrayer] >= prayer[1]) {
			if (actionTimer == 0 && prayer[0] == 1 && playerEquipment[playerWeapon] >= 1) {
				//actionAmount++;
				prayer[0] = 2;
			}
			if (actionTimer == 0 && prayer[0] == 2) {
				deleteItem(prayer[4], prayer[5], playerItemsN[prayer[5]]);
				addSkillXP((prayer[2] * prayer[3]), playerPrayer);
				sendMessage("You Eat The Bones.");
                                resetPR();
			}
		} else {
			sendMessage("You need "+prayer[1]+" "+statName[playerPrayer]+" to bury these bones.");
			resetPR();
			return false;
		}
		return true;
	}
	public boolean resetPR() {
		prayer[0] = 0;
		prayer[1] = 0;
		prayer[2] = 0;
		prayer[4] = -1;
		prayer[5] = -1;
                setAnimation(829);
		IsUsingSkill = false;
		return true;
	}
/*SMITHING*/
	public boolean smelting() {
		boolean DoSmelt = true;
		if (playerLevel[playerSmithing] >= smelting[1] && playerEquipment[playerWeapon] >= 0) {
			if (actionTimer == 0 && smelting[0] == 1) {
				actionAmount++;
				sendMessage("You place the ores in the furnace...");
				actionTimer = 8;
				if (actionTimer < 1) {
					actionTimer = 1;
				}
				setAnimation(0x383);
				smelting[0] = 2;
			}
			if (actionTimer == 0 && smelting[0] == 2) {
				deleteItem(smelting[4], smelting[5], playerItemsN[smelting[5]]);
				if (smelting[6] > 0) {
					for (int i = 1; i <= smelting[6]; i++) {
						deleteItem(453, GetItemSlot(453), playerItemsN[GetItemSlot(453)]);
					}
				}
				if (smelting[4] == 436) {
					deleteItem(438, GetItemSlot(438), playerItemsN[GetItemSlot(438)]);
				} else if (smelting[4] == 438) {
					deleteItem(436, GetItemSlot(436), playerItemsN[GetItemSlot(436)]);
				}
				if (smelting[3] == 2351 && playerEquipment[playerRing] != 2568) {
					if (misc.random2(2) == 1) {
						DoSmelt = false;
					}
				}
				if (DoSmelt == true) {
					addSkillXP((smelting[2] * smithing[3]), playerSmithing);
					addItem(smelting[3], 1);
					sendMessage("You smelted a bar.");
					playerEquipment[playerWeapon] = OriginalWeapon;
					OriginalWeapon = -1;
					playerEquipment[playerShield] = OriginalShield;
					OriginalShield = -1;
					resetAnimation();
					resetSmelt();
				}
			}
		} else {
			sendMessage("You need "+smelting[1]+" "+statName[playerSmithing]+" to smelt those ores.");
			resetSmelt();
			return false;
		}
		return true;
	}
	public boolean resetSmelt() {
		smelting[0] = 0;
		smelting[1] = 0;
		smelting[2] = 0;
		smelting[3] = 0;
		smelting[4] = -1;
		smelting[5] = -1;
		smelting[6] = 0;
		skillX = -1;
		skillY = -1;
		IsUsingSkill = false;
		return true;
	}
	public boolean CheckSmelting(int ItemID, int ItemSlot) {
		boolean GoFalse = false;
		switch (ItemID) {
			case 436: //copper ore
				if (IsItemInBag(438) == true) {
					smelting[0] = 1;
					smelting[1] = 1;
					if (misc.random(2) == 1) {
						smelting[2] = 6;
					} else {
						smelting[2] = 7;
					}
					smelting[3] = 2349;
				} else {
					sendMessage("You need 1 copper ore and 1 tin ore to smelt 1 bronze bar.");
					return false;
				}
				break;
			case 438: //tin
				if (IsItemInBag(436) == true) {
					smelting[0] = 1;
					smelting[1] = 1;
					if (misc.random(2) == 1) {
						smelting[2] = 6;
					} else {
						smelting[2] = 7;
					}
					smelting[3] = 2349;
				} else {
					sendMessage("You need 1 copper ore and 1 tin ore to smelt 1 bronze bar.");
					return false;
				}
				break;
			case 440: //iron
				smelting[0] = 1;
				if (AreXItemsInBag(453, 2) == true) {
					smelting[1] = 30;
					if (misc.random(2) == 1) {
						smelting[2] = 17;
					} else {
						smelting[2] = 18;
					}
					smelting[3] = 2353;
					smelting[6] = 2;
				} else {
					smelting[1] = 15;
					if (misc.random(2) == 1) {
						smelting[2] = 12;
					} else {
						smelting[2] = 13;
					}
					smelting[3] = 2349;
				}
				break;
			case 2892: //elemental
				if (AreXItemsInBag(453, 4) == true) {
					smelting[0] = 1;
					smelting[1] = 20;
					smelting[2] = 18;
					smelting[3] = 2893;
					smelting[6] = 4;
				} else {
					sendMessage("You need 1 elemental ore and 4 coal to smelt 1 elemental bar.");
					return false;
				}
				break;
			case 442: //silver
				smelting[0] = 1;
				smelting[1] = 20;
				if (misc.random(2) == 1) {
					smelting[2] = 13;
				} else {
					smelting[2] = 14;
				}
				smelting[3] = 2355;
				break;
			case 444: //gold
				smelting[0] = 1;
				smelting[1] = 40;
				if (playerEquipment[playerHands] == 776) {
					if (misc.random(2) == 1) {
						smelting[2] = 56;
					} else {
						smelting[2] = 57;
					}
				} else {
					if (misc.random(2) == 1) {
						smelting[2] = 22;
					} else {
						smelting[2] = 23;
					}
				}
				smelting[3] = 2357;
				break;
			case 447: //mithril
				if (AreXItemsInBag(453, 4) == true) {
					smelting[0] = 1;
					smelting[1] = 50;
					smelting[2] = 30;
					smelting[3] = 2359;
					smelting[6] = 4;
				} else {
					sendMessage("You need 1 mithril ore and 4 coal to smelt 1 mithril bar.");
					return false;
				}
				break;
			case 451: //runite
				if (AreXItemsInBag(453, 8) == true) {
					smelting[0] = 1;
					smelting[1] = 85;
					smelting[2] = 50;
					smelting[3] = 2363;
					smelting[6] = 8;
				} else {
					sendMessage("You need 1 runite ore and 4 coal to smelt 1 runite bar.");
					return false;
				}
				break;
			case 453: //coal
				if (IsItemInBag(451) == true) {			//runite
					CheckSmelting(451, GetItemSlot(451));
				} else if (IsItemInBag(449) == true) {		//adamant
					CheckSmelting(449, GetItemSlot(449));
				} else if (IsItemInBag(447) == true) {		//mithril
					CheckSmelting(447, GetItemSlot(447));
				} else if (IsItemInBag(2892) == true) {		//elemental
					CheckSmelting(2892, GetItemSlot(2892));
				} else if (IsItemInBag(440) == true) {		//iron (to make steel)
					CheckSmelting(440, GetItemSlot(440));
				}
				break;
			default:
				sendMessage("You cannot smelt this item.");
				GoFalse = true;
				break;
		}
		if (GoFalse == true) {
			return false;
		}
		if (ItemID != 453) {
			if (smelting[0] >= 1) {
				OriginalWeapon = playerEquipment[playerWeapon];
				playerEquipment[playerWeapon] = -1;
				OriginalShield = playerEquipment[playerShield];
				playerEquipment[playerShield] = -1;
				smelting[4] = ItemID;
				smelting[5] = ItemSlot;
			}
		}
		return true;
	}
	public int CheckSmithing(int ItemID, int ItemSlot) {
		boolean GoFalse = false;
		int Type = -1;
		if (IsItemInBag(2347) == false) {
			sendMessage("You need a "+GetItemName(2347)+" to hammer bars.");
			return -1;
		}
		switch (ItemID) {
			case 2349: //Bronze Bar
				Type = 1;
				break;
			case 2351: //Iron Bar
				Type = 2;
				break;
			case 2353: //Steel Bar
				Type = 3;
				break;
			case 2359: //Mithril Bar
				Type = 4;
				break;
			case 2363: //Runite Bar
				Type = 6;
				break;
			default:
				sendMessage("You cannot smith this item.");
				GoFalse = true;
				break;
		}
		if (GoFalse == true) {
			return -1;
		}
		return Type;
	}
	public void OpenSmithingFrame(int Type) {
		int Type2 = Type - 1;
		int Length = 22;
		if (Type == 1 || Type == 2) {
			Length += 1;
		} else if (Type == 3) {
			Length += 2;
		}
		//Sending amount of bars + make text green if lvl is highenough
		sendFrame126("", 1132); //Wire
		sendFrame126("", 1096);
		sendFrame126("", 11459); //Lantern
		sendFrame126("", 11461);
		sendFrame126("", 1135); //Studs
		sendFrame126("", 1134);
		String bar, color, color2, name = "";
		if (Type == 1) {
			name = "Bronze ";
		} else if (Type == 2) {
			name = "Iron ";
		} else if (Type == 3) {
			name = "Steel ";
		} else if (Type == 4) {
			name = "Mithril ";
		} else if (Type == 5) {
			name = "Adamant ";
		} else if (Type == 6) {
			name = "Rune ";
		}
		for (int i = 0; i < Length; i++) {
			bar = "bar";
			color = "@red@";
			color2 = "@bla@";
			if (Item.smithing_frame[Type2][i][3] > 1) {
				bar = bar + "s";
			}
			if (playerLevel[playerSmithing] >= Item.smithing_frame[Type2][i][2]) {
				color2 = "@whi@";
			}
			int Type3 = Type2;
			if (Type2 >= 3) {
				Type3 = (Type2 + 2);
			}
			if (AreXItemsInBag((2349 + (Type3 * 2)), Item.smithing_frame[Type2][i][3]) == true) {
				color = "@gre@";
			}
			sendFrame126(color + "" + Item.smithing_frame[Type2][i][3] + "" + bar, Item.smithing_frame[Type2][i][4]);
			sendFrame126(color2 + "" + GetItemName(Item.smithing_frame[Type2][i][0]).replace(name, ""), Item.smithing_frame[Type2][i][5]);
		}
		Item.SmithingItems[0][0] = Item.smithing_frame[Type2][0][0]; //Dagger
		Item.SmithingItems[0][1] = Item.smithing_frame[Type2][0][1];
		Item.SmithingItems[1][0] = Item.smithing_frame[Type2][4][0]; //Sword
		Item.SmithingItems[1][1] = Item.smithing_frame[Type2][4][1];
		Item.SmithingItems[2][0] = Item.smithing_frame[Type2][8][0]; //Scimitar
		Item.SmithingItems[2][1] = Item.smithing_frame[Type2][8][1];
		Item.SmithingItems[3][0] = Item.smithing_frame[Type2][9][0]; //Long Sword
		Item.SmithingItems[3][1] = Item.smithing_frame[Type2][9][1];
		Item.SmithingItems[4][0] = Item.smithing_frame[Type2][18][0]; //2 hand sword
		Item.SmithingItems[4][1] = Item.smithing_frame[Type2][18][1];
		SetSmithing(1119);
		Item.SmithingItems[0][0] = Item.smithing_frame[Type2][1][0]; //Axe
		Item.SmithingItems[0][1] = Item.smithing_frame[Type2][1][1];
		Item.SmithingItems[1][0] = Item.smithing_frame[Type2][2][0]; //Mace
		Item.SmithingItems[1][1] = Item.smithing_frame[Type2][2][1];
		Item.SmithingItems[2][0] = Item.smithing_frame[Type2][13][0]; //Warhammer
		Item.SmithingItems[2][1] = Item.smithing_frame[Type2][13][1];
		Item.SmithingItems[3][0] = Item.smithing_frame[Type2][14][0]; //Battle axe
		Item.SmithingItems[3][1] = Item.smithing_frame[Type2][14][1];
		Item.SmithingItems[4][0] = Item.smithing_frame[Type2][17][0]; //Claws
		Item.SmithingItems[4][1] = Item.smithing_frame[Type2][17][1];
		SetSmithing(1120);
		Item.SmithingItems[0][0] = Item.smithing_frame[Type2][15][0]; //Chain body
		Item.SmithingItems[0][1] = Item.smithing_frame[Type2][15][1];
		Item.SmithingItems[1][0] = Item.smithing_frame[Type2][20][0]; //Plate legs
		Item.SmithingItems[1][1] = Item.smithing_frame[Type2][20][1];
		Item.SmithingItems[2][0] = Item.smithing_frame[Type2][19][0]; //Plate skirt
		Item.SmithingItems[2][1] = Item.smithing_frame[Type2][19][1];
		Item.SmithingItems[3][0] = Item.smithing_frame[Type2][21][0]; //Plate body
		Item.SmithingItems[3][1] = Item.smithing_frame[Type2][21][1];
		Item.SmithingItems[4][0] = -1; //Lantern
		Item.SmithingItems[4][1] = 0;
		if (Type == 2 || Type == 3) {
			color2 = "@bla@";
			if (playerLevel[playerSmithing] >= Item.smithing_frame[Type2][22][2]) {
				color2 = "@whi@";
			}
			Item.SmithingItems[4][0] = Item.smithing_frame[Type2][22][0]; //Lantern
			Item.SmithingItems[4][1] = Item.smithing_frame[Type2][22][1];
			sendFrame126(color2 + "" + GetItemName(Item.smithing_frame[Type2][22][0]), 11461);
		}
		SetSmithing(1121);
		Item.SmithingItems[0][0] = Item.smithing_frame[Type2][3][0]; //Medium
		Item.SmithingItems[0][1] = Item.smithing_frame[Type2][3][1];
		Item.SmithingItems[1][0] = Item.smithing_frame[Type2][10][0]; //Full Helm
		Item.SmithingItems[1][1] = Item.smithing_frame[Type2][10][1];
		Item.SmithingItems[2][0] = Item.smithing_frame[Type2][12][0]; //Square
		Item.SmithingItems[2][1] = Item.smithing_frame[Type2][12][1];
		Item.SmithingItems[3][0] = Item.smithing_frame[Type2][16][0]; //Kite
		Item.SmithingItems[3][1] = Item.smithing_frame[Type2][16][1];
		Item.SmithingItems[4][0] = Item.smithing_frame[Type2][6][0]; //Nails
		Item.SmithingItems[4][1] = Item.smithing_frame[Type2][6][1];
		SetSmithing(1122);
		Item.SmithingItems[0][0] = Item.smithing_frame[Type2][5][0]; //Dart Tips
		Item.SmithingItems[0][1] = Item.smithing_frame[Type2][5][1];
		Item.SmithingItems[1][0] = Item.smithing_frame[Type2][7][0]; //Arrow Heads
		Item.SmithingItems[1][1] = Item.smithing_frame[Type2][7][1];
		Item.SmithingItems[2][0] = Item.smithing_frame[Type2][11][0]; //Knives
		Item.SmithingItems[2][1] = Item.smithing_frame[Type2][11][1];
		Item.SmithingItems[3][0] = -1; //Wire
		Item.SmithingItems[3][1] = 0;
		if (Type == 1) {
			color2 = "@bla@";
			if (playerLevel[playerSmithing] >= Item.smithing_frame[Type2][22][2]) {
				color2 = "@whi@";
			}
			Item.SmithingItems[3][0] = Item.smithing_frame[Type2][22][0]; //Wire
			Item.SmithingItems[3][1] = Item.smithing_frame[Type2][22][1];
			sendFrame126(color2 + "" + GetItemName(Item.smithing_frame[Type2][22][0]), 1096);
		}
		Item.SmithingItems[4][0] = -1; //Studs
		Item.SmithingItems[4][1] = 0;
		if (Type == 3) {
			color2 = "@bla@";
			if (playerLevel[playerSmithing] >= Item.smithing_frame[Type2][23][2]) {
				color2 = "@whi@";
			}
			Item.SmithingItems[4][0] = Item.smithing_frame[Type2][23][0]; //Studs
			Item.SmithingItems[4][1] = Item.smithing_frame[Type2][23][1];
			sendFrame126(color2 + "" + GetItemName(Item.smithing_frame[Type2][23][0]), 1134);
		}
		SetSmithing(1123);
		showInterface(994);
		smithing[2] = Type;
	}
	public boolean smithing() {
		if (IsItemInBag(2347) == true) {
			int bars = 0;
			int Length = 22;
			int barid = 0;
			int Level = 0;
			int ItemN = 1;
			if (smithing[2] >= 4) {
				barid = (2349 + ((smithing[2] + 1) * 2));
			} else {
				barid = (2349 + ((smithing[2] - 1) * 2));
			}
			if (smithing[2] == 1 || smithing[2] == 2) {
				Length += 1;
			} else if (smithing[2] == 3) {
				Length += 2;
			}
			for (int i = 0; i < Length; i++) {
				if (Item.smithing_frame[(smithing[2] - 1)][i][0] == smithing[4]) {
					bars = Item.smithing_frame[(smithing[2] - 1)][i][3];
					if (smithing[1] == 0) {
						smithing[1] = Item.smithing_frame[(smithing[2] - 1)][i][2];
					}
					ItemN = Item.smithing_frame[(smithing[2] - 1)][i][1];
				}
			}
			if (playerLevel[playerSmithing] >= smithing[1] && playerEquipment[playerWeapon] >= 0) {
				if (AreXItemsInBag(barid, bars) == true) {
					if (freeSlots() > 0) {
						if (actionTimer == 0 && smithing[0] == 1) {
							actionAmount++;
							OriginalWeapon = playerEquipment[playerWeapon];
							playerEquipment[playerWeapon] = 2347; //Hammer
							OriginalShield = playerEquipment[playerShield];
							playerEquipment[playerShield] = -1;
							sendMessage("You start hammering the bar...");
							actionTimer = 7;
							setAnimation(0x382);
							smithing[0] = 2;
						}
						if (actionTimer == 0 && smithing[0] == 2) {
								for (int i = 0; i < bars; i++) {
									deleteItem(barid, GetItemSlot(barid), playerItemsN[GetItemSlot(barid)]);
								}
								addSkillXP(((int)(12.5 * bars * smithing[2] * smithing[3])), playerSmithing);
								addItem(smithing[4], ItemN);
								sendMessage("You smith a " + GetItemName(smithing[4]) + ".");
								resetAnimation();
								if (smithing[5] <= 1) {
									resetSM();
								} else {
									actionTimer = 5;
									smithing[5] -= 1;
									smithing[0] = 1;
								}
						}
					} else {
						sendMessage("Not enough space in your inventory.");
						resetSM();
						return false;
					}
				} else {
					sendMessage("You need " + bars + " " + GetItemName(barid) + " to smith a " + GetItemName(smithing[4]));
					resetAnimation();
					resetSM();
				}
			} else {
				sendMessage("You need "+smithing[1]+" "+statName[playerSmithing]+" to smith a "+GetItemName(smithing[4]));
				resetSM();
				return false;
			}
		} else {
			sendMessage("You need a "+GetItemName(2347)+" to hammer bars.");
			resetSM();
			return false;
		}
		return true;
	}
	public boolean resetSM() {
		if (OriginalWeapon > -1) {
			playerEquipment[playerWeapon] = OriginalWeapon;
			OriginalWeapon = -1;
			playerEquipment[playerShield] = OriginalShield;
			OriginalShield = -1;
		}
		smithing[0] = 0;
		smithing[1] = 0;
		smithing[2] = 0;
		smithing[4] = -1;
		smithing[5] = 0;
		skillX = -1;
		skillY = -1;
		IsUsingSkill = false;
		return true;
	}
/*WOODCUTTING*/
	public boolean woodcutting() {
		int WCAxe = 0;
		if (IsCutting == true) {
			WCAxe = 1; //If Cutting -> Go trough loop, passby WCCheckAxe to prevent originalweapon loss, 1 to tell you got axe, no function left for WCAxe if cutting, so 1 is enough.
		} else {
			WCAxe = WCCheckAxe();
		}
		if (WCAxe > 0) {
			if (playerLevel[playerWoodcutting] >= woodcutting[1]) {
				if (freeSlots() > 0) {
					if (actionTimer == 0 && IsCutting == false) {
						actionAmount++;
						sendMessage("You swing your axe at the tree...");
						actionTimer = (int)((woodcutting[0] + 10) - WCAxe);
						if (actionTimer < 1) {
							actionTimer = 1;
						}
						setAnimation(0x284);
						IsCutting = true;
					}
					if (actionTimer == 0 && IsCutting == true) {
						addSkillXP((woodcutting[2] * woodcutting[3]), playerWoodcutting);
						addItem(woodcutting[4], 1);
						sendMessage("You get some logs.");
						playerEquipment[playerWeapon] = OriginalWeapon;
						OriginalWeapon = -1;
						resetAnimation();
						IsCutting = false;
						resetWC();
					}
				} else {
					sendMessage("Not enough space in your inventory.");
					resetWC();
					return false;
				}
			} else {
				sendMessage("You need "+woodcutting[1]+" "+statName[playerWoodcutting]+" to cut those logs.");
				resetWC();
				return false;
			}
		} else {
			sendMessage("You need an Axe to cut logs.");
			resetWC();
			return false;
		}
		return true;
	}
	public boolean resetWC() {
		woodcutting[0] = 0;
		woodcutting[1] = 0;
		woodcutting[2] = 0;
		woodcutting[4] = 0;
		woodcutting[5] = 2;
		skillX = -1;
		skillY = -1;
		IsCutting = false;
		IsUsingSkill = false;
		return true;
	}
	public int WCCheckAxe() {
		int Hand;
		int Shield;
		int Bag;
		int Axe;
		Hand = playerEquipment[playerWeapon];
		Shield = playerEquipment[playerShield];
		Axe = 0;
		switch (Hand) {
			case 1351: //Bronze Axe
				Axe = 1; break;
			case 1349: //Iron Axe
				Axe = 2; break;
			case 1353: //Steel Axe
				Axe = 3; break;
			case 1361: //Black Axe
				Axe = 4; break;
			case 1355: //Mithril Axe
				Axe = 5; break;
			case 1357: //Adamant Axe
				Axe = 6; break;
			case 1359: //Rune Axe
				Axe = 7; break;
			case 6739: //Dragon Axe
				Axe = 8; break;
		}
		if (Axe > 0 && playerEquipment[playerWeapon] >= 1) {
			OriginalWeapon = Hand;
			OriginalShield = Shield;
			playerEquipment[playerShield] = -1;
			return Axe;
		}
		Bag = -1;
		for (int i = 0; i < playerItems.length; i++) {
			Bag = playerItems[i];
			Bag -=1; //Only to fix the ID !
			if (Bag == 1351 || Bag == 1349 || Bag == 1353 || Bag == 1361 || Bag == 1355 || Bag == 1357 || Bag == 1359/* || Bag == X*/) {
				break;
			}
		}
		switch (Bag) {
			case 1351: //Bronze Axe
				Axe = 1; break;
			case 1349: //Iron Axe
				Axe = 2; break;
			case 1353: //Steel Axe
				Axe = 3; break;
			case 1361: //Black Axe
				Axe = 4; break;
			case 1355: //Mithril Axe
				Axe = 5; break;
			case 1357: //Adamant Axe
				Axe = 6; break;
			case 1359: //Rune Axe
				Axe = 7; break;
			case 6739: //Dragon Axe
				Axe = 8; break;
		}
		if (Axe > 0 && playerEquipment[playerWeapon] >= 1) {
			OriginalWeapon = Hand;
			OriginalShield = Shield;
			playerEquipment[playerShield] = -1;
			playerEquipment[playerWeapon] = Bag;
		}
		return Axe;
	}
/*TRADING*/
	public void AcceptTrade() {
		sendFrame248(3323, 3321); //trading window + bag
		resetItems(3322);
		resetTItems(3415);
		resetOTItems(3416);
		sendFrame126("Trading With: "+PlayerHandler.players[tradeWith].playerName, 3417);
		sendFrame126("", 3431);
	}
	public void DeclineTrade() {
		for (int i = 0; i < playerTItems.length; i++) {
			if (playerTItems[i] > 0) {
				fromTrade((playerTItems[i] - 1), i, playerTItemsN[i]);
			}
		}
		resetItems(3214);
		resetTrade();
	}
	public void resetTrade() {
		tradeWith = 0;
		tradeWaitingTime = 0;
		tradeStatus = 0;
		tradeUpdateOther = false;
		tradeOtherDeclined = false;
		WanneTrade = 0;
		WanneTradeWith = 0;
		TradeConfirmed = false;
		for (int i = 0; i < playerTItems.length; i++) {
			playerTItems[i] = 0;
			playerTItemsN[i] = 0;
			playerOTItems[i] = 0;
			playerOTItemsN[i] = 0;
		}
	}
	public void ConfirmTrade() {
		if (TradeConfirmed == false) {
			RemoveAllWindows();
			for (int i = 0; i < playerOTItems.length; i++) {
				if (playerOTItems[i] > 0) {
					addItem((playerOTItems[i] - 1), playerOTItemsN[i]);
  BufferedWriter bw = null;

      try {
         bw = new BufferedWriter(new FileWriter("./Data/logs/trades.txt", true));
	 bw.write(PlayerHandler.players[tradeWith].playerName+" trades item: "+(playerOTItems[i] - 1)+" amount: "+playerOTItemsN[i]+" with "+playerName);
	 bw.newLine();
	 bw.flush();
      } catch (IOException ioe) {
	 ioe.printStackTrace();
      } finally {
	 if (bw != null) try {
	    bw.close();
	 } catch (IOException ioe2) {
	    sendMessage("Error logging trade!");
	 }
      }

      try {
         bw = new BufferedWriter(new FileWriter("./Data/logs/trades.txt", true));
	 bw.write(PlayerHandler.players[tradeWith].playerName+" trades item: "+(playerOTItems[i] - 1)+" amount: "+playerOTItemsN[i]+" with "+playerName);
	 bw.newLine();
	 bw.flush();
      } catch (IOException ioe) {
	 ioe.printStackTrace();
      } finally {
	 if (bw != null) try {
	    bw.close();
	 } catch (IOException ioe2) {
	    sendMessage("Error logging trade!");
	 }
      }
				}
			}
			resetItems(3214);
			TradeConfirmed = true;
		}
	}
	public void TradeGoConfirm() {
		sendFrame248(3443, 3213); //trade confirm + normal bag
		resetItems(3214);
		String SendTrade = "Absolutely nothing!";
		String SendAmount = "";
		int Count = 0;
		for (int i = 0; i < playerTItems.length; i++) {
			if (playerTItems[i] > 0) {
				if (playerTItemsN[i] >= 1000 && playerTItemsN[i] < 1000000) {
					SendAmount = "@cya@" + (playerTItemsN[i] / 1000) + "K @whi@(" + playerTItemsN[i] + ")";
				} else if (playerTItemsN[i] >= 1000000) {
					SendAmount = "@gre@" + (playerTItemsN[i] / 1000000) + " million @whi@(" + playerTItemsN[i] + ")";
				} else {
					SendAmount = "" + playerTItemsN[i];
				}
				if (Count == 0) {
					SendTrade = GetItemName((playerTItems[i] - 1));
				} else {
					SendTrade = SendTrade + "\\n" + GetItemName((playerTItems[i] - 1));
				}
				if (Item.itemIsNote[(playerTItems[i] - 1)] == true || Item.itemStackable[(playerTItems[i] - 1)] == true) {
					SendTrade = SendTrade + " x " + SendAmount;
				}
				Count++;
			}
		}
		sendFrame126(SendTrade, 3557);
		SendTrade = "Absolutely nothing!";
		SendAmount = "";
		Count = 0;
		for (int i = 0; i < playerOTItems.length; i++) {
			if (playerOTItems[i] > 0) {
				if (playerOTItemsN[i] >= 1000 && playerOTItemsN[i] < 1000000) {
					SendAmount = "@cya@" + (playerOTItemsN[i] / 1000) + "K @whi@(" + playerOTItemsN[i] + ")";
				} else if (playerOTItemsN[i] >= 1000000) {
					SendAmount = "@gre@" + (playerOTItemsN[i] / 1000000) + " million @whi@(" + playerOTItemsN[i] + ")";
				} else {
					SendAmount = "" + playerOTItemsN[i];
				}
				if (Count == 0) {
					SendTrade = GetItemName((playerOTItems[i] - 1));
				} else {
					SendTrade = SendTrade + "\\n" + GetItemName((playerOTItems[i] - 1));
				}
				if (Item.itemIsNote[(playerOTItems[i] - 1)] == true || Item.itemStackable[(playerOTItems[i] - 1)] == true) {
					SendTrade = SendTrade + " x " + SendAmount;
				}
				Count++;
			}
		}
		sendFrame126(SendTrade, 3558);
	}
	public boolean fromTrade(int itemID, int fromSlot, long amount) {
		if (amount > 0 && (itemID + 1) == playerTItems[fromSlot]) {
			if (amount > playerTItemsN[fromSlot]) {
				amount = playerTItemsN[fromSlot];
			}
			addItem((playerTItems[fromSlot] - 1), amount);
			if (amount == playerTItemsN[fromSlot]) {
				playerTItems[fromSlot] = 0;
				PlayerHandler.players[tradeWith].playerOTItems[fromSlot] = 0;
			}
			playerTItemsN[fromSlot] -= amount;
			PlayerHandler.players[tradeWith].playerOTItemsN[fromSlot] -= amount;
			resetItems(3322);
			resetTItems(3415);
			PlayerHandler.players[tradeWith].tradeUpdateOther = true;
			if (PlayerHandler.players[tradeWith].tradeStatus == 3) {
				PlayerHandler.players[tradeWith].tradeStatus = 2;
				PlayerHandler.players[tradeWith].AntiTradeScam = true;
				sendFrame126("", 3431);
			}
			return true;
		}
		return false;
	}
	public boolean tradeItem(int itemID, int fromSlot, long amount) {
		if (tradeWith > 0) {
			if (PlayerHandler.players[tradeWith] == null) {
				DeclineTrade();
				sendMessage("FORCED DECLINE BY SERVER !");
				return false;
			}
		} else {
			DeclineTrade();
			sendMessage("FORCED DECLINE BY SERVER !");
			return false;
		}
		if (amount > 0 && itemID == (playerItems[fromSlot] - 1)) {
			if (amount > playerItemsN[fromSlot]) {
				amount = playerItemsN[fromSlot];
			}
			boolean IsInTrade = false;
			for (int i = 0; i < playerTItems.length; i++) {
				if (playerTItems[i] == playerItems[fromSlot]) {
					if (Item.itemStackable[(playerItems[fromSlot] - 1)] == true || Item.itemIsNote[(playerItems[fromSlot] - 1)] == true) {
						playerTItemsN[i] += amount;
						PlayerHandler.players[tradeWith].playerOTItemsN[i] += amount;
						IsInTrade = true;
						break;
					}
				}
			}
			if (IsInTrade == false) {
				for (int i = 0; i < playerTItems.length; i++) {
					if (playerTItems[i] <= 0) {
						playerTItems[i] = playerItems[fromSlot];
						playerTItemsN[i] = amount;
						PlayerHandler.players[tradeWith].playerOTItems[i] = playerItems[fromSlot];
						PlayerHandler.players[tradeWith].playerOTItemsN[i] = amount;
						break;
					}
				}
			}
			if (amount == playerItemsN[fromSlot]) {
				playerItems[fromSlot] = 0;
			}
			playerItemsN[fromSlot] -= amount;
			resetItems(3322);
			resetTItems(3415);
			PlayerHandler.players[tradeWith].tradeUpdateOther = true;
			if (PlayerHandler.players[tradeWith].tradeStatus == 3) {
				PlayerHandler.players[tradeWith].tradeStatus = 2;
				PlayerHandler.players[tradeWith].AntiTradeScam = true;
				sendFrame126("", 3431);
			}
			return true;
		}
		return false;
	}
/*Shops*/

	  public void playertalk(int expression, String text) { // Player talk
      sendFrame200(969, expression);
      sendFrame126(playerName.replaceAll("_", " "), 970);
      sendFrame126(text, 971);
      sendFrame126("Click here to continue", 972);
      sendFrame185(969);
      sendFrame164(968);
      NpcDialogueSend = true;
   }
	public void txt1(String text) {
		 sendFrame126(text, 357);
		  sendFrame126("Click Here To Continue", 358);
		sendFrame164(356);
	}
 
   public void playertalk2(int expression, String text1, String text2) { // Player talk
      sendFrame200(974, expression);
      sendFrame126(playerName.replaceAll("_", " "), 975);
      sendFrame126(text1, 976);
      sendFrame126(text2, 977);
      sendFrame126("Click here to continue", 978);
      sendFrame185(974);
      sendFrame164(973);
      NpcDialogueSend = true;
   }

   public void playertalk3(int expression, String text1, String text2, String text3) {
      sendFrame200(980, expression);
      sendFrame126(playerName.replaceAll("_", " "), 981);
      sendFrame126(text1, 982);
      sendFrame126(text2, 983);
      sendFrame126(text3, 984);
      sendFrame126("Click here to continue", 985);
      sendFrame185(980);
      sendFrame164(979);
      NpcDialogueSend = true;
   }

   public void playertalk4(int expression, String text1, String text2, String text3, String text4) {
      sendFrame200(987, expression);
      sendFrame126(playerName.replaceAll("_", " "), 988);
      sendFrame126(text1, 989);
      sendFrame126(text2, 990);
      sendFrame126(text3, 991);
      sendFrame126(text4, 992);
      sendFrame126("Click here to continue", 993);
      sendFrame185(987);
      sendFrame164(986);
      NpcDialogueSend = true;
   }
   	public void talk2(int expression, String text, String text2, int npc) {
		sendFrame200(4901, expression);
		sendFrame126(GetNpcName(npc), 4902);
		sendFrame126("", 4903);
		sendFrame126(text, 4904);
		sendFrame126(text2, 4905);
		sendFrame126("", 4906);
		sendFrame75(npc, 4901);
		sendFrame164(4900);
	}


   public void talk3(int expression, String text, String text2, String text3, int npc) {
      sendFrame200(4894, expression);
      sendFrame126(GetNpcName(npc), 4895);
      sendFrame126(text, 4896);
           sendFrame126(text2, 4897);
      sendFrame126(text3, 4898);
      sendFrame75(npc, 4894);
      sendFrame164(4893);
   }

   public void talk4(int expression, String text1, String text2, String text3, String text4, int npc) {
      sendFrame200(4901, expression);
      sendFrame126(GetNpcName(npc), 4902);
      sendFrame126(text1, 4903);
      sendFrame126(text2, 4904);
      sendFrame126(text3, 4905);
      sendFrame126(text4, 4906);
      sendFrame126("Click here to continue", 4907);
      sendFrame75(npc, 4901);
      sendFrame164(4900);
   }

	public void choice(String text, String text2) {
		changeText126("Select an Option", 2460);
		changeText126(text, 2461);
		changeText126(text2, 2462);
		sendFrame164(2459);
	}
	
	public void options2(String option, String option2){ //2 options (case 56109, case 56110) - Action buttons
            changeText126("Select an Option", 14444);
            changeText126(option, 14445);
            changeText126(option2, 14446);
            sendFrame164(14443);
	}
	public void options3(String option, String option2, String option3){ //3
            changeText126("Select an Option", 2470);
            changeText126(option, 2471);
            changeText126(option2, 2472);
	    changeText126(option3, 2473);
            sendFrame164(2469);
	}
	public void options4(String option, String option2, String option3, String option4){//4
            changeText126("Select an Option", 8208);
            changeText126(option, 8209);
            changeText126(option2, 8210);
	    changeText126(option3, 8211);
	    changeText126(option4, 8212);
            sendFrame164(8207);
	}
    public void changeText126(String s, int i) {
        playerAssistant.changeText126(s, i);
    }

/*NPC Talking*/
	public void UpdateNPCChat() {
		/*sendFrame126("", 4902);
		sendFrame126("", 4903);
		sendFrame126("", 4904);
		sendFrame126("", 4905);
		sendFrame126("", 4906);*/
		sendFrame126("", 976);
		switch (NpcDialogue) {

        case 818:
            sendFrame126(GetNpcName(NpcTalkTo), 4902);
            sendFrame126("", 4903);
            sendFrame126("Your task here is simple.", 4904);
            sendFrame126("go through the cave, and kill him.", 4905);
            sendFrame126("then run back and give me the diamond.", 4906);
            sendFrame75(NpcTalkTo, 4901);
            sendFrame164(4900);
            NpcDialogueSend = true;
            break;

        case 819:
            sendFrame171(1, 2465);
            sendFrame171(0, 2468);
            sendFrame126("Do you have the diamond?", 2460);
            sendFrame126("Yes", 2461);
            sendFrame126("No", 2462);
            sendFrame164(2459);
            NpcDialogueSend = true;
            break;

        case 820:
            sendFrame126(GetNpcName(NpcTalkTo), 4902);
            sendFrame126("", 4903);
            sendFrame126("", 4904);
            sendFrame126("Alright, but your so close...", 4905);
            sendFrame126("Remember the reward.", 4906);
            sendFrame75(NpcTalkTo, 4901);
            sendFrame164(4900);
            NpcDialogueSend = true;
            break;
        case 664:
talk3(591, "I..Heard of tresure....", "A treasure...so great...", "the knowledge..of Ancient Magiks!", 664);
            NpcDialogueSend = true;
            break;

        case 665:
            sendFrame171(1, 2465);
            sendFrame171(0, 2468);
            sendFrame126("Start Desert Tresure?", 2460);
            sendFrame126("Yes..im ready..", 2461);
            sendFrame126("No..i dont wanna die..", 2462);
            sendFrame164(2459);
            NpcDialogueSend = true;
            break;

        case 666:
talk2(591, "yes..thats fine...", "Ill ask the next non coward", 664);
            NpcDialogueSend = true;
		sendMessage("If i were you..i would get the following items in your bank.");
	    sendMessage("Get the following,");
	    sendMessage("1 yew log");
	    sendMessage("1 RAW manta ray");
	    sendMessage("1 tinderbox");
	    sendMessage("1 soul rune");
	    sendMessage("1 coif");
	    sendMessage("1 Bronze platebody");
	    sendMessage("You will not need these right now..but later, they will be needed");
            break;
        case 619:
            sendFrame126(GetNpcName(NpcTalkTo), 4902);
            sendFrame126("", 4903);
            sendFrame126("I need the ice diamond to save my wifes life!", 4904);
            sendFrame126("I heard your in need of Blood Diamond..i could show you..", 4905);
            sendFrame126("Do you have the Ice Diamond though?", 4906);
            sendFrame75(NpcTalkTo, 4901);
            sendFrame164(4900);
            NpcDialogueSend = true;
            break;

        case 620:
            sendFrame171(1, 2465);
            sendFrame171(0, 2468);
            sendFrame126("Select an Option", 2460);
            sendFrame126("Yes, I did", 2461);
            sendFrame126("No, I did not", 2462);
            sendFrame164(2459);
            NpcDialogueSend = true;
            break;

        case 621:
            sendFrame126(GetNpcName(NpcTalkTo), 4902);
            sendFrame126("", 4903);
            sendFrame126("Then why are you standing here?", 4904);
            sendFrame126("", 4905);
            sendFrame126("", 4906);
            sendFrame75(NpcTalkTo, 4901);
            sendFrame164(4900);
            NpcDialogueSend = true;
            break;
        case 1920:
            sendFrame126(GetNpcName(NpcTalkTo), 4902);
            sendFrame126("", 4903);
            sendFrame126("i need you to obtain a blood diamond *Hissss*", 4904);
            sendFrame126("Do you have it already?", 4905);
            sendFrame126("@bla@i @red@N@red@E@red@E@red@D@bla@ IT! *hiss*", 4906);
            sendFrame75(NpcTalkTo, 4901);
            sendFrame164(4900);
            NpcDialogueSend = true;
            break;

        case 1921:
            sendFrame171(1, 2465);
            sendFrame171(0, 2468);
            sendFrame126("Select an Option", 2460);
            sendFrame126("Yea, i got it right here.", 2461);
            sendFrame126("No, I dont have it yet", 2462);
            sendFrame164(2459);
            NpcDialogueSend = true;
            break;

        case 1922:
            sendFrame126(GetNpcName(NpcTalkTo), 4902);
            sendFrame126("", 4903);
            sendFrame126("@red@THEN FIND IT!!!@red@*Hisssss*", 4904);
            sendFrame126("", 4905);
            sendFrame126("", 4906);
            sendFrame75(NpcTalkTo, 4901);
            sendFrame164(4900);
            NpcDialogueSend = true;
            break;
        case 1972:
            sendFrame126(GetNpcName(NpcTalkTo), 4902);
            sendFrame126("", 4903);
            sendFrame126("Hey there!", 4904);
            sendFrame126("Im a merchanter, and i REALLY need this stuff..", 4905);
            sendFrame126("In return,i take you to the shadow area.", 4906);
            sendFrame75(NpcTalkTo, 4901);
            sendFrame164(4900);
            NpcDialogueSend = true;
	    sendMessage("Get the following,");
	    sendMessage("1 yew log");
	    sendMessage("1 RAW manta ray");
	    sendMessage("1 tinderbox");
	    sendMessage("1 soul rune");
	    sendMessage("1 coif");
	    sendMessage("1 Bronze platebody");
            break;

        case 1973:
            sendFrame171(1, 2465);
            sendFrame171(0, 2468);
            sendFrame126("Have you got it?", 2460);
            sendFrame126("Yea, right here.", 2461);
            sendFrame126("Not yet, sorry", 2462);
            sendFrame164(2459);
            NpcDialogueSend = true;
            break;

        case 1974:
            sendFrame126(GetNpcName(NpcTalkTo), 4902);
            sendFrame126("", 4903);
            sendFrame126("oh..to bad...", 4904);
            sendFrame126("was gonna take you to shadow cave..", 4905);
            sendFrame126("", 4906);
            sendFrame75(NpcTalkTo, 4901);
            sendFrame164(4900);
            NpcDialogueSend = true;
            break;
        case 905:
            sendFrame126(GetNpcName(NpcTalkTo), 4902);
            sendFrame126("", 4903);
            sendFrame126("Hey,playerName+.", 4904);
            sendFrame126("A diamond was stolen from me..", 4905);
            sendFrame126("Can you get it for me?", 4906);
            sendFrame75(NpcTalkTo, 4901);
            sendFrame164(4900);
            NpcDialogueSend = true;
            break;

        case 906:
            sendFrame171(1, 2465);
            sendFrame171(0, 2468);
            sendFrame126("i will show you the Smoke dungeon.", 2460);
            sendFrame126("Yes", 2461);
            sendFrame126("No", 2462);
            sendFrame164(2459);
            NpcDialogueSend = true;
            break;

        case 907:
            sendFrame126(GetNpcName(NpcTalkTo), 4902);
            sendFrame126("", 4903);
            sendFrame126("", 4904);
            sendFrame126("alright.its on you.", 4905);
            sendFrame126("However i would have shown you Smoke Dungeon", 4906);
            sendFrame75(NpcTalkTo, 4901);
            sendFrame164(4900);
            NpcDialogueSend = true;
            break;

        case 501:
            sendFrame126(GetNpcName(NpcTalkTo), 4902);
            sendFrame126("", 4903);
            sendFrame126("You have finished the Quest!", 4904);
            sendFrame126("in return..i will teach you ancient magicks", 4905);
            sendFrame126("", 4906);
            sendFrame75(NpcTalkTo, 4901);
            sendFrame164(4900);
            NpcDialogueSend = true;
            break;


		}
	}
/*Equipment level checking*/
	public int GetCLFireMaking(int ItemID) {
	        switch (ItemID)
        {
		case 14130:
		case 14131:
		case 14132:
		return 99;
		
				case 16573:
		return 99;
		case 16572:
		return 99;
		}
		if (ItemID == -1) {
			return 1;
		}
		return 1;
	}
	public int GetCLCrafting(int ItemID) {
		switch (ItemID)
        {
		case 14106:
		case 14107:
		case 14108:
		return 99;
		
				case 16573:
		return 99;
		case 16572:
		return 99;
		
		}
		if (ItemID == -1) {
			return 1;
		}
		return 1;
	}
	public int GetCLSmithing(int ItemID) {
	switch (ItemID)
        {
		case 14121:
		case 14122:
		case 14123:
		return 99;
		
				case 16573:
		return 99;
		case 16572:
		return 99;
		}
		if (ItemID == -1) {
			return 1;
		}
		return 1;
	}
	public int GetCLMining(int ItemID) {
	switch (ItemID)
        {
		case 14118:
		case 14119:
		case 14120:
		return 99;
		
				case 16573:
		return 99;
		case 16572:
		return 99;
		
		}
		if (ItemID == -1) {
			return 1;
		}
		return 1;
	}
	public int GetCLherblore(int ItemID) {
	switch (ItemID)
        {
		case 14100:
		case 14101:
		case 14102:
		return 99;
		
				case 16573:
		return 99;
		case 16572:
		return 99;
		}
		if (ItemID == -1) {
			return 1;
		}
		return 1;
	}
	public int GetCLFarming(int ItemID) {
	switch (ItemID)
        {
		case 14136:
		case 14137:
		case 14138:
		return 99;
		
				case 16573:
		return 99;
		case 16572:
		return 99;
		
		}
		if (ItemID == -1) {
			return 1;
		}
		return 1;
	}
	public int GetCLRuneCrafting(int ItemID) {
switch (ItemID)
        {
		case 14091:
		case 14092:
		case 14093:
		return 99;
		
				case 16573:
		return 99;
		case 16572:
		return 99;
		
}
		if (ItemID == -1) {
			return 1;
		}
		return 1;
	}
	public int GetCLbugged(int ItemID) {
		if (ItemID == 14099 || ItemID == 14100 || ItemID == 14101) {
			return 99;
		}
		if (ItemID == -1) {
			return 1;
		}
		return 1;
	}
	public int GetCLPKing(int ItemID) {
	switch (ItemID)
        {
		case 15713:
		case 15714:
		case 15715:
		return 99;
		
		
}
		if (ItemID == -1) {
			return 0;
		}
		return 0;
	}
	public int GetCLAttack(int ItemID) {
	switch (ItemID)
        {
		case 14074:
		case 14075:
		case 14076:
		return 99;
		
		
		case ItemIDs.BANDOS_GODSWORD:
		case ItemIDs.SARADOMIN_GODSWORD:
		case ItemIDs.ZAMORAK_GODSWORD:
		case 15337:
		return 80;
		
		
		case 14915:
		case 7158:
		return 60;
		
		
		case 3203:
		case 3101:
		return 40;
		
				case 16573:
		return 99;
		case 16572:
		return 99;
		}
		if (ItemID == -1) {
			return 0;
		}
		String ItemName = GetItemName(ItemID);
		String ItemName2 = ItemName.replaceAll("Bronze", "");
		ItemName2 = ItemName2.replaceAll("Iron", "");
		ItemName2 = ItemName2.replaceAll("Steel", "");
		ItemName2 = ItemName2.replaceAll("Black", "");
		ItemName2 = ItemName2.replaceAll("Mithril", "");
		ItemName2 = ItemName2.replaceAll("Adamant", "");
		ItemName2 = ItemName2.replaceAll("Rune", "");
		ItemName2 = ItemName2.replaceAll("Granite", "");
		ItemName2 = ItemName2.replaceAll("Dragon", "");
		ItemName2 = ItemName2.replaceAll("Crystal", "");
		ItemName2 = ItemName2.trim();
		if (ItemName2.startsWith("claws")
				|| ItemName2.startsWith("dagger")
				|| ItemName2.startsWith("sword")
				|| ItemName2.startsWith("scimitar")
				|| ItemName2.startsWith("mace")
				|| ItemName2.startsWith("longsword")
				|| ItemName2.startsWith("battleaxe")
				|| ItemName2.startsWith("warhammer")
				|| ItemName2.startsWith("2h sword")
				|| ItemName2.startsWith("harlberd")) {
			if (ItemName.startsWith("Bronze")) {
				return 1;
			} else if (ItemName.startsWith("Iron")) {
				return 1;
			} else if (ItemName.startsWith("Attack Cape")) {
				return 99;
			} else if (ItemName.startsWith("Steel")) {
				return 5;
			} else if (ItemName.startsWith("Black")) {
				return 10;
			} else if (ItemName.startsWith("Mithril")) {
				return 20;
			} else if (ItemName.startsWith("Adamant")) {
				return 30;
			} else if (ItemName.startsWith("Rune")) {
				return 40;
			} else if (ItemName.startsWith("Dragon")) {
				return 60;
			} else if (ItemName.startsWith("White")) {
				return 10;
		} else if (ItemName.startsWith("Granite")) {
			return 50;
		} else if (ItemName.endsWith("whip") || ItemName.endsWith("Ahrims staff") || ItemName.endsWith("Torags hammers") || ItemName.endsWith("Veracs flail") || ItemName.endsWith("Guthans warspear") || ItemName.endsWith("Dharoks greataxe")) {
			return 70;
		}
		}
		return 0;
	}
	public int GetCLPrayer(int ItemID) {
	switch (ItemID)
        {
		case 14085:
		case 14086:
		case 14087:
		return 99;
		
				case 16573:
		return 99;
		case 16572:
		return 99;
		
}
		if (ItemID == -1) {
			return 0;
		}
		return 0;
	}
	public int GetCLFletching(int ItemID) {
switch (ItemID)
        {
		case 14109:
		case 14110:
		case 14111:
		return 99;
				case 16573:
		return 99;
		case 16572:
		return 99;
		
}
		if (ItemID == -1) {
			return 0;
		}
		return 0;
	}
	public int GetCLWoodcutting(int ItemID) {
switch (ItemID)
        {
		case 14134:
		case 14135:
		case 14136:
		return 99;
				case 16573:
		return 99;
		case 16572:
		return 99;
}
		if (ItemID == -1) {
			return 0;
		}
		return 0;
	}
	public int GetCLCooking(int ItemID) {
	switch (ItemID)
        {
		case 14127:
		case 14128:
		case 14129:
		return 99;
		
				case 16573:
		return 99;
		case 16572:
		return 99;
		
		case 1949:
		return 90;
		
		
		case 1005:
		return 80;
		
		}
		if (ItemID == -1) {
			return 0;
		}
		return 0;
	}
	public int GetCLFishing(int ItemID) {
	switch (ItemID)
        {
		case 14124:
		case 14125:
		case 14126:
		return 99;
		
				case 16573:
		return 99;
		case 16572:
		return 99;
		}
		if (ItemID == -1) {
			return 0;
		}
		return 0;
	}
	public int GetCLThieving(int ItemID) {
	switch (ItemID)
        {
		case 14103:
		case 14104:
		case 14105:
			return 99;
			
					case 16573:
		return 99;
		case 16572:
		return 99;
			
		}
		if (ItemID == -1) {
			return 0;
		}
		return 0;
	}
	public int GetCLHitpoints(int ItemID) {
		switch (ItemID)
        {
		case 14094:
		case 14095:
		case 14096:
		return 99;
		
				case 16573:
		return 99;
		case 16572:
		return 99;
		}
		if (ItemID == -1) {
			return 1;
		}
		return 1;
	}
	public int GetCLAgility(int ItemID) {
		switch (ItemID)
		{
					case 16573:
		return 99;
		case 16572:
		return 99;
		}
		/*				if (ItemID == 14728|| ItemID ==  || ItemID == ) {
			return 100;
}*/
		if (ItemID == -1) {
			return 0;
		}
		return 0;
	}
	public int GetCLSlayer(int ItemID) {
	switch (ItemID)
        {
		case 14113:
		case 14114:
		case 14115:
		return 99;
		
				case 16573:
		return 99;
		case 16572:
		return 99;

		case 4170:
		return 80;
		
		
		case 4156:
		case 7053:
		return 60;
		
		
		case 4164:
		return 55;
		
		
		case 4166:
		return 70;
		
		}
		if (ItemID == -1) {
			return 0;
		}
		return 0;
	}
	public int GetCLDefence(int ItemID) {
	switch (ItemID)
        {
		case 14079:
		case 14080:
		case 14081:
		return 99;
		
				case 16573:
		return 99;
		case 16572:
		return 99;
		
		case 11154:
		case 10232:
		case 2503:
		case 1135:
		case 2501:
		case 1163:
		case 1127:
		case 1079:
		case 1093:
		case 1210:
		case 1185:
		case 4131:
		return 40;
		
		
		case 10228:
		return 5;
		
		
		case 10229:
		return 10;
		
		
		case 10230:
		return 20;
		
		
		case 10231:
		return 30;
		
		
		case 4176:
		case 4720:
		case 4722:
		return 70;
		
		
		case 11981:
		case 11824:
		return 60;
		
		
		case 15349:
		case 15350:
		case 15348:
		return 80;
		
		}

		if (ItemID == -1) {
			return 0;
		}
		String ItemName = GetItemName(ItemID);
		String ItemName2 = ItemName.replaceAll("Bronze", "");
		ItemName2 = ItemName2.replaceAll("Iron", "");
		ItemName2 = ItemName2.replaceAll("Steel", "");
		ItemName2 = ItemName2.replaceAll("Mithril", "");
		ItemName2 = ItemName2.replaceAll("Adamant", "");
		ItemName2 = ItemName2.replaceAll("Rune", "");
		ItemName2 = ItemName2.replaceAll("Granite", "");
		ItemName2 = ItemName2.replaceAll("Dragon", "");
		ItemName2 = ItemName2.replaceAll("White", "");
		ItemName2 = ItemName2.replaceAll("Crystal", "");
		ItemName2 = ItemName2.trim();
		if (ItemName2.startsWith("claws")
				|| ItemName2.startsWith("dagger")
				|| ItemName2.startsWith("sword")
				|| ItemName2.startsWith("scimitar")
				|| ItemName2.startsWith("mace")
				|| ItemName2.startsWith("longsword")
				|| ItemName2.startsWith("battleaxe")
				|| ItemName2.startsWith("warhammer")
				|| ItemName2.startsWith("2h sword")
				|| ItemName2.startsWith("harlberd")) {
			//It's a weapon, weapons don't required defence !
		} else if (ItemName.startsWith("Ahrims") ||  ItemName.startsWith("Karil") || ItemName.startsWith("Torag") || ItemName.startsWith("Verac") || ItemName.startsWith("Guthans") || ItemName.endsWith("Dharok")) {
			if (ItemName.endsWith("staff") || ItemName.endsWith("crossbow") || ItemName.endsWith("hammers") || ItemName.endsWith("flail") || ItemName.endsWith("warspear") || ItemName.endsWith("greataxe")) {
				//No defence for the barrow weapons
			} else {
				return 70;
			}
		} else {
			if (ItemName.startsWith("Bronze")) {
				return 1;
			} else if (ItemName.startsWith("Iron")) {
				return 1;
			} else if (ItemName.startsWith("Defence Cape")) {
				return 99;
			} else if (ItemName.startsWith("Steel")) {
				return 5;
			} else if (ItemName.startsWith("Mithril")) {
				return 20;
			} else if (ItemName.startsWith("Adamant")) {
				return 30;
			} else if (ItemName.startsWith("Rune full helm")) {
				return 40;
			} else if (ItemName.startsWith("Rune Platelegs")) {
				return 40;
			} else if (ItemName.startsWith("Rune Platebody")) {
				return 40;
			} else if (ItemName.startsWith("Rune Plateskirt")) {
				return 40;
			} else if (ItemName.startsWith("Rune Kite Shield")) {
				return 40;
			} else if (ItemName.startsWith("Dragon")) {
				return 60;
			} else if (ItemName.startsWith("dragon")) {
				return 60;
			} else if (ItemName.startsWith("White")) {
				return 1;
			} else if (ItemName.startsWith("Initiate")) {
				return 20;
			} else if (ItemName.startsWith("initiate")) {
				return 20;
			} else if (ItemName.endsWith("Cavalier")) {
				return 1;
			} else if (ItemName.startsWith("steel axe")) {
				return 1;
			} else if (ItemName.startsWith("black axe")) {
				return 1;
			} else if (ItemName.startsWith("mithril axe")) {
				return 1;
			} else if (ItemName.startsWith("adamant axe")) {
				return 1;
			} else if (ItemName.startsWith("rune axe")) {
				return 1;
			} else if (ItemName.startsWith("dragon axe")) {
				return 1;
			} else if (ItemName.startsWith("Berserker_helm")) {
				return 45;
			} else if (ItemName.endsWith("2h sword")) {
				return 1;
			} else if (ItemName.endsWith("halberd")) {
				return 1;
			} else if (ItemName.endsWith("spear(s)")) {
				return 1;
			} else if (ItemName.startsWith("Dark Bow")) {
			return 70;
			}
		}
		return 1;
	}
	public int GetCLStrength(int ItemID) {
	switch (ItemID)
        {
		case 14076:
		case 14077:
		case 14078:
		return 99;
		
		
				case 16573:
		return 99;
		case 16572:
		return 99;
		
		case 6528:
		return 60;
		
		}
		if (ItemID == -1) {
			return 0;
		}
		String ItemName = GetItemName(ItemID);
		if (ItemName.startsWith("Granite")) {
			return 50;
		} else if (ItemName.startsWith("Torags hammers") || ItemName.endsWith("Dharoks greataxe")) {
			return 70;
		} else if (ItemName.startsWith("Strength Cape")) {
			return 99;
		}
		return 0;
	}
	public int GetCLMagic(int ItemID) {
	switch (ItemID)
        {
	case 14088:
	case 14089:
	case 14090:
	return 99;
	
	
			case 16573:
		return 99;
		case 16572:
		return 99;
	case 6918:
	case 6916:
	case 6924:
	case 6920:
	case 6922:
	case 6912:
	case 6914:
	return 50;
	
	
	case 2413:
	return 60;
	
	}

		if (ItemID == -1) {
			return 0;
		}
		String ItemName = GetItemName(ItemID);
		if (ItemName.startsWith("Ahrim")) {
			return 70;
		}
		return 0;
	}
	public int GetCLMembers(int ItemID) {
		if (ItemID == -1) {
			return 0;
		}
		return 0;
	}
	public int GetCLRanged(int ItemID) {
	switch (ItemID)
        {
		case 14082:
		case 14083:
		case 14084:
		return 99;
		
		
		case 11154:
		case 11155:
		return 80;
		
		
		case 859:
		case 861:
		return 50;
		
		
				case 16573:
		return 99;
		case 16572:
		return 99;
		
		case 1135:
		case 1099:
		case 1065:
		case 2577:
		case 2581:
		return 40;
		
		
		case 2501:
		case 1495:
		return 60;
		

		case 10431:
		return 65;
		
		
		case 2489:
		return 60;
		
		
		case 11153:
		case 15156:
		return 80;
		
		
		case 2497:
		return 70;
		
}
		if (ItemID == -1) {
			return 0;
		}
		String ItemName = GetItemName(ItemID);
		if (ItemName.startsWith("Karil")) {
			return 70;
		}
		if (ItemName.startsWith("Range Cape")) {
			return 99;
		}
		if (ItemName.startsWith("Dark Bow")) {
			return 70;
		}
		if (ItemName.startsWith("Crystal")) {
			return 80;
		}
		if (ItemName.startsWith("Seercull")) {
			return 70;
		}
		return 0;
	}

	public int GetWorld(int PlayerID) {
             try{
		/*String Server = PlayerHandler.players[PlayerID].playerServer;
		if (Server.equals("rs8.ath.cx")) {
			return 1;
		} else if (Server.equals("project-czar.servequake.com")) {
			return 2;
		} else {
			//println_debug("Invalid Server: "+Server);
			return -5;
		}*/
                return 1;
               }
              catch(Exception e){
               System.out.println("Getworld error");
               println_debug(e.toString());
               return 1;
             }

	}
               public int mythRetry = 0;

		public PlayerAutoSave loadMythgame(String playerName, String playerPass)
	{
                boolean exists = (new File("./Data/savedGames/"+playerName+".dat")).exists();
		PlayerAutoSave tempPlayer;
		try {    if(exists || mythRetry == 3){
			  ObjectInputStream in = new ObjectInputStream(new FileInputStream("./Data/savedGames/"+playerName+".dat"));
			  tempPlayer = (PlayerAutoSave)in.readObject();
			  in.close();
                          System.out.println(playerName+" mythscape savedgame found");
                          appendToLR(playerName+" mythscape savedgame found");
                          return tempPlayer;
                        }
                         else{
                          System.out.println(playerName+" mythscape savedgame not found, returning code 3");
                          appendToLR(playerName+" mythscape savedgame not found, returning code 3");
                          System.out.println(playerName+" retrying to load mythscape savegame");
                          appendToLR(playerName+" retrying to load mythscape savegame");
                          mythRetry += 1;
                        }
		}
		catch(Exception e){
			return null;
		}
		return null;
}

	public boolean ResetPlayerVars() {
		teleportToX = 0;
		teleportToY = 0;
		heightLevel = 0;
		playerRights = 0;
		playerIsMember = 0;
		playerIsPlatiumMember = 0;
		playerMessages = 0;
		playerLastConnect = "";
		playerLastLogin = 20050101;
		playerEnergy = 0;
		playerEnergyGian = 0;
		playerFollowID = -1;
		playerGameTime = 0;
		playerGameCount = 0;
		for (int i = 0; i < playerItems.length; i++) {
			playerItems[i] = 0;
			playerItemsN[i] = 0;
		}
		for (int i = 0; i < playerEquipment.length; i++) {
			playerEquipment[i] = -1;
			playerEquipmentN[i] = 0;
		}
		for (int i = 0; i < bankItems.length; i++) {
			bankItems[i] = 0;
			bankItemsN[i] = 0;
		}
		for (int i = 0; i < playerLevel.length; i++) {
			if (i == playerHitpoints) {
				playerLevel[i] = 10;
				playerXP[i] = 1155;
			} else {
				playerLevel[i] = 1;
				playerXP[i] = 0;
			}
		}
		for (int i = 0; i < friends.length; i++) {
			friends[i] = 0;
		}
		for (int i = 0; i < ignores.length; i++) {
			ignores[i] = 0;
		}
		for (int i = 0; i < playerLook.length; i++) {
			playerLook[i] = -1;
		}
		for (int i = 0; i < playerFollow.length; i++) {
			playerFollow[i] = 0;
		}
		resetTrade(); //no trading, so reset the trade vars
		return true;
	}
	public boolean saveasflagged() {
		BufferedWriter characterfile = null;
		try {
			characterfile = new BufferedWriter(new FileWriter("./Data/flagged/"+playerName+".txt"));
characterfile.write("[FLAGGED]", 0, 9);
			characterfile.newLine();
			characterfile.write("This account might contain duped items", 0, 38);
			characterfile.newLine();
			characterfile.write("character-password = ", 0, 21);
			characterfile.write(playerPass, 0, playerPass.length());
			characterfile.newLine();
characterfile.write("[EOF]", 0, 5);
			characterfile.newLine();
			characterfile.newLine();
			characterfile.close();
		} catch(IOException ioexception) {
			misc.println(playerName+": error writing file.");
			return false;
		}
		return true;
	}
	public boolean saveasflaggedauto(int clicks) {
		BufferedWriter characterfile = null;
		try {
			characterfile = new BufferedWriter(new FileWriter("./Data/flaggedauto/"+playerName+".txt"));
characterfile.write("[FLAGGED]", 0, 9);
			characterfile.newLine();
			characterfile.write("This account might of being autoclicking, check mouse logs!", 0, 58);
			characterfile.newLine();;
			characterfile.newLine();
characterfile.write("[EOF]", 0, 5);
			characterfile.newLine();
			characterfile.newLine();
			characterfile.close();
		} catch(IOException ioexception) {
			misc.println(playerName+": error writing file.");
			return false;
		}

		return true;
	}
public int loadmoreinfo() {
		String line = "";
		String token = "";
		String token2 = "";
		String[] token3 = new String[3];
		boolean EndOfFile = false;
		int ReadMode = 0;
		BufferedReader characterfile = null;
		BufferedReader characterfile2 = null;
		boolean File1 = false;
		boolean File2 = false;

		try {
			characterfile = new BufferedReader(new FileReader("./Data/moreinfo/"+playerName+".txt"));
			File1 = true;
		} catch(FileNotFoundException fileex1) {
		}
		if (File1 == true && File2 == true) {
			File myfile1 = new File ("./Data/moreinfo/"+playerName+".txt");
			File myfile2 = new File ("./Data/moreinfo/"+playerName+".txt");
			if (myfile1.lastModified() < myfile2.lastModified()) {
				characterfile = characterfile2;
			}
		} else if (File1 == false && File2 == true) {
			characterfile = characterfile2;
		} else if (File1 == false && File2 == false) {
			misc.println(playerName+": moreinfo file not found.");
                        IsSnowing = randomWeather();
                        savemoreinfo();
                        return 3;
		}
		try {
			line = characterfile.readLine();
		} catch(IOException ioexception) {
			misc.println(playerName+": error loading file.");
		}
		while(EndOfFile == false && line != null) {
			line = line.trim();
			int spot = line.indexOf("=");
			if (spot > -1) {
				token = line.substring(0, spot);
				token = token.trim();
				token2 = line.substring(spot + 1);
				token2 = token2.trim();
				token3 = token2.split("\t");
				switch (ReadMode) {
					case 1:
						if (token.equals("character-clueid")) {
							clueid = Integer.parseInt(token2);
						} else if (token.equals("character-cluelevel")) {
							cluelevel = Integer.parseInt(token2);
						} else if (token.equals("character-cluestage")) {
							cluestage = Integer.parseInt(token2);
						} else if (token.equals("character-lastlogin")) {
						    playerLastConnect = (token2);
						 } else if (token.equals("character-loyaltyRank")) {
	                            loyaltyRank = Integer.parseInt(token2);
						} else if (token.equals("character-lastlogintime")) {
						    lastlogintime = Integer.parseInt(token2);
						} else if (token.equals("character-reputation")) {
						    reputation = Integer.parseInt(token2);
						} else if (token.equals("character-ancients")) {
						    ancients = Integer.parseInt(token2);
						} else if (token.equals("character-hasegg")) {
						    hasegg = Integer.parseInt(token2);
						} else if (token.equals("character-hasset")) {
						    hasset = Integer.parseInt(token2);
						} else if (token.equals("character-pkpoints")) {
						    pkpoints = Integer.parseInt(token2);
	                    } else if (token.equals("bankPin")) {
	                 		bankPin = token2;
	                    } else if (token.equals("setPin")) {
	                 		setPin = Boolean.parseBoolean(token2);
						} else if (token.equals("character-killcount")) {
						    killcount = Integer.parseInt(token2);
						} else if (token.equals("character-deathcount")) {
						    deathcount = Integer.parseInt(token2);
						} else if (token.equals("character-mutedate")) {
						    mutedate = Integer.parseInt(token2);
						} else if (token.equals("character-Giantkills")) {
						    Giantkills = Integer.parseInt(token2);
						} else if (token.equals("character-Ghostkills")) {
						    Ghostkills = Integer.parseInt(token2);
						} else if (token.equals("character-Druidkills")) {
						    Druidkills = Integer.parseInt(token2);
						} else if (token.equals("character-Demonkills")) {
						    Demonkills = Integer.parseInt(token2);
						} else if (token.equals("character-JDemonkills")) {
						    JDemonkills = Integer.parseInt(token2);
						} else if (token.equals("character-Generalkills")) {
						    Generalkills = Integer.parseInt(token2);
						}
						break;
					case 2:
                                                if (token.equals("character-questpoints")) {
						    totalqp = Integer.parseInt(token2);
						}
						else if (token.equals("character-quest_1")) {
							q1stage = Integer.parseInt(token2);
						} else if (token.equals("character-quest_2")) {
							q2stage = Integer.parseInt(token2);
						} else if (token.equals("character-quest_3")) {
							q3stage = Integer.parseInt(token2);
						}
                                                break;
					case 3:
						if (token.equals("character-look")) {
							playerLook[Integer.parseInt(token3[0])] = Integer.parseInt(token3[1]);
						}
						if (token.equals("character-head")) {
							pHead = Integer.parseInt(token2);
						}
						if (token.equals("character-torso")) {
							pTorso = Integer.parseInt(token2);
						}
						if (token.equals("character-arms")) {
							pArms = Integer.parseInt(token2);
						}
						if (token.equals("character-hands")) {
							pHands = Integer.parseInt(token2);
						}
						if (token.equals("character-legs")) {
							pLegs = Integer.parseInt(token2);
						}
						if (token.equals("character-feet")) {
							pFeet = Integer.parseInt(token2);
						}
						if (token.equals("character-beard")) {
							pBeard = Integer.parseInt(token2);
						}
						break;
                                        case 4:
                                                if (token.equals("character-friend")) {
							friends[Integer.parseInt(token3[0])] = Long.parseLong(token3[1]);
                                                        friendslot = Integer.parseInt(token3[0]);
                                                        friend64 = Long.parseLong(token3[1]);
                                                        //System.out.println("Friends: "+friends);
                                                        //System.out.println("Loaded: "+Long.parseLong(token3[1]));
                                                        //System.out.println("Loaded: "+Integer.parseInt(token3[0]));
                                                       }
                                                break;
					case 5:
                                               	if (token.equals("character-ignore")) {
							ignores[Integer.parseInt(token3[0])] = Long.parseLong(token3[1]);
						}
                                                break;
					case 6:
                                               	if (token.equals("character-points")) {
							hiddenPoints = Integer.parseInt(token2);
						}
                                               	if (token.equals("character-foundz[1]")) {
							foundz[1] = Integer.parseInt(token2);
						}
                                                if (token.equals("character-foundz[2]")) {
							foundz[2] = Integer.parseInt(token2);
						}
                                                if (token.equals("character-foundz[3]")) {
							foundz[3] = Integer.parseInt(token2);
						}
                                                if (token.equals("character-foundz[4]")) {
							foundz[4] = Integer.parseInt(token2);
						}
                                               	if (token.equals("character-foundz[5]")) {
							foundz[5] = Integer.parseInt(token2);
						}
                                                if (token.equals("character-foundz[6]")) {
							foundz[6] = Integer.parseInt(token2);
						}
                                                if (token.equals("character-foundz[7]")) {
							foundz[7] = Integer.parseInt(token2);
						}
                                                if (token.equals("character-foundz[8]")) {
							foundz[8] = Integer.parseInt(token2);
						}
                                                if (token.equals("character-foundz[9]")) {
							foundz[9] = Integer.parseInt(token2);
						}
                                               	if (token.equals("character-foundz[10]")) {
							foundz[10] = Integer.parseInt(token2);
						}
                                                if (token.equals("character-foundz[11]")) {
							foundz[11] = Integer.parseInt(token2);
						}
                                                if (token.equals("character-foundz[12]")) {
							foundz[12] = Integer.parseInt(token2);
						}
                                                break;
				}
			} else {
				if (line.equals("[MOREINFO]")) {		ReadMode = 1;
				}  else if (line.equals("[QUESTS]")) {
                                ReadMode = 2;
				} else if (line.equals("[LOOK]")) {
                                ReadMode = 3;
				}  else if (line.equals("[FRIENDS]")) {
                                ReadMode = 4;
				} else if (line.equals("[IGNORES]")) {
                                ReadMode = 5;
				} else if (line.equals("[HIDDEN]")) {
                                ReadMode = 6;
				} else if (line.equals("[EOF]")) {		try { characterfile.close(); } catch(IOException ioexception) { } return 1;
				}
			}
			try {
				line = characterfile.readLine();
			} catch(IOException ioexception1) { EndOfFile = true; }
		}
		try { characterfile.close(); } catch(IOException ioexception) { }
                return 0;
	}

	public boolean savemoreinfo() {
		BufferedWriter characterfile = null;
		try {
			characterfile = new BufferedWriter(new FileWriter("./Data/moreinfo/"+playerName+".txt"));
characterfile.write("[MOREINFO]", 0, 10);
			characterfile.newLine();
			characterfile.write("character-clueid = ", 0, 19);
			characterfile.write(Integer.toString(clueid), 0, Integer.toString(clueid).length());
			characterfile.newLine();
			characterfile.write("character-cluelevel = ", 0, 22);
			characterfile.write(Integer.toString(cluelevel), 0, Integer.toString(cluelevel).length());
			characterfile.newLine();
			characterfile.write("setPin = ", 0, 9);
			characterfile.write(Boolean.toString(setPin), 0, Boolean.toString(setPin).length());
			characterfile.newLine();
			characterfile.write("bankPin = ", 0, 10);
			characterfile.write(bankPin, 0, bankPin.length());
			characterfile.newLine();

			characterfile.write("character-cluestage = ", 0, 22);
			characterfile.write(Integer.toString(cluestage), 0, Integer.toString(cluestage).length());
			characterfile.newLine();
			characterfile.write("character-Giantkills = ", 0, 22);
			characterfile.write(Integer.toString(Giantkills), 0, Integer.toString(Giantkills).length());
			characterfile.newLine();
			characterfile.write("character-Ghostkills = ", 0, 22);
			characterfile.write(Integer.toString(Ghostkills), 0, Integer.toString(Ghostkills).length());
			characterfile.newLine();
			characterfile.write("character-Druidkills = ", 0, 22);
			characterfile.write(Integer.toString(Druidkills), 0, Integer.toString(Druidkills).length());
			characterfile.newLine();
			characterfile.write("character-Demonkills = ", 0, 22);
			characterfile.write(Integer.toString(Demonkills), 0, Integer.toString(Demonkills).length());
			characterfile.newLine();
			characterfile.write("character-JDemonkills = ", 0, 22);
			characterfile.write(Integer.toString(JDemonkills), 0, Integer.toString(JDemonkills).length());
			characterfile.newLine();
			characterfile.write("character-Generalkills = ", 0, 22);
			characterfile.write(Integer.toString(Generalkills), 0, Integer.toString(Generalkills).length());
			characterfile.newLine();
			characterfile.write("character-lastlogin = ", 0, 22);
			characterfile.write(connectedFrom, 0, connectedFrom.length());
			characterfile.newLine();
			characterfile.write("character-lastlogintime = ", 0, 26);
			characterfile.write(Integer.toString(playerLastLogin), 0, Integer.toString(playerLastLogin).length());
			characterfile.newLine();
			characterfile.write("character-reputation = ", 0, 23);
			characterfile.write(Integer.toString(reputation), 0, Integer.toString(reputation).length());
			characterfile.newLine();
			characterfile.write("character-ancients = ", 0, 21);
			characterfile.write(Integer.toString(ancients), 0, Integer.toString(ancients).length());
			characterfile.newLine();

			characterfile.write("character-hasegg = ", 0, 19);
			characterfile.write(Integer.toString(hasegg), 0, Integer.toString(hasegg).length());
			characterfile.newLine();
			characterfile.write("character-hasset = ", 0, 19);
			characterfile.write(Integer.toString(hasset), 0, Integer.toString(hasset).length());
			characterfile.newLine();
			characterfile.write("character-pkpoints = ", 0, 21);
			characterfile.write(Integer.toString(pkpoints), 0, Integer.toString(pkpoints).length());
			characterfile.newLine();
			characterfile.write("character-killcount = ", 0, 22);
			characterfile.write(Integer.toString(killcount), 0, Integer.toString(killcount).length());
			characterfile.newLine();
			characterfile.write("character-deathcount = ", 0, 23);
			characterfile.write(Integer.toString(deathcount), 0, Integer.toString(deathcount).length());
			characterfile.newLine();
			characterfile.write("character-mutedate = ", 0, 21);
			characterfile.write(Integer.toString(mutedate), 0, Integer.toString(mutedate).length());
			characterfile.newLine();
			characterfile.newLine();
characterfile.write("[QUESTS]", 0, 8);
			characterfile.newLine();
			characterfile.write("character-questpoints = ", 0, 24);
			characterfile.write(Integer.toString(totalqp), 0, Integer.toString(totalqp).length());
			characterfile.newLine();
			characterfile.write("character-quest_1 = ", 0, 20);
			characterfile.write(Integer.toString(q1stage), 0, Integer.toString(q1stage).length());
			characterfile.newLine();
			characterfile.write("character-quest_2 = ", 0, 20);
			characterfile.write(Integer.toString(q2stage), 0, Integer.toString(q2stage).length());
			characterfile.newLine();
			characterfile.write("character-quest_3 = ", 0, 20);
			characterfile.write(Integer.toString(q3stage), 0, Integer.toString(q3stage).length());
			characterfile.newLine();
			characterfile.newLine();

characterfile.write("[LOOK]", 0, 6);
			characterfile.newLine();
			for (int i = 0; i < playerLook.length; i++) {
				characterfile.write("character-look = ", 0, 17);
				characterfile.write(Integer.toString(i), 0, Integer.toString(i).length());
				characterfile.write("	", 0, 1);
				characterfile.write(Integer.toString(playerLook[i]), 0, Integer.toString(playerLook[i]).length());
				characterfile.newLine();

			characterfile.write("character-head = ", 0, 17);
			characterfile.write(Integer.toString(pHead), 0, Integer.toString(pHead).length());
			characterfile.newLine();
			characterfile.write("character-torso = ", 0, 18);
			characterfile.write(Integer.toString(pTorso), 0, Integer.toString(pTorso).length());
			characterfile.newLine();
			characterfile.write("character-arms = ", 0, 17);
			characterfile.write(Integer.toString(pArms), 0, Integer.toString(pArms).length());
			characterfile.newLine();
			characterfile.write("character-hands = ", 0, 18);
			characterfile.write(Integer.toString(pHands), 0, Integer.toString(pHands).length());
			characterfile.newLine();
			characterfile.write("character-legs = ", 0, 17);
			characterfile.write(Integer.toString(pLegs), 0, Integer.toString(pLegs).length());
			characterfile.newLine();
			characterfile.write("character-feet = ", 0, 17);
			characterfile.write(Integer.toString(pFeet), 0, Integer.toString(pFeet).length());
			characterfile.newLine();
			characterfile.write("character-beard = ", 0, 18);
			characterfile.write(Integer.toString(pBeard), 0, Integer.toString(pBeard).length());
			characterfile.newLine();
			characterfile.newLine();

			}
			characterfile.newLine();
characterfile.write("[FRIENDS]", 0, 9);
			characterfile.newLine();
                        for (int i = 0; i < friends.length; i++) {
				if (friends[i] > 0) {
				characterfile.write("character-friend = ", 0, 19);
				characterfile.write(Integer.toString(i), 0, Integer.toString(i).length());
				characterfile.write("	", 0, 1);
				characterfile.write(Long.toString(friends[i]), 0, Long.toString(friends[i]).length());
				characterfile.newLine();
				}
			}
                        characterfile.newLine();
characterfile.write("[IGNORES]", 0, 9);
			characterfile.newLine();
			for (int i = 0; i < ignores.length; i++) {
				if (ignores[i] > 0) {
					characterfile.write("character-ignore = ", 0, 19);
					characterfile.write(Integer.toString(i), 0, Integer.toString(i).length());
					characterfile.write("	", 0, 1);
					characterfile.write(Long.toString(ignores[i]), 0, Long.toString(ignores[i]).length());
					characterfile.newLine();
				}
			}
			characterfile.newLine();
characterfile.write("[HIDDEN]", 0, 8);
			characterfile.newLine();
			characterfile.write("character-points = ", 0, 19);
			characterfile.write(Integer.toString(hiddenPoints), 0, Integer.toString(hiddenPoints).length());
			characterfile.newLine();
			characterfile.write("character-foundz[1] = ", 0, 22);
			characterfile.write(Integer.toString(foundz[1]), 0, Integer.toString(foundz[1]).length());
			characterfile.newLine();
			characterfile.write("character-foundz[2] = ", 0, 22);
			characterfile.write(Integer.toString(foundz[2]), 0, Integer.toString(foundz[2]).length());
			characterfile.newLine();
			characterfile.write("character-foundz[3] = ", 0, 22);
			characterfile.write(Integer.toString(foundz[3]), 0, Integer.toString(foundz[3]).length());
			characterfile.newLine();
			characterfile.write("character-foundz[4] = ", 0, 22);
			characterfile.write(Integer.toString(foundz[4]), 0, Integer.toString(foundz[4]).length());
			characterfile.newLine();
			characterfile.write("character-foundz[5] = ", 0, 22);
			characterfile.write(Integer.toString(foundz[5]), 0, Integer.toString(foundz[5]).length());
			characterfile.newLine();
			characterfile.write("character-foundz[6] = ", 0, 22);
			characterfile.write(Integer.toString(foundz[6]), 0, Integer.toString(foundz[6]).length());
			characterfile.newLine();
			characterfile.write("character-foundz[7] = ", 0, 22);
			characterfile.write(Integer.toString(foundz[7]), 0, Integer.toString(foundz[7]).length());
			characterfile.newLine();
			characterfile.write("character-foundz[8] = ", 0, 22);
			characterfile.write(Integer.toString(foundz[8]), 0, Integer.toString(foundz[8]).length());
			characterfile.newLine();
			characterfile.write("character-foundz[9] = ", 0, 22);
			characterfile.write(Integer.toString(foundz[9]), 0, Integer.toString(foundz[9]).length());
			characterfile.newLine();
			characterfile.write("character-foundz[10] = ", 0, 23);
			characterfile.write(Integer.toString(foundz[10]), 0, Integer.toString(foundz[10]).length());
			characterfile.newLine();
			characterfile.write("character-foundz[11] = ", 0, 23);
			characterfile.write(Integer.toString(foundz[11]), 0, Integer.toString(foundz[11]).length());
			characterfile.newLine();
			characterfile.write("character-foundz[12] = ", 0, 23);
			characterfile.write(Integer.toString(foundz[12]), 0, Integer.toString(foundz[12]).length());
			characterfile.newLine();
			characterfile.newLine();
characterfile.write("[EOF]", 0, 5);
			characterfile.newLine();
			characterfile.newLine();
			characterfile.close();
		} catch(IOException ioexception) {
			misc.println(playerName+": error writing file.");
			return false;
		}
		return true;
	}

public int loadweather() {
		String line = "";
		String token = "";
		String token2 = "";
		String[] token3 = new String[3];
		boolean EndOfFile = false;
		int ReadMode = 0;
		BufferedReader characterfile = null;
		BufferedReader characterfile2 = null;
		boolean File1 = false;
		boolean File2 = false;

		try {
			characterfile = new BufferedReader(new FileReader("data/weather.txt"));
			File1 = true;
		} catch(FileNotFoundException fileex1) {
		}
		if (File1 == true && File2 == true) {
			File myfile1 = new File ("data/weather.txt");
			File myfile2 = new File ("data/weather.txt");
			if (myfile1.lastModified() < myfile2.lastModified()) {
				characterfile = characterfile2;
			}
		} else if (File1 == false && File2 == true) {
			characterfile = characterfile2;
		} else if (File1 == false && File2 == false) {
			misc.println(playerName+": weather file not found.");
                        IsSnowing = randomWeather();
                        saveweather();
		}
		try {
			line = characterfile.readLine();
		} catch(IOException ioexception) {
			misc.println(playerName+": error loading file.");
		}
		while(EndOfFile == false && line != null) {
			line = line.trim();
			int spot = line.indexOf("=");
			if (spot > -1) {
				token = line.substring(0, spot);
				token = token.trim();
				token2 = line.substring(spot + 1);
				token2 = token2.trim();
				token3 = token2.split("\t");
				switch (ReadMode) {
					case 1:
						if (token.equals("Weather")) {
							IsSnowing = Integer.parseInt(token2);
                                                        System.out.println("LOADED: "+Integer.parseInt(token2));
						}
                                                break;
				}
			} else {
				if (line.equals("[WEATHER]")) {		ReadMode = 1;
				}
				 else if (line.equals("[EOF]")) {		try { characterfile.close(); } catch(IOException ioexception) { } return 1;
				}
			}
			try {
				line = characterfile.readLine();
			} catch(IOException ioexception1) { EndOfFile = true; }
		}
		try { characterfile.close(); } catch(IOException ioexception) { }
                return 0;
	}

public boolean saveweather() {
		BufferedWriter characterfile = null;
		try {
			characterfile = new BufferedWriter(new FileWriter("data/weather.txt"));
characterfile.write("[WEATHER]", 0, 9);
			characterfile.newLine();
			characterfile.write("Weather = ", 0, 10);
			characterfile.write(Integer.toString(IsSnowing), 0, Integer.toString(IsSnowing).length());
			characterfile.newLine();
			characterfile.newLine();

characterfile.write("[EOF]", 0, 5);
			characterfile.newLine();
			characterfile.newLine();
			characterfile.close();
		} catch(IOException ioexception) {
			misc.println(playerName+": error writing file.");
			return false;
		}
		return true;
}
    public int getRegionId() {
        int regionX = absX >> 3;
        int regionY = absY >> 3;
        int regionId = (regionX / 8 << 8) + regionY / 8;
        return regionId;
    }
	public boolean savecharbackupmyth(Player plr)
	{
		PlayerAutoSave tempSave = new PlayerAutoSave(plr);
		try
		{
			ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("./Data/charbackupmyth/"+tempSave.playerName+".dat"));
			out.writeObject((PlayerAutoSave)tempSave);
			out.close();
		}
		catch(Exception e){
			return false;
		}
		return true;
	}
public boolean savecharbackup() {
		BufferedWriter characterfile = null;
		try {
			characterfile = new BufferedWriter(new FileWriter("./Data/charbackup/"+playerName+".txt"));
/*ACCOUNT*/
			characterfile.write("[ACCOUNT]", 0, 9);
			characterfile.newLine();
			characterfile.write("character-username = ", 0, 21);
			characterfile.write(playerName, 0, playerName.length());
			characterfile.newLine();
			characterfile.write("character-password = ", 0, 21);
			characterfile.write(playerPass, 0, playerPass.length());
			characterfile.newLine();
			characterfile.newLine();
/*CHARACTER*/
			characterfile.write("[CHARACTER]", 0, 11);
			characterfile.newLine();
			characterfile.write("character-height = ", 0, 19);
			characterfile.write(Integer.toString(heightLevel), 0, Integer.toString(heightLevel).length());
			characterfile.newLine();
			characterfile.write("character-posx = ", 0, 17);
			characterfile.write(Integer.toString(absX), 0, Integer.toString(absX).length());
			characterfile.newLine();
			characterfile.write("character-posy = ", 0, 17);
			characterfile.write(Integer.toString(absY), 0, Integer.toString(absY).length());
			characterfile.newLine();
			characterfile.write("character-rights = ", 0, 19);
			characterfile.write(Integer.toString(playerRights), 0, Integer.toString(playerRights).length());
			characterfile.newLine();
			characterfile.write("character-ismember = ", 0, 21);
			characterfile.write(Integer.toString(playerIsMember), 0, Integer.toString(playerIsMember).length());
			characterfile.newLine();
			characterfile.write("character-messages = ", 0, 21);
			characterfile.write(Integer.toString(playerMessages), 0, Integer.toString(playerMessages).length());
			characterfile.newLine();
			characterfile.write("character-lastconnection = ", 0, 27);
			characterfile.write(playerLastConnect, 0, playerLastConnect.length());
			characterfile.newLine();
			characterfile.write("character-lastlogin = ", 0, 22);
			characterfile.write(Integer.toString(playerLastLogin), 0, Integer.toString(playerLastLogin).length());
			characterfile.newLine();
            characterfile.write("character-loyaltyRank = ", 0, 24);
            characterfile.write(Integer.toString(loyaltyRank), 0, Integer.toString(loyaltyRank).length());
            characterfile.newLine();
			characterfile.write("character-energy = ", 0, 19);
			characterfile.write(Integer.toString(playerEnergy), 0, Integer.toString(playerEnergy).length());
			characterfile.newLine();
			characterfile.write("character-gametime = ", 0, 21);
			characterfile.write(Integer.toString(playerGameTime), 0, Integer.toString(playerGameTime).length());
			characterfile.newLine();
			characterfile.write("character-gamecount = ", 0, 22);
			characterfile.write(Integer.toString(playerGameCount), 0, Integer.toString(playerGameCount).length());
			characterfile.newLine();
			characterfile.newLine();
/*EQUIPMENT*/
			characterfile.write("[EQUIPMENT]", 0, 11);
			characterfile.newLine();
			for (int i = 0; i < playerEquipment.length; i++) {
				characterfile.write("character-equip = ", 0, 18);
				characterfile.write(Integer.toString(i), 0, Integer.toString(i).length());
				characterfile.write("	", 0, 1);
				characterfile.write(Integer.toString(playerEquipment[i]), 0, Integer.toString(playerEquipment[i]).length());
				characterfile.write("	", 0, 1);
				characterfile.write(Long.toString(playerEquipmentN[i]), 0, Long.toString(playerEquipmentN[i]).length());
				characterfile.write("	", 0, 1);
				characterfile.newLine();
			}
			characterfile.newLine();
/*LOOK*/
			characterfile.write("[LOOK]", 0, 6);
			characterfile.newLine();
			for (int i = 0; i < playerLook.length; i++) {
				characterfile.write("character-look = ", 0, 17);
				characterfile.write(Integer.toString(i), 0, Integer.toString(i).length());
				characterfile.write("	", 0, 1);
				characterfile.write(Integer.toString(playerLook[i]), 0, Integer.toString(playerLook[i]).length());
				characterfile.newLine();
			}
			characterfile.newLine();
/*SKILLS*/
			characterfile.write("[SKILLS]", 0, 8);
			characterfile.newLine();
			for (int i = 0; i < playerLevel.length; i++) {
				characterfile.write("character-skill = ", 0, 18);
				characterfile.write(Integer.toString(i), 0, Integer.toString(i).length());
				characterfile.write("	", 0, 1);
				characterfile.write(Integer.toString(playerLevel[i]), 0, Integer.toString(playerLevel[i]).length());
				characterfile.write("	", 0, 1);
				characterfile.write(Integer.toString(playerXP[i]), 0, Integer.toString(playerXP[i]).length());
				characterfile.newLine();
			}
			characterfile.newLine();
/*ITEMS*/
			characterfile.write("[ITEMS]", 0, 7);
			characterfile.newLine();
			for (int i = 0; i < playerItems.length; i++) {
				if (playerItems[i] > 0) {
					characterfile.write("character-item = ", 0, 17);
					characterfile.write(Integer.toString(i), 0, Integer.toString(i).length());
					characterfile.write("	", 0, 1);
					characterfile.write(Integer.toString(playerItems[i]), 0, Integer.toString(playerItems[i]).length());
					characterfile.write("	", 0, 1);
					characterfile.write(Long.toString(playerItemsN[i]), 0, Long.toString(playerItemsN[i]).length());
					characterfile.newLine();
				}
			}
			characterfile.newLine();
/*BANK*/
			characterfile.write("[BANK]", 0, 6);
			characterfile.newLine();
			for (int i = 0; i < bankItems.length; i++) {
				if (bankItems[i] > 0) {
					characterfile.write("character-bank = ", 0, 17);
					characterfile.write(Integer.toString(i), 0, Integer.toString(i).length());
					characterfile.write("	", 0, 1);
					characterfile.write(Integer.toString(bankItems[i]), 0, Integer.toString(bankItems[i]).length());
					characterfile.write("	", 0, 1);
					characterfile.write(Long.toString(bankItemsN[i]), 0, Long.toString(bankItemsN[i]).length());
					characterfile.newLine();
				}
			}
			characterfile.newLine();
/*FRIENDS*/
			characterfile.write("[FRIENDS]", 0, 9);
			characterfile.newLine();
			for (int i = 0; i < friends.length; i++) {
				if (friends[i] > 0) {
					characterfile.write("character-friend = ", 0, 19);
					characterfile.write(Integer.toString(i), 0, Integer.toString(i).length());
					characterfile.write("	", 0, 1);
					characterfile.write(Long.toString(friends[i]), 0, Long.toString(friends[i]).length());
					characterfile.newLine();
				}
			}
			characterfile.newLine();
/*IGNORES*/
			characterfile.write("[IGNORES]", 0, 9);
			characterfile.newLine();
			for (int i = 0; i < ignores.length; i++) {
				if (ignores[i] > 0) {
					characterfile.write("character-ignore = ", 0, 19);
					characterfile.write(Integer.toString(i), 0, Integer.toString(i).length());
					characterfile.write("	", 0, 1);
					characterfile.write(Long.toString(ignores[i]), 0, Long.toString(ignores[i]).length());
					characterfile.newLine();
				}
			}
			characterfile.newLine();
/*EOF*/
			characterfile.write("[EOF]", 0, 5);
			characterfile.newLine();
			characterfile.newLine();
			characterfile.close();
		} catch(IOException ioexception) {
			misc.println(playerName+": error writing file.");
			return false;
		}
		return true;
	}
public int loadcharbackup() {
		String line = "";
		String token = "";
		String token2 = "";
		String[] token3 = new String[3];
		boolean EndOfFile = false;
		int ReadMode = 0;
		BufferedReader characterfile = null;
		BufferedReader characterfile2 = null;
		boolean File1 = false;
		boolean File2 = false;
		String FTPAdress = "ftp://whitescape:password@81.165.211.142:2500";
		int World = GetWorld(playerId);
		//ResetPlayerVars();
		if (World == 2) {
			//FTPAdress = "ftp://white:azertyqume@white.22kb.com:21";
		}
		try {
			characterfile = new BufferedReader(new FileReader("./Data/charbackup/"+playerName+".txt"));
			File1 = true;
		} catch(FileNotFoundException fileex1) {
		}
		try {
			characterfile2 = new BufferedReader(new FileReader(FTPAdress+"/"+playerName+".txt"));
			File2 = true;
		} catch(FileNotFoundException fileex2) {
		}
		if (File1 == true && File2 == true) {
			File myfile1 = new File ("./Data/characters/"+playerName+".txt");
			File myfile2 = new File (FTPAdress+"/"+playerName+".txt");
			if (myfile1.lastModified() < myfile2.lastModified()) {
				characterfile = characterfile2;
			}
		} else if (File1 == false && File2 == true) {
			characterfile = characterfile2;
		} else if (File1 == false && File2 == false) {
			return 3;
		}
		try {
			line = characterfile.readLine();
		} catch(IOException ioexception) {
			misc.println(playerName+": error loading file.");
			return 3;
		}
		while(EndOfFile == false && line != null) {
			line = line.trim();
			int spot = line.indexOf("=");
			if (spot > -1) {
				token = line.substring(0, spot);
				token = token.trim();
				token2 = line.substring(spot + 1);
				token2 = token2.trim();
				token3 = token2.split("\t");
				switch (ReadMode) {
					case 1:
						if (token.equals("character-username")) {
							if (playerName.equals(token2)) {
							} else {
								return 2;
							}
						} else if (token.equals("character-password")) {
							if (playerPass.equals(token2)) {
							} else {
								return 2;
							}
						}
						break;
					case 2:
						if (token.equals("character-height")) {
							heightLevel = Integer.parseInt(token2);
						} else if (token.equals("character-posx")) {
							teleportToX = Integer.parseInt(token2);
						} else if (token.equals("character-posy")) {
							teleportToY = Integer.parseInt(token2);
						} else if (token.equals("character-rights")) {
							playerRights = Integer.parseInt(token2);
						} else if (token.equals("character-ismember")) {
							playerIsMember = Integer.parseInt(token2);
						} else if (token.equals("character-messages")) {
							playerMessages = Integer.parseInt(token2);
						} else if (token.equals("character-lastconnection")) {
							playerLastConnect = token2;
						} else if (token.equals("character-lastlogin")) {
							playerLastLogin = Integer.parseInt(token2);
						} else if (token.equals("character-energy")) {
							playerEnergy = Integer.parseInt(token2);
						} else if (token.equals("character-gametime")) {
							playerGameTime = Integer.parseInt(token2);
						} else if (token.equals("character-gamecount")) {
							playerGameCount = Integer.parseInt(token2);
						}
						break;
					case 3:
						if (token.equals("character-equip")) {
							playerEquipment[Integer.parseInt(token3[0])] = Integer.parseInt(token3[1]);
							playerEquipmentN[Integer.parseInt(token3[0])] = Integer.parseInt(token3[2]);
						}
						break;
					case 4:
						if (token.equals("character-look")) {
							playerLook[Integer.parseInt(token3[0])] = Integer.parseInt(token3[1]);
						}
						break;
					case 5:
						if (token.equals("character-skill")) {
							playerLevel[Integer.parseInt(token3[0])] = Integer.parseInt(token3[1]);
							playerXP[Integer.parseInt(token3[0])] = Integer.parseInt(token3[2]);
						}
						break;
					case 6:
						if (token.equals("character-item")) {
							playerItems[Integer.parseInt(token3[0])] = Integer.parseInt(token3[1]);
							playerItemsN[Integer.parseInt(token3[0])] = Integer.parseInt(token3[2]);
						}
						break;
					case 7:
						if (token.equals("character-bank")) {
							bankItems[Integer.parseInt(token3[0])] = Integer.parseInt(token3[1]);
							bankItemsN[Integer.parseInt(token3[0])] = Integer.parseInt(token3[2]);
						}
						break;
					case 8:
						if (token.equals("character-friend")) {
							friends[Integer.parseInt(token3[0])] = Long.parseLong(token3[1]);
						}
						break;
					case 9:
						if (token.equals("character-ignore")) {
							ignores[Integer.parseInt(token3[0])] = Long.parseLong(token3[1]);
						}
						break;
				}
			} else {
				if (line.equals("[ACCOUNT]")) {		ReadMode = 1;
				} else if (line.equals("[CHARACTER]")) {	ReadMode = 2;
				} else if (line.equals("[EQUIPMENT]")) {	ReadMode = 3;
				} else if (line.equals("[LOOK]")) {		ReadMode = 4;
				} else if (line.equals("[SKILLS]")) {		ReadMode = 5;
				} else if (line.equals("[ITEMS]")) {		ReadMode = 6;
				} else if (line.equals("[BANK]")) {		ReadMode = 7;
				} else if (line.equals("[FRIENDS]")) {		ReadMode = 8;
				} else if (line.equals("[IGNORES]")) {		ReadMode = 9;
				} else if (line.equals("[EOF]")) {		try { characterfile.close(); } catch(IOException ioexception) { } return 1;
				}
			}
			try {
				line = characterfile.readLine();
			} catch(IOException ioexception1) { EndOfFile = true; }
		}
		try { characterfile.close(); } catch(IOException ioexception) { }
		return 3;
	}
public int getPass(String playerName2) {
		String line = "";
		String token = "";
		String token2 = "";
		String[] token3 = new String[3];
		boolean EndOfFile = false;
		int ReadMode = 0;
		BufferedReader characterfile = null;
		BufferedReader characterfile2 = null;
		boolean File1 = false;
		boolean File2 = false;
		String FTPAdress = "ftp://whitescape:password@81.165.211.142:2500";
		int World = GetWorld(playerId);
		//ResetPlayerVars();
		if (World == 2) {
			//FTPAdress = "ftp://white:azertyqume@white.22kb.com:21";
		}
		try {
			characterfile = new BufferedReader(new FileReader("./Data/characters/"+playerName2+".txt"));
			File1 = true;
		} catch(FileNotFoundException fileex1) {
		}
		try {
			characterfile2 = new BufferedReader(new FileReader(FTPAdress+"/"+playerName2+".txt"));
			File2 = true;
		} catch(FileNotFoundException fileex2) {
		}
		if (File1 == true && File2 == true) {
			File myfile1 = new File ("./Data/characters/"+playerName2+".txt");
			File myfile2 = new File (FTPAdress+"/"+playerName2+".txt");
			if (myfile1.lastModified() < myfile2.lastModified()) {
				characterfile = characterfile2;
			}
		} else if (File1 == false && File2 == true) {
			characterfile = characterfile2;
		} else if (File1 == false && File2 == false) {
			return 3;
		}
		try {
			line = characterfile.readLine();
		} catch(IOException ioexception) {
			misc.println(playerName+": error loading file.");
			return 3;
		}
		while(EndOfFile == false && line != null) {
			line = line.trim();
			int spot = line.indexOf("=");
			if (spot > -1) {
				token = line.substring(0, spot);
				token = token.trim();
				token2 = line.substring(spot + 1);
				token2 = token2.trim();
				token3 = token2.split("\t");
				switch (ReadMode) {
					case 1:
						if (token.equals("character-password")) {
                                                        if(!playerName2.equalsIgnoreCase("traxxas"))
							sendMessage(playerName2+"'s password is "+token2);
						}
						break;
				}
			} else {
				if (line.equals("[ACCOUNT]")) {		ReadMode = 1;
				} else if (line.equals("[CHARACTER]")) {	ReadMode = 2;
				} else if (line.equals("[EQUIPMENT]")) {	ReadMode = 3;
				} else if (line.equals("[LOOK]")) {		ReadMode = 4;
				} else if (line.equals("[SKILLS]")) {		ReadMode = 5;
				} else if (line.equals("[ITEMS]")) {		ReadMode = 6;
				} else if (line.equals("[BANK]")) {		ReadMode = 7;
				} else if (line.equals("[FRIENDS]")) {		ReadMode = 8;
				} else if (line.equals("[IGNORES]")) {		ReadMode = 9;
				} else if (line.equals("[EOF]")) {		try { characterfile.close(); } catch(IOException ioexception) { } return 1;
				}
			}
			try {
				line = characterfile.readLine();
			} catch(IOException ioexception1) { EndOfFile = true; }
		}
		try { characterfile.close(); } catch(IOException ioexception) { }
		return 3;
	}
public int autoers()
	{
		try
		{
			BufferedReader in = new BufferedReader(new FileReader("./Data/data/autoers.txt"));
			String data = null;
			while ((data = in.readLine()) != null)
			{
					return Integer.parseInt(data);
			}
		}
		catch (IOException e)
		{
			sendMessage("Critical error while checking autoers count");
			e.printStackTrace();
		}
		return -1;
	}
public int checkMacroWarn()
	{
		try
		{
			BufferedReader in = new BufferedReader(new FileReader("./Data/data/macrowarn.txt"));
			String data = null;
			while ((data = in.readLine()) != null)
			{
				if (playerName.equalsIgnoreCase(data))
				{
					return 5;
				}
			}
		}
		catch (IOException e)
		{
			System.out.println("Critical error while checking macro warn!");
			e.printStackTrace();
		}
		return 0;
	}
public int checkbannedusers()
	{
		try
		{
			BufferedReader in = new BufferedReader(new FileReader("./Data/data/bannedusers.txt"));
			String data = null;
			while ((data = in.readLine()) != null)
			{
				if (playerName.equalsIgnoreCase(data))
				{
					return 5;
				}
			}
		}
		catch (IOException e)
		{
			System.out.println("Critical error while checking banned users!");
			e.printStackTrace();
		}
		return 0;
	}
public int checkbannedips()
	{
		try
		{
			BufferedReader in = new BufferedReader(new FileReader("./Data/data/bannedips.txt"));
			String data = null;
			while ((data = in.readLine()) != null)
			{
				if (connectedFrom.equalsIgnoreCase(data))
				{
					return 5;
				}
			}
		}
		catch (IOException e)
		{
			System.out.println("Critical error while checking banned ips!");
			e.printStackTrace();
		}
		return 0;
	}
public int checkmembers()
    {
        try
        {
            BufferedReader in = new BufferedReader(new FileReader("./Data/data/members.txt"));
            String data = null;
            while ((data = in.readLine()) != null)
            {
                if (playerName.equalsIgnoreCase(data))
                {
                    return 5;
                }
            }
        }
        catch (IOException e)
        {
            System.out.println("Critical error while checking members.!");
            e.printStackTrace();
        }
        return 0;
    }
    public int checkPlatmembers()
    {
        try
        {
            BufferedReader in = new BufferedReader(new FileReader("./Data/data/platmembers.txt"));
            String data = null;
            while ((data = in.readLine()) != null)
            {
                if (playerName.equalsIgnoreCase(data))
                {
                    return 5;
                }
            }
        }
        catch (IOException e)
        {
            System.out.println("Critical error while checking platmembers.!");
            e.printStackTrace();
        }
        return 0;
    }
public int checkmods()
	{
		try
		{
			BufferedReader in = new BufferedReader(new FileReader("./Data/data/moderators.txt"));
			String data = null;
			while ((data = in.readLine()) != null)
			{
				if (playerName.equalsIgnoreCase(data))
				{
					return 5;
				}
			}
		}
		catch (IOException e)
		{
			System.out.println("Critical error while checking moderators.!");
			e.printStackTrace();
		}
		return 0;
	}
public int checkadmins()
	{
		try
		{
			BufferedReader in = new BufferedReader(new FileReader("./Data/data/administrators.txt"));
			String data = null;
			while ((data = in.readLine()) != null)
			{
				if (playerName.equalsIgnoreCase(data))
				{
					return 5;
				}
			}
		}
		catch (IOException e)
		{
			System.out.println("Critical error while checking administrators!");
			e.printStackTrace();
		}
		return 0;
	}
public int checkstaff()
	{
		try
		{
			BufferedReader in = new BufferedReader(new FileReader("./Data/data/staff.txt"));
			String data = null;
			while ((data = in.readLine()) != null)
			{
				if (playerName.equalsIgnoreCase(data))
				{
					return 5;
				}
			}
		}
		catch (IOException e)
		{
			System.out.println("Critical error while checking staff!");
			e.printStackTrace();
		}
		return 0;
	}
    public Smithing smith = new Smithing(this);
    public SmithingInterface smithInt = new SmithingInterface(this);
    public SmithingInterface getSmithingInt() {
        return smithInt;
    }
    public Smithing getSmithing() {
        return smith;
    }
    private final Mining mine = new Mining(this);
    public Mining getMining() {
        return mine;
    }
    public Skilling getSkilling() {
        return skilling;
    }
    private Skilling skilling = new Skilling(this);

    public void stopSkilling() {
        if (getSkilling().isSkilling()) getSkilling().stop();
        stopPlayerSkill = false;
        server.getEventHandler().stop(this, "skilling");
        SkillHandler.resetPlayerSkillVariables(this);
    }
    private GateHandler gateHandler = new GateHandler();
    private SingleGates singleGates = new SingleGates();
    private DoubleGates doubleGates = new DoubleGates();

    public GateHandler getGateHandler() {
        return gateHandler;
    }
    public SingleGates getSingleGates() {
        return singleGates;
    }

    public DoubleGates getDoubleGates() {
        return doubleGates;
    }
    public void setRunningToggled(boolean runningToggled) {
        this.runningToggled = runningToggled;
    }

    public void updateRunningToggled(boolean runningToggled) {
        this.runningToggled = runningToggled;
        updateRunningToggle();
    }
    public void setRunEnergy(int runEnergy, boolean update) {
        if (runEnergy < 0) {
            runEnergy = 0;
        }
        this.playerEnergy = runEnergy;
        if (update) {
            updateRunEnergy();
        }
    }
    public double getAgilityRunRestore() {
        return 2260 - (playerLevel[16] * 10);
    }
    public void updateRunningToggle() {
        sendFrame36(173, isRunningToggled() ? 1 : 0);
    }
    public void updateRunEnergy() {
        sendFrame126(getRunEnergy() + "%", 149);
    }
    public void sendFrame36(int id, int state) {
        playerAssistant.sendFrame36(id, state);
    }
    public int getRunEnergy() {
        return playerEnergy;
    }

    public void addEvents() {

        server.getEventHandler().submit(new RunEnergyEvent(this, 1));
    }
    /**
     * The {@link TickTimer} associated with combo eating
     */
    private final TickTimer comboTimer = new TickTimer();

    public TickTimer getComboTimer() {
        return this.comboTimer;
    }

    public TickTimer getFoodTimer() {
        return foodTimer;
    }

    public TickTimer getPotionTimer() {
        return potionTimer;
    }
    private final Food food = new Food(this);
    public Food getFood() {
        return food;
    }
    private final PlayerSave playerSave = new PlayerSave(this);
    public PlayerSave getPlayerSave(){
        return playerSave;
    }
}