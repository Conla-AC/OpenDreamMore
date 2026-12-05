package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketClientStatus;
import net.minecraft.network.play.client.CPacketClientStatus;
import org.jetbrains.annotations.NotNull;

public final class CPacketClientStatusImplKt {
    @NotNull
    public static final CPacketClientStatus unwrap(@NotNull ICPacketClientStatus $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return (CPacketClientStatus) ((CPacketClientStatusImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final ICPacketClientStatus wrap(@NotNull CPacketClientStatus $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new CPacketClientStatusImpl<CPacketClientStatus>($this$wrap);
    }
}
