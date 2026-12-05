package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiButton;
import net.minecraft.client.gui.GuiButton;
import org.jetbrains.annotations.NotNull;

public final class GuiButtonImpl implements IGuiButton {
    @NotNull private final GuiButton wrapped;

    @Override
    @NotNull
    public String getDisplayString() {
        String field_146126_j = this.wrapped.field_146126_j;
        Intrinsics.checkExpressionValueIsNotNull(field_146126_j, "");
        return field_146126_j;
    }

    @Override
    public void setDisplayString(@NotNull String value2) {
        Intrinsics.checkParameterIsNotNull(value2, "");
        this.wrapped.field_146126_j = value2;
    }

    @Override
    public int getId() {
        return this.wrapped.field_146127_k;
    }

    @Override
    public boolean getEnabled() {
        return this.wrapped.field_146124_l;
    }

    @Override
    public void setEnabled(boolean value2) {
        this.wrapped.field_146124_l = value2;
    }

    @NotNull
    public final GuiButton getWrapped() {
        return this.wrapped;
    }

    public GuiButtonImpl(@NotNull GuiButton wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
