package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayer;
import net.minecraft.network.play.client.CPacketPlayer;
import org.jetbrains.annotations.NotNull;

public final class CPacketPlayerImplKt {
    @NotNull
    public static final CPacketPlayer unwrap(@NotNull ICPacketPlayer $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return (CPacketPlayer) ((CPacketPlayerImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final ICPacketPlayer wrap(@NotNull CPacketPlayer $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new CPacketPlayerImpl<CPacketPlayer>($this$wrap);
    }
}
