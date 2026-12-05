package net.ccbluex.liquidbounce.features.module.modules.combat;

import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.Value;

public final class AutoClicker$MinCPSValue extends IntegerValue {
    final AutoClicker the;

    protected void the(int intValue, int intValue2) {
        int intValue3 = ((Number) ((Value) AutoClicker.be(this.the)).get()).intValue();
        if (intValue3 >= intValue2) return;
        Integer intValue4 = intValue3;

        ((Value) this).set(intValue4);
    }

    @Override
    public void onChanged(Object value, Object value2) {
        Number number = (Number) value;

        int intValue = ((Number) value2).intValue();

        this.the(number.intValue(), intValue);
    }

    public AutoClicker$MinCPSValue(
            AutoClicker autoClicker, String text, int intValue, int intValue2, int intValue3) {
        super(text, intValue, intValue2, intValue3);
        this.the = autoClicker;
    }
}
