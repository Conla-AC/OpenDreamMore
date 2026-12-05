package net.ccbluex.liquidbounce.api.minecraft.client.gui;

public interface IGuiSlot extends IGui {
    public int getWidth();

    public int getSlotHeight();

    public void scrollBy(int intValue);

    public void registerScrollButtons(int intValue, int intValue2);

    public void drawScreen(int intValue, int intValue2, float floatValue);

    public void elementClicked(int intValue, boolean flag, int intValue2, int intValue3);

    public void handleMouseInput();

    public void setListWidth(int intValue);

    public void setEnableScissor(boolean flag);
}
