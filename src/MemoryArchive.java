public class MemoryArchive {

	private ByteStream cache;
	private ByteStream index;
	private static final int INDEX_DATA_CHUNK_SIZE = 12;

	public MemoryArchive(ByteStream cache, ByteStream index)
	{
		this.cache = cache;
		this.index = index;
	}

	public byte[] get(int dataIndex) {

		try {

			int offset = dataIndex * INDEX_DATA_CHUNK_SIZE;

			if (offset < 0
					|| offset + INDEX_DATA_CHUNK_SIZE > index.length()) {
				return null;
			}

			index.setOffset(offset);

			long fileOffset = index.getLong();
			int fileSize = index.getInt();

			if (fileOffset < 0
					|| fileSize <= 0
					|| fileOffset + fileSize > cache.length()) {
				return null;
			}

			cache.setOffset((int) fileOffset);

			return cache.read(fileSize);

		} catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	public int contentSize()
	{
		return index.length() / 12;
	}

}




