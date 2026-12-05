package net.ccbluex.liquidbounce.features.module.modules.misc;

import net.ccbluex.liquidbounce.utils.timer.DualClockTimer;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.Value;

public class Spammer$MaxDelayValue extends IntegerValue {
    final Spammer the;

    public Spammer$MaxDelayValue(
            Spammer spammer, String text, int intValue, int intValue2, int intValue3) {
        super(text, intValue, intValue2, intValue3);
        this.the = spammer;
    }

    protected void the(Integer intValue, Integer intValue2) {
        int intValue3 = ((Number) ((Integer) ((Value) Spammer.the(this.the)).get())).intValue();

        if (intValue3 > ((Number) intValue2).intValue()) {
            Integer intValue4 = intValue3;

            ((Value) this).set(intValue4);
        }

        Integer intValue5 = (Integer) ((Value) Spammer.the(this.the)).get();

        Integer intValue6 = (Integer) ((Value) Spammer.be(this.the)).get();
        Spammer.the(this.the, DualClockTimer.the(((Number) intValue5).intValue(), ((Number) intValue6).intValue()));
    }

    @Override
    protected void onChanged(Object value, Object value2) {
        Integer intValue = (Integer) value2;

        this.the((Integer) value, intValue);
    }
}
