package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;

final class ArraylistBlurModuleBoundsCallback extends Lambda implements Function0 {
    final Arraylist the;
    final IFontRenderer be;
    final float and;
    final float of;
    final float a;

    public Object invoke() {
        this.the();
        return Unit.INSTANCE;
    }

    public final void the() {
        Iterable iterable = Arraylist.the(this.the);

        int intValue = 0;

        for (Object value : iterable) {
            int intValue2 = intValue;
            intValue++;

            if (intValue2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }

            Module module = (Module) value;

            String text = this.the.the(module);
            int stringWidth = this.be.getStringWidth(text);

            float floatValue = -(stringWidth - module.getSlide()) + (!StringsKt__StringsJVMKt.equals((String) Arraylist.n(this.the).get(), "left", true) ? 2 : 3);

            RenderUtilities.and(
                    this.and,
                    this.of + module.getHigt(),
                    this.and
                            + floatValue
                            + stringWidth
                            + (!StringsKt__StringsJVMKt.equals((String) Arraylist.n(this.the).get(), "right", true)
                                    ? 2
                                    : 3),
                    this.of + module.getHigt() + this.a);
        }
    }

    ArraylistBlurModuleBoundsCallback(
            Arraylist process2,
            IFontRenderer iFontRenderer,
            float f,
            float floatValue,
            float floatValue2) {
        super(0);
        this.the = process2;
        this.be = iFontRenderer;
        this.and = f;
        this.of = floatValue;
        this.a = floatValue2;
    }
}
