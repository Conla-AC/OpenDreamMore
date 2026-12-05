package net.ccbluex.liquidbounce.utils.system;

import net.ccbluex.liquidbounce.features.auth.OfflineClientSession;

public class HardwareIdUtils {
    public static String the() {
        return OfflineClientSession.profileId().substring(0, 16);
    }

    public static String be() {
        return OfflineClientSession.profileId();
    }

    public static String the(String text, int intValue) {
        return OfflineClientSession.profileId();
    }
}
