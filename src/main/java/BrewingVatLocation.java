public enum BrewingVatLocation {

    Keldagrim("Keldagrim", 7494, 7431,
            new Position(2917, 10194, 1), new Position(2917, 10193, 1), BrewingConstants.Keldagrim_VARBIT),
    PORT_PHASMATYS("Port phasmatys", 24956, 20795,
            new Position(3679, 9961, 0), new Position(3679, 9960, 0), BrewingConstants.PORT_PHASMATYS_VARBIT);

    private final String name;
    private final int objectId;
    private final int barrelObjectId;
    private final Position position;
    private final Position barrelPosition;
    private final int varbitId;

    BrewingVatLocation(String name, int objectId, int barrelObjectId, Position position,
                       Position barrelPosition, int varbitId) {
        this.name = name;
        this.objectId = objectId;
        this.barrelObjectId = barrelObjectId;
        this.position = position;
        this.barrelPosition = barrelPosition;
        this.varbitId = varbitId;
    }

    public String getName() {
        return name;
    }

    public int getObjectId() {
        return objectId;
    }

    public int getBarrelObjectId() {
        return barrelObjectId;
    }

    public Position getPosition() {
        return position;
    }

    public int getVarbitID() {
        return varbitId;
    }

    public boolean matches(int x, int y, int z) {
        return position.getX() == x && position.getY() == y && position.getZ() == z;
    }

    public boolean matchesObject(int objectId, int x, int y, int z) {
        return this.objectId == objectId && matches(x, y, z);
    }

    public boolean matchesBarrel(int objectId, int x, int y, int z) {
        return barrelObjectId == objectId && barrelPosition.getX() == x
                && barrelPosition.getY() == y && barrelPosition.getZ() == z;
    }

    public static BrewingVatLocation forObject(int objectId, int x, int y, int z) {
        BrewingVatLocation location = forPosition(x, y, z);
        return location != null && location.objectId == objectId ? location : null;
    }

    public static BrewingVatLocation forObjectId(int objectId) {
        for (BrewingVatLocation location : values()) {
            if (location.objectId == objectId) {
                return location;
            }
        }
        return null;
    }

    public static BrewingVatLocation forPosition(int x, int y, int z) {
        for (BrewingVatLocation location : values()) {
            if (location.matches(x, y, z)) {
                return location;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return name;
    }
}