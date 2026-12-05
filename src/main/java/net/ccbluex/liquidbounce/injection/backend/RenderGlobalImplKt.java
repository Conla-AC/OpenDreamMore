package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.renderer.IRenderGlobal;
import net.minecraft.client.renderer.RenderGlobal;
import org.jetbrains.annotations.NotNull;

public final class RenderGlobalImplKt {
    @NotNull
    public static final RenderGlobal unwrap(@NotNull IRenderGlobal $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((RenderGlobalImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IRenderGlobal wrap(@NotNull RenderGlobal $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new RenderGlobalImpl($this$wrap);
    }
}
