package net.ccbluex.liquidbounce.ui.client.clickgui.components.values;

import java.awt.Color;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.module.modules.render.ClickGUI;
import net.ccbluex.liquidbounce.features.module.modules.render.HUD;
import net.ccbluex.liquidbounce.ui.client.clickgui.ModuleSettingsPanel;
import net.ccbluex.liquidbounce.ui.client.clickgui.components.RectBounds;
import net.ccbluex.liquidbounce.ui.font.UiFontCatalog;
import net.ccbluex.liquidbounce.ui.font.managed.FontCatalog;
import net.ccbluex.liquidbounce.utils.math.NumberFormattingUtils;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.utils.render.ShapeRenderer;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.client.Minecraft;
import net.minecraft.util.math.MathHelper;

public class FloatValueComponent extends ValueComponent {
    private float in;
    private float to;
    private float have;
    public float of;
    private boolean it;
    HUD a;

    public FloatValueComponent(
            FloatValue floatValue,
            float f,
            float floatValue2,
            int intValue,
            int intValue2,
            ModuleSettingsPanel guy2) {
        super(floatValue, f, floatValue2, intValue, intValue2, guy2);
        this.of = 0.0f;
        Class<HUD> type = HUD.class;

        this.a = (HUD) LiquidBounce.moduleManager.requireModule(type);
    }

