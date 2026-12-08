final class FruitTreeHarvestRules {

    static final int FRUIT_CAPACITY = 6;
    static final long REGROWTH_MILLIS = 40L * 60L * 1000L;

    private FruitTreeHarvestRules() {
    }

    static boolean isMature(int stage, int maximumStage) {
        return stage >= maximumStage;
    }

    static boolean canPick(int stage, int maximumStage, int harvested) {
        return isMature(stage, maximumStage) && harvested < FRUIT_CAPACITY;
    }

    static int nextHarvestedCount(int harvested) {
        return Math.min(FRUIT_CAPACITY, Math.max(0, harvested) + 1);
    }

    static int visibleState(int stage, int maximumStage, int startingState, int limitState, int harvested) {
        int boundedMaximum = Math.max(0, maximumStage);
        int boundedStage = Math.max(0, Math.min(stage, boundedMaximum));
        int boundedHarvested = Math.max(0, Math.min(harvested, FRUIT_CAPACITY));
        int matureState = startingState + boundedMaximum;
        int boundedLimitState = Math.min(matureState, Math.max(startingState, limitState));
        if (boundedStage < boundedMaximum) {
            return startingState + boundedStage;
        }
        return Math.max(boundedLimitState, matureState - boundedHarvested);
    }

    static boolean shouldRegrow(int stage, int maximumStage, int harvested, long lastHarvest, long now) {
        return isMature(stage, maximumStage)
                && harvested >= FRUIT_CAPACITY
                && now - lastHarvest >= REGROWTH_MILLIS;
    }
}