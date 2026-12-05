package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketHeldItemChange;
import net.minecraft.network.play.client.CPacketHeldItemChange;
import org.jetbrains.annotations.NotNull;

public final class CPacketHeldItemChangeImplKt {
    @NotNull
    public static final CPacketHeldItemChange unwrap(@NotNull ICPacketHeldItemChange $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return (CPacketHeldItemChange) ((CPacketHeldItemChangeImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final ICPacketHeldItemChange wrap(@NotNull CPacketHeldItemChange $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new CPacketHeldItemChangeImpl<CPacketHeldItemChange>($this$wrap);
    }
}
