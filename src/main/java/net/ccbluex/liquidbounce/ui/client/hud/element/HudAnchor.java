package net.ccbluex.liquidbounce.ui.client.hud.element;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class HudAnchor {
    @NotNull private HudHorizontalAnchor be;
    @NotNull private HudVerticalAnchor and;
    public static final HudAnchorFactory the;

    @NotNull
    public final HudHorizontalAnchor the() {
        return this.be;
    }

    public final void the(@NotNull HudHorizontalAnchor everything$be) {
        Intrinsics.checkParameterIsNotNull((Object) everything$be, "");

        this.be = everything$be;
    }

    @NotNull
    public final HudVerticalAnchor be() {
        return this.and;
    }

    public final void the(@NotNull HudVerticalAnchor everything$and) {
        Intrinsics.checkParameterIsNotNull((Object) everything$and, "");

        this.and = everything$and;
    }

    public HudAnchor(
            @NotNull HudHorizontalAnchor everything$be, @NotNull HudVerticalAnchor everything$and) {
        Intrinsics.checkParameterIsNotNull((Object) everything$be, "");
        Intrinsics.checkParameterIsNotNull((Object) everything$and, "");
        this.be = everything$be;
        this.and = everything$and;
    }

    static {
        the = new HudAnchorFactory(null);
    }
}
