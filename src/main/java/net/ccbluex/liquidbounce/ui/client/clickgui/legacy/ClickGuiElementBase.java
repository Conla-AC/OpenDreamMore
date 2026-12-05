package net.ccbluex.liquidbounce.ui.client.clickgui.legacy;

import net.ccbluex.liquidbounce.LiquidBounce;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(value = Side.CLIENT)
public class ClickGuiElementBase extends ClickGuiElement {
    protected String be;
    protected int and;
    public int of;

    public ClickGuiElementBase(String text) {
        this.and = 0xFFFFFF;

        this.the(text);
    }

    public void the(String text) {
        this.be = text;
    }

    @Override
    public void the(int intValue, int intValue2, float f) {
        LiquidBounce.with.panelRenderer.the(intValue, intValue2, this);
        super.the(intValue, intValue2, f);
    }

    @Override
    public int be() {
        return 16;
    }

    public boolean the(int intValue, int intValue2) {
        if (intValue < ((ClickGuiElement) this).of()) return false;

        if (intValue > ((ClickGuiElement) this).of() + ((ClickGuiElement) this).in()) return false;

        if (intValue2 < ((ClickGuiElement) this).a()) return false;

        return intValue2 <= ((ClickGuiElement) this).a() + 16;
    }

    public String the() {
        return this.be;
    }

    public void the(int intValue) {
        this.and = intValue;
    }

    public int and() {
        return this.and;
    }
}
