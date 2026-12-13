public final class DwarfMultiCannon {

	private static final int CANNONBALL_CAPACITY = 30;
	private static final int MAX_RANGE = 8;
	private static final int CANNONBALL_PROJECTILE = 53;

	private enum CannonType {
		DWARF_MULTICANNON(ObjectIDs.DWARF_MULTICANNON,
				ItemIDs.CANNON_BASE, ItemIDs.CANNON_STAND, ItemIDs.CANNON_BARRELS, ItemIDs.CANNON_FURNACE,
				ObjectIDs.CANNON_BASE, ObjectIDs.CANNON_STAND, ObjectIDs.CANNON_BASE_2),
		GOLDEN_DWARF_MULTICANNON(14977,
				ItemIDs.CANNON_BASE_2, ItemIDs.CANNON_STAND_2, ItemIDs.CANNON_BARRELS_3, ItemIDs.CANNON_FURNACE_3,
				14978, 14979, 14980);

		private final int objectId;
		private final int baseItemId;
		private final int standItemId;
		private final int barrelsItemId;
		private final int furnaceItemId;
		private final int baseObjectId;
		private final int standObjectId;
		private final int barrelsObjectId;

		CannonType(int objectId, int baseItemId, int standItemId, int barrelsItemId, int furnaceItemId,
				int baseObjectId, int standObjectId, int barrelsObjectId) {
			this.objectId = objectId;
			this.baseItemId = baseItemId;
			this.standItemId = standItemId;
			this.barrelsItemId = barrelsItemId;
			this.furnaceItemId = furnaceItemId;
			this.baseObjectId = baseObjectId;
			this.standObjectId = standObjectId;
			this.barrelsObjectId = barrelsObjectId;
		}

		private boolean hasObjectId(int objectId) {
			return this.objectId == objectId || baseObjectId == objectId
					|| standObjectId == objectId || barrelsObjectId == objectId;
		}

		private int getPartsForObject(int objectId) {
			if (this.objectId == objectId) return 4;
			if (barrelsObjectId == objectId) return 3;
			if (standObjectId == objectId) return 2;
			if (baseObjectId == objectId) return 1;
			return 0;
		}

		private static CannonType forObject(int objectId) {
			for (CannonType type : values()) {
				if (type.hasObjectId(objectId)) {
					return type;
				}
			}
			return null;
		}

		private static CannonType forBaseItem(int itemId) {
			for (CannonType type : values()) {
				if (type.baseItemId == itemId) {
					return type;
				}
			}
			return null;
		}
	}

	private final client player;
	private CannonType cannonType;
	private GlobalObject cannonObject;
	private CycleEventContainer setupEvent;
	private CycleEventContainer firingEvent;
	private int cannonX = -1;
	private int cannonY = -1;
	private int cannonHeight = -1;
	private int cannonBalls;
	private int rotation;
	private int setupStage;
	private boolean hasBase;
	private boolean hasStand;
	private boolean hasBarrels;
	private boolean hasFurnace;
	private boolean settingUp;
	private boolean shooting;
	private boolean shotPending;

	static boolean isCannonObject(int objectId) {
		for (CannonType type : CannonType.values()) {
			if (type.objectId == objectId) {
				return true;
			}
		}
		return false;
	}

	static boolean isCannonPickupObject(int objectId) {
		for (CannonType type : CannonType.values()) {
			if (type.hasObjectId(objectId)) {
				return true;
			}
		}
		return false;
	}

	static boolean isCannonAssemblyObject(int objectId) {
		return isCannonPickupObject(objectId) && !isCannonObject(objectId);
	}

	static boolean isCannonBaseItem(int itemId) {
		return CannonType.forBaseItem(itemId) != null;
	}

	public DwarfMultiCannon(client player) {
		this.player = player;
	}

	public void setUpCannon() {
		for (CannonType type : CannonType.values()) {
			if (player.playerHasItem(type.baseItemId, 1)) {
				setUpCannon(type.baseItemId);
				return;
			}
		}
		player.sendMessage("You need all four cannon parts to set up your cannon.");
	}

	public void setUpCannon(int baseItemId) {
		CannonType selectedType = CannonType.forBaseItem(baseItemId);
		if (selectedType == null) {
			return;
		}
		if (settingUp || hasBase || hasStand || hasBarrels || hasFurnace) {
			player.sendMessage("You already have a cannon set up.");
			return;
		}
		if (player.playerLevel[3] <= 0) {
			return;
		}
		if (!hasAllCannonParts(selectedType)) {
			player.sendMessage("You need all four cannon parts to set up your cannon.");
			return;
		}
		if (isCannonNearby(player.absX, player.absY, player.heightLevel)) {
			player.sendMessage("There is already a cannon too close to this spot.");
			return;
		}

		cannonX = player.absX;
		cannonY = player.absY;
		cannonHeight = player.heightLevel;
		cannonType = selectedType;
		settingUp = true;
		setupStage = 0;
		placeCannonPart(cannonType.baseObjectId, cannonType.baseItemId);
		setupEvent = CycleEventHandler.getSingleton().addEvent(player, new CycleEvent() {
			@Override
			public void execute(CycleEventContainer container) {
				if (player.disconnected || player.playerLevel[3] <= 0
						|| player.absX != cannonX || player.absY != cannonY
						|| player.heightLevel != cannonHeight) {
					container.stop();
					return;
				}
				int[] parts = { cannonType.standItemId, cannonType.barrelsItemId, cannonType.furnaceItemId };
				int[] objects = { cannonType.standObjectId, cannonType.barrelsObjectId, cannonType.objectId };
				if (setupStage >= parts.length) {
					settingUp = false;
					container.stop();
					return;
				}
				placeCannonPart(objects[setupStage], parts[setupStage]);
				setupStage++;
				if (setupStage >= parts.length) {
					settingUp = false;
					player.sendMessage("You finish setting up your cannon.");
					container.stop();
				}
			}

			@Override
			public void onStopped() {
				settingUp = false;
				setupEvent = null;
			}
		}, 2);
	}

	public void shootCannon(int objectId) {
		if (!ownsCompleteCannon() || cannonType.objectId != objectId) {
			player.sendMessage("This is not your cannon!");
			return;
		}
		if (shooting) {
			loadCannonballs();
			return;
		}
		if (cannonBalls < 1) {
			loadCannonballs();
		}
		if (cannonBalls < 1) {
			player.sendMessage("You need ammo to shoot this cannon!");
			return;
		}
		startFiringCannon();
	}

	public void loadCannon(int objectId, int objectX, int objectY) {
		if (!ownsCompleteCannon() || cannonType.objectId != objectId
				|| objectX != cannonX || objectY != cannonY
				|| player.heightLevel != cannonHeight) {
			player.sendMessage("This is not your cannon!");
			return;
		}
		if (cannonBalls >= CANNONBALL_CAPACITY) {
			player.sendMessage("Your cannon is already full.");
			return;
		}
		if (player.getItemAmount(ItemIDs.CANNONBALL) < 1) {
			player.sendMessage("You need cannonballs to load your cannon.");
			return;
		}
		loadCannonballs();
	}

	private void loadCannonballs() {
		int inventoryAmount = player.getItemAmount(ItemIDs.CANNONBALL);
		int amount = getCannonballLoadAmount(cannonBalls, inventoryAmount);
		if (amount <= 0) {
			if (shooting) {
				player.sendMessage("Your cannon is already firing!");
			}
			return;
		}
		player.deleteItem2(ItemIDs.CANNONBALL, amount);
		cannonBalls += amount;
		player.sendMessage("You load " + amount + " cannonball" + (amount == 1 ? "" : "s") + " into your cannon.");
	}

	static int getCannonballLoadAmount(int cannonBalls, int inventoryAmount) {
		return Math.max(0, Math.min(CANNONBALL_CAPACITY - cannonBalls, inventoryAmount));
	}

	static boolean isCannonballInSlot(int[] playerItems, int itemSlot) {
		return playerItems != null && itemSlot >= 0 && itemSlot < playerItems.length
				&& playerItems[itemSlot] == ItemIDs.CANNONBALL + 1;
	}

	private void startFiringCannon() {
		shooting = true;
		firingEvent = CycleEventHandler.getSingleton().addEvent(player, new CycleEvent() {
			@Override
			public void execute(CycleEventContainer container) {
				if (player.disconnected || !ownsCompleteCannon()) {
					container.stop();
					return;
				}
				if (cannonBalls < 1) {
					player.sendMessage("Your cannon has run out of ammo!");
					container.stop();
					return;
				}
				rotation = rotation % 8 + 1;
				rotateCannon();
				shotPending = true;
			}

			@Override
			public void onStopped() {
				shooting = false;
				shotPending = false;
				firingEvent = null;
			}
		}, 2);
	}

	private void rotateCannon() {
		int animation;
		switch (rotation) {
			case 1: animation = 516; break;
			case 2: animation = 517; break;
			case 3: animation = 518; break;
			case 4: animation = 519; break;
			case 5: animation = 520; break;
			case 6: animation = 521; break;
			case 7: animation = 514; break;
			case 8: animation = 515; break;
			default: return;
		}
		player.objectAnim(cannonX, cannonY, animation, 10, -1);
	}

	private void fireAtNPCInDirection() {
		if (!shooting || !shotPending || cannonBalls < 1 || !ownsCompleteCannon()) {
			return;
		}
		shotPending = false;
		Position cannonPosition = new Position(cannonX, cannonY, cannonHeight);
		boolean multiCombat = cannonPosition.multiZone() || cannonPosition.isInMultiWild();
		for (int i = 0; i < NPCHandler.npcs.length; i++) {
			NPC npc = NPCHandler.npcs[i];
			if (npc == null || npc.IsDead || npc.HP <= 0 || !npc.attackable
					|| npc.heightLevel != cannonHeight || npc.npcType == 1266 || npc.npcType == 1268
					|| !canAttackNPC(multiCombat, npc.IsUnderAttack, npc.StartKilling, player.playerId)
					|| !isNpcInCannonArc(rotation, cannonX, cannonY, npc.absX, npc.absY)
					|| !isWithinCannonRange(cannonX, cannonY, npc.absX, npc.absY)) {
				continue;
			}
			fireAtNPC(npc);
			return;
		}
	}

	private void fireAtNPC(NPC npc) {
		int offsetX = npc.absX - cannonX;
		int offsetY = npc.absY - cannonY;
		player.createProjectile(cannonY, cannonX, offsetY, offsetX, 50, 60,
				CANNONBALL_PROJECTILE, 43, 31, npc.npcId + 1);
		int damage = Math.min(misc.random(30), npc.HP);
		applyCannonDamage(npc, damage, player.playerId);
		cannonBalls--;
	}

	static void applyCannonDamage(NPC npc, int damage, int playerId) {
		npc.hitDiff = damage;
		npc.hitUpdateRequired = true;
		npc.updateRequired = true;
		npc.StartKilling = playerId;
		npc.RandomWalk = false;
		npc.IsUnderAttack = true;
		if (playerId >= 0 && playerId < npc.Killing.length) {
			npc.Killing[playerId] += damage;
		}
	}

	public void pickUpCannon(int objectId, int objectX, int objectY) {
		GlobalObject clickedObject = server.getGlobalObjects().get(objectId, objectX, objectY, player.heightLevel);
		CannonType clickedType = CannonType.forObject(objectId);
		boolean trackedObject = clickedObject != null && clickedObject == cannonObject;
		if (clickedObject == null || clickedType == null
				|| (!trackedObject && !isOwnedBy(clickedObject, player.playerName))) {
			player.sendMessage("This is not your cannon!");
			return;
		}
		if (trackedObject) {
			if (setupEvent != null) {
				setupEvent.stop();
			}
			if (firingEvent != null) {
				firingEvent.stop();
			}
		}
		player.startAnimation(827);
		server.getGlobalObjects().removeImmediately(clickedObject);
		int parts = clickedType.getPartsForObject(objectId);
		if (parts >= 1) returnItem(clickedType.baseItemId, 1, objectX, objectY, clickedObject.getHeight());
		if (parts >= 2) returnItem(clickedType.standItemId, 1, objectX, objectY, clickedObject.getHeight());
		if (parts >= 3) returnItem(clickedType.barrelsItemId, 1, objectX, objectY, clickedObject.getHeight());
		if (parts >= 4) returnItem(clickedType.furnaceItemId, 1, objectX, objectY, clickedObject.getHeight());
		if (trackedObject && cannonBalls > 0) {
			returnItem(ItemIDs.CANNONBALL, cannonBalls, objectX, objectY, clickedObject.getHeight());
		}
		if (trackedObject) resetCannon();
	}

	static boolean isOwnedBy(GlobalObject object, String playerName) {
		return object.belongsTo != null && playerName != null && object.belongsTo.equalsIgnoreCase(playerName);
	}

	private void returnItem(int itemId, int amount, int x, int y, int height) {
		if (player.addItem(itemId, amount)) {
			return;
		}
		int bankItem = itemId + 1;
		int bankSlot = -1;
		for (int i = 0; i < player.playerBankSize; i++) {
			if (player.bankItems[i] == bankItem) {
				bankSlot = i;
				break;
			}
			if (bankSlot == -1 && player.bankItems[i] <= 0) {
				bankSlot = i;
			}
		}
		if (bankSlot != -1 && amount <= player.maxItemAmount - player.bankItemsN[bankSlot]) {
			player.bankItems[bankSlot] = bankItem;
			player.bankItemsN[bankSlot] += amount;
			player.getPlayerAssistant().resetBank();
			player.sendMessage("You did not have enough inventory space, so the cannon part was banked.");
		} else {
			ItemHandler.addItem(itemId, x, y, height, amount, player.playerId);
			player.sendMessage("Your bank is full, so the cannon item was dropped by the cannon.");
		}
	}

	public static void checkNPCDistance() {
		for (Player player : PlayerHandler.players) {
			if (player instanceof client) {
				((client) player).getDwarfMultiCannon().fireAtNPCInDirection();
			}
		}
	}

	static boolean isNpcInCannonArc(int rotation, int cannonX, int cannonY, int npcX, int npcY) {
		int dx = npcX - cannonX;
		int dy = npcY - cannonY;
		switch (rotation) {
			case 1: return dy > 0 && dx >= -1 && dx <= 1;
			case 2: return dx >= 1 && dy >= 1;
			case 3: return dx > 0 && dy >= -1 && dy <= 1;
			case 4: return dx >= 1 && dy <= -1;
			case 5: return dy < 0 && dx >= -1 && dx <= 1;
			case 6: return dx <= -1 && dy <= -1;
			case 7: return dx < 0 && dy >= -1 && dy <= 1;
			case 8: return dx <= -1 && dy >= 1;
			default: return false;
		}
	}

	static boolean isWithinCannonRange(int cannonX, int cannonY, int npcX, int npcY) {
		return Math.max(Math.abs(cannonX - npcX), Math.abs(cannonY - npcY)) <= MAX_RANGE;
	}

	static boolean canAttackNPC(boolean multiCombat, boolean npcUnderAttack, int npcTargetPlayer, int playerId) {
		return multiCombat || !npcUnderAttack || npcTargetPlayer == playerId;
	}

	public static int distanceToSquare(int x, int y, int tx, int ty) {
		return Math.max(Math.abs(x - tx), Math.abs(y - ty));
	}

	private boolean hasAllCannonParts(CannonType type) {
		return player.playerHasItem(type.baseItemId, 1)
				&& player.playerHasItem(type.standItemId, 1)
				&& player.playerHasItem(type.barrelsItemId, 1)
				&& player.playerHasItem(type.furnaceItemId, 1);
	}

	private boolean hasAnyCannonPart() {
		return hasBase || hasStand || hasBarrels || hasFurnace;
	}

	private void placeCannonPart(int objectId, int itemId) {
		if (!player.playerHasItem(itemId, 1)) {
			if (setupEvent != null) {
				setupEvent.stop();
			}
			return;
		}
		player.startAnimation(827);
		player.deleteItem(itemId, 1);
		GlobalObject next = new GlobalObject(objectId, cannonX, cannonY, cannonHeight, 0, 10, -1);
		next.belongsTo = player.playerName;
		if (cannonObject == null) {
			server.getGlobalObjects().add(next);
		} else {
			server.getGlobalObjects().replace(player, cannonObject, next);
		}
		cannonObject = next;
		if (itemId == cannonType.baseItemId) hasBase = true;
		if (itemId == cannonType.standItemId) hasStand = true;
		if (itemId == cannonType.barrelsItemId) hasBarrels = true;
		if (itemId == cannonType.furnaceItemId) hasFurnace = true;
	}

	private boolean ownsCompleteCannon() {
		return hasBase && hasStand && hasBarrels && hasFurnace && cannonType != null && cannonObject != null
				&& cannonObject.getObjectId() == cannonType.objectId && isCurrentObjectPresent();
	}

	private boolean isCurrentObjectPresent() {
		return cannonObject != null && server.getGlobalObjects().get(cannonObject.getObjectId(),
				cannonX, cannonY, cannonHeight) != null;
	}

	private boolean isCannonNearby(int x, int y, int height) {
		for (int dx = -3; dx <= 3; dx++) {
			for (int dy = -3; dy <= 3; dy++) {
				for (CannonType type : CannonType.values()) {
					if (server.getGlobalObjects().get(type.objectId, x + dx, y + dy, height) != null
							|| server.getGlobalObjects().get(type.baseObjectId, x + dx, y + dy, height) != null
							|| server.getGlobalObjects().get(type.standObjectId, x + dx, y + dy, height) != null
							|| server.getGlobalObjects().get(type.barrelsObjectId, x + dx, y + dy, height) != null) {
						return true;
					}
				}
			}
		}
		return false;
	}

	private void resetCannon() {
		cannonType = null;
		cannonObject = null;
		cannonX = -1;
		cannonY = -1;
		cannonHeight = -1;
		cannonBalls = 0;
		rotation = 0;
		setupStage = 0;
		hasBase = false;
		hasStand = false;
		hasBarrels = false;
		hasFurnace = false;
		settingUp = false;
		shotPending = false;
	}
}