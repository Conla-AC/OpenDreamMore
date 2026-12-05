package net.ccbluex.liquidbounce.api.minecraft.util;

import kotlin.jvm.JvmStatic;

public final class WMathHelper {
    public static final WMathHelper INSTANCE;

    @JvmStatic
    public static final float wrapAngleTo180_float(float angle) {
        float value2 = angle % 360.0f;
        if (value2 >= 180.0f) {
            value2 -= 360.0f;
        }
        if (value2 < -180.0f) {
            value2 += 360.0f;
        }
        return value2;
    }

    @JvmStatic
    public static final float clamp_float(float num, float min, float max) {
        return num < min ? min : (num > max ? max : num);
    }

    @JvmStatic
    public static final double clamp_double(double num, double min, double max) {
        return num < min ? min : (num > max ? max : num);
    }

    @JvmStatic
    public static final int floor_double(double value2) {
        int i = (int) value2;
        return value2 < (double) i ? i - 1 : i;
    }

    private WMathHelper() {}

    static {
        WMathHelper wMathHelper;
        INSTANCE = wMathHelper = new WMathHelper();
    }
}
