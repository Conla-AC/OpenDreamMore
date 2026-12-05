package net.ccbluex.liquidbounce.render;

import java.awt.Color;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.module.modules.render.HUD;
import net.ccbluex.liquidbounce.render.shader.GaussianBlurPassShader;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.utils.render.stencil.BlurFramebufferStencil;
import net.ccbluex.liquidbounce.value.Value;

public class ShapeDrawUtils {
    public static void the(float f, float floatValue, float floatValue2, float floatValue3) {
        Class<HUD> type = HUD.class;

        HUD hUD = (HUD) LiquidBounce.moduleManager.requireModule(type);
        BlurFramebufferStencil.the();
        Color color = new Color(-2);
        RenderUtilities.of(f, floatValue, f + floatValue2, floatValue + floatValue3, color.getRGB());
        BlurFramebufferStencil.the(1);

        GaussianBlurPassShader.the(((Number)((Integer)((Value) hUD.getGlobalBlurStrengthValue()).get())).floatValue());
        BlurFramebufferStencil.be();
    }

    public static void the(
            float f, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
        BlurFramebufferStencil.the();
        Color color = new Color(-2);
        RenderUtilities.of(f, floatValue, f + floatValue2, floatValue + floatValue3, color.getRGB());
        BlurFramebufferStencil.the(1);
        GaussianBlurPassShader.the(floatValue4);
        BlurFramebufferStencil.be();
    }

    public static void the(
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3,
            float floatValue4,
            float floatValue5) {
        Class<HUD> type = HUD.class;

        HUD hUD = (HUD) LiquidBounce.moduleManager.requireModule(type);
        BlurFramebufferStencil.the();
        Color color = new Color(-2);
        RenderUtilities.the(f, floatValue, f + floatValue2, floatValue + floatValue3, floatValue4, 6, color.getRGB());
        BlurFramebufferStencil.the(1);
        GaussianBlurPassShader.the(floatValue5);
        BlurFramebufferStencil.be();
    }

    public static void the(Runnable runnable) {
        Class<HUD> type = HUD.class;

        HUD hUD = (HUD) LiquidBounce.moduleManager.requireModule(type);
        BlurFramebufferStencil.the();
        runnable.run();
        BlurFramebufferStencil.the(1);

        GaussianBlurPassShader.the(((Number)((Integer)((Value) hUD.getGlobalBlurStrengthValue()).get())).intValue());
        BlurFramebufferStencil.be();
    }

    public static void be(
            float f, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
        Class<HUD> type = HUD.class;

        HUD hUD = (HUD) LiquidBounce.moduleManager.requireModule(type);
        BlurFramebufferStencil.the();
        Color color = new Color(-2);
        RenderUtilities.the(f, floatValue, f + floatValue2, floatValue + floatValue3, floatValue4, 6, color.getRGB());
        BlurFramebufferStencil.the(1);

        GaussianBlurPassShader.the(((Number)((Integer)((Value) hUD.getGlobalBlurStrengthValue()).get())).floatValue());
        BlurFramebufferStencil.be();
    }
}
