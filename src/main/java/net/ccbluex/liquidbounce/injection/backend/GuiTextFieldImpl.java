package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiTextField;
import net.minecraft.client.gui.GuiTextField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class GuiTextFieldImpl implements IGuiTextField {
    @NotNull private final GuiTextField wrapped;

    @Override
    public int getXPosition() {
        return this.wrapped.field_146209_f;
    }

    @Override
    @NotNull
    public String getText() {
        String text = this.wrapped.func_146179_b();
        Intrinsics.checkExpressionValueIsNotNull(text, "");
        return text;
    }

    @Override
    public void setText(@NotNull String value2) {
        Intrinsics.checkParameterIsNotNull(value2, "");
        this.wrapped.func_146180_a(value2);
    }

    @Override
    public boolean isFocused() {
        return this.wrapped.func_146206_l();
    }

    @Override
    public void setFocused(boolean value2) {
        this.wrapped.func_146195_b(value2);
    }

    @Override
    public int getMaxStringLength() {
        return this.wrapped.func_146208_g();
    }

    @Override
    public void setMaxStringLength(int value2) {
        this.wrapped.func_146203_f(value2);
    }

    @Override
    public void updateCursorCounter() {
        this.wrapped.func_146178_a();
    }

    @Override
    public boolean textboxKeyTyped(char typedChar, int keyCode) {
        return this.wrapped.func_146201_a(typedChar, keyCode);
    }

    @Override
    public void drawTextBox() {
        this.wrapped.func_146194_f();
    }

    @Override
    public void mouseClicked(int mouseX, int mouseY, int mouseButton) {
        this.wrapped.func_146192_a(mouseX, mouseY, mouseButton);
    }

    @Override
    public boolean keyTyped(char typedChar, int keyCode) {
        return this.wrapped.func_146201_a(typedChar, keyCode);
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof GuiTextFieldImpl && Intrinsics.areEqual(((GuiTextFieldImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final GuiTextField getWrapped() {
        return this.wrapped;
    }

    public GuiTextFieldImpl(@NotNull GuiTextField wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
