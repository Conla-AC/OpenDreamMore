package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import kotlin.jvm.internal.DefaultConstructorMarker;
import net.ccbluex.liquidbounce.event.ClientShutdownEvent;
import net.ccbluex.liquidbounce.internal.throwable.ExceptionCaptureSlots;

public final class NewEffectsCompanion {
    private NewEffectsCompanion() {}

    public NewEffectsCompanion(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static Throwable p(Throwable throwable) {
        if (ClientShutdownEvent.I != null) {
            Throwable throwable2;
            ExceptionCaptureSlots.K = throwable2 = throwable;
        }
        return throwable;
    }
}
