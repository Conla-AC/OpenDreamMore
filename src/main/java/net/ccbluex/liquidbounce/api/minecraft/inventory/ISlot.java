package net.ccbluex.liquidbounce.api.minecraft.inventory;

import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import org.jetbrains.annotations.Nullable;

public interface ISlot {
    public int getSlotNumber();

    @Nullable
    public IItemStack getStack();

    public boolean getHasStack();
}
