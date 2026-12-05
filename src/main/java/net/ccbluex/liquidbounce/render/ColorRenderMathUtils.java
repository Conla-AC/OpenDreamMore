package net.ccbluex.liquidbounce.render;

import java.awt.Color;
import java.math.BigDecimal;
import java.util.Random;
import net.ccbluex.liquidbounce.utils.render.GlStateScopes;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;

public class ColorRenderMathUtils {
    private static final Random the;

    public static int the(int intValue, int intValue2, int intValue3) {
        double doubleValue = Math.ceil(System.currentTimeMillis() + (long)(intValue * intValue3)) / (double) intValue2;
        doubleValue %= 360.0D;

        return Color.getHSBColor((double)((float)(doubleValue / 360.0D)) < 0.5D ? -((float)(doubleValue / 360.0D)) : (float)(doubleValue / 360.0D), 0.5F, 1.0f).getRGB();
    }

    public static int the(int intValue, float f) {
        return ColorRenderMathUtils.the(new Color(intValue), f).getRGB();
    }

    public static Color the(Color color, float f) {
        f = Math.min(1.0f, Math.max(0.0f, f));

        return new Color(color.getRed(), color.getGreen(), color.getBlue(), (int)((float) color.getAlpha() * f));
    }

    public static void the(double d, double doubleValue, float f, int intValue) {
        ColorRenderMathUtils.the(intValue);
        GlStateScopes.the(
                () -> {
                    GL11.glEnable(2832);
                    GL11.glHint(3153, 4354);
                    GL11.glPointSize(f * (float)(2 * StencilUtils.the.field_71474_y.field_74335_Z));
                    GlStateScopes.the(0, () -> GL11.glVertex2d(d, doubleValue));
                });
    }

    public static void the(float f) {
        GlStateManager.func_179141_d();
        GlStateManager.func_179092_a(516, (float) ((double) f * 0.01D));
    }

    public static void the(
            float f, float floatValue, float floatValue2, Color color, float floatValue3) {
        ColorRenderMathUtils.the(0.0f);
        GL11.glShadeModel(7425);
        GlStateScopes.the(
                () ->
                        GlStateScopes.the(
                                6,
                                () -> {
                                    Color color2 = color;
                                    ColorRenderMathUtils.be(color2.getRGB(), floatValue3);
                                    GL11.glVertex2d(f, floatValue);
                                    Color color3 = color;
                                    ColorRenderMathUtils.be(color3.getRGB(), 0.0f);
                                    int intValue = 0;
                                    for (; (intValue <= 100); ++intValue) {
                                        double d = (double) intValue * 0.06283D + 3.1415D;
                                        double doubleValue = Math.sin(d) * (double) floatValue2;
                                        double doubleValue2 = Math.cos(d) * (double) floatValue2;
                                        GL11.glVertex2d((double) f + doubleValue, (double) floatValue + doubleValue2);
                                    }
                                    return;
                                }));
        GL11.glShadeModel(7424);
        ColorRenderMathUtils.the(1.0f);
    }

    public static void be(int intValue, float f) {
        GlStateManager.func_179131_c((float)(intValue >> 16 & 0xFF) / 255.0F, (float)(intValue >> 8 & 0xFF) / 255.0F, (float)(intValue & 0xFF) / 255.0F, f);
    }

    public static double the(double d, double doubleValue) {
        if (doubleValue == 0.0) {
            return d;
        }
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

    public static float the(float f, float floatValue) {
        return (float)(1.0 / Math.sqrt(2.0D * 3.141592653D * (double)(floatValue * floatValue)) * Math.exp((double)(-(f * f)) / (2.0D * (double)(floatValue * floatValue))));
    }

    public static int be(int intValue, int intValue2, int intValue3) {
        if (intValue >= intValue2) {
            return intValue > intValue3 ? intValue3 : intValue;
        }
        return intValue2;
    }

    public static float the(float f, float floatValue, double d) {
        return ((Number) ColorRenderMathUtils.the((double) f, (double) floatValue, (double)((float) d))).floatValue();
    }

    public static Double the(double d, double doubleValue, double doubleValue2) {
        return d + (doubleValue - d) * doubleValue2;
    }

    public static double the(double d) {
        return (double) Math.round(d * 2.0D) / 2.0D;
    }

    public static int the(int intValue, int intValue2, double d) {
        return ((Number) ColorRenderMathUtils.the((double) intValue, (double) intValue2, (double)((float) d))).intValue();
    }

    public static int the(int intValue, int intValue2) {
        return (int) (Math.random() * (double) (intValue2 - intValue) + (double) intValue);
    }

    public static void the(int intValue) {
        ColorRenderMathUtils.be(intValue, (float) (intValue >> 24 & 0xFF) / 255.0F);
    }

    static {
        the = new Random();
    }
}
