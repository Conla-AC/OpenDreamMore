package net.ccbluex.liquidbounce.injection.backend;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.network.IPacketBuffer;
import net.minecraft.network.PacketBuffer;
import org.jetbrains.annotations.NotNull;

public final class PacketBufferImplKt {
    @NotNull
    public static final PacketBuffer unwrap(@NotNull IPacketBuffer $this$unwrap) {
        Intrinsics.checkParameterIsNotNull($this$unwrap, "");
        return ((PacketBufferImpl) $this$unwrap).getWrapped();
    }

    @NotNull
    public static final IPacketBuffer wrap(@NotNull PacketBuffer $this$wrap) {
        Intrinsics.checkParameterIsNotNull($this$wrap, "");
        return new PacketBufferImpl($this$wrap);
    }
}
