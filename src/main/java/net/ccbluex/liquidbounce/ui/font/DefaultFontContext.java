package net.ccbluex.liquidbounce.ui.font;

import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.IMinecraft;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;

public interface DefaultFontContext {
    public static final IMinecraft the = LiquidBounce.INSTANCE.getWrapper().getMinecraft();
    public static final IFontRenderer be = the.getFontRendererObj();
}
