package net.ccbluex.liquidbounce.event;

import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudAnchorFactory;
import net.ccbluex.liquidbounce.utils.render.BufferedImageUtils;
import org.jetbrains.annotations.Nullable;

public final class WorldEvent extends Event {
    @Nullable private final IWorldClient worldClient;
    public static Throwable Pn;

    @Nullable
    public final IWorldClient getWorldClient() {
        return this.worldClient;
    }

    public WorldEvent(@Nullable IWorldClient iWorldClient) {
        this.worldClient = iWorldClient;
    }

    public static Throwable gn(Throwable throwable) {
        if (HudAnchorFactory.Kn != null) {
            Throwable throwable2;
            HudAnchorFactory.Kn = throwable2 = throwable;
        }
        return throwable;
    }

    public static Throwable Cn(Throwable throwable) {
        if (BufferedImageUtils.$n == null) {
            Throwable throwable2;
            BufferedImageUtils.$n = throwable2 = throwable;
        }
        return throwable;
    }
}
