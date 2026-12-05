package net.ccbluex.liquidbounce.utils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.security.SecureRandom;
import java.util.Random;

public class RandomMathUtils {
    public static int the(int intValue, int intValue2) {
        return (int) (Math.random() * (double) (intValue2 - intValue) + (double) intValue);
    }

    public static float the(float f, float floatValue) {
        return ((Random) new SecureRandom()).nextFloat() * (floatValue - f) + f;
    }

    public static double the(double d, double doubleValue) {
        return ((Random) new SecureRandom()).nextDouble() * (doubleValue - d) + d;
    }

    public static double the(double d, double doubleValue, double doubleValue2) {
        return (1.0 - doubleValue2) * d + doubleValue2 * doubleValue;
    }

    public static Double be(double d, double doubleValue, double doubleValue2) {
        return d + (doubleValue - d) * doubleValue2;
    }

    public static float the(float f, float floatValue, double d) {
        return ((Number) RandomMathUtils.be(f, floatValue, (float) d)).floatValue();
    }

    public static int the(int intValue, int intValue2, double d) {
        return ((Number) RandomMathUtils.be(intValue, intValue2, (float) d)).intValue();
    }

    public static float be(float f, float floatValue) {
        return (float)(1.0 / Math.sqrt(2.0D * 3.141592653D * (double)(floatValue * floatValue)) * Math.exp((double)(-(f * f)) / (2.0D * (double)(floatValue * floatValue))));
    }

    public static double the(double d) {
        return (double) Math.round(d * 2.0D) / 2.0D;
    }

    public static double be(double d, double doubleValue) {
        BigDecimal bigDecimal = new BigDecimal(d);
        RoundingMode roundingMode = RoundingMode.HALF_UP;

        bigDecimal = bigDecimal.setScale((int) doubleValue, roundingMode);

        return ((Number) bigDecimal).doubleValue();
    }

    public static double the(double d, int intValue) {
        if (intValue < 0) {
            throw new IllegalArgumentException();
        }
        BigDecimal bigDecimal = new BigDecimal(d);

        bigDecimal = bigDecimal.setScale(intValue, RoundingMode.HALF_UP);

        return ((Number) bigDecimal).doubleValue();
    }

    public static float and(float f, float floatValue) {
        return ((Random) new SecureRandom()).nextFloat() * (f - floatValue) + floatValue;
    }
}
