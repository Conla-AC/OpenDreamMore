package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiTextField;
import net.minecraft.client.gui.GuiTextField;
import org.jetbrains.annotations.NotNull;

public final class GuiTextFieldImplKt {
    @NotNull
    public static final GuiTextField unwrap(@NotNull IGuiTextField $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((GuiTextFieldImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IGuiTextField wrap(@NotNull GuiTextField $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new GuiTextFieldImpl($this$wrap);
    }
}
