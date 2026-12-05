package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.network.play.server.ISPacketResourcePackSend;
import net.minecraft.network.play.server.SPacketResourcePackSend;
import org.jetbrains.annotations.NotNull;

public final class SPacketResourcePackSendImplKt {
    @NotNull
    public static final SPacketResourcePackSend unwrap(
            @NotNull ISPacketResourcePackSend $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return (SPacketResourcePackSend) ((SPacketResourcePackSendImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final ISPacketResourcePackSend wrap(@NotNull SPacketResourcePackSend $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new SPacketResourcePackSendImpl<SPacketResourcePackSend>($this$wrap);
    }
}
