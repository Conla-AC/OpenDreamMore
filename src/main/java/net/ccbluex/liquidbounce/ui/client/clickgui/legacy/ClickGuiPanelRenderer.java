package net.ccbluex.liquidbounce.ui.client.clickgui.legacy;

import net.ccbluex.liquidbounce.utils.MinecraftInstance;

public abstract class ClickGuiPanelRenderer extends MinecraftInstance {
    public abstract void the(int intValue, int intValue2, ClickGuiPanelBase clickGuiPanelBase);

    public abstract void the(int intValue, int intValue2, String text);

    public abstract void the(int intValue, int intValue2, ClickGuiElementBase clickGuiElementBase);

    public abstract void the(int intValue, int intValue2, ClickGuiModuleRow clickGuiModuleRow);
}
