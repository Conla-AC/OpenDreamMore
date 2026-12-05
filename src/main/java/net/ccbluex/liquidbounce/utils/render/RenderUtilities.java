package net.ccbluex.liquidbounce.utils.render;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import javax.imageio.ImageIO;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.enums.WDefaultVertexFormats;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.render.ITessellator;
import net.ccbluex.liquidbounce.api.minecraft.client.render.IWorldRenderer;
import net.ccbluex.liquidbounce.api.minecraft.renderer.entity.IRenderManager;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.api.minecraft.util.IResourceLocation;
import net.ccbluex.liquidbounce.api.minecraft.util.IScaledResolution;
import net.ccbluex.liquidbounce.api.minecraft.util.ITimer;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3i;
import net.ccbluex.liquidbounce.features.module.modules.render.CustomColor;
import net.ccbluex.liquidbounce.features.module.modules.render.HUD;
import net.ccbluex.liquidbounce.ui.animation.easing.DirectedAnimation;
import net.ccbluex.liquidbounce.ui.font.managed.FontCatalog;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL14;

public final class RenderUtilities extends MinecraftInstance {
    private static final Map<Integer, Boolean> and;
    private static final int[] of;
    public static int the;
    public static Framebuffer be;

    public static void drawBorderedRect(
            double d, double doubleValue, double doubleValue2, double doubleValue3, int intValue) {
        GlStateManager.func_179117_G();
        GL11.glEnable(3042);
        GL11.glEnable(2848);
        RenderUtilities.and(d, doubleValue, doubleValue2, doubleValue3, intValue);
        GL11.glScalef(0.5F, 0.5F, 0.5F);
        RenderUtilities.and(d * 2.0D - 1.0, doubleValue * 2.0D, d * 2.0D, doubleValue3 * 2.0D - 1.0, intValue);
        RenderUtilities.and(d * 2.0D, doubleValue * 2.0D - 1.0, doubleValue2 * 2.0D, doubleValue * 2.0D, intValue);
        RenderUtilities.and(doubleValue2 * 2.0D, doubleValue * 2.0D, doubleValue2 * 2.0D + 1.0, doubleValue3 * 2.0D - 1.0, intValue);
        GL11.glDisable(3042);
        GL11.glScalef(2.0f, 2.0f, 2.0f);
    }

    public static int the() {
        return new ScaledResolution(Minecraft.func_71410_x()).func_78328_b();
    }

    public static int be() {
        return new ScaledResolution(Minecraft.func_71410_x()).func_78326_a();
    }

    public static void the(int intValue) {
        GL11.glEnable(intValue);
    }

    public static void be(int intValue) {
        GL11.glDisable(intValue);
    }

    public static void and() {
        RenderUtilities.the(3042);
        GL11.glBlendFunc(770, 771);
        RenderUtilities.be(3553);
        RenderUtilities.be(2884);
        GlStateManager.func_179118_c();
        GlStateManager.func_179097_i();
    }

    public static void drawGradientRect(
            double d,
            double doubleValue,
            double doubleValue2,
            double doubleValue3,
            boolean flag,
            int intValue,
            int intValue2) {
        GL11.glDisable(3553);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        GL11.glShadeModel(7425);
        GL11.glBegin(7);
        RenderUtilities.that(intValue);
        if (!flag) {
            GL11.glVertex2d(d, doubleValue);
            RenderUtilities.that(intValue2);
            GL11.glVertex2d(d, doubleValue3);
            GL11.glVertex2d(doubleValue2, doubleValue3);
            RenderUtilities.that(intValue);
            GL11.glVertex2d(doubleValue2, doubleValue);
        } else {
            GL11.glVertex2d(d, doubleValue);
            GL11.glVertex2d(d, doubleValue3);
            RenderUtilities.that(intValue2);
            GL11.glVertex2d(doubleValue2, doubleValue3);
            GL11.glVertex2d(doubleValue2, doubleValue);
        }
        GL11.glEnd();
        GL11.glDisable(3042);
        GL11.glShadeModel(7424);
        GL11.glEnable(3553);
    }

    public static void drawTexture(
            int intValue,
            int intValue2,
            int intValue3,
            int intValue4,
            ResourceLocation resourceLocation) {
        new ScaledResolution(Minecraft.func_71410_x());
        GL11.glDisable(2929);
        GL11.glEnable(3042);
        GL11.glDepthMask(false);
        OpenGlHelper.func_148821_a(770, 771, 1, 0);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        Minecraft.func_71410_x().func_110434_K().func_110577_a(resourceLocation);
        Gui.func_146110_a(intValue, intValue2, 0.0f, 0.0f, intValue3, intValue4, intValue3, intValue4);
        GL11.glDepthMask(true);
        GL11.glDisable(3042);
        GL11.glEnable(2929);
    }

    public static void the(
            int intValue,
            int intValue2,
            int intValue3,
            int intValue4,
            ResourceLocation resourceLocation,
            File file) {
        try {
            Object value = new FileInputStream(file);
            new ScaledResolution(Minecraft.func_71410_x());
            GL11.glDisable(2929);
            GL11.glEnable(3042);
            GL11.glDepthMask(false);
            OpenGlHelper.func_148821_a(770, 771, 1, 0);
            GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
            if (MinecraftInstance.mc.getTextureManager().getTexture(resourceLocation) == null) {
                MinecraftInstance.mc.getTextureManager().loadTexture(resourceLocation, new DynamicTexture(ImageIO.read((InputStream) value)));
            }
            MinecraftInstance.mc.getTextureManager().bindTexture(resourceLocation);
            Gui.func_146110_a(intValue, intValue2, 0.0f, 0.0f, intValue3, intValue4, intValue3, intValue4);
            GL11.glDepthMask(true);
            GL11.glDisable(3042);
            GL11.glEnable(2929);
            return;
        } catch (Exception exception) {
            Object exception2 = exception;
            ((Throwable) exception2).printStackTrace();
        }
    }

    public static void of() {
        GL11.glDisable(2929);
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glDepthMask(true);
        GL11.glEnable(2848);
        GL11.glHint(3154, 4354);
        GL11.glHint(3155, 4354);
    }

    public static void a() {
        int intValue;

        intValue = 3553;
        GL11.glEnable(intValue);
        GL11.glDisable(3042);
        GL11.glEnable(2929);
        GL11.glDisable(2848);
        GL11.glHint(3154, 4352);
        GL11.glHint(3155, 4352);
    }

    public static void in() {
        GL11.glEnable(3042);

        GL11.glDisable(2884);

        GL11.glDisable(3553);

        GL11.glEnable(2848);

        GL11.glBlendFunc(770, 771);
        GL11.glLineWidth(1.0F);
    }

    public static void the(Runnable runnable) {
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        GL11.glDisable(3553);
        runnable.run();
        GL11.glEnable(3553);
        GlStateManager.func_179084_k();
    }

    public static Double the(double d, double doubleValue, double doubleValue2) {
        return d + (doubleValue - d) * doubleValue2;
    }

    public static void the(
            float f,
            float floatValue,
            float floatValue2,
            DirectedAnimation director2,
            int intValue) {
        GL11.glTranslatef(f, floatValue, 0.0f);
        RenderUtilities.the(
                () ->
                        GlStateScopes.the(
                                5,
                                () -> {
                                    RenderUtilities.that(intValue);
                                    DirectedAnimation director3 = director2;
                                    Double d = RenderUtilities.the(0.0, (double) floatValue2 / 2.0D, director3.have());
                                    double doubleValue = ((Number) d).doubleValue();
                                    DirectedAnimation director4 = director2;
                                    if (director4.have() >= 0.48D) {
                                        DirectedAnimation director5 = director2;
                                        Double doubleValue2 = RenderUtilities.the((double) floatValue2 / 2.0D, 0.0, director5.have());
                                        GL11.glVertex2d(floatValue2 / 2.0f, ((Number) doubleValue2).doubleValue());
                                    }
                                    GL11.glVertex2d(0.0, doubleValue);
                                    DirectedAnimation director6 = director2;
                                    if (director6.have() < 0.48D) {
                                        DirectedAnimation director7 = director2;
                                        Double doubleValue3 = RenderUtilities.the((double) floatValue2 / 2.0D, 0.0, director7.have());
                                        GL11.glVertex2d(floatValue2 / 2.0f, ((Number) doubleValue3).doubleValue());
                                    }
                                    GL11.glVertex2d(floatValue2, doubleValue);
                                }));
        GL11.glTranslatef(-f, -floatValue, 0.0f);
    }

    public static void to() {
        GL11.glDisable(3042);
        GL11.glEnable(2884);
        GL11.glEnable(3553);
        GL11.glDisable(2848);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179103_j(7424);
        GlStateManager.func_179084_k();
        GlStateManager.func_179098_w();
    }

