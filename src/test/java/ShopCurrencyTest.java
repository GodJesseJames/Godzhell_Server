public final class ShopCurrencyTest {
    public static void main(String[] args) {
        testBronzeOnlyPayment();
        testSilverOnlyPayment();
        testMixedDenominationPayment();
        testInsufficientPayment();
        testUsesGoldBeforeLowerDenominations();
        testFormatsPriceInAllDenominations();
        testFormatsPriceAsTwoLines();
        testBronzeToSilverExchange();
        testSilverToGoldExchange();
        testExchangeKeepsRemainder();
        testInsufficientExchangeAmount();
    }

    private static void testBronzeOnlyPayment() {
        ShopCurrency.PaymentPlan payment = ShopCurrency.planPayment(0, 0, 10000, 1);
        assertPayment(payment, 0, 0, 10000, "10000 bronze pays one gold");
    }

    private static void testSilverOnlyPayment() {
        ShopCurrency.PaymentPlan payment = ShopCurrency.planPayment(0, 200, 0, 1);
        assertPayment(payment, 0, 200, 0, "200 silver pays one gold");
    }

    private static void testMixedDenominationPayment() {
        ShopCurrency.PaymentPlan payment = ShopCurrency.planPayment(0, 1, 9950, 1);
        assertPayment(payment, 0, 1, 9950, "silver and bronze can be combined");
    }

    private static void testInsufficientPayment() {
        ShopCurrency.PaymentPlan payment = ShopCurrency.planPayment(0, 49, 49, 1);
        if (payment != null) {
            throw new AssertionError("insufficient currency must not produce a payment");
        }
    }

    private static void testUsesGoldBeforeLowerDenominations() {
        ShopCurrency.PaymentPlan payment = ShopCurrency.planPayment(1, 200, 10000, 1);
        assertPayment(payment, 1, 0, 0, "gold is used before silver and bronze");
    }

    private static void testFormatsPriceInAllDenominations() {
        String price = ShopCurrency.formatPrice(1);
        if (!"1 gold coin (200 silver coins or 10000 bronze coins)".equals(price)) {
            throw new AssertionError("price should show the equivalent silver and bronze amounts");
        }
    }

    private static void testFormatsPriceAsTwoLines() {
        String[] lines = ShopCurrency.formatPriceLines(1);
        if (lines.length != 2 || !"1 gold coin".equals(lines[0])
                || !"(200 silver coins or 10000 bronze coins)".equals(lines[1])) {
            throw new AssertionError("price details should be split across two lines");
        }
        if (!(lines[0] + " " + lines[1]).equals(ShopCurrency.formatPrice(1))) {
            throw new AssertionError("two-line price should preserve the full formatted price");
        }
    }

    private static void testBronzeToSilverExchange() {
        ShopCurrency.ExchangePlan exchange = ShopCurrency.planExchange(ItemIDs.BRONZE_COIN, 100);
        assertExchange(exchange, ItemIDs.SILVER_COIN, 100, 2, "100 bronze coins exchange for 2 silver coins");
    }

    private static void testSilverToGoldExchange() {
        ShopCurrency.ExchangePlan exchange = ShopCurrency.planExchange(ItemIDs.SILVER_COIN, 200);
        assertExchange(exchange, ItemIDs.COINS, 200, 1, "200 silver coins exchange for 1 gold coin");
    }

    private static void testExchangeKeepsRemainder() {
        ShopCurrency.ExchangePlan exchange = ShopCurrency.planExchange(ItemIDs.BRONZE_COIN, 117);
        assertExchange(exchange, ItemIDs.SILVER_COIN, 100, 2, "only whole groups of 50 bronze coins exchange");
    }

    private static void testInsufficientExchangeAmount() {
        if (ShopCurrency.planExchange(ItemIDs.SILVER_COIN, 199) != null) {
            throw new AssertionError("fewer than 200 silver coins must not exchange");
        }
    }

    private static void assertExchange(ShopCurrency.ExchangePlan actual, int outputItemId,
                                       long inputCoins, long outputCoins, String message) {
        if (actual == null || actual.outputItemId != outputItemId || actual.inputCoins != inputCoins
                || actual.outputCoins != outputCoins) {
            throw new AssertionError(message);
        }
    }

    private static void assertPayment(ShopCurrency.PaymentPlan actual, long gold, long silver,
                                      long bronze, String message) {
        if (actual == null || actual.goldCoins != gold || actual.silverCoins != silver
                || actual.bronzeCoins != bronze) {
            throw new AssertionError(message);
        }
    }
}