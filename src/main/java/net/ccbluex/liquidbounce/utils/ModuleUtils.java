package net.ccbluex.liquidbounce.utils;

import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.event.BlurEvent;
import net.ccbluex.liquidbounce.event.WorldEvent;
import net.ccbluex.liquidbounce.features.command.commands.CommandNameComparator;
import net.ccbluex.liquidbounce.features.module.modules.combat.KillAuraRotationComparator;

public class ModuleUtils {
    public static Throwable O;
    public static Throwable G;

    @SafeVarargs
    public static void the(Class... classArray) {
        int length = classArray.length;
        int index = 0;
        for (; (index < length); ++index) {
            Class type = classArray[index];

            LiquidBounce.moduleManager.requireModule(type).setState(false);
        }
        return;
    }

    public static Throwable captureCommandComparatorThrowable(Throwable throwable) {
        if (O == null) {
            Throwable throwable2;
            CommandNameComparator.L = throwable2 = throwable;
        }
        return throwable;
    }

    public static Throwable J(Throwable throwable) {
        if (G == null) {
            Throwable throwable2;
            KillAuraRotationComparator.E = throwable2 = throwable;
        }
        return throwable;
    }

    public static Throwable Sn(Throwable throwable) {
        if (BlurEvent.yn != null) {
            Throwable throwable2;
            WorldEvent.Pn = throwable2 = throwable;
        }
        return throwable;
    }
}
