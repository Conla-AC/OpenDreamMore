package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.util.IScaledResolution;
import net.minecraft.client.gui.ScaledResolution;
import org.jetbrains.annotations.NotNull;

public final class ScaledResolutionImplKt {
    @NotNull
    public static final ScaledResolution unwrap(@NotNull IScaledResolution $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((ScaledResolutionImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IScaledResolution wrap(@NotNull ScaledResolution $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new ScaledResolutionImpl($this$wrap);
    }
}
