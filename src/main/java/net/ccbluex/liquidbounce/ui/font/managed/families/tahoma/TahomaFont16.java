package net.ccbluex.liquidbounce.ui.font.managed.families.tahoma;

import net.ccbluex.liquidbounce.ui.font.managed.FontRenderer;

public final class TahomaFont16 {
    public static final FontRenderer RENDERER;

    private TahomaFont16() {}

    static {
        RENDERER = TahomaFamily.FAMILY.the(16);
    }
}
