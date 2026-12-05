package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.inventory.ISlot;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SlotImpl implements ISlot {
    @NotNull private final Slot wrapped;

    @Override
    public int getSlotNumber() {
        return this.wrapped.field_75222_d;
    }

    @Override
    @Nullable
    public IItemStack getStack() {
        IItemStack iItemStack;
        ItemStack itemStack = this.wrapped.func_75211_c();
        if (itemStack != null) {
            iItemStack = new ItemStackImpl(itemStack);
        } else {
            iItemStack = null;
        }
        return iItemStack;
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof SlotImpl && Intrinsics.areEqual(((SlotImpl) other).wrapped, this.wrapped);
    }

    @Override
    public boolean getHasStack() {
        return this.wrapped.func_75216_d();
    }

    @NotNull
    public final Slot getWrapped() {
        return this.wrapped;
    }

    public SlotImpl(@NotNull Slot wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
