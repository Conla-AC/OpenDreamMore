package net.ccbluex.liquidbounce.ui.client.hud.element;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.ui.animation.QuadraticEaseInOutValue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class HudHorizontalAnchorCompanion {
    @JvmStatic
    @Nullable
    public final HudHorizontalAnchor the(@NotNull String text) {
        Intrinsics.checkParameterIsNotNull(text, "");

        HudHorizontalAnchor[] everything$beArray2 = HudHorizontalAnchor.values();

        int length = everything$beArray2.length;
        int index = 0;
        for (; (index < length); index++) {
            HudHorizontalAnchor everything$be;

            if (Intrinsics.areEqual((everything$be = everything$beArray2[index]).the(), text)) {
                return everything$be;
            }
        }
        return null;
    }

    private HudHorizontalAnchorCompanion() {}

    public HudHorizontalAnchorCompanion(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static Throwable un(Throwable throwable) {
        if (QuadraticEaseInOutValue.ln != null) {
            Throwable throwable2;
            QuadraticEaseInOutValue.xn = throwable2 = throwable;
        }
        return throwable;
    }
}
