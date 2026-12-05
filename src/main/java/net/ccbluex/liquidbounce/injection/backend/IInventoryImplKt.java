package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.inventory.IIInventory;
import net.minecraft.inventory.IInventory;
import org.jetbrains.annotations.NotNull;

public final class IInventoryImplKt {
    @NotNull
    public static final IInventory unwrap(@NotNull IIInventory $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((IInventoryImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IIInventory wrap(@NotNull IInventory $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new IInventoryImpl($this$wrap);
    }
}
