package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import java.awt.Color;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.modules.render.CustomColor;
import net.ccbluex.liquidbounce.features.module.modules.render.HUD;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;

public final class ColorRingRenderer {
    public static final ColorRingRenderer the;

    @JvmStatic
    public static final void the(
            float f, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
        GlStateManager.func_179147_l();
        GlStateManager.func_179090_x();
        GlStateManager.func_179120_a(770, 771, 1, 0);
        GL11.glEnable(2848);
        GL11.glLineWidth(2.0f);
        GL11.glBegin(3);
        float floatValue5 = floatValue4;
        LiquidBounce he2 = LiquidBounce.INSTANCE;
        Class<HUD> type = HUD.class;

        Module module2 = he2.getModuleManager().getModule(type);
        if (module2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.render.HUD");
        }
        HUD hUD = (HUD) module2;
        while (true) {
            Color color;
            if (!(floatValue5 >= floatValue3)) {
                GL11.glEnd();
                GL11.glDisable(2848);
                GlStateManager.func_179098_w();
                GlStateManager.func_179084_k();
                return;
            }

            Number number = (Number) ((Value) CustomColor.the).get();

            Number number2 = (Number) ((Value) CustomColor.be).get();

            Number number3 = (Number) ((Value) CustomColor.and).get();

            Number number4 = (Number) ((Value) CustomColor.of).get();

            Number number5 = (Number) ((Value) CustomColor.a).get();

            Number number6 = (Number) ((Value) CustomColor.in).get();
            double d = (double) System.currentTimeMillis() / 360.0D + (double)(floatValue5 * 34.0F / 360.0F * 56.0F / 100.0F);
            Color color2 = new Color(number4.intValue(), number5.intValue(), number6.intValue(), 1);
            Color color3 = new Color(number.intValue(), number2.intValue(), number3.intValue());

            double doubleValue = Math.abs(d);
            Color colorValue = RenderUtilities.be(color3, color2, doubleValue / 10.0D);
            Intrinsics.checkExpressionValueIsNotNull(colorValue, "");
            color = colorValue;
            int rgb = color.getRGB();
            float floatValue6 = (float) (rgb >> 24 & 0xFF) / 255.0F;

            GlStateManager.func_179131_c((float)(rgb >> 16 & 0xFF) / 255.0F, (float)(rgb >> 8 & 0xFF) / 255.0F, (float)(rgb & 0xFF) / 255.0F, floatValue6);
            double doubleValue2 = (double) floatValue5 * 3.141592653589793D / 180.0D;
            double doubleValue3 = f;

            doubleValue = Math.cos(doubleValue2);
            doubleValue2 = (double) floatValue5 * 3.141592653589793D / 180.0D;
            double doubleValue4 = floatValue;

            GL11.glVertex2f((float)(doubleValue3 + doubleValue * (double)(floatValue2 * 1.001F)), (float)(doubleValue4 + Math.sin(doubleValue2) * (double)(floatValue2 * 1.001F)));
            floatValue5 -= 4.0F;
        }
    }

    private ColorRingRenderer() {}

    static {
        ColorRingRenderer describe2;
        the = describe2 = new ColorRingRenderer();
    }
}
