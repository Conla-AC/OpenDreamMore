package net.ccbluex.liquidbounce.features.module.modules.combat;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.ArraylistModuleWidthComparator;
import net.ccbluex.liquidbounce.utils.RotationUtils;

public final class KillAura2RotationComparator implements Comparator {
    public static Throwable s;
    public static Throwable R;

    public final int compare(Object value, Object value2) {
        IEntityLivingBase entity = (IEntityLivingBase) value;

        Comparable comparable = Double.valueOf(RotationUtils.the((IEntity) entity));
        entity = (IEntityLivingBase) value2;

        Double d = RotationUtils.the((IEntity) entity);
        return ComparisonsKt__ComparisonsKt.compareValues(comparable, (Comparable) d);
    }

    public static Throwable An(Throwable throwable) {
        if (ArraylistModuleWidthComparator.jn == null) {
            Throwable throwable2;
            ArraylistModuleWidthComparator.rn = throwable2 = throwable;
        }
        return throwable;
    }
}
