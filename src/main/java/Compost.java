import java.util.Arrays;

public final class Compost {

    public static final int COMPOST = 6032;
    public static final int SUPER_COMPOST = 6034;
    public static final int ROTTEN_TOMATO = 2518;
    public static final int TOMATO = 1982;
    public static final int BUCKET = 1925;

    public static final int TYPE_NONE = 0;
    public static final int TYPE_COMPOST = 1;
    public static final int TYPE_SUPER_COMPOST = 2;
    public static final int TYPE_TOMATO = 3;

    private static final int[] COMPOST_ORGANIC = {
            6055, 1942, 1957, 1965, 5986, 5504, 5982, 249, 251, 253, 255, 257, 2998, 259,
            261, 263, 3000, 265, 2481, 267, 269, 1951, 753, 2126, 247, 239, 6018
    };
    private static final int[] SUPER_COMPOST_ORGANIC = {2114, 5978, 5980, 5982, 6004, 247, 6469};

    private final client player;
    private final BinState[] bins = new BinState[CompostBinLocations.values().length];

    public Compost(client player) {
        this.player = player;
        Arrays.setAll(bins, index -> new BinState());
    }

    public enum CompostBinLocations {
        NORTH_ARDOUGNE(0, 2661, 3375, 7808, 3),
        PHASMATYS(1, 3610, 3522, 7818, 1),
        FALADOR(2, 3056, 3312, 7808, 4),
        CATHERBY(3, 2804, 3464, 7808, 3);

        private final int compostIndex;
        private final int x;
        private final int y;
        private final int binObjectId;
        private final int objectFace;

        CompostBinLocations(int compostIndex, int x, int y, int binObjectId, int objectFace) {
            this.compostIndex = compostIndex;
            this.x = x;
            this.y = y;
            this.binObjectId = binObjectId;
            this.objectFace = objectFace;
        }

        public int getCompostIndex() {
            return compostIndex;
        }

        public int getBinObjectId() {
            return binObjectId;
        }

        public int getObjectFace() {
            return objectFace;
        }

        static CompostBinLocations forPosition(int x, int y, int z) {
            if (z != 0) {
                return null;
            }
            for (CompostBinLocations location : values()) {
                if (location.x == x && location.y == y) {
                    return location;
                }
            }
            return null;
        }

        static CompostBinLocations forObject(int objectId, int x, int y, int z) {
            CompostBinLocations location = forPosition(x, y, z);
            return location != null && isCompostObject(location, objectId) ? location : null;
        }
    }

    static int compostTypeForItem(int itemId) {
        if (contains(SUPER_COMPOST_ORGANIC, itemId)) {
            return TYPE_SUPER_COMPOST;
        }
        if (contains(COMPOST_ORGANIC, itemId)) {
            return TYPE_COMPOST;
        }
        return itemId == TOMATO ? TYPE_TOMATO : TYPE_NONE;
    }

    private static boolean contains(int[] items, int itemId) {
        for (int item : items) {
            if (item == itemId) {
                return true;
            }
        }
        return false;
    }

    public boolean handleItemOnObject(int itemId, int objectId, int x, int y) {
        CompostBinLocations location = CompostBinLocations.forObject(objectId, x, y, player.heightLevel);
        if (location == null) {
            return false;
        }

        int index = location.getCompostIndex();
        if (itemId == BUCKET) {
            retrieveCompost(index);
            return true;
        }

        int type = compostTypeForItem(itemId);
        if (type == TYPE_NONE) {
            player.sendMessage("You need to put organic items into the compost bin in order to make compost.");
            return true;
        }
        fillCompostBin(index, itemId, type);
        return true;
    }

    public boolean handleObjectClick(int objectId, int x, int y, int option) {
        CompostBinLocations location = CompostBinLocations.forObject(objectId, x, y, player.heightLevel);
        if (location == null) {
            return false;
        }

        int index = location.getCompostIndex();
        int base = location.getBinObjectId();
        if (objectId == base + 5) {
            openCompostBin(index);
            return true;
        }
        if (objectId == base + 2 || objectId == base + 4 || objectId == tomatoFullObjectId(base)) {
            closeCompostBin(index);
            return true;
        }
        if (objectId == tomatoRottenObjectId(base) || objectId == tomatoRottenFullObjectId(base)) {
            retrieveCompost(index);
            return true;
        }
        return false;
    }

