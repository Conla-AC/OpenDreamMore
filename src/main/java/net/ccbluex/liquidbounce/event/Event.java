package net.ccbluex.liquidbounce.event;

public class Event {
    public static Throwable m;

    public static Throwable l(Throwable throwable) {
        if (PushOutEvent.c == null) {
            Throwable throwable2;
            PushOutEvent.c = throwable2 = throwable;
        }
        return throwable;
    }
}
