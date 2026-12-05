package net.ccbluex.liquidbounce.features.module.modules.misc;

import kotlin.jvm.internal.DefaultConstructorMarker;
import net.ccbluex.liquidbounce.features.module.modules.combat.KillAura2RotationComparator;

public final class HandshakeAddressSpooferCompanion {
    private HandshakeAddressSpooferCompanion() {}

    public HandshakeAddressSpooferCompanion(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static Throwable v(Throwable throwable) {
        if (KillAura2RotationComparator.s != null) {
            Throwable throwable2;
            KillAura2RotationComparator.s = throwable2 = throwable;
        }
        return throwable;
    }
}
