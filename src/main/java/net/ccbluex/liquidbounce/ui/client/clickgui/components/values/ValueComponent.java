package net.ccbluex.liquidbounce.ui.client.clickgui.components.values;

import net.ccbluex.liquidbounce.ui.client.clickgui.ModuleSettingsPanel;
import net.ccbluex.liquidbounce.ui.client.clickgui.components.RectBounds;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.client.gui.Gui;

public abstract class ValueComponent extends Gui {
    public Value the;
    private float of;
    private float a;
    private int in;
    private int to;
    public RectBounds be;
    public ModuleSettingsPanel and;

    public ValueComponent(
            Value value2,
            float f,
            float floatValue,
            int intValue,
            int intValue2,
            ModuleSettingsPanel guy2) {
        this.of = f;
        this.a = floatValue;
        this.in = intValue;
        this.to = intValue2;
        this.the = value2;

        this.be = new RectBounds(this.be(), this.and(), this.a(), this.of());
        this.and = guy2;
    }

    public abstract void render(int intValue, int intValue2);

    public abstract void mouseClicked(int intValue, int intValue2, int intValue3);

    public void keyTyped(char c, int intValue) {}

    public abstract void mouseReleased(int intValue, int intValue2, int intValue3);

    public void the() {
        this.be = new RectBounds(this.be(), this.and(), this.a(), this.of());
    }

    public float be() {
        return this.of;
    }

    public float and() {
        return this.a;
    }

    public int of() {
        return this.to;
    }

    public int a() {
        return this.in;
    }

    public void the(int intValue) {
        float f = intValue;

        this.of = f;
    }

    public void be(int intValue) {
        float f = intValue;

        this.a = f;
    }

    public int in() {
        return this.and.a();
    }
}
