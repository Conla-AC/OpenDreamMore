package net.ccbluex.liquidbounce.features.module.modules.world;

import net.ccbluex.liquidbounce.utils.timer.DualClockTimer;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.Value;

public final class ChestStealer$AutoCloseMaxDelayValue extends IntegerValue {
    final ChestStealer the;

    protected void the(int intValue, int intValue2) {
        int intValue3 = ((Number) ((Value) ChestStealer.a(this.the)).get()).intValue();
        if (intValue3 > intValue2) {
            Integer intValue4 = intValue3;

            ((Value) this).set(intValue4);
        }

        Number number2 = (Number) ((Value) ChestStealer.a(this.the)).get();

        Number number3 = (Number) ((Value) this).get();
        ChestStealer.be(this.the, DualClockTimer.the(number2.intValue(), number3.intValue()));
    }

    @Override
    public void onChanged(Object value, Object value2) {
        Number number = (Number) value;

        int intValue = ((Number) value2).intValue();

        this.the(number.intValue(), intValue);
    }

    public ChestStealer$AutoCloseMaxDelayValue(
            ChestStealer chestStealer, String text, int intValue, int intValue2, int intValue3) {
        super(text, intValue, intValue2, intValue3);
        this.the = chestStealer;
    }
}
