package net.ccbluex.liquidbounce.features.module.modules.hyt;

import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.Value;

public class Scaffold2$MaxDelayValue extends IntegerValue {
    final Scaffold2 the;

    public Scaffold2$MaxDelayValue(
            Scaffold2 scaffold2, String text, int intValue, int intValue2, int intValue3) {
        super(text, intValue, intValue2, intValue3);
        this.the = scaffold2;
    }

    protected void the(Integer intValue, Integer intValue2) {
        int intValue3 = ((Number) ((Integer) ((Value) Scaffold2.the(this.the)).get())).intValue();

        if (intValue3 > ((Number) intValue2).intValue()) {
            Integer intValue4 = intValue3;

            ((Value) this).set(intValue4);
        }
    }

    @Override
    protected void onChanged(Object value, Object value2) {
        Integer intValue = (Integer) value2;

        this.the((Integer) value, intValue);
    }
}
