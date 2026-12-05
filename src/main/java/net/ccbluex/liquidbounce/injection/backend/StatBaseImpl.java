package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.stats.IStatBase;
import net.minecraft.stats.StatBase;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class StatBaseImpl implements IStatBase {
    @NotNull private final StatBase wrapped;

    public boolean equals(@Nullable Object other) {
        return other instanceof StatBaseImpl && Intrinsics.areEqual(((StatBaseImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final StatBase getWrapped() {
        return this.wrapped;
    }

    public StatBaseImpl(@NotNull StatBase wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
