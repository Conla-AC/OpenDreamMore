package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.render.vertex.IVertexFormat;
import net.minecraft.client.renderer.vertex.VertexFormat;
import org.jetbrains.annotations.NotNull;

public final class VertexFormatImplKt {
    @NotNull
    public static final VertexFormat unwrap(@NotNull IVertexFormat $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((VertexFormatImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IVertexFormat wrap(@NotNull VertexFormat $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new VertexFormatImpl($this$wrap);
    }
}
