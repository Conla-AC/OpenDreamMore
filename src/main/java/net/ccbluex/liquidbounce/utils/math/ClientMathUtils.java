package net.ccbluex.liquidbounce.utils.math;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.Random;

public final class ClientMathUtils {
    private static final Random the;

    public static double the(double d, double doubleValue) {
        if (doubleValue != 0.0) {
            if (doubleValue == 1.0) {
                return Math.round(d);
            }
            double doubleValue2 = doubleValue / 2.0D;
            double doubleValue3 = Math.floor(d / doubleValue) * doubleValue;
            if (d >= doubleValue3 + doubleValue2) {
                return ((Number) new BigDecimal(Math.ceil(d / doubleValue) * doubleValue)).doubleValue();
            }

            return ((Number) new BigDecimal(doubleValue3)).doubleValue();
        }
        return d;
    }

    public static char the(char c, int intValue) {
        return (char) ((c ^ intValue) & 0xFFFF);
    }

    public static float the(float f, float floatValue) {
        return (float)(1.0 / Math.sqrt(2.0D * 3.141592653D * (double)(floatValue * floatValue)) * Math.exp((double)(-(f * f)) / (2.0D * (double)(floatValue * floatValue))));
    }

    public static int the(int intValue, int intValue2, int intValue3) {
        if (intValue < intValue2) return intValue2;
        return Math.min(intValue, intValue3);
    }

    public static int the(int intValue, int intValue2) {
        return (int) (Math.random() * (double) (intValue2 - intValue) + (double) intValue);
    }

    public static float the(float f, float floatValue, double d) {
        return ((Number) ClientMathUtils.the((double) f, (double) floatValue, (double)((float) d))).floatValue();
    }

    public static Double the(double d, double doubleValue, double doubleValue2) {
        return d + (doubleValue - d) * doubleValue2;
    }

    public static double the(double d) {
        return (double) Math.round(d * 2.0D) / 2.0D;
    }

    public static double the(double d, int intValue) {
        if (intValue < 0) {
            throw new IllegalArgumentException();
        }
        BigDecimal bigDecimal = new BigDecimal(d);

        return ((Number)(bigDecimal = bigDecimal.setScale(intValue, RoundingMode.HALF_UP))).doubleValue();
    }

    public static double be(double d, double doubleValue) {
        double doubleValue2 = doubleValue / 2.0D;
        double doubleValue3 = StrictMath.floor(d / doubleValue) * doubleValue;
        if (!(d >= doubleValue3 + doubleValue2)) {
            return ((Number) new BigDecimal(doubleValue3, MathContext.DECIMAL64).stripTrailingZeros()).doubleValue();
        }

        return ((Number) new BigDecimal(StrictMath.ceil(d / doubleValue) * doubleValue, MathContext.DECIMAL64).stripTrailingZeros()).doubleValue();
    }

    public static double and(double d, double doubleValue) {
        double doubleValue2 = 1.0 / doubleValue;
        return (double) Math.round(d * doubleValue2) / doubleValue2;
    }

    public static float the(float f, float floatValue, float floatValue2) {
        if (!(f < floatValue)) return Math.min(f, floatValue2);
        return floatValue;
    }

    public static double of(double d, double doubleValue) {
        return Math.random() * (d - doubleValue) + doubleValue;
    }

    static {
        the = new Random();
    }
}
