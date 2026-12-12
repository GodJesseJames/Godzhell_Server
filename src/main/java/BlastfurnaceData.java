/**
 * Made by DragonSmith aka Sgsrocks
 */

public enum BlastfurnaceData {
    TIN(2554, 438, 1,3.1),
    COPPER(2555, 436, 1, 3.1),
    IRON(2556, 440, 15, 12.5),
    SILVER(2560, 442, 20,13.6),
    STEEL(-1, -1, 30, 17.5),
    GOLD(2561, 444, 40,22.5),
    MITHRIL(2557, 447, 50,30),
    ADAMANTITE(2558, 449, 50,37.5),
    RUNITE(2559, 451, 85, 50),
    COAL(2562, 453, 30, 0),
    Bronze(-1, -1, 1, 6.2);
    private final int npcId;
    private final int itemId;
    private final int level;
    private final double xp;

    BlastfurnaceData(int npcId, int itemId, int level, double xp){
        this.npcId = npcId;
        this.itemId = itemId;
        this.level = level;
        this.xp = xp;
    }

    public int getNpcId() {
        return npcId;
    }

    public int getItemId() {
        return itemId;
    }

    public int getLevel() {
        return level;
    }

    public double getXp() {
        return xp;
    }
}
