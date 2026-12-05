package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.renderer.vertex.IVertexBuffer;
import net.minecraft.client.renderer.vertex.VertexBuffer;
import org.jetbrains.annotations.NotNull;

public final class VertexBufferImplKt {
    @NotNull
    public static final VertexBuffer unwrap(@NotNull IVertexBuffer $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((VertexBufferImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IVertexBuffer wrap(@NotNull VertexBuffer $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new VertexBufferImpl($this$wrap);
    }
}
