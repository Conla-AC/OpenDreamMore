package net.ccbluex.liquidbounce.ui.client.hud;

import net.ccbluex.liquidbounce.ui.client.hud.element.HudHorizontalAnchor;

public final class HudHorizontalAnchorSwitchMaps {
    public static final int[] the;
    public static final int[] be;

    static {
        the = new int[HudHorizontalAnchor.values().length];
        HudHorizontalAnchor everything$be = HudHorizontalAnchor.RIGHT;
        HudHorizontalAnchorSwitchMaps.the[((Enum) everything$be).ordinal()] = 1;
        HudHorizontalAnchor everything$be2 = HudHorizontalAnchor.MIDDLE;
        HudHorizontalAnchorSwitchMaps.the[((Enum) everything$be2).ordinal()] = 2;
        HudHorizontalAnchor everything$be3 = HudHorizontalAnchor.LEFT;
        HudHorizontalAnchorSwitchMaps.the[((Enum) everything$be3).ordinal()] = 3;
        be = new int[everything$be.values().length];
        HudHorizontalAnchor everything$be4 = HudHorizontalAnchor.RIGHT;
        HudHorizontalAnchorSwitchMaps.be[((Enum) everything$be4).ordinal()] = 1;
        HudHorizontalAnchor everything$be5 = HudHorizontalAnchor.MIDDLE;
        HudHorizontalAnchorSwitchMaps.be[((Enum) everything$be5).ordinal()] = 2;
        HudHorizontalAnchor everything$be6 = HudHorizontalAnchor.LEFT;
        HudHorizontalAnchorSwitchMaps.be[((Enum) everything$be6).ordinal()] = 3;
    }
}
