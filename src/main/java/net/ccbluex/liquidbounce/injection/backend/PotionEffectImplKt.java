package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.potion.IPotionEffect;
import net.minecraft.potion.PotionEffect;
import org.jetbrains.annotations.NotNull;

public final class PotionEffectImplKt {
    @NotNull
    public static final PotionEffect unwrap(@NotNull IPotionEffect $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((PotionEffectImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IPotionEffect wrap(@NotNull PotionEffect $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new PotionEffectImpl($this$wrap);
    }
}
