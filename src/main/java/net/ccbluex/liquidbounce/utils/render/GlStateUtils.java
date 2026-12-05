package net.ccbluex.liquidbounce.utils.render;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;

public class GlStateUtils {
    public static void the(int intValue, int intValue2, int intValue3, int intValue4) {
        int intValue5 = new ScaledResolution(Minecraft.func_71410_x()).func_78325_e();
        GL11.glPushMatrix();
        GL11.glEnable(3089);
        GL11.glScissor(intValue * intValue5, Minecraft.func_71410_x().field_71440_d - (intValue2 + intValue4) * intValue5, intValue3 * intValue5, intValue4 * intValue5);
    }

    public static void the() {
        GL11.glDisable(3089);
        GL11.glPopMatrix();
    }

    public static void be() {
        GL11.glDisable(2848);
        GL11.glDisable(2881);
        GL11.glEnable(2832);
    }

    public static void and() {
        GL11.glPushMatrix();
    }

    public static void of() {
        GL11.glPopMatrix();
    }

    public static void the(int intValue) {
        GL11.glEnable(intValue);
    }

    public static void be(int intValue) {
        GL11.glDisable(intValue);
    }

    public static void the(int intValue, int intValue2) {
        GL11.glBlendFunc(intValue, intValue2);
    }

    public static void the(double d, double doubleValue, double doubleValue2) {
        GL11.glTranslated(d, doubleValue, doubleValue2);
    }

    public static void the(double d, double doubleValue, double doubleValue2, double doubleValue3) {
        GL11.glRotated(d, doubleValue, doubleValue2, doubleValue3);
    }

    public static void the(boolean flag) {
        GL11.glDepthMask(flag);
    }

    public static void the(int intValue, int intValue2, int intValue3) {
        GlStateUtils.be(intValue, intValue2, intValue3, 255);
    }

    public static void be(int intValue, int intValue2, int intValue3, int intValue4) {
        GlStateManager.func_179131_c((float) intValue / 255.0F, (float) intValue2 / 255.0F, (float) intValue3 / 255.0F, (float) intValue4 / 255.0F);
    }

    public static void and(int intValue) {
        GlStateManager.func_179131_c(
                (float) (intValue >> 16 & 0xFF) / 255.0F,
                (float) (intValue >> 8 & 0xFF) / 255.0F,
                (float) (intValue & 0xFF) / 255.0F,
                (float) (intValue >> 24 & 0xFF) / 255.0F);
    }

    public static void a() {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
}
