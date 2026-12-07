
import java.net.*;
import java.io.*;

import org.slf4j.LoggerFactory;

public class server implements Runnable {
	private static final org.slf4j.Logger logger = LoggerFactory.getLogger(server.class);


	public server() {
		// the current way of controlling the server at runtime and a great debugging/testing tool
		//jserv js = new jserv(this);
		//js.start();

	}
	
	// TODO: yet to figure out proper value for timing, but 500 seems good
	public static final int cycleTime = 600;
	static long tickCount = 0;
	public static int tick = 0;
	/*Highscores*/
	/*For more highscores to be recorded, change the #s in [] to the number you want kept, +1*/
	/*For example, if you want the top 20, put 21 in the [] ([21])*/
	public static int[] ranks = new int[26];
	public static String[] rankPpl = new String[26];
	public static int[] rankPplRights = new int[26];
	public static boolean updateServer = false;
	public static int updateSeconds = 180; //180 because it doesnt make the time jump at the start :P
	public static long startTime;
	public static NPCDrops npcDrops = new NPCDrops();
	public static int tickCounter = 0;
	public static void main(String[] args) throws IOException {
		new Thread(new MemoryMonitorGUI(), "MemoryLogger-gh").start();

		startServer();
	}

	public static void startServer() throws IOException {
		ObjectDef.loadConfig();
		VarpDefinitions.unpackConfig();
		VarBitDefinitions.unpackConfig();

		Region.load();
		server.getGlobalObjects().loadGlobalObjectFile();
		AnimationLength.startup();
		Doors.getSingleton().load();
		DoubleDoors.getSingleton().load();
		clientHandler = new server();
		(new Thread(clientHandler)).start();			// launch server listener
		playerHandler = new PlayerHandler();
        textHandler = new TextHandler();
		npcHandler = new NPCHandler();
		itemHandler = new ItemHandler();
		shopHandler = new ShopHandler();
                antilag = new antilag();
        		clickingMost = new clickingMost();
                itemspawnpoints = new itemspawnpoints();
                GraphicsHandler = new GraphicsHandler();
                objectHandler = new ObjectHandler();
		npcDrops = new NPCDrops();
		new GameThread(() -> {
			try {

			} catch (Exception e) {
				logger.error("An error occurred while starting the server.", e);
				e.printStackTrace();
				System.exit(1);
			}
		}).start();
	}

public Socket acceptSocketSafe(ServerSocket x) { //Anti-nuller by Slysoft
   boolean socketFound = false;
   Socket s = null;
   do {
      try {
      s = x.accept();
      int i = s.getInputStream().read();
      if ((i & 0xFF) == 14) {
        socketFound = true;
      }
   } catch (Exception e) {
   }
} while (!socketFound);

return s;
}

	public static server clientHandler = null;			// handles all the clients
	public static java.net.ServerSocket clientListener = null;
	public static boolean shutdownServer = false;		// set this to true in order to shut down and kill the server
	public static boolean shutdownClientHandler;			// signals ClientHandler to shut down
	public static int serverlistenerPort = 59999; //59999=default

	public static PlayerHandler playerHandler = null;
	public static NPCHandler npcHandler = null;
        public static TextHandler textHandler = null;
	public static ItemHandler itemHandler = null;
	public static clickingMost clickingMost = null;
	public static ShopHandler shopHandler = null;
        public static antilag antilag = null;
        public static itemspawnpoints itemspawnpoints = null;
        public static GraphicsHandler GraphicsHandler = null;
        public static ObjectHandler objectHandler = null;
	public static GlobalObjects globalObjects = new GlobalObjects();
	public static GlobalObjects getGlobalObjects() {
		return globalObjects;
	}
	private static final EventHandler events = new EventHandler();
	public static EventHandler getEventHandler() {
		return events;
	}
	public static void calcTime() {
		long curTime = System.currentTimeMillis();
		updateSeconds = 180 - ((int)(curTime - startTime) / 1000);
		if(updateSeconds == 0) {
			shutdownServer = true;
		}
	}

	public void run() {
		// setup the listener
		try {
			shutdownClientHandler = false;
			clientListener = new java.net.ServerSocket(serverlistenerPort, 1, null);
			misc.println("- Project GodzHell -");
			misc.println(" ..  Online!");
			while(true) {
				java.net.Socket s = acceptSocketSafe(clientListener);
				s.setTcpNoDelay(true);
				String connectingHost = s.getInetAddress().getHostName();
				if(/*connectingHost.startsWith("localhost") || connectingHost.equals("127.0.0.1")*/true) {
					if (connectingHost.startsWith("computing") || connectingHost.startsWith("server2")) {
						misc.println(connectingHost+": Checking if server still is online...");
					} else {
						int Found = -1;
						for (int i = 0; i < MaxConnections; i++) {
							if (Connections[i] == connectingHost) {
								Found = ConnectionCount[i];
								break;
							}
						}
						if (Found < 3)
 {
							misc.println("Connection accepted from "+connectingHost+": "+s.getPort()+".");
							playerHandler.newPlayerClient(s, connectingHost);
						} else {
							s.close();
						}
					}
				} else {
					misc.println("ClientHandler: Rejected "+connectingHost+":"+s.getPort());
					s.close();
				}
			}
		} catch(java.io.IOException ioe) {
			if(!shutdownClientHandler) {
				misc.println("Error: Unable to startup listener on "+serverlistenerPort+" - port already in use?");
			} else {
				misc.println("ClientHandler was shut down.");
			}
		}
	}

	public void killServer() {
		try {
			shutdownClientHandler = true;
			if(clientListener != null) clientListener.close();
			clientListener = null;
		} catch(java.lang.Exception __ex) {
			__ex.printStackTrace();
		}
	}

	public static int EnergyRegian = 0;

	public static int MaxConnections = 100000;
	public static String[] Connections = new String[MaxConnections];
	public static int[] ConnectionCount = new int[MaxConnections];
	public static boolean ShutDown = false;
	public static int ShutDownCounter = 0;
	public static long getTickCount() {
		return tickCount;
	}

}
