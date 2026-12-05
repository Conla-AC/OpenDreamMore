package net.ccbluex.liquidbounce.features.module.modules.combat;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.ArraylistModuleWidthComparator;
import net.ccbluex.liquidbounce.utils.entity.EntityUtils;

public final class KillAuraDistanceComparator implements Comparator {
    final IEntityPlayerSP the;

    public KillAuraDistanceComparator(IEntityPlayerSP iEntityPlayerSP) {
        this.the = iEntityPlayerSP;
    }

    public final int compare(Object value, Object value2) {
        IEntityLivingBase entity = (IEntityLivingBase) value;

        Comparable comparable = Double.valueOf(EntityUtils.the((IEntity) this.the, entity));
        entity = (IEntityLivingBase) value2;

        Double d = EntityUtils.the((IEntity) this.the, entity);
        return ComparisonsKt__ComparisonsKt.compareValues(comparable, (Comparable) d);
    }

    public static Throwable an(Throwable throwable) {
        if (ArraylistModuleWidthComparator.jn == null) {
            Throwable throwable2;
            ArraylistModuleWidthComparator.jn = throwable2 = throwable;
        }
        return throwable;
    }
}
