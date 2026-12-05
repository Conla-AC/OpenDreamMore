package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import java.awt.Color;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import net.ccbluex.liquidbounce.features.module.modules.render.HUD;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;

final class TargetHudPrimaryColorSupplier extends Lambda implements Function0 {
    final HUD the;

    public Object invoke() {
        return this.the();
    }

    @NotNull
    public final Color the() {
        Number number = (Number) ((Value) this.the.getRedValue()).get();

        Number number2 = (Number) ((Value) this.the.getGreenValue()).get();

        Number number3 = (Number) ((Value) this.the.getBlueValue()).get();
        return new Color(number.intValue(), number2.intValue(), number3.intValue());
    }

    TargetHudPrimaryColorSupplier(HUD hUD) {
        super(0);
        this.the = hUD;
    }
}
