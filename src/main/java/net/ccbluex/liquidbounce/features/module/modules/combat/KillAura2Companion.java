package net.ccbluex.liquidbounce.features.module.modules.combat;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class KillAura2Companion {
    @NotNull
    public final Object the() {
        Object value = KillAura2.have();
        if (value != null) return value;
        Intrinsics.throwUninitializedPropertyAccessException("");
        return value;
    }

    public final void the(@NotNull Object value) {
        Intrinsics.checkParameterIsNotNull(value, "");
        KillAura2.the(value);
    }

    private KillAura2Companion() {}

    public KillAura2Companion(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
