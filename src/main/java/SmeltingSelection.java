public final class SmeltingSelection {
    public static final int MAKE_INTERFACE_ID = 19990;
    public static final int MAKE_INTERFACE_ITEMS_ID = 19997;
    public static final int MAKE_INTERFACE_QUANTITY_1_BUTTON_ID = 20001;
    public static final int MAKE_INTERFACE_QUANTITY_5_BUTTON_ID = 20002;
    public static final int MAKE_INTERFACE_QUANTITY_10_BUTTON_ID = 20003;
    public static final int MAKE_INTERFACE_QUANTITY_28_BUTTON_ID = 20004;
    public static final int MAKE_INTERFACE_CUSTOM_AMOUNT_BUTTON_ID = 20005;

    private static final int[] BAR_ITEM_IDS = {2349, 2351, 2353, 2355, 2357, 2359, 2361, 2363, 2893, 11968};

    private SmeltingSelection() {
    }

    public static int[] getBarItemIds() {
        return BAR_ITEM_IDS.clone();
    }

    public static int barTypeForItemId(int itemId) {
        switch (itemId) {
            case 2349: return 1;
            case 2351: return 2;
            case 2353: return 3;
            case 2359: return 4;
            case 2361: return 5;
            case 2363: return 6;
            case 2355: return 7;
            case 2357: return 8;
            case 2893: return 9;
            case 11968: return 10;
            default: return 0;
        }
    }

    public static boolean isValidItemSelection(int slot, int itemId) {
        return slot >= 0 && slot < BAR_ITEM_IDS.length && BAR_ITEM_IDS[slot] == itemId;
    }

    public static int quantityForMakeInterfaceButton(int componentId) {
        switch (componentId) {
            case MAKE_INTERFACE_QUANTITY_1_BUTTON_ID: return 1;
            case MAKE_INTERFACE_QUANTITY_5_BUTTON_ID: return 5;
            case MAKE_INTERFACE_QUANTITY_10_BUTTON_ID: return 10;
            case MAKE_INTERFACE_QUANTITY_28_BUTTON_ID: return 28;
            default: return 0;
        }
    }

    public static boolean isMakeInterfaceQuantityButton(int componentId) {
        return quantityForMakeInterfaceButton(componentId) > 0
                || componentId == MAKE_INTERFACE_CUSTOM_AMOUNT_BUTTON_ID;
    }

    public static int maxCraftable(long firstItemCount, int firstItemsPerBar,
                                   long secondItemCount, int secondItemsPerBar) {
        if (firstItemCount <= 0 || firstItemsPerBar <= 0) {
            return 0;
        }
        long count = firstItemCount / firstItemsPerBar;
        if (secondItemsPerBar > 0) {
            if (secondItemCount <= 0) {
                return 0;
            }
            count = Math.min(count, secondItemCount / secondItemsPerBar);
        }
        return (int) Math.min(count, Integer.MAX_VALUE);
    }

    public static int capRequestedQuantity(int requested, int available) {
        if (requested <= 0 || available <= 0) {
            return 0;
        }
        return Math.min(requested, available);
    }
}