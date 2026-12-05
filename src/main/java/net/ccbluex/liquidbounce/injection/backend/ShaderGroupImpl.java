package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.shader.IShaderGroup;
import net.minecraft.client.shader.ShaderGroup;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ShaderGroupImpl implements IShaderGroup {
    @NotNull private final ShaderGroup wrapped;

    @Override
    @NotNull
    public String getShaderGroupName() {
        String text = this.wrapped.func_148022_b();
        Intrinsics.checkExpressionValueIsNotNull(text, "");
        return text;
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof ShaderGroupImpl && Intrinsics.areEqual(((ShaderGroupImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final ShaderGroup getWrapped() {
        return this.wrapped;
    }

    public ShaderGroupImpl(@NotNull ShaderGroup wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
