package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketUseEntity;
import net.minecraft.network.play.client.CPacketUseEntity;
import org.jetbrains.annotations.NotNull;

public final class CPacketUseEntityImplKt {
    @NotNull
    public static final CPacketUseEntity unwrap(@NotNull ICPacketUseEntity $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return (CPacketUseEntity) ((CPacketUseEntityImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final ICPacketUseEntity wrap(@NotNull CPacketUseEntity $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new CPacketUseEntityImpl<CPacketUseEntity>($this$wrap);
    }
}
