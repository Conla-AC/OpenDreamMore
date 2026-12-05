package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayerBlockPlacement;
import net.minecraft.network.play.client.CPacketPlayerTryUseItemOnBlock;
import org.jetbrains.annotations.NotNull;

public final class CPacketPlayerBlockPlacementImplKt {
    @NotNull
    public static final CPacketPlayerTryUseItemOnBlock unwrap(
            @NotNull ICPacketPlayerBlockPlacement $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return (CPacketPlayerTryUseItemOnBlock)((CPacketPlayerBlockPlacementImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final ICPacketPlayerBlockPlacement wrap(
            @NotNull CPacketPlayerTryUseItemOnBlock $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new CPacketPlayerBlockPlacementImpl<CPacketPlayerTryUseItemOnBlock>($this$wrap);
    }
}
