package net.ccbluex.liquidbounce.injection.backend;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.entity.player.IInventoryPlayer;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.ccbluex.liquidbounce.api.util.IWrappedArray;
import net.ccbluex.liquidbounce.api.util.WrappedListArrayAdapter;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class InventoryPlayerImpl implements IInventoryPlayer {
    @NotNull private final InventoryPlayer wrapped;

    @Override
    @NotNull
    public IWrappedArray<IItemStack> getMainInventory() {
        NonNullList<ItemStack> nonNullList = this.wrapped.field_70462_a;
        Intrinsics.checkExpressionValueIsNotNull(nonNullList, "");
        return new WrappedListArrayAdapter((List) nonNullList, InventoryPlayerImpl$mainInventory$1.INSTANCE, InventoryPlayerImpl$mainInventory$2.INSTANCE);
    }

    @Override
    @NotNull
    public IWrappedArray<IItemStack> getArmorInventory() {
        NonNullList<ItemStack> nonNullList = this.wrapped.field_70460_b;
        Intrinsics.checkExpressionValueIsNotNull(nonNullList, "");
        return new WrappedListArrayAdapter((List) nonNullList, InventoryPlayerImpl$armorInventory$1.INSTANCE, InventoryPlayerImpl$armorInventory$2.INSTANCE);
    }

    @Override
    @NotNull
    public IWrappedArray<IItemStack> getOffHandInventory() {
        NonNullList<ItemStack> nonNullList = this.wrapped.field_184439_c;
        Intrinsics.checkExpressionValueIsNotNull(nonNullList, "");
        return new WrappedListArrayAdapter((List) nonNullList, InventoryPlayerImpl$offHandInventory$1.INSTANCE, InventoryPlayerImpl$offHandInventory$2.INSTANCE);
    }

    @Override
    public int getCurrentItem() {
        return this.wrapped.field_70461_c;
    }

    @Override
    public void setCurrentItem(int value2) {
        this.wrapped.field_70461_c = value2;
    }

    @Override
    @Nullable
    public IItemStack getStackInSlot(int slot) {
        IItemStack iItemStack;
        ItemStack itemStack = this.wrapped.func_70301_a(slot);
        if (itemStack != null) {
            iItemStack = new ItemStackImpl(itemStack);
        } else {
            iItemStack = null;
        }
        return iItemStack;
    }

    @Override
    @Nullable
    public IItemStack armorItemInSlot(int slot) {
        IItemStack iItemStack;
        ItemStack itemStack = this.wrapped.func_70440_f(3 - slot);
        if (itemStack != null) {
            iItemStack = new ItemStackImpl(itemStack);
        } else {
            iItemStack = null;
        }
        return iItemStack;
    }

    @Override
    @Nullable
    public IItemStack getCurrentItemInHand() {
        IItemStack iItemStack;
        ItemStack itemStack = this.wrapped.func_70448_g();
        if (itemStack != null) {
            iItemStack = new ItemStackImpl(itemStack);
        } else {
            iItemStack = null;
        }
        return iItemStack;
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof InventoryPlayerImpl && Intrinsics.areEqual(((InventoryPlayerImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final InventoryPlayer getWrapped() {
        return this.wrapped;
    }

    public InventoryPlayerImpl(@NotNull InventoryPlayer wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
