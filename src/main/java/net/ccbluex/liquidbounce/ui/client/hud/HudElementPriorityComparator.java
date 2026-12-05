package net.ccbluex.liquidbounce.ui.client.hud;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import net.ccbluex.liquidbounce.ui.client.accounts.TextFieldFocusCycler;
import net.ccbluex.liquidbounce.ui.client.hud.element.AbstractHudElement;

public final class HudElementPriorityComparator implements Comparator {
    public final int compare(Object value, Object value2) {
        AbstractHudElement able2 = (AbstractHudElement) value;

        AbstractHudElement able3 = able2;
        able2 = (AbstractHudElement) value2;
        Comparable comparable = Integer.valueOf(-able3.the().a());

        Integer intValue = -able2.the().a();
        return ComparisonsKt__ComparisonsKt.compareValues(comparable, (Comparable) intValue);
    }

    public static Throwable y(Throwable throwable) {
        if (TextFieldFocusCycler.w != null) {
            Throwable throwable2;
            TextFieldFocusCycler.w = throwable2 = throwable;
        }
        return throwable;
    }
}
