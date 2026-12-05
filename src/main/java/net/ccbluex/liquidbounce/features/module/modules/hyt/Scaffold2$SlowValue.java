package net.ccbluex.liquidbounce.features.module.modules.hyt;

import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.Value;

public class Scaffold2$SlowValue extends BoolValue {
    final Scaffold2 the;

    public Scaffold2$SlowValue(Scaffold2 scaffold2, String text, boolean flag) {
        super(text, flag);
        this.the = scaffold2;
    }

    protected void the(Boolean flag, Boolean flag2) {
        if (!flag2.booleanValue()) {
            return;
        }

        Scaffold2 scaffold2 = this.the;
        Boolean flag3 = false;

        ((Value) scaffold2.sprintValue).set(flag3);
    }

    @Override
    protected void onChanged(Object value, Object value2) {
        Boolean flag = (Boolean) value2;

        this.the((Boolean) value, flag);
    }
}
