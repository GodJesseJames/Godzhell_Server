final class ShopCurrency {
    private static final long BRONZE_PER_SILVER = 50;
    private static final long SILVER_PER_GOLD = 200;
    private static final long BRONZE_PER_GOLD = BRONZE_PER_SILVER * SILVER_PER_GOLD;

    private ShopCurrency() {
    }

    static PaymentPlan planPayment(long goldCoins, long silverCoins, long bronzeCoins, long goldPrice) {
        if (goldCoins < 0 || silverCoins < 0 || bronzeCoins < 0 || goldPrice < 0) {
            return null;
        }

        long remainingBronzeValue = goldPrice * BRONZE_PER_GOLD;
        long goldToRemove = Math.min(goldCoins, remainingBronzeValue / BRONZE_PER_GOLD);
        remainingBronzeValue -= goldToRemove * BRONZE_PER_GOLD;

        long silverToRemove = Math.min(silverCoins, remainingBronzeValue / BRONZE_PER_SILVER);
        remainingBronzeValue -= silverToRemove * BRONZE_PER_SILVER;

        long bronzeToRemove = Math.min(bronzeCoins, remainingBronzeValue);
        remainingBronzeValue -= bronzeToRemove;

        if (remainingBronzeValue > 0) {
            return null;
        }
        return new PaymentPlan(goldToRemove, silverToRemove, bronzeToRemove);
    }

    static String formatPrice(long goldPrice) {
        String[] priceLines = formatPriceLines(goldPrice);
        return priceLines[0] + " " + priceLines[1];
    }

    static String[] formatPriceLines(long goldPrice) {
        return new String[] {
                formatAmount(goldPrice, "gold coin"),
                "(" + formatAmount(goldPrice * SILVER_PER_GOLD, "silver coin") + " or "
                        + formatAmount(goldPrice * BRONZE_PER_GOLD, "bronze coin") + ")"
        };
    }

    static ExchangePlan planExchange(int inputItemId, long availableCoins) {
        if (availableCoins < 0) {
            return null;
        }

        int outputItemId;
        if (inputItemId == ItemIDs.BRONZE_COIN) {
            outputItemId = ItemIDs.SILVER_COIN;
        } else if (inputItemId == ItemIDs.SILVER_COIN) {
            outputItemId = ItemIDs.COINS;
        } else {
            return null;
        }

        long coinsPerOutput = coinsPerExchange(inputItemId);
        long outputCoins = availableCoins / coinsPerOutput;
        if (outputCoins == 0) {
            return null;
        }
        return new ExchangePlan(inputItemId, outputItemId, outputCoins * coinsPerOutput, outputCoins);
    }

    static long coinsPerExchange(int inputItemId) {
        if (inputItemId == ItemIDs.BRONZE_COIN) {
            return BRONZE_PER_SILVER;
        }
        if (inputItemId == ItemIDs.SILVER_COIN) {
            return SILVER_PER_GOLD;
        }
        return 0;
    }

    private static String formatAmount(long amount, String coinName) {
        return amount + " " + coinName + (amount == 1 ? "" : "s");
    }

    static final class PaymentPlan {
        final long goldCoins;
        final long silverCoins;
        final long bronzeCoins;

        private PaymentPlan(long goldCoins, long silverCoins, long bronzeCoins) {
            this.goldCoins = goldCoins;
            this.silverCoins = silverCoins;
            this.bronzeCoins = bronzeCoins;
        }
    }

    static final class ExchangePlan {
        final int inputItemId;
        final int outputItemId;
        final long inputCoins;
        final long outputCoins;

        private ExchangePlan(int inputItemId, int outputItemId, long inputCoins, long outputCoins) {
            this.inputItemId = inputItemId;
            this.outputItemId = outputItemId;
            this.inputCoins = inputCoins;
            this.outputCoins = outputCoins;
        }
    }
}