package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.minecraft.client.gui.FontRenderer;
import org.jetbrains.annotations.NotNull;

public final class FontRendererImplKt {
    @NotNull
    public static final FontRenderer unwrap(@NotNull IFontRenderer $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((FontRendererImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IFontRenderer wrap(@NotNull FontRenderer $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new FontRendererImpl($this$wrap);
    }
}
