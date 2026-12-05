package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiButton;
import net.minecraft.client.gui.GuiButton;
import org.jetbrains.annotations.NotNull;

public final class GuiButtonImplKt {
    @NotNull
    public static final GuiButton unwrap(@NotNull IGuiButton $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((GuiButtonImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IGuiButton wrap(@NotNull GuiButton $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new GuiButtonImpl($this$wrap);
    }
}
