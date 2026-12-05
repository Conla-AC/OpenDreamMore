package net.ccbluex.liquidbounce.utils.render;

import java.awt.Color;
import java.awt.image.BufferedImage;
import net.ccbluex.liquidbounce.utils.RandomMathUtils;

public class ColorBlendUtils {
    public static Color[] the(Color color) {
        Color[] colorArray = new Color[2];

        float[] fArray = Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), null);

        float floatValue = fArray[0] + 0.083333336F;
        colorArray[0] = new Color(Color.HSBtoRGB(floatValue, fArray[1], fArray[2]));
        float floatValue2 = fArray[0] - 0.083333336F;
        colorArray[1] = new Color(Color.HSBtoRGB(floatValue2, fArray[1], fArray[2]));
        return colorArray;
    }

    public static Color the(float[] fArray) {
        float f;
        float floatValue;
        float floatValue2;

        if (fArray[1] == 0.0f) {
            floatValue2 = 1.0f;
            floatValue = 1.0f;
            f = 1.0f;
        } else {
            float floatValue3 = (double) fArray[2] < 0.5D ? fArray[2] * (1.0f + fArray[1]) : fArray[2] + fArray[1] - fArray[2] * fArray[1];
            float floatValue4 = 2.0f * fArray[2] - floatValue3;
            f = ColorBlendUtils.the(floatValue4, floatValue3, fArray[0] + 0.33333334F);
            floatValue = ColorBlendUtils.the(floatValue4, floatValue3, fArray[0]);
            floatValue2 = ColorBlendUtils.the(floatValue4, floatValue3, fArray[0] - 0.33333334F);
        }
        f *= 255.0F;
        floatValue *= 255.0F;
        return new Color((int) f, (int) floatValue, (int) (floatValue2 *= 255.0F));
    }

    public static float the(float f, float floatValue, float floatValue2) {
        float floatValue3 = floatValue2;

        if (floatValue3 < 0.0f) {
            floatValue3 += 1.0f;
        }

        if (floatValue3 > 1.0f) {
            floatValue3 -= 1.0f;
        }

        if (floatValue3 < 0.16666667F) {
            return f + (floatValue - f) * 6.0F * floatValue3;
        }

        if (floatValue3 < 0.5F) {
            return floatValue;
        }

        if (!(floatValue3 < 0.6666667F)) return f;
        return f + (floatValue - f) * (0.6666667F - floatValue3) * 6.0F;
    }

    public static float[] be(Color color) {
        float f = (float) color.getRed() / 255.0F;

        float floatValue = (float) color.getGreen() / 255.0F;

        float floatValue2 = (float) color.getBlue() / 255.0F;
        float floatValue3 = Math.max(Math.max(f, floatValue), floatValue2);
        float floatValue4 = Math.min(Math.min(f, floatValue), floatValue2);
        float floatValue5 = (floatValue3 + floatValue4) / 2.0f;
        float[] fArray = new float[] {floatValue5, floatValue5, floatValue5};
        if (floatValue3 == floatValue4) {
            fArray[1] = 0.0f;
            fArray[0] = 0.0f;
            return fArray;
        }
        float floatValue6 = floatValue3 - floatValue4;
        fArray[1] = (double) fArray[2] > 0.5D ? floatValue6 / (2.0f - floatValue3 - floatValue4) : floatValue6 / (floatValue3 + floatValue4);

        if (floatValue3 == f) {
            fArray[0] = (floatValue - floatValue2) / floatValue6 + (float)(floatValue < floatValue2 ? 6 : 0);
        } else {
            if (floatValue3 == floatValue2) {
                fArray[0] = (floatValue2 - f) / floatValue6 + 2.0f;
            } else {
                if (floatValue3 == floatValue) {
                    fArray[0] = (f - floatValue) / floatValue6 + 4.0F;
                }
            }
        }
        fArray[0] = fArray[0] / 6.0F;
        return fArray;
    }

    public static Color the(Color color, Color color2, float f) {
        return new Color(ColorBlendUtils.be(color, color2, 255.0F * f / 255.0F));
    }

    public static int the(int intValue, float f) {
        return ColorBlendUtils.the(new Color(intValue), f).getRGB();
    }

    public static Color the(Color color, float f) {
        f = Math.min(1.0f, Math.max(0.0f, f));

        return new Color(color.getRed(), color.getGreen(), color.getBlue(), (int)((float) color.getAlpha() * f));
    }

    public static Color be(Color color, float f) {
        Color color2;

        color2 =
                new Color(
                        Math.max((int) ((float) color.getRed() * f), 0),
                        Math.max((int) ((float) color.getGreen() * f), 0),
                        Math.max((int) ((float) color.getBlue() * f), 0),
                        color.getAlpha());
        return color2;
    }

    public static Color and(Color color, float f) {
        int red = color.getRed();

        int green = color.getGreen();

        int blue = color.getBlue();

        int alpha = color.getAlpha();
        int intValue = (int) (1.0 / (1.0 - (double) f));

        if (red == 0 && green == 0 && blue == 0) {
            return new Color(intValue, intValue, intValue, alpha);
        }

        if (green > 0 && green < intValue) {
            green = intValue;
        }

        if (blue > 0 && blue < intValue) {
            blue = intValue;
        }
        return new Color(Math.min((int)((float) red / f), 255), Math.min((int)((float) green / f), 255), Math.min((int)((float) blue / f), 255), alpha);
    }

    /*
     * Handled impossible loop by adding 'first' condition
     * Enabled aggressive block sorting
     */
    public static Color the(
            BufferedImage bufferedImage, int intValue, int intValue2, int intValue3) {
        int[] totals = new int[3];
        for (int x = 0; x < intValue; x += intValue3) {
            for (int y = 0; y < intValue2; y += intValue3) {
                Color pixel = new Color(bufferedImage.getRGB(x, y));
                totals[0] += pixel.getRed();
                totals[1] += pixel.getGreen();
                totals[2] += pixel.getBlue();
            }
        }
        int samples = intValue * intValue2 / (intValue3 * intValue3);
        return new Color(totals[0] / samples, totals[1] / samples, totals[2] / samples);
    }

    public static Color the(
            int intValue, int intValue2, float f, float floatValue, float floatValue2) {
        Color color;

        float floatValue3 = (float)((int)((System.currentTimeMillis() / (long) intValue + (long) intValue2) % 360L)) / 360.0F;
        Color color2 = color = new Color(Color.HSBtoRGB(floatValue3, f, floatValue));
        Color color3 = color;
        Color color4 = color;
        return new Color(color2.getRed(), color3.getGreen(), color4.getBlue(), Math.max(0, Math.min(255, (int)(floatValue2 * 255.0F))));
    }

    public static Color the(int intValue, int intValue2, Color color, Color color2, boolean flag) {
        long longValue = System.currentTimeMillis() / intValue + intValue2;
        long longValue2 = 9223372036166833735L;

        longValue2 <<= 7809;

        int intValue3 = (int) (longValue % (longValue2 + (687942253L << 4993)));
        Color color3;

        int intValue4;
        if (intValue3 >= 180) {
            intValue4 = 360 - intValue3;
        } else {
            intValue4 = intValue3;
        }

        while (true) {
            intValue3 = intValue4 * 2;

            break;
        }

        if (flag) {
            float floatValue2 = intValue3;

            color3 = of(color, color2, floatValue2 / 360.0F);
        } else {
            float floatValue3 = intValue3;

            color3 = and(color, color2, floatValue3 / 360.0F);
        }

        return color3;
    }

    public static int be(Color color, Color color2, float f) {
        f = Math.min(1.0f, Math.max(0.0f, f));

        return ColorBlendUtils.and(color, color2, f).getRGB();
    }

    public static int the(int intValue, int intValue2, float f) {
        f = Math.min(1.0f, Math.max(0.0f, f));

        return ColorBlendUtils.and(new Color(intValue), new Color(intValue2), f).getRGB();
    }

    public static Color and(Color color, Color color2, float f) {
        f = Math.min(1.0f, Math.max(0.0f, f));

        return new Color(
                RandomMathUtils.the(color.getRed(), color2.getRed(), (double) f),
                RandomMathUtils.the(color.getGreen(), color2.getGreen(), (double) f),
                RandomMathUtils.the(color.getBlue(), color2.getBlue(), (double) f),
                RandomMathUtils.the(color.getAlpha(), color2.getAlpha(), (double) f));
    }

    public static Color of(Color color, Color color2, float f) {
        Color color3;
        f = Math.min(1.0f, Math.max(0.0f, f));

        float[] fArray = Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), null);

        float[] fArray2 = Color.RGBtoHSB(color2.getRed(), color2.getGreen(), color2.getBlue(), null);
        Color color10 =
                color3 =
                        Color.getHSBColor(
                                RandomMathUtils.the(fArray[0], fArray2[0], (double) f),
                                RandomMathUtils.the(fArray[1], fArray2[1], (double) f),
                                RandomMathUtils.the(fArray[2], fArray2[2], (double) f));
        Color color11 = color3;
        Color color12 = color3;

        return new Color(color10.getRed(), color11.getGreen(), color12.getBlue(), RandomMathUtils.the(color.getAlpha(), color2.getAlpha(), (double) f));
    }

    public static Color the(int intValue, int intValue2, Color color, float f) {
        Color color2;

        float[] fArray = Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), null);
        int intValue3 = (int)((System.currentTimeMillis() / (long) intValue + (long) intValue2) % 360L);
        intValue3 = (intValue3 > 180 ? 360 - intValue3 : intValue3) + 180;
        Color color6 = color2 = new Color(Color.HSBtoRGB(fArray[0], fArray[1], (float) intValue3 / 360.0F));
        Color color7 = color2;
        Color color8 = color2;
        return new Color(color6.getRed(), color7.getGreen(), color8.getBlue(), Math.max(0, Math.min(255, (int)(f * 255.0F))));
    }

    private static float the(int intValue, int intValue2) {
        int intValue3 = (int)((System.currentTimeMillis() / (long) intValue2 + (long) intValue) % 360L);
        return (float) ((intValue3 > 180 ? 360 - intValue3 : intValue3) + 180) / 360.0F;
    }

    public static int[] the(int intValue) {
        return new int[] { ColorBlendUtils.be(intValue, 16), ColorBlendUtils.be(intValue, 8), ColorBlendUtils.be(intValue, 0), ColorBlendUtils.be(intValue, 24) };
    }

    public static int be(int intValue) {
        int intValue2 = ColorBlendUtils.be(intValue, 0);
        int intValue3 = ColorBlendUtils.be(intValue, 8);
        int intValue4 = ColorBlendUtils.be(intValue, 16);
        int intValue5 = ColorBlendUtils.be(intValue, 24);
        intValue2 = 255 - intValue2;
        intValue3 = 255 - intValue3;
        intValue4 = 255 - intValue4;
        return intValue2 + (intValue3 << 8) + (intValue4 << 16) + (intValue5 << 24);
    }

    private static int be(int intValue, int intValue2) {
        return intValue >> intValue2 & 0xFF;
    }
}
