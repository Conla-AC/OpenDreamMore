package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.minecraft.network.Packet;
import org.jetbrains.annotations.NotNull;

public final class PacketImplKt {
    @NotNull
    public static final Packet<?> unwrap(@NotNull IPacket $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((PacketImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IPacket wrap(@NotNull Packet<?> $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new PacketImpl($this$wrap);
    }
}
