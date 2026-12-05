package net.ccbluex.liquidbounce.utils.math;

public class BoxedNumberTypeIds {
    public static final byte the;
    public static final byte be;
    public static final byte and;
    public static final byte of;
    public static final byte a;
    public static final byte in;

    public static byte the(Class type) {
        if (type != Short.class) {
            if (type == Byte.class) {
                return 1;
            }
            if (type == Integer.class) {
                return 2;
            }
            if (type == Float.class) {
                return 3;
            }
            if (type == Double.class) {
                return 4;
            }
            if (type == Long.class) {
                return 5;
            }
            return -1;
        }
        return 0;
    }

    static {
        in = (byte) 5;
        a = (byte) 4;
        of = (byte) 3;
        and = (byte) 2;
        be = 1;
        the = 0;
    }
}
