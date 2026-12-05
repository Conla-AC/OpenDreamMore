package net.ccbluex.liquidbounce.utils.render.shader;

import java.awt.Color;
import net.ccbluex.liquidbounce.render.shader.ShapeShaderProgram;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.render.ColorBlendUtils;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;

public class RoundedRectangleShader extends MinecraftInstance {
    private static final ShapeShaderProgram the;
    private static final ShapeShaderProgram be;

    public static void the(
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3,
            float floatValue4,
            Color color,
            Color color2,
            Color color3,
            Color color4) {
        ScaledResolution scaledResolution = new ScaledResolution(Minecraft.func_71410_x());
        RenderUtilities.with();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);

        be.the();

        float[] fArray2 =
                new float[] {
                    f * (float) scaledResolution.func_78325_e(),
                    (float) Minecraft.func_71410_x().field_71440_d
                            - floatValue3 * (float) scaledResolution.func_78325_e()
                            - floatValue * (float) scaledResolution.func_78325_e()
                };

        be.the("location", fArray2);

        float[] fArray4 = new float[] { floatValue2 * (float) scaledResolution.func_78325_e(), floatValue3 * (float) scaledResolution.func_78325_e() };

        be.the("rectSize", fArray4);
        float[] fArray5 = new float[] {floatValue4};

        be.the("alpha", fArray5);
        float[] fArray6 = new float[] { (float) color.getRed() / 255.0F, (float) color.getGreen() / 255.0F, (float) color.getBlue() / 255.0F };

        be.the("color1", fArray6);
        float[] fArray8 = new float[] { (float) color2.getRed() / 255.0F, (float) color2.getGreen() / 255.0F, (float) color2.getBlue() / 255.0F };

        be.the("color2", fArray8);
        float[] fArray10 = new float[] { (float) color3.getRed() / 255.0F, (float) color3.getGreen() / 255.0F, (float) color3.getBlue() / 255.0F };

        be.the("color3", fArray10);
        float[] fArray12 = new float[] { (float) color4.getRed() / 255.0F, (float) color4.getGreen() / 255.0F, (float) color4.getBlue() / 255.0F };

        be.the("color4", fArray12);
        ShapeShaderProgram.the(f, floatValue, floatValue2, floatValue3);

        be.be();
        GlStateManager.func_179084_k();
    }

    public static void the(
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3,
            float floatValue4,
            Color color,
            Color color2) {
        RoundedRectangleShader.the(f, floatValue, floatValue2, floatValue3, floatValue4, color, color, color2, color2);
    }

    public static void be(
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3,
            float floatValue4,
            Color color,
            Color color2) {
        RoundedRectangleShader.the(f, floatValue, floatValue2, floatValue3, floatValue4, color2, color, color2, color);
    }

    public static void the(
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3,
            float floatValue4,
            Color color,
            Color color2,
            Runnable runnable) {
        RoundedRectangleShader.the(f, floatValue, floatValue2, floatValue3, floatValue4, color, color, color2, color2, runnable);
    }

    public static void be(
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3,
            float floatValue4,
            Color color,
            Color color2,
            Runnable runnable) {
        RoundedRectangleShader.the(f, floatValue, floatValue2, floatValue3, floatValue4, color2, color, color2, color, runnable);
    }

    public static void and(
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3,
            float floatValue4,
            Color color,
            Color color2,
            Runnable runnable) {
        Color color3 = ColorBlendUtils.and(color2, color, 0.5F);
        RoundedRectangleShader.the(f, floatValue, floatValue2, floatValue3, floatValue4, color, color3, color3, color2, runnable);
    }

    public static void the(
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3,
            float floatValue4,
            Color color,
            Color color2,
            Color color3,
            Color color4,
            Runnable runnable) {
        RenderUtilities.with();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);

        the.the();
        ScaledResolution scaledResolution = new ScaledResolution(Minecraft.func_71410_x());

        float[] fArray2 =
                new float[] {
                    f * (float) scaledResolution.func_78325_e(),
                    (float) Minecraft.func_71410_x().field_71440_d
                            - floatValue3 * (float) scaledResolution.func_78325_e()
                            - floatValue * (float) scaledResolution.func_78325_e()
                };

        the.the("location", fArray2);

        float[] fArray4 = new float[] { floatValue2 * (float) scaledResolution.func_78325_e(), floatValue3 * (float) scaledResolution.func_78325_e() };

        the.the("rectSize", fArray4);
        float[] fArray5 = new float[] {floatValue4};

        the.the("alpha", fArray5);
        int[] nArray = new int[] {0};

        the.the("tex", nArray);
        float[] fArray6 = new float[] { (float) color.getRed() / 255.0F, (float) color.getGreen() / 255.0F, (float) color.getBlue() / 255.0F };

        the.the("color1", fArray6);
        float[] fArray8 = new float[] { (float) color2.getRed() / 255.0F, (float) color2.getGreen() / 255.0F, (float) color2.getBlue() / 255.0F };

        the.the("color2", fArray8);
        float[] fArray10 = new float[] { (float) color3.getRed() / 255.0F, (float) color3.getGreen() / 255.0F, (float) color3.getBlue() / 255.0F };

        the.the("color3", fArray10);
        float[] fArray12 = new float[] { (float) color4.getRed() / 255.0F, (float) color4.getGreen() / 255.0F, (float) color4.getBlue() / 255.0F };

        the.the("color4", fArray12);
        runnable.run();

        the.be();
        GlStateManager.func_179084_k();
    }

    static {
        the = new ShapeShaderProgram("more/shader/fragment/gradientmask.frag");
        be = new ShapeShaderProgram("more/shader/fragment/gradient.frag");
    }
}
