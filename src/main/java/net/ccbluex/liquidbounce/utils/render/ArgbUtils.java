package net.ccbluex.liquidbounce.utils.render;

public class ArgbUtils {
    public static final int the;
    public static final int be;
    public static final int and;
    public static final int of;
    public static final int a;
    public static final int in;

    public static int the(int intValue, int intValue2, int intValue3) {
        return ArgbUtils.the(intValue, intValue2, intValue3, 255);
    }

    public static int the(int intValue, int intValue2, int intValue3, int intValue4) {
        return (intValue4 & 0xFF) << 24 | (intValue & 0xFF) << 16 | (intValue2 & 0xFF) << 8 | intValue3 & 0xFF;
    }

    public static int[] the(int intValue) {
        return new int[] {intValue >> 16 & 0xFF, intValue >> 8 & 0xFF, intValue & 0xFF};
    }

    public static int be(int intValue) {
        return 0xFF000000 | intValue;
    }

    public static int the(int intValue, int intValue2) {
        return ArgbUtils.the(ArgbUtils.and(intValue), ArgbUtils.of(intValue), ArgbUtils.a(intValue), intValue2);
    }

    public static int and(int intValue) {
        return intValue >> 16 & 0xFF;
    }

    public static int of(int intValue) {
        return intValue >> 8 & 0xFF;
    }

    public static int a(int intValue) {
        return intValue & 0xFF;
    }

    public static int in(int intValue) {
        return intValue >> 24 & 0xFF;
    }

    static {
        the = ArgbUtils.the(255, 0, 0);
        be = ArgbUtils.the(0, 255, 0);
        and = ArgbUtils.the(0, 0, 255);
        of = ArgbUtils.the(255, 255, 255);
        a = ArgbUtils.the(0, 0, 0);
        in = ArgbUtils.the(0, 0, 0, 0);
    }
}
