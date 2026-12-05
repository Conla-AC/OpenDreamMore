package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import kotlin.jvm.internal.DefaultConstructorMarker;
import net.ccbluex.liquidbounce.features.module.modules.combat.KillAura2AgeComparator;
import net.ccbluex.liquidbounce.features.module.modules.combat.KillAura2RotationComparator;

public final class EffectsCompanion {
    private EffectsCompanion() {}

    public EffectsCompanion(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static Throwable z(Throwable throwable) {
        if (KillAura2RotationComparator.R == null) {
            Throwable throwable2;
            KillAura2AgeComparator.C = throwable2 = throwable;
        }
        return throwable;
    }
}
