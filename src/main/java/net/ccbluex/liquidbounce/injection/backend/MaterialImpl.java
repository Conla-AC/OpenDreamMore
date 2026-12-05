package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.block.material.IMaterial;
import net.minecraft.block.material.Material;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MaterialImpl implements IMaterial {
    @NotNull private final Material wrapped;

    @Override
    public boolean isReplaceable() {
        return this.wrapped.func_76222_j();
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof MaterialImpl && Intrinsics.areEqual(((MaterialImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final Material getWrapped() {
        return this.wrapped;
    }

    public MaterialImpl(@NotNull Material wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
