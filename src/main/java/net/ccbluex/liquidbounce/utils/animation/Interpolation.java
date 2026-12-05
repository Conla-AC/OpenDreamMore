package net.ccbluex.liquidbounce.utils.animation;

import net.ccbluex.liquidbounce.utils.render.RenderUtilities;

public class Interpolation {
    public static float the;
    public static double be;

    public static float the(float f, float floatValue, double d) {
        float floatValue2;

        float floatValue3;
        double doubleValue;
        double doubleValue2 = Math.abs(floatValue - f);
        floatValue3 = (float) Math.abs((double)(floatValue - (floatValue - Math.abs(floatValue - f))) / (100.0D - d * 10.0D));
        floatValue2 = f;
        double doubleValue3 = doubleValue2 - 0.0;
        doubleValue = doubleValue3 == 0.0 ? 0 : (doubleValue3 > 0.0 ? 1 : -1);
        if (!(doubleValue > 0)) {
            floatValue2 = floatValue;

        } else {
            if (!(f < floatValue)) {
                if (f > floatValue) {
                    floatValue2 -= floatValue3 * (float) RenderUtilities.the;
                }
            } else {
                floatValue2 += floatValue3 * (float) RenderUtilities.the;
            }
        }

        if (!((double) Math.abs(floatValue - floatValue2) < 0.01D)) {
            return floatValue2;
        }
        if (floatValue2 != floatValue) return floatValue;
        return floatValue2;
    }

    public static float the(float f, float floatValue, float floatValue2) {
        float floatValue3 = (float) (be * (double) (floatValue2 / 1000.0F));

        if (!(f < floatValue)) {
            if (!(f - floatValue3 > floatValue)) return floatValue;
            return f -= floatValue3;
        }

        if (!(f + floatValue3 < floatValue)) return floatValue;
        return f += floatValue3;
    }

    public static float the(float f, float floatValue, float floatValue2, float floatValue3) {
        return Interpolation.the(f, floatValue, Math.max(10.0F, Math.abs(f - floatValue) * floatValue2) * floatValue3);
    }

    static {
        the = 0.0f;
    }
}
