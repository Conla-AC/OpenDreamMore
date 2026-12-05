package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.util.IResourceLocation;
import net.minecraft.util.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ResourceLocationImpl implements IResourceLocation {
    @NotNull private final ResourceLocation wrapped;

    @Override
    @NotNull
    public String getResourcePath() {
        String text = this.wrapped.func_110623_a();
        Intrinsics.checkExpressionValueIsNotNull(text, "");
        return text;
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof ResourceLocationImpl && Intrinsics.areEqual(((ResourceLocationImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final ResourceLocation getWrapped() {
        return this.wrapped;
    }

    public ResourceLocationImpl(@NotNull ResourceLocation wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
