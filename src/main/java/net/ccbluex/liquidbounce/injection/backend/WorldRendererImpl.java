package net.ccbluex.liquidbounce.injection.backend;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.render.IWorldRenderer;
import net.ccbluex.liquidbounce.api.minecraft.client.render.vertex.IVertexFormat;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.VertexFormat;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class WorldRendererImpl implements IWorldRenderer {
    @NotNull private final BufferBuilder wrapped;

    @Override
    @NotNull
    public ByteBuffer getByteBuffer() {
        ByteBuffer byteBuffer = this.wrapped.func_178966_f();
        Intrinsics.checkExpressionValueIsNotNull(byteBuffer, "");
        return byteBuffer;
    }

    @Override
    @NotNull
    public IVertexFormat getVertexFormat() {
        VertexFormat vertexFormat = this.wrapped.func_178973_g();
        Intrinsics.checkExpressionValueIsNotNull(vertexFormat, "");

        return new VertexFormatImpl(vertexFormat);
    }

    @Override
    public void begin(int mode, @NotNull IVertexFormat vertexFormat) {
        Intrinsics.checkParameterIsNotNull(vertexFormat, "");
        this.wrapped.func_181668_a(mode, ((VertexFormatImpl) vertexFormat).getWrapped());
    }

    @Override
    @NotNull
    public IWorldRenderer pos(double x, double y, double z) {
        this.wrapped.func_181662_b(x, y, z);
        return this;
    }

    @Override
    public void endVertex() {
        this.wrapped.func_181675_d();
    }

    @Override
    @NotNull
    public IWorldRenderer tex(double u, double v) {
        this.wrapped.func_187315_a(u, v);
        return this;
    }

    @Override
    @NotNull
    public IWorldRenderer color(float red2, float green, float blue, float alpha) {
        this.wrapped.func_181666_a(red2, green, blue, alpha);
        return this;
    }

    @Override
    public void finishDrawing() {
        this.wrapped.func_178977_d();
    }

    @Override
    public void reset() {
        this.wrapped.func_178965_a();
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof WorldRendererImpl && Intrinsics.areEqual(((WorldRendererImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final BufferBuilder getWrapped() {
        return this.wrapped;
    }

    public WorldRendererImpl(@NotNull BufferBuilder wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
