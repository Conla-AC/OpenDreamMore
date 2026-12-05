package net.ccbluex.liquidbounce.utils.render.shader;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.Throwables;
import org.apache.commons.io.IOUtils;
import org.lwjgl.opengl.ARBShaderObjects;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;

public abstract class ShaderProgram extends MinecraftInstance {
    private int the;
    private Map<String, Integer> be;

    public ShaderProgram(String text) {
        int intValue;
        int intValue2;

        try {
            InputStream inputStream = this.getClass().getResourceAsStream("/assets/minecraft/more/shader/vertex.vert");
            intValue2 = this.be(IOUtils.toString(inputStream), 35633);
            IOUtils.closeQuietly(inputStream);

            InputStream inputStream2 = this.getClass().getResourceAsStream("/assets/minecraft/more/shader/fragment/" + text);
            intValue = this.be(IOUtils.toString(inputStream2), 35632);
            IOUtils.closeQuietly(inputStream2);
        } catch (Exception exception) {
            Exception exception2;

            ((Throwable) (exception2 = exception)).printStackTrace();
            return;
        }

        if (intValue2 == 0) {
            return;
        }
        if (intValue == 0) {
            return;
        }
        this.the = ARBShaderObjects.glCreateProgramObjectARB();

        if (this.the == 0) {
            return;
        }

        ARBShaderObjects.glAttachObjectARB(this.the, intValue2);

        ARBShaderObjects.glAttachObjectARB(this.the, intValue);

        ARBShaderObjects.glLinkProgramARB(this.the);

        ARBShaderObjects.glValidateProgramARB(this.the);

        ClientUtils.getLogger().info("[Shader] Successfully loaded: " + text);
    }

    public void the() {
        GL11.glPushMatrix();

        GL20.glUseProgram(this.the);

        if (this.be == null) {
            this.be = new HashMap<String, Integer>();

            this.and();
        }

        this.of();
    }

    public void be() {
        GL20.glUseProgram(0);
        GL11.glPopMatrix();
    }

    public abstract void and();

    public abstract void of();

    private int be(String text, int intValue) {
        int intValue2 = 0;
        try {
            intValue2 = ARBShaderObjects.glCreateShaderObjectARB(intValue);
            if (intValue2 == 0) {
                return 0;
            }
            ARBShaderObjects.glShaderSourceARB(intValue2, text);
        } catch (Exception exception) {
            Exception exception2 = exception;
            ARBShaderObjects.glDeleteObjectARB(intValue2);
            throw Throwables.rethrow(exception2);
        }
        ARBShaderObjects.glCompileShaderARB(intValue2);
        if (ARBShaderObjects.glGetObjectParameteriARB(intValue2, 35713) == 0) {
            StringBuilder textBuilder = new StringBuilder();
            String text2 = this.the(intValue2);
            StringBuilder textBuilder2 = textBuilder.append("Error creating shader: ");
            throw new RuntimeException(((Object) textBuilder2.append(text2)).toString());
        }
        return intValue2;
    }

    private String the(int intValue) {
        return ARBShaderObjects.glGetInfoLogARB(intValue, ARBShaderObjects.glGetObjectParameteriARB(intValue, 35716));
    }

    public void the(String text, int intValue) {
        this.be.put(text, intValue);
    }

    public void the(String text) {
        this.the(text, GL20.glGetUniformLocation(this.the, text));
    }

    public int be(String text) {
        return ((Number) this.be.get(text)).intValue();
    }

    public int a() {
        return this.the;
    }
}
