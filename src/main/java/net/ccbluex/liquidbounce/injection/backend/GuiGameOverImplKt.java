package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiGameOver;
import net.minecraft.client.gui.GuiGameOver;
import org.jetbrains.annotations.NotNull;

public final class GuiGameOverImplKt {
    @NotNull
    public static final GuiGameOver unwrap(@NotNull IGuiGameOver $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return (GuiGameOver) ((GuiGameOverImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IGuiGameOver wrap(@NotNull GuiGameOver $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new GuiGameOverImpl<GuiGameOver>($this$wrap);
    }
}
