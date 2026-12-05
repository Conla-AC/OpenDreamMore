package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;

final class ArraylistBlurBackgroundCallback extends Lambda implements Function0 {
    final Arraylist the;
    final float be;
    final float and;
    final float of;

    public Object invoke() {
        this.the();
        return Unit.INSTANCE;
    }

    public final void the() {
        Iterable iterable = Arraylist.the(this.the);

        int intValue = 0;
        Iterator iterator2 = iterable.iterator();
        while (iterator2.hasNext()) {
            Object t = iterator2.next();
            int intValue2 = intValue;
            intValue++;

            if (intValue2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }

            Module module2 = (Module) t;

            float f = -module2.getSlide() - 2.0F;

            ListValue listValue = Arraylist.he(this.the);

            float floatValue = !StringsKt__StringsJVMKt.equals((String)((Value) Arraylist.he(this.the)).get(), "right", true) ? 0.0f : (-1.0F);

            RenderUtilities.and(
                    this.be
                            + f
                            - (float)
                                    (!StringsKt__StringsJVMKt.equals((String)((Value) listValue).get(), "right", true)
                                            ? 2
                                            : 3),
                    this.and + module2.getHigt(),
                    this.be + floatValue,
                    this.and + module2.getHigt() + this.of);
        }
        return;
    }

    ArraylistBlurBackgroundCallback(
            Arraylist process2, float f, float floatValue, float floatValue2) {
        super(0);
        this.the = process2;
        this.be = f;
        this.and = floatValue;
        this.of = floatValue2;
    }
}
