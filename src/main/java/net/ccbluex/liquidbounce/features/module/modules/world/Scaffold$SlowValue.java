package net.ccbluex.liquidbounce.features.module.modules.world;

import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.Value;

public class Scaffold$SlowValue extends BoolValue {
    final Scaffold the;

    public Scaffold$SlowValue(Scaffold scaffold, String text, boolean flag) {
        super(text, flag);
        this.the = scaffold;
    }

    protected void the(Boolean flag, Boolean flag2) {
        if (flag2.booleanValue()) {
            ((Value) Scaffold.the(this.the)).set("Off");
        }
    }

    @Override
    protected void onChanged(Object value, Object value2) {
        Boolean flag = (Boolean) value2;

        this.the((Boolean) value, flag);
    }
}
