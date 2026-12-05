package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiScreen;
import net.minecraft.client.gui.GuiScreen;
import org.jetbrains.annotations.NotNull;

public final class GuiScreenImplKt {
    @NotNull
    public static final GuiScreen unwrap(@NotNull IGuiScreen $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return (GuiScreen) ((GuiScreenImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IGuiScreen wrap(@NotNull GuiScreen $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new GuiScreenImpl<GuiScreen>($this$wrap);
    }
}
