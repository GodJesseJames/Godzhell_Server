public final class PkPointShopPricesTest {
    public static void main(String[] args) {
        testCurrentShopItemsHavePricesInRange();
        testUnknownItemHasNoPrice();
    }

    private static void testCurrentShopItemsHavePricesInRange() {
        int[] itemIds = {
                11912, 11914, 11906, 11908, 11915, 11911, 11962, 11909, 11907, 11910,
                12012, 12011, 12010, 12008, 12006, 12007, 12013, 773, 11694, 11696, 11698, 11700
        };
        for (int itemId : itemIds) {
            int price = ShopAssistant.getPkPointShopPrice(itemId);
            if (price < 0 || price > 100) {
                throw new AssertionError("shop item " + itemId + " must have a price from 0 to 100");
            }
        }
    }

    private static void testUnknownItemHasNoPrice() {
        if (ShopAssistant.getPkPointShopPrice(1) != -1) {
            throw new AssertionError("items without a PK point price must be unavailable");
        }
    }
}