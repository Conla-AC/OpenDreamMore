package net.ccbluex.liquidbounce.features.auth;

import java.util.UUID;
import net.ccbluex.liquidbounce.features.account.AccountCredentials;

/** Client-local compatibility data. No licensing, machine fingerprinting, files or network I/O. */
public final class OfflineClientSession {
    private static final String PROFILE_ID = UUID.randomUUID().toString().replace("-", "");

    private OfflineClientSession() {}

    public static AccountCredentials credentials() {
        return new AccountCredentials("Offline", "", PROFILE_ID);
    }

    public static boolean isReady() {
        return true;
    }

    public static String profileId() {
        return PROFILE_ID;
    }

    public static void showOfflineNotice() {
        System.out.println("[DreamMore] Offline build: client sign-in, billing and legacy IRC are disabled.");
    }
}
