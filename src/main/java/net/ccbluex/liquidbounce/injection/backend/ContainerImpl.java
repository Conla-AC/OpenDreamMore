package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.inventory.IContainer;
import net.ccbluex.liquidbounce.api.minecraft.inventory.ISlot;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.Slot;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ContainerImpl implements IContainer {
    @NotNull private final Container wrapped;

    @Override
    public int getWindowId() {
        return this.wrapped.field_75152_c;
    }

    @Override
    @NotNull
    public ISlot getSlot(int id) {
        Slot slot = this.wrapped.func_75139_a(id);
        Intrinsics.checkExpressionValueIsNotNull(slot, "");

        return new SlotImpl(slot);
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof ContainerImpl && Intrinsics.areEqual(((ContainerImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final Container getWrapped() {
        return this.wrapped;
    }

    public ContainerImpl(@NotNull Container wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
