package net.ccbluex.liquidbounce.ui.client.clickgui.components.values;

import java.awt.Color;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.module.modules.render.HUD;
import net.ccbluex.liquidbounce.ui.client.clickgui.ModuleSettingsPanel;
import net.ccbluex.liquidbounce.ui.client.clickgui.components.RectBounds;
import net.ccbluex.liquidbounce.ui.font.UiFontCatalog;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.Value;

public class BoolValueComponent extends ValueComponent {
    private float a;
    private float in;
    private float to;
    final HUD of;

    public BoolValueComponent(
            BoolValue boolValue,
            float f,
            float floatValue,
            int intValue,
            int intValue2,
            ModuleSettingsPanel guy2) {
        super(boolValue, f, floatValue, intValue, intValue2, guy2);
        Class<HUD> type = HUD.class;

        this.of = (HUD) LiquidBounce.moduleManager.requireModule(type);
    }

    @Override
    public void render(int intValue, int intValue2) {
        int rgb;
        int rgb2;

        this.a = LiquidBounce.INSTANCE.that().a();

        this.in = LiquidBounce.INSTANCE.that().in();

        this.to = ((ValueComponent) this).be.be + (float) ((ValueComponent) this).in();

        RectBounds across3 = ((ValueComponent) this).be;
        float floatValue = this.a + 5.0F + across3.the + 4.0F;

        float floatValue2 = this.in + 17.0F + this.to + 8.0F;

        if (!((Boolean) ((Value) ((BoolValue) ((ValueComponent) this).the)).get()).booleanValue()) {
            rgb2 = new Color(50, 54, 65).getRGB();
        } else {
            rgb2 = new Color(86, 94, 115).getRGB();
        }

        if (((Boolean) ((Value) ((BoolValue) ((ValueComponent) this).the)).get()).booleanValue()) {
            rgb = new Color(86, 94, 115).getRGB();
        } else {
            rgb = new Color(85, 90, 96).getRGB();
        }
        RenderUtilities.the(floatValue, floatValue2, 7.0F, 7.0F, 1.0f, rgb2, 1.0f, rgb);

        if (this.be(intValue, intValue2)) {
            RectBounds across4 = ((ValueComponent) this).be;

            Color color = new Color(0, 0, 0, 0);

            Integer intValue3 = (Integer) ((Value) this.of.getHudColorValue()).get();
            Color color2 = new Color(((Number) intValue3).intValue());
            RenderUtilities.the(this.a + 5.0F + across4.the + 4.0F, this.in + 17.0F + this.to + 8.0F, 7.0F, 7.0F, 1.0f, color.getRGB(), 1.0f, color2.getRGB());
        }

        BoolValue boolValue3 = (BoolValue) ((ValueComponent) this).the;

        RectBounds across5 = ((ValueComponent) this).be;

        int rgb3 = new Color(200, 200, 200).getRGB();
        float floatValue3 = this.in + 17.0F + this.to + 8.0F + 3.0F;
        float floatValue4 = this.a + 5.0F + across5.the + 4.0F + 10.0F;
        String name = ((Value) boolValue3).getName();

        UiFontCatalog.that.of(name, floatValue4, floatValue3, rgb3);
    }

    @Override
    public void mouseClicked(int intValue, int intValue2, int intValue3) {
        if (!this.be(intValue, intValue2)) {
            return;
        }

        ((BoolValue) ((ValueComponent) this).the).toggle();
    }

    @Override
    public void mouseReleased(int intValue, int intValue2, int intValue3) {}

    public boolean be(int intValue, int intValue2) {
        RectBounds across2 = ((ValueComponent) this).be;

        if (!((float) intValue >= this.a + 5.0F + across2.the + 4.0F)) return false;

        RectBounds across3 = ((ValueComponent) this).be;

        if (!((float) intValue <= this.a + 5.0F + across3.the + 4.0F + 135.0F - 128.0F))
            return false;

        if (!((float) intValue2 >= this.in + 17.0F + this.to + 8.0F)) return false;

        return (float) intValue2 <= this.in + 17.0F + this.to + 8.0F + 7.0F;
    }
}
