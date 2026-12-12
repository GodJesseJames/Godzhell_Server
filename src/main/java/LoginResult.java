public enum LoginResult {
    SUCCESS(2),
    NEW_ACCOUNT(2),
    WRONG_PASSWORD(3),
    ACCOUNT_DISABLED(4),
    ALREADY_ONLINE(5),
    SERVER_UPDATED(6),
    WORLD_FULL(7),
    LOGIN_LIMIT_EXCEEDED(9),
    UPDATE_RUNNING(14),
    ERROR(11);

    private final int returnCode;

    LoginResult(int returnCode) {
        this.returnCode = returnCode;
    }

    public int getReturnCode() {
        return returnCode;
    }
}