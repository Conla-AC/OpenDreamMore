package net.ccbluex.liquidbounce.event;

import net.ccbluex.liquidbounce.utils.player.PlayerInfoUtils;
import net.ccbluex.liquidbounce.value.ClickGuiIntegerValue;

public final class UpdateEvent extends Event {
    public UpdateEvent() {
        super();
    }

    public static Throwable k(Throwable throwable) {
        if (PlayerInfoUtils.o == null) {
            Throwable throwable2;
            ClickGuiIntegerValue.A = throwable2 = throwable;
        }
        return throwable;
    }
}
