public class GroundItem {

    public int id;
    public int x, y, height;
    public long amount;
    public int uid;
    public int ownerIndex; // -1 = public
    public boolean visibleToAll;
    public boolean spawnedGlobal = false;
    public boolean respawns = false;
    public boolean isGlobal;
    public int ticks;
    public static int NEXT_UID = 1;
    public GroundItem(int id, int x, int y, int height, long amount, int ownerIndex) {
        this.id = id;
        this.x = x;
        this.y = y;
        this.height = height;
        this.amount = amount;
        this.ownerIndex = ownerIndex;
        this.visibleToAll = false;
        this.ticks = 0;

        this.uid = NEXT_UID++;
    }
    public GroundItem(int id, int x, int y,  long amount, int ownerIndex) {
        this.id = id;
        this.x = x;
        this.y = y;
        this.amount = amount;
        this.ownerIndex = ownerIndex;
        this.visibleToAll = false;
        this.ticks = 0;

        this.uid = NEXT_UID++;
    }
    public int getId(){
        return id;
    }
    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }
    public int getHeight(){
        return height;
    }
}