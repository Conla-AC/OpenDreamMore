package net.ccbluex.liquidbounce.utils.render;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.render.StencilUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.Throwables;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.client.shader.Shader;
import net.minecraft.client.shader.ShaderGroup;
import net.minecraft.client.shader.ShaderUniform;
import net.minecraft.util.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

public final class UiBlurRenderer extends MinecraftInstance {
    private static Framebuffer be;
    private static Framebuffer and;
    @Nullable private static Framebuffer of;
    private static ShaderGroup a;
    private static int in;
    private static int to;
    private static float have;
    private static final ResourceLocation it;
    public static final UiBlurRenderer the;

    @Nullable
    public final Framebuffer the() {
        return of;
    }

    public final void the(@Nullable Framebuffer framebuffer) {
        Framebuffer framebuffer2;
        of = framebuffer2 = framebuffer;
    }

    /*
     * Handled impossible loop by adding 'first' condition
     * Enabled aggressive block sorting
     */
    public final void the(@NotNull ScaledResolution scaledResolution, float f) {
        int intValue;
        int intValue2;

        float have2;
        int intValue3;

        Intrinsics.checkParameterIsNotNull(scaledResolution, "");
        int intValue4 = scaledResolution.func_78326_a();
        int intValue5 = scaledResolution.func_78328_b();
        int intValue6 = scaledResolution.func_78325_e();
        if (in != intValue4 || to != intValue5 || be == null || and == null || a == null) {
            Framebuffer framebuffer;
            Framebuffer framebuffer2;
            ShaderGroup shaderGroup;
            Framebuffer framebuffer3;
            Framebuffer framebuffer4 = be = framebuffer3 = new Framebuffer(intValue4 * intValue6, intValue5 * intValue6, true);
            if (framebuffer4 == null) {
                Intrinsics.throwNpe();
            }
            framebuffer4.func_147604_a(0.0f, 0.0f, 0.0f, 0.0f);
            Framebuffer framebuffer5 = be;
            if (framebuffer5 == null) {
                Intrinsics.throwNpe();
            }
            framebuffer5.func_147607_a(9729);
            Minecraft minecraft = Minecraft.func_71410_x();
            Intrinsics.checkExpressionValueIsNotNull(minecraft, "");
            TextureManager textureManager = minecraft.func_110434_K();
            Minecraft minecraft2 = Minecraft.func_71410_x();
            Intrinsics.checkExpressionValueIsNotNull(minecraft2, "");
            IResourceManager iResourceManager = minecraft2.func_110442_L();
            Framebuffer framebuffer6 = be;
            if (framebuffer6 == null) {
                Intrinsics.throwNpe();
            }
            try {
                shaderGroup = new ShaderGroup(textureManager, iResourceManager, framebuffer6, it);
            } catch (Exception failure) {
                throw Throwables.rethrow(failure);
            }
            ShaderGroup shaderGroup2 = a = shaderGroup;
            if (shaderGroup2 == null) {
                Intrinsics.throwNpe();
            }
            shaderGroup2.func_148026_a(intValue4 * intValue6, intValue5 * intValue6);
            ShaderGroup shaderGroup3 = a;
            if (shaderGroup3 == null) {
                Intrinsics.throwNpe();
            }
            and = framebuffer2 = shaderGroup3.field_148035_a;
            ShaderGroup shaderGroup4 = a;
            if (shaderGroup4 == null) {
                Intrinsics.throwNpe();
            }
            of = framebuffer = shaderGroup4.func_177066_a("braindead");
            in = intValue4;
            to = intValue5;
            have = f;
            intValue2 = 1;
            for (intValue = 0; intValue <= intValue2; ++intValue) {
                ShaderGroup shaderGroup5 = a;
                if (shaderGroup5 == null) {
                    Intrinsics.throwNpe();
                }
                Shader shader = shaderGroup5.field_148031_d.get(intValue);
                Intrinsics.checkExpressionValueIsNotNull(shader, "");
                ShaderUniform shaderUniform = shader.func_148043_c().func_147991_a("Radius");
                if (shaderUniform == null) {
                    Intrinsics.throwNpe();
                }
                shaderUniform.func_148090_a(f);
            }
        }
        have2 = have;
        intValue3 = have2 == f ? 0 : (have2 < f ? -1 : 1);
        if (intValue3 != 0) {
            have = f;
            intValue = 0;
            intValue2 = 1;

            for (; (intValue <= intValue2); intValue++) {
                ShaderGroup shaderGroup = a;
                if (shaderGroup == null) {
                    Intrinsics.throwNpe();
                }
                Shader shader = shaderGroup.field_148031_d.get(intValue);
                Intrinsics.checkExpressionValueIsNotNull(shader, "");
                ShaderUniform shaderUniform = shader.func_148043_c().func_147991_a("Radius");
                if (shaderUniform == null) {
                    Intrinsics.throwNpe();
                }
                shaderUniform.func_148090_a(f);
            }
        }
    }

