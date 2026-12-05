package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.event.IClickEvent;
import net.minecraft.util.text.event.ClickEvent;
import org.jetbrains.annotations.NotNull;

public final class ClickEventImplKt {
    @NotNull
    public static final ClickEvent unwrap(@NotNull IClickEvent $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((ClickEventImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IClickEvent wrap(@NotNull ClickEvent $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new ClickEventImpl($this$wrap);
    }
}
