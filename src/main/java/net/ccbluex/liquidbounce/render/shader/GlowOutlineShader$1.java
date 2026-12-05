package net.ccbluex.liquidbounce.render.shader;

import net.ccbluex.liquidbounce.utils.render.ShaderProgram;
import net.minecraft.client.Minecraft;
import org.lwjgl.opengl.GL20;

final class GlowOutlineShader$1 extends ShaderProgram {
    GlowOutlineShader$1(String text, String text2) {
        super(text, text2);
    }

    @Override
    public void the() {
        ((ShaderProgram) this).the("texture");

        ((ShaderProgram) this).the("texelSize");

        ((ShaderProgram) this).the("colour");

        ((ShaderProgram) this).the("radius");

        GL20.glUniform1i(((ShaderProgram) this).be("texture"), 0);
    }

    @Override
    public void be() {
        GL20.glUniform4f(((ShaderProgram) this).be("colour"), 1.0f, 1.0f, 1.0f, 1.0f);

        GL20.glUniform2f(((ShaderProgram) this).be("texelSize"), 1.0f / (float) Minecraft.func_71410_x().field_71443_c, 1.0f / (float) Minecraft.func_71410_x().field_71440_d);

        GL20.glUniform1f(((ShaderProgram) this).be("radius"), 5.0F);
    }
}
