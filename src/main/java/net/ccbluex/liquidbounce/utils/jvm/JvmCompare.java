package net.ccbluex.liquidbounce.utils.jvm;

/** Java source equivalents of JVM floating compare instructions. */
public final class JvmCompare {
    private JvmCompare() {}

    public static int fcmpl(float left, float right) {
        if (left > right) return 1;
        if (left == right) return 0;
        if (left < right) return -1;
        return -1; // unordered (NaN)
    }

    public static int fcmpg(float left, float right) {
        if (left > right) return 1;
        if (left == right) return 0;
        if (left < right) return -1;
        return 1; // unordered (NaN)
    }

    public static int dcmpl(double left, double right) {
        if (left > right) return 1;
        if (left == right) return 0;
        if (left < right) return -1;
        return -1;
    }

    public static int dcmpg(double left, double right) {
        if (left > right) return 1;
        if (left == right) return 0;
        if (left < right) return -1;
        return 1;
    }
}
