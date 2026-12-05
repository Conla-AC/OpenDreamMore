package net.ccbluex.liquidbounce.features.module.modules.combat;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;

public final class KillAura2AgeComparator implements Comparator {
    public static Throwable C;
    public static Throwable en;

    public final int compare(Object value, Object value2) {
        IEntityLivingBase entity = (IEntityLivingBase) value;

        Comparable comparable = Integer.valueOf(-entity.getTicksExisted());
        entity = (IEntityLivingBase) value2;

        Integer intValue = -entity.getTicksExisted();
        return ComparisonsKt__ComparisonsKt.compareValues(comparable, (Comparable) intValue);
    }

    public static Throwable $(Throwable throwable) {
        if (KillAura2RotationComparator.R == null) {
            Throwable throwable2;
            KillAura2RotationComparator.R = throwable2 = throwable;
        }
        return throwable;
    }
}
