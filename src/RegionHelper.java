public class RegionHelper {

    private static final int REGION_SIZE = 64;

    /**
     * Converts world X/Y into a region ID.
     * Standard RS-style region grouping.
     */
    public static int getRegionId(int x, int y) {
        int regionX = x >> 3; // same as x / 64
        int regionY = y >> 3; // same as y / 64
        int regionId = (regionX / 8 << 8) + regionY / 8;
        return regionId;
    }

    /**
     * Optional: get region X coordinate
     */
    public static int getRegionX(int x) {
        return x >> 6;
    }

    /**
     * Optional: get region Y coordinate
     */
    public static int getRegionY(int y) {
        return y >> 6;
    }

    /**
     * Checks if two tiles are in same region
     */
    public static boolean sameRegion(int x1, int y1, int x2, int y2) {
        return getRegionId(x1, y1) == getRegionId(x2, y2);
    }

    /**
     * Debug helper (VERY useful while testing your system)
     */
    public static String debugRegion(int x, int y) {
        return "Region[" + getRegionX(x) + "," + getRegionY(y) + "] ID=" + getRegionId(x, y);
    }
}