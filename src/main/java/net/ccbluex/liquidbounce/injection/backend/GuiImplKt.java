package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGui;
import net.minecraft.client.gui.Gui;
import org.jetbrains.annotations.NotNull;

public final class GuiImplKt {
    @NotNull
    public static final Gui unwrap(@NotNull IGui $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((GuiImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IGui wrap(@NotNull Gui $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new GuiImpl<Gui>($this$wrap);
    }
}
