package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.stats.IStatBase;
import net.minecraft.stats.StatBase;
import org.jetbrains.annotations.NotNull;

public final class StatBaseImplKt {
    @NotNull
    public static final StatBase unwrap(@NotNull IStatBase $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((StatBaseImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IStatBase wrap(@NotNull StatBase $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new StatBaseImpl($this$wrap);
    }
}
