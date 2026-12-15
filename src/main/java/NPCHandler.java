import java.io.*;
import java.util.Arrays;
import java.util.Objects;
import java.util.function.IntBinaryOperator;

public class NPCHandler {
	public static final int MINI_ME_NPC_ID = 4095;

	public static int maxNPCs = 10000;
	public static int maxListedNPCs = 10000;
	public static int maxNPCDrops = 10000;
	public static NPC[] npcs = new NPC[maxNPCs];
	public NPCList[] NpcList = new NPCList[maxListedNPCs];
	public NPCDrops[] NpcDrops = new NPCDrops[maxNPCDrops];
	private final NPC[] facingGateNpcs = new NPC[maxNPCs];
	private final int[] facingGateTargets = new int[maxNPCs];
	private final long[] facingGateTicks = new long[maxNPCs];
	private long processTick;

	NPCHandler() {
		this(true);
	}

	NPCHandler(boolean loadStartupSpawns) {
		Arrays.fill(npcs, null);
		Arrays.fill(NpcList, null);
		Arrays.fill(NpcDrops, null);

		if (loadStartupSpawns) {
			loadNPCList("./Data/CFG/npc.cfg");
			//loadNPCDrops("npcdrops.cfg");
			loadAutoSpawn("./Data/CFG/autospawn.cfg");
		}
	}
	public static void despawn(int npcType, int heightLevel) {
		for (int i = 0; i < maxNPCs; i++) {
			NPC n = npcs[i];

			if (n == null) continue;

			if (n.npcType == npcType && n.heightLevel == heightLevel) {

				n.IsDead = true;
				n.DeadApply = true;
				n.NeedRespawn = false;

				// optional hard cleanup (depends on your base)
				npcs[i] = null;
			}
		}
	}
	public static NPC getNpc(int npcType, int x, int y) {
		for (NPC npc : npcs) if (npc != null && npc.npcId == npcType && npc.absX == x && npc.absY == y) return npc;
		return null;
	}
    public void handleClipping(int i) {
		NPC npc = npcs[i];
			if(npc.moveX == 1 && npc.moveY == 1) {
					if((Region.getClipping(npc.absX + 1, npc.absY + 1, npc.heightLevel) & 0x12801e0) != 0)  {
							npc.moveX = 0; npc.moveY = 0;
							if((Region.getClipping(npc.absX, npc.absY + 1, npc.heightLevel) & 0x1280120) == 0)
								npc.moveY = 1;
							else 
								npc.moveX = 1; 				
							}
					} else if(npc.moveX == -1 && npc.moveY == -1) {
						if((Region.getClipping(npc.absX - 1, npc.absY - 1, npc.heightLevel) & 0x128010e) != 0)  {
							npc.moveX = 0; npc.moveY = 0;
							if((Region.getClipping(npc.absX, npc.absY - 1, npc.heightLevel) & 0x1280102) == 0)
								npc.moveY = -1;
							else
								npc.moveX = -1; 		
					}
					} else if(npc.moveX == 1 && npc.moveY == -1) {
							if((Region.getClipping(npc.absX + 1, npc.absY - 1, npc.heightLevel) & 0x1280183) != 0)  {
							npc.moveX = 0; npc.moveY = 0;
							if((Region.getClipping(npc.absX, npc.absY - 1, npc.heightLevel) & 0x1280102) == 0)
								npc.moveY = -1;
							else
								npc.moveX = 1; 
							}
					} else if(npc.moveX == -1 && npc.moveY == 1) {
						if((Region.getClipping(npc.absX - 1, npc.absY + 1, npc.heightLevel) & 0x128013) != 0)  {
							npc.moveX = 0; npc.moveY = 0;
							if((Region.getClipping(npc.absX, npc.absY + 1, npc.heightLevel) & 0x1280120) == 0)
								npc.moveY = 1;
							else
								npc.moveX = -1; 
										}
					} //Checking Diagonal movement. 
					
			if (npc.moveY == -1 ) {
				if ((Region.getClipping(npc.absX, npc.absY - 1, npc.heightLevel) & 0x1280102) != 0)
                    npc.moveY = 0;
			} else if( npc.moveY == 1) {
				if((Region.getClipping(npc.absX, npc.absY + 1, npc.heightLevel) & 0x1280120) != 0)
					npc.moveY = 0;
			} //Checking Y movement.
			if(npc.moveX == 1) {
				if((Region.getClipping(npc.absX + 1, npc.absY, npc.heightLevel) & 0x1280180) != 0) 
					npc.moveX = 0;
				} else if(npc.moveX == -1) {
				 if((Region.getClipping(npc.absX - 1, npc.absY, npc.heightLevel) & 0x1280108) != 0)
					npc.moveX = 0;
			} //Checking X movement.
	}
	public static NPC getNpc(int npcType) {
		for (NPC npc : npcs) if (npc != null && npc.npcId == npcType) return npc;
		return null;
	}

	public NPC newNPC(int npcType, int x, int y, int heightLevel, int rangex1, int rangey1, int rangex2, int rangey2, int WalkingType, int HP, boolean Respawns) {
		// first, search for a free slot
		int slot = -1;
		for (int i = 1; i < maxNPCs; i++) {
			if (npcs[i] == null) {
				slot = i;
				break;
			}
		}

		if(slot == -1) return null;		// no free slot found
                 if(HP <= 0) { // This will cause client crashes if we don't use this :) - xero
                  HP = 3000;
                }
		NPC newNPC = new NPC(slot, npcType);
		newNPC.absX = x;
		newNPC.absY = y;
		newNPC.makeX = x;
		newNPC.makeY = y;
		newNPC.moverangeX1 = rangex1;
		newNPC.moverangeY1 = rangey1;
		newNPC.moverangeX2 = rangex2;
		newNPC.moverangeY2 = rangey2;
		newNPC.walkingType = WalkingType;
		newNPC.HP = HP;
		newNPC.MaxHP = HP;
		newNPC.MaxHit = (int)Math.floor((HP / 100));
		if (newNPC.MaxHit < 1) {
			newNPC.MaxHit = 1;
		}
		applyNpcStats(newNPC);
		newNPC.heightLevel = heightLevel;
		newNPC.Respawns = Respawns;
		npcs[slot] = newNPC;
		return newNPC;
	}

	public static boolean removeNPC(NPC npc) {
		for (int i = 0; i < npcs.length; i++) {
			if (npcs[i] == npc) {
				npcs[i] = null;
				for (Player player : PlayerHandler.players) {
					if (player != null) {
						player.RebuildNPCList = true;
					}
				}
				return true;
			}
		}
		return false;
	}

	static void removeNPCsInRegion(int regionId) {
		boolean removedNpc = false;
		for (int i = 0; i < npcs.length; i++) {
			NPC npc = npcs[i];
			if (npc != null && RegionHelper.getRegionId(npc.makeX, npc.makeY) == regionId) {
				npcs[i] = null;
				removedNpc = true;
			}
		}
		if (removedNpc) {
			for (Player player : PlayerHandler.players) {
				if (player != null) {
					player.RebuildNPCList = true;
				}
			}
		}
	}

	public void newSummonedNPC(int npcType, int x, int y, int heightLevel, int rangex1, int rangey1, int rangex2, int rangey2, int WalkingType, int HP, boolean Respawns, int summonedBy) {
		// first, search for a free slot
		int slot = -1;
		for (int i = 1; i < maxNPCs; i++) {
			if (npcs[i] == null) {
				slot = i;
				break;
			}
		}
		if(slot == -1) return;		// no free slot found
                 if(HP <= 0) { // This will cause client crashes if we don't use this :) - xero
                  HP = 3000;
                }
		NPC newNPC = new NPC(slot, npcType);
		newNPC.absX = x;
		newNPC.absY = y;
		newNPC.makeX = x;
		newNPC.makeY = y;
		newNPC.moverangeX1 = rangex1;
		newNPC.moverangeY1 = rangey1;
		newNPC.moverangeX2 = rangex2;
		newNPC.moverangeY2 = rangey2;
		newNPC.walkingType = WalkingType;
		newNPC.HP = HP;
		newNPC.MaxHP = HP;
		newNPC.MaxHit = (int)Math.floor((HP / 100));
		if (newNPC.MaxHit < 1) {
			newNPC.MaxHit = 10;
		}
		applyNpcStats(newNPC);
		newNPC.heightLevel = heightLevel;
                newNPC.Respawns = Respawns;
                newNPC.followPlayer = summonedBy;
                newNPC.followingPlayer = true;
		npcs[slot] = newNPC;
	}

	public NPC getMiniMe(int ownerId) {
		for (NPC npc : npcs) {
			if (npc != null && npc.npcType == MINI_ME_NPC_ID && npc.followPlayer == ownerId) {
				return npc;
			}
		}
		return null;
	}

	public void toggleMiniMe(client owner) {
		if (owner == null || owner.playerId <= 0 || owner.playerId >= PlayerHandler.maxPlayers) {
			return;
		}
		NPC miniMe = getMiniMe(owner.playerId);
		if (miniMe != null) {
			despawnMiniMe(owner.playerId);
			owner.sendMessage("Your mini me has gone away.");
			return;
		}

		int spawnX = owner.absX > 0 ? owner.absX - 1 : owner.absX + 1;
		newSummonedNPC(MINI_ME_NPC_ID, spawnX, owner.absY, owner.heightLevel,
				spawnX, owner.absY, spawnX, owner.absY, 0, 1, false, owner.playerId);
		miniMe = getMiniMe(owner.playerId);
		if (miniMe == null) {
			owner.sendMessage("Your mini me could not be summoned right now.");
			return;
		}
		miniMe.RandomWalk = false;
		miniMe.attackable = false;
		rebuildMiniMeViewers(miniMe);
		owner.sendMessage("Your mini me is now following you.");
	}

	public void despawnMiniMe(int ownerId) {
		for (int i = 0; i < npcs.length; i++) {
			NPC npc = npcs[i];
			if (npc != null && npc.npcType == MINI_ME_NPC_ID && npc.followPlayer == ownerId) {
				rebuildMiniMeViewers(npc);
				npcs[i] = null;
			}
		}
	}

	public void refreshMiniMe(int ownerId) {
		NPC miniMe = getMiniMe(ownerId);
		if (miniMe != null) {
			rebuildMiniMeViewers(miniMe);
		}
	}

	private void rebuildMiniMeViewers(NPC miniMe) {
		for (Player viewer : PlayerHandler.players) {
			if (viewer == null || !viewer.isActive) {
				continue;
			}
			if (viewer.withinDistance(miniMe) || hasMiniMeInList(viewer, miniMe.npcId)) {
				viewer.RebuildNPCList = true;
			}
		}
	}

	private boolean hasMiniMeInList(Player player, int npcId) {
		for (int i = 0; i < player.npcListSize; i++) {
			if (player.npcList[i] != null && player.npcList[i].npcId == npcId) {
				return true;
			}
		}
		return false;
	}

	private void processMiniMe(int index, NPC miniMe) {
		int ownerId = miniMe.followPlayer;
		if (ownerId <= 0 || ownerId >= PlayerHandler.players.length) {
			despawnMiniMe(ownerId);
			return;
		}
		Player owner = PlayerHandler.players[ownerId];
		if (owner == null || !owner.isActive || owner.disconnected) {
			despawnMiniMe(ownerId);
			return;
		}

		miniMe.RandomWalk = false;
		miniMe.attackable = false;
		if (miniMe.heightLevel != owner.heightLevel
				|| Math.max(Math.abs(miniMe.absX - owner.absX), Math.abs(miniMe.absY - owner.absY)) > 10) {
			rebuildMiniMeViewers(miniMe);
			miniMe.absX = owner.absX > 0 ? owner.absX - 1 : owner.absX + 1;
			miniMe.absY = owner.absY;
			miniMe.heightLevel = owner.heightLevel;
			miniMe.direction = -1;
			miniMe.updateRequired = true;
			rebuildMiniMeViewers(miniMe);
			return;
		}
		FollowPlayer(index);
	}

	public void newNPCList(int npcType, String npcName, int combat, int HP) {
		// first, search for a free slot
		int slot = -1;
		for (int i = 0; i < maxListedNPCs; i++) {
			if (NpcList[i] == null) {
				slot = i;
				break;
			}
		}

		if(slot == -1) return;		// no free slot found

		NPCList newNPCList = new NPCList(npcType);
		newNPCList.npcName = npcName;
		newNPCList.npcCombat = combat;
		newNPCList.npcHealth = HP;
		NpcList[slot] = newNPCList;
	}

	/**
	 * Dropping Items!
	 **/

	public boolean rareDrops(int i) {
		return misc.random(NPCDrops.dropRarity.get(npcs[i].npcType)) == 0;
	}

	public void dropItems(int i) {
		// long start = System.currentTimeMillis();
		client c = (client) PlayerHandler.players[GetNpcKiller(i)];
		if (c != null) {

			if (NPCDrops.constantDrops.get(npcs[i].npcType) != null) {
				for (int item : NPCDrops.constantDrops.get(npcs[i].npcType)) {
					ItemHandler.addItem(item, npcs[i].absX, npcs[i].absY, npcs[i].heightLevel, 1, c.playerId);
					// if (c.clanId >= 0)
					// Server.clanChat.handleLootShare(c, item, 1);
				}
			}

			if (NPCDrops.dropRarity.get(npcs[i].npcType) != null) {
				if (rareDrops(i)) {
					int random = misc.random(NPCDrops.rareDrops
							.get(npcs[i].npcType).length - 1);
					ItemHandler.addItem(NPCDrops.rareDrops.get(npcs[i].npcType)[random][0], npcs[i].absX, npcs[i].absY,npcs[i].heightLevel, NPCDrops.rareDrops.get(npcs[i].npcType)[random][1], c.playerId);
					//if (c.clanId >= 0)
						//Server.clanChat
								//.handleLootShare(
										//c,
										//NPCDrops.rareDrops.get(npcs[i].npcType)[random][0],
										//NPCDrops.rareDrops.get(npcs[i].npcType)[random][1]);
				} else {
					int random = misc.random(NPCDrops.normalDrops
							.get(npcs[i].npcType).length - 1);
					ItemHandler.addItem(NPCDrops.normalDrops.get(npcs[i].npcType)[random][0], npcs[i].absX, npcs[i].absY,npcs[i].heightLevel, NPCDrops.normalDrops.get(npcs[i].npcType)[random][1], c.playerId);
					// Server.clanChat.handleLootShare(c,
					// NPCDrops.normalDrops.get(npcs[i].npcType)[random][0],
					// NPCDrops.normalDrops.get(npcs[i].npcType)[random][1]);
				}
			}

		}
		// System.out.println("Took: " + (System.currentTimeMillis() - start));
	}
        /*
	public boolean IsInWorldMap(int coordX, int coordY) {
		for (int i = 0; i < worldmap[0].length; i++) {
			//if (worldmap[0][i] == coordX && worldmap[1][i] == coordY) {
				return true;
			//}
		}
		return false;
	}
	public boolean IsInWorldMap2(int coordX, int coordY) {
		for (int i = 0; i < worldmap2[0].length; i++) {
			if (worldmap2[0][i] == coordX && worldmap2[1][i] == coordY) {
				return true;
			}
		}
		return true;
	}

	public boolean IsInRange(int NPCID, int MoveX, int MoveY) {
		int NewMoveX = (npcs[NPCID].absX + MoveX);
		int NewMoveY = (npcs[NPCID].absY + MoveY);
		if (NewMoveX <= npcs[NPCID].moverangeX1 && NewMoveX >= npcs[NPCID].moverangeX2 && NewMoveY <= npcs[NPCID].moverangeY1 && NewMoveY >= npcs[NPCID].moverangeY2) {
			if ((npcs[NPCID].walkingType == 1 && IsInWorldMap(NewMoveX, NewMoveY) == true) || (npcs[NPCID].walkingType == 2 && IsInWorldMap2(NewMoveX, NewMoveY) == false)) {
				if (MoveX == MoveY) {
					if ((IsInWorldMap(NewMoveX, npcs[NPCID].absY) == true && IsInWorldMap(npcs[NPCID].absX, NewMoveY) == true) || (IsInWorldMap2(NewMoveX, npcs[NPCID].absY) == false && IsInWorldMap2(npcs[NPCID].absX, NewMoveY) == false)) {
						return true;
					}
					return false;
				}
				return true;
			}
		}
		return false;
	}*/
    public int GetMove(int Place1,int Place2){ // Thanks to diablo for this! Fixed my npc follow code <3
        if ((Place1 - Place2) == 0)
            return 0;
        else if ((Place1 - Place2) < 0)
            return 1;
        else if ((Place1 - Place2) > 0)
            return -1;
        return 0;
    }
    public void FollowPlayer(int NPCID) {
        int follow = npcs[NPCID].followPlayer;
	int playerX = PlayerHandler.players[follow].absX;
	int playerY = PlayerHandler.players[follow].absY;
        npcs[NPCID].RandomWalk = false;
    if(PlayerHandler.players[follow] != null)
     {
      if(playerY < npcs[NPCID].absY) {
      npcs[NPCID].moveX = GetMove(npcs[NPCID].absX, playerX);
      npcs[NPCID].moveY = GetMove(npcs[NPCID].absY, playerY+1);
      }
      else if(playerY > npcs[NPCID].absY) {
      npcs[NPCID].moveX = GetMove(npcs[NPCID].absX, playerX);
      npcs[NPCID].moveY = GetMove(npcs[NPCID].absY, playerY-1);
      }
      else if(playerX < npcs[NPCID].absX) {
      npcs[NPCID].moveX = GetMove(npcs[NPCID].absX, playerX+1);
      npcs[NPCID].moveY = GetMove(npcs[NPCID].absY, playerY);
      }
      else if(playerX > npcs[NPCID].absX) {
      npcs[NPCID].moveX = GetMove(npcs[NPCID].absX, playerX-1);
      npcs[NPCID].moveY = GetMove(npcs[NPCID].absY, playerY);
      }
      npcs[NPCID].getNextNPCMovement();
      npcs[NPCID].updateRequired = true;
     }
    }
    public void FollowPlayerCB(int NPCID, int playerID) {
	int playerX = PlayerHandler.players[playerID].absX;
	int playerY = PlayerHandler.players[playerID].absY;
        npcs[NPCID].RandomWalk = false;
npcs[NPCID].faceplayer(playerID);
    if(PlayerHandler.players[playerID] != null)
     {
      if(playerY < npcs[NPCID].absY) {
      npcs[NPCID].moveX = GetMove(npcs[NPCID].absX, playerX);
      npcs[NPCID].moveY = GetMove(npcs[NPCID].absY, playerY+1);
      }
      else if(playerY > npcs[NPCID].absY) {
      npcs[NPCID].moveX = GetMove(npcs[NPCID].absX, playerX);
      npcs[NPCID].moveY = GetMove(npcs[NPCID].absY, playerY-1);
      }
      else if(playerX < npcs[NPCID].absX) {
      npcs[NPCID].moveX = GetMove(npcs[NPCID].absX, playerX+1);
      npcs[NPCID].moveY = GetMove(npcs[NPCID].absY, playerY);
      }
      else if(playerX > npcs[NPCID].absX) {
      npcs[NPCID].moveX = GetMove(npcs[NPCID].absX, playerX-1);
      npcs[NPCID].moveY = GetMove(npcs[NPCID].absY, playerY);
      }
      handleClipping(NPCID);
      npcs[NPCID].getNextNPCMovement();
      npcs[NPCID].updateRequired = true;
     }
    }
	public boolean IsInWorldMap(int coordX, int coordY) {
		for (int i = 0; i < worldmap[0].length; i++) {
			//if (worldmap[0][i] == coordX && worldmap[1][i] == coordY) {
				return true;
			//}
		}
		return false;
	}
	public boolean IsInWorldMap2(int coordX, int coordY) {
		for (int i = 0; i < worldmap2[0].length; i++) {
			if (worldmap2[0][i] == coordX && worldmap2[1][i] == coordY) {
				return true;
			}
		}
		return false;
	}

