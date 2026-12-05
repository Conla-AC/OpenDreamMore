package net.ccbluex.liquidbounce.features.module.modules.misc;

import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.Value;

public final class AtAllProvider$MinDelayValue extends IntegerValue {
    final AtAllProvider the;

    protected void the(int intValue, int intValue2) {
        int intValue3 = ((Number) ((Value) AtAllProvider.the(this.the)).get()).intValue();
        if (intValue3 < intValue2) {
            Integer intValue4 = intValue3;

            ((Value) this).set(intValue4);
        }
    }

    @Override
    public void onChanged(Object value, Object value2) {
        Number number = (Number) value;

        int intValue = ((Number) value2).intValue();

        this.the(number.intValue(), intValue);
    }

    public AtAllProvider$MinDelayValue(
            AtAllProvider atAllProvider, String text, int intValue, int intValue2, int intValue3) {
        super(text, intValue, intValue2, intValue3);
        this.the = atAllProvider;
    }
}
