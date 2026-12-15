import java.util.Objects;
import java.util.function.LongSupplier;

final class CombatLogoutTimer {
    static final long LOGOUT_DELAY_NANOS = 10_000_000_000L;

    private final LongSupplier nanoTime;
    private long logoutBlockedUntilNanos;
    private boolean combatOccurred;

    CombatLogoutTimer() {
        this(System::nanoTime);
    }

    CombatLogoutTimer(LongSupplier nanoTime) {
        this.nanoTime = Objects.requireNonNull(nanoTime);
    }

    void markCombat() {
        logoutBlockedUntilNanos = nanoTime.getAsLong() + LOGOUT_DELAY_NANOS;
        combatOccurred = true;
    }

    boolean isBlocked() {
        return combatOccurred && logoutBlockedUntilNanos - nanoTime.getAsLong() > 0;
    }
}