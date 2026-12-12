import java.util.Arrays;

/**
 * The rights of a player determines their authority. Every right can be viewed
 * with a name and a value. The value is used to separate each right from one another.
 *
 * @author Jason
 * @date January 22, 2015, 5:23:49 PM
 */
public enum Rights {
    PLAYER(0),
    MODERATOR(1, PLAYER),
    ADMINISTRATOR(2, MODERATOR),
    IRONMAN(3),
    ULTIMATE_IRONMAN(4),
    HARDCORE_IRONMAN(5);

    /**
     * The level of rights that define this
     */
    private final int right;

    /**
     * The right or rights inherited by this right
     */
    private final Rights[] inherited;

    /**
     * Creates a new right with a value to differentiate it between the others
     * @param right			the right required
     * @param inherited		the right or rights inherited with this level of right
     */
    private Rights(int right, Rights... inherited) {
        this.right = right;
        this.inherited = inherited;
    }

    /**
     * The rights of this enumeration
     * @return	the rights
     */
    public int getValue() {
        return right;
    }

    /**
     * Determines if this level of rights inherited another level of rights
     * @param rights	the level of rights we're looking to determine is inherited
     * @return			{@code true} if the rights are inherited, otherwise {@code false}
     */
    public boolean inherits(Rights rights) {
        if (this == rights) {
            return true;
        }

        for (Rights r : inherited) {
            if (r == rights || r.inherits(rights)) {
                return true;
            }
        }

        return false;
    }
    /**
     * Determines if the player has rights equal to that of {@linkplain PLAYER}.
     * @return	true if they are of type player
     */
    public boolean isPlayer() {
        return equals(PLAYER);
    }

    /**
     * Determines if the players rights equal that of {@linkplain MODERATOR}
     * @return	true if they are of type moderator
     */
    public boolean isModerator() {
        return equals(MODERATOR);
    }

    /**
     * Determines if the players rights equal that of {@linkplain ADMINISTRATOR}
     * @return	true if they are of type administrator
     */
    public boolean isAdministrator() {
        return equals(ADMINISTRATOR);
    }

    /**
     *
     * @return true if they are of type ironman
     */
    public boolean isIronman() {
        return equals(IRONMAN);
    }
    /**
     *
     * @return true if they are Ultimate Ironman
     */
    public boolean isUltimateIronman() {
        return equals(ULTIMATE_IRONMAN);
    }
    /**
     *
     * @return true if they are Hardcore Ironman
     */
    public boolean isHardcoreIronman() {
        return equals(HARDCORE_IRONMAN);
    }

    public boolean isIronmans(){
        return isIronman() || isUltimateIronman() || isHardcoreIronman();
    }
    /**
     * Determines if the players right equal that of {@link MODERATOR}, {@link ADMINISTRATOR},
     * and {@link ADMINISTRATOR}
     * @return	true if they are any of the predefined types
     */
    public boolean isStaff() {
        return   isModerator() || isAdministrator() ;
    }
    public boolean isUpperStaff() {
        return   isAdministrator() ;
    }
    /**
     * Determines if the players rights are in-between two values.
     * @param start	the lowest range
     * @param end	the highest range
     * @return		true if the rights are greater than the start and lower
     * than the end value.
     */
    public boolean isBetween(int start, int end) {
        if (start < 0 || end < 0 || start > end || start == end) {
            throw new IllegalStateException();
        }
        return right >= start && right <= end;
    }

    /**
     * Returns a {@link Rights} object for the value.
     * @param value	the right level
     * @return	the rights object
     */
    public static Rights get(int value) {
        return Arrays.asList(values()).stream().filter(element -> element.right == value).findFirst().orElse(PLAYER);
    }

    @Override
    public String toString() {
        return misc.capitalize(name().toLowerCase());
    }
}
