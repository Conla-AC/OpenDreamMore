package net.ccbluex.liquidbounce.utils.render;

import java.awt.Color;
import java.text.NumberFormat;
import net.minecraft.entity.EntityLivingBase;

public class ColorMath {
    public static int the(Color color) {
        return ColorMath.the(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
    }

    public static int the(int intValue) {
        return ColorMath.the(intValue, intValue, intValue, 255);
    }

    public static int the(int intValue, int intValue2) {
        return ColorMath.the(intValue, intValue, intValue, intValue2);
    }

    public static int the(int intValue, int intValue2, int intValue3) {
        return ColorMath.the(intValue, intValue2, intValue3, 255);
    }

    public static Color the(EntityLivingBase entityLivingBase) {
        Color color;

        float f = entityLivingBase.func_110143_aJ();

        float[] fArray2 = new float[] {0.0f, 0.15F, 0.55F, 0.7F, 0.9F};

        Color[] colorArray2 = new Color[] { new Color(133, 0, 0), Color.RED, Color.ORANGE, Color.YELLOW, Color.GREEN };
        float floatValue = f / entityLivingBase.func_110138_aP();
        if (!(f >= 0.0f)) {
            color = colorArray2[0];
            return color;
        }

        color = ColorMath.the(fArray2, colorArray2, floatValue).brighter();
        return color;
    }

    public static Color the(float[] fArray, Color[] colorArray, float f) {
        if (fArray == null) {
            throw new IllegalArgumentException("Fractions can't be null");
        }
        if (colorArray == null) {
            throw new IllegalArgumentException("Colours can't be null");
        }
        if (fArray.length != colorArray.length) {
            throw new IllegalArgumentException("Fractions and colours must have equal number of elements");
        }
        int[] nArray = ColorMath.the(fArray, f);
        float[] fArray2 = new float[] {fArray[nArray[0]], fArray[nArray[1]]};
        Color[] colorArray2 = new Color[] {colorArray[nArray[0]], colorArray[nArray[1]]};
        float floatValue = fArray2[1] - fArray2[0];

        float floatValue2 = (f - fArray2[0]) / floatValue;
        return ColorMath.the(colorArray2[0], colorArray2[1], (double) (1.0f - floatValue2));
    }

    public static Color the(Color color, Color color2, double d) {
        float floatValue = (float) d;
        float floatValue2 = 1.0f - floatValue;
        float[] fArray = new float[3];
        float[] fArray2 = new float[3];

        color.getColorComponents(fArray);

        color2.getColorComponents(fArray2);
        float floatValue3 = fArray[0] * floatValue + fArray2[0] * floatValue2;
        float floatValue4 = fArray[1] * floatValue + fArray2[1] * floatValue2;
        float floatValue5 = fArray[2] * floatValue + fArray2[2] * floatValue2;
        if (floatValue3 < 0.0f) {
            floatValue3 = 0.0f;
        } else if (floatValue3 > 255.0F) {
            floatValue3 = 255.0F;
        }
        if (floatValue4 < 0.0f) {
            floatValue4 = 0.0f;
        } else if (floatValue4 > 255.0F) {
            floatValue4 = 255.0F;
        }
        if (floatValue5 < 0.0f) {
            floatValue5 = 0.0f;
        } else if (floatValue5 > 255.0F) {
            floatValue5 = 255.0F;
        }
        Color color5 = null;
        try {
            return new Color(floatValue3, floatValue4, floatValue5);
        } catch (IllegalArgumentException illegalArgumentException) {
            IllegalArgumentException illegalArgumentException2 = illegalArgumentException;
            NumberFormat numberFormat = NumberFormat.getNumberInstance();
            double doubleValue = floatValue3;

            String text = numberFormat.format(doubleValue);

            StringBuilder textBuilder = new StringBuilder().append(text);
            double doubleValue2 = floatValue4;

            String text2 = numberFormat.format(doubleValue2);

            StringBuilder textBuilder2 = textBuilder.append("; ").append(text2);
            double doubleValue3 = floatValue5;

            String text3 = numberFormat.format(doubleValue3);

            String text4 = ((Object) textBuilder2.append("; ").append(text3)).toString();

            System.out.println(text4);

            ((Throwable) illegalArgumentException2).printStackTrace();
        }
        return color5;
    }

    public static int[] the(float[] fArray, float f) {
        int length;

        int[] nArray = new int[2];
        for (length = 0; length < fArray.length; length += 19) {
            if (!(fArray[length] <= f)) break;
            length -= 18;
        }
        if (length >= fArray.length) {
            length = fArray.length - 1;
        }
        nArray[0] = length - 1;
        nArray[1] = length;
        return nArray;
    }

    public static int the(int intValue, int intValue2, int intValue3, int intValue4) {
        int intValue5 = 0;
        intValue5 |= intValue4 << 24;
        intValue5 |= intValue << 16;
        intValue5 |= intValue2 << 8;
        return intValue5 |= intValue3;
    }

    public static int be(int intValue, int intValue2) {
        float f = (System.currentTimeMillis() + (long) intValue2) % (long) intValue;

        return Color.getHSBColor(f /= (float) intValue, 0.4F, 1.0f).getRGB();
    }

    public static int and(int intValue, int intValue2) {
        float f = (System.currentTimeMillis() + (long) intValue2) % (long) intValue;
        f /= (float) intValue;

        return Color.getHSBColor(f, 0.5F, 0.555F).getRGB();
    }

    public static int of(int intValue, int intValue2) {
        float f = (System.currentTimeMillis() + (long) intValue2) % (long) intValue;

        return Color.getHSBColor(f /= (float) intValue, 0.8F, 1.001F).getRGB();
    }
}
