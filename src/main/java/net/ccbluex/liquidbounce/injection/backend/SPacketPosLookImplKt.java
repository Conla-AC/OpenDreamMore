package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.network.play.server.ISPacketPosLook;
import net.minecraft.network.play.server.SPacketPlayerPosLook;
import org.jetbrains.annotations.NotNull;

public final class SPacketPosLookImplKt {
    @NotNull
    public static final SPacketPlayerPosLook unwrap(@NotNull ISPacketPosLook $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return (SPacketPlayerPosLook) ((SPacketPosLookImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final ISPacketPosLook wrap(@NotNull SPacketPlayerPosLook $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new SPacketPosLookImpl<SPacketPlayerPosLook>($this$wrap);
    }
}
