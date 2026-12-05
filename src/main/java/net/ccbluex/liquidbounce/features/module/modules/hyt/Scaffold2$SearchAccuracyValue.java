package net.ccbluex.liquidbounce.features.module.modules.hyt;

import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.Value;

public class Scaffold2$SearchAccuracyValue extends IntegerValue {
    final Scaffold2 the;

    public Scaffold2$SearchAccuracyValue(
            Scaffold2 scaffold2, String text, int intValue, int intValue2, int intValue3) {
        super(text, intValue, intValue2, intValue3);
        this.the = scaffold2;
    }

    protected void the(Integer intValue, Integer intValue2) {
        if (((IntegerValue) this).and() < ((Number) intValue2).intValue()) {
            Integer intValue3 = ((IntegerValue) this).and();

            ((Value) this).set(intValue3);
            return;
        }

        if (((IntegerValue) this).be() <= ((Number) intValue2).intValue()) return;

        Integer intValue4 = ((IntegerValue) this).be();

        ((Value) this).set(intValue4);
    }

    @Override
    protected void onChanged(Object value, Object value2) {
        Integer intValue = (Integer) value2;

        this.the((Integer) value, intValue);
    }
}