	public boolean IsInRange(int NPCID, int MoveX, int MoveY) {
		int NewMoveX = (npcs[NPCID].absX + MoveX);
		int NewMoveY = (npcs[NPCID].absY + MoveY);
		if (NewMoveX <= npcs[NPCID].moverangeX1 && NewMoveX >= npcs[NPCID].moverangeX2 && NewMoveY <= npcs[NPCID].moverangeY1 && NewMoveY >= npcs[NPCID].moverangeY2) {
			if ((npcs[NPCID].walkingType == 1 && IsInWorldMap(NewMoveX, NewMoveY)) || (npcs[NPCID].walkingType == 2 && !IsInWorldMap2(NewMoveX, NewMoveY))) {
				if (MoveX == MoveY) {
                    return (IsInWorldMap(NewMoveX, npcs[NPCID].absY) && IsInWorldMap(npcs[NPCID].absX, NewMoveY)) || (!IsInWorldMap2(NewMoveX, npcs[NPCID].absY) && !IsInWorldMap2(npcs[NPCID].absX, NewMoveY));
                }
				return true;
			}
		}
		return false;
	}
        public void PoisonNPC(int NPCID) {
        npcs[NPCID].PoisonClear = 0;
        npcs[NPCID].PoisonDelay = 40;
        }
        public void Poison(int NPCID) {
          if(npcs[NPCID].PoisonDelay <= 1) {
           int hitDiff = 3 + misc.random(15);
           npcs[NPCID].poisondmg = true;
	   NPCHandler.npcs[NPCID].hitDiff = hitDiff;
	   NPCHandler.npcs[NPCID].updateRequired = true;
	   NPCHandler.npcs[NPCID].hitUpdateRequired = true;
           npcs[NPCID].PoisonClear++;
           npcs[NPCID].PoisonDelay = 40;
         }
        }
	public void process() {
		processTick++;

		// Clear update flags
		for (int i = 0; i < maxNPCs; i++) {
			NPC npc = npcs[i];

			if (npc == null) {
				resetNpcFacingGate(i);
				continue;
			}

			if (facingGateNpcs[i] == npc
					&& facingGateTicks[i] >= 0
					&& processTick > facingGateTicks[i]) {
				if (hasNpcUpdateBeforeFacing(npc)) {
					facingGateTicks[i] = -1;
				} else {
					npc.faceUpdateRequired = false;
				}
			}

			npc.clearUpdateFlags();
		}

		// Main NPC processing
		for (int i = 0; i < maxNPCs; i++) {

			NPC npc = npcs[i];

			if (npc == null) {
				continue;
			}
			if (npc.npcType == MINI_ME_NPC_ID) {
				processMiniMe(i, npc);
				continue;
			}

			// Timers
			if (npc.actionTimer > 0) {
				npc.actionTimer--;
			}

			npc.PoisonDelay--;

			if (npc.PoisonClear >= 15) {
				npc.PoisonDelay = 9999999;
			}

			Poison(i);

			// Dead NPCs
			if (npc.IsDead) {
				processDeadNpc(i, npc);
				continue;
			}

			// Give entity-facing its own update before combat or movement updates are queued.
			if (prepareNpcCombatFacing(i, npc)) {
				continue;
			}

			// Standing direction
			if (npc.walkingType == 0
					&& !npc.IsUnderAttack
					&& !npc.IsUnderAttackNpc) {
				handleNpcFacing(npc);
			}

			// Special respawn NPCs
			if (handleSpecialRespawnNpc(i, npc)) {
				continue;
			}

			// Combat / movement
			processNpcCombat(i, npc);

			// Walking
			if (npc.RandomWalk) {
				handleClipping(i);
				npc.getNextNPCMovement();
			}

			// Random speech
			processNpcText(npc);

			// Aggression
			processNpcAggression(i, npc);
		}
	}
	private boolean prepareNpcCombatFacing(int index, NPC npc) {

		if (npc.IsUnderAttack) {
			int playerId = npc.StartKilling;
			if (playerId < 0 || playerId >= PlayerHandler.players.length) {
				resetNpcFacingGate(index);
				return false;
			}

			Player target = PlayerHandler.players[playerId];
			if (target == null || target.IsDead) {
				resetNpcFacingGate(index);
				return false;
			}

			return queueNpcFacingUpdate(index, npc, playerId + 32768, playerId);
		}

		if (npc.IsUnderAttackNpc) {
			int targetIndex = npc.attacknpc;
			if (targetIndex < 0 || targetIndex >= npcs.length) {
				resetNpcFacingGate(index);
				return false;
			}

			NPC target = npcs[targetIndex];
			if (target == null || target == npc || target.IsDead) {
				resetNpcFacingGate(index);
				return false;
			}

			return queueNpcFacingUpdate(index, npc, target.npcId, -1);
		}

		resetNpcFacingGate(index);
		return false;
	}
	private boolean queueNpcFacingUpdate(int index, NPC npc, int targetFace, int playerId) {

		if (facingGateNpcs[index] != npc
				|| facingGateTargets[index] != targetFace
				|| npc.face != targetFace) {
			facingGateNpcs[index] = npc;
			facingGateTargets[index] = targetFace;
			facingGateTicks[index] = -1;
		}

		if (facingGateTicks[index] == -1) {
			if (hasNpcUpdateBeforeFacing(npc)) {
				return true;
			}

			if (playerId >= 0) {
				npc.faceplayer(playerId);
			} else {
				npc.face = targetFace;
				npc.faceUpdateRequired = true;
				npc.updateRequired = true;
			}
			facingGateTicks[index] = processTick;
			return true;
		}

		return processTick <= facingGateTicks[index];
	}
	private boolean hasNpcUpdateBeforeFacing(NPC npc) {
		return npc.textUpdateRequired
				|| npc.animUpdateRequired
				|| npc.hitUpdateRequired
				|| npc.dirUpdateRequired
				|| npc.turnUpdateRequired
				|| npc.faceToUpdateRequired;
	}
	private void resetNpcFacingGate(int index) {
		facingGateNpcs[index] = null;
		facingGateTargets[index] = 0;
		facingGateTicks[index] = -1;
	}
	private boolean handleSpecialRespawnNpc(int index, NPC npc) {

		if (npc.npcType != 1268 && npc.npcType != 1266) {
			return false;
		}

		boolean playerNearby = false;

		for (Player p : PlayerHandler.players) {

			if (p == null) {
				continue;
			}

			if (GoodDistance(
					npc.absX,
					npc.absY,
					p.absX,
					p.absY,
					2)) {

				playerNearby = true;
				break;
			}
		}

		if (playerNearby && !npc.IsClose) {
			npc.actionTimer = 2;
			npc.IsClose = true;
		}

		if (npc.actionTimer == 0 && npc.IsClose) {

			for (Player p : PlayerHandler.players) {

				if (p != null) {
					p.RebuildNPCList = true;
				}
			}

			if (npc.Respawns) {

				int npcType = npc.npcType - 1;

				int makeX = npc.makeX;
				int makeY = npc.makeY;
				int height = npc.heightLevel;

				int rangeX1 = npc.moverangeX1;
				int rangeY1 = npc.moverangeY1;
				int rangeX2 = npc.moverangeX2;
				int rangeY2 = npc.moverangeY2;

				int walkingType = npc.walkingType;
				int maxHp = npc.MaxHP;

				npcs[index] = null;

				newNPC(
						npcType,
						makeX,
						makeY,
						height,
						rangeX1,
						rangeY1,
						rangeX2,
						rangeY2,
						walkingType,
						maxHp,
						true
				);
			}
		}

		return true;
	}
	private void processDeadNpc(int index, NPC npc) {
		if (npc.face != -1
				|| (facingGateNpcs[index] == npc && facingGateTargets[index] == -1)) {
			if (queueNpcFacingUpdate(index, npc, -1, -1)) {
				return;
			}
		}
		resetNpcFacingGate(index);

		// Apply death
		if (npc.actionTimer == 0
				&& !npc.DeadApply
				&& !npc.NeedRespawn) {

			npc.animNumber = DeathAnimation.getNpcDeathAnimation(npc.npcType);

			npc.updateRequired = true;
			npc.animUpdateRequired = true;

			npc.DeadApply = true;
			npc.actionTimer = 10;

			if (npc.followingPlayer
					&& PlayerHandler.players[npc.followPlayer] != null) {

				PlayerHandler.players[npc.followPlayer]
						.summonedNPCS--;
			}

			return;
		}

		// Handle drops
		if (npc.actionTimer == 0
				&& npc.DeadApply
				&& !npc.NeedRespawn) {

			MonsterDropItem(index);
			dropItems(index);

			npc.NeedRespawn = true;
			npc.actionTimer = 60;

			npc.absX = npc.makeX;
			npc.absY = npc.makeY;

			npc.animNumber = 0x328;
			npc.HP = npc.MaxHP;

			npc.updateRequired = true;
			npc.animUpdateRequired = true;

			return;
		}

		// Respawn
		if (npc.actionTimer == 0
				&& npc.NeedRespawn) {

			for (Player p : PlayerHandler.players) {

				if (p != null) {
					p.RebuildNPCList = true;
				}
			}

			if (!npc.Respawns) {
				return;
			}

			int npcType = npc.npcType;

			if (npcType == 1267 || npcType == 1265) {
				npcType++;
			}

			int makeX = npc.makeX;
			int makeY = npc.makeY;
			int height = npc.heightLevel;

			int rangeX1 = npc.moverangeX1;
			int rangeY1 = npc.moverangeY1;
			int rangeX2 = npc.moverangeX2;
			int rangeY2 = npc.moverangeY2;

			int walkingType = npc.walkingType;
			int maxHp = npc.MaxHP;

			npcs[index] = null;

			newNPC(
					npcType,
					makeX,
					makeY,
					height,
					rangeX1,
					rangeY1,
					rangeX2,
					rangeY2,
					walkingType,
					maxHp,
					true
			);
		}
	}
	private int getDeadEmote(int npcType) {

		switch (npcType) {
			case 113:
				return 131;
			case 81:
			case 397:
			case 1766:
			case 1767:
			case 1768:
				return 0x03E;

			case 41:
			case 3866:
				return 0x039;

			case 87:
				return 0x08D;

			case 75:
				return 466;

			case 2026:
				return 0x900;

			case 1158:
				return 1187;

			case 2025:
			case 2027:
			case 2028:
			case 2029:
			case 2030:
			case 2036:
				return 2304;

			case 83:
				return 804;

			case 3200:
				return 3147;

			case 1605:
				return 1508;

			case 49:
			case 50:
			case 53:
			case 54:
			case 55:
			case 941:
			case 1590:
			case 1591:
			case 1592:
				return 92;

			case 2745:
				return 2654;

			case 2627:
				return 2620;

			case 1160:
				return 1180;

			case 2630:
				return 2627;

			case 2740:
				return 2630;

			case 2743:
				return 2646;

			case 2741:
				return 2638;

			default:
				return 2304;
		}
	}
	private void processNpcText(NPC npc) {

		switch (npc.npcType) {

			case 81:
			case 397:
			case 1766:
			case 1767:
			case 1768:
				randomNpcText(npc, 50, 1, "Moo");
				break;

			case 541:
				randomNpcText(npc, 30, 2, "SkillCapes");
				break;

			case 847:
				if (misc.random2(10) == 1) {

					npc.updateRequired = true;
					npc.textUpdateRequired = true;

					npc.textUpdate = misc.random2(1) == 0
							? "Are you brave enough to dare the bounty hunter?"
							: "Click the sacks over there to start!";
				}
				break;

			case 217:
				randomNpcText(npc, 30, 2,
						"You have been jailed for breaking the rules!");
				break;

			case 619:
				randomNpcText(npc, 30, 2,
						"This is as close as im getting.");
				break;

			case 461:
				randomNpcText(npc, 30, 2,
						"Rune's Shop!");
				break;

			case 3005:
				randomNpcText(npc, 30, 2,
						"Ladder For mems only! get's you behind edge bank!");
				break;

			case 554:
				randomNpcText(npc, 30, 2,
						"Rare Gilded Shop!");
				break;

			case 550:
				randomNpcText(npc, 30, 2,
						"Range Shop!");
				break;

			case 1699:
				randomNpcText(npc, 30, 2,
						"Pure Shop!");
				break;

			case 920:
				randomNpcText(npc, 30, 2,
						"Alexandra is FUCKING AWSOME");
				break;

			case 1425:
				randomNpcText(npc, 30, 3,
						"Please dont feed the dinosaurs!");
				break;

			case 355:
				randomNpcText(npc, 30, 3,
						"Mommy can I play with the dinosaurs?");
				break;

			case 2579:
				randomNpcText(npc, 30, 3,
						"Go ahead!");
				break;

			case 949:
			case 2244:
				randomNpcText(npc, 30, 3,
						"Welcome to Moderator Island!");
				break;

			case 2872:
				randomNpcText(npc, 30, 3,
						"Help me please! Im trapped!");
				break;

			case 2475:
				randomNpcText(npc, 30, 2,
						"HAIL FIGMENT");
				break;

			case 28:
				randomNpcText(npc, 30, 2,
						"Apply for members at figmentscape.org");
				break;

			case 1917:
				randomNpcText(npc, 30, 2,
						"Rune Armor Shop!");
				break;

			case 522:
				randomNpcText(npc, 30, 2,
						"General Store!");
				break;

			case 548:
				randomNpcText(npc, 30, 2,
						"Noob Clothing Store!");
				break;

			case 2253:
				randomNpcText(npc, 30, 2,
						"Member Portal!");
				break;

			case 530:
				randomNpcText(npc, 30, 2,
						"Fletching Shop!");
				break;

			case 528:
				randomNpcText(npc, 30, 2,
						"Woodcutting Shop!");
				break;

			case 213:
				randomNpcText(npc, 30, 2,
						"Your This Far? type ::dungeongate!!.");
				break;

			case 520:
				randomNpcText(npc, 30, 2,
						"Member Shop!");
				break;

			case 524:
				randomNpcText(npc, 30, 2,
						"Silab Member Shop!");
				break;

			case 555:
				randomNpcText(npc, 30, 2,
						"Selling farm supplies!");
				break;

			case 561:
				randomNpcText(npc, 30, 2,
						"skilling shop!");
				break;

			case 538:
				randomNpcText(npc, 30, 2,
						"Slayer Shop!");
				break;

			case 2203:
				randomNpcText(npc, 10, 1,
						"Click that glowy thing to claim your prize, *hic*...");
				break;

			case 942:
				if (misc.random2(10) == 1) {

					npc.updateRequired = true;
					npc.textUpdateRequired = true;

					npc.textUpdate = misc.random2(1) == 0
							? "Almost done, use the key drop on the tunnel!"
							: "Coded by Newb 2341, get your prize!";
				}
				break;

			case 1697:
				randomNpcText(npc, 30, 2,
						"Help me get my soul back, by entering in this energy barrier!");
				break;

			case 1686:
				randomNpcText(npc, 30, 2,
						"I hope you die! MWJAJAJAJAJAJA!!!!!!");
				break;

			case 1706:
				randomNpcText(npc, 30, 2,
						"Another lost soul, MWJAJAJAJAJA!!!!!");
				break;

			case 49:
				randomNpcText(npc, 30, 2,
						"We're the gateway to hell! fite us and die!!!!!!!!!");
				break;

			case 529:
				randomNpcText(npc, 30, 2,
						"C00LIO!");
				break;

			case 3117:
				randomNpcText(npc, 30, 2,
						"Selling Shitty St00f");
				break;

			case 866:
				randomNpcText(npc, 30, 2,
						"Et .. Phone .. Home!");
				break;

			case 549:
				randomNpcText(npc, 30, 2,
						"Smithin' Shop");
				break;

			case 558:
				randomNpcText(npc, 30, 2,
						"Herblore Shop!");
				break;

			case 553:
				randomNpcText(npc, 30, 2,
						"No Rules, Get Mage Bank PK supplies here!");
				break;

			case 1451:
			case 33:
				randomNpcText(npc, 30, 1,
						"Tele to varrock");
				break;

			case 37:
				randomNpcText(npc, 30, 1,
						"Tele to tzhaar caves");
				break;

			case 1201:
				randomNpcText(npc, 30, 1,
						"DO YOU DARE ENTER THE BLACK DRAGONS LAIR?");
				break;

			case 1199:
				randomNpcText(npc, 30, 1,
						"GO THROUGH THIS DOOR TO TELEPORT TO THE BLACK DRAGON CAVE");
				break;

			case 2301:
				randomNpcText(npc, 30, 1,
						"Tele to the monkey training area");
				break;

			case 1659:
				randomNpcText(npc, 30, 1,
						"Join Figment.exofire.net");
				break;

			case 1552:

				if (misc.random2(50) <= 3) {

					npc.updateRequired = true;
					npc.textUpdateRequired = true;

					npc.textUpdate = misc.random2(1) == 0
							? "I shoulda never sold that crack! Ho HO HO!!"
							: (PlayerHandler.isPlayerOn("admin")
							? "Admin is ONLINE"
							: "Admin is OFFLINE");
				}
				break;
		}
	}
	private void handleNpcFacing(NPC npc) {

		switch (npc.npcType) {

			case 1716:
				if (npc.absX == 3182 && npc.absY == 9631) {
					npc.turnNpc(npc.absX - 1, npc.absY);
				}
				break;

			case 494:
				if (npc.absX == 3256 && npc.absY == 3418) {
					npc.turnNpc(npc.absX, npc.absY + 1);
				}
				break;

			default:
				npc.turnNpc(npc.absX, npc.absY + 1);
				break;
		}
	}
	private void processNpcCombat(int index, NPC npc) {

		if (npc.RandomWalk
				&& misc.random2(10) == 1
				&& npc.moverangeX1 > 0
				&& npc.moverangeY1 > 0
				&& npc.moverangeX2 > 0
				&& npc.moverangeY2 > 0) {

			randomWalkNpc(index, npc);
			return;
		}

		if (npc.IsUnderAttack) {

			if (isMageNpc(npc.npcType)) {
				AttackPlayerMage(index);
			} else {
				AttackPlayer(index);
			}

			return;
		}

		if (npc.IsUnderAttackNpc) {

			if (isMageNpc(npc.npcType)) {
				AttackNPCMage(index);
			} else {
				AttackNPC(index);
			}

			return;
		}

		if (npc.followingPlayer
				&& npc.followPlayer > 0
				&& PlayerHandler.players[npc.followPlayer] != null) {

			FollowPlayer(index);
		}
	}
	private void randomWalkNpc(int index, NPC npc) {

		int moveX = misc.random(1);
		int moveY = misc.random(1);

		switch (misc.random2(4)) {

			case 1:
				moveX = -moveX;
				moveY = -moveY;
				break;

			case 2:
				moveX = -moveX;
				break;

			case 3:
				moveY = -moveY;
				break;
		}

		if (IsInRange(index, moveX, moveY)) {
			npc.moveX = moveX;
			npc.moveY = moveY;
		}

		npc.updateRequired = true;
	}
	private boolean isMageNpc(int npcType) {

		switch (npcType) {

			case 1913:
			case 1241:
			case 1974:
			case 1975:
			case 1977:
			case 1105:
			case 1914:
			case 1053:
			case 1246:
			case 1159:
			case 54:
			case 55:
			case 509:
				return true;
		}

		return false;
	}
	private NPCStatLoader.NPCStats getNpcStats(int npcType) {
		return server.npcStatLoader == null ? null : server.npcStatLoader.getStats(npcType);
	}

