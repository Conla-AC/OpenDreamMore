package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.render.ITessellator;
import net.ccbluex.liquidbounce.api.minecraft.client.render.IWorldRenderer;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.Tessellator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TessellatorImpl implements ITessellator {
    @NotNull private final Tessellator wrapped;

    @Override
    @NotNull
    public IWorldRenderer getWorldRenderer() {
        BufferBuilder bufferBuilder = this.wrapped.func_178180_c();
        Intrinsics.checkExpressionValueIsNotNull(bufferBuilder, "");
        return new WorldRendererImpl(bufferBuilder);
    }

    @Override
    public void draw() {
        this.wrapped.func_78381_a();
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof TessellatorImpl && Intrinsics.areEqual(((TessellatorImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final Tessellator getWrapped() {
        return this.wrapped;
    }

    public TessellatorImpl(@NotNull Tessellator wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
