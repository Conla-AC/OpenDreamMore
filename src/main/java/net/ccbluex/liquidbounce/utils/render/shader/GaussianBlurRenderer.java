package net.ccbluex.liquidbounce.utils.render.shader;

import java.nio.Buffer;
import java.nio.FloatBuffer;
import net.ccbluex.liquidbounce.render.shader.ShapeShaderProgram;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.shader.Framebuffer;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL20;

public class GaussianBlurRenderer extends MinecraftInstance {
    public static ShapeShaderProgram the;
    public static Framebuffer be;

    public static float the(float f, float floatValue) {
        return (float)(1.0 / Math.sqrt(2.0D * 3.141592653D * (double)(floatValue * floatValue)) * Math.exp((double)(-(f * f)) / (2.0D * (double)(floatValue * floatValue))));
    }

    public static void the(int intValue, int intValue2, int intValue3) {
        Framebuffer framebuffer;

        be = framebuffer = RenderUtilities.the(be);
        GlStateManager.func_179141_d();
        GlStateManager.func_179092_a(516, 0.0f);
        GlStateManager.func_179147_l();
        OpenGlHelper.func_148821_a(770, 771, 1, 0);
        FloatBuffer floatBuffer = BufferUtils.createFloatBuffer(256);
        int intValue4 = 0;
        while (true) {
            if (intValue4 > intValue2) {
                ((Buffer) floatBuffer).rewind();
                RenderUtilities.the(0.0f);
                be.func_147614_f();
                be.func_147610_a(true);

                the.the();
                GaussianBlurRenderer.the(intValue2, intValue3, 0, floatBuffer);
                RenderUtilities.to(intValue);
                ShapeShaderProgram.and();

                the.be();
                be.func_147609_e();
                MinecraftInstance.mc.getFramebuffer().bindFramebuffer(true);

                the.the();
                GaussianBlurRenderer.the(intValue2, 0, intValue3, floatBuffer);
                GL13.glActiveTexture(34000);
                RenderUtilities.to(intValue);
                GL13.glActiveTexture(33984);
                RenderUtilities.to(GaussianBlurRenderer.be.field_147617_g);
                ShapeShaderProgram.and();

                the.be();
                GlStateManager.func_179092_a(516, 0.1F);
                GlStateManager.func_179141_d();
                GlStateManager.func_179144_i(0);
                return;
            }

            floatBuffer.put(GaussianBlurRenderer.the(intValue4, intValue2));
            ++intValue4;
        }
    }

    public static void the(int intValue, int intValue2, int intValue3, FloatBuffer floatBuffer) {
        int[] nArray = new int[] {0};

        the.the("inTexture", nArray);
        int[] nArray2 = new int[] {16};

        the.the("textureToCheck", nArray2);
        float[] fArray = new float[] {intValue};

        the.the("radius", fArray);
        float[] fArray2 = new float[] { 1.0f / (float) MinecraftInstance.mc.getDisplayWidth(), 1.0f / (float) MinecraftInstance.mc.getDisplayHeight() };

        the.the("texelSize", fArray2);
        float[] fArray3 = new float[] {intValue2, intValue3};

        the.the("direction", fArray3);

        GL20.glUniform1(the.the("weights"), floatBuffer);
    }

    static {
        Framebuffer framebuffer;
        ShapeShaderProgram organization2;
        the = organization2 = new ShapeShaderProgram("more/shader/fragment/bloom.frag");
        be = framebuffer = new Framebuffer(1, 1, false);
    }
}
