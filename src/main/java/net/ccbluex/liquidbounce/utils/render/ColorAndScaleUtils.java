package net.ccbluex.liquidbounce.utils.render;

import java.awt.Color;
import java.text.NumberFormat;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;

public class ColorAndScaleUtils {
    static Color the;
    static Color be;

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
            NumberFormat.getNumberInstance();

            ((Throwable) illegalArgumentException2).printStackTrace();
        }
        return color5;
    }

    public static void the(int intValue) {
        float f = (float) (intValue >> 24 & 0xFF) / 255.0F;

        GL11.glColor4f((float)(intValue >> 16 & 0xFF) / 255.0F, (float)(intValue >> 8 & 0xFF) / 255.0F, (float)(intValue & 0xFF) / 255.0F, f);
    }

    public static int the(int intValue, int intValue2, double d) {
        if (!(d > 1.0)) {
            return ColorAndScaleUtils.be(intValue, intValue2, d);
        }
        d = 1.0 - d % 1.0;
        return ColorAndScaleUtils.be(intValue, intValue2, d);
    }

    public static int the(int intValue, int intValue2, long l) {
        return ColorAndScaleUtils.the(intValue, intValue2, (double)((System.currentTimeMillis() + l) % 2000L) / 1000.0D);
    }

    public static int the(int intValue, int intValue2) {
        return ColorAndScaleUtils.the(intValue, intValue2, 0L);
    }

    public static int be(int intValue, int intValue2, double d) {
        double doubleValue = 1.0 - d;
        int intValue3 = (int)((double)(intValue >> 16 & 255) * doubleValue + (double)(intValue2 >> 16 & 255) * d);
        int intValue4 = (int)((double)(intValue >> 8 & 255) * doubleValue + (double)(intValue2 >> 8 & 255) * d);
        int intValue5 = (int)((double)(intValue & 255) * doubleValue + (double)(intValue2 & 255) * d);

        return ((int)
                                        ((double) (intValue >> 24 & 255) * doubleValue
                                                + (double) (intValue2 >> 24 & 255) * d)
                                & 255)
                        << 24
                | (intValue3 & 255) << 16
                | (intValue4 & 255) << 8
                | intValue5 & 255;
    }

    public static void the() {
        GL11.glEnable(3042);
        GL11.glDisable(2884);
        GL11.glDisable(3553);
        GL11.glEnable(2848);
        GL11.glShadeModel(7425);
        GL11.glBlendFunc(770, 771);
        GL11.glPushMatrix();
    }

    public static void be() {
        GL11.glPopMatrix();
        GL11.glDisable(3042);
        GL11.glEnable(2884);
        GL11.glEnable(3553);
        GL11.glDisable(2848);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179103_j(7424);
        GlStateManager.func_179084_k();
        GlStateManager.func_179098_w();
    }

    public static int[] the(Minecraft minecraft, int intValue, int intValue2) {
        int intValue3 = intValue;
        int intValue4 = intValue2;
        switch (minecraft.field_71474_y.field_74335_Z) {
            case 0:
                {
                    intValue3 <<= 1;
                    intValue4 <<= 1;
                    return new int[] {intValue3, intValue4};
                }
            case 1:
                {
                    intValue3 = (int) ((double) intValue3 * 0.5D);
                    intValue4 = (int) ((double) intValue4 * 0.5D);
                    return new int[] {intValue3, intValue4};
                }
            case 3:
                {
                    intValue3 = (int) ((double) intValue3 * 1.5D);
                    intValue4 = (int) ((double) intValue4 * 1.5D);
                    return new int[] {intValue3, intValue4};
                }
        }
        return new int[] {intValue3, intValue4};
    }

    public static double[] the(Minecraft minecraft, double d, double doubleValue) {
        double doubleValue2 = d;
        double doubleValue3 = doubleValue;
        switch (minecraft.field_71474_y.field_74335_Z) {
            case 0:
                {
                    doubleValue2 *= 2.0D;
                    doubleValue3 *= 2.0D;
                    return new double[] {doubleValue2, doubleValue3};
                }
            case 1:
                {
                    doubleValue2 *= 0.5D;
                    doubleValue3 *= 0.5D;
                    return new double[] {doubleValue2, doubleValue3};
                }
            case 3:
                {
                    doubleValue2 *= 1.5D;
                    doubleValue3 *= 1.5D;
                    return new double[] {doubleValue2, doubleValue3};
                }
        }
        return new double[] {doubleValue2, doubleValue3};
    }

    public static void the(Minecraft minecraft) {
        switch (minecraft.field_71474_y.field_74335_Z) {
            case 1:
                {
                    GlStateManager.func_179152_a(2.0f, 2.0f, 2.0f);
                    return;
                }
            case 3:
                {
                    GlStateManager.func_179139_a(0.6666666666666667D, 0.6666666666666667D, 0.6666666666666667D);
                    return;
                }
            default:
                {
                    return;
                }
            case 0:
        }
        GlStateManager.func_179139_a(0.5D, 0.5D, 0.5D);
    }

    static {
        Color color;
        Color color2;
        the = color2 = new Color(-393028);
        be = color = new Color(-16718593);
    }
}
