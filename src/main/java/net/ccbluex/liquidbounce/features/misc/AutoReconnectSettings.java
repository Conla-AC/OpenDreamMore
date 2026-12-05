package net.ccbluex.liquidbounce.features.misc;

public final class AutoReconnectSettings {
    public static final int the;
    public static final int be;
    private static boolean of;
    private static int a;
    public static final AutoReconnectSettings and;

    public final boolean the() {
        return of;
    }

    public final int be() {
        return a;
    }

    public final void the(int intValue) {
        of = intValue < 60000;
        a = intValue;
    }

    private AutoReconnectSettings() {}

    static {
        be = 1000;
        the = 60000;

        AutoReconnectSettings before2 = new AutoReconnectSettings();
        and = before2;
        of = true;
        a = 5000;
    }
}
