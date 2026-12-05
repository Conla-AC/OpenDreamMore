package net.ccbluex.liquidbounce.features.module.modules.world;

import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;

public class Scaffold$ModeValue extends ListValue {
    final Scaffold the;

    public Scaffold$ModeValue(Scaffold scaffold, String text, String[] stringArray, String text2) {
        super(text, stringArray, text2);
        this.the = scaffold;
    }

    protected void the(String text, String text2) {
        if (!text2.equalsIgnoreCase("HuaYuTing")) {
            return;
        }

        ((Value) Scaffold.the(this.the)).set("HuaYuTing");

        ((Value) Scaffold.be(this.the)).set("HuaYuTing");
    }

    @Override
    protected void onChange(Object value, Object value2) {
        String text = (String) value2;

        this.the((String) value, text);
    }
}
