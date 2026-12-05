package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.inventory.ISlot;
import net.minecraft.inventory.Slot;
import org.jetbrains.annotations.NotNull;

public final class SlotImplKt {
    @NotNull
    public static final Slot unwrap(@NotNull ISlot $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((SlotImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final ISlot wrap(@NotNull Slot $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new SlotImpl($this$wrap);
    }
}
