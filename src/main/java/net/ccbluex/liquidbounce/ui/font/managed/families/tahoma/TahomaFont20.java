package net.ccbluex.liquidbounce.ui.font.managed.families.tahoma;

import net.ccbluex.liquidbounce.ui.font.managed.FontRenderer;

public final class TahomaFont20 {
    public static final FontRenderer RENDERER;

    private TahomaFont20() {}

    static {
        RENDERER = TahomaFamily.FAMILY.the(20);
    }
}
