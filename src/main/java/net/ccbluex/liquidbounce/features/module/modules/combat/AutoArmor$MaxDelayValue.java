package net.ccbluex.liquidbounce.features.module.modules.combat;

import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.Value;

public class AutoArmor$MaxDelayValue extends IntegerValue {
    final AutoArmor the;

    public AutoArmor$MaxDelayValue(
            AutoArmor autoArmor, String text, int intValue, int intValue2, int intValue3) {
        super(text, intValue, intValue2, intValue3);
        this.the = autoArmor;
    }

    protected void the(Integer intValue, Integer intValue2) {
        int intValue3 = ((Number) ((Integer) ((Value) AutoArmor.be(this.the)).get())).intValue();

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
