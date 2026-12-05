package net.ccbluex.liquidbounce.utils.render;

import java.awt.Color;
import net.ccbluex.liquidbounce.utils.render.shader.ShapeShader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;

public class ShapeRenderer {
    private static final ShapeShader and;
    private static final ShapeShader of;
    public static ShapeShader the;
    private static ShapeShader a;
    public static ShapeShader be;

    public static void the(
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3,
            float floatValue4,
            Color color) {
        ShapeRenderer.the(f, floatValue, floatValue2, floatValue3, floatValue4, false, color);
    }

    public static void be(
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3,
            float floatValue4,
            Color color) {
        GlStateManager.func_179117_G();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);

        a.the();
        ShapeRenderer.the(f, floatValue, floatValue2, floatValue3, floatValue4, a);

        float[] fArray2 = new float[] { (float) color.getRed() / 255.0F, (float) color.getGreen() / 255.0F, (float) color.getBlue() / 255.0F, (float) color.getAlpha() / 255.0F };

        a.the("color", fArray2);
        ShapeShader.the(f - 1.0f, floatValue - 1.0f, floatValue2 + 2.0f, floatValue3 + 2.0f);

        a.be();
        GlStateManager.func_179084_k();
    }

    public static void the(
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3,
            float floatValue4,
            Color color,
            float floatValue5) {
        ShapeRenderer.the(
                f + floatValue2 - floatValue2 * floatValue5,
                floatValue + floatValue3 / 2.0f - floatValue3 / 2.0f * floatValue5,
                floatValue2 * floatValue5,
                floatValue3 * floatValue5,
                floatValue4,
                false,
                color);
    }

    public static void the(
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3,
            float floatValue4,
            Color color,
            Color color2) {
        ShapeRenderer.the(f, floatValue, floatValue2, floatValue3, floatValue4, color, color, color2, color2);
    }

    public static void be(
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3,
            float floatValue4,
            Color color,
            Color color2) {
        ShapeRenderer.the(f, floatValue, floatValue2, floatValue3, floatValue4, color2, color, color2, color);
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
            Color color4) {
        GlStateManager.func_179117_G();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);

        of.the();
        ShapeRenderer.be(f, floatValue, floatValue2, floatValue3, floatValue4, of);
        float[] fArray = new float[] { (float) color.getRed() / 255.0F, (float) color.getGreen() / 255.0F, (float) color.getBlue() / 255.0F, (float) color.getAlpha() / 255.0F };

        of.the("color1", fArray);
        float[] fArray3 =
                new float[] {
                    (float) color2.getRed() / 255.0F,
                    (float) color2.getGreen() / 255.0F,
                    (float) color2.getBlue() / 255.0F,
                    (float) color2.getAlpha() / 255.0F
                };

        of.the("color2", fArray3);
        float[] fArray5 =
                new float[] {
                    (float) color3.getRed() / 255.0F,
                    (float) color3.getGreen() / 255.0F,
                    (float) color3.getBlue() / 255.0F,
                    (float) color3.getAlpha() / 255.0F
                };

        of.the("color3", fArray5);
        float[] fArray7 =
                new float[] {
                    (float) color4.getRed() / 255.0F,
                    (float) color4.getGreen() / 255.0F,
                    (float) color4.getBlue() / 255.0F,
                    (float) color4.getAlpha() / 255.0F
                };

        of.the("color4", fArray7);
        ShapeShader.the(f - 1.0f, floatValue - 1.0f, floatValue2 + 2.0f, floatValue3 + 2.0f);

        of.be();
        GlStateManager.func_179084_k();
    }

    public static void be(
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3,
            float floatValue4,
            Color color,
            Color color2,
            Color color3,
            Color color4) {
        GlStateManager.func_179117_G();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);

        of.the();
        ShapeRenderer.be(f, floatValue, floatValue2, floatValue3, floatValue4, of);
        float[] fArray = new float[] { (float) color.getRed() / 255.0F, (float) color.getGreen() / 255.0F, (float) color.getBlue() / 255.0F, (float) color.getAlpha() / 255.0F };

        of.the("color1", fArray);
        float[] fArray3 =
                new float[] {
                    (float) color2.getRed() / 255.0F,
                    (float) color2.getGreen() / 255.0F,
                    (float) color2.getBlue() / 255.0F,
                    (float) color2.getAlpha() / 255.0F
                };

        of.the("color2", fArray3);
        float[] fArray5 =
                new float[] {
                    (float) color3.getRed() / 255.0F,
                    (float) color3.getGreen() / 255.0F,
                    (float) color3.getBlue() / 255.0F,
                    (float) color3.getAlpha() / 255.0F
                };

        of.the("color3", fArray5);
        float[] fArray7 =
                new float[] {
                    (float) color4.getRed() / 255.0F,
                    (float) color4.getGreen() / 255.0F,
                    (float) color4.getBlue() / 255.0F,
                    (float) color4.getAlpha() / 255.0F
                };

        of.the("color4", fArray7);
        ShapeShader.the(f - 1.0f, floatValue - 1.0f, floatValue2 + 2.0f, floatValue3 + 2.0f);

        of.be();
        GlStateManager.func_179084_k();
    }

    public static void the(
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3,
            float floatValue4,
            boolean flag,
            Color color) {
        GlStateManager.func_179117_G();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);

        the.the();
        ShapeRenderer.be(f, floatValue, floatValue2, floatValue3, floatValue4, the);
        int[] nArray = new int[] {!flag ? 0 : 1};

        the.the("blur", nArray);

        float[] fArray2 = new float[] { (float) color.getRed() / 255.0F, (float) color.getGreen() / 255.0F, (float) color.getBlue() / 255.0F, (float) color.getAlpha() / 255.0F };

        the.the("color", fArray2);
        ShapeShader.the(f - 1.0f, floatValue - 1.0f, floatValue2 + 2.0f, floatValue3 + 2.0f);

        the.be();
        GlStateManager.func_179084_k();
    }

    private static void the(
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3,
            float floatValue4,
            ShapeShader doctor2) {
        ScaledResolution scaledResolution = new ScaledResolution(Minecraft.func_71410_x());

        doctor2.the(
                "location",
                new float[] {
                    f * (float) scaledResolution.func_78325_e(),
                    (float) Minecraft.func_71410_x().field_71440_d
                            - floatValue3 * (float) scaledResolution.func_78325_e()
                            - floatValue * (float) scaledResolution.func_78325_e()
                });

        doctor2.the("rectSize", new float[] { floatValue2 * (float) scaledResolution.func_78325_e(), floatValue3 * (float) scaledResolution.func_78325_e() });

        doctor2.the("radius", new float[] {floatValue4 * (float) scaledResolution.func_78325_e()});
    }

    public static void the(
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3,
            float floatValue4,
            float floatValue5,
            Color color,
            Color color2) {
        GlStateManager.func_179117_G();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);

        be.the();
        ScaledResolution scaledResolution = new ScaledResolution(Minecraft.func_71410_x());
        ShapeRenderer.be(f, floatValue, floatValue2, floatValue3, floatValue4, be);
        float[] fArray = new float[] {floatValue5 * (float) scaledResolution.func_78325_e()};

        be.the("outlineThickness", fArray);
        float[] fArray2 = new float[] { (float) color.getRed() / 255.0F, (float) color.getGreen() / 255.0F, (float) color.getBlue() / 255.0F, (float) color.getAlpha() / 255.0F };

        be.the("color", fArray2);
        float[] fArray4 =
                new float[] {
                    (float) color2.getRed() / 255.0F,
                    (float) color2.getGreen() / 255.0F,
                    (float) color2.getBlue() / 255.0F,
                    (float) color2.getAlpha() / 255.0F
                };

        be.the("outlineColor", fArray4);
        ShapeShader.the(f - (2.0f + floatValue5), floatValue - (2.0f + floatValue5), floatValue2 + (4.0F + floatValue5 * 2.0f), floatValue3 + (4.0F + floatValue5 * 2.0f));

        be.be();
        GlStateManager.func_179084_k();
    }

    public static void the(
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3,
            float floatValue4,
            float floatValue5) {
        GlStateManager.func_179117_G();

        and.the();
        int[] nArray = new int[] {0};

        and.the("textureIn", nArray);
        ShapeRenderer.be(f, floatValue, floatValue2, floatValue3, floatValue4, and);
        float[] fArray = new float[] {floatValue5};

        and.the("alpha", fArray);
        ShapeShader.the(f - 1.0f, floatValue - 1.0f, floatValue2 + 2.0f, floatValue3 + 2.0f);

        and.be();
        GlStateManager.func_179084_k();
    }

    private static void be(
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3,
            float floatValue4,
            ShapeShader doctor2) {
        ScaledResolution scaledResolution = new ScaledResolution(Minecraft.func_71410_x());

        doctor2.the(
                "location",
                new float[] {
                    f * (float) scaledResolution.func_78325_e(),
                    (float) Minecraft.func_71410_x().field_71440_d
                            - floatValue3 * (float) scaledResolution.func_78325_e()
                            - floatValue * (float) scaledResolution.func_78325_e()
                });

        doctor2.the("rectSize", new float[] { floatValue2 * (float) scaledResolution.func_78325_e(), floatValue3 * (float) scaledResolution.func_78325_e() });

        doctor2.the("radius", new float[] {floatValue4 * (float) scaledResolution.func_78325_e()});
    }

    static {
        ShapeShader doctor2;
        ShapeShader doctor3;
        ShapeShader doctor4;
        and = new ShapeShader("more/shader/fragment/roundrecttextured.frag");
        of = new ShapeShader("roundedRectGradient");
        the = doctor4 = new ShapeShader("roundedRect");
        a = doctor3 = new ShapeShader("circle");
        be = doctor2 = new ShapeShader("more/shader/fragment/roundrectoutline.frag");
    }
}
