import java.math.BigInteger;
import java.util.ArrayDeque;

public class stream {

	public stream() {
	}

	public stream(byte abyte0[]) {
		buffer = abyte0;
		currentOffset = 0;
	}
	public void ensureCapacity(int len) {
		if ((currentOffset + len) >= buffer.length) {
			byte[] oldBuffer = buffer;
			int newLength = (buffer.length * 2);
			buffer = new byte[newLength];
			System.arraycopy(oldBuffer, 0, buffer, 0, oldBuffer.length);
			ensureCapacity(len);
		}
	}
	public void setPacketEncryption(Cryption encryption) {

		this.buffer = new byte[5000];
		this.packetEncryption = encryption;
	}
	public byte readSignedByteA() {
		ensureCapacity(1);
		return (byte)(buffer[currentOffset++] - 128);
	}

	public byte readSignedByteC() {
		ensureCapacity(1);
		return (byte) (-buffer[currentOffset++]);
	}

	public byte readSignedByteS() {
		ensureCapacity(1);
		return (byte) (128 - buffer[currentOffset++]);
	}

	public int readUnsignedByteA() {
		ensureCapacity(1);
		return buffer[currentOffset++] - 128 & 0xff;
	}

	public int readUnsignedByteC() {
		ensureCapacity(1);
		return -buffer[currentOffset++] & 0xff;
	}
	public byte[] decryptRSA(BigInteger d, BigInteger n) {
		int rsaLength = buffer[currentOffset++] & 0xff;
		byte[] rsaArray = new byte[rsaLength];
		for (int i = 0; i < rsaLength; i++) {
			rsaArray[i] = buffer[currentOffset++];
		}
		BigInteger m = new BigInteger(rsaArray).modPow(d, n);
		return m.toByteArray();
	}

	public int readUnsignedByteS() {
		ensureCapacity(1);
		return 128 - buffer[currentOffset++] & 0xff;
	}

	public void writeByteA(int i) {
		ensureCapacity(1);
		buffer[currentOffset++] = (byte) (i + 128);
	}

	public void writeByteS(int i) {
		ensureCapacity(1);
		buffer[currentOffset++] = (byte) (128 - i);
	}

	public void writeByteC(int i) {
		ensureCapacity(1);
		buffer[currentOffset++] = (byte) (-i);
	}

	public int readSignedWordBigEndian() {
		ensureCapacity(2);
		currentOffset += 2;
		int i = ((buffer[currentOffset - 1] & 0xff) << 8) + (buffer[currentOffset - 2] & 0xff);
		if (i > 32767) {
			i -= 0x10000;
		}
		return i;
	}

	public int readSignedWordA() {
		ensureCapacity(2);
		currentOffset += 2;
		int i = ((buffer[currentOffset - 2] & 0xff) << 8) + (buffer[currentOffset - 1] - 128 & 0xff);
		if (i > 32767) {
			i -= 0x10000;
		}
		return i;
	}

	public int readSignedWordBigEndianA() {
		ensureCapacity(2);
		currentOffset += 2;
		int i = ((buffer[currentOffset - 1] & 0xff) << 8) + (buffer[currentOffset - 2] - 128 & 0xff);
		if (i > 32767)
			i -= 0x10000;
		return i;
	}

	public int readUnsignedWordBigEndian() {
		ensureCapacity(2);
		currentOffset += 2;
		return ((buffer[currentOffset - 1] & 0xff) << 8) + (buffer[currentOffset - 2] & 0xff);
	}

	public int readUnsignedWordA() {
		ensureCapacity(2);
		currentOffset += 2;
		return ((buffer[currentOffset - 2] & 0xff) << 8) + (buffer[currentOffset - 1] - 128 & 0xff);
	}

	public int readUnsignedWordBigEndianA() {
		ensureCapacity(2);
		currentOffset += 2;
		return ((buffer[currentOffset - 1] & 0xff) << 8) + (buffer[currentOffset - 2] - 128 & 0xff);
	}

