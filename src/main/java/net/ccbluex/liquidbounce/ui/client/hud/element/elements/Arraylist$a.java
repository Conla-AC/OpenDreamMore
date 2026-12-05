package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.value.ListValue;
import org.lwjgl.opengl.GL11;

final class Arraylist$a extends Lambda implements Function0 {
    final Arraylist the;
    final IFontRenderer be;
    final float and;

    public Object invoke() {
        this.the();
        return Unit.INSTANCE;
    }

    public final void the() {
        int intValue = ((Boolean) Arraylist.not(this.the).get()).booleanValue() ? 1 : 0;
        if (intValue != 0) {
            return;
        }

        GL11.glPushMatrix();

        GL11.glTranslated(this.the.of(), this.the.a(), 0.0);
        Iterable iterable = Arraylist.the(this.the);

        int intValue2 = 0;

        for (Object value : iterable) {
            intValue = intValue2;
            intValue2++;

            if (intValue < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }

            Module module = (Module) value;

            String text = this.the.the(module);
            int stringWidth = this.be.getStringWidth(text);
            float floatValue = -(stringWidth - module.getSlide());
            ListValue listValue = Arraylist.n(this.the);
            int intValue3;
            if (StringsKt__StringsJVMKt.equals((String) listValue.get(), "left", true)) {
                intValue3 = 3;
            } else {

                intValue3 = 2;
            }

            float floatValue2 = floatValue + intValue3;
            float higt = module.getHigt();
            float floatValue3 = floatValue2 + stringWidth;
            ListValue listValue2 = Arraylist.n(this.the);
            byte byteValue;
            if (StringsKt__StringsJVMKt.equals((String) listValue2.get(), "right", true)) {

                byteValue = 3;
            } else {
                byteValue = 2;
            }

            RenderUtilities.and(0.0F, higt, floatValue3 + byteValue, module.getHigt() + this.and);
        }

        GL11.glPopMatrix();
    }

    Arraylist$a(Arraylist process2, IFontRenderer iFontRenderer, float f) {
        super(0);
        this.the = process2;
        this.be = iFontRenderer;
        this.and = f;
    }
}