	private void applyNpcStats(NPC npc) {
		NPCStatLoader.NPCStats stats = getNpcStats(npc.npcType);
		if (stats != null && stats.maxHit > 0) {
			npc.MaxHit = stats.maxHit;
		}
	}

	private int getNpcAttackSpeed(int npcType, int fallback) {
		NPCStatLoader.NPCStats stats = getNpcStats(npcType);
		return stats != null && stats.attackSpeed > 0 ? stats.attackSpeed : fallback;
	}

	static void clearNpcUnderAttackIfPresent(NPC[] npcs, int npcIndex) {
		if (npcs == null || npcIndex < 0 || npcIndex >= npcs.length) {
			return;
		}

		NPC npc = npcs[npcIndex];
		if (npc != null) {
			npc.IsUnderAttack = false;
		}
	}

	static int calculateNpcMaxHit(int strengthLevel, int configuredMaxHit, int fallbackMaxHit) {
		if (configuredMaxHit > 0) {
			return configuredMaxHit;
		}

		int strengthMaxHit = calculateMaxHitFromStrength(strengthLevel);
		if (strengthMaxHit > 0) {
			return strengthMaxHit;
		}

		return Math.max(0, fallbackMaxHit);
	}

	static int calculateMaxHitFromStrength(int strengthLevel) {
		if (strengthLevel <= 0) {
			return 0;
		}

		double effectiveStrength = (double) strengthLevel + 8.0;
		return (int) Math.floor(0.5 + effectiveStrength * 64.0 / 640.0);
	}

	private int calculateNpcHit(NPC npc, client player, int attackType) {
		NPCStatLoader.NPCStats stats = getNpcStats(npc.npcType);
		if (stats == null) {
			return misc.random(Math.max(0, npc.MaxHit));
		}

		int attackLevel;
		switch (attackType) {
			case 1:
				attackLevel = stats.ranged > 0 ? stats.ranged : stats.attack;
				break;
			case 2:
				attackLevel = stats.magic > 0 ? stats.magic : stats.attack;
				break;
			default:
				attackLevel = stats.attack;
				break;
		}
		attackLevel = Math.max(1, attackLevel);

		long attackRoll = (long) (attackLevel + 8) * (attackLevel / 2L + 64);
		int defenseLevel = Math.max(1, player.playerLevel[player.playerDefence]);
		int defenseBonus;
		switch (attackType) {
			case 1:
				defenseBonus = player.playerBonus[9];
				break;
			case 2:
				defenseBonus = player.playerBonus[8];
				break;
			default:
				defenseBonus = (player.playerBonus[5] + player.playerBonus[6]
						+ player.playerBonus[7]) / 3;
				break;
		}
		long defenseRoll = (long) (defenseLevel + 8) * (Math.max(-63, defenseBonus) + 64L);

		double hitChance = attackRoll > defenseRoll
				? 1.0 - (double) (defenseRoll + 2) / (2.0 * (attackRoll + 1))
				: (double) attackRoll / (2.0 * (defenseRoll + 1));
		if (Math.random() > hitChance) {
			return 0;
		}

		int maxHit = calculateNpcMaxHit(stats.strength, stats.maxHit, npc.MaxHit);
		return misc.random(Math.max(0, maxHit));
	}

	public int applyNpcDefenseAccuracy(NPC npc, client player, int damage, int attackType) {
		NPCStatLoader.NPCStats stats = npc == null ? null : getNpcStats(npc.npcType);
		if (stats == null) {
			return damage;
		}

		int attackLevel;
		int attackBonus;
		int defenseLevel;
		switch (attackType) {
			case 1:
				attackLevel = player.playerLevel[player.playerRanged];
				attackBonus = player.playerBonus[4];
				defenseLevel = stats.rangedDefense > 0 ? stats.rangedDefense : stats.defense;
				break;
			case 2:
				attackLevel = player.playerLevel[player.playerMagic];
				attackBonus = player.playerBonus[3];
				defenseLevel = stats.magicDefense > 0 ? stats.magicDefense : stats.defense;
				break;
			default:
				attackLevel = player.playerLevel[player.playerAttack];
				attackBonus = (player.playerBonus[0] + player.playerBonus[1]
						+ player.playerBonus[2]) / 3;
				defenseLevel = stats.defense;
				break;
		}

		attackLevel = Math.max(1, attackLevel);
		defenseLevel = Math.max(1, defenseLevel);
		long attackRoll = (attackLevel + 8L) * (Math.max(-63, attackBonus) + 64L);
		long defenseRoll = (defenseLevel + 8L) * (defenseLevel / 2L + 64L);
		double hitChance = attackRoll > defenseRoll
				? 1.0 - (double) (defenseRoll + 2) / (2.0 * (attackRoll + 1))
				: (double) attackRoll / (2.0 * (defenseRoll + 1));
		return Math.random() > hitChance ? 0 : damage;
	}

