package net.ccbluex.liquidbounce.utils.render;

import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;

public class GlStateScopes {
    public static void the(int intValue, Runnable runnable) {
        GL11.glBegin(intValue);
        runnable.run();
        GL11.glEnd();
    }

    public static void the(Runnable runnable) {
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        GL11.glDisable(3553);
        runnable.run();
        GL11.glEnable(3553);
        GlStateManager.func_179084_k();
    }

    public static void the(float f, float floatValue, float floatValue2, Runnable runnable) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(f, floatValue, 0.0f);
        GlStateManager.func_179114_b(floatValue2, 0.0f, 0.0f, -1.0F);
        GlStateManager.func_179109_b(-f, -floatValue, 0.0f);
        runnable.run();
        GlStateManager.func_179121_F();
    }
}
