package net.ccbluex.liquidbounce.utils.misc;

import java.util.Random;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import org.jetbrains.annotations.NotNull;

public final class RandomUtils {
    private static float be;
    private static float and;
    private static float of;
    private static float a;
    public static final RandomUtils the;

    @JvmStatic
    public static final int nextInt(int intValue, int intValue2) {
        int intValue3;
        if (intValue2 - intValue > 0) {
            int intValue4 = intValue2 - intValue;

            intValue3 = intValue + new Random().nextInt(intValue4);
            return intValue3;
        }
        intValue3 = intValue;
        return intValue3;
    }

    public final double nextDouble(double d, double doubleValue) {
        double doubleValue2;
        if (d == doubleValue || doubleValue - d <= 0.0) {
            doubleValue2 = d;
            return doubleValue2;
        }
        doubleValue2 = d + (doubleValue - d) * Math.random();
        return doubleValue2;
    }

    public final float nextFloat(float f, float floatValue) {
        float floatValue2;

        if (f != floatValue && !(floatValue - f <= 0.0f)) {
            floatValue2 = (float) ((double) f + (double) (floatValue - f) * Math.random());
            return floatValue2;
        }
        floatValue2 = f;
        return floatValue2;
    }

    @NotNull
    public final String the(int intValue) {
        return this.random(intValue, "123456789");
    }

    @JvmStatic
    @NotNull
    public static final String be(int intValue) {
        return the.random(intValue, "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz");
    }

    @NotNull
    public final String random(int intValue, @NotNull String text) {
        char[] cArray;
        Intrinsics.checkParameterIsNotNull(text, "");

        char[] cArray2 = text.toCharArray();
        Intrinsics.checkExpressionValueIsNotNull(cArray2, "");

        return this.random(intValue, cArray = cArray2);
    }

    public final float the() {
        return be;
    }

    public final void the(float f) {
        be = f;
    }

    public final float be() {
        return and;
    }

    public final void be(float f) {
        and = f;
    }

    public final float and() {
        return of;
    }

    public final void and(float f) {
        of = f;
    }

    public final float of() {
        return a;
    }

    public final void of(float f) {
        a = f;
    }

    @NotNull
    public final String random(int intValue, @NotNull char[] cArray) {
        Intrinsics.checkParameterIsNotNull(cArray, "");
        StringBuilder textBuilder = new StringBuilder();
        int intValue2 = 0;

        while (true) {
            if (intValue2 >= intValue) {
                String text = ((Object) textBuilder).toString();
                Intrinsics.checkExpressionValueIsNotNull(text, "");
                return text;
            }
            int length = cArray.length;

            textBuilder.append(cArray[new Random().nextInt(length)]);
            ++intValue2;
        }
    }

    public final void a(float f) {
        float floatValue;
        float floatValue2;
        float floatValue3;

        floatValue3 = be;
        floatValue2 = f - be;
        floatValue = 2.0f;

        float floatValue4 = floatValue2;
        float floatValue5 = floatValue3;

        float floatValue6 = (float) Math.pow(floatValue, 6.5F);
        be = floatValue5 + floatValue4 / floatValue6 * (float) RenderUtilities.the;
    }

    public final void in(float f) {
        float floatValue = f - and;
        float floatValue2 = and;

        float floatValue3 = (float) Math.pow(2.0f, 6.5F);
        and = floatValue2 + floatValue / floatValue3 * (float) RenderUtilities.the;
    }

    public final void and(int intValue) {
        float floatValue = (float) intValue - of;
        float floatValue2 = of;

        float floatValue3 = (float) Math.pow(2.0f, 7.5F);
        of = floatValue2 + floatValue / floatValue3 * (float) RenderUtilities.the;
    }

    public final void of(int intValue) {
        float floatValue = (float) intValue - a;
        float floatValue2 = a;

        float floatValue3 = (float) Math.pow(2.0f, 7.5F);
        a = floatValue2 + floatValue / floatValue3 * (float) RenderUtilities.the;
    }

    private RandomUtils() {}

    static {
        RandomUtils randomUtils;
        the = randomUtils = new RandomUtils();
    }
}
