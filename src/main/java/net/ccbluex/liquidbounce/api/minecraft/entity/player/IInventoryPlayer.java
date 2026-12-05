package net.ccbluex.liquidbounce.api.minecraft.entity.player;

import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.util.IWrappedArray;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface IInventoryPlayer {
    @NotNull
    public IWrappedArray<IItemStack> getMainInventory();

    @NotNull
    public IWrappedArray<IItemStack> getArmorInventory();

    public int getCurrentItem();

    public void setCurrentItem(int intValue);

    @NotNull
    public IWrappedArray<IItemStack> getOffHandInventory();

    @Nullable
    public IItemStack getStackInSlot(int intValue);

    @Nullable
    public IItemStack armorItemInSlot(int intValue);

    @Nullable
    public IItemStack getCurrentItemInHand();
}
