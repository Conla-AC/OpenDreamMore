package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.util.IChatStyle;
import net.minecraft.util.text.Style;
import org.jetbrains.annotations.NotNull;

public final class ChatStyleImplKt {
    @NotNull
    public static final Style unwrap(@NotNull IChatStyle $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((ChatStyleImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IChatStyle wrap(@NotNull Style $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new ChatStyleImpl($this$wrap);
    }
}
