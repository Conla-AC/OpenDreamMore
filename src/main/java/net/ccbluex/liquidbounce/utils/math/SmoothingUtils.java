package net.ccbluex.liquidbounce.utils.math;

public final class SmoothingUtils {
    public static double the;

    public static float the(float f, float floatValue) {
        f = f / floatValue - 1.0f;
        return f * f * f + 1.0f;
    }

    public static double the(double doubleValue, double doubleValue2, double doubleValue3) {
        if (doubleValue2 == doubleValue) {
            return doubleValue2;
        }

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
        long longValue = 1136447391L;

        longValue ^= 9183740361163406507L;

        if (doubleValue6 < Double.longBitsToDouble(longValue >>> 12545)) {
            doubleValue6 = 0.1D;
        }

        if (!flag) {
            if (doubleValue < doubleValue2) {
                doubleValue2 -= doubleValue6;
                if (doubleValue2 <= doubleValue) {
                    doubleValue2 = doubleValue;
                }
            }
        } else {
            doubleValue2 += doubleValue6;
            if (doubleValue2 >= doubleValue) {
                doubleValue2 = doubleValue;
            }
        }

        return doubleValue2;
    }

    public static float the(float f, float floatValue, float floatValue2) {
        boolean flag;

        if (floatValue == f) return floatValue;
        boolean flag2 = flag = f > floatValue;
        if (!(floatValue2 < 0.0f)) {
            if (floatValue2 > 1.0f) {
                floatValue2 = 1.0f;
            }
        } else {
            floatValue2 = 0.0f;
        }

        double doubleValue = (Math.max((double) f, (double) floatValue) - Math.min((double) f, (double) floatValue)) * (double) floatValue2;
        if (doubleValue < 0.1D) {
            doubleValue = 0.1D;
        }
        if (!flag) {
            if (!(f < floatValue)) {
                return floatValue;
            }
        } else {
            if ((floatValue += (float) doubleValue) >= f) return f;
            return floatValue;
        }
        if ((floatValue -= (float) doubleValue) <= f) return f;
        return floatValue;
    }

    public static double the(
            double d, double doubleValue, double doubleValue2, double doubleValue3) {
        d += doubleValue;
        if (d > doubleValue3) {
            d = doubleValue3;
        }
        if (!(d < doubleValue2)) return d;
        return doubleValue2;
    }

    public static float the(float f, float floatValue, float floatValue2, float floatValue3) {
        if ((f += floatValue) > floatValue3) {
            f = floatValue3;
        }
        if (!(f < floatValue2)) return f;
        return floatValue2;
    }

    public static float be(float f, float floatValue, float floatValue2) {
        float floatValue3 = (float) (the * (double) (floatValue2 / 1000.0F));

        if (f < floatValue) {
            if (!(f + floatValue3 < floatValue)) return floatValue;
            f += floatValue3;
            return f;
        }

        if (!(f - floatValue3 > floatValue)) return floatValue;
        return f -= floatValue3;
    }

    public static float be(float f, float floatValue, float floatValue2, float floatValue3) {
        return SmoothingUtils.be(f, floatValue, Math.max(10.0F, Math.abs(f - floatValue) * floatValue2) * floatValue3);
    }
}
