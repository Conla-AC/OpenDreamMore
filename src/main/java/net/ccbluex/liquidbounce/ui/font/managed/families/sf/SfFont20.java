package net.ccbluex.liquidbounce.ui.font.managed.families.sf;

import net.ccbluex.liquidbounce.ui.font.managed.FontRenderer;

public final class SfFont20 {
    public static final FontRenderer RENDERER;

    private SfFont20() {}

    static {
        RENDERER = SfFamily.FAMILY.the(20);
    }
}
