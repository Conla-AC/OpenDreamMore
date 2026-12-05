package net.ccbluex.liquidbounce.ui.client.clickgui.components;

import net.minecraft.client.Minecraft;

public abstract class AbstractGuiInput {
    public Minecraft the;

    public AbstractGuiInput() {
        this.the = Minecraft.func_71410_x();
    }

    public abstract void the();

    public abstract void the(char character, int intValue);

    public abstract void the(int intValue, int intValue2);

    public abstract void the(int intValue, int intValue2, int intValue3);

    public abstract void be(int intValue, int intValue2, int intValue3);
}
