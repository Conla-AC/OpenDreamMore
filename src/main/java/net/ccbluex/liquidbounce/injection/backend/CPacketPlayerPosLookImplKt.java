package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayerPosLook;
import net.minecraft.network.play.client.CPacketPlayer;
import org.jetbrains.annotations.NotNull;

public final class CPacketPlayerPosLookImplKt {
    @NotNull
    public static final CPacketPlayer.PositionRotation unwrap(
            @NotNull ICPacketPlayerPosLook $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return (CPacketPlayer.PositionRotation)((CPacketPlayerPosLookImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final ICPacketPlayerPosLook wrap(
            @NotNull CPacketPlayer.PositionRotation $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new CPacketPlayerPosLookImpl<CPacketPlayer.PositionRotation>($this$wrap);
    }
}
