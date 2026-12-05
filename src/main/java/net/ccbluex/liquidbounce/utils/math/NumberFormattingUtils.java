package net.ccbluex.liquidbounce.utils.math;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import net.ccbluex.liquidbounce.utils.network.ServerAddressMatcher;
import net.minecraft.init.MobEffects;
import net.minecraft.util.math.MathHelper;

public class NumberFormattingUtils {
    public static Random the;

    public static double the(double d, int intValue) {
        return Double.parseDouble(String.format("%." + intValue + "f", d));
    }

    public static double the(double d) {
        return (double) Math.round(d * 2.0D) / 2.0D;
    }

    public static double be(double d, int intValue) {
        intValue = (int) MathHelper.func_151237_a(intValue, 0.0, 2.147483647E9D);

        return Double.parseDouble(String.format("%." + intValue + "f", d));
    }

    public static Double the(double d, double doubleValue, double doubleValue2) {
        return d + (doubleValue - d) * doubleValue2;
    }

    public static double the(double d, double doubleValue) {
        double doubleValue2 = 1.0 / doubleValue;
        return (double) Math.round(d * doubleValue2) / doubleValue2;
    }

    public static float the(float f, float floatValue, double d) {
        return ((Number) NumberFormattingUtils.the((double) f, (double) floatValue, (double)((float) d))).floatValue();
    }

    public static int the(int intValue, int intValue2, double d) {
        return ((Number) NumberFormattingUtils.the((double) intValue, (double) intValue2, (double)((float) d))).intValue();
    }

    public static boolean the(String text, byte by) {
        try {
            switch (by ^ 0x6051C967) {
                case 1615972711:
                    {
                        Short.parseShort(text);
                        return true;
                    }
                case 1615972710:
                    {
                        Byte.parseByte(text);
                        return true;
                    }
                case 1615972709:
                    {
                        Integer.parseInt(text);
                        return true;
                    }
                case 1615972708:
                    {
                        Float.parseFloat(text);
                        return true;
                    }
                case 1615972707:
                    {
                        Double.parseDouble(text);
                        return true;
                    }
                case 1615972706:
                    {
                        Long.parseLong(text);
                        return true;
                    }
            }
            return true;
        } catch (NumberFormatException numberFormatException) {
            NumberFormatException numberFormatException2;

            ((Throwable) (numberFormatException2 = numberFormatException)).printStackTrace();
            return false;
        }
    }

    public static double be(double d) {
        return d * d;
    }

    public static double be(double d, double doubleValue) {
        return ThreadLocalRandom.current().nextDouble(d, doubleValue);
    }

    public static double the() {
        double d = 0.2873D;
        if (!ServerAddressMatcher.the.field_71439_g.func_70644_a(MobEffects.field_76424_c)) {
            return d;
        }
        int intValue = ServerAddressMatcher.the.field_71439_g.func_70660_b(MobEffects.field_76424_c).func_76458_c();
        d *= 1.0 + 0.2D * (double) (intValue + 1);
        return d;
    }

    public static double and(double doubleValue) {
        double doubleValue2 = 0.0;

        while (doubleValue2 < doubleValue) {
            int[] intValueArray = new int[5];

            intValueArray[0] = -2;

            intValueArray[1] = -1;

            intValueArray[3] = 1;

            intValueArray[4] = 2;

            for (int intValue : intValueArray) {
                if (ServerAddressMatcher.the.field_71441_e.func_184144_a(
                                        ServerAddressMatcher.the.field_71439_g,
                                        ServerAddressMatcher.the.field_71439_g.func_174813_aQ().func_72317_d(
                                                        ServerAddressMatcher.the.field_71439_g.field_70159_w
                                                                * intValue,
                                                        doubleValue2,
                                                        ServerAddressMatcher.the.field_71439_g.field_70179_y
                                                                * intValue)).size()
                        > 0) {
                    return doubleValue2 - Double.longBitsToDouble((-139071161255401552L >>> 7746) + 1190550159L);
                }
            }

            long longValue = 4576918229304087675L << 2818;

            doubleValue2 += Double.longBitsToDouble(longValue >>> 16322);
        }

        return doubleValue;
    }

    static {
        Random random;
        the = random = new Random();
    }
}
