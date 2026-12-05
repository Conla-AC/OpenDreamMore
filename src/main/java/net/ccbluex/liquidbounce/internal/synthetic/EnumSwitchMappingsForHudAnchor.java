package net.ccbluex.liquidbounce.internal.synthetic;

import net.ccbluex.liquidbounce.ui.client.hud.element.HudHorizontalAnchor;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudVerticalAnchor;

public final class EnumSwitchMappingsForHudAnchor {
    public static final int[] the;
    public static final int[] be;
    public static final int[] and;
    public static final int[] of;

    static {
        the = new int[HudHorizontalAnchor.values().length];
        HudHorizontalAnchor everything$be = HudHorizontalAnchor.LEFT;
        EnumSwitchMappingsForHudAnchor.the[((Enum) everything$be).ordinal()] = 1;
        HudHorizontalAnchor everything$be2 = HudHorizontalAnchor.MIDDLE;
        EnumSwitchMappingsForHudAnchor.the[((Enum) everything$be2).ordinal()] = 2;
        HudHorizontalAnchor everything$be3 = HudHorizontalAnchor.RIGHT;
        EnumSwitchMappingsForHudAnchor.the[((Enum) everything$be3).ordinal()] = 3;
        be = new int[everything$be.values().length];
        HudHorizontalAnchor everything$be4 = HudHorizontalAnchor.LEFT;
        EnumSwitchMappingsForHudAnchor.be[((Enum) everything$be4).ordinal()] = 1;
        HudHorizontalAnchor everything$be5 = HudHorizontalAnchor.MIDDLE;
        EnumSwitchMappingsForHudAnchor.be[((Enum) everything$be5).ordinal()] = 2;
        HudHorizontalAnchor everything$be6 = HudHorizontalAnchor.RIGHT;
        EnumSwitchMappingsForHudAnchor.be[((Enum) everything$be6).ordinal()] = 3;
        and = new int[HudVerticalAnchor.values().length];
        HudVerticalAnchor everything$and = HudVerticalAnchor.UP;
        EnumSwitchMappingsForHudAnchor.and[((Enum) everything$and).ordinal()] = 1;
        HudVerticalAnchor everything$and2 = HudVerticalAnchor.MIDDLE;
        EnumSwitchMappingsForHudAnchor.and[((Enum) everything$and2).ordinal()] = 2;
        HudVerticalAnchor everything$and3 = HudVerticalAnchor.DOWN;
        EnumSwitchMappingsForHudAnchor.and[((Enum) everything$and3).ordinal()] = 3;
        of = new int[everything$and.values().length];
        HudVerticalAnchor everything$and4 = HudVerticalAnchor.UP;
        EnumSwitchMappingsForHudAnchor.of[((Enum) everything$and4).ordinal()] = 1;
        HudVerticalAnchor everything$and5 = HudVerticalAnchor.MIDDLE;
        EnumSwitchMappingsForHudAnchor.of[((Enum) everything$and5).ordinal()] = 2;
        HudVerticalAnchor everything$and6 = HudVerticalAnchor.DOWN;
        EnumSwitchMappingsForHudAnchor.of[((Enum) everything$and6).ordinal()] = 3;
    }
}
