package net.ccbluex.liquidbounce.event;

public final class ClientShutdownEvent extends Event {
    public static Throwable i;
    public static Throwable I;

    public static Throwable u(Throwable throwable) {
        if (PushOutEvent.c != null) {
            Throwable throwable2;
            PushOutEvent.c = throwable2 = throwable;
        }
        return throwable;
    }

    public static Throwable x(Throwable throwable) {
        if (PushOutEvent.c == null) {
            Throwable throwable2;
            i = throwable2 = throwable;
        }
        return throwable;
    }
}
