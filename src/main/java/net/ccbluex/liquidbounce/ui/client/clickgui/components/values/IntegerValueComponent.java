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
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.client.Minecraft;
import net.minecraft.util.math.MathHelper;

public class IntegerValueComponent extends ValueComponent {
    private float a;
    private float in;
    private float to;
    public float of;
    private boolean have;

    public IntegerValueComponent(
            IntegerValue integerValue,
            float f,
            float floatValue,
            int intValue,
            int intValue2,
            ModuleSettingsPanel guy2) {
        super(integerValue, f, floatValue, intValue, intValue2, guy2);
        this.of = 0.0f;
    }

    @Override
    public void render(int intValue, int intValue2) {
        HUD hUD;
        float f;
        float floatValue;
        float floatValue2;
        float floatValue3;

        int intValue3;
        int intValue4;
        IntegerValueComponent teacher2;
        floatValue3 = 55.0F;
        floatValue2 = 17.0F;
        floatValue = 8.0F;
        f = 5.0F;
        this.a = LiquidBounce.INSTANCE.that().a();
        this.in = LiquidBounce.INSTANCE.that().in();
        this.to = ((ValueComponent) this).be.be + (float) ((ValueComponent) this).in();
        double d = MathHelper.func_76125_a(Minecraft.func_175610_ah() / 30, 1, 9999);
        Integer intValue5 = (Integer) ((Value) ((IntegerValue) ((ValueComponent) this).the)).get();
        IntegerValue integerValue2 = (IntegerValue) ((ValueComponent) this).the;
        IntegerValue integerValue3 = (IntegerValue) ((ValueComponent) this).the;
        IntegerValue integerValue4 = (IntegerValue) ((ValueComponent) this).the;
        double doubleValue = (((Number) intValue5).doubleValue() - (double) integerValue2.be()) / (double)(integerValue3.and() - integerValue4.be());
        Class<HUD> type = HUD.class;
        hUD = (HUD) LiquidBounce.moduleManager.requireModule(type);
        this.of = Math.max(0.0f, Math.min(1.0f, (float)((double) this.of + (Math.max(0.0, Math.min(doubleValue, 1.0)) - (double) this.of) * (0.2D / d))));
        RectBounds across3 = ((ValueComponent) this).be;
        ShapeRenderer.the(this.a + f + across3.the + floatValue3, this.in + floatValue2 + this.to + floatValue, 75.0F, 2.5F, 1.0f, new Color(34, 38, 48));
        RectBounds across4 = ((ValueComponent) this).be;
        Integer intValue6 = (Integer) ((Value) hUD.getHudColorValue()).get();
        ShapeRenderer.the(
                this.a + f + across4.the + floatValue3,
                this.in + floatValue2 + this.to + floatValue,
                75.0F * this.of,
                2.5F,
                1.0f,
                new Color(((Number) intValue6).intValue()));
        IntegerValue integerValue5 = (IntegerValue) ((ValueComponent) this).the;
        RectBounds across5 = ((ValueComponent) this).be;
        int rgb = new Color(200, 200, 200).getRGB();
        float floatValue4 = this.in + floatValue2 + this.to + floatValue;
        float floatValue5 = this.a + f + across5.the + 4.0F;
        String name = ((Value) integerValue5).getName();
        UiFontCatalog.that.of(name, floatValue5, floatValue4, rgb);
        if (this.have) {
            RectBounds across6 = ((ValueComponent) this).be;
            float floatValue6 = Math.min(1.0f, Math.max(0.0f, ((float) intValue - (this.a + f + across6.the + floatValue3)) / 99.0F * 1.3F));

            IntegerValue integerValue6 = (IntegerValue) ((ValueComponent) this).the;

            IntegerValue integerValue7 = (IntegerValue) ((ValueComponent) this).the;

            IntegerValue integerValue8 = (IntegerValue) ((ValueComponent) this).the;
            double doubleValue2 = floatValue6 * (float)(integerValue6.and() - integerValue7.be()) + (float) integerValue8.be();

            Double doubleValue3 = NumberFormattingUtils.the(doubleValue2, 1.0);

            ((IntegerValue) ((ValueComponent) this).the).the(doubleValue3);
        }
        Class<ClickGUI> type2 = ClickGUI.class;
        ClickGUI clickGUI = (ClickGUI) LiquidBounce.moduleManager.requireModule(type2);
        if (!(!(this.have || (teacher2 = this).be(intValue4 = intValue, intValue3 = intValue2))
                && !((Boolean) ((Value) clickGUI.displayValueValue).get()).booleanValue())) {
            RectBounds across7 = ((ValueComponent) this).be;
            Object value = ((Value) ((IntegerValue) ((ValueComponent) this).the)).get();
            StringBuilder textBuilder = new StringBuilder().append(value);
            ShapeRenderer.the(
                    this.a + f + across7.the + floatValue3 + 61.0F * this.of,
                    this.in + floatValue2 + this.to + floatValue + 6.0F,
                    (float)
                            (FontCatalog.t.getStringWidth(((Object) textBuilder.append("")).toString())
                                    + 2),
                    6.0F,
                    1.0f,
                    new Color(32, 34, 39));
            Object value2 = ((Value) ((IntegerValue) ((ValueComponent) this).the)).get();
            StringBuilder textBuilder2 = new StringBuilder().append(value2);
            RectBounds across8 = ((ValueComponent) this).be;
            int rgb2 = new Color(250, 250, 250).getRGB();
            float floatValue7 = this.in + floatValue2 + this.to + floatValue + floatValue;
            float floatValue8 = this.a + f + across8.the + floatValue3 + 62.0F * this.of;
            String text = ((Object) textBuilder2.append("")).toString();
            UiFontCatalog.that.of(text, floatValue8, floatValue7, rgb2);
        }

        if (this.be(intValue, intValue2)) {
            RectBounds across9 = ((ValueComponent) this).be;

            Color color = new Color(0, 0, 0, 0);

            Integer intValue7 = (Integer) ((Value) hUD.getHudColorValue()).get();
            Color color2 = new Color(((Number) intValue7).intValue());
            RenderUtilities.the(this.a + f + across9.the + floatValue3, this.in + floatValue2 + this.to + floatValue, 75.0F, 2.5F, 1.0f, color.getRGB(), 1.0f, color2.getRGB());
        }
    }

    @Override
    public void mouseClicked(int intValue, int intValue2, int intValue3) {
        if (!this.be(intValue, intValue2)) {
            return;
        }
        if (intValue3 != 0) {
            return;
        }

        this.have = true;
    }

    @Override
    public void mouseReleased(int intValue, int intValue2, int intValue3) {
        if (intValue3 != 0) {
            return;
        }

        this.have = false;
    }

    public boolean be(int intValue, int intValue2) {
        RectBounds across2 = ((ValueComponent) this).be;

        if (!((float) intValue >= this.a + 5.0F + across2.the + 55.0F)) return false;

        RectBounds across3 = ((ValueComponent) this).be;

        if (!((float) intValue <= this.a + 5.0F + across3.the + 55.0F + 75.0F)) return false;

        if (!((float) intValue2 >= this.in + 17.0F + this.to + 8.0F)) return false;

        return (float) intValue2 <= this.in + 17.0F + this.to + 8.0F + 2.5F;
    }
}
