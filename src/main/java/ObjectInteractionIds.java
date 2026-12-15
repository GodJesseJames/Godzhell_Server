public final class ObjectInteractionIds {
    private ObjectInteractionIds() {
    }

    public static boolean isBankObject(int objectId) {
        switch (objectId) {
            case ObjectIDs.BANK_BOOTH:
            case ObjectIDs.BANK_BOOTH_2:
            case ObjectIDs.BANK_BOOTH_3:
            case ObjectIDs.BANK_BOOTH_4:
            case ObjectIDs.BANK_BOOTH_5:
            case ObjectIDs.BANK_BOOTH_6:
            case ObjectIDs.BANK_BOOTH_7:
            case ObjectIDs.BANK_BOOTH_8:
            case ObjectIDs.BANK_BOOTH_9:
            case ObjectIDs.BANK_BOOTH_10:
            case ObjectIDs.BANK_BOOTH_11:
            case ObjectIDs.BANK_BOOTH_12:
            case ObjectIDs.BANK_BOOTH_13:
            case ObjectIDs.BANK_BOOTH_14:
            case ObjectIDs.BANK_CHEST:
            case ObjectIDs.BANK_CHEST_2:
            case ObjectIDs.BANK_CHEST_3:
                return true;
            default:
                return false;
        }
    }
    public static boolean isObject(int objectId) {
        switch (objectId) {
            case 4128:
                return true;
        }
        return false;
    }
    public static boolean isThievingStall(int objectId) {
        switch (objectId) {
            case ObjectIDs.SILK_STALL_2:
            case ObjectIDs.BAKERS_STALL:
            case ObjectIDs.GEM_STALL_2:
            case ObjectIDs.FUR_STALL_2:
            case ObjectIDs.SPICE_STALL_2:
            case ObjectIDs.SILVER_STALL_2:
            case ObjectIDs.GENERAL_STALL:
            case ObjectIDs.MAGIC_STALL:
            case ObjectIDs.SCIMITAR_STALL:
            case ObjectIDs.TEA_STALL:
                return true;
            default:
                return false;
        }
    }

    public static boolean isSmeltingFurnace(int objectId) {
        return objectId == 11666 || objectId == 9390;
    }

    public static boolean isKnownInteraction(int objectId) {
        return isObject(objectId) ||isBankObject(objectId) || isThievingStall(objectId) || isSmeltingFurnace(objectId);
    }
}