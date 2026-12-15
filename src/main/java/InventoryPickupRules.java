final class InventoryPickupRules {
    private InventoryPickupRules() {
    }

    static boolean hasSpace(int freeSlots) {
        return freeSlots > 0;
    }
}