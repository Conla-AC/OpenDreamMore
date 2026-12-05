package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayerDigging;
import net.minecraft.network.play.client.CPacketPlayerDigging;
import org.jetbrains.annotations.NotNull;

public final class CPacketPlayerDiggingImplKt {
    @NotNull
    public static final CPacketPlayerDigging unwrap(@NotNull ICPacketPlayerDigging $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return (CPacketPlayerDigging) ((CPacketPlayerDiggingImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final ICPacketPlayerDigging wrap(@NotNull CPacketPlayerDigging $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new CPacketPlayerDiggingImpl<CPacketPlayerDigging>($this$wrap);
    }
}
