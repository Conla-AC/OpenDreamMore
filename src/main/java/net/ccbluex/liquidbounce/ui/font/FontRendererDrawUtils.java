package net.ccbluex.liquidbounce.ui.font;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.features.module.modules.combat.KillAura2RotationComparator;
import net.ccbluex.liquidbounce.internal.throwable.ExceptionCaptureSlots;
import net.ccbluex.liquidbounce.ui.client.accounts.TextFieldFocusCycler;
import net.minecraft.client.gui.FontRenderer;
import org.jetbrains.annotations.NotNull;

public final class FontRendererDrawUtils extends Throwable {
    public static final int the(
            @NotNull FontRenderer fontRenderer,
            @NotNull String text,
            float f,
            float floatValue,
            int intValue,
            boolean flag) {
        Intrinsics.checkParameterIsNotNull(fontRenderer, "");
        Intrinsics.checkParameterIsNotNull(text, "");
        return fontRenderer.func_175065_a(text, f - (float) fontRenderer.func_78256_a(text) / 2.0f, floatValue, intValue, flag);
    }

    public static final int the(
            @NotNull FontRenderer fontRenderer,
            @NotNull String text,
            float f,
            float floatValue,
            int intValue) {
        Intrinsics.checkParameterIsNotNull(fontRenderer, "");
        Intrinsics.checkParameterIsNotNull(text, "");
        return fontRenderer.func_175065_a(text, f - (float) fontRenderer.func_78256_a(text) / 2.0f, floatValue, intValue, false);
    }

    public static Throwable U(Throwable throwable) {
        if (ExceptionCaptureSlots.K != null) {
            Throwable throwable2;
            KillAura2RotationComparator.s = throwable2 = throwable;
        }
        return throwable;
    }

    public static Throwable S(Throwable throwable) {
        if (TextFieldFocusCycler.w != null) {
            Throwable throwable2;
            TextFieldFocusCycler.w = throwable2 = throwable;
        }
        return throwable;
    }
}
