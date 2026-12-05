package net.ccbluex.liquidbounce.ui.client.hud;

import net.ccbluex.liquidbounce.ui.client.hud.element.HudHorizontalAnchor;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudVerticalAnchor;

public final class HudAnchorSwitchMaps {
    public static final int[] the;
    public static final int[] be;

    static {
        the = new int[HudHorizontalAnchor.values().length];
        HudHorizontalAnchor everything$be = HudHorizontalAnchor.LEFT;
        HudAnchorSwitchMaps.the[((Enum) everything$be).ordinal()] = 1;
        HudHorizontalAnchor everything$be2 = HudHorizontalAnchor.MIDDLE;
        HudAnchorSwitchMaps.the[((Enum) everything$be2).ordinal()] = 2;
        HudHorizontalAnchor everything$be3 = HudHorizontalAnchor.RIGHT;
        HudAnchorSwitchMaps.the[((Enum) everything$be3).ordinal()] = 3;
        be = new int[HudVerticalAnchor.values().length];
        HudVerticalAnchor everything$and = HudVerticalAnchor.UP;
        HudAnchorSwitchMaps.be[((Enum) everything$and).ordinal()] = 1;
        HudVerticalAnchor everything$and2 = HudVerticalAnchor.MIDDLE;
        HudAnchorSwitchMaps.be[((Enum) everything$and2).ordinal()] = 2;
        HudVerticalAnchor everything$and3 = HudVerticalAnchor.DOWN;
        HudAnchorSwitchMaps.be[((Enum) everything$and3).ordinal()] = 3;
    }
}
