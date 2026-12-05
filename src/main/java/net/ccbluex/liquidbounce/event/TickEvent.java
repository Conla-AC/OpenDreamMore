package net.ccbluex.liquidbounce.event;

import net.ccbluex.liquidbounce.utils.player.PlayerInfoUtils;

public final class TickEvent extends Event {
    public static Throwable q(Throwable throwable) {
        if (ClientShutdownEvent.i != null) {
            Throwable throwable2;
            ClientShutdownEvent.i = throwable2 = throwable;
        }
        return throwable;
    }

    public static Throwable d(Throwable throwable) {
        if (ClientShutdownEvent.i != null) {
            Throwable throwable2;
            PlayerInfoUtils.o = throwable2 = throwable;
        }
        return throwable;
    }
}
