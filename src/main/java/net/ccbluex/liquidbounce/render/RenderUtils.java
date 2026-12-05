package net.ccbluex.liquidbounce.render;

import java.awt.Color;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.enums.WDefaultVertexFormats;
import net.ccbluex.liquidbounce.api.minecraft.client.render.ITessellator;
import net.ccbluex.liquidbounce.api.minecraft.client.render.IWorldRenderer;
import net.ccbluex.liquidbounce.api.minecraft.util.IScaledResolution;
import net.ccbluex.liquidbounce.ui.animation.Animation;
import net.ccbluex.liquidbounce.ui.client.gui.GuiRuntimeContext;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.render.GlStateScopes;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import org.lwjgl.opengl.GL11;

public class RenderUtils implements GuiRuntimeContext {
    public static float the;

    public static void the(
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3,
            float floatValue4,
            float floatValue5,
            float floatValue6,
            float floatValue7) {
        float floatValue8 = 1.0f / floatValue6;
        float floatValue9 = 1.0f / floatValue7;
        Tessellator tessellator = Tessellator.func_178181_a();

        IWorldRenderer iWorldRenderer = LiquidBounce.INSTANCE.getWrapper().getClassProvider().getTessellatorInstance().getWorldRenderer();
        iWorldRenderer.begin(7, MinecraftInstance.classProvider.getVertexFormatEnum(WDefaultVertexFormats.POSITION_COLOR));
        iWorldRenderer.pos(f, floatValue + floatValue5, 0.0).tex(floatValue2 * floatValue8, (floatValue3 + floatValue5) * floatValue9).endVertex();
        iWorldRenderer.pos(f + floatValue4, floatValue + floatValue5, 0.0).tex((floatValue2 + floatValue4) * floatValue8, (floatValue3 + floatValue5) * floatValue9).endVertex();
        iWorldRenderer.pos(f + floatValue4, floatValue, 0.0).tex((floatValue2 + floatValue4) * floatValue8, floatValue3 * floatValue9).endVertex();
        iWorldRenderer.pos(f, floatValue, 0.0).tex(floatValue2 * floatValue8, floatValue3 * floatValue9).endVertex();
        tessellator.func_78381_a();
    }

    public static void the(
            double d,
            double doubleValue,
            double doubleValue2,
            double doubleValue3,
            int intValue,
            int intValue2) {
        RenderUtils.be(d, doubleValue, d + doubleValue2, doubleValue + doubleValue3, intValue, intValue2);
    }

    public static void be(
            double d,
            double doubleValue,
            double doubleValue2,
            double doubleValue3,
            int intValue,
            int intValue2) {
        float floatValue = (float) (intValue >> 24 & 255) / 255.0F;
        float floatValue2 = (float) (intValue >> 16 & 255) / 255.0F;
        float floatValue3 = (float) (intValue >> 8 & 255) / 255.0F;
        float floatValue4 = (float) (intValue & 255) / 255.0F;
        float floatValue5 = (float) (intValue2 >> 24 & 255) / 255.0F;
        float floatValue6 = (float) (intValue2 >> 16 & 255) / 255.0F;
        float floatValue7 = (float) (intValue2 >> 8 & 255) / 255.0F;
        float floatValue8 = (float) (intValue2 & 255) / 255.0F;
        GlStateManager.func_179090_x();
        GlStateManager.func_179147_l();
        GlStateManager.func_179118_c();
        GlStateManager.func_179120_a(770, 771, 1, 0);
        GlStateManager.func_179103_j(7425);
        Tessellator tessellator = Tessellator.func_178181_a();

        IWorldRenderer iWorldRenderer = LiquidBounce.INSTANCE.getWrapper().getClassProvider().getTessellatorInstance().getWorldRenderer();
        iWorldRenderer.begin(7, MinecraftInstance.classProvider.getVertexFormatEnum(WDefaultVertexFormats.POSITION_COLOR));
        iWorldRenderer.pos(doubleValue2, doubleValue, the).color(floatValue2, floatValue3, floatValue4, floatValue).endVertex();
        iWorldRenderer.pos(d, doubleValue, the).color(floatValue2, floatValue3, floatValue4, floatValue).endVertex();
        iWorldRenderer.pos(d, doubleValue3, the).color(floatValue6, floatValue7, floatValue8, floatValue5).endVertex();
        iWorldRenderer.pos(doubleValue2, doubleValue3, the).color(floatValue6, floatValue7, floatValue8, floatValue5).endVertex();
        tessellator.func_78381_a();
        GlStateManager.func_179103_j(7424);
        GlStateManager.func_179084_k();
        GlStateManager.func_179141_d();
        GlStateManager.func_179098_w();
    }

