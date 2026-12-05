package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.renderer.IEntityRenderer;
import net.ccbluex.liquidbounce.api.minecraft.client.shader.IShaderGroup;
import net.ccbluex.liquidbounce.api.minecraft.util.IResourceLocation;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.shader.ShaderGroup;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class EntityRendererImpl implements IEntityRenderer {
    @NotNull private final EntityRenderer wrapped;

    @Override
    @Nullable
    public IShaderGroup getShaderGroup() {
        IShaderGroup iShaderGroup;
        ShaderGroup shaderGroup = this.wrapped.func_147706_e();
        if (shaderGroup != null) {
            iShaderGroup = new ShaderGroupImpl(shaderGroup);
        } else {
            iShaderGroup = null;
        }
        return iShaderGroup;
    }

    @Override
    public void disableLightmap() {
        this.wrapped.func_175072_h();
    }

    @Override
    public boolean isShaderActive() {
        return this.wrapped.func_147702_a();
    }

    @Override
    public void loadShader(@NotNull IResourceLocation resourceLocation) {
        Intrinsics.checkParameterIsNotNull(resourceLocation, "");

        this.wrapped.func_175069_a(((ResourceLocationImpl) resourceLocation).getWrapped());
    }

    @Override
    public void stopUseShader() {
        this.wrapped.func_181022_b();
    }

    @Override
    public void setupCameraTransform(float partialTicks, int pass2) {
        this.wrapped.func_78479_a(partialTicks, pass2);
    }

    @Override
    public void setupOverlayRendering() {
        this.wrapped.func_78478_c();
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof EntityRendererImpl && Intrinsics.areEqual(((EntityRendererImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final EntityRenderer getWrapped() {
        return this.wrapped;
    }

    public EntityRendererImpl(@NotNull EntityRenderer wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
