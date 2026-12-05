package net.ccbluex.liquidbounce.injection.backend.utils;

import net.ccbluex.liquidbounce.api.minecraft.client.IMinecraft;
import net.ccbluex.liquidbounce.api.util.WrappedGuiSlot;
import net.ccbluex.liquidbounce.injection.backend.BackendWrapperCtorChecks;
import net.ccbluex.liquidbounce.injection.backend.GuiSlotImpl;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiSlot;
import org.jetbrains.annotations.NotNull;

public final class GuiSlotWrapper extends GuiSlot {
    @NotNull private final WrappedGuiSlot wrapped;

    @Override
    protected int func_148127_b() {
        return this.wrapped.getSize();
    }

    @Override
    protected void func_192637_a(
            int slotIndex,
            int xPos,
            int yPos,
            int heightIn,
            int mouseXIn,
            int mouseYIn,
            float partialTicks) {
        this.wrapped.drawSlot(slotIndex, xPos, yPos, heightIn, mouseXIn, mouseYIn);
    }

    @Override
    protected boolean func_148131_a(int slotIndex) {
        return this.wrapped.isSelected(slotIndex);
    }

    @Override
    protected void func_148123_a() {
        this.wrapped.drawBackground();
    }

    @Override
    public void func_148144_a(int slotIndex, boolean isDoubleClick, int mouseX, int mouseY) {
        this.wrapped.elementClicked(slotIndex, isDoubleClick, mouseX, mouseY);
    }

    @NotNull
    public final WrappedGuiSlot getWrapped() {
        return this.wrapped;
    }

    public GuiSlotWrapper(
            @NotNull WrappedGuiSlot wrapped,
            @NotNull IMinecraft mc,
            int width,
            int height,
            int topIn,
            int bottomIn,
            int slotHeightIn) {
        super((Minecraft) BackendWrapperCtorChecks.checkedSlotMinecraft(wrapped, mc), width, height, topIn, bottomIn, slotHeightIn);
        this.wrapped = wrapped;
        this.wrapped.setRepresented(new GuiSlotImpl(this));
    }
}
