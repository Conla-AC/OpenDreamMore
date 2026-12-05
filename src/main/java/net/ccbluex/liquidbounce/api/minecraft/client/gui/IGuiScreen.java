package net.ccbluex.liquidbounce.api.minecraft.client.gui;

import java.util.List;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.inventory.IGuiChest;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.inventory.IGuiContainer;
import org.jetbrains.annotations.NotNull;

public interface IGuiScreen extends IGui {
    public int getWidth();

    public int getHeight();

    @NotNull
    public IFontRenderer getFontRendererObj();

    @NotNull
    public List<IGuiButton> getButtonList();

    @NotNull
    public IGuiContainer asGuiContainer();

    @NotNull
    public IGuiGameOver asGuiGameOver();

    @NotNull
    public IGuiChest asGuiChest();

    public void superMouseReleased(int intValue, int intValue2, int intValue3);

    public void drawBackground(int intValue);

    public void drawDefaultBackground();

    public void superKeyTyped(char character, int intValue);

    public void superHandleMouseInput();

    public void superMouseClicked(int intValue, int intValue2, int intValue3);

    public void superDrawScreen(int intValue, int intValue2, float floatValue);
}
