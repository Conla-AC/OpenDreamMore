package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.inventory.IGuiChest;
import net.minecraft.client.gui.inventory.GuiChest;
import org.jetbrains.annotations.NotNull;

public final class GuiChestImplKt {
    @NotNull
    public static final GuiChest unwrap(@NotNull IGuiChest $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return (GuiChest) ((GuiChestImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IGuiChest wrap(@NotNull GuiChest $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new GuiChestImpl<GuiChest>($this$wrap);
    }
}
