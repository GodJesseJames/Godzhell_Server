public final class ShopStockRules {
    private ShopStockRules() {
    }

    public static boolean isStandardSlot(int slot, int standardItemCount) {
        return slot >= 0 && slot < standardItemCount;
    }

    public static boolean shouldClearItemId(int slot, int standardItemCount, long stockAmount) {
        return !isStandardSlot(slot, standardItemCount) && stockAmount <= 0;
    }
}