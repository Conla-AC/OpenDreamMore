package net.ccbluex.liquidbounce.ui.font.managed.families.sf;

import net.ccbluex.liquidbounce.ui.font.managed.FontRenderer;

public final class SfFont16 {
    public static final FontRenderer RENDERER;

    private SfFont16() {}

    static {
        RENDERER = SfFamily.FAMILY.the(16);
    }
}
