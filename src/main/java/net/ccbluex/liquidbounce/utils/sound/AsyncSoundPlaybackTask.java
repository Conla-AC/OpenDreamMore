package net.ccbluex.liquidbounce.utils.sound;

import net.ccbluex.liquidbounce.ui.client.hud.element.HudAnchorFactory;

public final class AsyncSoundPlaybackTask implements Runnable {
    final AsyncSoundPlayer the;
    public static Throwable In;

    @Override
    public final void run() {
        this.the.be();
    }

    AsyncSoundPlaybackTask(AsyncSoundPlayer building2) {
        this.the = building2;
    }

    public static Throwable pn(Throwable throwable) {
        if (In != null) {
            Throwable throwable2;
            HudAnchorFactory.Kn = throwable2 = throwable;
        }
        return throwable;
    }
}