	private void randomNpcText(NPC npc, int random, int chance, String text) {

		if (misc.random2(random) <= chance) {

			npc.updateRequired = true;
			npc.textUpdateRequired = true;
			npc.textUpdate = text;
		}
	}
	private void processNpcAggression(int index, NPC npc) {

		if (!shouldCheckNpcAggression(npc.npcType, npc.StartKilling)) {
			return;
		}

		int npcCombat = GetNpcCombatLevel(npc.npcType);
		for (Player p : PlayerHandler.players) {

			if (p == null) {
				continue;
			}

			client player = (client) p;

			if (player == null) {
				continue;
			}

			int distance = player.distanceToPoint(npc.absX, npc.absY);
			if (distance > 20 || player.heightLevel != npc.heightLevel
					|| player.combatLevel >= (npcCombat * 2)) {
				continue;
			}

			// Another NPC is already attacking this player
			if (isPlayerAlreadyUnderAttack(player.playerId)) {
				continue;
			}

			npc.StartKilling = player.playerId;
			npc.RandomWalk = false;
			npc.IsUnderAttack = true;
			break;
		}
	}
	static boolean shouldCheckNpcAggression(int npcType, int startKilling) {
		return startKilling <= 0 && isAggressiveNpc(npcType);
	}
	private boolean isPlayerAlreadyUnderAttack(int playerId) {

		for (int i = 0; i < maxNPCs; i++) {

			NPC otherNpc = npcs[i];

			if (otherNpc == null) {
				continue;
			}

			// NPC is actively targeting player
			if (otherNpc.StartKilling == playerId
					&& !otherNpc.IsDead) {
				return true;
			}
		}

		return false;
	}
	private static boolean isAggressiveNpc(int npcType) {

		switch (npcType) {

			case 1913:
			case 2745:
			case 1977:
			case 1975:
			case 50:
			case 107:
			case 144:
			case 1625:
			case 1053:
			case 1974:
			case 1566:
			case 1105:
			case 1558:
			case 1914:
			case 1160:
			case 2627:
			case 2630:
			case 2740:
			case 2743:
			case 2741:
			case 2746:
			case 2610:
			case 1588:
			case 1591:
			case 1585:
			case 1590:
			case 677:
			case 53:
			case 1592:
			case 1593:
				return true;
		}

		return false;
	}
//	public void process() {
//		for (int i = 0; i < maxNPCs; i++) {
//			if (npcs[i] == null) continue;
//			npcs[i].clearUpdateFlags();
//		}
//
//
//		for(int i = 0; i < maxNPCs; i++) {
//			if (npcs[i] != null) {
//				if (npcs[i].actionTimer > 0) {
//					npcs[i].actionTimer--;
//				}
//				if (npcs[i].walkingType == 0) {
//				    switch(npcs[i].npcType) {
//			        case 1716: // ham
//			        /**
//			        * absX and absY of a specific npc you want to change face direction,
//			        * if you want all the npcs of the same type to  face
//			        * the same direction remove it
//			        **/
//			        if(npcs[i].absX == 3182 && npcs[i].absY == 9631) {
//
//			        /**
//			         * this turns the npc
//			         * +1 to absX makes the npc face east,
//			         * -1 to absX makes it face west.
//			         * +1 to absY makes it face north and
//			         * -1 to absY makes it face south.
//			         **/
//			            npcs[i].turnNpc(npcs[i].absX-1, npcs[i].absY);
//
//			         }
//				  break;
//				        case 494: // banker
//				        /**
//				        * absX and absY of a specific npc you want to change face direction,
//				        * if you want all the npcs of the same type to  face
//				        * the same direction remove it
//				        **/
//				        if(npcs[i].absX == 3256 && npcs[i].absY == 3418) {
//
//				        /**
//				         * this turns the npc
//				         * +1 to absX makes the npc face east,
//				         * -1 to absX makes it face west.
//				         * +1 to absY makes it face north and
//				         * -1 to absY makes it face south.
//				         **/
//				            npcs[i].turnNpc(npcs[i].absX, npcs[i].absY+1);
//
//				         }
//					  break;
//
//				         default: // applies to all npc who are only standing, remove if not needed
//					  npcs[i].turnNpc(npcs[i].absX, npcs[i].absY+1);
//					  break;
//				    }
//				}
//                                Poison(i);
//                                npcs[i].PoisonDelay -= 1;
//                                if(npcs[i].PoisonClear >= 15)
//                                npcs[i].PoisonDelay = 9999999;
//				if (npcs[i].IsDead == false) {
//					if (npcs[i].npcType == 1268 || npcs[i].npcType == 1266) {
//						for (int j = 1; j < PlayerHandler.maxPlayers; j++) {
//							if (PlayerHandler.players[j] != null) {
//								if (GoodDistance(npcs[i].absX, npcs[i].absY, PlayerHandler.players[j].absX, PlayerHandler.players[j].absY, 2) == true && npcs[i].IsClose == false) {
//									npcs[i].actionTimer = 2;
//									npcs[i].IsClose = true;
//								}
//							}
//						}
//
//						if (npcs[i].actionTimer == 0 && npcs[i].IsClose == true) {
//							for (int j = 1; j < PlayerHandler.maxPlayers; j++) {
//								if (PlayerHandler.players[j] != null) {
//									PlayerHandler.players[j].RebuildNPCList = true;
//								}
//							}
//                                                        if(npcs[i].Respawns) {
//							int old1 = (npcs[i].npcType - 1);
//							int old2 = npcs[i].makeX;
//							int old3 = npcs[i].makeY;
//							int old4 = npcs[i].heightLevel;
//							int old5 = npcs[i].moverangeX1;
//							int old6 = npcs[i].moverangeY1;
//							int old7 = npcs[i].moverangeX2;
//							int old8 = npcs[i].moverangeY2;
//							int old9 = npcs[i].walkingType;
//							int old10 = npcs[i].MaxHP;
//							npcs[i] = null;
//							newNPC(old1, old2, old3, old4, old5, old6, old7, old8, old9, old10, true);
//                                                        }
//						}
//					} else if (npcs[i].RandomWalk == true && misc.random2(10) == 1 && npcs[i].moverangeX1 > 0 && npcs[i].moverangeY1 > 0 && npcs[i].moverangeX2 > 0 && npcs[i].moverangeY2 > 0) { //Move NPC
//						int MoveX = misc.random(1);
//						int MoveY = misc.random(1);
//						int Rnd = misc.random2(4);
//						if (Rnd == 1) {
//							MoveX = -(MoveX);
//							MoveY = -(MoveY);
//						} else if (Rnd == 2) {
//							MoveX = -(MoveX);
//						} else if (Rnd == 3) {
//							MoveY = -(MoveY);
//						}
//						if (IsInRange(i, MoveX, MoveY) == true) {
//							npcs[i].moveX = MoveX;
//							npcs[i].moveY = MoveY;
//						}
//						npcs[i].updateRequired = true;
//					} else if (npcs[i].RandomWalk == false && npcs[i].IsUnderAttack == true) {
//                                                if(npcs[i].npcType == 1913 || npcs[i].npcType == 1241 || npcs[i].npcType == 1974 || npcs[i].npcType == 1977 || npcs[i].npcType == 1975 || npcs[i].npcType == 1105 || npcs[i].npcType == 1914 || npcs[i].npcType == 1053 || npcs[i].npcType == 1246 || npcs[i].npcType == 1159 || npcs[i].npcType == 54)
//                                                AttackPlayerMage(i);
//                                                else
//						AttackPlayer(i);
//					} else if (npcs[i].followingPlayer && npcs[i].followPlayer > 0 && PlayerHandler.players[npcs[i].followPlayer] != null) {
//                                                if(PlayerHandler.players[npcs[i].followPlayer].AttackingOn > 0) {
//                                                int follow = npcs[i].followPlayer;
//                                                npcs[i].StartKilling = PlayerHandler.players[follow].AttackingOn;
//                                                npcs[i].RandomWalk = true;
//                                                npcs[i].IsUnderAttack = true;
//                                                if(npcs[i].StartKilling > 0) {
//                                                if(npcs[i].npcType == 1913 || npcs[i].npcType == 509 || npcs[i].npcType == 1977 || npcs[i].npcType == 1105 || npcs[i].npcType == 1974 || npcs[i].npcType == 1975 || npcs[i].npcType == 1053 || npcs[i].npcType == 1914 || npcs[i].npcType == 1241 || npcs[i].npcType == 1246 || npcs[i].npcType == 55)
//                                                AttackPlayerMage(i);
//                                                else
//                                                AttackPlayer(i);
//                                                }
//
//                                                }
//                                                else {
//                                                FollowPlayer(i);
//                                                }
//					} else if (npcs[i].followingPlayer && npcs[i].followPlayer > 0 && PlayerHandler.players[npcs[i].followPlayer] != null) {
//                                                if(PlayerHandler.players[npcs[i].followPlayer].attacknpc > 0) {
//                                                int follow = npcs[i].followPlayer;
//                                                npcs[i].attacknpc = PlayerHandler.players[follow].attacknpc;
//                                                npcs[i].IsUnderAttackNpc = true;
//                                                npcs[npcs[i].attacknpc].IsUnderAttackNpc = true;
//                                                if(npcs[i].attacknpc > 0) {
//                                                if(npcs[i].npcType == 1913 || npcs[i].npcType == 1241 || npcs[i].npcType == 1977 || npcs[i].npcType == 1974 || npcs[i].npcType == 1105 || npcs[i].npcType == 1975 || npcs[i].npcType == 1914 || npcs[i].npcType == 1053 || npcs[i].npcType == 1246)
//                                                AttackNPCMage(i);
//                                                else
//						AttackNPC(i);
//                                                }
//                                                }
//                                                else {
//                                                FollowPlayer(i);
//                                                }
//
//
//					}  else if (npcs[i].IsUnderAttackNpc == true) {
//						AttackNPC(i);
//                                                /*if(misc.random(50) == 1) {
//							npcs[i].updateRequired = true;
//							npcs[i].textUpdateRequired = true;
//							npcs[i].textUpdate = "I had ya ma last night bitch";
//                                                }
//                                                if(misc.random(50) == 3) {
//							npcs[i].updateRequired = true;
//							npcs[i].textUpdateRequired = true;
//							npcs[i].textUpdate = "Haha I own you neeb";
//                                                }
//                                                if(misc.random(50) == 5) {
//							npcs[i].updateRequired = true;
//							npcs[i].textUpdateRequired = true;
//							npcs[i].textUpdate = "Cmon then bitch";
//                                                }
//                                                if(misc.random(50) == 7) {
//							npcs[i].updateRequired = true;
//							npcs[i].textUpdateRequired = true;
//							npcs[i].textUpdate = "ARGHH!";
//                                                }
//                                                if(misc.random(50) == 9) {
//							npcs[i].updateRequired = true;
//							npcs[i].textUpdateRequired = true;
//							npcs[i].textUpdate = "Owch that hurt!";
//                                                }*/
//					} /*else if (i == 94) {
//                                                npcs[i].attacknpc = 95;
//                                                npcs[i].IsUnderAttackNpc = true;
//                                                npcs[95].IsUnderAttackNpc = true;
//						AttackNPC(i);
//					} else if (i == 96) {
//                                                npcs[i].attacknpc = 97;
//                                                npcs[i].IsUnderAttackNpc = true;
//                                                npcs[97].IsUnderAttackNpc = true;
//						AttackNPC(i);
//					} */
//					if (npcs[i].RandomWalk == true) {
//						handleClipping(i);
//						npcs[i].getNextNPCMovement();
//					}
//					if (npcs[i].npcType == 81 || npcs[i].npcType == 397 || npcs[i].npcType == 1766 || npcs[i].npcType == 1767 || npcs[i].npcType == 1768) {
//						if (misc.random2(50) == 1) {
//							npcs[i].updateRequired = true;
//							npcs[i].textUpdateRequired = true;
//							npcs[i].textUpdate = "Moo";
//						}
//					}
//if (npcs[i].npcType == 541) {
//if (misc.random2(30) <= 2) {
//npcs[i].updateRequired = true;
//npcs[i].textUpdateRequired = true;
//npcs[i].textUpdate = "SkillCapes";
//}
//}
//                        if (npcs[i].npcType == 847) {
//                        if (misc.random2(10) == 1) {
//                            npcs[i].updateRequired = true;
//                            npcs[i].textUpdateRequired = true;
//                            npcs[i].textUpdate = "Are you brave enough to dare the bounty hunter?";
//                        }
//                        }
//if (npcs[i].npcType == 217) {
//if (misc.random2(30) <= 2) {
//npcs[i].updateRequired = true;
//npcs[i].textUpdateRequired = true;
//npcs[i].textUpdate = "You have been jailed for breaking the rules!";
//}
//}
//if (npcs[i].npcType == 619) {
//if (misc.random2(30) <= 2) {
//npcs[i].updateRequired = true;
//npcs[i].textUpdateRequired = true;
//npcs[i].textUpdate = "This is as close as im getting.";
//}
//}
//if (npcs[i].npcType == 461) {
//if (misc.random2(30) <= 2) {
//npcs[i].updateRequired = true;
//npcs[i].textUpdateRequired = true;
//npcs[i].textUpdate = "Rune's Shop!";
//}
//}
//					if (npcs[i].npcType == 3005) {
//						if (misc.random2(30) <= 2) {
//							npcs[i].updateRequired = true;
//							npcs[i].textUpdateRequired = true;
//							npcs[i].textUpdate = "Ladder For mems only! get's you behind edge bank!";
//						}
//					}
//if (npcs[i].npcType == 554) {
//if (misc.random2(30) <= 2) {
//npcs[i].updateRequired = true;
//npcs[i].textUpdateRequired = true;
//npcs[i].textUpdate = "Rare Gilded Shop!";
//}
//}
//if (npcs[i].npcType == 550) {
//if (misc.random2(30) <= 2) {
//npcs[i].updateRequired = true;
//npcs[i].textUpdateRequired = true;
//npcs[i].textUpdate = "Range Shop!";
//}
//}
//if (npcs[i].npcType == 1699) {
//if (misc.random2(30) <= 2) {
//npcs[i].updateRequired = true;
//npcs[i].textUpdateRequired = true;
//npcs[i].textUpdate = "Pure Shop!";
//}
//}
//if (npcs[i].npcType == 920) {
//if (misc.random2(30) <= 2) {
//npcs[i].updateRequired = true;
//npcs[i].textUpdateRequired = true;
//npcs[i].textUpdate = "Alexandra is FUCKING AWSOME";
//}
//}
//if (npcs[i].npcType == 1425) {
//if (misc.random2(30) <= 3) {
//npcs[i].updateRequired = true;
//npcs[i].textUpdateRequired = true;
//npcs[i].textUpdate = "Please dont feed the dinosaurs!";
//}
//}
//if (npcs[i].npcType == 355) {
//if (misc.random2(30) <= 3) {
//npcs[i].updateRequired = true;
//npcs[i].textUpdateRequired = true;
//npcs[i].textUpdate = "Mommy can I play with the dinosaurs?";
//}
//}
//if (npcs[i].npcType == 2579) {
//if (misc.random2(30) <= 3) {
//npcs[i].updateRequired = true;
//npcs[i].textUpdateRequired = true;
//npcs[i].textUpdate = "Go ahead!";
//}
//}
//if (npcs[i].npcType == 949)
//					{
//					if (misc.random2(30) <= 3)
//						{
//							npcs[i].updateRequired = true;
//							npcs[i].textUpdateRequired = true;
//							npcs[i].textUpdate = "Welcome to Moderator Island!";
//						}
//					}
//					if (npcs[i].npcType == 2244)
//					{
//						if (misc.random2(30) <= 3)
//						{
//							npcs[i].updateRequired = true;
//							npcs[i].textUpdateRequired = true;
//							npcs[i].textUpdate = "Welcome to Moderator Island!";
//						}
//					}
//if (npcs[i].npcType == 2872) {
//if (misc.random2(30) <= 3) {
//npcs[i].updateRequired = true;
//npcs[i].textUpdateRequired = true;
//npcs[i].textUpdate = "Help me please! Im trapped!";
//}
//}
//if (npcs[i].npcType == 2475) {
//if (misc.random2(30) <= 2) {
//npcs[i].updateRequired = true;
//npcs[i].textUpdateRequired = true;
//npcs[i].textUpdate = "HAIL FIGMENT";
//}
//}
//if (npcs[i].npcType == 28) {
//if (misc.random2(30) <= 2) {
//npcs[i].updateRequired = true;
//npcs[i].textUpdateRequired = true;
//npcs[i].textUpdate = "Apply for members at figmentscape.org";
//}
//}
//if (npcs[i].npcType == 1917) {
//if (misc.random2(30) <= 2) {
//npcs[i].updateRequired = true;
//npcs[i].textUpdateRequired = true;
//npcs[i].textUpdate = "Rune Armor Shop!";
//}
//}
//if (npcs[i].npcType == 522) {
//if (misc.random2(30) <= 2) {
//npcs[i].updateRequired = true;
//npcs[i].textUpdateRequired = true;
//npcs[i].textUpdate = "General Store!";
//}
//}
//if (npcs[i].npcType == 548) {
//if (misc.random2(30) <= 2) {
//npcs[i].updateRequired = true;
//npcs[i].textUpdateRequired = true;
//npcs[i].textUpdate = "Noob Clothing Store!";
//}
//}
//if (npcs[i].npcType == 2253) {
//if (misc.random2(30) <= 2) {
//npcs[i].updateRequired = true;
//npcs[i].textUpdateRequired = true;
//npcs[i].textUpdate = "Member Portal!";
//}
//}
//if (npcs[i].npcType == 530) {
//if (misc.random2(30) <= 2) {
//npcs[i].updateRequired = true;
//npcs[i].textUpdateRequired = true;
//npcs[i].textUpdate = "Fletching Shop!";
//}
//}
//if (npcs[i].npcType == 528) {
//if (misc.random2(30) <= 2) {
//npcs[i].updateRequired = true;
//npcs[i].textUpdateRequired = true;
//npcs[i].textUpdate = "Woodcutting Shop!";
//}
//}
//if (npcs[i].npcType == 213) {
//if (misc.random2(30) <= 2) {
//npcs[i].updateRequired = true;
//npcs[i].textUpdateRequired = true;
//npcs[i].textUpdate = "Your This Far? type ::dungeongate!!.";
//}
//}
//if (npcs[i].npcType == 520) {
//if (misc.random2(30) <= 2) {
//npcs[i].updateRequired = true;
//npcs[i].textUpdateRequired = true;
//npcs[i].textUpdate = "Member Shop!";
//}
//}
//if (npcs[i].npcType == 524) {
//if (misc.random2(30) <= 2) {
//npcs[i].updateRequired = true;
//npcs[i].textUpdateRequired = true;
//npcs[i].textUpdate = "Silab Member Shop!";
//}
//}
//if (npcs[i].npcType == 555) {
//if (misc.random2(30) <= 2) {
//npcs[i].updateRequired = true;
//npcs[i].textUpdateRequired = true;
//npcs[i].textUpdate = "Selling farm supplies!";
//}
//}
//if (npcs[i].npcType == 561) {
//if (misc.random2(30) <= 2) {
//npcs[i].updateRequired = true;
//npcs[i].textUpdateRequired = true;
//npcs[i].textUpdate = "skilling shop!";
//}
//}
//if (npcs[i].npcType == 538) {
//if (misc.random2(30) <= 2) {
//npcs[i].updateRequired = true;
//npcs[i].textUpdateRequired = true;
//npcs[i].textUpdate = "Slayer Shop!";
//}
//}
//						if (npcs[i].npcType == 847) {
//						if (misc.random2(10) == 1) {
//							npcs[i].updateRequired = true;
//							npcs[i].textUpdateRequired = true;
//							npcs[i].textUpdate = "Are you brave enough to dare the minigame?";
//						}
//						}
//						if (npcs[i].npcType == 2203) {
//						if (misc.random2(10) == 1) {
//							npcs[i].updateRequired = true;
//							npcs[i].textUpdateRequired = true;
//							npcs[i].textUpdate = "Click that glowy thing to claim your prize, *hic*...";
//						}
//						}
//						if (npcs[i].npcType == 847) {
//						if (misc.random2(10) == 1) {
//							npcs[i].updateRequired = true;
//							npcs[i].textUpdateRequired = true;
//							npcs[i].textUpdate = "Click the sacks over there to start!";
//						}
//						}
//						if (npcs[i].npcType == 942) {
//						if (misc.random2(10) == 1) {
//							npcs[i].updateRequired = true;
//							npcs[i].textUpdateRequired = true;
//							npcs[i].textUpdate = "Almost done, use the key drop on the tunnel!";
//						}
//						}
//						if (npcs[i].npcType == 942) {
//						if (misc.random2(10) == 1) {
//							npcs[i].updateRequired = true;
//							npcs[i].textUpdateRequired = true;
//							npcs[i].textUpdate = "Coded by Newb 2341, get your prize!";
//						}
//						}
// if (npcs[i].npcType == 1697) { //clankilla 1: you don't have to add him if you don't want
//                        if (misc.random2(30) <= 2) {
//                            npcs[i].updateRequired = true;
//                            npcs[i].textUpdateRequired = true;
//                            npcs[i].textUpdate = "Help me get my soul back, by entering in this energy barrier!";
//                        }
//                    }
//		    if (npcs[i].npcType == 1686) {
//                        if (misc.random2(30) <= 2) {
//                            npcs[i].updateRequired = true;
//                            npcs[i].textUpdateRequired = true;
//                            npcs[i].textUpdate = "I hope you die! MWJAJAJAJAJAJA!!!!!!";
//                        }
//                    }
//		    if (npcs[i].npcType == 1706) {
//                        if (misc.random2(30) <= 2) {
//                            npcs[i].updateRequired = true;
//                            npcs[i].textUpdateRequired = true;
//                            npcs[i].textUpdate = "Another lost soul, MWJAJAJAJAJA!!!!!";
//                        }
//                    }
//		    if (npcs[i].npcType == 49) {
//                        if (misc.random2(30) <= 2) {
//                            npcs[i].updateRequired = true;
//                            npcs[i].textUpdateRequired = true;
//                            npcs[i].textUpdate = "We're the gateway to hell! fite us and die!!!!!!!!!";
//                        }
//                    }
//
//if (npcs[i].npcType == 529) {
//if (misc.random2(30) <= 2) {
//npcs[i].updateRequired = true;
//npcs[i].textUpdateRequired = true;
//npcs[i].textUpdate = "C00LIO!";
//}
//}
//
//if (npcs[i].npcType == 3117) {
//if (misc.random2(30) <= 2) {
//npcs[i].updateRequired = true;
//npcs[i].textUpdateRequired = true;
//npcs[i].textUpdate = "Selling Shitty St00f";
//}
//}
//if (npcs[i].npcType == 866) {
//if (misc.random2(30) <= 2) {
//npcs[i].updateRequired = true;
//npcs[i].textUpdateRequired = true;
//npcs[i].textUpdate = "Et .. Phone .. Home!";
//}
//}
//if (npcs[i].npcType == 549) {
//if (misc.random2(30) <= 2) {
//npcs[i].updateRequired = true;
//npcs[i].textUpdateRequired = true;
//npcs[i].textUpdate = "Smithin' Shop";
//}
//}
//if (npcs[i].npcType == 558) {
//if (misc.random2(30) <= 2) {
//npcs[i].updateRequired = true;
//npcs[i].textUpdateRequired = true;
//npcs[i].textUpdate = "Herblore Shop!";
//}
//}
//if (npcs[i].npcType == 553) {
//if (misc.random2(30) <= 2) {
//npcs[i].updateRequired = true;
//npcs[i].textUpdateRequired = true;
//npcs[i].textUpdate = "No Rules, Get Mage Bank PK supplies here!";
//}
//}
//for (Player p : PlayerHandler.players)
//{
//  client person = (client)p;
// if(p != null && person != null)
//{
//   if(p != null && person != null)
//{
//     if (person.distanceToPoint(npcs[i].absX, npcs[i].absY) >= 5)
//{
//    npcs[i].RandomWalk = true;
//}
//}
//}
//}
//for (Player p : PlayerHandler.players)
//{
//  client person = (client)p;
// if(p != null && person != null)
//{
//   if(p != null && person != null)
//{
//     if (person.distanceToPoint(npcs[i].absX, npcs[i].absY) >= 5)
//     if (npcs[i].npcType != 1913 || npcs[i].npcType == 2745 || npcs[i].npcType == 1625 || npcs[i].npcType == 50 || npcs[i].npcType == 1977 || npcs[i].npcType == 1975 || npcs[i].npcType == 1160 || npcs[i].npcType == 1974 || npcs[i].npcType == 1053 || npcs[i].npcType == 1105 || npcs[i].npcType == 1566 || npcs[i].npcType == 1558 || npcs[i].npcType == 1914 || npcs[i].npcType == 2627 || npcs[i].npcType == 2630 || npcs[i].npcType == 2743 || npcs[i].npcType == 2740 || npcs[i].npcType == 2741 || npcs[i].npcType == 2746 || npcs[i].npcType == 1560 || npcs[i].npcType == 2610)
//{
//    npcs[i].RandomWalk = true;
//}
//}
//}
//}
//						 for (Player p : PlayerHandler.players)
//{
//  client person = (client)p;
// if(p != null && person != null)
//{
//   if(p != null && person != null)
//{
//     if (person.distanceToPoint(npcs[i].absX, npcs[i].absY) <= 20 && p.heightLevel == npcs[i].heightLevel)
//     if (npcs[i].npcType == 1913 || npcs[i].npcType == 2745 || npcs[i].npcType == 1977 || npcs[i].npcType == 1975 || npcs[i].npcType == 50 || npcs[i].npcType == 1625 || npcs[i].npcType == 1053 || npcs[i].npcType == 1974 || npcs[i].npcType == 1566 || npcs[i].npcType == 1105 || npcs[i].npcType == 1558 || npcs[i].npcType == 1914 || npcs[i].npcType == 1160 || npcs[i].npcType == 2627 || npcs[i].npcType == 2630 || npcs[i].npcType == 2740 || npcs[i].npcType == 2743 || npcs[i].npcType == 2741 || npcs[i].npcType == 2746 || npcs[i].npcType == 2610)
//{
//    npcs[i].StartKilling = person.playerId;
//    npcs[i].RandomWalk = false;
//    npcs[i].IsUnderAttack = true;
//} else if (person.distanceToPoint(npcs[i].absX, npcs[i].absY) >= 21 || person.heightLevel != npcs[i].heightLevel)
//     if (npcs[i].npcType == 1913 || npcs[i].npcType == 2745 || npcs[i].npcType == 1977 || npcs[i].npcType == 1975 || npcs[i].npcType == 50 || npcs[i].npcType == 1625 || npcs[i].npcType == 1053 || npcs[i].npcType == 1974 || npcs[i].npcType == 1566 || npcs[i].npcType == 1105 || npcs[i].npcType == 1558 || npcs[i].npcType == 1914 || npcs[i].npcType == 1160 || npcs[i].npcType == 2627 || npcs[i].npcType == 2630 || npcs[i].npcType == 2740 || npcs[i].npcType == 2743 || npcs[i].npcType == 2741 || npcs[i].npcType == 2746 || npcs[i].npcType == 2610)
//{
//    npcs[i].RandomWalk = true;
//}
//}
//}
//}				if (npcs[i].npcType == 1451) {
//						if (misc.random2(30) == 1) {
//							npcs[i].updateRequired = true;
//							npcs[i].textUpdateRequired = true;
//							npcs[i].textUpdate = "Tele to varrock";
//						}
//						}
//						if (npcs[i].npcType == 33) {
//						if (misc.random2(30) == 1) {
//							npcs[i].updateRequired = true;
//							npcs[i].textUpdateRequired = true;
//							npcs[i].textUpdate = "Tele to varrock";
//						}
//						}
//						if (npcs[i].npcType == 37) {
//						if (misc.random2(30) == 1) {
//							npcs[i].updateRequired = true;
//							npcs[i].textUpdateRequired = true;
//							npcs[i].textUpdate = "Tele to tzhaar caves";
//						}
//					}
//
//					if (npcs[i].npcType == 1201) {
//						if (misc.random2(30) == 1) {
//							npcs[i].updateRequired = true;
//							npcs[i].textUpdateRequired = true;
//							npcs[i].textUpdate = "DO YOU DARE ENTER THE BLACK DRAGONS LAIR?";
//						}
//					}
//
//					if (npcs[i].npcType == 1199) {
//						if (misc.random2(30) == 1) {
//							npcs[i].updateRequired = true;
//							npcs[i].textUpdateRequired = true;
//							npcs[i].textUpdate = "GO THROUGH THIS DOOR TO TELEPORT TO THE BLACK DRAGON CAVE";
//						}
//					}
//
//					if (npcs[i].npcType == 2301) {
//						if (misc.random2(30) == 1) {
//							npcs[i].updateRequired = true;
//							npcs[i].textUpdateRequired = true;
//							npcs[i].textUpdate = "Tele to the monkey training area";
//						}
//					}
//					if (npcs[i].npcType == 1659) {
//						if (misc.random2(30) == 1) {
//							npcs[i].updateRequired = true;
//							npcs[i].textUpdateRequired = true;
//							npcs[i].textUpdate = "Join Figment.exofire.net";
//						}
//					}
//						else if (npcs[i].npcType == 1552)
//					{
//						if (misc.random2(50) <= 3) //this is the time delay
//						{
//							npcs[i].updateRequired = true;
//							npcs[i].textUpdateRequired = true;
//							npcs[i].textUpdate = "I shoulda never sold that crack! Ho HO HO!!";
//							}
//						}
//						else if (npcs[i].npcType == 1552)
//					{
//						if (misc.random2(10) <= 3) //this is the time delay
//						{
//							npcs[i].updateRequired = true;
//							npcs[i].textUpdateRequired = true;
//							if (PlayerHandler.isPlayerOn("admin"))
//							{
//								npcs[i].textUpdate = "Admin is ONLINE";
//							}
//							else
//							{
//								npcs[i].textUpdate = "Admin is OFFLINE";
//							}
//												}
//			}
//			} else if (npcs[i].IsDead == true) {
//					if (npcs[i].actionTimer == 0 && npcs[i].DeadApply == false && npcs[i].NeedRespawn == false) {
//						//npcs[i].killedBy = getNpcKillerId(i);
//						if (npcs[i].npcType == 81 || npcs[i].npcType == 397 || npcs[i].npcType == 1766 || npcs[i].npcType == 1767 || npcs[i].npcType == 1768) {
//							npcs[i].animNumber = 0x03E; //cow dead
//						} else if (npcs[i].npcType == 41) {
//							npcs[i].animNumber = 0x039; //chicken dead
//						} else if (npcs[i].npcType == 87) {
//							npcs[i].animNumber = 0x08D; //rat dead
//                                                } else if (npcs[i].npcType == 75) {
//							npcs[i].animNumber = 466; //chicken dead
//						} else if (npcs[i].npcType == 2026){ //Barrows Dharok
//							npcs[i].animNumber = 0x900;
//                                                } else if (npcs[i].npcType == 1158) {
//							npcs[i].animNumber = 1187; //chicken dead
//						} else if (npcs[i].npcType == 2025){ //Barrows Ahrim
//							npcs[i].animNumber = 2304;
//						} else if (npcs[i].npcType == 2027){ //Barrows Guthan
//							npcs[i].animNumber = 2304;
//						} else if (npcs[i].npcType == 2028){ //Barrows Karil
//							npcs[i].animNumber = 2304;
//						} else if (npcs[i].npcType == 2029){ //Barrows Torag
//							npcs[i].animNumber = 2304;
//						} else if (npcs[i].npcType == 2030){ //Barrows Verac
//							npcs[i].animNumber = 2304;
//						}  else if (npcs[i].npcType == 2036){ //Barrows Skeletons
//							npcs[i].animNumber = 2304;
//                                                }  else if (npcs[i].npcType == 83){ //Greater Demon
//							npcs[i].animNumber = 804;
//                                                } else if (npcs[i].npcType == 3200) {
//							npcs[i].animNumber = 3147; // drags: chaos ele emote ( YESSS )
//						} else if (npcs[i].npcType == 1605) {
//							npcs[i].animNumber = 1508; // drags: abberant spector ( YAY )
//                                                } else if (npcs[i].npcType == 49) {
//							npcs[i].animNumber = 92; //hellhound dead
//                                                } else if (npcs[i].npcType == 55) {
//							npcs[i].animNumber = 92; //blue dragon
//						} else if (npcs[i].npcType == 941) {
//							npcs[i].animNumber = 92; //green dragon
//						} else if (npcs[i].npcType == 1590) {
//							npcs[i].animNumber = 92; //bronze dragon
//						} else if (npcs[i].npcType == 1591) {
//							npcs[i].animNumber = 92; //iron dragon
//						} else if (npcs[i].npcType == 1592) {
//							npcs[i].animNumber = 92; //steel dragon
//                                                } else if (npcs[i].npcType == 53) {
//							npcs[i].animNumber = 92; //red dragon
//						} else if (npcs[i].npcType == 54) {
//							npcs[i].animNumber = 92; //black dragon
//                                                } else if (npcs[i].npcType == 2745) {
//							npcs[i].animNumber = 2654; //jad dead
//                                                } else if (npcs[i].npcType == 2627) {
//							npcs[i].animNumber = 2620; //birdy dead
//                                               } else if (npcs[i].npcType == 1160) {
//							npcs[i].animNumber = 1180; //birdy dead
//                                                } else if (npcs[i].npcType == 2630) {
//							npcs[i].animNumber = 2627; //fatty dead
//                                                } else if (npcs[i].npcType == 50) {
//							npcs[i].animNumber = 92; //fatty dead
//                                                } else if (npcs[i].npcType == 2740) {
//							npcs[i].animNumber = 2630; //fatty dead
//                                                } else if (npcs[i].npcType == 2743) {
//							npcs[i].animNumber = 2646; //fatty dead
//                                                } else if (npcs[i].npcType == 2741) {
//							npcs[i].animNumber = 2638; //fatty dead
//						} else {
//							npcs[i].animNumber = 2304; //human dead
//						}
//						npcs[i].updateRequired = true;
//						npcs[i].animUpdateRequired = true;
//						npcs[i].DeadApply = true;
//						npcs[i].actionTimer = 10;
//                                                if(npcs[i].followingPlayer && PlayerHandler.players[npcs[i].followPlayer] != null)
//                                                PlayerHandler.players[npcs[i].followPlayer].summonedNPCS--;
//					} else if (npcs[i].actionTimer == 0 && npcs[i].DeadApply == true && npcs[i].NeedRespawn == false && npcs[i] != null) {
//  						MonsterDropItem(i);
//												dropItems(i); // npc drops items!
//						npcs[i].NeedRespawn = true;
//						npcs[i].actionTimer = 60;
//						npcs[i].absX = npcs[i].makeX;
//						npcs[i].absY = npcs[i].makeY;
//						npcs[i].animNumber = 0x328;
//						npcs[i].HP = npcs[i].MaxHP;
//						npcs[i].updateRequired = true;
//						npcs[i].animUpdateRequired = true;
//
//					} else if (npcs[i].actionTimer == 0 && npcs[i].NeedRespawn == true) {
//						for (int j = 1; j < PlayerHandler.maxPlayers; j++) {
//							if (PlayerHandler.players[j] != null) {
//								PlayerHandler.players[j].RebuildNPCList = true;
//							}
//						}
//                                                if(npcs[i].Respawns) {
//						int old1 = npcs[i].npcType;
//						if (old1 == 1267 ||old1 == 1265) {
//							old1 += 1;
//						}
//						int old2 = npcs[i].makeX;
//						int old3 = npcs[i].makeY;
//						int old4 = npcs[i].heightLevel;
//						int old5 = npcs[i].moverangeX1;
//						int old6 = npcs[i].moverangeY1;
//						int old7 = npcs[i].moverangeX2;
//						int old8 = npcs[i].moverangeY2;
//						int old9 = npcs[i].walkingType;
//						int old10 = npcs[i].MaxHP;
//						npcs[i] = null;
//						newNPC(old1, old2, old3, old4, old5, old6, old7, old8, old9, old10, true);
//						}
//				}
//			}
//		}
//	}
//  }
/*	public void MonsterDropItems(int NPCID) {
		int Drop = misc.random2(5);
		boolean Go = true;
		int ArrayID = GetNPCDropArrayID(npcs[NPCID].npcType, 0);
		int rnd = 0;
		int FirstDrop = 526; //Normal Bones
		int FirstDropN = 1;
		int SecondDrop = -1;
		int SecondDropN = -1;
{
		if (ArrayID != -1) {
			for (int i = (NpcDrops[ArrayID].Items.length - 1); i >= 0; i--) {
				if (NpcDrops[ArrayID].Items[i] > -1) {
					FirstDrop = NpcDrops[ArrayID].Items[i];
					FirstDropN = NpcDrops[ArrayID].ItemsN[i];
					if (FirstDrop != -1 && FirstDropN != -1) {
						if (Item.itemStackable[FirstDrop] == true || Item.itemIsNote[FirstDrop] == true) {
							Go = true;
							while (Go == true) {
								if (IsDropping == false) {
MonsterDropItem(FirstDrop, FirstDropN, NPCID);
Go = false;
								}
							}
						} else {
							for (int j = FirstDropN; j > 0; j--) {
								Go = true;
								while (Go == true) {
									if (IsDropping == false) {
										MonsterDropItem(FirstDrop, 1, NPCID);
										Go = false;
									}
								}
							}
						}
					}
				}
			}
		} else {
			MonsterDropItem(FirstDrop, FirstDropN, NPCID);
		}
		ArrayID = GetNPCDropArrayID(npcs[NPCID].npcType, Drop);
		if (ArrayID != -1) {
			rnd = misc.random2(NpcDrops[ArrayID].Items.length);
			SecondDrop = NpcDrops[ArrayID].Items[rnd];
			SecondDropN = NpcDrops[ArrayID].ItemsN[rnd];
		}
		if (SecondDrop > -1 && SecondDropN > -1) {
			if (Item.itemStackable[SecondDrop] == true || Item.itemIsNote[SecondDrop] == true) {
				Go = true;
				while (Go == true) {
					if (IsDropping == false) {
						MonsterDropItem(SecondDrop, SecondDropN, NPCID);
						Go = false;
					}
				}
			} else {
				for (int i = SecondDropN; i > 0; i--) {
					Go = true;
					while (Go == true) {
						if (IsDropping == false) {
							MonsterDropItem(SecondDrop, 1, NPCID);
							Go = false;
						}
					}
				}
			}
		}
}
	}*/

