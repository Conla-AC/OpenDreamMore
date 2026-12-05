package net.ccbluex.liquidbounce.render.shader;

import java.nio.Buffer;
import java.nio.FloatBuffer;
import net.ccbluex.liquidbounce.utils.math.ClientMathUtils;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.utils.render.shader.ResourceShaderProgram;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.shader.Framebuffer;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL20;

public class GaussianBlurPassShader {
    public static ResourceShaderProgram the;
    public static Framebuffer be;

    public static void the(float f, float floatValue, float floatValue2) {
        int[] nArray = new int[] {0};

        the.the("textureIn", nArray);
        float[] fArray = new float[] { 1.0f / (float) Minecraft.func_71410_x().field_71443_c, 1.0f / (float) Minecraft.func_71410_x().field_71440_d };

        the.the("texelSize", fArray);
        float[] fArray2 = new float[] {f, floatValue};

        the.the("direction", fArray2);
        float[] fArray3 = new float[] {floatValue2};

        the.the("radius", fArray3);
        FloatBuffer floatBuffer = BufferUtils.createFloatBuffer(256);
        int intValue = 0;
        while (true) {
            if (!((float) intValue <= floatValue2)) {
                ((Buffer) floatBuffer).rewind();

                GL20.glUniform1(the.the("weights"), floatBuffer);
                return;
            }

            floatBuffer.put(ClientMathUtils.the((float) intValue, floatValue2 / 2.0f));
            intValue++;
        }
    }

    public static void the(float f) {
        Framebuffer framebuffer;
        GlStateManager.func_179147_l();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        OpenGlHelper.func_148821_a(770, 771, 1, 0);
        be = framebuffer = RenderUtilities.the(be);
        be.func_147614_f();
        be.func_147610_a(true);

        the.be();
        GaussianBlurPassShader.the(1.0f, 0.0f, f);
        RenderUtilities.to(Minecraft.func_71410_x().func_147110_a().field_147617_g);
        ResourceShaderProgram.the();
        be.func_147609_e();

        the.and();
        Minecraft.func_71410_x().func_147110_a().func_147610_a(true);

        the.be();
        GaussianBlurPassShader.the(0.0f, 1.0f, f);
        RenderUtilities.to(GaussianBlurPassShader.be.field_147617_g);
        ResourceShaderProgram.the();

        the.and();
        RenderUtilities.with();
        GlStateManager.func_179144_i(0);
    }

    static {
        Framebuffer framebuffer;
        ResourceShaderProgram certain2;
        the = certain2 = new ResourceShaderProgram("more/shader/fragment/gaussian.frag");
        be = framebuffer = new Framebuffer(1, 1, false);
    }
}
