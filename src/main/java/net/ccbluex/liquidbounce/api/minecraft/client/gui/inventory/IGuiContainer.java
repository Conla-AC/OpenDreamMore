package net.ccbluex.liquidbounce.api.minecraft.client.gui.inventory;

import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiScreen;
import net.ccbluex.liquidbounce.api.minecraft.inventory.IContainer;
import net.ccbluex.liquidbounce.api.minecraft.inventory.ISlot;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface IGuiContainer extends IGuiScreen {
    public void handleMouseClick(@NotNull ISlot slot, int intValue, int intValue2, int intValue3);

    @Nullable
    public IContainer getInventorySlots();
}
