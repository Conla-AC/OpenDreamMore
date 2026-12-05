package net.ccbluex.liquidbounce.api.minecraft.client.gui.inventory;

import org.jetbrains.annotations.Nullable;

public interface IGuiChest extends IGuiContainer {
    public int getInventoryRows();

    @Nullable
    public IIInventory getLowerChestInventory();
}
