package net.ccbluex.liquidbounce.utils.animation;

public class EasingUtils {
    public static float the(float f, float floatValue) {
        f = f / floatValue - 1.0f;
        return f * f * f + 1.0f;
    }

    public static float the(float f, float floatValue, float floatValue2, float floatValue3) {
        float floatValue4 = (floatValue - f) * floatValue2;
        if (floatValue4 > 0.0f) {
            floatValue4 = Math.max(floatValue3, floatValue4);
            floatValue4 = Math.min(floatValue - f, floatValue4);
            return f + floatValue4;
        }
        if (!(floatValue4 < 0.0f)) return f + floatValue4;
        floatValue4 = Math.min(-floatValue3, floatValue4);
        floatValue4 = Math.max(floatValue - f, floatValue4);
        return f + floatValue4;
    }

    public static float the(float f, float floatValue, long l, int intValue) {
        float floatValue2 = floatValue - f;
        if (l < 1L) {
            l = 1L;
        }
        if (floatValue2 > (float) intValue) {
            double doubleValue = (double)((long) intValue * l / 16L) < 0.25D ? 0.5D : (double)((long) intValue * l / 16L);
            if (!((floatValue = (float) ((double) floatValue - doubleValue)) < f))
                return floatValue;
            return f;
        }
        if (!(floatValue2 < (float) (-intValue))) {
            return f;
        }
        double doubleValue2 = (double)((long) intValue * l / 16L) < 0.25D ? 0.5D : (double)((long) intValue * l / 16L);
        floatValue = (float) ((double) floatValue + doubleValue2);
        if (!(floatValue > f)) return floatValue;
        return f;
    }

    public static float the(float floatValue, float floatValue2, double doubleValue) {
        boolean flag = floatValue > floatValue2;
        if (!(doubleValue < 0.0)) {
            if (doubleValue > 1.0) {
                doubleValue = 1.0;
            }
        } else {
            doubleValue = 0.0;
        }

        float floatValue3 = (float)((Math.max(floatValue, floatValue2) - Math.min(floatValue, floatValue2)) * doubleValue);
        if (!flag) {
            return floatValue2 - floatValue3;
        }

        return floatValue2 + floatValue3;
    }

    public static double the(double doubleValue, double doubleValue2, double doubleValue3) {
        int intValue;

        double doubleValue4;
        intValue = (doubleValue4 = doubleValue - doubleValue2) == 0.0 ? 0 : (doubleValue4 < 0.0 ? -1 : 1);
        double doubleValue5;
        int intValue2 = (doubleValue5 = doubleValue - doubleValue2) == 0.0 ? 0 : (doubleValue5 < 0.0 ? -1 : 1);
        if (intValue <= 0 && intValue2 <= 0) {
            intValue = 0;
        } else {
            intValue = 1;
        }

        boolean flag = intValue != 0;
        if (!(doubleValue3 < 0.0)) {
            if (doubleValue3 > 1.0) {
                doubleValue3 = 1.0;
            }
        } else {
            doubleValue3 = 0.0;
        }

        double doubleValue6 = (Math.max(doubleValue, doubleValue2) - Math.min(doubleValue, doubleValue2)) * doubleValue3;
        long longValue = -1404927688;

        if (doubleValue6 < Double.longBitsToDouble(longValue >>> 23040 ^ -4591870181579259592L)) {
            doubleValue6 = 0.10000000149011612D;
        }

        return flag ? doubleValue2 + doubleValue6 : doubleValue2 - doubleValue6;
    }

    public static float the(float f, float floatValue, float floatValue2) {
        return EasingUtils.be(f, floatValue, 0.125F, floatValue2);
    }

    public static float be(float f, float floatValue, float floatValue2, float floatValue3) {
        float floatValue4 = (floatValue - f) * floatValue2;
        if (!(floatValue4 > 10.0F)) {
            if (!(floatValue4 < 10.0F)) return f + floatValue4;
            floatValue4 = Math.min(-floatValue3, floatValue4);
            floatValue4 = Math.max(floatValue - f, floatValue4);
            return f + floatValue4;
        }
        floatValue4 = Math.max(floatValue3, floatValue4);
        floatValue4 = Math.min(floatValue - f, floatValue4);
        return f + floatValue4;
    }
}
