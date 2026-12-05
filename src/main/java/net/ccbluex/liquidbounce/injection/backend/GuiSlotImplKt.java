package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiSlot;
import net.minecraft.client.gui.GuiSlot;
import org.jetbrains.annotations.NotNull;

public final class GuiSlotImplKt {
    @NotNull
    public static final GuiSlot unwrap(@NotNull IGuiSlot $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((GuiSlotImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IGuiSlot wrap(@NotNull GuiSlot $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new GuiSlotImpl($this$wrap);
    }
}
