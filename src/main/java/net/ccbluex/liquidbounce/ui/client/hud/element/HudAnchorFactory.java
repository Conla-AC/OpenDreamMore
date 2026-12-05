package net.ccbluex.liquidbounce.ui.client.hud.element;

import kotlin.jvm.internal.DefaultConstructorMarker;
import net.ccbluex.liquidbounce.features.module.modules.combat.KillAuraRotationComparator;
import org.jetbrains.annotations.NotNull;

public final class HudAnchorFactory {
    public static Throwable Kn;

    @NotNull
    public final HudAnchor the() {
        return new HudAnchor(HudHorizontalAnchor.LEFT, HudVerticalAnchor.UP);
    }

    private HudAnchorFactory() {}

    public HudAnchorFactory(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static Throwable Y(Throwable throwable) {
        if (KillAuraRotationComparator.E == null) {
            Throwable throwable2;
            KillAuraRotationComparator.E = throwable2 = throwable;
        }
        return throwable;
    }
}
