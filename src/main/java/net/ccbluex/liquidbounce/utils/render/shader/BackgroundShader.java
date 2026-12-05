package net.ccbluex.liquidbounce.utils.render.shader;

import net.ccbluex.liquidbounce.api.minecraft.util.IScaledResolution;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import org.lwjgl.opengl.GL20;

public final class BackgroundShader extends ShaderProgram {
    public static final BackgroundShader the;
    private float be;

    public BackgroundShader() {
        super("background.frag");
    }

    @Override
    public void and() {
        ((ShaderProgram) this).the("iResolution");

        ((ShaderProgram) this).the("iTime");
    }

    @Override
    public void of() {
        IScaledResolution iScaledResolution = MinecraftInstance.classProvider.createScaledResolution(MinecraftInstance.mc);

        int intValue = ((ShaderProgram) this).be("iResolution");
        if (intValue > -1) {
            GL20.glUniform2f(intValue, (float) iScaledResolution.getScaledWidth() * 2.0f, (float) iScaledResolution.getScaledHeight() * 2.0f);
        }

        int intValue2 = ((ShaderProgram) this).be("iTime");
        if (intValue2 > -1) {
            GL20.glUniform1f(intValue2, this.be);
        }

        this.be = this.be + 0.005F * (float) RenderUtilities.the;
    }

    static {
        the = new BackgroundShader();
    }
}
