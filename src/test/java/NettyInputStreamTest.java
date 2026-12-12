import java.io.IOException;
import java.util.Arrays;

import org.jboss.netty.buffer.ChannelBuffers;

public class NettyInputStreamTest {
	public static void main(String[] args) throws Exception {
		testWraparoundAndPartialReads();
		testOverflowClosesInput();
		testCloseWakesBlockedReader();
	}

	private static void testWraparoundAndPartialReads() throws IOException {
		NettyInputStream input = new NettyInputStream(5);
		assertTrue(input.offer(ChannelBuffers.wrappedBuffer(new byte[] {1, 2, 3, 4})), "initial input accepted");

		byte[] firstRead = new byte[3];
		assertEquals(3, input.read(firstRead), "partial read length");
		assertArrayEquals(new byte[] {1, 2, 3}, firstRead, "partial read contents");
		assertEquals(1, input.available(), "remaining byte count");

		assertTrue(input.offer(ChannelBuffers.wrappedBuffer(new byte[] {5, 6, 7, 8})), "wrapped input accepted");
		byte[] wrappedRead = new byte[5];
		assertEquals(5, input.read(wrappedRead), "wrapped read length");
		assertArrayEquals(new byte[] {4, 5, 6, 7, 8}, wrappedRead, "wrapped read contents");

		input.close();
		assertEquals(-1, input.read(), "closed stream EOF");
	}

	private static void testOverflowClosesInput() throws IOException {
		NettyInputStream input = new NettyInputStream(3);
		assertTrue(input.offer(ChannelBuffers.wrappedBuffer(new byte[] {10, 11, 12})), "full input accepted");
		assertTrue(!input.offer(ChannelBuffers.wrappedBuffer(new byte[] {13})), "overflow rejected");

		byte[] buffered = new byte[3];
		assertEquals(3, input.read(buffered), "buffered bytes retained after overflow");
		assertArrayEquals(new byte[] {10, 11, 12}, buffered, "buffered bytes preserved");
		assertEquals(-1, input.read(), "overflow closes stream");
	}

	private static void testCloseWakesBlockedReader() throws Exception {
		final NettyInputStream input = new NettyInputStream(4);
		final int[] result = new int[1];
		Thread reader = new Thread(new Runnable() {
			@Override
			public void run() {
				try {
					result[0] = input.read();
				} catch (IOException e) {
					throw new AssertionError(e);
				}
			}
		});
		reader.start();
		long timeout = System.currentTimeMillis() + 1000;
		while (reader.getState() != Thread.State.WAITING && System.currentTimeMillis() < timeout) {
			Thread.yield();
		}
		assertTrue(reader.getState() == Thread.State.WAITING, "reader blocks while input is empty");
		input.close();
		reader.join(1000);
		assertTrue(!reader.isAlive(), "close wakes blocked reader");
		assertEquals(-1, result[0], "blocked reader receives EOF");
	}

	private static void assertArrayEquals(byte[] expected, byte[] actual, String message) {
		if (!Arrays.equals(expected, actual)) {
			throw new AssertionError(message + ": expected " + Arrays.toString(expected)
					+ " but got " + Arrays.toString(actual));
		}
	}

	private static void assertEquals(int expected, int actual, String message) {
		if (expected != actual) {
			throw new AssertionError(message + ": expected " + expected + " but got " + actual);
		}
	}

	private static void assertTrue(boolean condition, String message) {
		if (!condition) {
			throw new AssertionError(message);
		}
	}
}