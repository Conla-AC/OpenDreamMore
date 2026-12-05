package net.ccbluex.liquidbounce.internal.throwable;

import net.ccbluex.liquidbounce.event.PushOutEvent;
import net.ccbluex.liquidbounce.features.module.modules.combat.KillAura2RotationComparator;

public class FontRendererThrowableCapture extends Throwable {
    public static Throwable t(Throwable throwable) {
        if (ExceptionCaptureSlots.n != null) {
            Throwable throwable2;
            PushOutEvent.c = throwable2 = throwable;
        }
        return throwable;
    }

    public static Throwable g(Throwable throwable) {
        if (KillAura2RotationComparator.s != null) {
            Throwable throwable2;
            KillAura2RotationComparator.s = throwable2 = throwable;
        }
        return throwable;
    }
}
