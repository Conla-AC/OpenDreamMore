package net.ccbluex.liquidbounce.ui.client.clickgui.components;

import net.minecraft.client.Minecraft;

public abstract class GuiPanelBase {
    final Minecraft the;
    public float be;
    public float and;

    public GuiPanelBase() {
        this.the = Minecraft.func_71410_x();
    }

    public abstract void the();

    public abstract void keyTyped(char character, int intValue);

    public abstract void render(int intValue, int intValue2, float floatValue, int intValue3);

    public abstract void mouseClicked(int intValue, int intValue2, int intValue3);

    public abstract void mouseReleased(int intValue, int intValue2, int intValue3);
}
