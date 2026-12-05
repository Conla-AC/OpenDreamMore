package net.ccbluex.liquidbounce.injection.backend;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.renderer.vertex.IVertexBuffer;
import net.minecraft.client.renderer.vertex.VertexBuffer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class VertexBufferImpl implements IVertexBuffer {
    @NotNull private final VertexBuffer wrapped;

    @Override
    public void deleteGlBuffers() {
        this.wrapped.func_177362_c();
    }

    @Override
    public void bindBuffer() {
        this.wrapped.func_177359_a();
    }

    @Override
    public void drawArrays(int mode) {
        this.wrapped.func_177358_a(mode);
    }

    @Override
    public void unbindBuffer() {
        this.wrapped.func_177361_b();
    }

    @Override
    public void bufferData(@NotNull ByteBuffer buffer) {
        Intrinsics.checkParameterIsNotNull(buffer, "");
        this.wrapped.func_181722_a(buffer);
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof VertexBufferImpl && Intrinsics.areEqual(((VertexBufferImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final VertexBuffer getWrapped() {
        return this.wrapped;
    }

    public VertexBufferImpl(@NotNull VertexBuffer wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
