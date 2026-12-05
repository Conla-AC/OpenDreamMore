package net.ccbluex.liquidbounce.ui.client.cape;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class CapeSettingsCompanion {
    @NotNull
    public final String the() {
        return CapeSettingsScreen.the();
    }

    public final void the(@NotNull String text) {
        Intrinsics.checkParameterIsNotNull(text, "");
        CapeSettingsScreen.the(text);
    }

    public final boolean be() {
        return CapeSettingsScreen.be();
    }

    public final void the(boolean flag) {
        CapeSettingsScreen.the(flag);
    }

    private CapeSettingsCompanion() {}

    public CapeSettingsCompanion(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
