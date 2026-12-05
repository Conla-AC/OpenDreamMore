package net.ccbluex.liquidbounce.utils.render;

import java.util.HashMap;
import java.util.Map;
import org.lwjgl.opengl.GL20;

public class ShaderProgram {
    private int the;
    private final Map<String, Integer> be;

    public ShaderProgram(String text, String text2) {
        this.be = new HashMap<String, Integer>();
        this.the = GL20.glCreateProgram();

        GL20.glAttachShader(this.the, ShaderProgram.the(text, 35633));

        GL20.glAttachShader(this.the, ShaderProgram.the(text2, 35632));

        GL20.glLinkProgram(this.the);

        if (GL20.glGetProgrami(this.the, 35714) == 0) {
            this.the = -1;
            return;
        }

        this.the();
    }

    private static int the(String text, int intValue) {
        int intValue2 = GL20.glCreateShader(intValue);
        GL20.glShaderSource(intValue2, text);
        GL20.glCompileShader(intValue2);

        if (GL20.glGetShaderi(intValue2, 35713) == 0) {
            return -1;
        }
        return intValue2;
    }

    public void and() {
        GL20.glUseProgram(this.the);

        this.be();
    }

    public int of() {
        return this.the;
    }

    public void the() {}

    public void be() {}

    public void the(String text) {
        this.be.put(text, GL20.glGetUniformLocation(this.the, text));
    }

    public int be(String text) {
        return ((Number) this.be.get(text)).intValue();
    }
}
