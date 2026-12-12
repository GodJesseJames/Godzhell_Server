
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.concurrent.Executors;

import org.jboss.netty.bootstrap.ServerBootstrap;
import org.jboss.netty.channel.Channel;
import org.jboss.netty.channel.ChannelPipeline;
import org.jboss.netty.channel.ChannelPipelineFactory;
import org.jboss.netty.channel.Channels;
import org.jboss.netty.channel.SimpleChannelUpstreamHandler;
import org.jboss.netty.channel.socket.nio.NioServerSocketChannelFactory;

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
		NPCCacheDefinition.unpackConfig();

		Region.load();
		server.getGlobalObjects().loadGlobalObjectFile();
		AnimationLength.startup();
		Doors.getSingleton().load();
		DoubleDoors.getSingleton().load();
		clientHandler = new server();
		playerHandler = new PlayerHandler();
        textHandler = new TextHandler();
		npcStatLoader.init();
		npcHandler = new NPCHandler();
		Region2.initializeConfiguredCopies(Region.getConfiguredRegionCopies());
		itemHandler = new ItemHandler();
		shopHandler = new ShopHandler();
                antilag = new antilag();
        		clickingMost = new clickingMost();
                itemspawnpoints = new itemspawnpoints();
                GraphicsHandler = new GraphicsHandler();
              		objectHandler = new ObjectHandler();
		npcDrops = new NPCDrops();
		VoiceChatServer.start();
		(new Thread(clientHandler, "Netty-Server")).start();			// launch server listener
		new GameThread(() -> {
			try {

			} catch (Exception e) {
				logger.error("An error occurred while starting the server.", e);
				e.printStackTrace();
				System.exit(1);
			}
		}).start();
	}

	public static server clientHandler = null;			// handles all the clients
	public static volatile Channel clientListener = null;
	public static boolean shutdownServer = false;		// set this to true in order to shut down and kill the server
	public static volatile boolean shutdownClientHandler;			// signals ClientHandler to shut down
	public static int serverlistenerPort = 59999; //59999=default

	public static PlayerHandler playerHandler = null;
	public static NPCHandler npcHandler = null;
        public static final NPCStatLoader npcStatLoader = new NPCStatLoader();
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
		ServerBootstrap bootstrap = null;
		try {
			shutdownClientHandler = false;
			bootstrap = new ServerBootstrap(new NioServerSocketChannelFactory(
					Executors.newCachedThreadPool(),
					Executors.newCachedThreadPool()));
			bootstrap.setOption("reuseAddress", true);
			bootstrap.setOption("backlog", 128);
			bootstrap.setOption("child.tcpNoDelay", true);
			bootstrap.setOption("child.keepAlive", true);
			bootstrap.setPipelineFactory(new ChannelPipelineFactory() {
				@Override
				public ChannelPipeline getPipeline() {
					return Channels.pipeline(new NettyClientHandler());
				}
			});

			clientListener = bootstrap.bind(new InetSocketAddress(serverlistenerPort));
			misc.println("- Project GodzHell -");
			misc.println(" ..  Online!");
			clientListener.getCloseFuture().awaitUninterruptibly();
		} catch (Exception e) {
			if (!shutdownClientHandler) {
				misc.println("Error: Unable to startup listener on " + serverlistenerPort + " - port already in use?");
				logger.error("Unable to start Netty listener.", e);
			} else {
				misc.println("ClientHandler was shut down.");
			}
		} finally {
			VoiceChatServer.shutdown();
			clientListener = null;
			if (bootstrap != null) {
				bootstrap.releaseExternalResources();
			}
		}
	}

	private static class NettyClientHandler extends SimpleChannelUpstreamHandler {
		private boolean handshakeReceived;
		private client player;

		@Override
		public void messageReceived(org.jboss.netty.channel.ChannelHandlerContext context,
				org.jboss.netty.channel.MessageEvent event) throws Exception {
			org.jboss.netty.buffer.ChannelBuffer data = (org.jboss.netty.buffer.ChannelBuffer) event.getMessage();
			if (!handshakeReceived) {
				if (!data.readable()) {
					return;
				}
				if (data.readUnsignedByte() != 14) {
					event.getChannel().close();
					return;
				}
				handshakeReceived = true;
				player = acceptClient(event.getChannel());
				if (player == null) {
					event.getChannel().close();
					return;
				}
			}

			if (data.readable() && !player.receiveData(data)) {
				event.getChannel().close();
			}
		}

		@Override
		public void channelClosed(org.jboss.netty.channel.ChannelHandlerContext context,
				org.jboss.netty.channel.ChannelStateEvent event) throws Exception {
			if (player != null) {
				player.connectionClosed();
			}
		}

		@Override
		public void exceptionCaught(org.jboss.netty.channel.ChannelHandlerContext context,
				org.jboss.netty.channel.ExceptionEvent event) {
			logger.warn("Netty client connection failed.", event.getCause());
			event.getChannel().close();
		}
	}

	private static client acceptClient(Channel channel) {
		SocketAddress remoteAddress = channel.getRemoteAddress();
		String connectingHost;
		if (remoteAddress instanceof InetSocketAddress) {
			InetSocketAddress remote = (InetSocketAddress) remoteAddress;
			connectingHost = remote.getAddress() == null
					? remote.getHostString()
					: remote.getAddress().getHostAddress();
		} else {
			connectingHost = String.valueOf(remoteAddress);
		}
		int connectionCount = -1;
		for (int i = 0; i < MaxConnections; i++) {
			if (connectingHost.equals(Connections[i])) {
				connectionCount = ConnectionCount[i];
				break;
			}
		}
		if (connectionCount >= 3 || playerHandler == null) {
			misc.println("ClientHandler: Rejected " + connectingHost);
			return null;
		}
		misc.println("Connection accepted from " + connectingHost + ".");
		return playerHandler.newPlayerClient(channel, connectingHost);
	}

	public void killServer() {
		shutdownListener();
	}

	public static void shutdownListener() {
		shutdownClientHandler = true;
		Channel listener = clientListener;
		clientListener = null;
		if (listener != null) {
			listener.close();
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
