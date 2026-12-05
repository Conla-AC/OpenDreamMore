package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayerTryToUseItem;
import net.minecraft.network.play.client.CPacketPlayerTryUseItem;
import org.jetbrains.annotations.NotNull;

public final class CPacketTryToUseItemKt {
    @NotNull
    public static final CPacketPlayerTryUseItem unwrap(
            @NotNull ICPacketPlayerTryToUseItem $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return (CPacketPlayerTryUseItem) ((CPacketPlayerTryUseItemImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final ICPacketPlayerTryToUseItem wrap(
            @NotNull CPacketPlayerTryUseItem $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new CPacketPlayerTryUseItemImpl<CPacketPlayerTryUseItem>($this$wrap);
    }
}
