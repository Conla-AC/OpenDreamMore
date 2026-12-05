package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.util.IResourceLocation;
import net.minecraft.util.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public final class ResourceLocationImplKt {
    @NotNull
    public static final ResourceLocation unwrap(@NotNull IResourceLocation $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((ResourceLocationImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IResourceLocation wrap(@NotNull ResourceLocation $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new ResourceLocationImpl($this$wrap);
    }
}
