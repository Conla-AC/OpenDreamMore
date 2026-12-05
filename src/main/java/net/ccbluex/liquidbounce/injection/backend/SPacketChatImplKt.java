package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.network.play.server.ISPacketChat;
import net.minecraft.network.play.server.SPacketChat;
import org.jetbrains.annotations.NotNull;

public final class SPacketChatImplKt {
    @NotNull
    public static final SPacketChat unwrap(@NotNull ISPacketChat $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return (SPacketChat) ((SPacketChatImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final ISPacketChat wrap(@NotNull SPacketChat $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new SPacketChatImpl<SPacketChat>($this$wrap);
    }
}
