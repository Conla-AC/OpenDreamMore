package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketAnimation;
import net.minecraft.network.play.client.CPacketAnimation;
import org.jetbrains.annotations.NotNull;

public final class CPacketAnimationImplKt {
    @NotNull
    public static final CPacketAnimation unwrap(@NotNull ICPacketAnimation $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return (CPacketAnimation) ((CPacketAnimationImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final ICPacketAnimation wrap(@NotNull CPacketAnimation $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new CPacketAnimationImpl<CPacketAnimation>($this$wrap);
    }
}
