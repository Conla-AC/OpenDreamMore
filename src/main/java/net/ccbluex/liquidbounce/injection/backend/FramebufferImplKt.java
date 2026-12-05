package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.shader.IFramebuffer;
import net.minecraft.client.shader.Framebuffer;
import org.jetbrains.annotations.NotNull;

public final class FramebufferImplKt {
    @NotNull
    public static final Framebuffer unwrap(@NotNull IFramebuffer $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((FramebufferImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IFramebuffer wrap(@NotNull Framebuffer $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new FramebufferImpl($this$wrap);
    }
}
