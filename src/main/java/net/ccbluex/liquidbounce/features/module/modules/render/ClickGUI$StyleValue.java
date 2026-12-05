package net.ccbluex.liquidbounce.features.module.modules.render;

import net.ccbluex.liquidbounce.value.ListValue;

public class ClickGUI$StyleValue extends ListValue {
    final ClickGUI the;

    public ClickGUI$StyleValue(ClickGUI clickGUI, String text, String[] stringArray, String text2) {
        super(text, stringArray, text2);
        this.the = clickGUI;
    }

    protected void the(String text, String text2) {
        ClickGUI.the(this.the);
    }

    @Override
    protected void onChanged(Object value, Object value2) {
        String text = (String) value2;

        this.the((String) value, text);
    }
}
