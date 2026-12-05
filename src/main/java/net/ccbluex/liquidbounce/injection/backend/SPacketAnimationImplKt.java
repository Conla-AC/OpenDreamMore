package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.network.play.server.ISPacketAnimation;
import net.minecraft.network.play.server.SPacketAnimation;
import org.jetbrains.annotations.NotNull;

public final class SPacketAnimationImplKt {
    @NotNull
    public static final SPacketAnimation unwrap(@NotNull ISPacketAnimation $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return (SPacketAnimation) ((SPacketAnimationImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final ISPacketAnimation wrap(@NotNull SPacketAnimation $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new SPacketAnimationImpl<SPacketAnimation>($this$wrap);
    }
}
