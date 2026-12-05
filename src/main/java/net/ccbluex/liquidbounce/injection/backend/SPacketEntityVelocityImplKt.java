package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.network.play.server.ISPacketEntityVelocity;
import net.minecraft.network.play.server.SPacketEntityVelocity;
import org.jetbrains.annotations.NotNull;

public final class SPacketEntityVelocityImplKt {
    @NotNull
    public static final SPacketEntityVelocity unwrap(@NotNull ISPacketEntityVelocity $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return (SPacketEntityVelocity) ((SPacketEntityVelocityImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final ISPacketEntityVelocity wrap(@NotNull SPacketEntityVelocity $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new SPacketEntityVelocityImpl<SPacketEntityVelocity>($this$wrap);
    }
}
