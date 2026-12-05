package net.ccbluex.liquidbounce.ui.font.managed.families.check;

import net.ccbluex.liquidbounce.ui.font.managed.FontRenderer;

public final class CheckFont32 {
    public static final FontRenderer RENDERER;

    private CheckFont32() {}

    static {
        RENDERER = CheckFamily.FAMILY.the(32);
    }
}
