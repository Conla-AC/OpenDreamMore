package net.ccbluex.liquidbounce.utils.render.stencil;

import net.minecraft.client.Minecraft;
import net.minecraft.client.shader.Framebuffer;
import org.lwjgl.opengl.EXTFramebufferObject;
import org.lwjgl.opengl.GL11;

public class WorldFramebufferStencil {
    static Minecraft the;

    public static void the(Framebuffer framebuffer) {
        if (framebuffer != null && framebuffer.field_147624_h > -1) {
            WorldFramebufferStencil.be(framebuffer);
            framebuffer.field_147624_h = -1;
        }
    }

    public static void be(Framebuffer framebuffer) {
        EXTFramebufferObject.glDeleteRenderbuffersEXT(framebuffer.field_147624_h);
        int intValue = EXTFramebufferObject.glGenRenderbuffersEXT();
        EXTFramebufferObject.glBindRenderbufferEXT(36161, intValue);
        EXTFramebufferObject.glRenderbufferStorageEXT(36161, 34041, WorldFramebufferStencil.the.field_71443_c, WorldFramebufferStencil.the.field_71440_d);
        EXTFramebufferObject.glFramebufferRenderbufferEXT(36160, 36128, 36161, intValue);
        EXTFramebufferObject.glFramebufferRenderbufferEXT(36160, 36096, 36161, intValue);
    }

    public static void the() {
        the.func_147110_a().func_147610_a(false);
        WorldFramebufferStencil.the(the.func_147110_a());
        GL11.glClear(1024);
        GL11.glEnable(2960);
        GL11.glStencilFunc(519, 1, 1);
        GL11.glStencilOp(7681, 7681, 7681);
        GL11.glColorMask(false, false, false, false);
    }

    public static void the(int intValue) {
        GL11.glColorMask(true, true, true, true);
        GL11.glStencilFunc(514, intValue, 1);
        GL11.glStencilOp(7680, 7680, 7680);
    }

    public static void be() {
        GL11.glDisable(2960);
    }

    static {
        Minecraft minecraft;
        the = minecraft = Minecraft.func_71410_x();
    }
}
