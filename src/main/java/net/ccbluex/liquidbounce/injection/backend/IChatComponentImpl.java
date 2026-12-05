package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.util.IChatStyle;
import net.ccbluex.liquidbounce.api.minecraft.util.IIChatComponent;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.Style;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class IChatComponentImpl implements IIChatComponent {
    @NotNull private final ITextComponent wrapped;

    @Override
    @NotNull
    public String getUnformattedText() {
        String text = this.wrapped.func_150260_c();
        Intrinsics.checkExpressionValueIsNotNull(text, "");
        return text;
    }

    @Override
    @NotNull
    public IChatStyle getChatStyle() {
        Style style = this.wrapped.func_150256_b();
        Intrinsics.checkExpressionValueIsNotNull(style, "");

        return new ChatStyleImpl(style);
    }

    @Override
    @NotNull
    public String getFormattedText() {
        String text = this.wrapped.func_150254_d();
        Intrinsics.checkExpressionValueIsNotNull(text, "");
        return text;
    }

    @Override
    public void appendText(@NotNull String text) {
        Intrinsics.checkParameterIsNotNull(text, "");
        this.wrapped.func_150258_a(text);
    }

    @Override
    public void appendSibling(@NotNull IIChatComponent component) {
        Intrinsics.checkParameterIsNotNull(component, "");

        this.wrapped.func_150257_a(((IChatComponentImpl) component).getWrapped());
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof IChatComponentImpl && Intrinsics.areEqual(((IChatComponentImpl) other).wrapped, this.wrapped);
    }

    @NotNull
    public final ITextComponent getWrapped() {
        return this.wrapped;
    }

    public IChatComponentImpl(@NotNull ITextComponent wrapped) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        this.wrapped = wrapped;
    }
}
