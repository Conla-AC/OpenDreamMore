package net.ccbluex.liquidbounce.render.shader;

import java.util.ArrayList;
import java.util.List;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.utils.render.shader.ResourceShaderProgram;
import net.minecraft.client.shader.Framebuffer;

public class KawaseBlurShader extends MinecraftInstance {
    private static final List<Framebuffer> of;
    public static ResourceShaderProgram the;
    public static ResourceShaderProgram be;
    public static Framebuffer and;
    private static int a;

    public static void the(float f) {
        float[] fArray = new float[] {f, f};

        the.the("offset", fArray);
        float[] fArray2 = new float[] {f, f};

        be.the("offset", fArray2);
    }

    private static void be(float floatValue) {
        for (Framebuffer framebuffer : of) {
            framebuffer.func_147608_a();
        }

        of.clear();
        of.add(RenderUtilities.the(and));
        int intValue = 1;

        while (true) {
            float floatValue2;
            int intValue2 = (floatValue2 = intValue - floatValue) == 0.0F ? 0 : (floatValue2 < 0.0F ? -1 : 1);
            if (!(intValue <= floatValue) && intValue2 > 0) {
                return;
            }

            Framebuffer framebuffer2 = new Framebuffer(MinecraftInstance.minecraft.field_71443_c, MinecraftInstance.minecraft.field_71440_d, false);
            of.add(RenderUtilities.the(framebuffer2));
            intValue++;
        }
    }

    public static void the(int intValue, int intValue2) {
        if (a != intValue) {
            KawaseBlurShader.be(intValue);
            a = intValue;
        }
        KawaseBlurShader.the(of.get(1), MinecraftInstance.minecraft.func_147110_a().field_147617_g, the, intValue2);
        int intValue3 = 1;
        for (; (intValue3 < intValue); intValue3++) {
            KawaseBlurShader.the(of.get(intValue3 + 1), KawaseBlurShader.of.get((int) intValue3).field_147617_g, the, intValue2);
        }
        intValue3 = intValue;
        while (true) {
            if (intValue3 <= 1) {
                MinecraftInstance.minecraft.func_147110_a().func_147610_a(true);
                RenderUtilities.to(KawaseBlurShader.of.get(1).field_147617_g);

                be.be();
                float[] fArray = new float[] {intValue2, intValue2};

                be.the("offset", fArray);

                float[] fArray3 = new float[] { 0.5F / (float) MinecraftInstance.minecraft.field_71443_c, 0.5F / (float) MinecraftInstance.minecraft.field_71440_d };

                be.the("halfpixel", fArray3);
                int[] nArray = new int[] {0};

                be.the("inTexture", nArray);
                ResourceShaderProgram.the();

                be.and();
                return;
            }
            KawaseBlurShader.the(of.get(intValue3 - 1), KawaseBlurShader.of.get((int) intValue3).field_147617_g, be, intValue2);
            --intValue3;
        }
    }

    private static void the(
            Framebuffer framebuffer, int intValue, ResourceShaderProgram certain2, float f) {
        framebuffer.func_147614_f();
        framebuffer.func_147610_a(true);

        certain2.be();
        RenderUtilities.to(intValue);

        certain2.the("offset", new float[] {f, f});

        certain2.the("inTexture", new int[] {0});

        certain2.the("halfpixel", new float[] { 0.5F / (float) MinecraftInstance.minecraft.field_71443_c, 0.5F / (float) MinecraftInstance.minecraft.field_71440_d });
        ResourceShaderProgram.the();

        certain2.and();
        framebuffer.func_147609_e();
    }

    static {
        Framebuffer framebuffer;
        ResourceShaderProgram certain2;
        ResourceShaderProgram certain3;
        of = new ArrayList<Framebuffer>();
        the = certain3 = new ResourceShaderProgram("more/shader/fragment/kawasedown.frag");
        be = certain2 = new ResourceShaderProgram("more/shader/fragment/kawaseup.frag");
        and = framebuffer = new Framebuffer(1, 1, false);
    }
}