    private static boolean isCompostObject(CompostBinLocations location, int objectId) {
        int base = location.getBinObjectId();
        return objectId == base || objectId == base + 1 || objectId == base + 2
                || objectId == base + 3 || objectId == base + 4 || objectId == base + 5
                || objectId == base + 6 || objectId == base + 7 || objectId == base + 8
                || objectId == base + 9 || objectId == tomatoObjectId(base)
                || objectId == tomatoFullObjectId(base) || objectId == tomatoRottenObjectId(base)
                || objectId == tomatoRottenFullObjectId(base)
                || objectId == 7836 || objectId == 7837 || objectId == 7838 || objectId == 7839;
    }

    private static int tomatoObjectId(int base) {
        return base == 7808 ? 7828 : 7832;
    }

    private static int tomatoFullObjectId(int base) {
        return base == 7808 ? 7829 : 7833;
    }

    private static int tomatoRottenObjectId(int base) {
        return base == 7808 ? 7830 : 7834;
    }

    private static int tomatoRottenFullObjectId(int base) {
        return base == 7808 ? 7831 : 7835;
    }

    private void fillCompostBin(final int index, final int itemId, final int type) {
        final BinState bin = bins[index];
        if (!bin.canAdd(type)) {
            player.sendMessage(bin.itemCount == 15
                    ? "The compost bin is full."
                    : "You can't mix different types of compost in the same bin.");
            return;
        }

        player.setTickable((container, ignored) -> {
            if ((container.getTicks() & 1) != 0) {
                return;
            }
            if (!player.playerHasItem(itemId, 1) || !bin.canAdd(type)) {
                container.stop();
                return;
            }
            player.deleteItem(itemId, 1);
            bin.add(type);
            player.startAnimation(832);
            updateCompostBin(index);
            if (bin.itemCount == 15) {
                player.sendMessage("The compost bin is now full.");
                container.stop();
            }
        });
    }

    private void closeCompostBin(final int index) {
        final BinState bin = bins[index];
        if (!bin.close(System.currentTimeMillis())) {
            player.sendMessage("The compost bin needs to be full before you close it.");
            return;
        }
        player.startAnimation(835);
        player.setTickable((container, ignored) -> {
            if (container.getTicks() >= 2) {
                player.sendMessage("You close the compost bin, and its contents start to rot.");
                updateCompostBin(index);
                container.stop();
            }
        });
    }

    private void openCompostBin(final int index) {
        BinState bin = bins[index];
        if (!bin.open(System.currentTimeMillis())) {
            player.sendMessage("The compost bin is still rotting. I should wait until it is complete.");
            return;
        }
        player.startAnimation(834);
        player.setTickable((container, ignored) -> {
            if (container.getTicks() >= 2) {
                updateCompostBin(index);
                container.stop();
            }
        });
    }

    private void retrieveCompost(final int index) {
        final BinState bin = bins[index];
        if (!bin.isMature() || bin.itemCount == 0) {
            player.sendMessage("The compost is not ready to collect yet.");
            return;
        }
        final int item = bin.getOutputItem();
        final boolean usesBucket = item != ROTTEN_TOMATO;
        int bucketSlot = -1;
        if (usesBucket) {
            bucketSlot = player.getItemSlot(BUCKET);
            if (bucketSlot < 0) {
                player.sendMessage("You might need some buckets to gather the compost.");
                return;
            }
            if (!player.deleteItem(BUCKET, bucketSlot, 1)) {
                return;
            }
        }
        if (!player.addItem(item, 1)) {
            if (usesBucket) {
                player.addItem(BUCKET, 1);
            }
            return;
        }

        double experience = item == COMPOST ? 4.5 : item == SUPER_COMPOST ? 8.5 : 8.5;
        player.addSkillXP(experience * player.expRate, Skill.FARMING.id);
        player.startAnimation(832);
        bin.take();
        updateCompostBin(index);
    }

    private void updateCompostBin(int index) {
        CompostBinLocations location = CompostBinLocations.values()[index];
        int objectId = bins[index].getObjectId(location.getBinObjectId());
        player.createNewTileObject(location.x, location.y, objectId, location.getObjectFace(), 10, true);
    }

