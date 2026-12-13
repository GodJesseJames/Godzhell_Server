import lombok.SneakyThrows;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.StringJoiner;
import java.util.concurrent.Future;
import java.util.function.Consumer;

public final class GameThread extends Thread {

    public static final String THREAD_NAME = "GameThread";
    public static final int PRIORITY = 9;
    private static final Logger logger = LoggerFactory.getLogger(GameThread.class);
    private final List<Consumer<GameThread>> tickables = new ArrayList<>();
    private final Runnable startup;
    private long totalCycleTime = 0;

    public GameThread(Runnable startup) {
        setName(THREAD_NAME);
        setPriority(PRIORITY);
        this.startup = startup;
        setTickables();
    }
    private void setTickables() {
        tickables.add(i -> ItemHandler.process());
        tickables.add(i -> server.npcHandler.process());
        tickables.add(i -> DwarfMultiCannon.checkNPCDistance());
        tickables.add(i -> server.playerHandler.process());
        tickables.add(i -> server.shopHandler.process());
        tickables.add(i -> server.itemspawnpoints.process());
        tickables.add(i -> server.antilag.process());
        tickables.add(i -> server.objectHandler.process());
        tickables.add(i -> server.globalObjects.pulse());
        tickables.add(i -> server.getEventHandler().process());
        tickables.add(i -> CycleEventHandler.getSingleton().process());
        tickables.add(i -> server.objectHandler.firemaking_process());
        tickables.add(i -> BlastFurnace.processtick());
    }
    @SneakyThrows
    private void tick() {
        for (Consumer<GameThread> tickable : tickables) {
            try {
                tickable.accept(this);
            } catch (Exception e) {
                logger.error("Error caught in GameThread, should be caught up the chain and handled.", e);
//                e.printStackTrace();
            }
        }

        // Report
        if (server.cycleTime % 50 == 0) {
            StringJoiner joiner = new StringJoiner(", ");
            long totalMemory = Runtime.getRuntime().totalMemory();
            long usedMemory = totalMemory - Runtime.getRuntime().freeMemory();
            joiner.add("memory=" + misc.formatMemory(usedMemory) + "/" + misc.formatMemory(totalMemory));

            logger.info("Status [" + joiner.toString() + "]");
        }
    }
    @Override
    public void run() {
        startup.run();
        while (!Thread.interrupted()) {
            long time = System.currentTimeMillis();
            try {
                tick();
            } catch (Exception e) {
                logger.error("An error occurred while running the game thread tickables.", e);
                e.printStackTrace();
            }
            long pastTime = System.currentTimeMillis() - time;
            totalCycleTime += pastTime;
            if (pastTime < 600) {
                try {
                    Thread.sleep(600 - pastTime);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            } else {
//                logger.error("Game thread took " + Misc.insertCommas(pastTime + "") + "ms to process!");
            }
        }
    }
}