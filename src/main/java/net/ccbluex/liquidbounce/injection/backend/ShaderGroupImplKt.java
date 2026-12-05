package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.shader.IShaderGroup;
import net.minecraft.client.shader.ShaderGroup;
import org.jetbrains.annotations.NotNull;

public final class ShaderGroupImplKt {
    @NotNull
    public static final ShaderGroup unwrap(@NotNull IShaderGroup $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((ShaderGroupImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IShaderGroup wrap(@NotNull ShaderGroup $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new ShaderGroupImpl($this$wrap);
    }
}
