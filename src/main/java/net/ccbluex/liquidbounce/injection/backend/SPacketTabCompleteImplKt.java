package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.network.play.server.ISPacketTabComplete;
import net.minecraft.network.play.server.SPacketTabComplete;
import org.jetbrains.annotations.NotNull;

public final class SPacketTabCompleteImplKt {
    @NotNull
    public static final SPacketTabComplete unwrap(@NotNull ISPacketTabComplete $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return (SPacketTabComplete) ((SPacketTabCompleteImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final ISPacketTabComplete wrap(@NotNull SPacketTabComplete $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new SPacketTabCompleteImpl<SPacketTabComplete>($this$wrap);
    }
}
