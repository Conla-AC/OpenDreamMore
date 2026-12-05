package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.render.entity.IRenderItem;
import net.minecraft.client.renderer.RenderItem;
import org.jetbrains.annotations.NotNull;

public final class RenderItemImplKt {
    @NotNull
    public static final RenderItem unwrap(@NotNull IRenderItem $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((RenderItemImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IRenderItem wrap(@NotNull RenderItem $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new RenderItemImpl($this$wrap);
    }
}
