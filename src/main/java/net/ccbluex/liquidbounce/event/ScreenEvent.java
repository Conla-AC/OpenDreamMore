package net.ccbluex.liquidbounce.event;

import net.ccbluex.liquidbounce.api.minecraft.client.gui.IGuiScreen;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudAnchorFactory;
import org.jetbrains.annotations.Nullable;

public final class ScreenEvent extends Event {
    @Nullable private final IGuiScreen guiScreen;

    @Nullable
    public final IGuiScreen getGuiScreen() {
        return this.guiScreen;
    }

    public ScreenEvent(@Nullable IGuiScreen iGuiScreen) {
        this.guiScreen = iGuiScreen;
    }

    public static Throwable fn(Throwable throwable) {
        if (HudAnchorFactory.Kn != null) {
            Throwable throwable2;
            HudAnchorFactory.Kn = throwable2 = throwable;
        }
        return throwable;
    }
}
