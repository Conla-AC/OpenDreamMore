package net.ccbluex.liquidbounce.ui.client.hud.element;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.utils.render.BufferedImageUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class HudVerticalAnchorCompanion {
    @JvmStatic
    @Nullable
    public final HudVerticalAnchor the(@NotNull String text) {
        Intrinsics.checkParameterIsNotNull(text, "");
        for (HudVerticalAnchor hudVerticalAnchor : HudVerticalAnchor.values()) {
            if (Intrinsics.areEqual(hudVerticalAnchor.the(), text)) {
                return hudVerticalAnchor;
            }
        }
        return null;
    }

    private HudVerticalAnchorCompanion() {}

    public HudVerticalAnchorCompanion(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static Throwable On(Throwable throwable) {
        if (BufferedImageUtils.$n != null) {
            Throwable throwable2;
            PacketEvent._n = throwable2 = throwable;
        }
        return throwable;
    }
}