    public final void the(float f, @NotNull Function0 function0, @NotNull Function0 function02) {
        Tessellator tessellator;

        Intrinsics.checkParameterIsNotNull(function0, "");
        Intrinsics.checkParameterIsNotNull(function02, "");
        if (!OpenGlHelper.func_148822_b()) {
            return;
        }
        ScaledResolution scaledResolution = new ScaledResolution(Minecraft.func_71410_x());
        int intValue = scaledResolution.func_78326_a();
        int intValue2 = scaledResolution.func_78328_b();

        this.the(scaledResolution, f);
        if (be == null) {
            return;
        }
        if (of == null) {
            return;
        }
        if (and == null) {
            return;
        }
        Minecraft.func_71410_x().func_147110_a().func_147610_a(true);
        Framebuffer framebuffer = be;
        if (framebuffer == null) {
            Intrinsics.throwNpe();
        }
        framebuffer.func_147614_f();
        Framebuffer framebuffer2 = of;
        if (framebuffer2 == null) {
            Intrinsics.throwNpe();
        }
        framebuffer2.func_147614_f();
        Framebuffer framebuffer3 = be;
        if (framebuffer3 == null) {
            Intrinsics.throwNpe();
        }
        framebuffer3.func_147610_a(true);
        function0.invoke();
        Framebuffer framebuffer4 = and;
        if (framebuffer4 == null) {
            Intrinsics.throwNpe();
        }
        framebuffer4.func_147610_a(true);
        ShaderGroup shaderGroup = a;
        if (shaderGroup == null) {
            Intrinsics.throwNpe();
        }
        shaderGroup.func_148018_a(Minecraft.func_71410_x().field_71428_T.field_194147_b);
        Minecraft.func_71410_x().func_147110_a().func_147610_a(true);
        Framebuffer framebuffer5 = of;
        if (framebuffer5 == null) {
            Intrinsics.throwNpe();
        }
        double d = framebuffer5.field_147621_c;
        Framebuffer framebuffer6 = of;
        if (framebuffer6 == null) {
            Intrinsics.throwNpe();
        }
        double doubleValue = d / (double) framebuffer6.field_147622_a;
        Framebuffer framebuffer7 = of;
        if (framebuffer7 == null) {
            Intrinsics.throwNpe();
        }
        double field_147618_d = framebuffer7.field_147618_d;
        Framebuffer framebuffer8 = of;
        if (framebuffer8 == null) {
            Intrinsics.throwNpe();
        }
        double doubleValue2 = field_147618_d / (double) framebuffer8.field_147620_b;
        Tessellator tessellator2 = tessellator = Tessellator.func_178181_a();
        Intrinsics.checkExpressionValueIsNotNull(tessellator2, "");
        BufferBuilder bufferBuilder = tessellator2.func_178180_c();
        GL11.glPushMatrix();
        GlStateManager.func_179140_f();
        GlStateManager.func_179118_c();
        GlStateManager.func_179098_w();
        GlStateManager.func_179097_i();
        GlStateManager.func_179132_a(false);
        GlStateManager.func_179135_a(true, true, true, true);
        StencilUtils.the(false);
        function02.invoke();
        StencilUtils.be(false);
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        Framebuffer framebuffer9 = of;
        if (framebuffer9 == null) {
            Intrinsics.throwNpe();
        }
        framebuffer9.func_147612_c();
        GL11.glTexParameteri(3553, 10242, 33071);
        GL11.glTexParameteri(3553, 10243, 33071);
        bufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181709_i);
        bufferBuilder.func_181662_b(0.0, intValue2, 0.0).func_187315_a(0.0, 0.0).func_181669_b(255, 255, 255, 255).func_181675_d();
        bufferBuilder.func_181662_b(intValue, intValue2, 0.0).func_187315_a(doubleValue, 0.0).func_181669_b(255, 255, 255, 255).func_181675_d();
        bufferBuilder.func_181662_b(intValue, 0.0, 0.0).func_187315_a(doubleValue, doubleValue2).func_181669_b(255, 255, 255, 255).func_181675_d();
        bufferBuilder.func_181662_b(0.0, 0.0, 0.0).func_187315_a(0.0, doubleValue2).func_181669_b(255, 255, 255, 255).func_181675_d();
        tessellator.func_78381_a();
        Framebuffer framebuffer10 = of;
        if (framebuffer10 == null) {
            Intrinsics.throwNpe();
        }
        framebuffer10.func_147606_d();
        GlStateManager.func_179084_k();
        GlStateManager.func_179141_d();
        GlStateManager.func_179126_j();
        GlStateManager.func_179132_a(true);
        StencilUtils.the();
        GL11.glPopMatrix();
        GlStateManager.func_179117_G();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179147_l();
        GlStateManager.func_179120_a(770, 771, 1, 0);
    }

    private UiBlurRenderer() {}

    static {
        UiBlurRenderer thank2 = new UiBlurRenderer();
        the = thank2;
        it = new ResourceLocation("shaders/shadow.json");
    }
}
