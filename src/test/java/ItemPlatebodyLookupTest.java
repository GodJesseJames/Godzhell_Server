import java.util.HashSet;
import java.util.Set;

public final class ItemPlatebodyLookupTest {
    public static void main(String[] args) {
        Set<Integer> legacyIds = new HashSet<>();
        for (int itemId : PlatebodyItem.toItemIds()) {
            legacyIds.add(itemId);
            if (!Item.PLATEBODY_IDS.contains(itemId) || !Item.isPlate(itemId)) {
                throw new AssertionError("Platebody lookup missed item " + itemId);
            }
        }

        Set<Integer> enumIds = new HashSet<>();
        for (PlatebodyItem item : PlatebodyItem.values()) {
            enumIds.add(item.getItemId());
        }
        if (!legacyIds.equals(enumIds)) {
            throw new AssertionError("Platebody enum does not match the legacy item list");
        }

        if (Item.isPlate(-1) || Item.PLATEBODY_IDS.contains(-1)) {
            throw new AssertionError("Platebody lookup accepted an unknown item");
        }

        try {
            Item.PLATEBODY_IDS.add(-1);
            throw new AssertionError("Platebody lookup set is mutable");
        } catch (UnsupportedOperationException expected) {
            // The lookup set must remain consistent with the source item list.
        }
    }
}