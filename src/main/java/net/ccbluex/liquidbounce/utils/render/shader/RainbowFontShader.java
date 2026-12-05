package net.ccbluex.liquidbounce.utils.render.shader;

import java.io.Closeable;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL20;

public final class RainbowFontShader extends ShaderProgram implements Closeable {
    private static boolean be;
    private static float and;
    private static float of;
    private static float a;
    public static final RainbowFontShader the;

    public final boolean in() {
        return be;
    }

    public final float to() {
        return and;
    }

    public final void the(float f) {
        and = f;
    }

    public final float have() {
        return of;
    }

    public final void be(float f) {
        of = f;
    }

    public final float it() {
        return a;
    }

    public final void and(float f) {
        a = f;
    }

    @Override
    public void and() {
        ((ShaderProgram) this).the("offset");

        ((ShaderProgram) this).the("strength");
    }

    @Override
    public void of() {
        GL20.glUniform2f(((ShaderProgram) this).be("strength"), and, of);

        GL20.glUniform1f(((ShaderProgram) this).be("offset"), a);
    }

    @Override
    public void the() {
        super.the();
        be = true;
    }

    @Override
    public void be() {
        super.be();
        be = false;
    }

    @Override
    public void close() {
        if (be) {
            ((ShaderProgram) this).be();
        }
    }

    @JvmStatic
    @NotNull
    public static final RainbowFontShader the(
            boolean flag, float floatValue, float floatValue2, float floatValue3) {

        if (!flag) {
            return the;
        }

        the.the(floatValue);

        the.be(floatValue2);

        the.and(floatValue3);

        the.the();

        return the;
    }

    private RainbowFontShader() {
        super("rainbow_font_shader.frag");
    }

    static {
        RainbowFontShader type2;
        the = type2 = new RainbowFontShader();
    }
}
