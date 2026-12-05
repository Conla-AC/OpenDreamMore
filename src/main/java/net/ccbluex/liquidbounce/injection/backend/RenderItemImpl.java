package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.api.minecraft.client.render.entity.IRenderItem;
import net.ccbluex.liquidbounce.api.minecraft.item.IItemStack;
import net.minecraft.client.renderer.RenderItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class RenderItemImpl implements IRenderItem {
    @NotNull private final RenderItem wrapped;

    @Override
    public float getZLevel() {
        return this.wrapped.field_77023_b;
    }

    @Override
    public void setZLevel(float value2) {
        this.wrapped.field_77023_b = value2;
    }

    @Override
    public void renderItemAndEffectIntoGUI(@NotNull IItemStack stack, int x, int y) {
        Intrinsics.checkParameterIsNotNull(stack, "");

        this.wrapped.func_180450_b(((ItemStackImpl) stack).getWrapped(), x, y);
    }

    @Override
    public void renderItemIntoGUI(@NotNull IItemStack stack, int x, int y) {
        Intrinsics.checkParameterIsNotNull(stack, "");

        this.wrapped.func_175042_a(((ItemStackImpl) stack).getWrapped(), x, y);
    }

    @Override
    public void renderItemOverlays(
            @NotNull IFontRenderer fontRenderer, @NotNull IItemStack stack, int x, int y) {
        Intrinsics.checkParameterIsNotNull(fontRenderer, "");
        Intrinsics.checkParameterIsNotNull(stack, "");

        this.wrapped.func_175030_a(((FontRendererImpl) fontRenderer).getWrapped(), ((ItemStackImpl) stack).getWrapped(), x, y);
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof RenderItemImpl && Intrinsics.areEqual(((RenderItemImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final RenderItem getWrapped() {
        return this.wrapped;
    }

    public RenderItemImpl(@NotNull RenderItem wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
