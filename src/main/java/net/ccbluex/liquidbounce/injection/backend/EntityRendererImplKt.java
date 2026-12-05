package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.renderer.IEntityRenderer;
import net.minecraft.client.renderer.EntityRenderer;
import org.jetbrains.annotations.NotNull;

public final class EntityRendererImplKt {
    @NotNull
    public static final EntityRenderer unwrap(@NotNull IEntityRenderer $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((EntityRendererImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IEntityRenderer wrap(@NotNull EntityRenderer $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new EntityRendererImpl($this$wrap);
    }
}
