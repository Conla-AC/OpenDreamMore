package net.ccbluex.liquidbounce.api.minecraft.inventory;

import org.jetbrains.annotations.NotNull;

public interface IContainer {
    public int getWindowId();

    @NotNull
    public ISlot getSlot(int intValue);
}
