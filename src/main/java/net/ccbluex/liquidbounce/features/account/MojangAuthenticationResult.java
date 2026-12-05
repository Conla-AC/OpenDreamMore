package net.ccbluex.liquidbounce.features.account;

public enum MojangAuthenticationResult {
    WRONG_PASSWORD,
    NO_CONTACT,
    INVALID_ACCOUNT_DATA,
    MIGRATED,
    LOGGED,
    FAILED_PARSE_TOKEN;

    private static final MojangAuthenticationResult[] to;

    static {
        MojangAuthenticationResult[] mojangAuthenticationResultArray =
                new MojangAuthenticationResult[] {
                    WRONG_PASSWORD,
                    NO_CONTACT,
                    INVALID_ACCOUNT_DATA,
                    MIGRATED,
                    LOGGED,
                    FAILED_PARSE_TOKEN
                };

        to = mojangAuthenticationResultArray;
    }
}