    public static void and(
            double d,
            double doubleValue,
            double doubleValue2,
            double doubleValue3,
            int intValue,
            int intValue2) {
        RenderUtils.of(d, doubleValue, d + doubleValue2, doubleValue + doubleValue3, intValue, intValue2);
    }

    public static void of(
            double d,
            double doubleValue,
            double doubleValue2,
            double doubleValue3,
            int intValue,
            int intValue2) {
        float floatValue = (float) (intValue >> 24 & 255) / 255.0F;
        float floatValue2 = (float) (intValue >> 16 & 255) / 255.0F;
        float floatValue3 = (float) (intValue >> 8 & 255) / 255.0F;
        float floatValue4 = (float) (intValue & 255) / 255.0F;
        float floatValue5 = (float) (intValue2 >> 24 & 255) / 255.0F;
        float floatValue6 = (float) (intValue2 >> 16 & 255) / 255.0F;
        float floatValue7 = (float) (intValue2 >> 8 & 255) / 255.0F;
        float floatValue8 = (float) (intValue2 & 255) / 255.0F;
        GlStateManager.func_179090_x();
        GlStateManager.func_179147_l();
        GlStateManager.func_179118_c();
        GlStateManager.func_179120_a(770, 771, 1, 0);
        GlStateManager.func_179103_j(7425);

        ITessellator iTessellator = LiquidBounce.INSTANCE.getWrapper().getClassProvider().getTessellatorInstance();
        IWorldRenderer iWorldRenderer = iTessellator.getWorldRenderer();
        iWorldRenderer.begin(7, MinecraftInstance.classProvider.getVertexFormatEnum(WDefaultVertexFormats.POSITION_COLOR));
        iWorldRenderer.pos(doubleValue2, doubleValue, the).color(floatValue6, floatValue7, floatValue8, floatValue5).endVertex();
        iWorldRenderer.pos(d, doubleValue, the).color(floatValue2, floatValue3, floatValue4, floatValue).endVertex();
        iWorldRenderer.pos(d, doubleValue3, the).color(floatValue2, floatValue3, floatValue4, floatValue).endVertex();
        iWorldRenderer.pos(doubleValue2, doubleValue3, the).color(floatValue6, floatValue7, floatValue8, floatValue5).endVertex();
        iTessellator.draw();
        GlStateManager.func_179103_j(7424);
        GlStateManager.func_179084_k();
        GlStateManager.func_179141_d();
        GlStateManager.func_179098_w();
    }

    public static void the(double d, double doubleValue, double doubleValue2, double doubleValue3) {
        IScaledResolution iScaledResolution = LiquidBounce.INSTANCE.getWrapper().getClassProvider().createScaledResolution(GuiRuntimeContext.of);
        double scaleFactor = iScaledResolution.getScaleFactor();
        double doubleValue4 = doubleValue3 * scaleFactor;
        double doubleValue5 = ((double) iScaledResolution.getScaledHeight() - doubleValue) * scaleFactor;
        double doubleValue6 = d * scaleFactor;
        double doubleValue7 = doubleValue2 * scaleFactor;
        GL11.glScissor((int) doubleValue6, (int)(doubleValue5 - doubleValue4), (int) doubleValue7, (int) doubleValue4);
    }

    public static int the(int intValue, int intValue2, float f) {
        f = Math.min(1.0f, Math.max(0.0f, f));

        return RenderUtils.the(new Color(intValue), new Color(intValue2), f).getRGB();
    }