    @Override
    public void render(int intValue, int intValue2) {
        int intValue3;
        int intValue4;
        FloatValueComponent himself2;
        float f;
        float floatValue;
        float floatValue9;
        float floatValue10;

        floatValue10 = 55.0F;
        floatValue9 = 17.0F;
        floatValue = 8.0F;
        f = 5.0F;

        this.in = LiquidBounce.INSTANCE.that().a();

        this.to = LiquidBounce.INSTANCE.that().in();

        this.have = ((ValueComponent) this).be.be + (float) ((ValueComponent) this).in();
        Minecraft.func_71410_x();
        double d = MathHelper.func_151237_a(Minecraft.func_175610_ah() / 30, 1.0, 9999.0D);

        Float floatValue11 = (Float) ((Value) ((FloatValue) ((ValueComponent) this).the)).get();

        FloatValue floatValue2 = (FloatValue) ((ValueComponent) this).the;

        FloatValue floatValue3 = (FloatValue) ((ValueComponent) this).the;

        FloatValue floatValue4 = (FloatValue) ((ValueComponent) this).the;
        double doubleValue = (((Number) floatValue11).doubleValue() - (double) floatValue2.be()) / (double)(floatValue3.and() - floatValue4.be());

        this.of = Math.max(0.0f, Math.min(1.0f, (float)((double) this.of + (Math.max(0.0, Math.min(doubleValue, 1.0)) - (double) this.of) * (0.2D / d))));

        RectBounds across3 = ((ValueComponent) this).be;

        ShapeRenderer.the(this.in + f + across3.the + floatValue10, this.to + floatValue9 + this.have + floatValue, 75.0F, 2.5F, 1.0f, new Color(34, 38, 48));

        RectBounds across4 = ((ValueComponent) this).be;

        Integer intValue5 = (Integer) ((Value) this.a.getHudColorValue()).get();
        ShapeRenderer.the(
                this.in + f + across4.the + floatValue10,
                this.to + floatValue9 + this.have + floatValue,
                75.0F * this.of,
                2.5F,
                1.0f,
                new Color(((Number) intValue5).intValue()));

        FloatValue floatValue5 = (FloatValue) ((ValueComponent) this).the;

        RectBounds across5 = ((ValueComponent) this).be;

        int rgb = new Color(200, 200, 200).getRGB();
        float floatValue12 = this.to + floatValue9 + this.have + floatValue;
        float floatValue13 = this.in + f + across5.the + 4.0F;
        String name = ((Value) floatValue5).getName();

        UiFontCatalog.that.of(name, floatValue13, floatValue12, rgb);

        if (this.it) {
            RectBounds across6 = ((ValueComponent) this).be;
            float floatValue14 = Math.min(1.0f, Math.max(0.0f, ((float) intValue - (this.in + f + across6.the + floatValue10)) / 99.0F * 1.3F));

            FloatValue floatValue6 = (FloatValue) ((ValueComponent) this).the;

            FloatValue floatValue7 = (FloatValue) ((ValueComponent) this).the;

            FloatValue floatValue8 = (FloatValue) ((ValueComponent) this).the;
            double doubleValue2 = floatValue14 * (floatValue6.and() - floatValue7.be()) + floatValue8.be();

            Double doubleValue3 = NumberFormattingUtils.the(doubleValue2, 0.1D);

            ((FloatValue) ((ValueComponent) this).the).the(doubleValue3);
        }
        Class<ClickGUI> type = ClickGUI.class;

        ClickGUI clickGUI = (ClickGUI) LiquidBounce.moduleManager.requireModule(type);

        if (!(!(this.it || this.be(intValue, intValue2))
                && !((Boolean) ((Value) clickGUI.displayValueValue).get()).booleanValue())) {
            RectBounds across7 = ((ValueComponent) this).be;

            Object value = ((Value) ((FloatValue) ((ValueComponent) this).the)).get();

            StringBuilder textBuilder = new StringBuilder().append(value);
            ShapeRenderer.the(
                    this.in + f + across7.the + floatValue10 + 61.0F * this.of,
                    this.to + floatValue9 + this.have + floatValue + 6.0F,
                    (float)
                            (FontCatalog.t.getStringWidth(((Object) textBuilder.append("")).toString())
                                    + 2),
                    6.0F,
                    1.0f,
                    new Color(32, 34, 39));

            Object value2 = ((Value) ((FloatValue) ((ValueComponent) this).the)).get();

            StringBuilder textBuilder2 = new StringBuilder().append(value2);

            RectBounds across8 = ((ValueComponent) this).be;

            int rgb2 = new Color(250, 250, 250).getRGB();
            float floatValue15 = this.to + floatValue9 + this.have + floatValue + floatValue;
            float floatValue16 = this.in + f + across8.the + floatValue10 + 62.0F * this.of;
            String text = ((Object) textBuilder2.append("")).toString();

            UiFontCatalog.that.of(text, floatValue16, floatValue15, rgb2);
        }
        if (!(himself2 = this).be(intValue4 = intValue, intValue3 = intValue2)) {
            return;
        }

        RectBounds across9 = ((ValueComponent) this).be;

        Color color = new Color(0, 0, 0, 0);

        Integer intValue6 = (Integer) ((Value) this.a.getHudColorValue()).get();
        Color color2 = new Color(((Number) intValue6).intValue());
        RenderUtilities.the(this.in + f + across9.the + floatValue10, this.to + floatValue9 + this.have + floatValue, 75.0F, 2.5F, 1.0f, color.getRGB(), 1.0f, color2.getRGB());
    }

    @Override
    public void mouseClicked(int intValue, int intValue2, int intValue3) {
        if (!this.be(intValue, intValue2)) {
            return;
        }
        if (intValue3 != 0) return;

        this.it = true;
    }

    @Override
    public void mouseReleased(int intValue, int intValue2, int intValue3) {
        if (intValue3 == 0) {
            this.it = false;
        }
    }

    public boolean be(int intValue, int intValue2) {
        RectBounds across2 = ((ValueComponent) this).be;

        if (!((float) intValue >= this.in + 5.0F + across2.the + 55.0F)) return false;

        RectBounds across3 = ((ValueComponent) this).be;

        if (!((float) intValue <= this.in + 5.0F + across3.the + 55.0F + 75.0F)) return false;

        if (!((float) intValue2 >= this.to + 17.0F + this.have + 8.0F)) return false;

        return (float) intValue2 <= this.to + 17.0F + this.have + 8.0F + 2.5F;
    }
}
