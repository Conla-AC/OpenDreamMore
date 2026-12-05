package net.ccbluex.liquidbounce.ui.client.clickgui.components;

import java.awt.Color;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.annotation.ProtectionMarkerOf;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;

@ProtectionMarkerOf
public class TextButton extends MinecraftInstance {
    protected final String the;
    protected int be;
    protected int and;
    protected final int of;
    protected final int a;
    protected boolean in;

    public TextButton(String text, int intValue, int intValue2, int intValue3, int intValue4) {
        this.the = text;
        this.be = intValue;
        this.and = intValue2;
        this.of = intValue3;
        this.a = intValue4;
        this.in = false;
    }

    public void the(int intValue, int intValue2) {
        Color color = new Color(168, 168, 168, 128);
        RenderUtilities.the((float) this.be, (float) this.and, (float)(this.be + this.of), (float)(this.and + this.a), 3.0F, color.getRGB());

        if (intValue >= this.be
                && intValue <= this.be + this.of
                && intValue2 >= this.and
                && intValue2 <= this.and + this.a) {
            Color color2 = new Color(0, 0, 0, 139);
            RenderUtilities.the((float) this.be, (float) this.and, (float)(this.be + this.of), (float)(this.and + this.a), 3.0F, color2.getRGB());
        }

        Color color3 = new Color(168, 168, 168, 255);
        MinecraftInstance.mc.getFontRendererObj().drawStringWithShadow(
                        this.the,
                        (float) this.be
                                + (float) this.of / 2.0f
                                - (float)
                                                MinecraftInstance.mc.getFontRendererObj().getStringWidth(this.the)
                                        / 2.0f,
                        (float) this.and
                                + (float) this.a / 2.0f
                                - (float) MinecraftInstance.mc.getFontRendererObj().getFontHeight()
                                        / 2.0f,
                        color3.getRGB());
    }

    public void be(int intValue, int intValue2) {
        if (intValue < this.be) return;

        if (intValue > this.be + this.of) return;

        if (intValue2 < this.and) return;

        if (intValue2 > this.and + this.a) return;

        this.in = true;
    }

    public void and(int intValue, int intValue2) {
        this.be = intValue;

        this.and = intValue2;
    }

    public void the(int intValue) {
        this.be = intValue;
    }

    public void be(int intValue) {
        this.and = intValue;
    }

    public boolean the() {
        if (!this.in) {
            return false;
        }

        this.in = false;
        return true;
    }
}