	public static boolean IsDropping = false;
	public void MonsterDropItem(int NPCID)
{
  {
		if (!IsDropping) {
			IsDropping = true;
                        int Play = GetNpcKiller(NPCID);
int NPCID2 = NPCID+34;
System.out.println("Npc id =" +NPCID);
if(npcs[NPCID] != null && PlayerHandler.players[Play] != null && PlayerHandler.players[GetNpcKiller(NPCID)] != null) {
	if(npcs[NPCID].npcType == 275) {
ItemHandler.addItem(4273, npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
	if(npcs[NPCID].npcType == 2015) //DH
	{
		int Player = npcs[NPCID].StartKilling;
		client ppl = (client) PlayerHandler.players[Player];
		ppl.sendMessage("Good job, Now kill THE GEMERAL! Thanks Tonypker13!");
		ppl.teleportToX = 2858;
		ppl.teleportToY = 3828;
	}
if(npcs[NPCID].npcType == 3852) //Graardor
{
int Player = npcs[NPCID].StartKilling;
client ppl = (client) PlayerHandler.players[Player];
ppl.sendMessage("Good job, have fun with your items....");
ppl.addItem(Item2.randomGraardor(), 1);
ppl.teleportToX = 2862;
ppl.teleportToY = 3757;
}
	if(npcs[NPCID].npcType == 2026) //DH
	{
		int Player = npcs[NPCID].StartKilling;
		client ppl = (client) PlayerHandler.players[Player];
		ppl.sendMessage("Good job now kill Verac to go to Torag!");
		ppl.teleportToX = 3551;
		ppl.teleportToY = 9677;
	}
if(npcs[NPCID].npcType == 2030) //Verac
{
int Player = npcs[NPCID].StartKilling;
client ppl = (client) PlayerHandler.players[Player];
ppl.sendMessage("Good job now kill Torag to go to Ahrims!");
ppl.teleportToX = 3551;
ppl.teleportToY = 9711;
}
if(npcs[NPCID].npcType == 2029) //Torg
{
int Player = npcs[NPCID].StartKilling;
client ppl = (client) PlayerHandler.players[Player];
ppl.sendMessage("Good job now kill Ahrim to go to Guthan!");
ppl.teleportToX = 3537;
ppl.teleportToY = 9712;
}
if(npcs[NPCID].npcType == 2025) //Ahrim
{
int Player = npcs[NPCID].StartKilling;
client ppl = (client) PlayerHandler.players[Player];
ppl.sendMessage("Good job now kill Guthan to go to Karil!");
ppl.teleportToX = 3535;
ppl.teleportToY = 9694;
}
if(npcs[NPCID].npcType == 2027) //Ghutan
{
int Player = npcs[NPCID].StartKilling;
client ppl = (client) PlayerHandler.players[Player];
ppl.sendMessage("Good job now kill Karil to go to the Chaos Elemental!!");
ppl.teleportToX = 3534;
ppl.teleportToY = 9677;
}
if(npcs[NPCID].npcType == 2028) //Karil
{
int Player = npcs[NPCID].StartKilling;
client ppl = (client) PlayerHandler.players[Player];
ppl.sendMessage("Good job now kill the Chaos Elemental to go to the chest!!");
ppl.teleportToX = 3045;
ppl.teleportToY = 3743;
}
if(npcs[NPCID].npcType == 3200) //Chaos elemntal
{
int Player = npcs[NPCID].StartKilling;
client ppl = (client) PlayerHandler.players[Player];
ppl.sendMessage("SWEET YOU DID IT! CLICK THE CHEST!");
ppl.teleportToX = 3045;
ppl.teleportToY = 3751;
}
if(npcs[NPCID].npcType == 1974)
{
int Player = npcs[NPCID].StartKilling;
client ppl = (client) PlayerHandler.players[Player];
ppl.sendMessage("RAAAAAAAAAAAR FEEL MY WRATH!!");
ppl.teleportToX = 2742;
ppl.teleportToY = 5084;
ppl.heightLevel = 4;
}
if(npcs[NPCID].npcType == 193) //Druid
{
int playerId = npcs[NPCID].StartKilling;
client c = (client) PlayerHandler.players[playerId];
c.Druidkills += 1; 
}
if(npcs[NPCID].npcType == 104) //Ghost
{
int playerId = npcs[NPCID].StartKilling;
client c = (client) PlayerHandler.players[playerId];
c.Ghostkills += 1; 
}
if(npcs[NPCID].npcType == 111) 
{
int playerId = npcs[NPCID].StartKilling;
client c = (client) PlayerHandler.players[playerId];
c.Giantkills += 1; 
}
if(npcs[NPCID].npcType == 752) //Lesser Demon
{
int playerId = npcs[NPCID].StartKilling;
client c = (client) PlayerHandler.players[playerId];
c.Demonkills += 1;
}
if(npcs[NPCID].npcType == 258) //General Khazard
{
int playerId = npcs[NPCID].StartKilling;
client c = (client) PlayerHandler.players[playerId];
c.Generalkills += 1;
}
if(npcs[NPCID].npcType == 1472) //Jungle demon
{
int playerId = npcs[NPCID].StartKilling;
client c = (client) PlayerHandler.players[playerId];
c.JDemonkills += 1;
}
if(npcs[NPCID].npcType == 752) //Lesser Demon
{
int Player = npcs[NPCID].StartKilling;
client ppl = (client) PlayerHandler.players[Player];
ppl.sendMessage("Good! Now kill the General!");
ppl.teleportToX = 3246;
ppl.teleportToY = 3244;
}
if(npcs[NPCID].npcType == 258) //General Khazard
{
int Player = npcs[NPCID].StartKilling;
client ppl = (client) PlayerHandler.players[Player];
ppl.sendMessage("Wow, you have made it this far! Kill Him to beat the Mini game!");
ppl.teleportToX = 3202;
ppl.teleportToY = 3266;
}
if(npcs[NPCID].npcType == 1472) //Jungle demon
{
int Player = npcs[NPCID].StartKilling;
client ppl = (client) PlayerHandler.players[Player];
ppl.sendMessage("You finished the Mini game! Click on the Chest to claim your reward!");
ppl.teleportToX = 3207;
ppl.teleportToY = 3222;
}
if(npcs[NPCID].npcType == 1975)
{
int Player = npcs[NPCID].StartKilling;
client ppl = (client) PlayerHandler.players[Player];
ppl.sendMessage("RAAAAAAAAAAAR FEEL MY WRATH!!");
ppl.teleportToX = 2742;
ppl.teleportToY = 5084;
ppl.heightLevel = 0;
}
if(npcs[NPCID].npcType == 1975)
{
int Player = npcs[NPCID].StartKilling;
client ppl = (client) PlayerHandler.players[Player];
ppl.sendMessage("You Defeated Damis!");
ppl.teleportToX = 2742;
ppl.teleportToY = 5084;
ppl.heightLevel = 8;
}
	if (misc.roll(1, 32)) {
		if (misc.roll(1.0, 64))
			ItemHandler.addItem(985, npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
		if (misc.roll(1.0, 32))
			ItemHandler.addItem(987, npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
		if (misc.roll(1.0, 32))
			ItemHandler.addItem(989, npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
	}

if(npcs[NPCID].npcType == 18) {
ItemHandler.addItem(Item3.randomguard(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 21) {
ItemHandler.addItem(Item3.randomhero(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel,1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 2256) {
ItemHandler.addItem(Item3.randomguardz(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel,1, GetNpcKiller(NPCID));
}
                            if (npcs[NPCID].npcType == 41) {
                                int Player = npcs[NPCID].StartKilling;
                                client ppl = (client) PlayerHandler.players[Player];
				ppl.addSkillXP((900), 18);
                            }

                            if (npcs[NPCID].npcType == 90) {
                                int Player = npcs[NPCID].StartKilling;
                                client ppl = (client) PlayerHandler.players[Player];
				ppl.addSkillXP((4000), 18);
                            }
                            if (npcs[NPCID].npcType == 1648) {
                                int Player = npcs[NPCID].StartKilling;
                                client ppl = (client) PlayerHandler.players[Player];
				ppl.addSkillXP((5500), 18);
                            }
                            if (npcs[NPCID].npcType == 1621) {
                                int Player = npcs[NPCID].StartKilling;
                                client ppl = (client) PlayerHandler.players[Player];
				ppl.addSkillXP((7500), 18);
                            }
                            if (npcs[NPCID].npcType == 1832) {
                                int Player = npcs[NPCID].StartKilling;
                                client ppl = (client) PlayerHandler.players[Player];
				ppl.addSkillXP((8000), 18);
                            }
                            if (npcs[NPCID].npcType == 1637) {
                                int Player = npcs[NPCID].StartKilling;
                                client ppl = (client) PlayerHandler.players[Player];
				ppl.addSkillXP((20000), 18);
                            }
                            if (npcs[NPCID].npcType == 1632) {
                                int Player = npcs[NPCID].StartKilling;
                                client ppl = (client) PlayerHandler.players[Player];
				ppl.addSkillXP((27000), 18);
                            }
                            if (npcs[NPCID].npcType == 1607) {
                                int Player = npcs[NPCID].StartKilling;
                                client ppl = (client) PlayerHandler.players[Player];
				ppl.addSkillXP((30000), 18);
                            }
                            if (npcs[NPCID].npcType == 1615) {
                                int Player = npcs[NPCID].StartKilling;
                                client ppl = (client) PlayerHandler.players[Player];
				ppl.addSkillXP((35000), 18);
                            }
                            if (npcs[NPCID].npcType == 2783) {
                                int Player = npcs[NPCID].StartKilling;
                                client ppl = (client) PlayerHandler.players[Player];
				ppl.addSkillXP((200000), 18);
                            }
if(npcs[NPCID].npcType == 1007) {
ItemHandler.addItem(6754, npcs[NPCID].absX, npcs[NPCID].absY,npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 49) {
ItemHandler.addItem(4272, npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel,1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 795) {
ItemHandler.addItem(4078, npcs[NPCID].absX, npcs[NPCID].absY,npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
 if(npcs[NPCID].npcType == 1293) { //koeschi the deathless {
			       ItemHandler.addItem(Item2.randomkoeschi(),
					npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
                            }
			    if(npcs[NPCID].npcType == 82) { //lesser demon {
			       ItemHandler.addItem(Item2.randomlesser(),
					npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
                            }
			    if(npcs[NPCID].npcType == 83) { //greater demon {
			       ItemHandler.addItem(Item2.randomgreater(),
					npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
                            }
			    if(npcs[NPCID].npcType == 1855) { //arzinian avatar of ranging {
			       ItemHandler.addItem(Item2.randomaar(),
					npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
                            }
			    if(npcs[NPCID].npcType == 1852) { //arzinian avatar of strenght {
			       ItemHandler.addItem(Item2.randomaas(),
					npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
			    }
			    if(npcs[NPCID].npcType == 1858) { //arzinian avatar of mage {
			       ItemHandler.addItem(Item2.randomaam(),
					npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
			    }

if(npcs[NPCID].npcType == 509) {
ItemHandler.addItem(6104, npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 2880) {
ItemHandler.addItem(5585, npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}

if(npcs[NPCID].npcType == 1859)
{
ItemHandler.addItem(6529, npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel,10000000, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 1160) {
ItemHandler.addItem(Item2.randomKQ(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 1625) {
ItemHandler.addItem(Item2.randomdustdevil(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 391) {
ItemHandler.addItem(Item2.randomtroll(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 41) {
ItemHandler.addItem(Item2.randomchicken(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 90) {
ItemHandler.addItem(Item2.randomskeleton(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 1648) {
ItemHandler.addItem(Item2.randomcrawlinghand(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 1832) {
ItemHandler.addItem(Item2.randomcavebug(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 941) {
ItemHandler.addItem(Item2.randomgreen(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 53) {
ItemHandler.addItem(Item2.randomred(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 1913) {
ItemHandler.addItem(Item2.randomkamil(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 1914) {
ItemHandler.addItem(Item2.randomdes(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 1975) {
ItemHandler.addItem(Item2.randomdamis(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 1977) {
ItemHandler.addItem(Item2.randomfareed(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 54) {
ItemHandler.addItem(Item2.randomblue(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 55) {
ItemHandler.addItem(Item2.randomblack(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 1637) {
ItemHandler.addItem(Item2.randomjelly(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 178) {
ItemHandler.addItem(Item2.randomknite(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 1604) {
ItemHandler.addItem(Item2.randomaberrantspecter(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 1615) {
ItemHandler.addItem(Item2.randomabyssaldemon(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 2783) {
ItemHandler.addItem(Item2.randomdarkbeast(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 912) {
ItemHandler.addItem(Item2.randombattlemagesara(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 913) {
ItemHandler.addItem(Item2.randombattlemagezammy(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 914) {
ItemHandler.addItem(Item2.randombattlemageguthix(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 86) {
ItemHandler.addItem(Item2.randomrat(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 103) {
ItemHandler.addItem(Item2.randomghost(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 190) {
ItemHandler.addItem(Item2.randomzammy(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 1592) {
ItemHandler.addItem(Item2.randomsteel(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 2881) {
ItemHandler.addItem(Item2.randomdaggy(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 2882) {
ItemHandler.addItem(Item2.randomdaggy2(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 2883) {
ItemHandler.addItem(Item2.randomdaggy3(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 114) {
ItemHandler.addItem(Item2.randomogre(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 50) {
ItemHandler.addItem(Item2.randomKBD(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 3200) {
ItemHandler.addItem(Item2.randomce(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if (npcs[NPCID].npcType == 188) {
ItemHandler.addItem(16, npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 1655 || npcs[NPCID].npcType == 1604 || npcs[NPCID].npcType == 2035) {
ItemHandler.addItem(Item.randomSlayeritem65(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 1655 || npcs[NPCID].npcType == 1604) {
ItemHandler.addItem(Item.randomSlayeritem75(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 1605) {
ItemHandler.addItem(Item.randomSlayer99item(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 52) {
ItemHandler.addItem(Item2.randombaby(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 2026) {
ItemHandler.addItem(Item2.randomDharok(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 110) {
ItemHandler.addItem(Item2.randomfiregiant(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 2030) {
ItemHandler.addItem(Item2.randomVerac(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 2029) {
ItemHandler.addItem(Item2.randomTorag(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 2028) {
ItemHandler.addItem(Item2.randomKaril(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 2027) {
ItemHandler.addItem(Item2.randomGuthan(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 2745) {
ItemHandler.addItem(Item2.randomjad(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 2025) {
ItemHandler.addItem(Item2.randomAhrim(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 1320) {
ItemHandler.addItem(Item2.randomBunny(), npcs[NPCID].absX, npcs[NPCID].absY, npcs[NPCID].heightLevel, 1, GetNpcKiller(NPCID));
}
if(npcs[NPCID].npcType == 2627) {
int Player = npcs[NPCID].StartKilling;
client ppl = (client) PlayerHandler.players[Player];
client.cavewave += 1;
	return;
}
if(npcs[NPCID].npcType == 2630) {
int Player = npcs[NPCID].StartKilling;
client ppl = (client) PlayerHandler.players[Player];
client.cavewave += 1;
return;
}
if(npcs[NPCID].npcType == 2740) {
int Player = npcs[NPCID].StartKilling;
client ppl = (client) PlayerHandler.players[Player];
client.cavewave += 1;
	return;
}
if(npcs[NPCID].npcType == 2746) {
int Player = npcs[NPCID].StartKilling;
client ppl = (client) PlayerHandler.players[Player];
client.cavewave += 1;
	return;
}
if(npcs[NPCID].npcType == 2741) {
int Player = npcs[NPCID].StartKilling;
client ppl = (client) PlayerHandler.players[Player];
client.cavewave += 1;
	return;
}
if(npcs[NPCID].npcType == 2743) {
int Player = npcs[NPCID].StartKilling;
client ppl = (client) PlayerHandler.players[Player];
client.cavewave += 1;
	return;
}
if(npcs[NPCID].npcType == 2745) {
int Player = npcs[NPCID].StartKilling;
client ppl = (client) PlayerHandler.players[Player];
client.cavewave += 1;
	return;
}
}

			IsDropping = false;
		}
	}
}

	public int GetNpcKiller(int NPCID) {
		int Killer = 0;
		int Count = 0;
		for (int i = 1; i < PlayerHandler.maxPlayers; i++) {
			if (Killer == 0) {
				Killer = i;
				Count = 1;
			} else if (npcs[NPCID].Killing[i] > npcs[NPCID].Killing[Killer]) {
                Killer = i;
                Count = 1;
            } else if (npcs[NPCID].Killing[i] == npcs[NPCID].Killing[Killer]) {
                Count++;
            }
		}
		if (Count > 1 && npcs[NPCID].Killing[npcs[NPCID].StartKilling] == npcs[NPCID].Killing[Killer]) {
			Killer = npcs[NPCID].StartKilling;
		}
		return Killer;
	}

/*
WORLDMAP: (walk able places)
01 - Aubury
02 - Varrock Mugger
03 - Lowe
04 - Horvik
05 - Varrock General Store
06 - Thessalia
07 - Varrock Sword Shop
08 - Varrock East Exit Guards
09 - Falador General Store
10 - Falador Shield Shop
11 - Falador Mace Shop
12 - Falador Center Guards
13 - Falador North Exit Guards
14 - Barbarian Village Helmet Shop
15 - Varrock Staff Shop
16 - Al-Kharid Skirt Shop
17 - Al-Kharid Crafting Shop
18 - Al-Kharid General Store
19 - Al-Kharid Leg Shop
20 - Al-Kharid Scimitar Shop
21 - Lumbridge Axe Shop
22 - Lumbridge General Store
23 - Port Sarim Battleaxe Shop
24 - Port Sarim Magic Shop
25 - Port Sarim Jewelery Shop
26 - Port Sarim Fishing Shop
27 - Port Sarim Food Shop
28 - Rimmington Crafting Shop
29 - Rommington Archery Shop
30 - Npc's around and in varrock
31 - Npc's at Rellekka
32 - Npc's around and in lumbridge
33 -
34 -
35 -
36 -
37 -
38 -
39 -
40 -
*/
	public static int[][] worldmap = {
		{
/* 01 */		3252,3453,3252,3453,3252,3253,3254,3252,3253,3254,3255,3252,3253,3252,3253,
/* 02 */			3248,3249,3250,3251,3252,3253,3254,3248,3249,3250,3251,3252,3253,3254,3248,3249,3250,3251,3252,3254,3248,3249,3250,3251,3252,3253,3254,3248,3249,3250,3251,3252,3253,3254,3248,3249,3250,3251,3252,3253,3254,3248,3249,3250,3251,3252,3254,3248,3249,3250,3251,3252,3253,3254,3248,3249,3250,3251,3252,3253,3254,3248,3249,3250,3251,3252,3253,3254,3248,3249,3250,3251,3252,3253,3254,3248,3249,3250,3251,3252,3253,3254,3248,3249,3250,3251,3252,3253,3254,
/* 03 */		3235,3234,3233,3232,3231,3230,3235,3230,3235,3234,3233,3232,3231,3230,3234,3232,3231,3234,3233,3232,3231,3234,3233,3232,3233,3231,
/* 04 */			3231,3230,3229,3232,3231,3230,3229,3229,3228,3227,3229,3227,3232,3231,3230,3229,3228,3227,3232,3231,3230,3229,3228,3227,3226,3225,3232,3231,3230,3229,3228,3227,3225,3232,3231,3230,3229,3228,3227,3225,3232,3229,3228,3227,3226,3232,3231,3230,3229,
/* 05 */		3217,3216,3215,3214,3219,3218,3217,3216,3219,3218,3217,3219,3217,3216,3215,3219,3218,3217,3216,3215,3214,3220,3219,3217,3216,3215,3214,3219,3217,3216,3215,3214,3219,3217,3216,3215,3214,3218,3217,
/* 06 */			3207,3206,3205,3208,3207,3206,3203,3207,3206,3205,3204,3203,3207,3206,3205,3204,3203,3202,3208,3207,3206,3205,3208,3207,3206,3207,
/* 07 */		3206,3204,3203,3202,3209,3208,3207,3205,3203,3208,3207,3206,3205,3203,3208,3207,3206,3205,3204,3203,3202,3208,3207,3206,3205,3203,3207,3206,3203,3206,3203,3206,3205,3205,3205,
/* 08 */			3268,3268,3268,3268,3268,3269,3269,3269,3269,3269,3270,3270,3270,3270,3270,3271,3271,3271,3271,3271,3272,3272,3272,3272,3272,3273,3273,3273,3273,3273,3274,3274,3274,3274,3274,3275,3275,3275,3276,3276,3276,3276,3273,3274,3275,3276,3273,3274,3275,3273,
/* 09 */		2958,2957,2959,2958,2957,2959,2958,2957,2959,2958,2957,2956,2955,2954,2953,2960,2959,2956,2955,2953,2960,2959,2957,2956,2953,
/* 10 */			2979,2977,2976,2975,2974,2973,2972,2979,2978,2977,2972,2972,2974,2973,2972,
/* 11 */		2952,2950,2949,2948,2952,2951,2950,2949,2948,2952,2951,2950,2949,2948,2952,2951,2950,2949,2948,2952,2952,2951,
/* 12 */			2969,2967,2966,2965,2964,2963,2962,2961,2960,2959,2958,2969,2968,2967,2966,2965,2964,2963,2962,2961,2960,2959,2958,2969,2968,2967,2966,2965,2964,2963,2962,2961,2960,2959,2958,2969,2968,2967,2966,2965,2964,2963,2962,2961,2960,2959,2958,2969,2968,2967,2966,2965,2964,2963,2962,2961,2960,2959,2958,2969,2968,2967,2966,2964,2963,2962,2961,2960,2959,2958,2969,2968,2967,2966,2965,2964,2963,2962,2961,2960,2959,2958,2969,2968,2967,2966,2965,2964,2963,2962,2961,2960,2959,2958,2969,2968,2967,2966,2965,2964,2963,2962,2961,2960,2959,2958,
/* 13 */		2968,2967,2966,2965,2964,2963,2967,2966,2965,2964,2966,2965,2967,2966,2965,2964,2968,2967,2966,2965,2964,2963,2968,2967,2966,2965,2964,2963,2967,2966,2965,2964,2968,2967,2966,2965,2964,2963,
/* 14 */			3076,3074,3076,3075,3074,3077,3076,3075,3074,3073,3077,3074,3077,3076,3075,3074,
/* 15 */		3204,3204,3203,3202,3201,3204,3203,3202,3201,3203,3201,3203,3202,3201,3204,3203,3201,3204,
/* 16 */			3315,3316,3313,3314,3315,3317,3318,3314,3317,3314,3315,3316,3317,3313,3314,3315,3316,3317,3318,3314,3315,3316,3317,
/* 17 */		3319,3320,3323,3318,3319,3320,3322,3323,3318,3319,3320,3321,3322,3323,3319,3320,3321,3322,3319,3320,3322,3323,3318,3319,3320,3323,3319,3320,
/* 18 */			3315,3316,3312,3313,3314,3315,3316,3312,3313,3314,3315,3316,3317,3312,3313,3314,3315,3316,3317,3318,3312,3313,3314,3316,3317,3312,3313,3314,3316,3317,3312,3313,3314,3316,3317,3314,3317,3315,
/* 19 */		3314,3315,3316,3318,3315,3316,3317,3318,3314,3315,3316,3317,3318,3314,3315,3316,3314,3315,
/* 20 */			3287,3288,3289,3285,3286,3287,3288,3289,3290,3287,3288,3289,3290,3287,3288,3289,3290,3286,3287,3288,3287,
/* 21 */		3229,3232,3228,3229,3230,3231,3232,3233,3228,3230,3231,3232,3233,3228,3230,3231,3232,3232,
/* 22 */			3210,3211,3209,3210,3211,3212,3214,3209,3211,3212,3213,3214,3209,3211,3212,3213,3209,3210,3211,3212,3213,3214,3209,3211,3212,3213,3209,3210,3211,3212,3213,3209,3211,3213,
/* 23 */		3026,3028,3024,3025,3026,3027,3028,3029,3025,3026,3027,3028,3029,3030,3024,3025,3028,3029,3030,3024,3025,3028,3029,3024,3025,3026,3027,3028,3029,3028,3029,3030,3025,3026,3027,3028,3029,
/* 24 */			3012,3013,3014,3015,3016,3012,3015,3016,3012,3015,3016,3011,3012,3013,3014,3015,3012,
/* 25 */		3012,3014,3012,3013,3014,3015,3012,3013,3014,3015,3012,3013,3015,3012,3013,3014,
/* 26 */			3013,3014,3013,3014,3013,3014,3015,3016,3012,3013,3014,3015,3016,3017,3012,3013,3014,3015,3011,3012,3013,3014,3015,3016,3011,3012,3013,3014,3015,3016,3011,3016,3011,3013,3014,3015,3016,3013,3014,3016,
/* 27 */		3012,3014,3012,3013,3014,3015,3016,3012,3015,3012,3013,3014,3015,3016,3013,3014,3015,3013,3014,3013,3013,
/* 28 */			2946,2947,2952,2946,2947,2950,2951,2952,2946,2948,2949,2950,2951,2946,2948,2949,2950,2951,2946,2947,2948,2949,2950,2951,2948,2949,2948,2949,
/* 29 */		2955,2958,2959,2954,2955,2956,2957,2958,2959,2953,2954,2956,2957,2958,2957,2958,2959,
/* 30 */			3236,3236,3237,3238,3239,3237,3238,3239,3240,3236,3237,3238,3239,3240,3236,3237,3238,3239,3237,3238,/**/3245,3246,3243,3244,3245,3246,3243,3244,3245,3246,3247,3246,3247,/**/3261,3260,3261,3262,3260,3261,3263,3260,3263,3260,3263,3260,3263,3260,3261,3262,3263,3260,3261,3263,/**/3234,3235,3238,3233,3234,3235,3236,3237,3238,3235,3233,3234,3235,3236,3233,3234,3235,3236,3237,3238,/**/3290,3291,3292,3293,3294,3297,3298,3299,3290,3291,3292,3293,3294,3295,3296,3297,3298,3299,3290,3291,3292,3293,3294,3295,3296,3297,3298,3299,3290,3293,3294,3295,3296,3297,3298,3299,3290,3293,3294,3295,3296,3297,3298,3299,3290,3291,3292,3293,3294,3295,3296,3297,3298,3299,3290,3291,3292,3293,3294,3295,3296,3297,3298,3299,
/* 31 */		2662,2663,2661,2662,2663,2661,2662,2663,2661,2662,2663,2662,2663,2664,2665,2666,2665,2666,/**/2664,2665,2666,2664,2665,2666,2664,2665,2666,2664,2665,2666,2664,2665,2666,/**/2679,2680,2679,2680,2676,2677,2678,2679,2680,2676,2677,2678,2679,2680,2676,2677,2678,2679,2680,2674,2675,2676,2677,2678,2679,2680,2675,2676,2677,2678,2679,2680,/**/2667,2668,2669,2670,2671,2667,2668,2669,2670,2671,2667,2668,2669,2670,2671,2667,2668,2669,2670,2671,2667,2668,2669,2670,2671,2667,2668,2669,2670,2671,2667,2668,2669,2670,2671,2667,2668,2669,2670,2671,/**/2681,2682,2683,2684,2685,2681,2682,2683,2684,2685,2681,2682,2683,2684,2685,2681,2682,2683,2684,2685,2681,2682,2683,2684,2685,/**/2675,2676,2677,2678,2679,2675,2676,2677,2678,2679,2675,2676,2677,2678,2679,2676,2677,2678,2679,2677,2678,2679,/**/
			2672,2673,2674,2675,2672,2673,2674,2675,2672,2673,2674,2675,2672,2673,2674,2675,2672,2673,2674,2675,2672,2673,2674,2675,2672,2673,2674,2675,/**/2674,2675,2676,2677,2678,2674,2675,2676,2677,2678,2674,2675,2676,2677,2678,2674,2675,2676,2677,2678,2674,2675,2677,2678,/**/2685,2686,2687,2688,2689,2685,2686,2687,2688,2689,2685,2686,2687,2688,2689,2685,2686,2687,2688,2689,2685,2686,2687,2688,2689,/**/2668,2669,2670,2671,2672,2668,2669,2670,2671,2672,2668,2669,2670,2671,2672,2668,2669,2670,2671,2672,2668,2669,2670,2671,2672,/**/2679,2680,2681,2682,2683,2679,2680,2681,2682,2683,2679,2680,2681,2682,2683,2679,2680,2681,2682,2683,2679,2680,2681,2682,2683,/**/2673,2674,2675,2673,2674,2675,2676,2677,2673,2674,2675,2676,2677,2673,2674,2675,2676,2677,2673,2674,2675,2676,2677,/**/2669,2670,2671,2672,2669,2670,2671,2672,2673,2669,2670,2671,2672,2673,2669,2670,2671,2672,2673,2669,2670,2671,2672,2673,/**/
			2680,2681,2682,2679,2680,2681,2682,2678,2679,2680,2681,2682,2678,2679,2680,2681,2682,2678,2679,2680,2681,2682,
/* 32 */			3228,3229,3226,3227,3228,3225,3226,3228,3229,3226,3227,3228,3229,3230,3225,3226,3227,3228,3229,3230,3225,3229,3225,3226,3227,3228,3229,3226,/**/3232,3233,3234,3235,3236,3237,3232,3233,3234,3235,3236,3231,3232,3233,3234,3235,3236,3227,3228,3229,3231,3232,3233,3234,3235,3236,3225,3226,3227,3228,3229,3230,3231,3233,3234,3235,3236,3225,3226,3227,3228,3229,3230,3231,3232,3233,3234,3235,3236,3225,3228,3229,3230,3231,3232,3235,3236,3237,3225,3227,3228,3229,3230,3231,3232,3233,3235,3236,3237,3225,3227,3228,3229,3230,3231,3232,3233,3235,3236,3231,3235,
		},
		{
/* 01 */		3404,3404,3403,3403,4302,4302,4302,3401,3401,3401,3401,3400,3400,3399,3399,
/* 02 */			3398,3398,3398,3398,3398,3398,3398,3397,3397,3397,3397,3397,3397,3397,3396,3396,3396,3396,3396,3396,3395,3395,3395,3395,3395,3395,3395,3394,3394,3394,3394,3394,3394,3394,3393,3393,3393,3393,3393,3393,3393,3392,3392,3392,3392,3392,3392,3391,3391,3391,3391,3391,3391,3391,3390,3390,3390,3390,3390,3390,3390,3389,3389,3389,3389,3389,3389,3389,3388,3388,3388,3388,3388,3388,3388,3387,3387,3387,3387,3387,3387,3387,3386,3386,3386,3386,3386,3386,3386,
/* 03 */		3421,3421,3421,3421,3421,3421,3422,3422,3423,3423,3423,3423,3423,3423,3424,3424,3424,3425,3425,3425,3425,3426,3426,3426,3427,3427,
/* 04 */			3433,3433,3433,3434,3434,3434,3434,3435,3435,3435,3436,3436,3437,3437,3437,3437,3437,3437,3438,3438,3438,3438,3438,3438,3438,3438,3439,3439,3439,3439,3439,3439,3439,3440,3440,3440,3440,3440,3440,3440,3441,3441,3441,3441,3441,3442,3442,3442,3442,
/* 05 */		3411,3411,3411,3411,3412,3412,3412,3412,3413,3413,3413,3414,3414,3414,3414,3415,3415,3415,3415,3415,3415,3416,3416,3416,3416,3416,3416,3417,3417,3417,3417,3417,3418,3418,3418,3418,3418,3419,3419,
/* 06 */			3414,3414,3414,3415,3415,3415,3415,3416,3416,3416,3416,3416,3417,3417,3417,3417,3417,3417,3418,3418,3418,3418,3419,3419,3419,3420,
/* 07 */		3495,3495,3495,3495,3396,3396,3396,3396,3396,3397,3397,3397,3397,3397,3398,3398,3398,3398,3398,3398,3398,3399,3399,3399,3399,3399,3400,3400,3400,3401,3401,3402,3402,3403,3404,
/* 08 */			3426,3427,3428,3429,3430,3426,3427,3428,3429,3430,3426,3427,3428,3429,3430,3426,3427,3428,3429,3430,3426,3427,3428,3429,3430,3426,3427,3428,3429,3430,3426,3427,3428,3429,3430,3227,3228,3229,3426,3427,3430,3420,3421,3421,3421,3421,3422,3422,3422,3423,
/* 09 */		3385,3385,3386,3386,3386,3387,3387,3387,3388,3388,3388,3388,3388,3388,3388,3389,3389,3389,3389,3389,3390,3390,3390,3390,3390,
/* 10 */			3383,3383,3383,3383,3383,3383,3383,3384,3384,3384,3384,3385,3386,3386,3386,
/* 11 */		3385,3385,3385,3385,3386,3386,3386,3386,3386,3387,3387,3387,3387,3387,3388,3388,3388,3388,3388,3389,3390,3390,
/* 12 */			3376,3376,3376,3376,3376,3376,3376,3376,3376,3376,3376,3377,3377,3377,3377,3377,3377,3377,3377,3377,3377,3377,3377,3378,3378,3378,3378,3378,3378,3378,3378,3378,3378,3378,3378,3379,3379,3379,3379,3379,3379,3379,3379,3379,3379,3379,3379,3380,3380,3380,3380,3380,3380,3380,3380,3380,3380,3380,3380,3381,3381,3381,3381,3381,3381,3381,3381,3381,3381,3381,3382,3382,3382,3382,3382,3382,3382,3382,3382,3382,3382,3382,3383,3383,3383,3383,3383,3383,3383,3383,3383,3383,3383,3383,3384,3384,3384,3384,3384,3384,3384,3384,3384,3384,3384,3384,
/* 13 */		3391,3391,3391,3391,3391,3391,3392,3392,3392,3392,3393,3393,3394,3394,3394,3394,3395,3395,3395,3395,3395,3395,3396,3396,3396,3396,3396,3396,3397,3397,3397,3397,3398,3398,3398,3398,3398,3398,
/* 14 */			3427,3427,3428,3428,3428,3429,3429,3429,3429,3429,3430,3430,3431,3431,3431,3431,
/* 15 */		3431,3432,3432,3432,3432,3433,3433,3433,3433,3434,3434,3435,3435,3435,3436,3436,3436,3437,
/* 16 */			3160,3160,3161,3161,3161,3161,3161,3162,3162,3163,3163,3163,3163,3164,3164,3164,3164,3164,3164,3165,3165,3165,3165,
/* 17 */		3191,3191,3191,3192,3192,3192,3192,3192,3193,3193,3193,3193,3193,3193,3194,3194,3194,3194,3195,3195,3195,3195,3196,3196,3196,3196,3197,3197,
/* 18 */			3178,3178,3179,3179,3179,3179,3179,3180,3180,3180,3180,3180,3180,3181,3181,3181,3181,3181,3181,3181,3182,3182,3182,3182,3182,3183,3183,3183,3183,3183,3184,3184,3184,3184,3184,3185,3185,3186,
/* 19 */		3173,3173,3173,3173,3174,3174,3174,3174,3175,3175,3175,3175,3175,3176,3176,3176,3177,3177,
/* 20 */			3187,3187,3187,3188,3188,3188,3188,3188,3188,3189,3189,3189,3189,3190,3190,3190,3190,3191,3191,3191,3192,
/* 21 */		3201,3201,3202,3202,3202,3202,3202,3202,3203,3203,3203,3203,3203,3204,3204,3204,3204,3205,
/* 22 */			3243,3243,3244,3244,3244,3244,3244,3245,3245,3245,3245,3245,3246,3246,3246,3246,3247,3247,3247,3247,3247,3247,3248,3248,3248,3248,3249,3249,3249,3249,3249,3250,3250,3250,
/* 23 */		3245,3245,3246,3246,3246,3246,3246,3246,3247,3247,3247,3247,3247,3247,3248,3248,3248,3248,3248,3249,3249,3249,3249,3250,3250,3250,3250,3250,3250,3251,3251,3251,3252,3252,3252,3252,3252,
/* 24 */			3257,3257,3257,3257,3257,3258,3258,3258,3259,3259,3259,3260,3260,3260,3260,3260,3261,
/* 25 */		3244,3244,3245,3245,3245,3245,3246,3246,3246,3246,3247,3247,3247,3248,3248,3248,
/* 26 */			3220,3220,3221,3221,3222,3222,3222,3222,3223,3223,3223,3223,3223,3223,3224,3224,3224,3224,3225,3225,3225,3225,3225,3225,3226,3226,3226,3226,3226,3226,3227,3227,3228,3228,3228,3228,3228,3229,3229,3229,
/* 27 */		3203,3203,3204,3204,3204,3204,3204,3205,3205,3206,3206,3206,3206,3206,3207,3207,3207,3208,3208,3209,3210,
/* 28 */			3202,3202,3202,3203,3203,3203,3203,3203,3204,3204,3204,3204,3204,3205,3205,3205,3205,3205,3206,3206,3206,3206,3206,3206,3207,3207,3208,3208,
/* 29 */		3202,3202,3202,3203,3203,3203,3203,3203,3203,3204,3204,3204,3204,3204,3205,3205,3205,
/* 30 */			3403,3404,3404,3404,3404,3405,3405,3405,3405,3406,3406,3406,3406,3406,3407,3407,3407,3407,3408,3408,/**/3393,3393,3394,3394,3394,3394,3395,3395,3395,3395,3395,3396,3396,/**/3396,3397,3397,3397,3398,3398,3398,3399,3399,3400,3400,3401,3401,3402,3402,3402,3402,3403,3403,3403,/**/3382,3382,3382,3383,3383,3383,3383,3383,3383,3384,3385,3385,3385,3385,3386,3386,3386,3386,3386,3386,/**/3377,3377,3377,3377,3377,3377,3377,3377,3378,3378,3378,3378,3378,3378,3378,3378,3378,3378,3379,3379,3379,3379,3379,3379,3379,3379,3379,3379,3380,3380,3380,3380,3380,3380,3380,3380,3381,3381,3381,3381,3381,3381,3381,3381,3382,3382,3382,3382,3382,3382,3382,3382,3382,3382,3383,3383,3383,3383,3383,3383,3383,3383,3383,3383,
/* 31 */		3713,3713,3714,3714,3714,3715,3715,3715,3716,3716,3716,3717,3717,3718,3718,3718,3719,3719,/**/3713,3713,3713,3714,3714,3714,3715,3715,3715,3716,3716,3716,3717,3717,3717,/**/3714,3714,3715,3715,3716,3716,3716,3716,3716,3717,3717,3717,3717,3717,3718,3718,3718,3718,3718,3719,3719,3719,3719,3719,3719,3719,3720,3720,3720,3720,3720,3720,/**/3712,3712,3712,3712,3712,3713,3713,3713,3713,3713,3714,3714,3714,3714,3714,3715,3715,3715,3715,3715,3716,3716,3716,3716,3716,3717,3717,3717,3717,3717,3718,3718,3718,3718,3718,3719,3719,3719,3719,3719,/**/3714,3714,3714,3714,3714,3715,3715,3715,3715,3715,3716,3716,3716,3716,3716,3717,3717,3717,3717,3717,3718,3718,3718,3718,3718,/**/3718,3718,3718,3718,3718,3719,3719,3719,3719,3719,3720,3720,3720,3720,3720,3721,3721,3721,3721,3722,3722,3722,/**/
			3712,3712,3712,3712,3713,3713,3713,3713,3714,3714,3714,3714,3715,3715,3715,3715,3716,3716,3716,3716,3717,3717,3717,3717,3718,3718,3718,3718,/**/3711,3711,3711,3711,3711,3712,3712,3712,3712,3712,3713,3713,3713,3713,3713,3714,3714,3714,3714,3714,3715,3715,3715,3715,3715,/**/3722,3722,3722,3722,3722,3723,3723,3723,3723,3723,3724,3724,3724,3724,3724,3725,3725,3725,3725,3725,3726,3726,3726,3726,3726,/**/3725,3725,3725,3725,3725,3726,3726,3726,3726,3726,3727,3727,3727,3727,3727,3728,3728,3728,3728,3728,3729,3729,3729,3729,3729,/**/3730,3730,3730,3730,3730,3731,3731,3731,3731,3731,3732,3732,3732,3732,3732,3733,3733,3733,3733,3733,3734,3734,3734,3734,3734,/**/3727,3727,3727,3728,3728,3728,3728,3728,3729,3729,3729,3729,3729,3730,3730,3730,3730,3730,3731,3731,3731,3731,3731,/**/3723,3723,3723,3723,3724,3724,3724,3724,3724,3725,3725,3725,3725,3725,3726,3726,3726,3726,3726,3727,3727,3727,3727,3727,/**/
			3726,3726,3726,3727,3727,3727,3727,3728,3728,3728,3728,3728,3729,3729,3729,3729,3729,3730,3730,3730,3730,3730,
/* 32 */			3287,3287,3288,3288,3288,3289,3289,3289,3289,3290,3290,3290,3290,3290,3291,3291,3291,3291,3291,3291,3292,3292,3293,3293,3293,3293,3293,3294,/**/3292,3292,3292,3292,3292,3292,3293,3293,3293,3293,3293,3294,3294,3294,3294,3294,3294,3295,3295,3295,3295,3295,3295,3295,3295,3295,3296,3296,3296,3296,3296,3296,3296,3296,3296,3296,3296,3297,3297,3297,3297,3297,3297,3297,3297,3297,3297,3297,3297,3298,3298,3298,3298,3298,3298,3298,3298,3298,3299,3299,3299,3299,3299,3299,3299,3299,3299,3299,3299,3300,3300,3300,3300,3300,3300,3300,3300,3300,3300,3301,3301,
		},
	};


/*
WORLDMAP 2: (not-walk able places)
01 - Lumbridge cows
*/
	public static int[][] worldmap2 = {
		{
/* 01 */		3257,3258,3260,3261,3261,3262,3261,3262,3257,3258,3257,3258,3254,3255,3254,3255,3252,3252,3250,3251,3250,3251,3249,3250,3249,3250,3242,3242,3243,3243,3257,3244,3245,3244,3245,3247,3248,3250,3251,3255,3256,3255,3256,3259,3260,
		},
		{
/* 01 */		3256,3256,3256,3256,3266,3266,3267,3267,3270,3270,3271,3271,3272,3272,3273,3273,3275,3276,3277,3277,3278,3278,3279,3279,3280,3280,3285,3286,3289,3290,3289,3297,3297,3298,3298,3298,3298,3297,3297,3297,3297,3298,3298,3297,3297,
		},
	};

public int remove = 2; // 1 = removes equipment, 2 = doesn't remove - xerozcheez
public static int[] removeschaos = {1,2,2,2};

    public static int randomremoveschaos()
    {
    	return removeschaos[(int)(Math.random()*removeschaos.length)];
    }

public void gfxAll(int id, int Y, int X)
{
for (Player p : PlayerHandler.players)
{
if(p != null)
{
client person = (client)p;
if((person.playerName != null || !Objects.equals(person.playerName, "null")))
{
if(person.distanceToPoint(X, Y) <= 60)
{
person.stillgfx2(id, Y, X);
}
}
}
}
}



        public boolean AttackPlayerRanged(int NPCID) {
		int Player = npcs[NPCID].StartKilling;
		if (PlayerHandler.players[Player] == null) {
			ResetAttackPlayer(NPCID);
			return false;
        } else if (PlayerHandler.players[Player].DirectionCount < 2) {
        	handleClipping(NPCID);
            return false;
        }
                client plr = (client) PlayerHandler.players[Player];
		int EnemyX = PlayerHandler.players[Player].absX;
		int EnemyY = PlayerHandler.players[Player].absY;
                npcs[NPCID].enemyX = EnemyX;
                npcs[NPCID].enemyY = EnemyY;
                if (!hasClearAttackPath(npcs[NPCID], PlayerHandler.players[Player])) {
                    if (npcs[NPCID].npcType != 3200 && npcs[NPCID].npcType != 1645) {
                        FollowPlayerCB(NPCID, Player);
                        handleClipping(NPCID);
                    }
                    return false;
                }
                //if(EnemyX != npcs[NPCID].absX && EnemyY != npcs[NPCID].absY) {
                //npcs[NPCID].viewX = EnemyX;
                //npcs[NPCID].viewY = EnemyY;
                //npcs[NPCID].faceToUpdateRequired = true;
                //}
		int EnemyHP = PlayerHandler.players[Player].playerLevel[PlayerHandler.players[Player].playerHitpoints];
		int EnemyMaxHP = getLevelForXP(PlayerHandler.players[Player].playerXP[PlayerHandler.players[Player].playerHitpoints]);
		boolean RingOfLife = PlayerHandler.players[Player].playerEquipment[PlayerHandler.players[Player].playerRing] == 2570;
            //if(EnemyX != npcs[NPCID].absX && EnemyY != npcs[NPCID].absY) // Xerozcheez: stops client crashing
                //plr.viewTo(npcs[NPCID].absX, npcs[NPCID].absY); // Xerozcheez: Player turns to npc

                if(PlayerHandler.players[Player].attacknpc == NPCID) {
                PlayerHandler.players[Player].faceNPC = NPCID; // Xerozcheez: sets npc index for player to view
                PlayerHandler.players[Player].faceNPCupdate = true; // Xerozcheez: updates face npc index so player faces npcs
                PlayerHandler.players[Player].attacknpc = NPCID; // Xerozcheez: makes it so if player runs away the player attacks back when npc follows
                PlayerHandler.players[Player].IsAttackingNPC = true; // Xerozcheez: makes it so if player runs away the player attacks back when npc follows
                }
		int hitDiff = calculateNpcHit(npcs[NPCID], plr, 1);
                                          if(npcs[NPCID].npcType != 3200 && npcs[NPCID].npcType != 1645) {
                       FollowPlayerCB(NPCID, Player);
                       handleClipping(NPCID);
                                          }
  if ((GoodDistance(npcs[NPCID].absX, npcs[NPCID].absY, EnemyX, EnemyY, 1)
          || npcs[NPCID].npcType == 3200)
          && hasClearAttackPath(npcs[NPCID], PlayerHandler.players[Player])) {
			if (npcs[NPCID].actionTimer == 0) {
				if (RingOfLife && EnemyHP <= (int)(((double)EnemyMaxHP / 10.0) + 0.5)) {
					PlayerHandler.players[Player].SafeMyLife = true;
				} else if (PlayerHandler.players[Player].IsDead) {
                    ResetAttackPlayer(NPCID);
                } else {

                    if (npcs[NPCID].npcType == 3200) { // chaos elemental
                        npcs[NPCID].animNumber = 0x326;
                        remove = randomremoveschaos();
                        if (remove == 1) {
                            PlayerHandler.players[Player].removeequipped();
                        }
                    } else if (npcs[NPCID].npcType == 752) {
                        npcs[NPCID].animNumber = 0x326;


                    } else if (npcs[NPCID].npcType == 35) {
                        npcs[NPCID].animNumber = 1080; //Guard Attack
                    } else if (npcs[NPCID].npcType == 53) {
                        npcs[NPCID].animNumber = 80; //Dragon
                    } else if (npcs[NPCID].npcType == 54) {
                        npcs[NPCID].animNumber = 80; //Dragon
                    } else if (npcs[NPCID].npcType == 55) {
                        npcs[NPCID].animNumber = 80; //Dragon
                    } else if (npcs[NPCID].npcType == 941) {
                        npcs[NPCID].animNumber = 80; //Dragon
                    } else if (npcs[NPCID].npcType == 1590) {
                        npcs[NPCID].animNumber = 80; //Dragon
                    } else if (npcs[NPCID].npcType == 1591) {
                        npcs[NPCID].animNumber = 80; //Dragon
                    } else if (npcs[NPCID].npcType == 1592) {
                        npcs[NPCID].animNumber = 80; //Dragon
                    } else if (npcs[NPCID].npcType == 3647) {
                        npcs[NPCID].animNumber = 0x03B; //cow attack
                    } else if (npcs[NPCID].npcType == 451) {
                        npcs[NPCID].animNumber = 2363; //paladin attack
                    } else if (npcs[NPCID].npcType == 41) {
                        npcs[NPCID].animNumber = 0x037; //chicken attack
                    } else if (npcs[NPCID].npcType == 87) {
                        npcs[NPCID].animNumber = 0x08A; //rat attack
                    } else if (npcs[NPCID].npcType == 3200) { // chaos elemental
                        npcs[NPCID].animNumber = 0x326;
                        remove = randomremoveschaos();
                        if (remove == 1) {
                            PlayerHandler.players[Player].removeequipped();
                        }
                    } else if (npcs[NPCID].npcType == 752) {
                        npcs[NPCID].animNumber = 0x326;
                    } else {
                        npcs[NPCID].animNumber = 0x326; //human attack
                    }
                    plr.startAnimation(plr.GetBlockAnim(plr.playerEquipment[plr.playerWeapon]));
                    npcs[NPCID].animUpdateRequired = true;
                    npcs[NPCID].updateRequired = true;
                    if ((EnemyHP - hitDiff) < 0) {
                        hitDiff = EnemyHP;
                    }
                    PlayerHandler.players[Player].hitDiff = hitDiff;
                    PlayerHandler.players[Player].updateRequired = true;
                    PlayerHandler.players[Player].hitUpdateRequired = true;
                    PlayerHandler.players[Player].appearanceUpdateRequired = true;
              						npcs[NPCID].actionTimer = getNpcAttackSpeed(npcs[NPCID].npcType, 7);
                }
				return true;
			}
		}
		return false;
	}

	public void AttackPlayer(int NPCID) {

		int Player = npcs[NPCID].StartKilling;

		if (PlayerHandler.players[Player] == null) {
			ResetAttackPlayer(NPCID);
			return;
		} else if (PlayerHandler.players[Player].DirectionCount < 2) {
			return;
		}

		client plr = (client) PlayerHandler.players[Player];

		int EnemyX = PlayerHandler.players[Player].absX;
		int EnemyY = PlayerHandler.players[Player].absY;

		npcs[NPCID].enemyX = EnemyX;
		npcs[NPCID].enemyY = EnemyY;

		/*
		 * Player ran too far away
		 */
		if (!GoodDistance(
				npcs[NPCID].makeX,
				npcs[NPCID].makeY,
				EnemyX,
				EnemyY,
				10)) {

			ResetAttackPlayer(NPCID);

			npcs[NPCID].RandomWalk = true;
			npcs[NPCID].IsUnderAttack = false;

			// Walk back home
			npcs[NPCID].moveX = GetMove(npcs[NPCID].makeX, npcs[NPCID].absX);
			npcs[NPCID].moveY = GetMove(npcs[NPCID].makeY, npcs[NPCID].absY);

			return;
		}

		int EnemyHP = PlayerHandler.players[Player].playerLevel[
				PlayerHandler.players[Player].playerHitpoints];

		int EnemyMaxHP = getLevelForXP(
				PlayerHandler.players[Player].playerXP[
						PlayerHandler.players[Player].playerHitpoints]);

		boolean RingOfLife = PlayerHandler.players[Player].playerEquipment[
                PlayerHandler.players[Player].playerRing] == 2570;

        if(PlayerHandler.players[Player].attacknpc == NPCID) {
			PlayerHandler.players[Player].faceNPC = NPCID;
			PlayerHandler.players[Player].faceNPCupdate = true;
			PlayerHandler.players[Player].attacknpc = NPCID;
			PlayerHandler.players[Player].IsAttackingNPC = true;
		}

		int hitDiff = calculateNpcHit(npcs[NPCID], plr, 0);

		if(npcs[NPCID].npcType != 3200 && npcs[NPCID].npcType != 1645) {
			FollowPlayerCB(NPCID, Player);
		}

		if (GoodDistance(npcs[NPCID].absX, npcs[NPCID].absY, EnemyX, EnemyY, 1)
				|| npcs[NPCID].npcType == 3200) {
			if (!hasClearAttackPath(npcs[NPCID], PlayerHandler.players[Player])) {
				return;
			}

			if (npcs[NPCID].actionTimer == 0) {

				if (RingOfLife && EnemyHP <= (int)(((double)EnemyMaxHP / 10.0) + 0.5)) {

					PlayerHandler.players[Player].SafeMyLife = true;

				} else if (PlayerHandler.players[Player].IsDead) {

                    ResetAttackPlayer(NPCID);

                } else {

                    npcs[NPCID].animNumber =
                            AttackAnimation.getNpcAttackAnimation(npcs[NPCID].npcType);

                    plr.startAnimation(
                            plr.GetBlockAnim(
                                    plr.playerEquipment[plr.playerWeapon]));

                    npcs[NPCID].animUpdateRequired = true;
                    npcs[NPCID].updateRequired = true;

                    if ((EnemyHP - hitDiff) < 0) {
                        hitDiff = EnemyHP;
                    }

                    PlayerHandler.players[Player].hitDiff = hitDiff;
                    PlayerHandler.players[Player].updateRequired = true;
                    PlayerHandler.players[Player].hitUpdateRequired = true;
                    PlayerHandler.players[Player].appearanceUpdateRequired = true;

              						npcs[NPCID].actionTimer = getNpcAttackSpeed(npcs[NPCID].npcType, 7);
                }

			}
		}

	}

public void AttackPlayerMage(int NPCID) {
		int Player = npcs[NPCID].StartKilling;
                client p = (client) PlayerHandler.players[Player];
	if (PlayerHandler.players[Player] == null) {
		ResetAttackPlayer(NPCID);
		return;
	}

	// Player dead
	if (PlayerHandler.players[Player].IsDead) {
		ResetAttackPlayer(NPCID);
		return;
	}

	// Stop attacking if player is too far away
	int deltaX = Math.abs(npcs[NPCID].absX - PlayerHandler.players[Player].absX);
	int deltaY = Math.abs(npcs[NPCID].absY - PlayerHandler.players[Player].absY);

	if (deltaX > 10 || deltaY > 10) {
		ResetAttackPlayer(NPCID);
		return;
	}

	if (PlayerHandler.players[Player].DirectionCount < 2) {
		return;
	}
	if (!hasClearAttackPath(npcs[NPCID], PlayerHandler.players[Player])) {
		FollowPlayerCB(NPCID, Player);
		return;
	}
		int EnemyX = PlayerHandler.players[Player].absX;
		int EnemyY = PlayerHandler.players[Player].absY;
		int EnemyHP = PlayerHandler.players[Player].playerLevel[PlayerHandler.players[Player].playerHitpoints];
		int EnemyMaxHP = getLevelForXP(PlayerHandler.players[Player].playerXP[PlayerHandler.players[Player].playerHitpoints]);
		boolean RingOfLife = PlayerHandler.players[Player].playerEquipment[PlayerHandler.players[Player].playerRing] == 2570;
    int hitDiff = 0;
		//hitDiff = misc.random(npcs[NPCID].MaxHit);
			if (npcs[NPCID].actionTimer == 0) {
				if (RingOfLife && EnemyHP <= (int)(((double)EnemyMaxHP / 10.0) + 0.5)) {
					PlayerHandler.players[Player].SafeMyLife = true;
				} else if (PlayerHandler.players[Player].IsDead) {
                    ResetAttackPlayer(NPCID);
                } else {

                    if (npcs[NPCID].npcType == 1914) {
                        npcs[NPCID].animNumber = 1914; // mage attack
                        p.stillgfx(381, p.absY, p.absX);
                        hitDiff = 6 + misc.random(49);
                    }
                    if (npcs[NPCID].npcType == 1913) {
                        npcs[NPCID].animNumber = 1979;
                        p.stillgfx(369, p.absY, p.absX);
                        hitDiff = 6 + misc.random(43);
                    }
                    if (npcs[NPCID].npcType == 1974) {
                        hitDiff = 2 + misc.random(3);
                    }
                    if (npcs[NPCID].npcType == 1975) {
                        npcs[NPCID].animNumber = 406;
                        hitDiff = 6 + misc.random(50);
                    }
                    if (npcs[NPCID].npcType == 1977) {
                        npcs[NPCID].animNumber = 1125;
                        hitDiff = 10 + misc.random(40);
                    }
                    if (npcs[NPCID].npcType == 1105) {
                        npcs[NPCID].animNumber = 1264;
                        p.stillgfx(406, p.absY, p.absX);
                        hitDiff = 6 + misc.random(25);
                    }
                    if (npcs[NPCID].npcType == 1053) {
                        npcs[NPCID].animNumber = 1979;
                        p.stillgfx(265, p.absY, p.absX);
                        hitDiff = 6 + misc.random(25);
                    }
                    if (npcs[NPCID].npcType == 509) {
                        hitDiff = 8 + misc.random(20);
                    }
                    if (npcs[NPCID].npcType == 1241) {
                        p.stillgfx(363, p.absY, p.absX);
                        hitDiff = 2 + misc.random(19);
                    }
                    if (npcs[NPCID].npcType == 124) {
                        npcs[NPCID].animNumber = 1833;
                        hitDiff = 4 + misc.random(35);
                    }
                    if (npcs[NPCID].npcType == 1246) {
                        p.stillgfx(368, npcs[NPCID].absY, npcs[NPCID].absX);
                        p.stillgfx(367, p.absY, p.absX);
                        hitDiff = 4 + misc.random(35);
                    }
                    if (npcs[NPCID].npcType == 1159) {
                        p.stillgfx(552, p.absY, p.absX);
                        hitDiff = 2 + misc.random(88);
                    }
                    if (npcs[NPCID].npcType == 54) {
                        p.stillgfx(197, p.absY, p.absX);
                        hitDiff = 2 + misc.random(96);
                    }
                    if (getNpcStats(npcs[NPCID].npcType) != null) {
                        hitDiff = calculateNpcHit(npcs[NPCID], p, 2);
                    }
                    p.startAnimation(p.GetPlrBlockAnim(p.playerEquipment[p.playerWeapon]));
                    npcs[NPCID].animUpdateRequired = true;
                    npcs[NPCID].updateRequired = true;
                    if ((EnemyHP - hitDiff) < 0) {
                        hitDiff = EnemyHP;
                    }
                    PlayerHandler.players[Player].hitDiff = hitDiff;
                    PlayerHandler.players[Player].updateRequired = true;
                    PlayerHandler.players[Player].hitUpdateRequired = true;
                    PlayerHandler.players[Player].appearanceUpdateRequired = true;
              						npcs[NPCID].actionTimer = getNpcAttackSpeed(npcs[NPCID].npcType, 7);
                }
			}
}
public boolean AttackNPCMage(int NPCID) {
		int EnemyX = NPCHandler.npcs[npcs[NPCID].attacknpc].absX;
		int EnemyY = NPCHandler.npcs[npcs[NPCID].attacknpc].absY;
		int EnemyHP = NPCHandler.npcs[npcs[NPCID].attacknpc].HP;
		int hitDiff = 0;
                int Npchitdiff = 0;
                int wepdelay = 0;
		//hitDiff = misc.random(npcs[NPCID].MaxHit);
			if (npcs[NPCID].actionTimer == 0) {
                         if (NPCHandler.npcs[npcs[NPCID].attacknpc].IsDead) {
					ResetAttackNPC(NPCID);
					//npcs[NPCID].textUpdate = "Oh yeah I win bitch!";
					//npcs[NPCID].textUpdateRequired = true;
                                        npcs[NPCID].animNumber = 2103;
					npcs[NPCID].animUpdateRequired = true;
					npcs[NPCID].updateRequired = true;
				} else  {

                                              if(npcs[NPCID].npcType == 1914) {
                                               gfxAll(381, EnemyY, EnemyX);
                                               hitDiff = 6 + misc.random(49);
                                               }
                                              if(npcs[NPCID].npcType == 1105) {
                                               gfxAll(406, EnemyY, EnemyX);
                                               hitDiff = 6 + misc.random(25);
                                               }
                                               if(npcs[NPCID].npcType == 1913) {
                                               gfxAll(369, EnemyY, EnemyX);
                                               hitDiff = 6 + misc.random(43);
                                               }
                                               if(npcs[NPCID].npcType == 1977) {
                                               gfxAll(78, EnemyY, EnemyX);
                                               hitDiff = 10 + misc.random(40);
                                               }
                                               if(npcs[NPCID].npcType == 1645) {
                                               gfxAll(369, EnemyY, EnemyX);
                                               hitDiff = 6 + misc.random(43);
                                               }
                                              if(npcs[NPCID].npcType == 1053) {
                                               gfxAll(265, EnemyY, EnemyX);
                                               hitDiff = 6 + misc.random(25);
                                               }
                                              if(npcs[NPCID].npcType == 1974) {
                                               hitDiff = 2 + misc.random(3);
                                               }
                                              if(npcs[NPCID].npcType == 1975) {
                                               hitDiff = 6 + misc.random(50);
                                               }
                                               if(npcs[NPCID].npcType == 509) {
                                               hitDiff = 8 + misc.random(20);
                                               }
                                               if(npcs[NPCID].npcType == 1241) {
                                               gfxAll(363, EnemyY, EnemyX);
                                               hitDiff = 2 + misc.random(19);
                                               }
                                               if(npcs[NPCID].npcType == 1246) {
                                               gfxAll(368, npcs[NPCID].absY, npcs[NPCID].absX);
                                               gfxAll(367, EnemyY, EnemyX);
                                               hitDiff = 4 + misc.random(35);
                                               }
                                               if(npcs[NPCID].npcType == 1159) {
                                               gfxAll(552, EnemyY, EnemyX);
                                               hitDiff = 2 + misc.random(88);
                                               }
                                               if(npcs[NPCID].npcType == 54) {
                                               gfxAll(197, EnemyY, EnemyX);
                                               hitDiff = 2 + misc.random(96);
                                               }
						npcs[NPCID].animUpdateRequired = true;
						npcs[NPCID].updateRequired = true;
						if ((EnemyHP - hitDiff) < 0) {
							hitDiff = EnemyHP;
						}
					NPCHandler.npcs[npcs[NPCID].attacknpc].hitDiff = hitDiff;
					NPCHandler.npcs[npcs[NPCID].attacknpc].attacknpc = NPCID;
					NPCHandler.npcs[npcs[NPCID].attacknpc].updateRequired = true;
					NPCHandler.npcs[npcs[NPCID].attacknpc].hitUpdateRequired = true;
					npcs[NPCID].actionTimer = 7;
				        return true;
		}
		return false;
	}
        return false;
}
public boolean AttackNPC(int NPCID) {
    if(NPCHandler.npcs[npcs[NPCID].attacknpc] != null) {
		int EnemyX = NPCHandler.npcs[npcs[NPCID].attacknpc].absX;
		int EnemyY = NPCHandler.npcs[npcs[NPCID].attacknpc].absY;
		int EnemyHP = NPCHandler.npcs[npcs[NPCID].attacknpc].HP;
		int hitDiff = 0;
                int Npchitdiff = 0;
                int wepdelay = 0;
                hitDiff = misc.random(npcs[NPCID].MaxHit);
		if (GoodDistance(EnemyX, EnemyY, npcs[NPCID].absX, npcs[NPCID].absY, 1)) {
				if (NPCHandler.npcs[npcs[NPCID].attacknpc].IsDead) {
					ResetAttackNPC(NPCID);
					npcs[NPCID].textUpdate = "Oh yeah I win bitch!";
					npcs[NPCID].textUpdateRequired = true;
                    npcs[NPCID].animNumber = 2103;
					npcs[NPCID].animUpdateRequired = true;
					npcs[NPCID].updateRequired = true;
				} else  {
					if ((EnemyHP - hitDiff) < 0) {
						hitDiff = EnemyHP;
					}
                                        if(npcs[NPCID].npcType == 9)
                                        npcs[NPCID].animNumber = 386;
                                        if(npcs[NPCID].npcType == 3200)
					npcs[NPCID].animNumber = 0x326; // drags: chaos ele emote ( YESSS )
                                        if(npcs[NPCID].npcType == 1605) {
					npcs[NPCID].animNumber = 386; // drags: abberant spector death ( YAY )
					}
					npcs[NPCID].animUpdateRequired = true;
					npcs[NPCID].updateRequired = true;
					NPCHandler.npcs[npcs[NPCID].attacknpc].hitDiff = hitDiff;
					NPCHandler.npcs[npcs[NPCID].attacknpc].attacknpc = NPCID;
					NPCHandler.npcs[npcs[NPCID].attacknpc].updateRequired = true;
					NPCHandler.npcs[npcs[NPCID].attacknpc].hitUpdateRequired = true;
					npcs[NPCID].actionTimer = 7;
				        return true;
                                        }
				}
                }
		return false;
	}
	public boolean ResetAttackNPC(int NPCID) {
		npcs[NPCID].IsUnderAttackNpc = false;
		npcs[NPCID].IsAttackingNPC = false;
		npcs[NPCID].attacknpc = -1;
		npcs[NPCID].RandomWalk = true;
		npcs[NPCID].animNumber = 0x328;
		npcs[NPCID].animUpdateRequired = true;
		npcs[NPCID].updateRequired = true;
		return true;
	}
	public int getLevelForXP(int exp) {
		int points = 0;
		int output = 0;

		for (int lvl = 1; lvl <= 135; lvl++) {
			points += (int) Math.floor((double)lvl + 300.0 * Math.pow(2.0, (double)lvl / 7.0));
			output = (int)Math.floor(points / 4);
			if (output >= exp)
				return lvl;
		}
		return 0;
	}
	public boolean GoodDistance(int objectX, int objectY,
								int playerX, int playerY,
								int distance) {

		return Math.abs(objectX - playerX) <= distance
				&& Math.abs(objectY - playerY) <= distance;
	}
	static boolean hasClearAttackPath(int fromX, int fromY, int toX, int toY,
									 IntBinaryOperator clippingAt) {
		Objects.requireNonNull(clippingAt, "clippingAt");
		int x = fromX;
		int y = fromY;
		int deltaX = Math.abs(toX - fromX);
		int deltaY = Math.abs(toY - fromY);
		int stepX = Integer.compare(toX, fromX);
		int stepY = Integer.compare(toY, fromY);
		int error = deltaX - deltaY;

		while (x != toX || y != toY) {
			int doubledError = error * 2;
			int nextX = x;
			int nextY = y;
			if (doubledError > -deltaY) {
				error -= deltaY;
				nextX += stepX;
			}
			if (doubledError < deltaX) {
				error += deltaX;
				nextY += stepY;
			}

			if (!isClearAttackStep(x, y, nextX, nextY, clippingAt)) {
				return false;
			}
			x = nextX;
			y = nextY;
			if ((x != toX || y != toY) && (clippingAt.applyAsInt(x, y) & 0x200000) != 0) {
				return false;
			}
		}
		return true;
	}

	private static boolean isClearAttackStep(int x, int y, int nextX, int nextY,
										 IntBinaryOperator clippingAt) {
		int moveX = nextX - x;
		int moveY = nextY - y;
		if (moveX == 0) {
			return (clippingAt.applyAsInt(nextX, nextY)
					& (moveY > 0 ? 0x1280120 : 0x1280102)) == 0;
		}
		if (moveY == 0) {
			return (clippingAt.applyAsInt(nextX, nextY)
					& (moveX > 0 ? 0x1280180 : 0x1280108)) == 0;
		}

		int diagonalMask;
		int horizontalMask = moveX > 0 ? 0x1280180 : 0x1280108;
		int verticalMask = moveY > 0 ? 0x1280120 : 0x1280102;
		if (moveX > 0) {
			diagonalMask = moveY > 0 ? 0x12801e0 : 0x1280183;
		} else {
			diagonalMask = moveY > 0 ? 0x1280138 : 0x128010e;
		}
		return (clippingAt.applyAsInt(nextX, nextY) & diagonalMask) == 0
				&& (clippingAt.applyAsInt(nextX, y) & horizontalMask) == 0
				&& (clippingAt.applyAsInt(x, nextY) & verticalMask) == 0
				&& (clippingAt.applyAsInt(nextX, y) & 0x200000) == 0
				&& (clippingAt.applyAsInt(x, nextY) & 0x200000) == 0;
	}

	private static boolean hasClearAttackPath(NPC npc, Player player) {
		return npc.heightLevel == player.heightLevel
				&& hasClearAttackPath(npc.absX, npc.absY, player.absX, player.absY,
						(x, y) -> Region.getClipping(player, x, y, npc.heightLevel));
	}

	public boolean ResetAttackPlayer(int NPCID) {
		npcs[NPCID].IsUnderAttack = false;
		npcs[NPCID].StartKilling = 0;
		npcs[NPCID].RandomWalk = true;
		npcs[NPCID].animNumber = 0x328;
		npcs[NPCID].animUpdateRequired = true;
		npcs[NPCID].updateRequired = true;
		return true;
	}

	public boolean loadAutoSpawn(String FileName) {
		String line = "";
		String token = "";
		String token2 = "";
		String token2_2 = "";
		String[] token3 = new String[10];
		boolean EndOfFile = false;
		int ReadMode = 0;
		BufferedReader characterfile = null;
		try {
			characterfile = new BufferedReader(new FileReader("./"+FileName));
		} catch(FileNotFoundException fileex) {
			misc.println(FileName+": file not found.");
			return false;
		}
		try {
			line = characterfile.readLine();
		} catch(IOException ioexception) {
			misc.println(FileName+": error loading file.");
			return false;
		}
		while(!EndOfFile && line != null) {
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
				if (token.equals("spawn")) {
					newNPC(Integer.parseInt(token3[0]), Integer.parseInt(token3[1]), Integer.parseInt(token3[2]), Integer.parseInt(token3[3]), Integer.parseInt(token3[4]), Integer.parseInt(token3[5]), Integer.parseInt(token3[6]), Integer.parseInt(token3[7]), Integer.parseInt(token3[8]), GetNpcListHP(Integer.parseInt(token3[0])), true);
				}
			} else {
				if (line.equals("[ENDOFSPAWNLIST]")) {
					try { characterfile.close(); } catch(IOException ioexception) { }
					return true;
				}
			}
			try {
				line = characterfile.readLine();
			} catch(IOException ioexception1) { EndOfFile = true; }
		}
		try { characterfile.close(); } catch(IOException ignored) { }
		return false;
	}

	public int GetNpcListHP(int NpcID) {
		for (int i = 0; i < maxListedNPCs; i++) {
			if (NpcList[i] != null) {
				if (NpcList[i].npcId == NpcID) {
					return NpcList[i].npcHealth;
				}
			}
		}
		return 0;
	}

	public boolean loadNPCList(String FileName) {
		String line = "";
		String token = "";
		String token2 = "";
		String token2_2 = "";
		String[] token3 = new String[10];
		boolean EndOfFile = false;
		int ReadMode = 0;
		BufferedReader characterfile = null;
		try {
			characterfile = new BufferedReader(new FileReader("./"+FileName));
		} catch(FileNotFoundException fileex) {
			misc.println(FileName+": file not found.");
			return false;
		}
		try {
			line = characterfile.readLine();
		} catch(IOException ioexception) {
			misc.println(FileName+": error loading file.");
			return false;
		}
		while(!EndOfFile && line != null) {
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
				if (token.equals("npc")) {
					newNPCList(Integer.parseInt(token3[0]), token3[1], Integer.parseInt(token3[2]), Integer.parseInt(token3[3]));
				}
			} else {
				if (line.equals("[ENDOFNPCLIST]")) {
					try { characterfile.close(); } catch(IOException ioexception) { }
					return true;
				}
			}
			try {
				line = characterfile.readLine();
			} catch(IOException ioexception1) { EndOfFile = true; }
		}
		try { characterfile.close(); } catch(IOException ioexception) { }
		return false;
	}

	public void println(String str) {
		System.out.println(str);
	}

	public String GetNpcName(int NpcID) {
		for (int i = 0; i < maxListedNPCs; i++) {
			if (NpcList[i] != null) {
				if (NpcList[i].npcId == NpcID) {
					return NpcList[i].npcName.replace("_", " ");
				}
			}
		}
		return null;
	}
	public int GetNpcCombatLevel(int NpcID) {
		for (int i = 0; i < maxListedNPCs; i++) {
			if (NpcList[i] != null) {
				if (NpcList[i].npcId == NpcID) {
					return NpcList[i].npcCombat;
				}
			}
		}
		return -1;
	}
}