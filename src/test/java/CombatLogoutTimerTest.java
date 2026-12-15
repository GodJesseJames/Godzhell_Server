public final class CombatLogoutTimerTest {
    public static void main(String[] args) {
        logoutIsBlockedForTenSecondsAfterCombat();
        newCombatRefreshesTheLogoutDelay();
    }

    private static void logoutIsBlockedForTenSecondsAfterCombat() {
        long[] now = {0};
        CombatLogoutTimer timer = new CombatLogoutTimer(() -> now[0]);

        assertFalse(timer.isBlocked(), "logout is allowed before combat");

        timer.markCombat();
        assertTrue(timer.isBlocked(), "logout is blocked after combat");

        now[0] += CombatLogoutTimer.LOGOUT_DELAY_NANOS - 1;
        assertTrue(timer.isBlocked(), "logout remains blocked just before ten seconds");

        now[0]++;
        assertFalse(timer.isBlocked(), "logout is allowed after ten seconds out of combat");
    }

    private static void newCombatRefreshesTheLogoutDelay() {
        long[] now = {0};
        CombatLogoutTimer timer = new CombatLogoutTimer(() -> now[0]);

        timer.markCombat();
        now[0] += CombatLogoutTimer.LOGOUT_DELAY_NANOS / 2;
        timer.markCombat();
        now[0] += CombatLogoutTimer.LOGOUT_DELAY_NANOS / 2;

        assertTrue(timer.isBlocked(), "new combat restarts the full logout delay");

        now[0] += CombatLogoutTimer.LOGOUT_DELAY_NANOS / 2;
        assertTrue(timer.isBlocked(), "logout remains blocked until ten seconds after the latest combat");

        now[0] += CombatLogoutTimer.LOGOUT_DELAY_NANOS / 2;
        assertFalse(timer.isBlocked(), "logout is allowed ten seconds after the latest combat");
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    private static void assertFalse(boolean condition, String message) {
        assertTrue(!condition, message);
    }
}