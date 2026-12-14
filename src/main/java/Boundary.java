import java.awt.Point;
import java.util.Arrays;
import java.util.Objects;
import java.util.Optional;
/**
 *
 * @author Jason http://www.rune-Ghreborn.org/members/jason
 * @date Mar 2, 2014
 */
public class Boundary {

    public static final Boundary blastf = new Boundary(1934, 4955, 1958, 4975);
    public static final Boundary[] WEST_andMonastery = {
            new Boundary(3024, 3425, 3067, 3521),
            new Boundary(2944, 3394, 3024, 3520)
    };
    public static final Boundary PEST_CONTROL_MAIN_ISLAND = new Boundary(2630, 2633, 2680, 2683);
    public static final Boundary[] SKILLZ = {
            new Boundary(2666, 6413, 2690, 6435),
            new Boundary(2677, 6391, 2689, 6412)
    };

    int minX, minY, highX, highY;
    int height;

    public Point getRandomPointInArea() {
        int x = minX + misc.random(highX - minX);
        int y = minY + misc.random(highY - minY);
        return new Point(x, y);
    }

    /**
     *
     * @param minX The south-west x coordinate
     * @param minY The south-west y coordinate
     * @param highX The north-east x coordinate
     * @param highY The north-east y coordinate
     */
    public Boundary(int minX, int minY, int highX, int highY) {
        this.minX = minX;
        this.minY = minY;
        this.highX = highX;
        this.highY = highY;
    }

    /**
     *
     * @param minX	 	The south-west x coordinate
     * @param minY 		The south-west y coordinate
     * @param highX 	The north-east x coordinate
     * @param highY 	The north-east y coordinate
     * @param height	The height of the boundary
     */
    public Boundary(int minX, int minY, int highX, int highY, int height) {
        this.minX = minX;
        this.minY = minY;
        this.highX = highX;
        this.highY = highY;
        this.height = height;
    }

    public int getMinimumX() {
        return minX;
    }

    public int getMinimumY() {
        return minY;
    }

    public int getMaximumX() {
        return highX;
    }

    public int getMaximumY() {
        return highY;
    }

    /**
     *
     * @param player The player object
     * @param boundaries The array of com.Ghreborn.model.entity.Boundary objects
     * @return
     */
    public static boolean isIn(client player, Boundary... boundaries) {
        for(Boundary b : boundaries) {
            if (b.height > 0) {
                if (player.heightLevel != b.height) {
                    return false;
                }
            }
            if (player.absX >= b.minX && player.absX <= b.highX && player.absY >= b.minY && player.absY <= b.highY) {
                return true;
            }
        }
        return false;
    }

    public static boolean isIn1(client player, Boundary[] boundaries) {
        for(Boundary b : boundaries) {
            if (b.height > 0) {
                if (player.heightLevel != b.height) {
                    return false;
                }
            }
            if (player.absX >= b.minX && player.absX <= b.highX && player.absY >= b.minY && player.absY <= b.highY) {
                return true;
            }
        }
        return false;
    }

    public static boolean isIn2(client player, Boundary... boundaries) {
        for(Boundary b : boundaries) {
            if (player.absX >= b.minX && player.absX <= b.highX && player.absY >= b.minY && player.absY <= b.highY) {
                return true;
            }
        }
        return false;
    }

    public static boolean isIn(int x, int y, Boundary... boundaries) {
        for(Boundary b : boundaries) {
            if (x >= b.minX && x <= b.highX && y >= b.minY && y <= b.highY) {
                return true;
            }
        }
        return false;
    }

    /**
     *
     * @param player The player object
     * @param boundaries The boundary object
     * @return
     */
    public static boolean isIn(client player, Boundary boundaries) {
        if (boundaries.height > 0) {
            if (player.heightLevel != boundaries.height) {
                return false;
            }
        }
        return player.absX >= boundaries.minX && player.absX <= boundaries.highX
                && player.absY >= boundaries.minY && player.absY <= boundaries.highY;
    }


    public static boolean isInSameBoundary(client player1, client player2, Boundary[] boundaries) {
        Optional<Boundary> boundary1 = Arrays.asList(boundaries).stream().filter(b -> isIn(player1, b)).findFirst();
        Optional<Boundary> boundary2 = Arrays.asList(boundaries).stream().filter(b -> isIn(player2, b)).findFirst();
        if (!boundary1.isPresent() || !boundary2.isPresent()) {
            return false;
        }
        return Objects.equals(boundary1.get(), boundary2.get());
    }
    public static Boundary wc_home = new Boundary(2458, 3172, 2473, 3192);
    public static Boundary[] skillz = {
            new Boundary(3253, 3255, 3265, 3271),
            new Boundary(3253, 3272, 3265, 3296),
            new Boundary(3256, 3297, 3261, 3299),
            new Boundary(3262, 3297, 3265, 3298),
            new Boundary(3245, 3278, 3252, 3298),
            new Boundary(3253, 3297, 3255, 3299),
            new Boundary(3242, 3282, 3244, 3298)
    };
    public static Boundary[] edgeville = {
            new Boundary(3037, 3472, 3130, 3521),
            new Boundary(3071, 3456, 3110, 3471)
    };
    public static Boundary fight_eran = new Boundary(2581, 3151, 2606, 3172);
    public static Boundary arddy = new Boundary(2648, 3292, 2675, 3324);
}