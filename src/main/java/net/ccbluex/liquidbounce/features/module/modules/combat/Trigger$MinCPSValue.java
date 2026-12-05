package net.ccbluex.liquidbounce.features.module.modules.combat;

import net.ccbluex.liquidbounce.utils.timer.DualClockTimer;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.Value;

public final class Trigger$MinCPSValue extends IntegerValue {
    final Trigger the;

    protected void the(int intValue, int intValue2) {
        int intValue3 = ((Number) ((Value) Trigger.and(this.the)).get()).intValue();
        if (intValue3 < intValue2) {
            Integer intValue4 = intValue3;

            ((Value) this).set(intValue4);
        }

        Number number2 = (Number) ((Value) this).get();

        Number number3 = (Number) ((Value) Trigger.and(this.the)).get();
        Trigger.the(this.the, DualClockTimer.be(number2.intValue(), number3.intValue()));
    }

    @Override
    public void onChanged(Object value, Object value2) {
        Number number = (Number) value;

        int intValue = ((Number) value2).intValue();

        this.the(number.intValue(), intValue);
    }

    public Trigger$MinCPSValue(
            Trigger trigger, String text, int intValue, int intValue2, int intValue3) {
        super(text, intValue, intValue2, intValue3);
        this.the = trigger;
    }
}
