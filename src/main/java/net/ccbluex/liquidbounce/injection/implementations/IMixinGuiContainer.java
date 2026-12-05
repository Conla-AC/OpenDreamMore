package net.ccbluex.liquidbounce.injection.implementations;

import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.Slot;

public interface IMixinGuiContainer {
    public void publicHandleMouseClick(Slot slot, int intValue, int intValue2, ClickType clickType);
}
