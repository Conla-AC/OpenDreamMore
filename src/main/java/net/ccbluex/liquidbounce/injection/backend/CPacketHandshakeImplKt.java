package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.network.handshake.client.ICPacketHandshake;
import net.minecraft.network.handshake.client.C00Handshake;
import org.jetbrains.annotations.NotNull;

public final class CPacketHandshakeImplKt {
    @NotNull
    public static final C00Handshake unwrap(@NotNull ICPacketHandshake $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return (C00Handshake) ((CPacketHandshakeImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final ICPacketHandshake wrap(@NotNull C00Handshake $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new CPacketHandshakeImpl<C00Handshake>($this$wrap);
    }
}
