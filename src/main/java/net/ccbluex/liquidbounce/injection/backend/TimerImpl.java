package net.ccbluex.liquidbounce.injection.backend;

import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.util.ITimer;
import net.ccbluex.liquidbounce.injection.implementations.IMixinTimer;
import net.minecraft.util.Timer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TimerImpl implements ITimer {
    @NotNull private final Timer wrapped;

    @Override
    public float getTimerSpeed() {
        Timer timer = this.wrapped;
        if (timer == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.implementations.IMixinTimer");
        }
        return ((IMixinTimer) ((Object) timer)).getTimerSpeed();
    }

    @Override
    public void setTimerSpeed(float value2) {
        Timer timer = this.wrapped;
        if (timer == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.implementations.IMixinTimer");
        }
        ((IMixinTimer) ((Object) timer)).setTimerSpeed(value2);
    }

    @Override
    public float getRenderPartialTicks() {
        return this.wrapped.field_194147_b;
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof TimerImpl && Intrinsics.areEqual(((TimerImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final Timer getWrapped() {
        return this.wrapped;
    }

    public TimerImpl(@NotNull Timer wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
