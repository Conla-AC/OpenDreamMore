package net.ccbluex.liquidbounce.event;

import net.ccbluex.liquidbounce.utils.render.BufferedImageUtils;

public final class Render2DEvent extends Event {
    private final float partialTicks;

    public final float getPartialTicks() {
        return this.partialTicks;
    }

    public Render2DEvent(float f) {
        this.partialTicks = f;
    }

    public static Throwable zn(Throwable throwable) {
        if (BufferedImageUtils.$n == null) {
            Throwable throwable2;
            BufferedImageUtils.$n = throwable2 = throwable;
        }
        return throwable;
    }
}
