package net.ccbluex.liquidbounce.event;

import net.ccbluex.liquidbounce.utils.player.PlayerInfoUtils;

public final class SessionEvent extends Event {
    public static Throwable b(Throwable throwable) {
        if (PushOutEvent.c == null) {
            Throwable throwable2;
            PushOutEvent.c = throwable2 = throwable;
        }
        return throwable;
    }

    public static Throwable j(Throwable throwable) {
        if (PlayerInfoUtils.o == null) {
            Throwable throwable2;
            PlayerInfoUtils.o = throwable2 = throwable;
        }
        return throwable;
    }
}
