package net.ccbluex.liquidbounce.injection.backend;

import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.api.util.IWrappedFontRenderer;
import net.ccbluex.liquidbounce.injection.backend.utils.FontRendererWrapper;
import net.ccbluex.liquidbounce.ui.font.LegacyFontRenderer;
import net.minecraft.client.gui.FontRenderer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FontRendererImpl implements IFontRenderer {
    @NotNull private final FontRenderer wrapped;

    @Override
    public int getFontHeight() {
        return this.wrapped.field_78288_b;
    }

    @Override
    public int getStringWidth(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "");
        return this.wrapped.func_78256_a(str);
    }

    @Override
    public int drawString(@NotNull String str, int x, int y, int color) {
        Intrinsics.checkParameterIsNotNull(str, "");
        return this.wrapped.func_78276_b(str, x, y, color);
    }

    @Override
    public int drawString(@NotNull String str, float x, float y, int color) {
        Intrinsics.checkParameterIsNotNull(str, "");
        return this.wrapped.func_78276_b(str, (int) x, (int) y, color);
    }

    @Override
    public int drawString(@NotNull String str, float x, float y, int color, boolean shadow) {
        Intrinsics.checkParameterIsNotNull(str, "");
        return this.wrapped.func_175065_a(str, x, y, color, shadow);
    }

    @Override
    public int drawCenteredString(@NotNull String text, float x, float y, int color) {
        Intrinsics.checkParameterIsNotNull(text, "");
        return this.drawString(text, x - (float) this.getStringWidth(text) / 2.0f, y, color);
    }

    @Override
    public int drawCenteredString(
            @NotNull String text, float x, float y, int color, boolean shadow) {
        Intrinsics.checkParameterIsNotNull(text, "");
        return this.drawString(text, x - (float) this.getStringWidth(text) / 2.0f, y, color, shadow);
    }

    @Override
    public int drawCenteredStringWithShadow(@NotNull String text, float x, float y, int color) {
        Intrinsics.checkParameterIsNotNull(text, "");
        return this.drawCenteredString(text, x, y, color, true);
    }

    @Override
    public int drawStringWithShadow(@NotNull String text, int x, int y, int color) {
        Intrinsics.checkParameterIsNotNull(text, "");
        return this.wrapped.func_175063_a(text, x, y, color);
    }

    @Override
    public int drawStringWithShadow(@NotNull String text, float x, float y, int color) {
        Intrinsics.checkParameterIsNotNull(text, "");
        return this.wrapped.func_175063_a(text, x, y, color);
    }

    @Override
    public boolean isGameFontRenderer() {
        return this.wrapped instanceof FontRendererWrapper;
    }

    @Override
    @NotNull
    public LegacyFontRenderer getGameFontRenderer() {
        FontRenderer fontRenderer = this.wrapped;
        if (fontRenderer == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.injection.backend.utils.FontRendererWrapper");
        }
        IWrappedFontRenderer iWrappedFontRenderer = ((FontRendererWrapper) fontRenderer).getWrapped();
        if (iWrappedFontRenderer == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.ui.font.GameFontRenderer");
        }
        return (LegacyFontRenderer) iWrappedFontRenderer;
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof FontRendererImpl && Intrinsics.areEqual(((FontRendererImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final FontRenderer getWrapped() {
        return this.wrapped;
    }

    public FontRendererImpl(@NotNull FontRenderer wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }

    @Override
    public int getCharWidth(char character) {
        return IFontRenderer.DefaultImpls.getCharWidth(this, character);
    }
}
