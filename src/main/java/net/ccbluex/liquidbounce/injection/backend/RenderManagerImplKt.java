package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.renderer.entity.IRenderManager;
import net.minecraft.client.renderer.entity.RenderManager;
import org.jetbrains.annotations.NotNull;

public final class RenderManagerImplKt {
    @NotNull
    public static final RenderManager unwrap(@NotNull IRenderManager $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((RenderManagerImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IRenderManager wrap(@NotNull RenderManager $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new RenderManagerImpl($this$wrap);
    }
}
