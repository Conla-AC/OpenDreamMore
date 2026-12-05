package net.ccbluex.liquidbounce.api.minecraft.client.gui;

import org.jetbrains.annotations.NotNull;

public interface IGuiButton extends IGui {
    @NotNull
    public String getDisplayString();

    public void setDisplayString(@NotNull String text);

    public int getId();

    public boolean getEnabled();

    public void setEnabled(boolean flag);
}
