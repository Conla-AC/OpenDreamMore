package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.util.IIChatComponent;
import net.minecraft.util.text.ITextComponent;
import org.jetbrains.annotations.NotNull;

public final class IChatComponentImplKt {
    @NotNull
    public static final ITextComponent unwrap(@NotNull IIChatComponent $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((IChatComponentImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IIChatComponent wrap(@NotNull ITextComponent $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new IChatComponentImpl($this$wrap);
    }
}
