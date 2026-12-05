package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.util.ITimer;
import net.minecraft.util.Timer;
import org.jetbrains.annotations.NotNull;

public final class TimerImplKt {
    @NotNull
    public static final Timer unwrap(@NotNull ITimer $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((TimerImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final ITimer wrap(@NotNull Timer $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new TimerImpl($this$wrap);
    }
}
