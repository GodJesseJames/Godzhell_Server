import java.lang.reflect.Field;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class PlayerHandlerThreadSafetyTest {
    public static void main(String[] args) throws Exception {
        testRegistryReadersUseSlotLock();
    }

    private static void testRegistryReadersUseSlotLock() throws Exception {
        Field lockField = PlayerHandler.class.getDeclaredField("SLOT_LOCK");
        lockField.setAccessible(true);
        Object slotLock = lockField.get(null);

        assertBlocksOnSlotLock(slotLock, "updatePlayerNames", new Runnable() {
            @Override
            public void run() {
                PlayerHandler.updatePlayerNames();
            }
        });
        assertBlocksOnSlotLock(slotLock, "isPlayerOn", new Runnable() {
            @Override
            public void run() {
                PlayerHandler.isPlayerOn("thread-safety-test");
            }
        });
        assertBlocksOnSlotLock(slotLock, "getPlayerID", new Runnable() {
            @Override
            public void run() {
                PlayerHandler.getPlayerID("thread-safety-test");
            }
        });
    }

    private static void assertBlocksOnSlotLock(Object slotLock, String operation, Runnable action)
            throws Exception {
        final CountDownLatch started = new CountDownLatch(1);
        final CountDownLatch completed = new CountDownLatch(1);
        final AtomicReference<Throwable> failure = new AtomicReference<>();
        Thread worker = new Thread(new Runnable() {
            @Override
            public void run() {
                started.countDown();
                try {
                    action.run();
                } catch (Throwable t) {
                    failure.set(t);
                } finally {
                    completed.countDown();
                }
            }
        }, "PlayerHandler-test-" + operation);

        synchronized (slotLock) {
            worker.start();
            assertTrue(started.await(1, TimeUnit.SECONDS), operation + " worker started");
            long deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(1);
            while (completed.getCount() != 0
                    && worker.getState() != Thread.State.BLOCKED
                    && System.nanoTime() < deadline) {
                Thread.yield();
            }
            assertTrue(worker.getState() == Thread.State.BLOCKED, operation + " waits for slot lock");
        }

        worker.join(1000);
        assertTrue(!worker.isAlive(), operation + " worker completed");
        if (failure.get() != null) {
            throw new AssertionError(operation + " failed", failure.get());
        }
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}