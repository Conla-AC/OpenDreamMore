package net.ccbluex.liquidbounce.ui.client.hud.element;

import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public enum HudVerticalAnchor {
    UP("Up"),
    MIDDLE("Middle"),
    DOWN("Down");

    private static final HudVerticalAnchor[] a;
    @NotNull private final String in;
    public static final HudVerticalAnchorCompanion of = new HudVerticalAnchorCompanion(null);

    static {
        HudVerticalAnchor[] hudVerticalAnchorArray = new HudVerticalAnchor[] {UP, MIDDLE, DOWN};

        a = hudVerticalAnchorArray;
    }

    @NotNull
    public final String the() {
        return this.in;
    }

    private HudVerticalAnchor(String text) {
        this.in = text;
    }

    @JvmStatic
    @Nullable
    public static final HudVerticalAnchor the(@NotNull String text) {
        return of.the(text);
    }
}
