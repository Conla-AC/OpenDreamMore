package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketKeepAlive;
import net.minecraft.network.play.client.CPacketKeepAlive;
import org.jetbrains.annotations.NotNull;

public final class CPacketKeepAliveImplKt {
    @NotNull
    public static final CPacketKeepAlive unwrap(@NotNull ICPacketKeepAlive $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return (CPacketKeepAlive) ((CPacketKeepAliveImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final ICPacketKeepAlive wrap(@NotNull CPacketKeepAlive $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new CPacketKeepAliveImpl<CPacketKeepAlive>($this$wrap);
    }
}