    void regionChanged() {
        int playerX = player.absX == -1 ? player.teleportToX : player.getX();
        int playerY = player.absY == -1 ? player.teleportToY : player.getY();
        for (CompostBinLocations location : CompostBinLocations.values()) {
            if (player.heightLevel == 0 && Math.abs(playerX - location.x) <= 60
                    && Math.abs(playerY - location.y) <= 60) {
                updateCompostBin(location.getCompostIndex());
            }
        }
    }

    BinState getBinState(int index) {
        return bins[index];
    }

    void restoreBin(int index, int state, int itemCount, int type, long rottingStartedAt) {
        if (index >= 0 && index < bins.length) {
            bins[index].restore(state, itemCount, type, rottingStartedAt);
        }
    }

    static final class BinState {
        private int compostState;
        private int itemCount;
        private int contentType;
        private long rottingStartedAt;

        boolean canAdd(int type) {
            return type >= TYPE_COMPOST && type <= TYPE_TOMATO
                    && itemCount < 15 && isFillingState()
                    && (contentType == TYPE_NONE || contentType == type);
        }

        private boolean isFillingState() {
            if (itemCount == 0) {
                return compostState == 0 && contentType == TYPE_NONE;
            }
            int increment = contentType == TYPE_COMPOST ? 2
                    : contentType == TYPE_SUPER_COMPOST ? 17 : contentType == TYPE_TOMATO ? 77 : 0;
            return increment != 0 && compostState == itemCount * increment;
        }

        boolean add(int type) {
            if (!canAdd(type)) {
                return false;
            }
            contentType = type;
            itemCount++;
            compostState = itemCount * (type == TYPE_COMPOST ? 2 : type == TYPE_SUPER_COMPOST ? 17 : 77);
            return true;
        }

        boolean close(long now) {
            if (itemCount != 15 || !isFillingState() || contentType == TYPE_NONE) {
                return false;
            }
            compostState = contentType * 100;
            rottingStartedAt = now;
            return true;
        }

        boolean open(long now) {
            long waitMillis = contentType == TYPE_SUPER_COMPOST ? 90L * 60_000 : 45L * 60_000;
            if (contentType == TYPE_NONE || compostState != contentType * 100
                    || now - rottingStartedAt < waitMillis) {
                return false;
            }
            compostState += 50;
            return true;
        }

        boolean isMature() {
            return contentType != TYPE_NONE && compostState == contentType * 100 + 50;
        }

        int getOutputItem() {
            return contentType == TYPE_COMPOST ? COMPOST
                    : contentType == TYPE_SUPER_COMPOST ? SUPER_COMPOST : ROTTEN_TOMATO;
        }

        void take() {
            if (!isMature() || itemCount <= 0) {
                return;
            }
            itemCount--;
            if (itemCount == 0) {
                compostState = 0;
                contentType = TYPE_NONE;
                rottingStartedAt = 0;
            }
        }

        int getObjectId(int base) {
            if (compostState == 0) {
                return base;
            }
            if (compostState == contentType * 100) {
                return base + 5;
            }
            if (isMature()) {
                if (contentType == TYPE_TOMATO) {
                    return itemCount == 15 ? tomatoRottenFullObjectId(base) : tomatoRottenObjectId(base);
                }
                int offset = contentType == TYPE_COMPOST ? 6 : 8;
                return base + offset + (itemCount == 15 ? 1 : 0);
            }
            if (contentType == TYPE_TOMATO) {
                return itemCount == 15 ? tomatoFullObjectId(base) : tomatoObjectId(base);
            }
            int offset = contentType == TYPE_COMPOST ? 1 : 3;
            return base + offset + (itemCount == 15 ? 1 : 0);
        }

        int getState() {
            return compostState;
        }

        int getItemCount() {
            return itemCount;
        }

        int getContentType() {
            return contentType;
        }

        long getRottingStartedAt() {
            return rottingStartedAt;
        }

        boolean isEmpty() {
            return compostState == 0 && itemCount == 0 && contentType == TYPE_NONE;
        }

        void restore(int state, int count, int type, long timer) {
            if (count < 0 || count > 15 || type < TYPE_NONE || type > TYPE_TOMATO
                    || (count == 0 && (state != 0 || type != TYPE_NONE))
                    || (count > 0 && type == TYPE_NONE)) {
                return;
            }
            compostState = state;
            itemCount = count;
            contentType = type;
            rottingStartedAt = timer;
        }
    }
}