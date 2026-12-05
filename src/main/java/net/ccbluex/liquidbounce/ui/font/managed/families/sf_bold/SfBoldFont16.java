package net.ccbluex.liquidbounce.ui.font.managed.families.sf_bold;

import net.ccbluex.liquidbounce.ui.font.managed.FontRenderer;

public final class SfBoldFont16 {
    public static final FontRenderer RENDERER;

    private SfBoldFont16() {}

    static {
        RENDERER = SfBoldFamily.FAMILY.the(16);
    }
}
