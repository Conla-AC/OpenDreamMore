package net.ccbluex.liquidbounce.injection.backend;

import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiSlot;
import net.ccbluex.liquidbounce.injection.backend.utils.GuiSlotWrapper;
import net.ccbluex.liquidbounce.injection.implementations.IMixinGuiSlot;
import net.minecraft.client.gui.GuiSlot;
import org.jetbrains.annotations.NotNull;

public final class GuiSlotImpl implements IGuiSlot {
    @NotNull private final GuiSlot wrapped;

    @Override
    public int getWidth() {
        return this.wrapped.field_148155_a;
    }

    @Override
    public int getSlotHeight() {
        return this.wrapped.field_148149_f;
    }

    @Override
    public void scrollBy(int value2) {
        this.wrapped.func_148145_f(value2);
    }

    @Override
    public void registerScrollButtons(int down, int up) {
        this.wrapped.func_148134_d(down, up);
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        this.wrapped.func_148128_a(mouseX, mouseY, partialTicks);
    }

    @Override
    public void elementClicked(int index, boolean doubleClick, int mouseX, int mouseY) {
        GuiSlot guiSlot = this.wrapped;
        if (guiSlot == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.backend.utils.GuiSlotWrapper");
        }
        ((GuiSlotWrapper) guiSlot).func_148144_a(index, doubleClick, mouseX, mouseY);
    }

    @Override
    public void handleMouseInput() {
        this.wrapped.func_178039_p();
    }

    @Override
    public void setListWidth(int width) {
        GuiSlot guiSlot = this.wrapped;
        if (guiSlot == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.implementations.IMixinGuiSlot");
        }
        ((IMixinGuiSlot) ((Object) guiSlot)).setListWidth(width);
    }

    @Override
    public void setEnableScissor(boolean flag) {
        GuiSlot guiSlot = this.wrapped;
        if (guiSlot == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.implementations.IMixinGuiSlot");
        }
        ((IMixinGuiSlot) ((Object) guiSlot)).setEnableScissor(flag);
    }

    @NotNull
    public final GuiSlot getWrapped() {
        return this.wrapped;
    }

    public GuiSlotImpl(@NotNull GuiSlot wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
