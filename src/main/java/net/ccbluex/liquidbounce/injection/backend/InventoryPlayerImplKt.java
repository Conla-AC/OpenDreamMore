package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.entity.player.IInventoryPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import org.jetbrains.annotations.NotNull;

public final class InventoryPlayerImplKt {
    @NotNull
    public static final InventoryPlayer unwrap(@NotNull IInventoryPlayer $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((InventoryPlayerImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IInventoryPlayer wrap(@NotNull InventoryPlayer $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new InventoryPlayerImpl($this$wrap);
    }
}