    public static void the(
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3,
            float floatValue4,
            int intValue) {
        RenderUtils.the((double)(f + floatValue4), (double)(floatValue + floatValue4), floatValue4, intValue);
        RenderUtils.the((double)(f + floatValue2 - floatValue4), (double)(floatValue + floatValue4), floatValue4, intValue);
        RenderUtils.the((double)(f + floatValue4), (double)(floatValue + floatValue3 - floatValue4), floatValue4, intValue);
        RenderUtils.the((double)(f + floatValue2 - floatValue4), (double)(floatValue + floatValue3 - floatValue4), floatValue4, intValue);
        RenderUtils.the((double)(f + floatValue4), (double) floatValue, (double)(floatValue2 - floatValue4 * 2.0f), (double) floatValue3, intValue);
        RenderUtils.the((double) f, (double)(floatValue + floatValue4), (double) floatValue2, (double)(floatValue3 - floatValue4 * 2.0f), intValue);
    }

    public static Color the(Color color, float f) {
        Color color2;

        color2 =
                new Color(
                        Math.max((int) ((float) color.getRed() * f), 0),
                        Math.max((int) ((float) color.getGreen() * f), 0),
                        Math.max((int) ((float) color.getBlue() * f), 0),
                        color.getAlpha());
        return color2;
    }

    public static void the(
            float f, float floatValue, float floatValue2, Animation someone2, int intValue) {
        GL11.glTranslatef(f, floatValue, 0.0f);
        GlStateScopes.the(
                () ->
                        GlStateScopes.the(
                                5,
                                () -> {
                                    RenderUtils.the(intValue);
                                    Animation someone3 = someone2;
                                    Double d = RenderUtils.the(0.0, (double) floatValue2 / 2.0D, someone3.have());
                                    double doubleValue = ((Number) d).doubleValue();
                                    Animation someone4 = someone2;
                                    if (someone4.have() >= 0.48D) {
                                        Animation someone5 = someone2;
                                        Double doubleValue2 = RenderUtils.the((double) floatValue2 / 2.0D, 0.0, someone5.have());
                                        GL11.glVertex2d(floatValue2 / 2.0f, ((Number) doubleValue2).doubleValue());
                                    }
                                    GL11.glVertex2d(0.0, doubleValue);
                                    Animation someone6 = someone2;
                                    if (someone6.have() < 0.48D) {
                                        Animation someone7 = someone2;
                                        Double doubleValue3 = RenderUtils.the((double) floatValue2 / 2.0D, 0.0, someone7.have());
                                        GL11.glVertex2d(floatValue2 / 2.0f, ((Number) doubleValue3).doubleValue());
                                    }
                                    GL11.glVertex2d(floatValue2, doubleValue);
                                }));
        GL11.glTranslatef(-f, -floatValue, 0.0f);
    }

    public static Color the(Color color, Color color2, float f) {
        Color color3;
        f = Math.min(1.0f, Math.max(0.0f, f));

        color3 =
                new Color(
                        RenderUtils.the(color.getRed(), color2.getRed(), (double) f),
                        RenderUtils.the(color.getGreen(), color2.getGreen(), (double) f),
                        RenderUtils.the(color.getBlue(), color2.getBlue(), (double) f),
                        RenderUtils.the(color.getAlpha(), color2.getAlpha(), (double) f));
        return color3;
    }

    public static int the(int intValue, int intValue2, double d) {
        return ((Number) RenderUtils.the((double) intValue, (double) intValue2, (double)((float) d))).intValue();
    }

    public static Double the(double d, double doubleValue, double doubleValue2) {
        return d + (doubleValue - d) * doubleValue2;
    }

    public static boolean the(
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3,
            int intValue,
            int intValue2) {
        return (float) intValue >= f && (float) intValue2 >= floatValue && (float) intValue < f + floatValue2 && (float) intValue2 < floatValue + floatValue3;
    }

    public static Color be(Color color, float f) {
        f = Math.min(1.0f, Math.max(0.0f, f));

        return new Color(color.getRed(), color.getGreen(), color.getBlue(), (int)((float) color.getAlpha() * f));
    }

