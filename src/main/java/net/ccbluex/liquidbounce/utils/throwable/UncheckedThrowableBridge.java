package net.ccbluex.liquidbounce.utils.throwable;

import net.ccbluex.liquidbounce.features.module.modules.combat.KillAura2AgeComparator;
import net.ccbluex.liquidbounce.features.module.modules.combat.KillAuraRotationComparator;
import net.ccbluex.liquidbounce.utils.Throwables;

public final class UncheckedThrowableBridge extends Throwable {
    public static RuntimeException the(Throwable throwable) {
        return (RuntimeException) UncheckedThrowableBridge.be(throwable);
    }

    private static Throwable be(Throwable throwable) {
        if (throwable == null) {
            throw (RuntimeException) null;
        }
        throw Throwables.rethrow(throwable);
    }

    private UncheckedThrowableBridge() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static Throwable nn(Throwable throwable) {
        if (KillAuraRotationComparator.E == null) {
            Throwable throwable2;
            KillAura2AgeComparator.en = throwable2 = throwable;
        }
        return throwable;
    }
}
