package net.ccbluex.liquidbounce.features.module.modules.misc.blur;

import java.io.IOException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.render.StencilUtils;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.Throwables;
import net.ccbluex.liquidbounce.utils.render.BlendedRectangleCallback;
import net.ccbluex.liquidbounce.utils.render.BlendedRoundedRectangleCallback;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.client.shader.Shader;
import net.minecraft.client.shader.ShaderGroup;
import net.minecraft.client.shader.ShaderUniform;
import net.minecraft.util.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public final class ArrayBlurUtils {
    private static final ShaderGroup shaderGroup;
    private static final Framebuffer and;
    private static final Framebuffer of;
    private static int a;
    private static int in;
    private static int to;
    private static int have;
    private static float it;
    private static float I;
    private static float that;
    private static float recoveredField_a69a73ef4760;
    private static float you;
    public static final ArrayBlurUtils the;

    private final void the() {
        try {
            shaderGroup.func_148026_a(Minecraft.func_71410_x().field_71443_c, Minecraft.func_71410_x().field_71440_d);
        } catch (Exception exception) {
            Exception exception2 = exception;
            ClientUtils.getLogger().error("Exception caught while setting up shader group", (Throwable) exception2);
        }
    }

    private final void setValues(
            float floatValue,
            float floatValue2,
            float floatValue3,
            float floatValue4,
            float floatValue5,
            float floatValue6,
            float floatValue7,
            boolean flag) {
        if (flag
                || floatValue != you
                || it != floatValue2
                || I != floatValue3
                || that != floatValue4
                || recoveredField_a69a73ef4760 != floatValue5) {
            you = floatValue;
            it = floatValue2;
            I = floatValue3;
            that = floatValue4;
            recoveredField_a69a73ef4760 = floatValue5;
            int intValue = 0;
            byte byteValue = 1;

            while (true) {

                if (intValue > byteValue) {
                    return;
                }

                Object value = shaderGroup.field_148031_d.get(intValue);
                Intrinsics.checkExpressionValueIsNotNull(value, "");
                ShaderUniform shaderUniform = ((Shader) value).func_148043_c().func_147991_a("Radius");
                if (shaderUniform != null) {
                    shaderUniform.func_148090_a(floatValue);
                }

                while (true) {

                    Object value2 = shaderGroup.field_148031_d.get(intValue);
                    Intrinsics.checkExpressionValueIsNotNull(value2, "");
                    ShaderUniform shaderUniform2 = ((Shader) value2).func_148043_c().func_147991_a("BlurXY");
                    if (shaderUniform2 != null) {
                        shaderUniform2.func_148087_a(floatValue2, floatValue7 - floatValue3 - floatValue5);

                        break;

                    } else {

                        break;
                    }
                }

                while (true) {
                    Object value3 = shaderGroup.field_148031_d.get(intValue);
                    Intrinsics.checkExpressionValueIsNotNull(value3, "");
                    ShaderUniform shaderUniform3 = ((Shader) value3).func_148043_c().func_147991_a("BlurCoord");
                    if (shaderUniform3 == null) {
                        break;
                    }

                    shaderUniform3.func_148087_a(floatValue4, floatValue5);

                    break;
                }

                intValue++;
            }
        }
    }

    static void the(
            ArrayBlurUtils arrayBlurUtils,
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3,
            float floatValue4,
            float floatValue5,
            float floatValue6,
            boolean flag,
            int intValue,
            Object value) {
        if ((intValue & 0x80) != 0) {
            flag = false;
        }
        arrayBlurUtils.setValues(f, floatValue, floatValue2, floatValue3, floatValue4, floatValue5, floatValue6, flag);
    }

    @JvmStatic
    public static final void blur(
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3,
            float floatValue4,
            boolean flag,
            @NotNull Function0 function0) {
        Tessellator tessellator;
        int intValue;
        float floatValue5;

        Intrinsics.checkParameterIsNotNull(function0, "");
        if (!OpenGlHelper.func_148822_b()) {
            return;
        }
        float floatValue6 = f;
        float floatValue7 = floatValue;
        float floatValue8 = floatValue2;
        float floatValue9 = floatValue3;
        if (floatValue6 > floatValue8) {
            floatValue5 = floatValue6;
            floatValue6 = floatValue8;
            floatValue8 = floatValue5;
        }
        if (floatValue7 > floatValue9) {

            floatValue9 = floatValue7 = floatValue9;
        }
        ScaledResolution scaledResolution = new ScaledResolution(Minecraft.func_71410_x());
        int intValue2 = scaledResolution.func_78325_e();
        int intValue3 = scaledResolution.func_78326_a();
        int intValue4 = intValue = scaledResolution.func_78328_b();

        if (the.sizeHasChanged(intValue2, intValue3, intValue4)) {
            the.the();
            the.setValues(floatValue4, floatValue6, floatValue7, floatValue8 - floatValue6, floatValue9 - floatValue7, intValue3, intValue, true);
        }
        a = intValue2;
        in = intValue3;
        to = intValue;
        ArrayBlurUtils.the(the, floatValue4, floatValue6, floatValue7, floatValue8 - floatValue6, floatValue9 - floatValue7, intValue3, intValue, false, 128, null);
        and.func_147610_a(true);
        shaderGroup.func_148018_a(Minecraft.func_71410_x().field_71428_T.field_194147_b);
        Minecraft.func_71410_x().func_147110_a().func_147610_a(true);
        StencilUtils.the(flag);
        function0.invoke();
        StencilUtils.be(true);
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179094_E();
        GlStateManager.func_179135_a(true, true, true, false);
        GlStateManager.func_179097_i();
        GlStateManager.func_179132_a(false);
        GlStateManager.func_179098_w();
        GlStateManager.func_179140_f();
        GlStateManager.func_179118_c();
        of.func_147612_c();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        double d = (double) ArrayBlurUtils.of.field_147621_c / (double) ArrayBlurUtils.of.field_147622_a;
        double doubleValue = (double) ArrayBlurUtils.of.field_147618_d / (double) ArrayBlurUtils.of.field_147620_b;
        Tessellator tessellator2 = tessellator = Tessellator.func_178181_a();
        Intrinsics.checkExpressionValueIsNotNull(tessellator2, "");
        BufferBuilder bufferBuilder = tessellator2.func_178180_c();
        bufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181709_i);
        bufferBuilder.func_181662_b(0.0, intValue, 0.0).func_187315_a(0.0, 0.0).func_181669_b(255, 255, 255, 255).func_181675_d();
        bufferBuilder.func_181662_b(intValue3, intValue, 0.0).func_187315_a(d, 0.0).func_181669_b(255, 255, 255, 255).func_181675_d();
        bufferBuilder.func_181662_b(intValue3, 0.0, 0.0).func_187315_a(d, doubleValue).func_181669_b(255, 255, 255, 255).func_181675_d();
        bufferBuilder.func_181662_b(0.0, 0.0, 0.0).func_187315_a(0.0, doubleValue).func_181669_b(255, 255, 255, 255).func_181675_d();
        tessellator.func_78381_a();
        of.func_147606_d();
        GlStateManager.func_179126_j();
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179135_a(true, true, true, true);
        GlStateManager.func_179121_F();
        GlStateManager.func_179084_k();
        StencilUtils.the();
        GlStateManager.func_179141_d();
    }

    @JvmStatic
    public static final void blurArea(
            float f, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
        ArrayBlurUtils.blur(f, floatValue, floatValue2, floatValue3, floatValue4, false, new BlendedRectangleCallback(f, floatValue, floatValue2, floatValue3));
    }

    @JvmStatic
    public static final void blurAreaRounded(
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3,
            float floatValue4,
            float floatValue5) {
        ArrayBlurUtils.blur(f, floatValue, floatValue2, floatValue3, floatValue5, false, new BlendedRoundedRectangleCallback(f, floatValue, floatValue2, floatValue3, floatValue4));
    }

    public final boolean sizeHasChanged(int intValue, int intValue2, int intValue3) {
        if (a != intValue) return true;
        if (in != intValue2) return true;
        return to != intValue3;
    }

    private ArrayBlurUtils() {}

    static {
        ArrayBlurUtils arrayBlurUtils = new ArrayBlurUtils();
        the = arrayBlurUtils;
        Minecraft minecraft = Minecraft.func_71410_x();
        Intrinsics.checkExpressionValueIsNotNull(minecraft, "");
        TextureManager textureManager = minecraft.func_110434_K();
        Minecraft minecraft2 = Minecraft.func_71410_x();
        Intrinsics.checkExpressionValueIsNotNull(minecraft2, "");
        try {
            shaderGroup = new ShaderGroup(textureManager, minecraft2.func_110442_L(), Minecraft.func_71410_x().func_147110_a(), new ResourceLocation("shaders/post/blurarea.json"));
        } catch (IOException exception) {
            throw Throwables.rethrow(exception);
        }
        and = ArrayBlurUtils.shaderGroup.field_148035_a;
        of = shaderGroup.func_177066_a("result");
        you = 5.0F;
    }
}