	public void writeWordBigEndianA(int i) {
		ensureCapacity(2);
		buffer[currentOffset++] = (byte) (i + 128);
		buffer[currentOffset++] = (byte) (i >> 8);
	}

	public void writeWordA(int i) {
		ensureCapacity(2);
		buffer[currentOffset++] = (byte) (i >> 8);
		buffer[currentOffset++] = (byte) (i + 128);
	}
	public void writeWordBigEndian_dup(int i) {
		buffer[currentOffset++] = (byte) i;
		buffer[currentOffset++] = (byte) (i >> 8);
	}

	public int readDWord_v1() {
		currentOffset += 4;
		return ((buffer[currentOffset - 2] & 0xff) << 24) + ((buffer[currentOffset - 1] & 0xff) << 16) + ((buffer[currentOffset - 4] & 0xff) << 8) + (buffer[currentOffset - 3] & 0xff);
	}

	public int readDWord_v2() {
		currentOffset += 4;
		return ((buffer[currentOffset - 3] & 0xff) << 24) + ((buffer[currentOffset - 4] & 0xff) << 16) + ((buffer[currentOffset - 1] & 0xff) << 8) + (buffer[currentOffset - 2] & 0xff);
	}

	public void writeDWord_v1(int i) {
		ensureCapacity(4);
		buffer[currentOffset++] = (byte) (i >> 8);
		buffer[currentOffset++] = (byte) i;
		buffer[currentOffset++] = (byte) (i >> 24);
		buffer[currentOffset++] = (byte) (i >> 16);
	}

	public void writeDWord_v2(int i) {
		ensureCapacity(4);
		buffer[currentOffset++] = (byte) (i >> 16);
		buffer[currentOffset++] = (byte) (i >> 24);
		buffer[currentOffset++] = (byte) i;
		buffer[currentOffset++] = (byte) (i >> 8);
	}

	public void writeWidgetQuantity(long amount) {
		if (amount < 0) {
			throw new IllegalArgumentException("Item quantity must be nonnegative");
		}
		if (amount <= 254) {
			writeByte((int) amount);
		} else {
			writeByte(0xff);
			if (amount <= 0xfffffffeL) {
				writeDWord_v2((int) amount);
			} else {
				writeDWord_v2(-1);
				writeQWord(amount);
			}
		}
	}

	public void writeGroundItemQuantity(long amount) {
		if (amount < 0) {
			throw new IllegalArgumentException("Item quantity must be nonnegative");
		}
		if (amount <= 65534) {
			writeWord((int) amount);
		} else {
			writeWord(0xffff);
			writeQWord(amount);
		}
	}

	public void readBytes_reverse(byte abyte0[], int i, int j) {
		for(int k = (j + i) - 1; k >= j; k--) {
			abyte0[k] = buffer[currentOffset++];

		}
	}

	public void writeBytes_reverse(byte abyte0[], int i, int j) {
		for(int k = (j + i) - 1; k >= j; k--)
			buffer[currentOffset++] = abyte0[k];

	}

	public void readBytes_reverseA(byte abyte0[], int i, int j) {
		for(int k = (j + i) - 1; k >= j; k--)
			abyte0[k] = (byte)(buffer[currentOffset++] - 128);

	}

	public void writeBytes_reverseA(byte abyte0[], int i, int j) {
		for(int k = (j + i) - 1; k >= j; k--)
			buffer[currentOffset++] = (byte)(abyte0[k] + 128);

	}

	public void createFrame(int id) {
		ensureCapacity(1);
		buffer[currentOffset++] = (byte)(id + packetEncryption.getNextKey());
	}

	private final ArrayDeque<Integer> frameStack = new ArrayDeque<>();

	public void createFrameVarSize(int id) {
		ensureCapacity(3);

		if (frameStack.size() >= 50) {
			throw new RuntimeException("Frame stack overflow (possible packet nesting bug)");
		}

		buffer[currentOffset++] = (byte)(id + packetEncryption.getNextKey());
		buffer[currentOffset++] = 0; // placeholder size

		frameStack.push(currentOffset);
	}
	public void createFrameVarSizeWord(int id) {
		ensureCapacity(3);

		buffer[currentOffset++] = (byte)(id + packetEncryption.getNextKey());

		// reserve 2 bytes
		buffer[currentOffset++] = 0;
		buffer[currentOffset++] = 0;

		frameStack.push(currentOffset);
	}

