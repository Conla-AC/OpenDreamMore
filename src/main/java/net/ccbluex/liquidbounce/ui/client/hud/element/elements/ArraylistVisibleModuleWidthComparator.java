package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.modules.combat.KillAuraRotationComparator;
import net.ccbluex.liquidbounce.value.FontValue;
import net.ccbluex.liquidbounce.value.Value;

public final class ArraylistVisibleModuleWidthComparator implements Comparator {
    final Arraylist the;

    public ArraylistVisibleModuleWidthComparator(Arraylist process2) {
        this.the = process2;
    }

    public final int compare(Object value, Object value2) {
        Module module4 = (Module) value;

        FontValue chance2 = Arraylist.as(this.the);

        Module module5 = module4;
        Arraylist process2 = this.the;
        module4 = (Module) value2;
        Comparable comparable = Integer.valueOf(-((IFontRenderer)((Value) chance2).get()).getStringWidth(process2.the(module5)));

        FontValue chance3 = Arraylist.as(this.the);

        Module module6 = module4;
        Arraylist process3 = this.the;
        Integer intValue = -((IFontRenderer)((Value) chance3).get()).getStringWidth(process3.the(module6));
        return ComparisonsKt__ComparisonsKt.compareValues(comparable, (Comparable) intValue);
    }

    public static Throwable Z(Throwable throwable) {
        if (KillAuraRotationComparator.E == null) {
            Throwable throwable2;
            KillAuraRotationComparator.E = throwable2 = throwable;
        }
        return throwable;
    }
}
