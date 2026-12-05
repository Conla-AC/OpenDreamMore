package net.ccbluex.liquidbounce.utils.render;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import net.minecraft.client.renderer.GlStateManager;

public final class BlendedRoundedRectangleCallback extends Lambda implements Function0 {
    final float the;
    final float be;
    final float and;
    final float of;
    final float a;

    public Object invoke() {
        this.the();
        return Unit.INSTANCE;
    }

    public final void the() {
        GlStateManager.func_179147_l();
        GlStateManager.func_179090_x();
        GlStateManager.func_179120_a(770, 771, 1, 0);

        RenderUtilities.the(this.the, this.be, this.and, this.of, this.a);
        GlStateManager.func_179098_w();
        GlStateManager.func_179084_k();
    }

    public BlendedRoundedRectangleCallback(
            float f, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
        super(0);
        this.the = f;
        this.be = floatValue;
        this.and = floatValue2;
        this.of = floatValue3;
        this.a = floatValue4;
    }
}