	public void endFrameVarSize() {
		if (frameStack.isEmpty()) {
			throw new RuntimeException("Frame stack underflow (mismatched frame calls)");
		}

		int start = frameStack.pop();
		writeFrameSize(currentOffset - start);
	}
	public void endFrameVarSizeWord() {
		if (frameStack.isEmpty()) {
			throw new RuntimeException("Frame stack underflow");
		}

		int start = frameStack.pop();
		int size = currentOffset - start;

		buffer[currentOffset - size - 2] = (byte)(size >> 8);
		buffer[currentOffset - size - 1] = (byte) size;
	}

	public void writeByte(int i) {
		ensureCapacity(1);
		buffer[currentOffset++] = (byte)i;
	}

	public void writeWord(int i) {
		ensureCapacity(2);
		buffer[currentOffset++] = (byte)(i >> 8);
		buffer[currentOffset++] = (byte)i;
	}

	public void writeWordBigEndian(int i) {
		ensureCapacity(2);
		buffer[currentOffset++] = (byte)i;
		buffer[currentOffset++] = (byte)(i >> 8);
	}

	public void write3Byte(int i) {
		ensureCapacity(3);
		buffer[currentOffset++] = (byte)(i >> 16);
		buffer[currentOffset++] = (byte)(i >> 8);
		buffer[currentOffset++] = (byte)i;
	}

	public void writeDWord(int i) {
		ensureCapacity(4);
		buffer[currentOffset++] = (byte)(i >> 24);
		buffer[currentOffset++] = (byte)(i >> 16);
		buffer[currentOffset++] = (byte)(i >> 8);
		buffer[currentOffset++] = (byte)i;
	}

	public void writeDWordBigEndian(int i) {
		ensureCapacity(4);
		buffer[currentOffset++] = (byte)i;
		buffer[currentOffset++] = (byte)(i >> 8);
		buffer[currentOffset++] = (byte)(i >> 16);
		buffer[currentOffset++] = (byte)(i >> 24);
	}

	public void writeQWord(long l) {
		ensureCapacity(8);
		buffer[currentOffset++] = (byte)(int)(l >> 56);
		buffer[currentOffset++] = (byte)(int)(l >> 48);
		buffer[currentOffset++] = (byte)(int)(l >> 40);
		buffer[currentOffset++] = (byte)(int)(l >> 32);
		buffer[currentOffset++] = (byte)(int)(l >> 24);
		buffer[currentOffset++] = (byte)(int)(l >> 16);
		buffer[currentOffset++] = (byte)(int)(l >> 8);
		buffer[currentOffset++] = (byte)(int)l;
	}

	public void writeString(java.lang.String s) {
		ensureCapacity(s.length());
		s.getBytes(0, s.length(), buffer, currentOffset);
		currentOffset += s.length();
		buffer[currentOffset++] = 10;
	}

	public void writeBytes(byte abyte0[], int i, int j) {
		ensureCapacity(i);
		for(int k = j; k < j + i; k++)
			buffer[currentOffset++] = abyte0[k];

	}

	public void writeFrameSize(int i) {
		buffer[currentOffset - i - 1] = (byte)i;
	}

	public void writeFrameSizeWord(int i) {
		ensureCapacity(2);
		buffer[currentOffset - i - 2] = (byte)(i >> 8);
		buffer[currentOffset - i - 1] = (byte)i;
	}

	public int readUnsignedByte() {
		ensureCapacity(1);
		return buffer[currentOffset++] & 0xff;
	}

	public byte readSignedByte() {
		ensureCapacity(1);
		return buffer[currentOffset++];
	}

	public int readUnsignedWord() {
		ensureCapacity(2);
		currentOffset += 2;
		return ((buffer[currentOffset - 2] & 0xff) << 8) + (buffer[currentOffset - 1] & 0xff);
	}

