import java.io.IOException;
import java.io.InputStream;

import org.jboss.netty.buffer.ChannelBuffer;

final class NettyInputStream extends InputStream {
	private final byte[] bytes;
	private int readPosition;
	private int writePosition;
	private int size;
	private boolean closed;

	NettyInputStream(int capacity) {
		if (capacity <= 0) {
			throw new IllegalArgumentException("Capacity must be positive.");
		}
		bytes = new byte[capacity];
	}

	synchronized boolean offer(ChannelBuffer incoming) {
		int readable = incoming.readableBytes();
		if (closed || readable > bytes.length - size) {
			closed = true;
			notifyAll();
			return false;
		}

		while (readable > 0) {
			int length = Math.min(readable, bytes.length - writePosition);
			incoming.readBytes(bytes, writePosition, length);
			writePosition = (writePosition + length) % bytes.length;
			size += length;
			readable -= length;
		}
		notifyAll();
		return true;
	}

	private void waitForData() throws IOException {
		while (size == 0 && !closed) {
			try {
				wait();
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				throw new IOException("Interrupted while waiting for client data.", e);
			}
		}
	}

	@Override
	public synchronized int read() throws IOException {
		waitForData();
		if (size == 0) {
			return -1;
		}
		int value = bytes[readPosition] & 0xFF;
		readPosition = (readPosition + 1) % bytes.length;
		size--;
		return value;
	}

	@Override
	public synchronized int read(byte[] destination, int offset, int length) throws IOException {
		if (destination == null) {
			throw new NullPointerException();
		}
		if (offset < 0 || length < 0 || length > destination.length - offset) {
			throw new IndexOutOfBoundsException();
		}
		if (length == 0) {
			return 0;
		}
		waitForData();
		if (size == 0) {
			return -1;
		}

		int count = Math.min(length, size);
		int firstPart = Math.min(count, bytes.length - readPosition);
		System.arraycopy(bytes, readPosition, destination, offset, firstPart);
		int secondPart = count - firstPart;
		if (secondPart > 0) {
			System.arraycopy(bytes, 0, destination, offset + firstPart, secondPart);
		}
		readPosition = (readPosition + count) % bytes.length;
		size -= count;
		return count;
	}

	@Override
	public synchronized int available() {
		return size;
	}

	@Override
	public synchronized void close() {
		closed = true;
		notifyAll();
	}
}