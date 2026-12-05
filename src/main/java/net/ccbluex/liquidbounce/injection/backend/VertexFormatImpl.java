package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.render.vertex.IVertexFormat;
import net.minecraft.client.renderer.vertex.VertexFormat;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class VertexFormatImpl implements IVertexFormat {
    @NotNull private final VertexFormat wrapped;

    public boolean equals(@Nullable Object other) {
        return other instanceof VertexFormatImpl && Intrinsics.areEqual(((VertexFormatImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final VertexFormat getWrapped() {
        return this.wrapped;
    }

    public VertexFormatImpl(@NotNull VertexFormat wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
