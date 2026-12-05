package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.inventory.IIInventory;
import net.minecraft.inventory.IInventory;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class IInventoryImpl implements IIInventory {
    @NotNull private final IInventory wrapped;

    @Override
    @NotNull
    public String getName() {
        String text = this.wrapped.func_70005_c_();
        Intrinsics.checkExpressionValueIsNotNull(text, "");
        return text;
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof IInventoryImpl && Intrinsics.areEqual(((IInventoryImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final IInventory getWrapped() {
        return this.wrapped;
    }

    public IInventoryImpl(@NotNull IInventory wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