    public static void the(
            float f, float floatValue, float floatValue2, float floatValue3, int intValue) {
        float floatValue4 = (float) (intValue >> 24 & 0xFF) / 255.0F;
        float floatValue5 = (float) (intValue >> 16 & 0xFF) / 255.0F;
        float floatValue6 = (float) (intValue >> 8 & 0xFF) / 255.0F;
        float floatValue7 = (float) (intValue & 0xFF) / 255.0F;
        Tessellator tessellator = Tessellator.func_178181_a();
        BufferBuilder bufferBuilder = tessellator.func_178180_c();
        GlStateManager.func_179147_l();
        GlStateManager.func_179090_x();
        GlStateManager.func_179120_a(770, 771, 1, 0);
        GlStateManager.func_179131_c(floatValue5, floatValue6, floatValue7, floatValue4);
        bufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181705_e);
        bufferBuilder.func_181662_b(f, floatValue + floatValue3, 0.0).func_181675_d();
        bufferBuilder.func_181662_b(f + floatValue2, floatValue + floatValue3, 0.0).func_181675_d();
        bufferBuilder.func_181662_b(f + floatValue2, floatValue, 0.0).func_181675_d();
        bufferBuilder.func_181662_b(f, floatValue, 0.0).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179098_w();
        GlStateManager.func_179084_k();
    }

    public static void the(
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3,
            float floatValue4,
            int intValue,
            float floatValue5,
            int intValue2) {
        double d;
        int intValue3;

        if (intValue == 0xFFFFFF) {
            intValue = -65794;
        }
        if (intValue2 == 0xFFFFFF) {
            intValue2 = -65794;
        }
        if (floatValue4 < 0.0f) {
            floatValue4 = 0.0f;
        }
        if (floatValue4 > floatValue2 / 2.0f) {
            floatValue4 = floatValue2 / 2.0f;
        }
        if (floatValue4 > floatValue3 / 2.0f) {
            floatValue4 = floatValue3 / 2.0f;
        }
        RenderUtilities.the(f + floatValue4, floatValue + floatValue4, floatValue2 - floatValue4 * 2.0f, floatValue3 - floatValue4 * 2.0f, intValue);
        RenderUtilities.the(f + floatValue4, floatValue, floatValue2 - floatValue4 * 2.0f, floatValue4, intValue);
        RenderUtilities.the(f + floatValue4, floatValue + floatValue3 - floatValue4, floatValue2 - floatValue4 * 2.0f, floatValue4, intValue);
        RenderUtilities.the(f, floatValue + floatValue4, floatValue4, floatValue3 - floatValue4 * 2.0f, intValue);
        RenderUtilities.the(f + floatValue2 - floatValue4, floatValue + floatValue4, floatValue4, floatValue3 - floatValue4 * 2.0f, intValue);
        RenderUtilities.in();
        RenderUtilities.that(intValue);
        GL11.glBegin(6);
        float floatValue6 = f + floatValue4;
        float floatValue7 = floatValue + floatValue4;
        GL11.glVertex2d(floatValue6, floatValue7);
        int intValue4 = (int) Math.min(Math.max(floatValue4, 10.0F), 90.0F);
        for (intValue3 = 0; intValue3 < intValue4 + 1; ++intValue3) {
            d = 6.283185307179586D * (double) (intValue3 + 180) / (double) (intValue4 * 4);
            GL11.glVertex2d((double) floatValue6 + Math.sin(d) * (double) floatValue4, (double) floatValue7 + Math.cos(d) * (double) floatValue4);
        }
        GL11.glEnd();
        GL11.glBegin(6);
        floatValue6 = f + floatValue2 - floatValue4;
        floatValue7 = floatValue + floatValue4;
        GL11.glVertex2d(floatValue6, floatValue7);
        intValue4 = (int) Math.min(Math.max(floatValue4, 10.0F), 90.0F);
        for (intValue3 = 0; intValue3 < intValue4 + 1; intValue3 += 32) {
            d = 6.283185307179586D * (double) (intValue3 + 90) / (double) (intValue4 * 4);
            GL11.glVertex2d((double) floatValue6 + Math.sin(d) * (double) floatValue4, (double) floatValue7 + Math.cos(d) * (double) floatValue4);
            intValue3 -= 31;
        }
        GL11.glEnd();
        GL11.glBegin(6);
        floatValue6 = f + floatValue4;
        floatValue7 = floatValue + floatValue3 - floatValue4;
        GL11.glVertex2d(floatValue6, floatValue7);
        intValue4 = (int) Math.min(Math.max(floatValue4, 10.0F), 90.0F);
        for (intValue3 = 0; intValue3 < intValue4 + 1; intValue3 -= 18) {
            d = 6.283185307179586D * (double) (intValue3 + 270) / (double) (intValue4 * 4);
            GL11.glVertex2d((double) floatValue6 + Math.sin(d) * (double) floatValue4, (double) floatValue7 + Math.cos(d) * (double) floatValue4);
            intValue3 += 19;
        }
        GL11.glEnd();
        GL11.glBegin(6);
        floatValue6 = f + floatValue2 - floatValue4;
        floatValue7 = floatValue + floatValue3 - floatValue4;
        GL11.glVertex2d(floatValue6, floatValue7);
        intValue4 = (int) Math.min(Math.max(floatValue4, 10.0F), 90.0F);
        for (intValue3 = 0; intValue3 < intValue4 + 1; intValue3 += 16) {
            d = 6.283185307179586D * (double) intValue3 / (double) (intValue4 * 4);
            GL11.glVertex2d((double) floatValue6 + Math.sin(d) * (double) floatValue4, (double) floatValue7 + Math.cos(d) * (double) floatValue4);
            intValue3 -= 15;
        }
        GL11.glEnd();
        RenderUtilities.that(intValue2);
        GL11.glLineWidth(floatValue5);
        GL11.glBegin(3);
        floatValue6 = f + floatValue4;
        floatValue7 = floatValue + floatValue4;
        for (intValue3 = intValue4 = (int) Math.min(Math.max(floatValue4, 10.0F), 90.0F);
                intValue3 >= 0;
                --intValue3) {
            d = 6.283185307179586D * (double) (intValue3 + 180) / (double) (intValue4 * 4);
            GL11.glVertex2d((double) floatValue6 + Math.sin(d) * (double) floatValue4, (double) floatValue7 + Math.cos(d) * (double) floatValue4);
        }
        GL11.glVertex2d(f + floatValue4, floatValue);
        GL11.glVertex2d(f + floatValue2 - floatValue4, floatValue);
        floatValue6 = f + floatValue2 - floatValue4;
        floatValue7 = floatValue + floatValue4;
        for (intValue3 = intValue4; intValue3 >= 0; --intValue3) {
            d = 6.283185307179586D * (double) (intValue3 + 90) / (double) (intValue4 * 4);
            GL11.glVertex2d((double) floatValue6 + Math.sin(d) * (double) floatValue4, (double) floatValue7 + Math.cos(d) * (double) floatValue4);
        }
        GL11.glVertex2d(f + floatValue2, floatValue + floatValue4);
        GL11.glVertex2d(f + floatValue2, floatValue + floatValue3 - floatValue4);
        floatValue6 = f + floatValue2 - floatValue4;
        floatValue7 = floatValue + floatValue3 - floatValue4;
        for (intValue3 = intValue4; intValue3 >= 0; --intValue3) {
            d = 6.283185307179586D * (double) intValue3 / (double) (intValue4 * 4);
            GL11.glVertex2d((double) floatValue6 + Math.sin(d) * (double) floatValue4, (double) floatValue7 + Math.cos(d) * (double) floatValue4);
        }
        GL11.glVertex2d(f + floatValue2 - floatValue4, floatValue + floatValue3);
        GL11.glVertex2d(f + floatValue4, floatValue + floatValue3);
        floatValue6 = f + floatValue4;
        floatValue7 = floatValue + floatValue3 - floatValue4;
        intValue3 = intValue4;
        while (true) {
            if (intValue3 < 0) {
                GL11.glVertex2d(f, floatValue + floatValue3 - floatValue4);
                GL11.glVertex2d(f, floatValue + floatValue4);
                GL11.glEnd();
                RenderUtilities.to();
                return;
            }
            d = 6.283185307179586D * (double) (intValue3 + 270) / (double) (intValue4 * 4);
            GL11.glVertex2d((double) floatValue6 + Math.sin(d) * (double) floatValue4, (double) floatValue7 + Math.cos(d) * (double) floatValue4);
            --intValue3;
        }
    }

    public static void the(
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3,
            int intValue,
            int intValue2) {
        RenderUtilities.of();
        GL11.glShadeModel(7425);
        GL11.glBegin(7);
        RenderUtilities.have(intValue);
        GL11.glVertex2f(f, floatValue3);
        GL11.glVertex2f(floatValue2, floatValue3);
        RenderUtilities.have(intValue2);
        GL11.glVertex2f(floatValue2, floatValue);
        GL11.glVertex2f(f, floatValue);
        GL11.glEnd();
        GL11.glShadeModel(7424);
        RenderUtilities.a();
    }

    public static void have() {
        GlStateManager.func_179141_d();
        GlStateManager.func_179126_j();
        RenderUtilities.the(2884);
        RenderUtilities.the(3553);
        RenderUtilities.be(3042);
        RenderUtilities.be(Color.white);
    }

    public static void it() {
        RenderUtilities.the(2881);
        RenderUtilities.the(2848);
        RenderUtilities.the(2832);
    }

    public static Color the(int intValue, int intValue2, Color color, Color color2, boolean flag) {
        int intValue3 = (int) ((System.currentTimeMillis() / intValue + intValue2) % 360L);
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
            color3 = ColorBlendUtils.of(color, color2, intValue3 / 360.0F);
        } else {
            float floatValue2 = intValue3;

            color3 = ColorBlendUtils.and(color, color2, floatValue2 / 360.0F);
        }

        return color3;
    }

    public static int and(int intValue) {
        int intValue2 = intValue >> 16 & 255;
        int intValue3 = intValue >> 8 & 255;
        int intValue4 = intValue & 255;

        return (intValue2 & 255) << 16 | (intValue3 & 255) << 8 | intValue4 & 255 | 0xFF000000;
    }

    public static int the(int intValue, float f) {
        int intValue2 = (int) ((float) (intValue >> 16 & 255) * f);
        int intValue3 = (int) ((float) (intValue >> 8 & 255) * f);
        int intValue4 = (int) ((float) (intValue & 255) * f);
        int intValue5 = intValue >> 24 & 255;
        return (intValue2 & 255) << 16 | (intValue3 & 255) << 8 | intValue4 & 255 | (intValue5 & 255) << 24;
    }

    public static void the(float f, float floatValue, float floatValue2, float floatValue3) {
        RenderUtilities.of(f, floatValue, floatValue2, floatValue3, RenderUtilities.and(0xFFFFFF));
        boolean flag = false;
        while (floatValue < floatValue3) {
            flag = !flag;
            float floatValue4 = f + (float) (flag ? 1 : 0);
            while (true) {
                float floatValue5;
                if ((floatValue5 =
                                        floatValue4 == floatValue2
                                                ? 0
                                                : (floatValue4 < floatValue2 ? -1 : 1))
                                >= 0
                        && floatValue5 >= 0) break;
                if (floatValue4 <= floatValue2 - 1.0f) {
                    RenderUtilities.of(floatValue4, floatValue, floatValue4 + 1.0f, floatValue + 1.0f, RenderUtilities.and(0x808080));
                }
                floatValue4 += 2.0f;
            }
            floatValue += 1.0f;
        }
        return;
    }

    public static void the(
            double d,
            double doubleValue,
            double doubleValue2,
            double doubleValue3,
            double doubleValue4,
            int intValue,
            int intValue2) {
        RenderUtilities.of((float)(d + doubleValue4), (float)(doubleValue + doubleValue4), (float)(doubleValue2 - doubleValue4), (float)(doubleValue3 - doubleValue4), intValue);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        RenderUtilities.of((float)(d + doubleValue4), (float) doubleValue, (float)(doubleValue2 - doubleValue4), (float)(doubleValue + doubleValue4), intValue2);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        RenderUtilities.of((float) d, (float) doubleValue, (float)(d + doubleValue4), (float) doubleValue3, intValue2);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        RenderUtilities.of((float)(doubleValue2 - doubleValue4), (float) doubleValue, (float) doubleValue2, (float) doubleValue3, intValue2);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        RenderUtilities.of((float)(d + doubleValue4), (float)(doubleValue3 - doubleValue4), (float)(doubleValue2 - doubleValue4), (float) doubleValue3, intValue2);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }

    public static void the(
            int intValue, int intValue2, int intValue3, IEntityLivingBase iEntityLivingBase) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179142_g();
        GlStateManager.func_179137_b(intValue, intValue2, 50.0D);
        GlStateManager.func_179152_a(-intValue3, intValue3, intValue3);
        GlStateManager.func_179114_b(180.0F, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179114_b(135.0F, 0.0f, 1.0f, 0.0f);
        RenderHelper.func_74519_b();
        GlStateManager.func_179114_b(-135.0F, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179137_b(0.0, 0.0, 0.0);
        float f = iEntityLivingBase.getRenderYawOffset();
        float rotationYaw = iEntityLivingBase.getRotationYaw();
        float rotationPitch = iEntityLivingBase.getRotationPitch();
        float prevRotationYawHead = iEntityLivingBase.getPrevRotationYawHead();
        float rotationYawHead = iEntityLivingBase.getRotationYawHead();
        iEntityLivingBase.setRenderYawOffset(0.0f);
        iEntityLivingBase.setRotationYaw(0.0f);
        iEntityLivingBase.setRotationPitch(90.0F);
        iEntityLivingBase.setRotationYawHead(iEntityLivingBase.getRotationYaw());
        iEntityLivingBase.setPrevRotationYawHead(iEntityLivingBase.getRotationYaw());
        IRenderManager iRenderManager = MinecraftInstance.mc.getRenderManager();
        iRenderManager.setPlayerViewY(180.0F);
        iRenderManager.setRenderShadow(false);
        iRenderManager.renderEntityWithPosYaw(iEntityLivingBase, 0.0, 0.0, 0.0, 0.0f, 1.0f);
        iRenderManager.setRenderShadow(true);
        iEntityLivingBase.setRenderYawOffset(f);
        iEntityLivingBase.setRotationYaw(rotationYaw);
        iEntityLivingBase.setRotationPitch(rotationPitch);
        iEntityLivingBase.setPrevRotationYawHead(prevRotationYawHead);
        iEntityLivingBase.setRotationYawHead(rotationYawHead);
        GlStateManager.func_179121_F();
        RenderHelper.func_74518_a();
        GlStateManager.func_179101_C();
        GlStateManager.func_179138_g(OpenGlHelper.field_77476_b);
        GlStateManager.func_179090_x();
        GlStateManager.func_179138_g(OpenGlHelper.field_77478_a);
    }

    public static void I() {
        RenderUtilities.be(2832);
        RenderUtilities.be(2848);
        RenderUtilities.be(2881);
    }

    public static void of(int intValue) {
        GL11.glBegin(intValue);
    }

    public static void that() {
        GL11.glEnd();
    }

    public static void the(double d, double doubleValue) {
        GL11.glVertex2d(d, doubleValue);
    }

    public static void be(double d, double doubleValue) {
        GL11.glTranslated(d, doubleValue, 0.0);
    }

    public static void and(double d, double doubleValue) {
        GL11.glScaled(d, doubleValue, 1.0);
    }

    public static void the(double d, double doubleValue, double doubleValue2, double doubleValue3) {
        GL11.glRotated(doubleValue3, d, doubleValue, doubleValue2);
    }

    public static void the(
            double d,
            double doubleValue,
            double doubleValue2,
            double doubleValue3,
            boolean flag,
            Color color,
            Color color2) {
        RenderUtilities.and();
        GL11.glShadeModel(7425);
        GlStateManager.func_179118_c();
        if (color != null) {
            RenderUtilities.be(color);
        }
        RenderUtilities.of(!flag ? 1 : 6);
        RenderUtilities.the(d, doubleValue);
        RenderUtilities.the(d, doubleValue + doubleValue3);
        if (color2 != null) {
            RenderUtilities.be(color2);
        }
        RenderUtilities.the(d + doubleValue2, doubleValue + doubleValue3);
        RenderUtilities.the(d + doubleValue2, doubleValue);
        RenderUtilities.that();
        GlStateManager.func_179141_d();
        GL11.glShadeModel(7424);
        RenderUtilities.have();
    }

    public static void the(
            double d,
            double doubleValue,
            double doubleValue2,
            double doubleValue3,
            Color color,
            Color color2) {
        RenderUtilities.the(d, doubleValue, doubleValue2, doubleValue3, true, color, color2);
    }

    public static double be(double d, double doubleValue, double doubleValue2) {
        float f = (float) (0.01D * doubleValue2);
        if (d < doubleValue) {
            if (!(d + (double) f < doubleValue)) return doubleValue;
            return d += (double) f;
        }
        if (!(d - (double) f > doubleValue)) {
            return doubleValue;
        }
        return d -= (double) f;
    }

    public static void be(
            float f, float floatValue, float floatValue2, float floatValue3, int intValue) {
        RenderUtilities.of(f + 1.0f, floatValue, floatValue2, floatValue3, intValue);
        RenderUtilities.and((double) f, (double) floatValue + 0.75D, (double) f, (double) floatValue3, intValue);
        RenderUtilities.and((double) f, (double)(floatValue + 1.0f), (double)(f + 1.0f), (double) floatValue3 - 0.5D, intValue);
        RenderUtilities.and((double) f - 0.75D, (double) floatValue + 1.5D, (double) f, (double) floatValue3 - 1.25D, intValue);
    }

    public static void the(
            double d,
            double doubleValue,
            double doubleValue2,
            double doubleValue3,
            int intValue,
            int intValue2) {
        float floatValue = (float) (intValue >> 24 & 255) / 230.0F;
        float floatValue2 = (float) (intValue >> 16 & 255) / 230.0F;
        float floatValue3 = (float) (intValue >> 8 & 255) / 230.0F;
        float floatValue4 = (float) (intValue & 255) / 230.0F;
        float floatValue5 = (float) (intValue2 >> 24 & 255) / 230.0F;
        float floatValue6 = (float) (intValue2 >> 16 & 255) / 230.0F;
        float floatValue7 = (float) (intValue2 >> 8 & 255) / 230.0F;
        float floatValue8 = (float) (intValue2 & 255) / 230.0F;
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        GL11.glShadeModel(7425);
        GL11.glPushMatrix();
        GL11.glBegin(7);
        GL11.glColor4f(floatValue2, floatValue3, floatValue4, floatValue);
        GL11.glVertex2d(d, doubleValue);
        GL11.glVertex2d(d, doubleValue3);
        GL11.glColor4f(floatValue6, floatValue7, floatValue8, floatValue5);
        GL11.glVertex2d(doubleValue2, doubleValue3);
        GL11.glVertex2d(doubleValue2, doubleValue);
        GL11.glEnd();
        GL11.glPopMatrix();
        GL11.glEnable(3553);
        GL11.glDisable(3042);
        GL11.glDisable(2848);
        GL11.glShadeModel(7424);
    }

    public static void the(int intValue, int intValue2, float f, float floatValue) {
        int intValue3 = 1;

        for (; ((float) intValue3 < 2.0f); intValue3++) {
            if (MinecraftInstance.mc.getDisplayWidth() / (intValue3 + 1) < 320) break;
            if (MinecraftInstance.mc.getDisplayHeight() / (intValue3 + 1) < 240) break;
        }
        GL11.glScissor(
                intValue * intValue3,
                (int)
                        ((float) MinecraftInstance.mc.getDisplayHeight()
                                - ((float) intValue2 + floatValue) * (float) intValue3),
                (int) (f * (float) intValue3),
                (int) (floatValue * (float) intValue3));
    }

    public static void a(int intValue) {
        float f = (float) (intValue >> 24 & 0xFF) / 255.0F;

        GL11.glColor4f((float)(intValue >> 16 & 0xFF) / 255.0F, (float)(intValue >> 8 & 0xFF) / 255.0F, (float)(intValue & 0xFF) / 255.0F, f);
    }

    public static void the(WBlockPos wBlockPos, Color color, boolean flag, boolean flag2, float f) {
        IRenderManager iRenderManager = MinecraftInstance.mc.getRenderManager();
        ITimer iTimer = MinecraftInstance.mc.getTimer();

        double d = (double) ((WVec3i) wBlockPos).getX() - iRenderManager.getRenderPosX();

        double doubleValue = (double) ((WVec3i) wBlockPos).getY() - iRenderManager.getRenderPosY();

        double doubleValue2 = (double) ((WVec3i) wBlockPos).getZ() - iRenderManager.getRenderPosZ();
        IAxisAlignedBB iAxisAlignedBB = MinecraftInstance.classProvider.createAxisAlignedBB(d, doubleValue, doubleValue2, d + 1.0, doubleValue + 1.0, doubleValue2 + 1.0);
        IBlock block = BlockUtils.getBlock(wBlockPos);
        if (block != null) {
            IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
            double doubleValue3 = player.getLastTickPosX() + (player.getPosX() - player.getLastTickPosX()) * (double) iTimer.getRenderPartialTicks();
            double doubleValue4 = player.getLastTickPosY() + (player.getPosY() - player.getLastTickPosY()) * (double) iTimer.getRenderPartialTicks();
            double doubleValue5 = player.getLastTickPosZ() + (player.getPosZ() - player.getLastTickPosZ()) * (double) iTimer.getRenderPartialTicks();
            iAxisAlignedBB =
                    block.getSelectedBoundingBox(MinecraftInstance.mc.getTheWorld(), MinecraftInstance.mc.getTheWorld().getBlockState(wBlockPos), wBlockPos).expand(
                                    0.0020000000949949026D,
                                    0.0020000000949949026D,
                                    0.0020000000949949026D).offset(-doubleValue3, -doubleValue4, -doubleValue5);
        }
        GL11.glBlendFunc(770, 771);
        RenderUtilities.it(3042);

        RenderUtilities.be(new int[] {3553, 2929});
        GL11.glDepthMask(false);
        if (flag2) {
            int alpha;

            int red = color.getRed();

            int green = color.getGreen();

            int blue = color.getBlue();

            if (color.getAlpha() != 255) {
                alpha = color.getAlpha();
            } else {
                alpha = !flag ? 35 : 26;
            }
            RenderUtilities.the(red, green, blue, alpha);
            RenderUtilities.be(iAxisAlignedBB);
        }
        if (flag) {
            GL11.glLineWidth(f);
            RenderUtilities.it(2848);
            RenderUtilities.the(color);
            RenderUtilities.the(iAxisAlignedBB);
        }
        GlStateManager.func_179117_G();
        GL11.glDepthMask(true);
        RenderUtilities.recoveredMethod_449bb3d6cafe();
    }

    public static void recoveredMethod_02d76c363b1a() {
        GL11.glEnable(3042);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        GL11.glDisable(3553);
        GL11.glDisable(2929);
        Minecraft.func_71410_x().field_71460_t.func_78479_a(Minecraft.func_71410_x().field_71428_T.field_194147_b, 0);
    }

    public static void you() {
        GL11.glDisable(3042);
        GL11.glEnable(3553);
        GL11.glDisable(2848);
        GL11.glDisable(3042);
        GL11.glEnable(2929);
    }

    public static void be(int intValue, boolean flag) {
        if (flag) {
            GL11.glEnable(intValue);
        } else {
            GL11.glDisable(intValue);
        }
    }

    public static int be(int intValue, float f) {
        Color color = new Color(intValue);

        float floatValue = 0.003921569F * (float) color.getRed();

        float floatValue2 = 0.003921569F * (float) color.getGreen();

        float floatValue3 = 0.003921569F * (float) color.getBlue();

        return new Color(floatValue, floatValue2, floatValue3, f).getRGB();
    }

    public static void and(
            float f, float floatValue, float floatValue2, float floatValue3, int intValue) {
        float floatValue4;

        if (f < floatValue2) {
            floatValue4 = f;
            f = floatValue2;
            floatValue2 = floatValue4;
        }
        if (floatValue < floatValue3) {
            floatValue4 = floatValue;
            floatValue = floatValue3;
            floatValue3 = floatValue4;
        }
        floatValue4 = (float) (intValue >> 24 & 0xFF) / 255.0F;
        float floatValue5 = (float) (intValue >> 16 & 0xFF) / 255.0F;
        float floatValue6 = (float) (intValue >> 8 & 0xFF) / 255.0F;
        float floatValue7 = (float) (intValue & 0xFF) / 255.0F;
        Tessellator tessellator = Tessellator.func_178181_a();
        BufferBuilder bufferBuilder = tessellator.func_178180_c();
        GlStateManager.func_179147_l();
        GlStateManager.func_179090_x();
        GlStateManager.func_179120_a(770, 771, 1, 0);
        GlStateManager.func_179131_c(floatValue5, floatValue6, floatValue7, floatValue4);
        bufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181705_e);
        bufferBuilder.func_181662_b(f, floatValue3, 0.0).func_181675_d();
        bufferBuilder.func_181662_b(floatValue2, floatValue3, 0.0).func_181675_d();
        bufferBuilder.func_181662_b(floatValue2, floatValue, 0.0).func_181675_d();
        bufferBuilder.func_181662_b(f, floatValue, 0.0).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179098_w();
        GlStateManager.func_179084_k();
    }

    public static void the(
            double d,
            double doubleValue,
            double doubleValue2,
            double doubleValue3,
            double doubleValue4,
            double doubleValue5) {
        double doubleValue6;
        if (doubleValue2 > doubleValue3) {
            doubleValue6 = doubleValue3;
            doubleValue3 = doubleValue2;
            doubleValue2 = doubleValue6;
        }
        GL11.glBegin(6);
        GL11.glVertex2d(d, doubleValue);
        doubleValue6 = doubleValue3;
        while (true) {
            if (!(doubleValue6 >= doubleValue2)) {
                GL11.glVertex2d(d, doubleValue);
                GL11.glEnd();
                return;
            }
            double doubleValue7 = Math.cos(doubleValue6 * 3.141592653589793D / 180.0D) * doubleValue4;
            double doubleValue8 = Math.sin(doubleValue6 * 3.141592653589793D / 180.0D) * doubleValue5;
            GL11.glVertex2d(d + doubleValue7, doubleValue + doubleValue8);
            doubleValue6 -= 4.0D;
        }
    }

    public static void the(
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3,
            float floatValue4,
            int intValue) {
        GlStateManager.func_179147_l();
        GlStateManager.func_179090_x();
        GlStateManager.func_179120_a(770, 771, 1, 0);
        RenderUtilities.have(intValue);
        RenderUtilities.the((double)(floatValue2 - floatValue4), (double)(floatValue3 - floatValue4), 0.0, 90.0D, (double) floatValue4, (double) floatValue4);
        RenderUtilities.the((double)(f + floatValue4), (double)(floatValue3 - floatValue4), 90.0D, 180.0D, (double) floatValue4, (double) floatValue4);
        RenderUtilities.the((double)(f + floatValue4), (double)(floatValue + floatValue4), 180.0D, 270.0D, (double) floatValue4, (double) floatValue4);
        RenderUtilities.the((double)(floatValue2 - floatValue4), (double)(floatValue + floatValue4), 270.0D, 360.0D, (double) floatValue4, (double) floatValue4);
        RenderUtilities.and(f + floatValue4, floatValue + floatValue4, floatValue2 - floatValue4, floatValue3 - floatValue4);
        RenderUtilities.and(f, floatValue + floatValue4, f + floatValue4, floatValue3 - floatValue4);
        RenderUtilities.and(floatValue2 - floatValue4, floatValue + floatValue4, floatValue2, floatValue3 - floatValue4);
        RenderUtilities.and(f + floatValue4, floatValue, floatValue2 - floatValue4, floatValue + floatValue4);
        RenderUtilities.and(f + floatValue4, floatValue3 - floatValue4, floatValue2 - floatValue4, floatValue3);
        GlStateManager.func_179098_w();
        GlStateManager.func_179084_k();
    }

    public static int the(int intValue, float f, float floatValue) {
        double doubleValue = Math.ceil(System.currentTimeMillis() + (long) (intValue * 109)) / 5.0D;
        doubleValue %= 360.0D;

        return Color.getHSBColor((double)((float)(doubleValue / 360.0D)) < 0.5D ? -((float)(doubleValue / 360.0D)) : (float)(doubleValue / 360.0D), f, floatValue).getRGB();
    }

    public static int the(int intValue, float f, float floatValue, int intValue2) {
        return Color.HSBtoRGB((float)((System.currentTimeMillis() + (long) intValue2) % (long)(intValue * 1000)) / (float)(intValue * 1000), f, floatValue);
    }

    public static Color the(int intValue, float f, float floatValue, double d) {
        float floatValue2;

        double doubleValue = Math.ceil((double) System.currentTimeMillis() / d + (double)((long) intValue * 109L)) / 5.0D;
        doubleValue %= 360.0D;
        if ((double) ((float) (doubleValue / 360.0D)) < 0.5D) {
            floatValue2 = -((float) (doubleValue / 360.0D));
            return Color.getHSBColor(floatValue2, floatValue, f);
        }
        floatValue2 = (float) (doubleValue / 360.0D);
        return Color.getHSBColor(floatValue2, floatValue, f);
    }

    public static void in(int intValue) {}

    public static Color be(int intValue, float f, float floatValue) {
        float floatValue2;

        double doubleValue = Math.ceil(System.currentTimeMillis() + (long) (intValue * 109)) / 5.0D;
        doubleValue %= 360.0D;
        if (!((double) ((float) (doubleValue / 360.0D)) < 0.5D)) {
            floatValue2 = (float) (doubleValue / 360.0D);
            return Color.getHSBColor(floatValue2, f, floatValue);
        }
        floatValue2 = -((float) (doubleValue / 360.0D));
        return Color.getHSBColor(floatValue2, f, floatValue);
    }

    public static void the(
            float f, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
        double d;
        float floatValue5;
        if (f > floatValue2) {
            floatValue5 = f;
            f = floatValue2;
            floatValue2 = floatValue5;
        }
        if (floatValue > floatValue3) {
            floatValue5 = floatValue;
            floatValue = floatValue3;
            floatValue3 = floatValue5;
        }
        double doubleValue = f + floatValue4;
        double doubleValue2 = floatValue + floatValue4;
        double doubleValue3 = floatValue2 - floatValue4;
        double doubleValue4 = floatValue3 - floatValue4;
        GL11.glEnable(2848);
        GL11.glLineWidth(1.0f);
        GL11.glBegin(9);

        for (d = 0.0; d <= 90.0D; d += 1.0) {
            GL11.glVertex2d(doubleValue3 + Math.sin(d * 0.017453292519943295D) * (double) floatValue4, doubleValue4 + Math.cos(d * 0.017453292519943295D) * (double) floatValue4);
        }
        for (d = 90.0D; d <= 180.0D; d += 1.0) {
            GL11.glVertex2d(doubleValue3 + Math.sin(d * 0.017453292519943295D) * (double) floatValue4, doubleValue2 + Math.cos(d * 0.017453292519943295D) * (double) floatValue4);
        }
        for (d = 180.0D; d <= 270.0D; d += 1.0) {
            GL11.glVertex2d(doubleValue + Math.sin(d * 0.017453292519943295D) * (double) floatValue4, doubleValue2 + Math.cos(d * 0.017453292519943295D) * (double) floatValue4);
        }
        d = 270.0D;
        while (true) {
            if (!(d <= 360.0D)) {
                GL11.glEnd();
                GL11.glDisable(2848);
                return;
            }
            GL11.glVertex2d(doubleValue + Math.sin(d * 0.017453292519943295D) * (double) floatValue4, doubleValue4 + Math.cos(d * 0.017453292519943295D) * (double) floatValue4);
            d += 1.0;
        }
    }

    public static void the(
            double d,
            double doubleValue,
            double doubleValue2,
            double doubleValue3,
            double doubleValue4) {
        RenderUtilities.be(d, doubleValue, doubleValue2 + doubleValue4, doubleValue3 + doubleValue4, 0.5D, ColorMath.the(90), ColorMath.the(0));
        RenderUtilities.be(d + 1.0, doubleValue + 1.0, doubleValue2 + doubleValue4 - 1.0, doubleValue3 + doubleValue4 - 1.0, 1.0, ColorMath.the(90), ColorMath.the(61));
        RenderUtilities.be(d + 2.5D, doubleValue + 2.5D, doubleValue2 + doubleValue4 - 2.5D, doubleValue3 + doubleValue4 - 2.5D, 0.5D, ColorMath.the(61), ColorMath.the(0));
    }

    public static void be(
            double d,
            double doubleValue,
            double doubleValue2,
            double doubleValue3,
            double doubleValue4,
            int intValue,
            int intValue2) {
        RenderUtilities.be(d + doubleValue4, doubleValue + doubleValue4, doubleValue2 - doubleValue4, doubleValue3 - doubleValue4, intValue);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        RenderUtilities.be(d + doubleValue4, doubleValue, doubleValue2 - doubleValue4, doubleValue + doubleValue4, intValue2);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        RenderUtilities.be(d, doubleValue, d + doubleValue4, doubleValue3, intValue2);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        RenderUtilities.be(doubleValue2 - doubleValue4, doubleValue, doubleValue2, doubleValue3, intValue2);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        RenderUtilities.be(d + doubleValue4, doubleValue3 - doubleValue4, doubleValue2 - doubleValue4, doubleValue3, intValue2);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }

    public static int the(
            int intValue,
            float f,
            float floatValue,
            int intValue2,
            int intValue3,
            float floatValue2) {
        double doubleValue = Math.ceil(System.currentTimeMillis() + (long)(intValue * intValue2)) / (double) intValue3;
        doubleValue %= (double) floatValue2;

        return Color.getHSBColor(
                        (double) ((float) (doubleValue / (double) floatValue2)) < 0.5D
                                ? -((float) (doubleValue / (double) floatValue2))
                                : (float) (doubleValue / (double) floatValue2),
                        floatValue,
                        f).getRGB();
    }

    public static int be(int intValue, int intValue2, float f, float floatValue) {
        float floatValue2 = (System.currentTimeMillis() + (long) intValue2 * (long) intValue) % 2000L;

        return Color.getHSBColor(floatValue2 /= 2000.0F, floatValue, f).getRGB();
    }

    public static void be(
            double d,
            double doubleValue,
            double doubleValue2,
            double doubleValue3,
            int intValue,
            int intValue2) {
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        GL11.glShadeModel(7425);
        RenderUtilities.and(d, doubleValue, doubleValue2, doubleValue3, intValue, intValue2);
        GL11.glEnable(3553);
        GL11.glDisable(3042);
        GL11.glDisable(2848);
        GL11.glShadeModel(7424);
    }

    public static void and(
            double d,
            double doubleValue,
            double doubleValue2,
            double doubleValue3,
            int intValue,
            int intValue2) {
        GL11.glBegin(7);
        RenderUtilities.have(intValue);
        GL11.glVertex2d(d, doubleValue);
        GL11.glVertex2d(d, doubleValue3);
        RenderUtilities.have(intValue2);
        GL11.glVertex2d(doubleValue2, doubleValue3);
        GL11.glVertex2d(doubleValue2, doubleValue);
        GL11.glEnd();
    }

    public static void the(
            float f,
            float floatValue,
            double d,
            int intValue,
            int intValue2,
            double doubleValue,
            int intValue3) {
        d *= 2.0D;
        f *= 2.0f;
        floatValue *= 2.0f;
        float floatValue2 = (float) (intValue >> 24 & 0xFF) / 255.0F;
        float floatValue3 = (float) (intValue >> 16 & 0xFF) / 255.0F;
        float floatValue4 = (float) (intValue >> 8 & 0xFF) / 255.0F;
        float floatValue5 = (float) (intValue & 0xFF) / 255.0F;
        GL11.glDisable(2929);
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glDepthMask(true);
        GL11.glEnable(2848);
        GL11.glHint(3154, 4354);
        GL11.glHint(3155, 4354);
        GL11.glScalef(0.5F, 0.5F, 0.5F);
        GL11.glLineWidth(intValue3);
        GL11.glEnable(2848);
        GL11.glColor4f(floatValue3, floatValue4, floatValue5, floatValue2);
        GL11.glBegin(3);
        int intValue4 = intValue2;
        while (true) {
            if (!((double) intValue4 <= doubleValue)) {
                GL11.glEnd();
                GL11.glDisable(2848);
                GL11.glScalef(2.0f, 2.0f, 2.0f);
                GL11.glEnable(3553);
                GL11.glDisable(3042);
                GL11.glEnable(2929);
                GL11.glDisable(2848);
                GL11.glHint(3154, 4352);
                GL11.glHint(3155, 4352);
                return;
            }
            GL11.glVertex2d(
                    (double) f + Math.sin((double) intValue4 * 3.141592653589793D / 180.0D) * d,
                    (double) floatValue
                            + Math.cos((double) intValue4 * 3.141592653589793D / 180.0D) * d);
            ++intValue4;
        }
    }

    public static void the(IEntity iEntity, double d, int intValue, boolean flag) {
        float f;
        f = 255.0F;
        GL11.glPushMatrix();
        GL11.glDisable(3553);
        GL11.glEnable(2848);
        GL11.glEnable(2832);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        GL11.glHint(3154, 4354);
        GL11.glHint(3155, 4354);
        GL11.glHint(3153, 4354);
        GL11.glDepthMask(false);
        GlStateManager.func_179092_a(516, 0.0f);
        if (flag) {
            GL11.glShadeModel(7425);
        }
        GlStateManager.func_179129_p();
        GL11.glBegin(5);
        double doubleValue =
                iEntity.getLastTickPosX()
                        + (iEntity.getPosX() - iEntity.getLastTickPosX())
                                * (double) MinecraftInstance.mc.getTimer().getRenderPartialTicks()
                        - MinecraftInstance.mc.getRenderManager().getRenderPosX();
        double doubleValue2 =
                iEntity.getLastTickPosY()
                        + (iEntity.getPosY() - iEntity.getLastTickPosY())
                                * (double) MinecraftInstance.mc.getTimer().getRenderPartialTicks()
                        - MinecraftInstance.mc.getRenderManager().getRenderPosY()
                        + Math.sin((double) System.currentTimeMillis() / 200.0D)
                        + 1.0;
        double doubleValue3 =
                iEntity.getLastTickPosZ()
                        + (iEntity.getPosZ() - iEntity.getLastTickPosZ())
                                * (double) MinecraftInstance.mc.getTimer().getRenderPartialTicks()
                        - MinecraftInstance.mc.getRenderManager().getRenderPosZ();
        float floatValue = 0.0f;
        while (true) {
            if (!(((double) floatValue < 6.283185307179586D))) {
                GL11.glEnd();
                if ((flag)) {

                    GL11.glShadeModel(7424);
                }
                GL11.glDepthMask(true);
                GL11.glEnable(2929);
                GlStateManager.func_179092_a(516, 0.1F);
                GlStateManager.func_179089_o();
                GL11.glDisable(2848);
                GL11.glDisable(2848);
                GL11.glEnable(2832);
                GL11.glEnable(3553);
                GL11.glPopMatrix();
                GL11.glColor3f(f, f, f);
                return;
            } else {
                double doubleValue4 = doubleValue + d * Math.cos(floatValue);
                double doubleValue5 = doubleValue3 + d * Math.sin(floatValue);
                Color color = ColorUtils.be.rainbow();
                if (flag) {
                    GL11.glColor4f((float) color.getRed() / f, (float) color.getGreen() / f, (float) color.getBlue() / f, 0.0f);
                    GL11.glVertex3d(doubleValue4, doubleValue2 - Math.cos((double) System.currentTimeMillis() / 200.0D) / 2.0D, doubleValue5);

                    GL11.glColor4f((float) color.getRed() / f, (float) color.getGreen() / f, (float) color.getBlue() / f, 0.85F);
                }
                GL11.glVertex3d(doubleValue4, doubleValue2, doubleValue5);
                floatValue = (float) ((double) floatValue + 0.09817477042468103D);
            }
        }
    }

    public static void the(float f) {
        GlStateManager.func_179141_d();
        GlStateManager.func_179092_a(516, (float) ((double) f * 0.01D));
    }

    public static void be(
            double d, double doubleValue, double doubleValue2, double doubleValue3, int intValue) {
        double doubleValue4;
        if (d < doubleValue2) {
            doubleValue4 = d;
            d = doubleValue2;
            doubleValue2 = doubleValue4;
        }
        if (doubleValue < doubleValue3) {
            doubleValue4 = doubleValue;
            doubleValue = doubleValue3;
            doubleValue3 = doubleValue4;
        }
        float f = (float) (intValue >> 24 & 0xFF) / 255.0F;
        float floatValue = (float) (intValue >> 16 & 0xFF) / 255.0F;
        float floatValue2 = (float) (intValue >> 8 & 0xFF) / 255.0F;
        float floatValue3 = (float) (intValue & 0xFF) / 255.0F;

        IWorldRenderer iWorldRenderer = MinecraftInstance.classProvider.getTessellatorInstance().getWorldRenderer();
        GlStateManager.func_179147_l();
        GlStateManager.func_179090_x();
        GlStateManager.func_179120_a(770, 771, 1, 0);
        GlStateManager.func_179131_c(floatValue, floatValue2, floatValue3, f);
        iWorldRenderer.begin(7, MinecraftInstance.classProvider.getVertexFormatEnum(WDefaultVertexFormats.POSITION));
        iWorldRenderer.pos(d, doubleValue3, 0.0).endVertex();
        iWorldRenderer.pos(doubleValue2, doubleValue3, 0.0).endVertex();
        iWorldRenderer.pos(doubleValue2, doubleValue, 0.0).endVertex();
        iWorldRenderer.pos(d, doubleValue, 0.0).endVertex();
        Tessellator.func_178181_a().func_78381_a();
        GlStateManager.func_179098_w();
        GlStateManager.func_179084_k();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }

    public static int the(BufferedImage bufferedImage) {
        int intValue = GL11.glGenTextures();
        GL11.glBindTexture(3553, intValue);
        GL11.glTexParameteri(3553, 10242, 10497);
        GL11.glTexParameteri(3553, 10243, 10497);
        GL11.glTexParameteri(3553, 10241, 9729);
        GL11.glTexParameteri(3553, 10240, 9729);
        GL11.glTexImage2D(3553, 0, 6408, bufferedImage.getWidth(), bufferedImage.getHeight(), 0, 6408, 5121, BufferedImageUtils.the(bufferedImage));
        GL11.glBindTexture(3553, 0);
        return intValue;
    }

    public static Color the(Color color, Color color2, double d) {
        int intValue;
        double doubleValue;
        if (d > 1.0) {
            doubleValue = d % 1.0;
            intValue = (int) d;
            d = intValue % 2 == 0 ? doubleValue : 1.0 - doubleValue;
        }
        doubleValue = 1.0 - d;

        intValue = (int) ((double) color.getRed() * doubleValue + (double) color2.getRed() * d);

        int intValue2 = (int)((double) color.getGreen() * doubleValue + (double) color2.getGreen() * d);

        int intValue3 = (int)((double) color.getBlue() * doubleValue + (double) color2.getBlue() * d);
        return new Color(intValue, intValue2, intValue3);
    }

    public static boolean he() {
        boolean flag = GL11.glIsEnabled(3042);
        if (!flag) {
            GL11.glEnable(3042);
            GL14.glBlendFuncSeparate(770, 771, 1, 0);
        }
        return flag;
    }

    public static void the(int intValue, int intValue2, int intValue3) {
        GL11.glBindTexture(3553, intValue);
        GL11.glDisable(3008);
        boolean flag = RenderUtilities.he();
        GL11.glBegin(7);
        GL11.glTexCoord2f(0.0f, 1.0f);
        GL11.glVertex2f(0.0f, 0.0f);
        GL11.glTexCoord2f(0.0f, 0.0f);
        GL11.glVertex2f(0.0f, intValue3);
        GL11.glTexCoord2f(1.0f, 0.0f);
        GL11.glVertex2f(intValue2, intValue3);
        GL11.glTexCoord2f(1.0f, 1.0f);
        GL11.glVertex2f(intValue2, 0.0f);
        GL11.glEnd();
        RenderUtilities.the(flag);
        GL11.glEnable(3008);
    }

    public static void the(boolean flag) {
        if (!flag) {
            GL11.glDisable(3042);
        }
    }

    public static void the(
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3,
            String text,
            float floatValue4) {
        GL11.glPushMatrix();
        boolean flag = GL11.glIsEnabled(3042);
        boolean flag2 = !GL11.glIsEnabled(3008);

        if (!flag) {
            GL11.glEnable(3042);
        }

        if (!flag2) {
            GL11.glDisable(3008);
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, floatValue4);

        StringBuilder textBuilder = new StringBuilder().append("shaders/").append(text);
        MinecraftInstance.minecraft.func_110434_K().func_110577_a(new ResourceLocation(((Object) textBuilder.append(".png")).toString()));
        RenderUtilities.the(f, floatValue, 0.0f, 0.0f, floatValue2, floatValue3, floatValue2, floatValue3);

        if (!flag) {
            GL11.glDisable(3042);
        }

        if (!flag2) {
            GL11.glEnable(3008);
        }
        GlStateManager.func_179117_G();
        GL11.glPopMatrix();
    }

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
        ITessellator iTessellator = MinecraftInstance.classProvider.getTessellatorInstance();
        IWorldRenderer iWorldRenderer = iTessellator.getWorldRenderer();
        iWorldRenderer.begin(7, MinecraftInstance.classProvider.getVertexFormatEnum(WDefaultVertexFormats.POSITION_TEX));
        iWorldRenderer.pos(f, floatValue + floatValue5, 0.0).tex(floatValue2 * floatValue8, (floatValue3 + floatValue5) * floatValue9).endVertex();
        iWorldRenderer.pos(f + floatValue4, floatValue + floatValue5, 0.0).tex((floatValue2 + floatValue4) * floatValue8, (floatValue3 + floatValue5) * floatValue9).endVertex();
        iWorldRenderer.pos(f + floatValue4, floatValue, 0.0).tex((floatValue2 + floatValue4) * floatValue8, floatValue3 * floatValue9).endVertex();
        iWorldRenderer.pos(f, floatValue, 0.0).tex(floatValue2 * floatValue8, floatValue3 * floatValue9).endVertex();
        iTessellator.draw();
    }

    public static void be(
            float f, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
        RenderUtilities.the(f - 9.0F, floatValue - 9.0F, 9.0F, 9.0F, "paneltopleft", floatValue4);
        RenderUtilities.the(f - 9.0F, floatValue + floatValue3, 9.0F, 9.0F, "panelbottomleft", floatValue4);
        RenderUtilities.the(f + floatValue2, floatValue + floatValue3, 9.0F, 9.0F, "panelbottomright", floatValue4);
        RenderUtilities.the(f + floatValue2, floatValue - 9.0F, 9.0F, 9.0F, "paneltopright", floatValue4);
        RenderUtilities.the(f - 9.0F, floatValue, 9.0F, floatValue3, "panelleft", floatValue4);
        RenderUtilities.the(f + floatValue2, floatValue, 9.0F, floatValue3, "panelright", floatValue4);
        RenderUtilities.the(f, floatValue - 9.0F, floatValue2, 9.0F, "paneltop", floatValue4);
        RenderUtilities.the(f, floatValue + floatValue3, floatValue2, 9.0F, "panelbottom", floatValue4);
    }

    public static void be(float f, float floatValue, float floatValue2, float floatValue3) {
        RenderUtilities.the(f - 9.0F, floatValue - 9.0F, 9.0F, 9.0F, "paneltopleft");
        RenderUtilities.the(f - 9.0F, floatValue + floatValue3, 9.0F, 9.0F, "panelbottomleft");
        RenderUtilities.the(f + floatValue2, floatValue + floatValue3, 9.0F, 9.0F, "panelbottomright");
        RenderUtilities.the(f + floatValue2, floatValue - 9.0F, 9.0F, 9.0F, "paneltopright");
        RenderUtilities.the(f - 9.0F, floatValue, 9.0F, floatValue3, "panelleft");
        RenderUtilities.the(f + floatValue2, floatValue, 9.0F, floatValue3, "panelright");
        RenderUtilities.the(f, floatValue - 9.0F, floatValue2, 9.0F, "paneltop");
        RenderUtilities.the(f, floatValue + floatValue3, floatValue2, 9.0F, "panelbottom");
    }

    public static void the(
            float f, float floatValue, float floatValue2, float floatValue3, String text) {
        GL11.glPushMatrix();
        boolean flag = GL11.glIsEnabled(3042);
        boolean flag2 = !GL11.glIsEnabled(3008);

        if (!flag) {
            GL11.glEnable(3042);
        }

        if (!flag2) {
            GL11.glDisable(3008);
        }

        StringBuilder textBuilder = new StringBuilder().append("shaders/").append(text);
        MinecraftInstance.minecraft.func_110434_K().func_110577_a(new ResourceLocation(((Object) textBuilder.append(".png")).toString()));
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        RenderUtilities.the(f, floatValue, 0.0f, 0.0f, floatValue2, floatValue3, floatValue2, floatValue3);

        if (!flag) {
            GL11.glDisable(3042);
        }

        if (!flag2) {
            GL11.glEnable(3008);
        }
        GL11.glPopMatrix();
    }

    public static Color be(Color color, Color color2, double d) {
        int intValue;
        double doubleValue;
        if (d > 1.0) {
            doubleValue = d % 1.0;
            intValue = (int) d;
            d = intValue % 2 == 0 ? doubleValue : 1.0 - doubleValue;
        }
        doubleValue = 1.0 - d;

        intValue = (int) ((double) color.getRed() * doubleValue + (double) color2.getRed() * d);

        int intValue2 = (int)((double) color.getGreen() * doubleValue + (double) color2.getGreen() * d);

        int intValue3 = (int)((double) color.getBlue() * doubleValue + (double) color2.getBlue() * d);
        return new Color(intValue, intValue2, intValue3);
    }

    /*
     * Handled impossible loop by adding 'first' condition
     * Enabled aggressive block sorting
     */
    public static void the(
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3,
            float floatValue4,
            int intValue,
            int intValue2) {

        float floatValue5 = (float) (intValue2 >> 24 & 0xFF) / 255.0F;
        float floatValue6 = (float) (intValue2 >> 16 & 0xFF) / 255.0F;
        float floatValue7 = (float) (intValue2 >> 8 & 0xFF) / 255.0F;
        float floatValue8 = (float) (intValue2 & 0xFF) / 255.0F;
        if (f < floatValue2) {
            float floatValue9 = f + floatValue2;
            floatValue2 = f;
            f = floatValue9 - floatValue2;
        }
        if (floatValue < floatValue3) {
            float floatValue10 = floatValue + floatValue3;
            floatValue3 = floatValue;
            floatValue = floatValue10 - floatValue3;
        }
        float[][] fArrayArray = new float[4][];
        float[] fArray = new float[] {floatValue2 + floatValue4, floatValue - floatValue4, 270.0F};

        fArrayArray[0] = fArray;
        float[] fArray2 = new float[] {f - floatValue4, floatValue - floatValue4, 360.0F};

        fArrayArray[1] = fArray2;
        float[] fArray3 = new float[] {f - floatValue4, floatValue3 + floatValue4, 90.0F};

        fArrayArray[2] = fArray3;
        float[] fArray4 = new float[] {floatValue2 + floatValue4, floatValue3 + floatValue4, 180.0F};

        fArrayArray[3] = fArray4;

        GlStateManager.func_179147_l();
        GlStateManager.func_179090_x();
        GlStateManager.func_179092_a(516, 0.003921569F);
        GlStateManager.func_179131_c(floatValue6, floatValue7, floatValue8, floatValue5);
        Tessellator tessellator = Tessellator.func_178181_a();
        BufferBuilder bufferBuilder = tessellator.func_178180_c();
        bufferBuilder.func_181668_a(9, DefaultVertexFormats.field_181705_e);

        for (int index = 0; index < fArrayArray.length; index++) {
            float[] corner = fArrayArray[index];
            for (int segment = 0; segment <= intValue; segment++) {
                double angle = 3.141592653589793D * (double)(corner[2] + (float) segment * 90.0F / (float) intValue) / 180.0D;
                bufferBuilder.func_181662_b((double) corner[0] + Math.sin(angle) * (double) floatValue4, (double) corner[1] + Math.cos(angle) * (double) floatValue4, 0.0).func_181675_d();
            }
        }
        tessellator.func_78381_a();
        GlStateManager.func_179084_k();
        GlStateManager.func_179098_w();
    }

    public static void be(
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3,
            float floatValue4,
            int intValue) {
        int intValue2;
        float floatValue5 = f + floatValue2;
        float floatValue6 = floatValue + floatValue3;
        float floatValue7 = (float) (intValue >> 24 & 0xFF) / 255.0F;
        float floatValue8 = (float) (intValue >> 16 & 0xFF) / 255.0F;
        float floatValue9 = (float) (intValue >> 8 & 0xFF) / 255.0F;
        float floatValue10 = (float) (intValue & 0xFF) / 255.0F;
        GL11.glPushAttrib(0);
        GL11.glScaled(0.5D, 0.5D, 0.5D);
        f *= 2.0f;
        floatValue *= 2.0f;
        floatValue5 *= 2.0f;
        floatValue6 *= 2.0f;
        GL11.glDisable(3553);
        GL11.glColor4f(floatValue8, floatValue9, floatValue10, floatValue7);
        GlStateManager.func_179147_l();
        GL11.glEnable(2848);
        GL11.glBegin(9);

        for (intValue2 = 0; intValue2 <= 90; intValue2 -= 19) {
            GL11.glVertex2d(
                    f
                            + floatValue4
                            + MathHelper.func_76126_a((float)((double) intValue2 * 0.017453292519943295D))
                                    * (floatValue4 * -1.0F),
                    floatValue
                            + floatValue4
                            + MathHelper.func_76134_b((float)((double) intValue2 * 0.017453292519943295D))
                                    * (floatValue4 * -1.0F));
            intValue2 += 22;
        }
        for (intValue2 = 90; intValue2 <= 180; intValue2 += 3) {
            GL11.glVertex2d(
                    f
                            + floatValue4
                            + MathHelper.func_76126_a((float)((double) intValue2 * 0.017453292519943295D))
                                    * (floatValue4 * -1.0F),
                    floatValue6
                            - floatValue4
                            + MathHelper.func_76134_b((float)((double) intValue2 * 0.017453292519943295D))
                                    * (floatValue4 * -1.0F));
        }
        for (intValue2 = 0; intValue2 <= 90; intValue2 += 3) {
            GL11.glVertex2d(
                    floatValue5
                            - floatValue4
                            + MathHelper.func_76126_a((float)((double) intValue2 * 0.017453292519943295D))
                                    * floatValue4,
                    floatValue6
                            - floatValue4
                            + MathHelper.func_76134_b((float)((double) intValue2 * 0.017453292519943295D))
                                    * floatValue4);
        }
        intValue2 = 90;
        while (true) {
            if (intValue2 > 180) {
                GL11.glEnd();
                GL11.glEnable(3553);
                GL11.glDisable(2848);
                GL11.glEnable(3553);
                GL11.glScaled(2.0D, 2.0D, 2.0D);
                GL11.glPopAttrib();
                GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                return;
            }
            GL11.glVertex2d(
                    floatValue5
                            - floatValue4
                            + MathHelper.func_76126_a((float)((double) intValue2 * 0.017453292519943295D))
                                    * floatValue4,
                    floatValue
                            + floatValue4
                            + MathHelper.func_76134_b((float)((double) intValue2 * 0.017453292519943295D))
                                    * floatValue4);
            intValue2 += 3;
        }
    }

    public static void with() {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }

    public static void to(int intValue) {
        GL11.glBindTexture(3553, intValue);
    }

    public static Framebuffer the(Framebuffer framebuffer) {
        if (framebuffer != null
                && framebuffer.field_147621_c == MinecraftInstance.mc.getDisplayWidth()
                && framebuffer.field_147618_d == MinecraftInstance.mc.getDisplayHeight()) {
            return framebuffer;
        }
        if (framebuffer != null) {
            framebuffer.func_147608_a();
        }
        return new Framebuffer(MinecraftInstance.mc.getDisplayWidth(), MinecraftInstance.mc.getDisplayHeight(), true);
    }

    public static void the(String text, int intValue, int intValue2, int intValue3, int intValue4) {
        MinecraftInstance.mc.getFontRendererObj().drawString(text, (int)((float) intValue - 1.0f), intValue2, intValue4);
        MinecraftInstance.mc.getFontRendererObj().drawString(text, (int)((float) intValue + 1.0f), intValue2, intValue4);
        MinecraftInstance.mc.getFontRendererObj().drawString(text, intValue, (int)((float) intValue2 + 1.0f), intValue4);
        MinecraftInstance.mc.getFontRendererObj().drawString(text, intValue, (int)((float) intValue2 - 1.0f), intValue4);
        MinecraftInstance.mc.getFontRendererObj().drawString(text, intValue, intValue2, intValue3);
    }

    public static float the(float f, float floatValue, float floatValue2) {
        boolean flag;

        boolean flag2 = flag = f > floatValue;
        if (!(floatValue2 < 0.0f)) {
            if (floatValue2 > 1.0f) {
                floatValue2 = 1.0f;
            }
        } else {
            floatValue2 = 0.0f;
        }

        float floatValue3 = Math.abs(floatValue - f) * floatValue2;
        if (!flag) {
            floatValue -= floatValue3;
            return floatValue;
        }
        return floatValue += floatValue3;
    }

    public static boolean be(
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3,
            int intValue,
            int intValue2) {
        if (!((float) intValue >= f)) return false;
        if (!((float) intValue <= f + floatValue2)) return false;
        if (!((float) intValue2 >= floatValue)) return false;
        return (float) intValue2 <= floatValue + floatValue3;
    }

    public static void and(
            double d,
            double doubleValue,
            double doubleValue2,
            double doubleValue3,
            double doubleValue4,
            int intValue,
            int intValue2) {
        RenderUtilities.and(d + doubleValue4, doubleValue + doubleValue4, doubleValue2 - doubleValue4, doubleValue3 - doubleValue4, intValue);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        RenderUtilities.and(d + doubleValue4, doubleValue, doubleValue2 - doubleValue4, doubleValue + doubleValue4, intValue2);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        RenderUtilities.and(d, doubleValue, d + doubleValue4, doubleValue3, intValue2);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        RenderUtilities.and(doubleValue2 - doubleValue4, doubleValue, doubleValue2, doubleValue3, intValue2);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        RenderUtilities.and(d + doubleValue4, doubleValue3 - doubleValue4, doubleValue2 - doubleValue4, doubleValue3, intValue2);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }

    public static void and(
            double d, double doubleValue, double doubleValue2, double doubleValue3, int intValue) {
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        GL11.glPushMatrix();
        RenderUtilities.the(new Color(intValue));
        GL11.glBegin(7);
        GL11.glVertex2d(doubleValue2, doubleValue);
        GL11.glVertex2d(d, doubleValue);
        GL11.glVertex2d(d, doubleValue3);
        GL11.glVertex2d(doubleValue2, doubleValue3);
        GL11.glEnd();
        GL11.glPopMatrix();
        GL11.glEnable(3553);
        GL11.glDisable(3042);
        GL11.glDisable(2848);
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
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        GL11.glShadeModel(7425);
        GL11.glPushMatrix();
        GL11.glBegin(7);
        GL11.glColor4f(floatValue2, floatValue3, floatValue4, floatValue);
        GL11.glVertex2d(d, doubleValue);
        GL11.glVertex2d(d, doubleValue3);
        GL11.glColor4f(floatValue6, floatValue7, floatValue8, floatValue5);
        GL11.glVertex2d(doubleValue2, doubleValue3);
        GL11.glVertex2d(doubleValue2, doubleValue);
        GL11.glEnd();
        GL11.glPopMatrix();
        GL11.glEnable(3553);
        GL11.glDisable(3042);
        GL11.glDisable(2848);
        GL11.glShadeModel(7424);
    }

    public static void the(WBlockPos wBlockPos, Color color, boolean flag) {
        int alpha;
        IRenderManager iRenderManager = MinecraftInstance.mc.getRenderManager();
        ITimer iTimer = MinecraftInstance.mc.getTimer();

        double d = (double) ((WVec3i) wBlockPos).getX() - iRenderManager.getRenderPosX();

        double doubleValue = (double) ((WVec3i) wBlockPos).getY() - iRenderManager.getRenderPosY();

        double doubleValue2 = (double) ((WVec3i) wBlockPos).getZ() - iRenderManager.getRenderPosZ();
        IAxisAlignedBB iAxisAlignedBB = MinecraftInstance.classProvider.createAxisAlignedBB(d, doubleValue, doubleValue2, d + 1.0, doubleValue + 1.0, doubleValue2 + 1.0);
        IBlock block = BlockUtils.getBlock(wBlockPos);
        if (block != null) {
            IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
            double doubleValue3 = player.getLastTickPosX() + (player.getPosX() - player.getLastTickPosX()) * (double) iTimer.getRenderPartialTicks();
            double doubleValue4 = player.getLastTickPosY() + (player.getPosY() - player.getLastTickPosY()) * (double) iTimer.getRenderPartialTicks();
            double doubleValue5 = player.getLastTickPosZ() + (player.getPosZ() - player.getLastTickPosZ()) * (double) iTimer.getRenderPartialTicks();
            iAxisAlignedBB =
                    block.getSelectedBoundingBox(MinecraftInstance.mc.getTheWorld(), MinecraftInstance.mc.getTheWorld().getBlockState(wBlockPos), wBlockPos).expand(
                                    0.0020000000949949026D,
                                    0.0020000000949949026D,
                                    0.0020000000949949026D).offset(-doubleValue3, -doubleValue4, -doubleValue5);
        }
        GL11.glBlendFunc(770, 771);
        RenderUtilities.it(3042);

        RenderUtilities.be(new int[] {3553, 2929});
        GL11.glDepthMask(false);

        int red = color.getRed();

        int green = color.getGreen();

        int blue = color.getBlue();

        if (color.getAlpha() != 255) {
            alpha = color.getAlpha();
        } else {
            alpha = !flag ? 35 : 26;
        }
        RenderUtilities.the(red, green, blue, alpha);
        RenderUtilities.be(iAxisAlignedBB);
        if (flag) {
            GL11.glLineWidth(1.0f);
            RenderUtilities.it(2848);
            RenderUtilities.the(color);
            RenderUtilities.the(iAxisAlignedBB);
        }
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glDepthMask(true);
        RenderUtilities.recoveredMethod_449bb3d6cafe();
    }

    public static void the(IAxisAlignedBB iAxisAlignedBB) {
        ITessellator iTessellator = MinecraftInstance.classProvider.getTessellatorInstance();
        IWorldRenderer iWorldRenderer = iTessellator.getWorldRenderer();
        iWorldRenderer.begin(3, MinecraftInstance.classProvider.getVertexFormatEnum(WDefaultVertexFormats.POSITION));
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMinZ()).endVertex();
        iTessellator.draw();
    }

    public static void the(IEntity iEntity, Color color, boolean flag) {
        IRenderManager iRenderManager = MinecraftInstance.mc.getRenderManager();
        ITimer iTimer = MinecraftInstance.mc.getTimer();
        GL11.glBlendFunc(770, 771);
        RenderUtilities.it(3042);

        RenderUtilities.be(new int[] {3553, 2929});
        GL11.glDepthMask(false);
        double d = iEntity.getLastTickPosX() + (iEntity.getPosX() - iEntity.getLastTickPosX()) * (double) iTimer.getRenderPartialTicks() - iRenderManager.getRenderPosX();
        double doubleValue = iEntity.getLastTickPosY() + (iEntity.getPosY() - iEntity.getLastTickPosY()) * (double) iTimer.getRenderPartialTicks() - iRenderManager.getRenderPosY();
        double doubleValue2 =
                iEntity.getLastTickPosZ()
                        + (iEntity.getPosZ() - iEntity.getLastTickPosZ())
                                * (double) iTimer.getRenderPartialTicks()
                        - iRenderManager.getRenderPosZ();
        IAxisAlignedBB iAxisAlignedBB = iEntity.getEntityBoundingBox();
        IAxisAlignedBB iAxisAlignedBB2 =
                MinecraftInstance.classProvider.createAxisAlignedBB(
                        iAxisAlignedBB.getMinX() - iEntity.getPosX() + d - 0.05D,
                        iAxisAlignedBB.getMinY() - iEntity.getPosY() + doubleValue,
                        iAxisAlignedBB.getMinZ() - iEntity.getPosZ() + doubleValue2 - 0.05D,
                        iAxisAlignedBB.getMaxX() - iEntity.getPosX() + d + 0.05D,
                        iAxisAlignedBB.getMaxY() - iEntity.getPosY() + doubleValue + 0.15D,
                        iAxisAlignedBB.getMaxZ() - iEntity.getPosZ() + doubleValue2 + 0.05D);
        if (flag) {
            GL11.glLineWidth(1.0f);
            RenderUtilities.it(2848);

            RenderUtilities.the(color.getRed(), color.getGreen(), color.getBlue(), 95);
            RenderUtilities.the(iAxisAlignedBB2);
        }

        int intValue = !flag ? 35 : 26;
        RenderUtilities.the(color.getRed(), color.getGreen(), color.getBlue(), intValue);
        RenderUtilities.be(iAxisAlignedBB2);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glDepthMask(true);
        RenderUtilities.recoveredMethod_449bb3d6cafe();
    }

    public static void the(IAxisAlignedBB iAxisAlignedBB, Color color) {
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(3042);
        GL11.glLineWidth(2.0f);
        GL11.glDisable(3553);
        GL11.glDisable(2929);
        GL11.glDepthMask(false);
        RenderUtilities.the(color);
        RenderUtilities.be(iAxisAlignedBB);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glEnable(3553);
        GL11.glEnable(2929);
        GL11.glDepthMask(true);
        GL11.glDisable(3042);
    }

    public static void the(double d, Color color, double doubleValue) {
        double doubleValue2 = d - MinecraftInstance.mc.getRenderManager().getRenderPosY();
        RenderUtilities.the(MinecraftInstance.classProvider.createAxisAlignedBB(doubleValue, doubleValue2 + 0.02D, doubleValue, -doubleValue, doubleValue2, -doubleValue), color);
    }

    public static void the(IEntity iEntity, Color color) {
        IRenderManager iRenderManager = MinecraftInstance.mc.getRenderManager();
        ITimer iTimer = MinecraftInstance.mc.getTimer();
        double d = iEntity.getLastTickPosX() + (iEntity.getPosX() - iEntity.getLastTickPosX()) * (double) iTimer.getRenderPartialTicks() - iRenderManager.getRenderPosX();
        double doubleValue = iEntity.getLastTickPosY() + (iEntity.getPosY() - iEntity.getLastTickPosY()) * (double) iTimer.getRenderPartialTicks() - iRenderManager.getRenderPosY();
        double doubleValue2 =
                iEntity.getLastTickPosZ()
                        + (iEntity.getPosZ() - iEntity.getLastTickPosZ())
                                * (double) iTimer.getRenderPartialTicks()
                        - iRenderManager.getRenderPosZ();
        IAxisAlignedBB iAxisAlignedBB = iEntity.getEntityBoundingBox().offset(-iEntity.getPosX(), -iEntity.getPosY(), -iEntity.getPosZ()).offset(d, doubleValue, doubleValue2);
        RenderUtilities.the(
                MinecraftInstance.classProvider.createAxisAlignedBB(
                        iAxisAlignedBB.getMinX(),
                        iAxisAlignedBB.getMaxY() + 0.2D,
                        iAxisAlignedBB.getMinZ(),
                        iAxisAlignedBB.getMaxX(),
                        iAxisAlignedBB.getMaxY() + 0.26D,
                        iAxisAlignedBB.getMaxZ()),
                color);
    }

    public static void be(IAxisAlignedBB iAxisAlignedBB) {
        ITessellator iTessellator = MinecraftInstance.classProvider.getTessellatorInstance();
        IWorldRenderer iWorldRenderer = iTessellator.getWorldRenderer();
        iWorldRenderer.begin(7, MinecraftInstance.classProvider.getVertexFormatEnum(WDefaultVertexFormats.POSITION));
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMinX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMinZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMaxY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iWorldRenderer.pos(iAxisAlignedBB.getMaxX(), iAxisAlignedBB.getMinY(), iAxisAlignedBB.getMaxZ()).endVertex();
        iTessellator.draw();
    }

    public static void and(float f, float floatValue, float floatValue2, float floatValue3) {
        GL11.glBegin(7);
        GL11.glVertex2d(floatValue2, floatValue);
        GL11.glVertex2d(f, floatValue);
        GL11.glVertex2d(f, floatValue3);
        GL11.glVertex2d(floatValue2, floatValue3);
        GL11.glEnd();
    }

    public static void of(
            float f, float floatValue, float floatValue2, float floatValue3, int intValue) {
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        RenderUtilities.have(intValue);
        GL11.glBegin(7);
        GL11.glVertex2f(floatValue2, floatValue);
        GL11.glVertex2f(f, floatValue);
        GL11.glVertex2f(f, floatValue3);
        GL11.glVertex2f(floatValue2, floatValue3);
        GL11.glEnd();
        GL11.glEnable(3553);
        GL11.glDisable(3042);
        GL11.glDisable(2848);
    }

    public static void and(
            float f, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
        GL11.glBegin(9);
        float floatValue5 = (float) Math.min((double)(floatValue2 - f) * 0.5D, (double) floatValue4);
        float floatValue6 = (float) Math.min((double)(floatValue3 - floatValue) * 0.5D, (double) floatValue4);
        RenderUtilities.the(f + floatValue5, floatValue + floatValue6, floatValue5, floatValue6, 180, 270, 4);
        RenderUtilities.the(floatValue2 - floatValue5, floatValue + floatValue6, floatValue5, floatValue6, 90, 180, 4);
        RenderUtilities.the(floatValue2 - floatValue5, floatValue3 - floatValue6, floatValue5, floatValue6, 0, 90, 4);
        RenderUtilities.the(f + floatValue5, floatValue3 - floatValue6, floatValue5, floatValue6, 270, 360, 4);
        GL11.glEnd();
    }

    private static void the(
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3,
            int intValue,
            int intValue2,
            int intValue3) {
        int intValue4 = intValue2;
        while (intValue4 >= intValue) {
            GL11.glVertex2d(
                    (double) f
                            + Math.sin((double) intValue4 * 3.141592653589793D / 180.0D)
                                    * (double) floatValue2,
                    (double) floatValue
                            + Math.cos((double) intValue4 * 3.141592653589793D / 180.0D)
                                    * (double) floatValue3);
            intValue4 -= intValue3;
        }
        return;
    }

    public static void and(
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3,
            float floatValue4,
            int intValue) {
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        GL11.glDisable(3553);
        boolean flag = GL11.glIsEnabled(2884);
        GL11.glDisable(2884);
        RenderUtilities.have(intValue);
        RenderUtilities.and(f, floatValue, floatValue2, floatValue3, floatValue4);
        GL11.glEnable(3553);
        GL11.glDisable(3042);
        RenderUtilities.be(2884, flag);
    }

    public static void of(
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3,
            float floatValue4,
            int intValue) {
        RenderUtilities.the(f, floatValue, floatValue2, floatValue3, floatValue4, intValue, true);
    }

    public static boolean the(
            int intValue,
            int intValue2,
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3) {
        return (float) intValue > f && (float) intValue < floatValue2 && (float) intValue2 > floatValue && (float) intValue2 < floatValue3;
    }

    public static float be(float f, float floatValue, float floatValue2) {
        float floatValue3 = (float) the * floatValue2;

        if (f < floatValue) {
            if (!(f + floatValue3 < floatValue)) return floatValue;
            f += floatValue3;
            return f;
        }

        if (!(f - floatValue3 > floatValue)) return floatValue;
        return f -= floatValue3;
    }

    public static float of(float f, float floatValue, float floatValue2, float floatValue3) {
        return RenderUtilities.be(f, floatValue, Math.max(10.0F, Math.abs(f - floatValue) * floatValue2) * floatValue3);
    }

    public static double and(double d, double doubleValue, double doubleValue2) {
        boolean flag;

        boolean flag2 = flag = d > doubleValue;
        if (!(doubleValue2 < 0.0)) {
            if (doubleValue2 > 1.0) {
                doubleValue2 = 1.0;
            }
        } else {
            doubleValue2 = 0.0;
        }

        if (d == doubleValue) return d;

        double doubleValue3 = (Math.max(d, doubleValue) - Math.min(d, doubleValue)) * doubleValue2;
        if (doubleValue3 < 0.1D) {
            doubleValue3 = 0.1D;
        }
        if (!flag) {
            if (doubleValue - doubleValue3 < d) {
                return d;
            }
        } else {
            if (doubleValue + doubleValue3 > d) return d;
            return doubleValue += doubleValue3;
        }
        doubleValue -= doubleValue3;
        return doubleValue;
    }

    public static void the(float f, float floatValue, float floatValue2, int intValue) {
        RenderUtilities.have(intValue);
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        GL11.glPushMatrix();
        GL11.glLineWidth(1.0f);
        GL11.glBegin(9);
        int intValue2 = 0;
        while (true) {
            if (intValue2 > 360) {
                GL11.glEnd();
                GL11.glPopMatrix();
                GL11.glEnable(3553);
                GL11.glDisable(2848);
                GL11.glDisable(3042);
                GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                return;
            }
            GL11.glVertex2d(
                    (double) f
                            + Math.sin((double) intValue2 * 3.141592653589793D / 180.0D)
                                    * (double) floatValue2,
                    (double) floatValue
                            + Math.cos((double) intValue2 * 3.141592653589793D / 180.0D)
                                    * (double) floatValue2);
            intValue2++;
        }
    }

    public static void be(
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3,
            float floatValue4,
            int intValue,
            int intValue2) {
        float floatValue5 = (float) (intValue2 >> 24 & 0xFF) / 255.0F;
        float floatValue6 = (float) (intValue2 >> 16 & 0xFF) / 255.0F;
        float floatValue7 = (float) (intValue2 >> 8 & 0xFF) / 255.0F;
        float floatValue8 = (float) (intValue2 & 0xFF) / 255.0F;
        if (f < floatValue2) {
            float floatValue9 = f + floatValue2;
            floatValue2 = f;
            f = floatValue9 - floatValue2;
        }
        if (floatValue < floatValue3) {
            float floatValue10 = floatValue + floatValue3;
            floatValue3 = floatValue;
            floatValue = floatValue10 - floatValue3;
        }
        float[][] fArrayArray = new float[4][];
        float[] fArray = new float[] {floatValue2 + floatValue4, floatValue - floatValue4, 270.0F};

        fArrayArray[0] = fArray;
        float[] fArray2 = new float[] {f - floatValue4, floatValue - floatValue4, 360.0F};

        fArrayArray[1] = fArray2;
        float[] fArray3 = new float[] {f - floatValue4, floatValue3 + floatValue4, 90.0F};

        fArrayArray[2] = fArray3;
        float[] fArray4 = new float[] {floatValue2 + floatValue4, floatValue3 + floatValue4, 180.0F};

        fArrayArray[3] = fArray4;

        GlStateManager.func_179147_l();
        GlStateManager.func_179090_x();
        GlStateManager.func_179092_a(516, 0.003921569F);
        GlStateManager.func_179131_c(floatValue6, floatValue7, floatValue8, floatValue5);
        ITessellator iTessellator = MinecraftInstance.classProvider.getTessellatorInstance();
        IWorldRenderer iWorldRenderer = iTessellator.getWorldRenderer();
        iWorldRenderer.begin(9, MinecraftInstance.classProvider.getVertexFormatEnum(WDefaultVertexFormats.POSITION_TEX));

        int length = fArrayArray.length;
        int index = 0;
        while (true) {
            if (index >= length) {
                iTessellator.draw();
                GlStateManager.func_179084_k();
                GlStateManager.func_179098_w();
                return;
            }
            float[] fArray5 = fArrayArray[index];
            for (int i = 0; i <= intValue; ++i) {
                double d = 3.141592653589793D * (double)(fArray5[2] + (float) i * 90.0F / (float) intValue) / 180.0D;
                iWorldRenderer.pos((double) fArray5[0] + Math.sin(d) * (double) floatValue4, (double) fArray5[1] + Math.cos(d) * (double) floatValue4, 0.0).endVertex();
            }
            index++;
        }
    }

    public static void the(
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3,
            float floatValue4,
            int intValue,
            boolean flag) {
        double d;
        float floatValue5 = (float) (intValue >> 24 & 0xFF) / 255.0F;
        float floatValue6 = (float) (intValue >> 16 & 0xFF) / 255.0F;
        float floatValue7 = (float) (intValue >> 8 & 0xFF) / 255.0F;
        float floatValue8 = (float) (intValue & 0xFF) / 255.0F;
        float floatValue9;
        if (f > floatValue2) {
            floatValue9 = f;
            f = floatValue2;
            floatValue2 = floatValue9;
        }
        if (floatValue > floatValue3) {
            floatValue9 = floatValue;
            floatValue = floatValue3;
            floatValue3 = floatValue9;
        }
        double doubleValue = f + floatValue4;
        double doubleValue2 = floatValue + floatValue4;
        double doubleValue3 = floatValue2 - floatValue4;
        double doubleValue4 = floatValue3 - floatValue4;
        if (flag) {
            GL11.glPushMatrix();
        }
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        GL11.glLineWidth(1.0f);
        GL11.glColor4f(floatValue6, floatValue7, floatValue8, floatValue5);
        GL11.glBegin(9);

        for (d = 0.0; d <= 90.0D; d += 1.0) {
            GL11.glVertex2d(doubleValue3 + Math.sin(d * 0.017453292519943295D) * (double) floatValue4, doubleValue4 + Math.cos(d * 0.017453292519943295D) * (double) floatValue4);
        }
        d = 90.0D;
        while (d <= 180.0D) {
            GL11.glVertex2d(doubleValue3 + Math.sin(d * 0.017453292519943295D) * (double) floatValue4, doubleValue2 + Math.cos(d * 0.017453292519943295D) * (double) floatValue4);
            d += 1.0;
        }
        d = 180.0D;
        while (d <= 270.0D) {
            GL11.glVertex2d(doubleValue + Math.sin(d * 0.017453292519943295D) * (double) floatValue4, doubleValue2 + Math.cos(d * 0.017453292519943295D) * (double) floatValue4);
            d += 1.0;
        }
        d = 270.0D;
        while (true) {
            if (!(d <= 360.0D)) {
                GL11.glEnd();
                GL11.glEnable(3553);
                GL11.glDisable(3042);
                GL11.glDisable(2848);
                if (!flag) break;
                GL11.glPopMatrix();
                return;
            }
            GL11.glVertex2d(doubleValue + Math.sin(d * 0.017453292519943295D) * (double) floatValue4, doubleValue4 + Math.cos(d * 0.017453292519943295D) * (double) floatValue4);
            d += 1.0;
        }
    }

    public static void the(
            int intValue, int intValue2, int intValue3, int intValue4, int intValue5) {
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        RenderUtilities.have(intValue5);
        GL11.glBegin(7);
        GL11.glVertex2i(intValue3, intValue2);
        GL11.glVertex2i(intValue, intValue2);
        GL11.glVertex2i(intValue, intValue4);
        GL11.glVertex2i(intValue3, intValue4);
        GL11.glEnd();
        GL11.glEnable(3553);
        GL11.glDisable(3042);
        GL11.glDisable(2848);
    }

    public static void a(
            float f, float floatValue, float floatValue2, float floatValue3, int intValue) {
        RenderUtilities.have(intValue);
        GL11.glBegin(7);
        GL11.glVertex2d(floatValue2, floatValue);
        GL11.glVertex2d(f, floatValue);
        GL11.glVertex2d(f, floatValue3);
        GL11.glVertex2d(floatValue2, floatValue3);
        GL11.glEnd();
    }

    public static void the(
            float f, float floatValue, float floatValue2, float floatValue3, Color color) {
        RenderUtilities.of(f, floatValue, floatValue2, floatValue3, color.getRGB());
    }

    public static void and(
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3,
            float floatValue4,
            int intValue,
            int intValue2) {
        RenderUtilities.of(f, floatValue, floatValue2, floatValue3, intValue2);
        RenderUtilities.a(f, floatValue, floatValue2, floatValue3, floatValue4, intValue);
    }

    public static void a(
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3,
            float floatValue4,
            int intValue) {
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        RenderUtilities.have(intValue);
        GL11.glLineWidth(floatValue4);
        GL11.glBegin(2);
        GL11.glVertex2d(floatValue2, floatValue);
        GL11.glVertex2d(f, floatValue);
        GL11.glVertex2d(f, floatValue3);
        GL11.glVertex2d(floatValue2, floatValue3);
        GL11.glEnd();
        GL11.glEnable(3553);
        GL11.glDisable(3042);
        GL11.glDisable(2848);
    }

    public static void of(
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3,
            float floatValue4,
            int intValue,
            int intValue2) {
        RenderUtilities.a(f, floatValue, floatValue2, floatValue3, intValue2);
        RenderUtilities.have(intValue);
        GL11.glLineWidth(floatValue4);
        GL11.glBegin(2);
        GL11.glVertex2d(floatValue2, floatValue);
        GL11.glVertex2d(f, floatValue);
        GL11.glVertex2d(f, floatValue3);
        GL11.glVertex2d(floatValue2, floatValue3);
        GL11.glEnd();
    }

    public static void the(float f, float floatValue) {
        int intValue = 0;
        for (; (intValue < 4); intValue++) {
            int intValue2 = (int) (System.nanoTime() / 5000000L * (long) intValue % 360L);
            RenderUtilities.the(f, floatValue, (float) (intValue * 10), intValue2 - 180, intValue2);
        }
        return;
    }

    public static void the(
            float f,
            float floatValue,
            float floatValue2,
            int intValue,
            int intValue2,
            Color color) {
        MinecraftInstance.classProvider.getGlStateManager().enableBlend();
        MinecraftInstance.classProvider.getGlStateManager().disableTexture2D();
        MinecraftInstance.classProvider.getGlStateManager().tryBlendFuncSeparate(770, 771, 1, 0);

        GL11.glColor4f((float) color.getRed() / 255.0F, (float) color.getGreen() / 255.0F, (float) color.getBlue() / 255.0F, (float) color.getAlpha() / 255.0F);
        GL11.glEnable(2848);
        GL11.glLineWidth(2.0f);
        GL11.glBegin(3);
        float floatValue3 = intValue2;
        while (true) {
            if (!(floatValue3 >= (float) intValue)) {
                GL11.glEnd();
                GL11.glDisable(2848);
                MinecraftInstance.classProvider.getGlStateManager().enableTexture2D();
                MinecraftInstance.classProvider.getGlStateManager().disableBlend();
                return;
            }
            GL11.glVertex2f(
                    (float)
                            ((double) f
                                    + Math.cos((double) floatValue3 * 3.141592653589793D / 180.0D)
                                            * (double) (floatValue2 * 1.001F)),
                    (float)
                            ((double) floatValue
                                    + Math.sin((double) floatValue3 * 3.141592653589793D / 180.0D)
                                            * (double) (floatValue2 * 1.001F)));
            floatValue3 -= 4.0F;
        }
    }

    public static void be(IEntity iEntity, double d, int intValue, boolean flag) {
        float f;
        f = 255.0F;
        GL11.glPushMatrix();
        GL11.glDisable(3553);
        GL11.glEnable(2848);
        GL11.glEnable(2832);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        GL11.glHint(3154, 4354);
        GL11.glHint(3155, 4354);
        GL11.glHint(3153, 4354);
        GL11.glDepthMask(false);
        GlStateManager.func_179092_a(516, 0.0f);
        if (flag) {
            GL11.glShadeModel(7425);
        }
        GlStateManager.func_179129_p();
        GL11.glBegin(5);
        double doubleValue =
                iEntity.getLastTickPosX()
                        + (iEntity.getPosX() - iEntity.getLastTickPosX())
                                * (double) MinecraftInstance.mc.getTimer().getRenderPartialTicks()
                        - MinecraftInstance.mc.getRenderManager().getRenderPosX();
        double doubleValue2 =
                iEntity.getLastTickPosY()
                        + (iEntity.getPosY() - iEntity.getLastTickPosY())
                                * (double) MinecraftInstance.mc.getTimer().getRenderPartialTicks()
                        - MinecraftInstance.mc.getRenderManager().getRenderPosY()
                        + Math.sin((double) System.currentTimeMillis() / 200.0D)
                        + 1.0;
        double doubleValue3 =
                iEntity.getLastTickPosZ()
                        + (iEntity.getPosZ() - iEntity.getLastTickPosZ())
                                * (double) MinecraftInstance.mc.getTimer().getRenderPartialTicks()
                        - MinecraftInstance.mc.getRenderManager().getRenderPosZ();
        float floatValue = 0.0f;
        while (true) {
            if (!(((double) floatValue < 6.283185307179586D))) {
                GL11.glEnd();
                if ((flag)) {

                    GL11.glShadeModel(7424);
                }
                GL11.glDepthMask(true);
                GL11.glEnable(2929);
                GlStateManager.func_179092_a(516, 0.1F);
                GlStateManager.func_179089_o();
                GL11.glDisable(2848);
                GL11.glDisable(2848);
                GL11.glEnable(2832);
                GL11.glEnable(3553);
                GL11.glPopMatrix();
                GL11.glColor3f(f, f, f);
                return;
            } else {
                double doubleValue4 = doubleValue + d * Math.cos(floatValue);
                double doubleValue5 = doubleValue3 + d * Math.sin(floatValue);
                Class<HUD> type = HUD.class;
                HUD hUD = (HUD) LiquidBounce.moduleManager.requireModule(type);
                Integer intValue2 = (Integer) ((Value) CustomColor.the).get();
                Integer intValue3 = (Integer) ((Value) CustomColor.be).get();
                Integer intValue4 = (Integer) ((Value) CustomColor.and).get();
                Integer intValue5 = (Integer) ((Value) CustomColor.of).get();
                Integer intValue6 = (Integer) ((Value) CustomColor.a).get();
                Integer intValue7 = (Integer) ((Value) CustomColor.in).get();
                Color color =
                        RenderUtilities.be(
                                new Color(((Number) intValue2).intValue(), ((Number) intValue3).intValue(), ((Number) intValue4).intValue()),
                                new Color(((Number) intValue5).intValue(), ((Number) intValue6).intValue(), ((Number) intValue7).intValue()),
                                (double) floatValue);
                if (flag) {
                    GL11.glColor4f((float) color.getRed() / f, (float) color.getGreen() / f, (float) color.getBlue() / f, 0.0f);
                    GL11.glVertex3d(doubleValue4, doubleValue2 - Math.cos((double) System.currentTimeMillis() / 200.0D) / 2.0D, doubleValue5);

                    GL11.glColor4f((float) color.getRed() / f, (float) color.getGreen() / f, (float) color.getBlue() / f, 0.85F);
                }
                GL11.glVertex3d(doubleValue4, doubleValue2, doubleValue5);
                floatValue = (float) ((double) floatValue + 0.09817477042468103D);
            }
        }
    }

    public static void the(
            float f, float floatValue, float floatValue2, int intValue, int intValue2) {
        MinecraftInstance.classProvider.getGlStateManager().enableBlend();
        MinecraftInstance.classProvider.getGlStateManager().disableTexture2D();
        MinecraftInstance.classProvider.getGlStateManager().tryBlendFuncSeparate(770, 771, 1, 0);
        RenderUtilities.the(Color.WHITE);
        GL11.glEnable(2848);
        GL11.glLineWidth(2.0f);
        GL11.glBegin(3);
        float floatValue3 = intValue2;
        while (true) {
            if (!(floatValue3 >= (float) intValue)) {
                GL11.glEnd();
                GL11.glDisable(2848);
                MinecraftInstance.classProvider.getGlStateManager().enableTexture2D();
                MinecraftInstance.classProvider.getGlStateManager().disableBlend();
                return;
            }
            GL11.glVertex2f(
                    (float)
                            ((double) f
                                    + Math.cos((double) floatValue3 * 3.141592653589793D / 180.0D)
                                            * (double) (floatValue2 * 1.001F)),
                    (float)
                            ((double) floatValue
                                    + Math.sin((double) floatValue3 * 3.141592653589793D / 180.0D)
                                            * (double) (floatValue2 * 1.001F)));
            floatValue3 -= 4.0F;
        }
    }

    public static void be(float f) {
        GL11.glDisable(3008);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        GL11.glDisable(3553);
        GL11.glDisable(2929);
        GL11.glDepthMask(false);
        GL11.glEnable(2884);
        GL11.glEnable(2848);
        GL11.glHint(3154, 4354);
        GL11.glHint(3155, 4354);
        GL11.glLineWidth(f);
    }

    public static void on() {
        GL11.glEnable(3553);
        GL11.glEnable(2929);
        GL11.glDisable(3042);
        GL11.glEnable(3008);
        GL11.glDepthMask(true);
        GL11.glCullFace(1029);
        GL11.glDisable(2848);
        GL11.glHint(3154, 4352);
        GL11.glHint(3155, 4352);
    }

    public static void the(int intValue, int intValue2, float f, Color color) {
        double d = 6.283185307179586D / (double) 50;
        GL11.glPushAttrib(8192);
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(2848);
        GL11.glBegin(6);
        int intValue3 = 0;
        while (true) {
            if (intValue3 >= 50) {
                GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                GL11.glEnd();
                GL11.glPopAttrib();
                return;
            }
            float floatValue = (float) ((double) f * Math.sin((double) intValue3 * d));
            float floatValue2 = (float) ((double) f * Math.cos((double) intValue3 * d));

            GL11.glColor4f((float) color.getRed() / 255.0F, (float) color.getGreen() / 255.0F, (float) color.getBlue() / 255.0F, (float) color.getAlpha() / 255.0F);
            GL11.glVertex2f((float) intValue + floatValue, (float) intValue2 + floatValue2);
            ++intValue3;
        }
    }

    public static void the(
            IResourceLocation iResourceLocation,
            int intValue,
            int intValue2,
            int intValue3,
            int intValue4) {
        GL11.glDisable(2929);
        GL11.glEnable(3042);
        GL11.glDepthMask(false);
        GL14.glBlendFuncSeparate(770, 771, 1, 0);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        MinecraftInstance.mc.getTextureManager().bindTexture(iResourceLocation);
        RenderUtilities.the(intValue, intValue2, 0.0f, 0.0f, intValue3, intValue4, (float) intValue3, (float) intValue4);
        GL11.glDepthMask(true);
        GL11.glDisable(3042);
        GL11.glEnable(2929);
    }

    public static void the(
            ResourceLocation resourceLocation,
            int intValue,
            int intValue2,
            int intValue3,
            int intValue4) {
        GL11.glDisable(2929);
        GL11.glEnable(3042);
        GL11.glDepthMask(false);
        GL14.glBlendFuncSeparate(770, 771, 1, 0);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        MinecraftInstance.mc.getTextureManager().bindTexture(resourceLocation);
        RenderUtilities.the(intValue, intValue2, 0.0f, 0.0f, intValue3, intValue4, (float) intValue3, (float) intValue4);
        GL11.glDepthMask(true);
        GL11.glDisable(3042);
        GL11.glEnable(2929);
    }

    public static void the(
            int intValue,
            int intValue2,
            float f,
            float floatValue,
            int intValue3,
            int intValue4,
            float floatValue2,
            float floatValue3) {
        float floatValue4 = 1.0f / floatValue2;
        float floatValue5 = 1.0f / floatValue3;
        ITessellator iTessellator = MinecraftInstance.classProvider.getTessellatorInstance();
        IWorldRenderer iWorldRenderer = iTessellator.getWorldRenderer();
        iWorldRenderer.begin(7, MinecraftInstance.classProvider.getVertexFormatEnum(WDefaultVertexFormats.POSITION_TEX));
        iWorldRenderer.pos(intValue, intValue2 + intValue4, 0.0).tex(f * floatValue4, (floatValue + (float) intValue4) * floatValue5).endVertex();
        iWorldRenderer.pos(intValue + intValue3, intValue2 + intValue4, 0.0).tex((f + (float) intValue3) * floatValue4, (floatValue + (float) intValue4) * floatValue5).endVertex();
        iWorldRenderer.pos(intValue + intValue3, intValue2, 0.0).tex((f + (float) intValue3) * floatValue4, floatValue * floatValue5).endVertex();
        iWorldRenderer.pos(intValue, intValue2, 0.0).tex(f * floatValue4, floatValue * floatValue5).endVertex();
        iTessellator.draw();
    }

    public static void the(int intValue, int intValue2, int intValue3, int intValue4) {
        GL11.glColor4f((float) intValue / 255.0F, (float) intValue2 / 255.0F, (float) intValue3 / 255.0F, (float) intValue4 / 255.0F);
    }

    public static void the(Color color) {
        RenderUtilities.the(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
    }

    public static void have(int intValue) {
        RenderUtilities.the(intValue >> 16 & 0xFF, intValue >> 8 & 0xFF, intValue & 0xFF, intValue >> 24 & 0xFF);
    }

    public static void the(
            IEntityLivingBase iEntityLivingBase,
            double d,
            double doubleValue,
            double doubleValue2,
            int intValue,
            int intValue2) {
        GL11.glPushMatrix();
        GL11.glTranslated(d, doubleValue, doubleValue2);
        GL11.glRotated(-MinecraftInstance.mc.getRenderManager().getPlayerViewY(), 0.0, 1.0, 0.0);
        GL11.glScaled(-0.1D, -0.1D, 0.1D);
        GL11.glDisable(2929);
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glDepthMask(true);
        RenderUtilities.have(intValue);
        GL11.glCallList(of[0]);
        RenderUtilities.have(intValue2);
        GL11.glCallList(of[1]);
        GL11.glTranslated(0.0, 21.0D + -(iEntityLivingBase.getEntityBoundingBox().getMaxY() - iEntityLivingBase.getEntityBoundingBox().getMinY()) * 12.0D, 0.0);
        RenderUtilities.have(intValue);
        GL11.glCallList(of[2]);
        RenderUtilities.have(intValue2);
        GL11.glCallList(of[3]);
        GL11.glEnable(2929);
        GL11.glEnable(3553);
        GL11.glDisable(3042);
        GL11.glPopMatrix();
    }

    public static void the(WBlockPos wBlockPos, int intValue, int intValue2) {
        IRenderManager iRenderManager = MinecraftInstance.mc.getRenderManager();

        double d = (double) ((WVec3i) wBlockPos).getX() + 0.5D - iRenderManager.getRenderPosX();

        double doubleValue = (double) ((WVec3i) wBlockPos).getY() - iRenderManager.getRenderPosY();

        double doubleValue2 = (double)((WVec3i) wBlockPos).getZ() + 0.5D - iRenderManager.getRenderPosZ();
        GL11.glPushMatrix();
        GL11.glTranslated(d, doubleValue, doubleValue2);
        GL11.glRotated(-MinecraftInstance.mc.getRenderManager().getPlayerViewY(), 0.0, 1.0, 0.0);
        GL11.glScaled(-0.1D, -0.1D, 0.1D);
        GL11.glDisable(2929);
        GL11.glEnable(3042);
        GL11.glDisable(3553);
        GL11.glBlendFunc(770, 771);
        GL11.glDepthMask(true);
        RenderUtilities.have(intValue);
        GL11.glCallList(of[0]);
        RenderUtilities.have(intValue2);
        GL11.glCallList(of[1]);
        GL11.glTranslated(0.0, 9.0D, 0.0);
        RenderUtilities.have(intValue);
        GL11.glCallList(of[2]);
        RenderUtilities.have(intValue2);
        GL11.glCallList(of[3]);
        GL11.glEnable(2929);
        GL11.glEnable(3553);
        GL11.glDisable(3042);
        GL11.glPopMatrix();
    }

    public static void the(String text, double d, double doubleValue, double doubleValue2) {
        IRenderManager iRenderManager = MinecraftInstance.mc.getRenderManager();
        GL11.glPushMatrix();
        GL11.glTranslated(d - iRenderManager.getRenderPosX(), doubleValue - iRenderManager.getRenderPosY(), doubleValue2 - iRenderManager.getRenderPosZ());
        GL11.glNormal3f(0.0f, 1.0f, 0.0f);
        GL11.glRotatef(-MinecraftInstance.mc.getRenderManager().getPlayerViewY(), 0.0f, 1.0f, 0.0f);
        GL11.glRotatef(MinecraftInstance.mc.getRenderManager().getPlayerViewX(), 1.0f, 0.0f, 0.0f);
        GL11.glScalef(-0.05F, -0.05F, 0.05F);
        RenderUtilities.the(2896, false);
        RenderUtilities.the(2929, false);
        RenderUtilities.the(3042, true);
        GL11.glBlendFunc(770, 771);
        int intValue = FontCatalog.be.getStringWidth(text) / 2;
        RenderUtilities.the(-intValue - 1, -1, intValue + 1, FontCatalog.be.getFontHeight(), Integer.MIN_VALUE);
        Color color = Color.WHITE;
        FontCatalog.be.drawString(text, -intValue, 1.5F, color.getRGB(), true);
        RenderUtilities.recoveredMethod_449bb3d6cafe();
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glPopMatrix();
    }

    public static void the(
            double d, double doubleValue, double doubleValue2, double doubleValue3, float f) {
        GL11.glDisable(3553);
        GL11.glLineWidth(f);
        GL11.glBegin(1);
        GL11.glVertex2d(d, doubleValue);
        GL11.glVertex2d(doubleValue2, doubleValue3);
        GL11.glEnd();
        GL11.glEnable(3553);
    }

    public static void a(float f, float floatValue, float floatValue2, float floatValue3) {
        IScaledResolution iScaledResolution = MinecraftInstance.classProvider.createScaledResolution(MinecraftInstance.mc);
        int scaleFactor = iScaledResolution.getScaleFactor();
        GL11.glScissor(
                (int) (f * (float) scaleFactor),
                (int)
                        (((float) iScaledResolution.getScaledHeight() - floatValue3)
                                * (float) scaleFactor),
                (int) ((floatValue2 - f) * (float) scaleFactor),
                (int) ((floatValue3 - floatValue) * (float) scaleFactor));
    }

    public static void recoveredMethod_449bb3d6cafe() {
        and.forEach(
                (intValue, flag) -> {
                    if (!flag) {
                        GL11.glDisable(intValue);
                        return;
                    }
                    GL11.glEnable(intValue);
                });
    }

    public static void it(int intValue) {
        RenderUtilities.the(intValue, true);
    }

    public static void the(int... nArray) {
        int length = nArray.length;
        int index = 0;
        for (; (index < length); index++) {
            RenderUtilities.the(nArray[index], true);
        }
        return;
    }

    public static void I(int intValue) {
        RenderUtilities.the(intValue, true);
    }

    public static void be(int... nArray) {
        int length = nArray.length;
        int index = 0;
        for (; (index < length); ++index) {
            RenderUtilities.the(nArray[index], false);
        }
        return;
    }

    public static void the(int intValue, boolean flag) {
        and.put(intValue, GL11.glGetBoolean(intValue));
        RenderUtilities.be(intValue, flag);
    }

    public static void the(
            double d,
            double doubleValue,
            double doubleValue2,
            float f,
            float floatValue,
            int intValue,
            float floatValue2) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179147_l();
        GlStateManager.func_179090_x();
        GlStateManager.func_179118_c();
        GlStateManager.func_179120_a(770, 771, 1, 0);
        GL11.glEnable(2848);
        GL11.glLineWidth(floatValue2);
        GL11.glBegin(3);
        for (int i = (int) ((double) f / 360.0D * 100.0D);
                i <= (int) ((double) floatValue / 360.0D * 100.0D);
                i += 6) {
            double doubleValue3 = 6.283185307179586D * (double) i / 100.0D + Math.toRadians(180.0D);
            RenderUtilities.that(intValue);
            GL11.glVertex2d(d + Math.sin(doubleValue3) * doubleValue2, doubleValue + Math.cos(doubleValue3) * doubleValue2);
            i -= 5;
        }
        GL11.glEnd();
        GlStateManager.func_179084_k();
        GlStateManager.func_179141_d();
        GlStateManager.func_179098_w();
        GL11.glDisable(2848);
        GlStateManager.func_179121_F();
        GlStateManager.func_179117_G();
    }

    public static void in(float f, float floatValue, float floatValue2, float floatValue3) {
        GL11.glColor4f(f / 255.0F, floatValue / 255.0F, floatValue2 / 255.0F, floatValue3 / 255.0F);
    }

    public static void be(Color color) {
        RenderUtilities.in(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
    }

    public static void be(double d, double doubleValue, double doubleValue2, double doubleValue3) {
        GL11.glColor4d(d, doubleValue, doubleValue2, doubleValue3);
    }

    public static void that(int intValue) {
        RenderUtilities.and(intValue, (float) (intValue >> 24 & 0xFF) / 255.0F);
    }

    public static void and(int intValue, float f) {
        GlStateManager.func_179131_c((float)(intValue >> 16 & 0xFF) / 255.0F, (float)(intValue >> 8 & 0xFF) / 255.0F, (float)(intValue & 0xFF) / 255.0F, f);
    }

    public static void the(
            int intValue,
            int intValue2,
            float f,
            float floatValue,
            int intValue3,
            int intValue4,
            int intValue5,
            int intValue6,
            float floatValue2,
            float floatValue3) {
        float floatValue4 = 1.0f / floatValue2;
        float floatValue5 = 1.0f / floatValue3;
        ITessellator iTessellator = MinecraftInstance.classProvider.getTessellatorInstance();
        IWorldRenderer iWorldRenderer = iTessellator.getWorldRenderer();
        iWorldRenderer.begin(7, MinecraftInstance.classProvider.getVertexFormatEnum(WDefaultVertexFormats.POSITION_TEX));
        iWorldRenderer.pos(intValue, intValue2 + intValue6, 0.0).tex(f * floatValue4, (floatValue + (float) intValue4) * floatValue5).endVertex();
        iWorldRenderer.pos(intValue + intValue5, intValue2 + intValue6, 0.0).tex((f + (float) intValue3) * floatValue4, (floatValue + (float) intValue4) * floatValue5).endVertex();
        iWorldRenderer.pos(intValue + intValue5, intValue2, 0.0).tex((f + (float) intValue3) * floatValue4, floatValue * floatValue5).endVertex();
        iWorldRenderer.pos(intValue, intValue2, 0.0).tex(f * floatValue4, floatValue * floatValue5).endVertex();
        iTessellator.draw();
    }

    public static void be(
            double d,
            double doubleValue,
            double doubleValue2,
            double doubleValue3,
            double doubleValue4) {
        RenderUtilities.be((float) d, (float) doubleValue, (float) doubleValue2, (float) doubleValue3, (float) doubleValue4);
    }

    static {
        Framebuffer framebuffer;
        float f = -7.0F;

        float floatValue = -20.0F;

        and = new HashMap<Integer, Boolean>();
        of = new int[4];
        be = framebuffer = new Framebuffer(1, 1, false);
        int index = 0;
        while (true) {
            if (index >= of.length) {
                GL11.glNewList(of[0], 4864);
                RenderUtilities.and(f, 2.0f, -4.0F, 3.0F);
                RenderUtilities.and(4.0F, 2.0f, 7.0F, 3.0F);
                RenderUtilities.and(f, 0.5F, -6.0F, 3.0F);
                RenderUtilities.and(6.0F, 0.5F, 7.0F, 3.0F);
                GL11.glEndList();
                GL11.glNewList(of[1], 4864);
                RenderUtilities.and(f, 3.0F, -4.0F, 3.3F);
                RenderUtilities.and(4.0F, 3.0F, 7.0F, 3.3F);
                RenderUtilities.and(-7.3F, 0.5F, f, 3.3F);
                RenderUtilities.and(7.0F, 0.5F, 7.3F, 3.3F);
                GL11.glEndList();
                GL11.glNewList(of[2], 4864);
                RenderUtilities.and(4.0F, floatValue, 7.0F, -19.0F);
                RenderUtilities.and(f, floatValue, -4.0F, -19.0F);
                RenderUtilities.and(6.0F, floatValue, 7.0F, -17.5F);
                RenderUtilities.and(f, floatValue, -6.0F, -17.5F);
                GL11.glEndList();
                GL11.glNewList(of[3], 4864);
                RenderUtilities.and(7.0F, floatValue, 7.3F, -17.5F);
                RenderUtilities.and(-7.3F, floatValue, f, -17.5F);
                RenderUtilities.and(4.0F, -20.3F, 7.3F, floatValue);
                RenderUtilities.and(-7.3F, -20.3F, -4.0F, floatValue);
                GL11.glEndList();
                break;
            }
            RenderUtilities.of[index] = GL11.glGenLists(1);
            index++;
        }
    }
}
