package net.ccbluex.liquidbounce.utils.render.shader;

import java.io.Closeable;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL20;

public final class RainbowShader extends ShaderProgram implements Closeable {
    private boolean and;
    private float of;
    private float a;
    private float in;
    @JvmField @NotNull public static final RainbowShader the;
    public static final RainbowShaderConfigurer be;

    public final boolean in() {
        return this.and;
    }

    public final float to() {
        return this.of;
    }

    public final void the(float f) {
        this.of = f;
    }

    public final float have() {
        return this.a;
    }

    public final void be(float f) {
        this.a = f;
    }

    public final float it() {
        return this.in;
    }

    public final void and(float f) {
        this.in = f;
    }

    @Override
    public void and() {
        ((ShaderProgram) this).the("offset");

        ((ShaderProgram) this).the("strength");
    }

    @Override
    public void of() {
        GL20.glUniform2f(((ShaderProgram) this).be("strength"), this.of, this.a);

        GL20.glUniform1f(((ShaderProgram) this).be("offset"), this.in);
    }

    @Override
    public void the() {
        super.the();

        this.and = true;
    }

    @Override
    public void be() {
        super.be();

        this.and = false;
    }

    @Override
    public void close() {
        if (!this.and) {
            return;
        }

        ((ShaderProgram) this).be();
    }

    public RainbowShader() {
        super("rainbow_shader.frag");
    }

    static {
        be = new RainbowShaderConfigurer(null);
        the = new RainbowShader();
    }
}
