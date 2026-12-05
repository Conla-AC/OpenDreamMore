package net.ccbluex.liquidbounce.ui.client.hud.element;

import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public enum HudHorizontalAnchor {
    LEFT("Left"),
    MIDDLE("Middle"),
    RIGHT("Right");

    private static final HudHorizontalAnchor[] a;
    @NotNull private final String in;
    public static final HudHorizontalAnchorCompanion of = new HudHorizontalAnchorCompanion(null);

    static {
        HudHorizontalAnchor[] hudHorizontalAnchorArray = new HudHorizontalAnchor[] {LEFT, MIDDLE, RIGHT};

        a = hudHorizontalAnchorArray;
    }

    @NotNull
    public final String the() {
        return this.in;
    }

    private HudHorizontalAnchor(String text) {
        this.in = text;
    }

    @JvmStatic
    @Nullable
    public static final HudHorizontalAnchor the(@NotNull String text) {
        return of.the(text);
    }
}
