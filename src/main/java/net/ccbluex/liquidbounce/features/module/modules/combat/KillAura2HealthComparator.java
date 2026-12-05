package net.ccbluex.liquidbounce.features.module.modules.combat;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.utils.CrossVersionUtilsKt;
import net.ccbluex.liquidbounce.utils.ModuleUtils;

public final class KillAura2HealthComparator implements Comparator {
    public final int compare(Object value, Object value2) {
        IEntityLivingBase entity = (IEntityLivingBase) value;

        Comparable comparable = Float.valueOf(entity.getHealth());
        entity = (IEntityLivingBase) value2;

        return ComparisonsKt__ComparisonsKt.compareValues(comparable, (Comparable) Float.valueOf(entity.getHealth()));
    }

    public static Throwable V(Throwable throwable) {
        if (CrossVersionUtilsKt.W == null) {
            Throwable throwable2;
            ModuleUtils.G = throwable2 = throwable;
        }
        return throwable;
    }
}
