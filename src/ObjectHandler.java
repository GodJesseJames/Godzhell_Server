import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ObjectHandler {

	public static final int MAX_OBJECTS = 100000;
	public static final int MAX_OPEN_DELAY = 120;
	public static int FireDelay = 80;
	public static int FireGianDelay = 10;
	private final GameObject[] objects = new GameObject[MAX_OBJECTS];

	public ObjectHandler() {
		loadObjects("./Data/config/objects.cfg");
	}

	/*
	 * MAIN PROCESS (door/object state updates)
	 */
	public void process() {

		for (int i = 0; i < MAX_OBJECTS; i++) {

			GameObject obj = objects[i];

			if (obj == null) {
				continue;
			}

			if (obj.getDelay() > 0) {
				obj.setDelay(obj.getDelay() - 1);
			}

			if (obj.getDelay() == 0) {

				if (obj.isOpen() != obj.isOriginalOpen()) {

					for (int j = 0; j < server.playerHandler.maxPlayers; j++) {

						if (server.playerHandler.players[j] != null) {
							server.playerHandler.players[j].ChangeDoor[obj.getIndex()] = true;
						}
					}

					obj.setOpen(obj.isOriginalOpen());
				}
			}
		}
	}

	/*
	 * LOAD OBJECTS FROM CFG
	 */
	public boolean loadObjects(String fileName) {

		try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {

			String line;

			while ((line = reader.readLine()) != null) {

				line = line.trim();

				if (line.length() == 0) {
					continue;
				}

				if (line.equals("[ENDOFOBJECTLIST]")) {
					return true;
				}

				if (!line.startsWith("object")) {
					continue;
				}

				int spot = line.indexOf('=');
				if (spot == -1) {
					continue;
				}

				String data = line.substring(spot + 1).trim();
				String[] tokens = data.split("\\s+");

				if (tokens.length < 7) {
					continue;
				}

				int objectId = Integer.parseInt(tokens[0]);
				int x = Integer.parseInt(tokens[1]);
				int y = Integer.parseInt(tokens[2]);
				int h = Integer.parseInt(tokens[3]);
				int face = Integer.parseInt(tokens[4]);
				int type = Integer.parseInt(tokens[5]);
				boolean open = Boolean.parseBoolean(tokens[6]);

				int slot = getFreeSlot();
				if (slot == -1) {
					continue;
				}

				GameObject obj = new GameObject(
						slot,
						objectId,
						x,
						y,
						h,
						face,
						type,
						open
				);

				objects[slot] = obj;
			}

		} catch (IOException e) {
			System.out.println("Error loading objects: " + fileName);
			e.printStackTrace();
			return false;
		}

		return true;
	}

	/*
	 * FIREMAKING PROCESS
	 */
	public void firemaking_process() {

		for (int i = 0; i < MAX_OBJECTS; i++) {

			FireObject fire = FireObject.fires[i];

			if (fire == null) {
				continue;
			}

			fire.incrementDelay();

			if (fire.getDelay() >= fire.getMaxDelay()) {

				for (int j = 0; j < server.playerHandler.maxPlayers; j++) {

					if (server.playerHandler.players[j] != null) {
						server.playerHandler.players[j].FireDelete[fire.getIndex()] = true;
					}
				}

				FireObject.fires[i] = null;
			}
		}
	}

	/*
	 * FIRE RESET
	 */
	public void resetFire(int index) {

		if (index < 0 || index >= MAX_OBJECTS) {
			return;
		}

		FireObject.fires[index] = null;
	}

	/*
	 * SLOT SYSTEM
	 */
	private int getFreeSlot() {

		for (int i = 0; i < MAX_OBJECTS; i++) {

			if (objects[i] == null) {
				return i;
			}
		}

		return -1;
	}

	/*
	 * GET OBJECT
	 */
	public GameObject getObject(int index) {

		if (index < 0 || index >= MAX_OBJECTS) {
			return null;
		}

		return objects[index];
	}
	public int getFireDelay() {
		return FireDelay;
	}

	public int getFireGianDelay() {
		return FireGianDelay;
	}
}
