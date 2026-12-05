package net.ccbluex.liquidbounce.ui.client.gui;

import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.IMinecraft;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;

public interface GuiRuntimeContext {
    public static final IMinecraft of = LiquidBounce.INSTANCE.getWrapper().getMinecraft();
    public static final IFontRenderer a = of.getFontRendererObj();
}
