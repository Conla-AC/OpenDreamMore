package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.util.IScaledResolution;
import net.minecraft.client.gui.ScaledResolution;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ScaledResolutionImpl implements IScaledResolution {
    @NotNull private final ScaledResolution wrapped;

    @Override
    public int getScaledWidth() {
        return this.wrapped.func_78326_a();
    }

    @Override
    public int getScaledHeight() {
        return this.wrapped.func_78328_b();
    }

    @Override
    public int getScaleFactor() {
        return this.wrapped.func_78325_e();
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof ScaledResolutionImpl && Intrinsics.areEqual(((ScaledResolutionImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final ScaledResolution getWrapped() {
        return this.wrapped;
    }

    public ScaledResolutionImpl(@NotNull ScaledResolution wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
