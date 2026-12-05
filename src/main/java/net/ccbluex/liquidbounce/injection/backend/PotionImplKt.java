package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.potion.IPotion;
import net.minecraft.potion.Potion;
import org.jetbrains.annotations.NotNull;

public final class PotionImplKt {
    @NotNull
    public static final Potion unwrap(@NotNull IPotion $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((PotionImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IPotion wrap(@NotNull Potion $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new PotionImpl($this$wrap);
    }
}
