package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGui;
import net.minecraft.client.gui.Gui;
import org.jetbrains.annotations.NotNull;

public class GuiImpl<T extends Gui> implements IGui {
    @NotNull private final T wrapped;

    @NotNull
    public final T getWrapped() {
        return this.wrapped;
    }

    public GuiImpl(@NotNull T wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
