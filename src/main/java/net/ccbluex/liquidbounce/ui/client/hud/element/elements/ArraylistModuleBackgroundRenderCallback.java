package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.ui.client.hud.element.AbstractHudElement;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.value.Value;
import org.lwjgl.opengl.GL11;

final class ArraylistModuleBackgroundRenderCallback extends Lambda implements Function0 {
    final Arraylist the;
    final float be;

    public Object invoke() {
        this.the();
        return Unit.INSTANCE;
    }

    /*
     * Handled impossible loop by adding 'first' condition
     * Enabled aggressive block sorting
     */
    public final void the() {
        if (((Boolean) ((Value) Arraylist.not(this.the)).get()).booleanValue()) return;
        GL11.glPushMatrix();

        Arraylist process2 = this.the;

        Arraylist process3 = this.the;
        GL11.glTranslated(((AbstractHudElement) process2).of(), ((AbstractHudElement) process3).a(), 0.0);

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

            RenderUtilities.and(
                    -module2.getSlide()
                            - 2.0F
                            - (float)
                                    (StringsKt__StringsJVMKt.equals((String)((Value) Arraylist.he(this.the)).get(), "right", true)
                                            ? 3
                                            : 2),
                    module2.getHigt(),
                    !StringsKt__StringsJVMKt.equals((String)((Value) Arraylist.he(this.the)).get(), "right", true)
                            ? 0.0f
                            : (-1.0F),
                    module2.getHigt() + this.be);
        }
        GL11.glPopMatrix();
    }

    ArraylistModuleBackgroundRenderCallback(Arraylist process2, float f) {
        super(0);
        this.the = process2;
        this.be = f;
    }
}
