public class GameObject {

	private int index;

	private final int originalId;
	private int currentId;

	private final int x;
	private final int y;
	private final int height;

	private int face;
	private int type;

	private final boolean originalOpen;
	private boolean open;

	private int delay;

	public GameObject(int index,
					  int id,
					  int x,
					  int y,
					  int height,
					  int face,
					  int type,
					  boolean open) {

		this.index = index;

		this.originalId = id;
		this.currentId = id;

		this.x = x;
		this.y = y;
		this.height = height;

		this.face = face;
		this.type = type;

		this.originalOpen = open;
		this.open = open;
	}

	public int getIndex() {
		return index;
	}

	public int getId() {
		return currentId;
	}

	public int getX() {
		return x;
	}

	public int getY() {
		return y;
	}

	public int getHeight() {
		return height;
	}

	public boolean isOpen() {
		return open;
	}

	public boolean isOriginalOpen() {
		return originalOpen;
	}

	public void setOpen(boolean open) {
		this.open = open;
	}

	public int getDelay() {
		return delay;
	}

	public void setDelay(int delay) {
		this.delay = delay;
	}

	public int getFace() {
		return face;
	}
public void setFace(int face){
		this.face = face;
}
	public int getType() {
		return type;
	}
	public void setType(int type){
		this.type = type;
	}
}
