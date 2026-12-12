public class FireObject {

    public static final int MAX_FIRES = 100000;

    // slot storage (matches your ObjectHandler style)
    public static final FireObject[] fires = new FireObject[MAX_FIRES];

    private int index;

    private final int id;

    private final int x;
    private final int y;
    private final int height;

    private int delay;
    private final int maxDelay;

    public FireObject(int index,
                      int id,
                      int x,
                      int y,
                      int height,
                      int maxDelay) {

        this.index = index;
        this.id = id;

        this.x = x;
        this.y = y;
        this.height = height;

        this.maxDelay = maxDelay;
        this.delay = 0;
    }

    /*
     * FIRE TICK UPDATE
     */
    public void incrementDelay() {
        this.delay++;
    }

    /*
     * GETTERS
     */

    public int getIndex() {
        return index;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public int getId() {
        return id;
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

    public int getDelay() {
        return delay;
    }

    public int getMaxDelay() {
        return maxDelay;
    }
}