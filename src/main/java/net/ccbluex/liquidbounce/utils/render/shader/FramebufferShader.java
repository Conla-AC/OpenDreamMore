package net.ccbluex.liquidbounce.utils.render.shader;

import java.awt.Color;
import net.ccbluex.liquidbounce.api.minecraft.util.IScaledResolution;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.shader.Framebuffer;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;

public abstract class FramebufferShader extends ShaderProgram {
    private static Framebuffer to;
    protected float the;
    protected float be;
    protected float and;
    protected float of;
    protected float a;
    protected float in;
    private boolean have;

    public FramebufferShader(String text) {
        super(text);
        this.of = 1.0f;
        this.a = 2.0f;
        this.in = 1.0f;
    }

    public void the(float f) {
        Framebuffer framebuffer;

        MinecraftInstance.classProvider.getGlStateManager().enableAlpha();
        MinecraftInstance.classProvider.getGlStateManager().pushMatrix();
        MinecraftInstance.classProvider.getGlStateManager().pushAttrib();
        Framebuffer framebuffer2 = to;

        to = framebuffer = this.the(framebuffer2);
        to.func_147614_f();
        to.func_147610_a(true);

        this.have = MinecraftInstance.mc.getGameSettings().getEntityShadows();
        MinecraftInstance.mc.getGameSettings().setEntityShadows(false);
        MinecraftInstance.mc.getEntityRenderer().setupCameraTransform(f, 0);
    }

    public void the(Color color, float f, float floatValue) {
        MinecraftInstance.mc.getGameSettings().setEntityShadows(this.have);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        MinecraftInstance.mc.getFramebuffer().bindFramebuffer(true);

        this.the = (float) color.getRed() / 255.0F;

        this.be = (float) color.getGreen() / 255.0F;

        this.and = (float) color.getBlue() / 255.0F;

        this.of = (float) color.getAlpha() / 255.0F;

        this.a = f;

        this.in = floatValue;
        MinecraftInstance.mc.getEntityRenderer().disableLightmap();
        RenderHelper.func_74518_a();

        ((ShaderProgram) this).the();
        MinecraftInstance.mc.getEntityRenderer().setupOverlayRendering();

        this.be(to);

        ((ShaderProgram) this).be();
        MinecraftInstance.mc.getEntityRenderer().disableLightmap();
        MinecraftInstance.classProvider.getGlStateManager().popMatrix();
        MinecraftInstance.classProvider.getGlStateManager().popAttrib();
    }

    public Framebuffer the(Framebuffer framebuffer) {
        if (framebuffer == null)
            return new Framebuffer(MinecraftInstance.mc.getDisplayWidth(), MinecraftInstance.mc.getDisplayHeight(), true);
        framebuffer.func_147608_a();
        return new Framebuffer(MinecraftInstance.mc.getDisplayWidth(), MinecraftInstance.mc.getDisplayHeight(), true);
    }

    public void be(Framebuffer framebuffer) {
        IScaledResolution iScaledResolution = MinecraftInstance.classProvider.createScaledResolution(MinecraftInstance.mc);
        GL11.glBindTexture(3553, framebuffer.field_147617_g);
        GL11.glBegin(7);
        GL11.glTexCoord2d(0.0, 1.0);
        GL11.glVertex2d(0.0, 0.0);
        GL11.glTexCoord2d(0.0, 0.0);
        GL11.glVertex2d(0.0, iScaledResolution.getScaledHeight());
        GL11.glTexCoord2d(1.0, 0.0);
        GL11.glVertex2d(iScaledResolution.getScaledWidth(), iScaledResolution.getScaledHeight());
        GL11.glTexCoord2d(1.0, 1.0);
        GL11.glVertex2d(iScaledResolution.getScaledWidth(), 0.0);
        GL11.glEnd();
        GL20.glUseProgram(0);
    }
}