    public static int the(int intValue, float f) {
        return RenderUtils.be(new Color(intValue), f).getRGB();
    }

    public static void the(double d, double doubleValue, float f, int intValue) {
        RenderUtils.the(intValue);
        GlStateScopes.the(
                () -> {
                    GL11.glEnable(2832);
                    GL11.glHint(3153, 4354);
                    GL11.glPointSize(f * (float)(2 * GuiRuntimeContext.of.getGameSettings().getGuiScale()));
                    GlStateScopes.the(0, () -> GL11.glVertex2d(d, doubleValue));
                });
    }

    public static double be(double d, double doubleValue, double doubleValue2) {
        double doubleValue3;
        boolean flag;

        boolean flag2 = flag = d > doubleValue;
        if (!(doubleValue2 < 0.0)) {
            if (doubleValue2 > 1.0) {
                doubleValue2 = 1.0;
            }
        } else {
            doubleValue2 = 0.0;
        }

        double doubleValue4 = (Math.max(d, doubleValue) - Math.min(d, doubleValue)) * doubleValue2;
        if (flag) {
            doubleValue3 = doubleValue4;
            return doubleValue + doubleValue3;
        }
        doubleValue3 = -doubleValue4;
        return doubleValue + doubleValue3;
    }

    public static void the(
            float f, float floatValue, float floatValue2, Color color, float floatValue3) {
        RenderUtils.the(0.0f);
        GL11.glShadeModel(7425);
        GlStateScopes.the(
                () ->
                        GlStateScopes.the(
                                6,
                                () -> {
                                    Color color2 = color;
                                    RenderUtils.be(color2.getRGB(), floatValue3);
                                    GL11.glVertex2d(f, floatValue);
                                    Color color3 = color;
                                    RenderUtils.be(color3.getRGB(), 0.0f);
                                    int intValue = 0;
                                    for (; (intValue <= 100); intValue++) {
                                        double d = (double) intValue * 0.06283D + 3.1415D;
                                        double doubleValue = Math.sin(d) * (double) floatValue2;
                                        double doubleValue2 = Math.cos(d) * (double) floatValue2;
                                        GL11.glVertex2d((double) f + doubleValue, (double) floatValue + doubleValue2);
                                    }
                                    return;
                                }));
        GL11.glShadeModel(7424);
        RenderUtils.the(1.0f);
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

    public static void the(float f, float floatValue, float floatValue2, Runnable runnable) {
        GL11.glPushMatrix();
        GL11.glTranslatef(f, floatValue, 0.0f);
        GL11.glScalef(floatValue2, floatValue2, 1.0f);
        GL11.glTranslatef(-f, -floatValue, 0.0f);
        runnable.run();
        GL11.glPopMatrix();
    }

    public static void the() {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }

    public static void the(
            double d, double doubleValue, double doubleValue2, double doubleValue3, int intValue) {
        RenderUtils.the();
        GlStateScopes.the(
                () ->
                        GlStateScopes.the(
                                7,
                                () -> {
                                    RenderUtils.the(intValue);
                                    GL11.glVertex2d(d, doubleValue);
                                    GL11.glVertex2d(d, doubleValue + doubleValue3);
                                    GL11.glVertex2d(d + doubleValue2, doubleValue + doubleValue3);
                                    GL11.glVertex2d(d + doubleValue2, doubleValue);
                                }));
    }

    public static void be(int intValue, float f) {
        GlStateManager.func_179131_c((float)(intValue >> 16 & 0xFF) / 255.0F, (float)(intValue >> 8 & 0xFF) / 255.0F, (float)(intValue & 0xFF) / 255.0F, f);
    }

    public static void the(float f) {
        GlStateManager.func_179141_d();
        GlStateManager.func_179092_a(516, (float) ((double) f * 0.01D));
    }

    public static void the(int intValue) {
        RenderUtils.be(intValue, (float) (intValue >> 24 & 0xFF) / 255.0F);
    }
}
