package net.ccbluex.liquidbounce.ui.client.clickgui.components;

import net.ccbluex.liquidbounce.ui.client.gui.GuiRuntimeContext;

public interface ClickGuiElement extends GuiRuntimeContext {
    public void the();

    public void keyTyped(char character, int intValue);

    public void render(int intValue, int intValue2);

    public void mouseReleased(int intValue, int intValue2, int intValue3);

    public void mouseClicked(int intValue, int intValue2, int intValue3);
}
