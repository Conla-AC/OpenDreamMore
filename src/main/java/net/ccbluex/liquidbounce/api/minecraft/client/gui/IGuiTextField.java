package net.ccbluex.liquidbounce.api.minecraft.client.gui;

import org.jetbrains.annotations.NotNull;

public interface IGuiTextField extends IGui {
    public int getXPosition();

    @NotNull
    public String getText();

    public void setText(@NotNull String text);

    public boolean isFocused();

    public void setFocused(boolean flag);

    public int getMaxStringLength();

    public void setMaxStringLength(int intValue);

    public void updateCursorCounter();

    public boolean textboxKeyTyped(char character, int intValue);

    public void drawTextBox();

    public void mouseClicked(int intValue, int intValue2, int intValue3);

    public boolean keyTyped(char character, int intValue);
}
