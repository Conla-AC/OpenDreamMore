package net.ccbluex.liquidbounce.event;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.ui.animation.QuadraticEaseOut;
import org.jetbrains.annotations.NotNull;

public final class PacketEvent extends CancellableEvent {
    @NotNull private final IPacket packet;
    public static Throwable _n;

    @NotNull
    public final IPacket getPacket() {
        return this.packet;
    }

    public PacketEvent(@NotNull IPacket iPacket) {
        Intrinsics.checkParameterIsNotNull(iPacket, "");
        this.packet = iPacket;
    }

    public static Throwable wn(Throwable throwable) {
        if (QuadraticEaseOut.hn != null) {
            Throwable throwable2;
            BlurEvent.yn = throwable2 = throwable;
        }
        return throwable;
    }
}
