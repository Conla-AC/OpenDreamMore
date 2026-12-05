package net.ccbluex.liquidbounce.render;

import java.awt.Color;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.module.modules.render.HUD;
import net.ccbluex.liquidbounce.render.shader.GaussianBlurShader;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.utils.render.stencil.WorldFramebufferStencil;
import net.ccbluex.liquidbounce.value.Value;

public class PrimitiveRenderUtils {
    public static void the(float f, float floatValue, float floatValue2, float floatValue3) {
        Class<HUD> type = HUD.class;

        HUD hUD = (HUD) LiquidBounce.moduleManager.requireModule(type);
        WorldFramebufferStencil.the();
        Color color = new Color(-2);
        RenderUtilities.of(f, floatValue, f + floatValue2, floatValue + floatValue3, color.getRGB());
        WorldFramebufferStencil.the(1);

        GaussianBlurShader.the(((Number)((Integer)((Value) hUD.getBlurRadiusValue()).getValue())).floatValue());
        WorldFramebufferStencil.be();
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
        WorldFramebufferStencil.the();
        Color color = new Color(-2);
        RenderUtilities.the(f, floatValue, f + floatValue2, floatValue + floatValue3, floatValue4, 6, color.getRGB());
        WorldFramebufferStencil.the(1);
        GaussianBlurShader.the(floatValue5);
        WorldFramebufferStencil.be();
    }

    public static void be(float f, float floatValue, float floatValue2, float floatValue3) {
        Class<HUD> type = HUD.class;

        HUD hUD = (HUD) LiquidBounce.moduleManager.requireModule(type);
        WorldFramebufferStencil.the();
        Color color = new Color(-2);
        RenderUtilities.of(f, floatValue, f + (floatValue2 - f), floatValue + (floatValue3 - floatValue), color.getRGB());
        WorldFramebufferStencil.the(1);

        GaussianBlurShader.the(((Number)((Integer)((Value) hUD.getBlurRadiusValue()).getValue())).floatValue());
        WorldFramebufferStencil.be();
    }

    public static void the(
            float f, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
        Class<HUD> type = HUD.class;

        HUD hUD = (HUD) LiquidBounce.moduleManager.requireModule(type);
        WorldFramebufferStencil.the();
        Color color = new Color(-2);
        RenderUtilities.of(f, floatValue, f + floatValue2, floatValue + floatValue3, color.getRGB());
        WorldFramebufferStencil.the(1);
        GaussianBlurShader.the(floatValue4);
        WorldFramebufferStencil.be();
    }

    public static void the(
            float f, float floatValue, float floatValue2, float floatValue3, int intValue) {
        WorldFramebufferStencil.the();
        Color color = new Color(-2);
        RenderUtilities.the(f, floatValue, f + floatValue2, floatValue + floatValue3, (float) intValue, 6, color.getRGB());
        WorldFramebufferStencil.the(1);
        GaussianBlurShader.the(8.0F);
        WorldFramebufferStencil.be();
    }
}
