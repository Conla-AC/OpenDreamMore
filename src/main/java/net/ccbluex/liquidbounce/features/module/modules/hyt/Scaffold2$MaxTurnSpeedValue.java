package net.ccbluex.liquidbounce.features.module.modules.hyt;

import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.Value;

public class Scaffold2$MaxTurnSpeedValue extends FloatValue {
    final Scaffold2 the;

    public Scaffold2$MaxTurnSpeedValue(
            Scaffold2 scaffold2, String text, float f, float floatValue, float floatValue2) {
        super(text, f, floatValue, floatValue2);
        this.the = scaffold2;
    }

    protected void the(Float f, Float floatValue) {
        float floatValue2 = ((Number)((Float)((Value) Scaffold2.and(this.the)).get())).floatValue();

        if (floatValue2 > ((Number) floatValue).floatValue()) {
            Float floatValue3 = Float.valueOf(floatValue2);

            ((Value) this).set(floatValue3);
        }

        if (!(((FloatValue) this).and() < ((Number) floatValue).floatValue())) {
            if (!(((FloatValue) this).be() > ((Number) floatValue).floatValue())) return;

            Float floatValue4 = Float.valueOf(((FloatValue) this).be());

            ((Value) this).set(floatValue4);
            return;
        }

        Float floatValue5 = Float.valueOf(((FloatValue) this).and());

        ((Value) this).set(floatValue5);
    }

    @Override
    protected void onChanged(Object value, Object value2) {
        Float f = (Float) value2;

        this.the((Float) value, f);
    }
}
