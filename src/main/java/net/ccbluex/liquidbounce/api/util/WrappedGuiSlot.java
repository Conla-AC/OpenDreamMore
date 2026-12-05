package net.ccbluex.liquidbounce.api.util;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.IMinecraft;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiSlot;
import net.ccbluex.liquidbounce.injection.backend.WrapperImpl;
import org.jetbrains.annotations.NotNull;

public abstract class WrappedGuiSlot {
    @NotNull public IGuiSlot represented;

    private IMinecraft deferredMinecraft;
    private int deferredWidth;
    private int deferredHeight;
    private int deferredTop;
    private int deferredBottom;
    private int deferredSlotHeight;

    @NotNull
    public final IGuiSlot getRepresented() {
        IGuiSlot iGuiSlot = this.represented;
        if (iGuiSlot == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        }
        return iGuiSlot;
    }

    public final void setRepresented(@NotNull IGuiSlot iGuiSlot) {
        Intrinsics.checkParameterIsNotNull(iGuiSlot, "");
        this.represented = iGuiSlot;
    }

    public abstract void drawSlot(
            int intValue,
            int intValue2,
            int intValue3,
            int intValue4,
            int intValue5,
            int intValue6);

    public abstract void drawBackground();

    public abstract void elementClicked(int intValue, boolean flag, int intValue2, int intValue3);

    public abstract int getSize();

    public abstract boolean isSelected(int intValue);

    public WrappedGuiSlot(
            @NotNull IMinecraft mc, int width, int height, int top, int bottom, int slotHeight) {
        Intrinsics.checkParameterIsNotNull(mc, "");
        WrapperImpl.INSTANCE.getClassProvider().wrapGuiSlot(this, mc, width, height, top, bottom, slotHeight);
    }

    protected WrappedGuiSlot(
            @NotNull IMinecraft mc,
            int width,
            int height,
            int top,
            int bottom,
            int slotHeight,
            boolean deferWrap) {
        Intrinsics.checkParameterIsNotNull(mc, "");
        if (deferWrap) {
            this.deferredMinecraft = mc;
            this.deferredWidth = width;
            this.deferredHeight = height;
            this.deferredTop = top;
            this.deferredBottom = bottom;
            this.deferredSlotHeight = slotHeight;
        } else {
            WrapperImpl.INSTANCE.getClassProvider().wrapGuiSlot(this, mc, width, height, top, bottom, slotHeight);
        }
    }

    protected final void completeDeferredWrap() {
        WrapperImpl.INSTANCE.getClassProvider().wrapGuiSlot(
                        this,
                        this.deferredMinecraft,
                        this.deferredWidth,
                        this.deferredHeight,
                        this.deferredTop,
                        this.deferredBottom,
                        this.deferredSlotHeight);
        this.deferredMinecraft = null;
    }
}
