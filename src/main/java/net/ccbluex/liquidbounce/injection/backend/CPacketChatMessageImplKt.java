package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketChatMessage;
import net.minecraft.network.play.client.CPacketChatMessage;
import org.jetbrains.annotations.NotNull;

public final class CPacketChatMessageImplKt {
    @NotNull
    public static final CPacketChatMessage unwrap(@NotNull ICPacketChatMessage $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return (CPacketChatMessage) ((CPacketChatMessageImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final ICPacketChatMessage wrap(@NotNull CPacketChatMessage $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new CPacketChatMessageImpl<CPacketChatMessage>($this$wrap);
    }
}
