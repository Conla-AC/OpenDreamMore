package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.renderer.IRenderGlobal;
import net.minecraft.client.renderer.RenderGlobal;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class RenderGlobalImpl implements IRenderGlobal {
    @NotNull private final RenderGlobal wrapped;

    @Override
    public void loadRenderers() {
        this.wrapped.func_72712_a();
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof RenderGlobalImpl && Intrinsics.areEqual(((RenderGlobalImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final RenderGlobal getWrapped() {
        return this.wrapped;
    }

    public RenderGlobalImpl(@NotNull RenderGlobal wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