	public int readSignedWord() {
		ensureCapacity(2);
		currentOffset += 2;
		int i = ((buffer[currentOffset - 2] & 0xff) << 8) + (buffer[currentOffset - 1] & 0xff);
		if(i > 32767) {
			i -= 0x10000;
		}
		return i;
	}

	public int readDWord() {
		ensureCapacity(4);
		currentOffset += 4;
		return ((buffer[currentOffset - 4] & 0xff) << 24) + ((buffer[currentOffset - 3] & 0xff) << 16) + ((buffer[currentOffset - 2] & 0xff) << 8) + (buffer[currentOffset - 1] & 0xff);
	}

	public long readQWord() {
		long l = (long)readDWord() & 0xffffffffL;
		long l1 = (long)readDWord() & 0xffffffffL;
		return (l << 32) + l1;
	}
	public long readQWord2() {
		ensureCapacity(8);
		currentOffset += 8;
		return (((buffer[currentOffset - 8] & 0xff) << 56) + ((buffer[currentOffset - 7] & 0xff) << 48) + ((buffer[currentOffset - 6] & 0xff) << 40) + ((buffer[currentOffset - 5] & 0xff) << 32) + ((buffer[currentOffset - 4] & 0xff) << 24) + ((buffer[currentOffset - 3] & 0xff) << 16) + ((buffer[currentOffset - 2] & 0xff) << 8) + (buffer[currentOffset - 1] & 0xff));
	}
	public int method413() {
		ensureCapacity(4);
		this.currentOffset += 4;
		return ((this.buffer[this.currentOffset - 4] & 255) << 24) + ((this.buffer[this.currentOffset - 3] & 255) << 16) + ((this.buffer[this.currentOffset - 2] & 255) << 8) + (this.buffer[this.currentOffset - 1] & 255);
	}
	public String method415() {
		int var1 = this.currentOffset;

		while(this.buffer[this.currentOffset++] != 10) {
			;
		}

		return new String(this.buffer, var1, this.currentOffset - var1 - 1);
	}
	public java.lang.String readString() {
		int i = currentOffset;
		while(buffer[currentOffset++] != 10) ;
		return new String(buffer, i, currentOffset - i - 1);
	}

	public void readBytes(byte abyte0[], int i, int j) {
		ensureCapacity(i);
		for(int k = j; k < j + i; k++)
			abyte0[k] = buffer[currentOffset++];

	}

	public void initBitAccess() {
		bitPosition = currentOffset * 8;
	}

	public void writeBits(int numBits, int value) {
		int bytePos = bitPosition >> 3;
		int bitOffset = 8 - (bitPosition & 7);
		bitPosition += numBits;

		for(; numBits > bitOffset; bitOffset = 8) {
			buffer[bytePos] &= ~ bitMaskOut[bitOffset];		// mask out the desired area
			buffer[bytePos++] |= (value >> (numBits-bitOffset)) & bitMaskOut[bitOffset];

			numBits -= bitOffset;
		}
		if(numBits == bitOffset) {
			buffer[bytePos] &= ~ bitMaskOut[bitOffset];
			buffer[bytePos] |= value & bitMaskOut[bitOffset];
		} else {
			buffer[bytePos] &= ~ (bitMaskOut[numBits]<<(bitOffset - numBits));
			buffer[bytePos] |= (value&bitMaskOut[numBits]) << (bitOffset - numBits);
		}
	}

	public void finishBitAccess() {
		currentOffset = (bitPosition + 7) / 8;
	}
	public void writeUnsignedWord(int i) {
		ensureCapacity(2);
		buffer[currentOffset++] = (byte) (i >> 8);
		buffer[currentOffset++] = (byte) i;
	}
	public byte buffer[] = null;
	public int currentOffset = 0;
	public int bitPosition = 0;

	public static int bitMaskOut[] = new int[32];
	static {
		for(int i = 0; i < 32; i++)
			bitMaskOut[i] = (1 << i) - 1;
	}

	public Cryption packetEncryption = null;

}
