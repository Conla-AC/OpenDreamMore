package net.ccbluex.liquidbounce.render;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.shader.Framebuffer;
import org.lwjgl.opengl.EXTFramebufferObject;
import org.lwjgl.opengl.GL11;

public class StencilUtils {
    public static Minecraft the;
    public static int be;

    public static void the(boolean flag) {
        StencilUtils.be();
        GL11.glClearStencil(0);
        GL11.glClear(1024);
        GL11.glEnable(2960);
        GL11.glStencilFunc(519, 1, 65535);
        GL11.glStencilOp(7680, 7680, 7681);
        if (flag) return;
        GlStateManager.func_179135_a(false, false, false, false);
    }

    public static void be(boolean flag) {
        GL11.glStencilFunc(!flag ? 517 : 514, 1, 65535);
        GL11.glStencilOp(7680, 7680, 7681);
        GlStateManager.func_179135_a(true, true, true, true);
        GlStateManager.func_179141_d();
        GlStateManager.func_179147_l();
        GL11.glAlphaFunc(516, 0.0f);
    }

    public static void the() {
        GL11.glDisable(2960);
        GlStateManager.func_179118_c();
        GlStateManager.func_179084_k();
    }

    public static void be() {
        Framebuffer framebuffer = Minecraft.func_71410_x().func_147110_a();
        if (framebuffer == null) return;
        if (framebuffer.field_147624_h <= -1) return;
        StencilUtils.the(framebuffer);
        framebuffer.field_147624_h = -1;
    }

    public static void the(Framebuffer framebuffer) {
        EXTFramebufferObject.glDeleteRenderbuffersEXT(framebuffer.field_147624_h);
        int intValue = EXTFramebufferObject.glGenRenderbuffersEXT();
        EXTFramebufferObject.glBindRenderbufferEXT(36161, intValue);
        EXTFramebufferObject.glRenderbufferStorageEXT(36161, 34041, Minecraft.func_71410_x().field_71443_c, Minecraft.func_71410_x().field_71440_d);
        EXTFramebufferObject.glFramebufferRenderbufferEXT(36160, 36128, 36161, intValue);
        EXTFramebufferObject.glFramebufferRenderbufferEXT(36160, 36096, 36161, intValue);
    }

    static {
        Minecraft minecraft;
        the = minecraft = Minecraft.func_71410_x();
    }
}
