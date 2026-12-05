package net.ccbluex.liquidbounce.features.module.modules.combat;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class KillAuraCompanion {
    @NotNull
    public final Object the() {
        Object value = KillAura.on();
        if (value != null) return value;
        Intrinsics.throwUninitializedPropertyAccessException("");
        return value;
    }

    public final void the(@NotNull Object value) {
        Intrinsics.checkParameterIsNotNull(value, "");
        KillAura.the(value);
    }

    private KillAuraCompanion() {}

    public KillAuraCompanion(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
