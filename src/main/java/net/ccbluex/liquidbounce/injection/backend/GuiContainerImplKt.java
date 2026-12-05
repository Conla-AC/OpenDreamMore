package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.inventory.IGuiContainer;
import net.minecraft.client.gui.inventory.GuiContainer;
import org.jetbrains.annotations.NotNull;

public final class GuiContainerImplKt {
    @NotNull
    public static final GuiContainer unwrap(@NotNull IGuiContainer $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return (GuiContainer) ((GuiContainerImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IGuiContainer wrap(@NotNull GuiContainer $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new GuiContainerImpl<GuiContainer>($this$wrap);
    }
}
