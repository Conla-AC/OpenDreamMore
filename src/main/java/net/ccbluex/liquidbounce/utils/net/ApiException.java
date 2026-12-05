package net.ccbluex.liquidbounce.utils.net;

import net.ccbluex.liquidbounce.event.Event;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.ArraylistModuleWidthComparator;
import net.ccbluex.liquidbounce.utils.render.BufferedImageUtils;
import net.ccbluex.liquidbounce.value.ClickGuiIntegerValue;

public class ApiException extends RuntimeException {
    public ApiException(String text, String text2) {
        super(String.format("[%s]: %s", text, text2));
    }

    public static Throwable r(Throwable throwable) {
        if (ClickGuiIntegerValue.A == null) {
            Throwable throwable2;
            Event.m = throwable2 = throwable;
        }
        return throwable;
    }

    public static Throwable on(Throwable throwable) {
        if (BufferedImageUtils.dn != null) {
            Throwable throwable2;
            ArraylistModuleWidthComparator.jn = throwable2 = throwable;
        }
        return throwable;
    }
}
