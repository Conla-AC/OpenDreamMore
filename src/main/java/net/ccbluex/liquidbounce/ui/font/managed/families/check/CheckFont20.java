package net.ccbluex.liquidbounce.ui.font.managed.families.check;

import net.ccbluex.liquidbounce.ui.font.managed.FontRenderer;

public final class CheckFont20 {
    public static final FontRenderer RENDERER;

    private CheckFont20() {}

    static {
        RENDERER = CheckFamily.FAMILY.the(20);
    }
}
