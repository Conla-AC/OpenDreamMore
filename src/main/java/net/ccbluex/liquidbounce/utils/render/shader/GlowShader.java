package net.ccbluex.liquidbounce.utils.render.shader;

import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import org.lwjgl.opengl.GL20;

public final class GlowShader extends FramebufferShader {
    public static final GlowShader to;

    public GlowShader() {
        super("glow.frag");
    }

    @Override
    public void and() {
        ((ShaderProgram) this).the("texture");

        ((ShaderProgram) this).the("texelSize");

        ((ShaderProgram) this).the("color");

        ((ShaderProgram) this).the("divider");

        ((ShaderProgram) this).the("radius");

        ((ShaderProgram) this).the("maxSample");
    }

    @Override
    public void of() {
        GL20.glUniform1i(((ShaderProgram) this).be("texture"), 0);

        GL20.glUniform2f(
                ((ShaderProgram) this).be("texelSize"),
                1.0f
                        / (float) MinecraftInstance.mc.getDisplayWidth()
                        * (((FramebufferShader) this).a * ((FramebufferShader) this).in),
                1.0f
                        / (float) MinecraftInstance.mc.getDisplayHeight()
                        * (((FramebufferShader) this).a * ((FramebufferShader) this).in));

        GL20.glUniform3f(((ShaderProgram) this).be("color"), ((FramebufferShader) this).the, ((FramebufferShader) this).be, ((FramebufferShader) this).and);

        GL20.glUniform1f(((ShaderProgram) this).be("divider"), 140.0F);

        GL20.glUniform1f(((ShaderProgram) this).be("radius"), ((FramebufferShader) this).a);

        GL20.glUniform1f(((ShaderProgram) this).be("maxSample"), 10.0F);
    }

    static {
        to = new GlowShader();
    }
}
