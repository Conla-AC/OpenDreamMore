package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.shader.IFramebuffer;
import net.minecraft.client.shader.Framebuffer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FramebufferImpl implements IFramebuffer {
    @NotNull private final Framebuffer wrapped;

    @Override
    public void bindFramebuffer(boolean b) {
        this.wrapped.func_147610_a(b);
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof FramebufferImpl && Intrinsics.areEqual(((FramebufferImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final Framebuffer getWrapped() {
        return this.wrapped;
    }

    public FramebufferImpl(@NotNull Framebuffer wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
