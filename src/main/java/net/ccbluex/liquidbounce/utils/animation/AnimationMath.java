package net.ccbluex.liquidbounce.utils.animation;

import net.minecraft.client.Minecraft;

public class AnimationMath {
    public static int the;
    public static float be;

    public static float the(float f, float floatValue, float floatValue2) {
        return AnimationMath.the(f, floatValue, be, floatValue2);
    }

    public static float the(float f, float floatValue, float floatValue2, float floatValue3) {
        float floatValue4 = (floatValue - f) / Math.max((float) Minecraft.func_175610_ah(), 5.0F) * 15.0F;
        if (!(floatValue4 > 0.0f)) {
            if (!(floatValue4 < 0.0f)) return f + floatValue4;
            floatValue4 = Math.min(-floatValue3, floatValue4);
            floatValue4 = Math.max(floatValue - f, floatValue4);
            return f + floatValue4;
        }
        floatValue4 = Math.max(floatValue3, floatValue4);
        floatValue4 = Math.min(floatValue - f, floatValue4);
        return f + floatValue4;
    }

    public static double the(double d, double doubleValue, double doubleValue2) {
        boolean flag;

        flag = d > doubleValue;
        if (!(doubleValue2 < 0.0)) {
            if (doubleValue2 > 1.0) {
                doubleValue2 = 1.0;
            }
        } else {
            doubleValue2 = 0.0;
        }

        double doubleValue3 = (Math.max(d, doubleValue) - Math.min(d, doubleValue)) * doubleValue2;
        if (doubleValue3 < 0.1D) {
            doubleValue3 = 0.1D;
        }
        return !flag ? (doubleValue = doubleValue - doubleValue3) : (doubleValue = doubleValue + doubleValue3);
    }

    public static float the(float f, float floatValue, long l, double d) {
        float floatValue2 = floatValue - f;
        if (l < 1L) {
            l = 1L;
        }
        if (l > 1000L) {
            l = 16L;
        }
        double doubleValue = Math.max(d * (double) l / 16.0D, 0.5D);
        if ((double) floatValue2 > d) {
            if (!((floatValue = (float) ((double) floatValue - doubleValue)) < f))
                return floatValue;
            return f;
        }
        if (!((double) floatValue2 < -d)) return f;

        if (!((floatValue = (float) ((double) floatValue + doubleValue)) > f)) return floatValue;
        return f;
    }

    static {
        be = 0.125F;
    }
}
