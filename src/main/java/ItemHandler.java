// Scape - The Scape Developers Team
// Phate, AridTag, Dan, DrBone420, Hero

import java.io.*;
import java.util.*;

public class ItemHandler {

	public static final int SHOW_DELAY = 60;
	public static final int HIDE_DELAY = 120;
	public static final int ITEM_LIST_SIZE = 30000;

	public static ItemList[] ItemList = new ItemList[ITEM_LIST_SIZE];
	public static Map<Integer, List<GroundItem>> regionItems = new HashMap<>();
	public static final Set<String> removedItems = new HashSet<>();
	public int MaxDropItems = 100000;


	public ItemHandler() {
		loadItemList("./Data/CFG/item.cfg");
		loadItemPrices("prices.txt");
		//loadDrops("drops.cfg");
	}
	public void loadItemPrices(String filename) {
		try (Scanner s = new Scanner(new File("./Data/cfg/" + filename))) {

			while (s.hasNextLine()) {

				String[] line = s.nextLine().split(" ");

				int id = Integer.parseInt(line[0]);
				int value = Integer.parseInt(line[1]);

				if (id >= 0 && id < ItemList.length && ItemList[id] != null) {
					ItemList[id].ShopValue = value;
				}
			}

		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	public boolean loadItemList(String FileName) {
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
				if (token.equals("item")) {
					int[] Bonuses = new int[12];
					for (int i = 0; i < 12; i++) {
						if (token3[(6 + i)] != null) {
							Bonuses[i] = Integer.parseInt(token3[(6 + i)]);
						} else {
							break;
						}
					}
					newItemList(Integer.parseInt(token3[0]), token3[1].replaceAll("_", " "), token3[2].replaceAll("_", " "), Double.parseDouble(token3[4]), Double.parseDouble(token3[4]), Double.parseDouble(token3[6]), Bonuses);
				}
			} else {
				if (line.equals("[ENDOFITEMLIST]")) {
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

	public void newItemList(int ItemId, String ItemName, String ItemDescription, double ShopValue, double LowAlch, double HighAlch, int Bonuses[]) {
		// first, search for a free slot
		int slot = -1;
		for (int i = 0; i < 30000; i++) {
			if (ItemList[i] == null) {
				slot = i;
				break;
			}
		}

		if(slot == -1) return;		// no free slot found

		ItemList newItemList = new ItemList(ItemId);
		newItemList.itemName = ItemName;
		newItemList.itemDescription = ItemDescription;
		newItemList.ShopValue = ShopValue;
		newItemList.LowAlch = LowAlch;
		newItemList.HighAlch = HighAlch;
		newItemList.Bonuses = Bonuses;
		ItemList[slot] = newItemList;
	}
	// -----------------------------
	// ADD ITEM
	// -----------------------------
	public static void addItem(int id, int x, int y, int height, long amount, int ownerIndex) {

		if (amount <= 0)
			return;

		String key = key(id, x, y, height, amount);

		if (removedItems.contains(key))
			return;

		int region = RegionHelper.getRegionId(x, y);
		List<GroundItem> list = regionItems.computeIfAbsent(region, k -> new ArrayList<>());

		boolean isStackable = Item.itemStackable[id];

		// =========================
		// STACKING CHECK
		// =========================
		for (GroundItem g : list) {

			if (g == null || g.amount <= 0)
				continue;

			if (g.id == id && g.x == x && g.y == y && g.height == height) {

				if (isStackable) {

					g.amount += amount;

					if (ownerIndex < 0) {
						removeGlobal(g);
						spawnGlobal(g);
					} else {
						// owner-only refresh
						client p = (client) PlayerHandler.players[ownerIndex];
						if (p != null) {
							p.removeGroundItem(x, y, id);
							p.createGroundItem(id, x, y, g.amount);
						}
					}

					return;
				}

				continue;
			}
		}

		// =========================
		// CREATE NEW ITEM
		// =========================
		GroundItem item = new GroundItem(id, x, y, height, amount, ownerIndex);

// 🔥 GLOBAL TOGGLE RULE
		item.isGlobal = (ownerIndex < 0);

		item.visibleToAll = item.isGlobal;
		item.spawnedGlobal = false;
		item.ticks = 0;

		list.add(item);
		// =========================
		// OWNER ITEM (LOCAL ONLY)
		// =========================
		if (!item.isGlobal) {

			client p = (client) PlayerHandler.players[ownerIndex];

			if (p != null && p.heightLevel == height) {
				p.createGroundItem(id, x, y, amount);
			}

			return;
		}

		// =========================
		// GLOBAL ITEM
		// =========================
		if (item.isGlobal) {
			spawnGlobal(item);
		}
	}
	// -----------------------------
	// PROCESS (tick loop)
	// -----------------------------
	public static void process() {

		for (List<GroundItem> list : regionItems.values()) {

			Iterator<GroundItem> it = list.iterator();

			while (it.hasNext()) {

				GroundItem item = it.next();
				item.ticks++;

				// become public
				if (!item.visibleToAll && item.ticks >= SHOW_DELAY) {
					item.visibleToAll = true;
					spawnGlobal(item);
				}

				// delete
				if (item.ticks >= HIDE_DELAY) {
					removeGlobal(item);
					it.remove();
				}
			}
		}
	}
	public static GroundItem getRegionItem(int id, int x, int y) {

		int region = RegionHelper.getRegionId(x, y);
		List<GroundItem> list = regionItems.get(region);

		if (list == null)
			return null;

		for (GroundItem g : list) {

			if (g == null)
				continue;

			// prevent ghost items / half-removed items
			if (g.amount <= 0)
				continue;

			if (g.id == id && g.x == x && g.y == y && g.amount > 0) {
				return g;
			}
		}

		return null;
	}
	public static long itemAmount(int itemID, int itemX, int itemY) {

		GroundItem g = getRegionItem(itemID, itemX, itemY);

		if (g != null) {
			return g.amount;
		}

		return 0l;
	}
	public static void refreshItem(client c, GroundItem item) {

		if (c == null || item == null)
			return;

		// remove old visual
		c.removeGroundItem(item.x, item.y, item.id);

		// respawn updated amount
		if (item.amount > 0) {
			c.createGroundItem(item.id, item.x, item.y, item.amount);
		}
	}
	public static int getItemOwner(int itemID, int itemX, int itemY) {

		GroundItem g = getRegionItem(itemID, itemX, itemY);

		if (g != null) {
			return g.ownerIndex;
		}

		return -1;
	}

	public static boolean itemExists(int itemID, int itemX, int itemY) {

		GroundItem g = getRegionItem(itemID, itemX, itemY);

		return g != null && g.amount > 0;
	}
	// -----------------------------
	// REGION LOAD (THIS FIXES YOUR ISSUE)
	// -----------------------------
	public static void loadRegion(client c, int regionId) {

		List<GroundItem> list = regionItems.get(regionId);

		if (list == null)
			return;

		for (GroundItem item : list) {

			// 🔥 item was already picked up
			if (removedItems.contains(key(item.id, item.x, item.y, item.height, item.amount))) {
				continue;
			}

			if (c.distanceToPoint(item.x, item.y) > 60)
				continue;

			// owner-only visibility
			if (!item.visibleToAll && item.ownerIndex != c.playerId)
				continue;

			// don't resend already global items
			if (!item.spawnedGlobal) {
				c.createGroundItem(item.id, item.x, item.y, item.amount);
			}
		}
	}


	public static synchronized GroundItem getItem(int id, int x, int y, int height) {

		int region = RegionHelper.getRegionId(x, y);
		List<GroundItem> list = regionItems.get(region);

		if (list == null)
			return null;

		for (GroundItem item : list) {

			if (item == null || item.amount <= 0)
				continue;

			if (item.id == id &&
					item.x == x &&
					item.y == y &&
					item.height == height) {

				return item;
			}
		}

		return null;
	}

	// -----------------------------
	// REMOVE ITEM
	// -----------------------------

	public static synchronized void removeItem(GroundItem item) {

		if (item == null || item.amount <= 0)
			return;

		// Save original values before modifying the item.
		int id = item.id;
		int x = item.x;
		int y = item.y;
		int height = item.height;
		long amount = item.amount;

		// Remove from region storage.
		int region = RegionHelper.getRegionId(x, y);

		List<GroundItem> list = regionItems.get(region);

		if (list != null) {

			list.remove(item);

			if (list.isEmpty()) {
				regionItems.remove(region);
			}
		}

		// Mark item as removed.
		item.amount = 0;
		item.visibleToAll = false;

		// Remove from nearby players.
		for (Player p : PlayerHandler.players) {

			if (!(p instanceof client))
				continue;

			client c = (client) p;

			if (c == null)
				continue;

			if (c.heightLevel == height &&
					c.distanceToPoint(x, y) <= 60) {

				c.removeGroundItem(x, y, id);
			}
		}

		item.spawnedGlobal = false;
	}


	public static void removeRegionItem(GroundItem item) {

		if (item == null || item.amount <= 0)
			return;

		// Save original amount BEFORE changing it.
		String removalKey = key(
				item.id,
				item.x,
				item.y,
				item.height,
				item.amount
		);

		int region = RegionHelper.getRegionId(item.x, item.y);
		List<GroundItem> list = regionItems.get(region);

		if (list != null) {
			list.remove(item);

			if (list.isEmpty()) {
				regionItems.remove(region);
			}
		}

		// Persist removal using the original amount.
		if (item.respawns) {
			removedItems.add(removalKey);
		}

		item.amount = 0;

		removeGlobal(item);
	}

	// -----------------------------
	// SPAWN FOR EVERYONE
	// -----------------------------
	static void spawnGlobal(GroundItem item) {
		if(!item.isGlobal)
			return;
		if (item.spawnedGlobal)
			return;

		item.spawnedGlobal = true;

		for (Player p : server.playerHandler.players) {
			if (p instanceof client) {

				client c = (client) p;

				if (c.distanceToPoint(item.x, item.y) <= 60) {
					c.createGroundItem(item.id, item.x, item.y, item.amount);
				}
			}
		}
	}

	// -----------------------------
	// REMOVE FOR EVERYONE
	// -----------------------------
	static void removeGlobal(GroundItem item) {

		for (Player p : server.playerHandler.players) {
			if (p instanceof client) {

				client c = (client) p;

				if (c == null)
					continue;

				if (c.distanceToPoint(item.x, item.y) <= 60) {

					// 🔥 force immediate client removal
					c.removeGroundItem(item.x, item.y, item.id);

					// extra safety wipe (prevents ghost caching)
					c.removeGroundItem(item.x, item.y, item.id);
				}
			}
		}

		item.spawnedGlobal = false;
	}
	public static String key(int id, int x, int y, int h, long amount) {
		return id + "_" + x + "_" + y + "_" + h+ "_" + amount;
	}
}