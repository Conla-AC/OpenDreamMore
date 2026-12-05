package net.ccbluex.liquidbounce.ui.font.managed.families.check;

import net.ccbluex.liquidbounce.ui.font.managed.FontRenderer;

public final class CheckFont16 {
    public static final FontRenderer RENDERER;

    private CheckFont16() {}

    static {
        RENDERER = CheckFamily.FAMILY.the(16);
    }
}
