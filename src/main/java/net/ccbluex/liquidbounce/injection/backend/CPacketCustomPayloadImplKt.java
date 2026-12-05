package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketCustomPayload;
import net.minecraft.network.play.client.CPacketCustomPayload;
import org.jetbrains.annotations.NotNull;

public final class CPacketCustomPayloadImplKt {
    @NotNull
    public static final CPacketCustomPayload unwrap(@NotNull ICPacketCustomPayload $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return (CPacketCustomPayload) ((CPacketCustomPayloadImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final ICPacketCustomPayload wrap(@NotNull CPacketCustomPayload $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new CPacketCustomPayloadImpl<CPacketCustomPayload>($this$wrap);
    }
}
