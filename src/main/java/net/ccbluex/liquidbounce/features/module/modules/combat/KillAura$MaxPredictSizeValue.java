package net.ccbluex.liquidbounce.features.module.modules.combat;

import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.Value;

public final class KillAura$MaxPredictSizeValue extends FloatValue {
    final KillAura the;

    protected void the(float f, float floatValue) {
        float floatValue2 = ((Number) ((Value) KillAura.a(this.the)).get()).floatValue();
        if (floatValue2 > floatValue) {
            Float floatValue3 = Float.valueOf(floatValue2);

            ((Value) this).set(floatValue3);
        }
    }

    @Override
    public void onChanged(Object value, Object value2) {
        Number number = (Number) value;

        float f = ((Number) value2).floatValue();

        this.the(number.floatValue(), f);
    }

    public KillAura$MaxPredictSizeValue(
            KillAura killAura, String text, float f, float floatValue, float floatValue2) {
        super(text, f, floatValue, floatValue2);
        this.the = killAura;
    }
}
