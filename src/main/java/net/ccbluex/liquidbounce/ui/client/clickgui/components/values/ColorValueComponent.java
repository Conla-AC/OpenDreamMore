package net.ccbluex.liquidbounce.ui.client.clickgui.components.values;

import java.awt.Color;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.ui.client.clickgui.ModuleSettingsPanel;
import net.ccbluex.liquidbounce.ui.client.clickgui.components.RectBounds;
import net.ccbluex.liquidbounce.ui.font.UiFontCatalog;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.value.ColorValue;
import net.ccbluex.liquidbounce.value.Value;
import org.lwjgl.opengl.GL11;

public class ColorValueComponent extends ValueComponent {
    public ColorValue of;
    private float a;
    private float in;
    private float to;
    private float have;
    private boolean it;
    private boolean I;
    private boolean that;
    private float recoveredField_1c0927527338;
    private float you;
    private float he;

    public ColorValueComponent(
            ColorValue culture2,
            float f,
            float floatValue,
            int intValue,
            int intValue2,
            ModuleSettingsPanel guy2) {
        super(culture2, f, floatValue, intValue, intValue2, guy2);
        this.of = culture2;

        this.and(((Number) ((Integer) ((Value) culture2).getValue())).intValue());
    }

    @Override
    public void render(int intValue, int intValue2) {
        float f;
        float floatValue;
        float floatValue2;
        float floatValue3;
        float floatValue4;
        float floatValue5;
        float floatValue6;
        int rgb;
        float floatValue7;
        float floatValue8;
        float floatValue9;
        float floatValue10;
        int intValue3;
        int intValue4;
        float floatValue11;
        int intValue5;

        float floatValue12;
        float floatValue13;

        intValue5 = 255;
        floatValue11 = 5.0F;

        this.recoveredField_1c0927527338 = LiquidBounce.INSTANCE.that().a();

        this.you = LiquidBounce.INSTANCE.that().in();

        this.he = ((ValueComponent) this).be.be + (float) ((ValueComponent) this).in();

        RectBounds across3 = ((ValueComponent) this).be;
        float floatValue14 = this.recoveredField_1c0927527338 + floatValue11 + across3.the + 115.0F;

        float floatValue15 = this.you + 17.0F + this.he + 10.0F;

        float floatValue16 = floatValue11;

        ColorValue culture2 = this.of;

        RectBounds across4 = ((ValueComponent) this).be;

        int rgb2 = new Color(200, 200, 200).getRGB();
        float floatValue17 = this.you + 17.0F + this.he + 12.0F;
        float floatValue18 = this.recoveredField_1c0927527338 + floatValue11 + across4.the + 4.0F;
        String name = ((Value) culture2).getName();

        UiFontCatalog.that.of(name, floatValue18, floatValue17, rgb2);
        intValue4 = RenderUtilities.and(0);
        RenderUtilities.of(floatValue14 - 0.5F, floatValue15 - 0.5F, floatValue14 + 11.0F + 0.5F, floatValue15 + floatValue16 + 0.5F, intValue4);
        intValue3 = intValue5;

        int intValue6 = ((Number) ((Integer) ((Value) this.of).getValue())).intValue();
        int intValue7 = intValue6 >> 24 & intValue5;
        int intValue8 = Math.min(intValue3, intValue7);
        if (intValue7 < intValue5) {
            RenderUtilities.the(floatValue14, floatValue15, floatValue14 + 11.0F, floatValue15 + floatValue16);
        }

        int rgb3 = new Color(intValue6 >> 16 & intValue5, intValue6 >> 8 & intValue5, intValue6 & intValue5, intValue8).getRGB();
        RenderUtilities.the(floatValue14, floatValue15, floatValue14 + 11.0F, floatValue15 + floatValue16, rgb3, RenderUtilities.the(rgb3, 0.6F));

        if (!this.of.the()) {
            return;
        }
        GL11.glTranslated(0.0, 0.0, 3.0D);

        float floatValue19 = this.to();

        float floatValue20 = this.have();

        float floatValue21 = this.it();

        float floatValue22 = this.I();
        Color color3 = new Color(0, 0, 0, 0);
        Color color4 = new Color(85, 90, 96);
        RenderUtilities.and(floatValue19, floatValue20, floatValue19 + floatValue21, floatValue20 + floatValue22 + 70.0F, 1.0f, color3.getRGB(), color4.getRGB());
        float floatValue23 = floatValue21 - 9.0F - 8.0F;
        floatValue10 = floatValue19 + 3.0F;
        floatValue9 = floatValue20 + 3.0F;
        floatValue8 = floatValue10 + floatValue23;
        floatValue7 = floatValue9 + floatValue23;

        rgb = new Color(intValue5, intValue5, intValue5, Math.min(intValue3, 180)).getRGB();
        if ((float) intValue <= floatValue10
                || (float) intValue2 <= floatValue9
                || (float) intValue >= floatValue8
                || (float) intValue2 >= floatValue7) {
            this.it = false;
        }
        RenderUtilities.of(floatValue10 - 0.5F, floatValue9 - 0.5F, floatValue8 + 0.5F, floatValue7 + 0.5F, RenderUtilities.and(0));
        this.the(floatValue10, floatValue9, floatValue8, floatValue7);

        floatValue6 = this.in * (floatValue8 - floatValue10);

        floatValue5 = (1.0f - this.to) * (floatValue7 - floatValue9);

        if (this.it) {
            floatValue4 = floatValue8 - floatValue10;
            floatValue3 = (float) intValue - floatValue10;

            this.in = floatValue3 / floatValue4;
            floatValue6 = floatValue3;
            floatValue2 = floatValue7 - floatValue9;
            floatValue = (float) intValue2 - floatValue9;

            this.to = 1.0f - floatValue / floatValue2;
            floatValue5 = floatValue;

            this.the(Color.HSBtoRGB(this.a, this.in, this.to), false);
        }
        floatValue4 = floatValue10 + floatValue6 - 0.5F;
        floatValue3 = floatValue9 + floatValue5 - 0.5F;
        floatValue2 = floatValue10 + floatValue6 + 0.5F;
        floatValue = floatValue9 + floatValue5 + 0.5F;
        RenderUtilities.of(floatValue4 - 0.5F, floatValue3 - 0.5F, floatValue4, floatValue + 0.5F, intValue4);
        RenderUtilities.of(floatValue2, floatValue3 - 0.5F, floatValue2 + 0.5F, floatValue + 0.5F, intValue4);
        RenderUtilities.of(floatValue4, floatValue3 - 0.5F, floatValue2, floatValue3, intValue4);
        RenderUtilities.of(floatValue4, floatValue, floatValue2, floatValue + 0.5F, intValue4);
        RenderUtilities.of(floatValue4, floatValue3, floatValue2, floatValue, rgb);
        floatValue6 = floatValue8 + 3.0F;
        floatValue4 = floatValue6 + 8.0F;
        if (!(!((float) intValue <= floatValue6
                        || (float) intValue2 <= floatValue9
                        || (float) intValue >= floatValue4
                        || (floatValue13 =
                                        (floatValue12 = (float) intValue2 - floatValue7) == 0.0f
                                                ? 0
                                                : (floatValue12 > 0.0f ? 1 : -1))
                                >= 0)
                && floatValue13 < 0)) {

            this.I = false;
        }
        floatValue2 = floatValue7 - floatValue9;

        floatValue = (1.0f - this.a) * floatValue2;

        if (this.I) {
            f = (float) intValue2 - floatValue9;

            this.a = 1.0f - f / floatValue2;
            floatValue = f;

            this.the(Color.HSBtoRGB(this.a, this.in, this.to), false);
        }
        RenderUtilities.of(floatValue6 - 0.5F, floatValue9 - 0.5F, floatValue4 + 0.5F, floatValue7 + 0.5F, intValue4);
        f = floatValue7 - floatValue9;
        float floatValue24 = f / floatValue11;
        float floatValue25 = floatValue9;
        int intValue9 = 0;
        while (true) {
            float floatValue26;
            float floatValue27;
            if ((floatValue27 =
                                    (floatValue26 = (float) intValue9 - floatValue11) == 0.0f
                                            ? 0
                                            : (floatValue26 < 0.0f ? -1 : 1))
                            >= 0
                    && floatValue27 >= 0) {
                break;
            }
            int intValue10 = (float) intValue9 != 4.0F ? 0 : 1;
            RenderUtilities.the(
                    floatValue6,
                    floatValue25,
                    floatValue4,
                    floatValue25 + floatValue24,
                    RenderUtilities.and(Color.HSBtoRGB(1.0f - 0.2F * (float) intValue9, 1.0f, 1.0f)),
                    RenderUtilities.and(Color.HSBtoRGB(1.0f - 0.2F * (float)(intValue9 + 1), 1.0f, 1.0f)));

            if (intValue10 == 0) {
                floatValue25 += floatValue24;
            }
            intValue9++;
        }
        float floatValue28 = floatValue9 + floatValue - 0.5F;
        float floatValue29 = floatValue9 + floatValue + 0.5F;
        RenderUtilities.of(floatValue6 - 0.5F, floatValue28 - 0.5F, floatValue6, floatValue29 + 0.5F, intValue4);
        RenderUtilities.of(floatValue4, floatValue28 - 0.5F, floatValue4 + 0.5F, floatValue29 + 0.5F, intValue4);
        RenderUtilities.of(floatValue6, floatValue28 - 0.5F, floatValue4, floatValue28, intValue4);
        RenderUtilities.of(floatValue6, floatValue29, floatValue4, floatValue29 + 0.5F, intValue4);
        RenderUtilities.of(floatValue6, floatValue28, floatValue4, floatValue29, rgb);
        floatValue5 = floatValue7 + 3.0F;
        floatValue3 = floatValue5 + 8.0F;
        if ((float) intValue <= floatValue10
                || (float) intValue2 <= floatValue5
                || (float) intValue >= floatValue8
                || (float) intValue2 >= floatValue3) {
            this.that = false;
        }

        int intValue11 = Color.HSBtoRGB(this.a, this.in, this.to);
        int intValue12 = intValue11 >> 16 & intValue5;
        int intValue13 = intValue11 >> 8 & intValue5;
        int intValue14 = intValue11 & intValue5;
        f = floatValue8 - floatValue10;

        floatValue24 = this.have * f;

        if (this.that) {
            floatValue25 = (float) intValue - floatValue10;

            this.have = floatValue25 / f;
            floatValue24 = floatValue25;

            this.the(new Color(intValue12, intValue13, intValue14, (int)(this.have * 255.0F)).getRGB(), true);
        }
        RenderUtilities.of(floatValue10 - 0.5F, floatValue5 - 0.5F, floatValue8 + 0.5F, floatValue3 + 0.5F, intValue4);
        RenderUtilities.the(floatValue10, floatValue5, floatValue8, floatValue3);
        Color color = new Color(intValue12, intValue13, intValue14, 0);
        Color color6 = new Color(intValue12, intValue13, intValue14, Math.min(intValue3, intValue5));
        RenderUtilities.drawGradientRect((double) floatValue10, (double) floatValue5, (double) floatValue8, (double) floatValue3, true, color.getRGB(), color6.getRGB());
        floatValue25 = floatValue10 + floatValue24 - 0.5F;
        floatValue29 = floatValue10 + floatValue24 + 0.5F;
        RenderUtilities.of(floatValue25 - 0.5F, floatValue5, floatValue29 + 0.5F, floatValue3, intValue4);
        RenderUtilities.of(floatValue25, floatValue5, floatValue29, floatValue3, rgb);
        GL11.glTranslated(0.0, 0.0, -3.0D);
    }

    public boolean be(int intValue, int intValue2) {
        RectBounds across2 = ((ValueComponent) this).be;

        if (!((float) intValue >= this.recoveredField_1c0927527338 + 5.0F + across2.the + 115.0F))
            return false;

        RectBounds across3 = ((ValueComponent) this).be;

        if (!((float) intValue
                <= this.recoveredField_1c0927527338 + 5.0F + across3.the + 115.0F + 13.0F))
            return false;

        if (!((float) intValue2 >= this.you + 17.0F + this.he + 10.0F)) return false;

        return (double) intValue2 <= (double) (this.you + 17.0F + this.he + 10.0F) - 0.5D + 8.0D;
    }

    @Override
    public void mouseClicked(int intValue, int intValue2, int intValue3) {
        if (intValue3 == 1 && this.be(intValue, intValue2)) {
            ColorValue colorValue;

            (colorValue = this.of).the(!colorValue.the());
        }

        if (this.of.the() && intValue3 == 0) {
            boolean flag;

            float floatValue = this.to();
            float floatValue2 = this.have();
            float floatValue3 = this.it();
            this.I();
            float floatValue4 = floatValue3 - 9.0F - 8.0F;
            float floatValue5 = floatValue + 3.0F;
            float floatValue6 = floatValue2 + 3.0F;
            float floatValue7 = floatValue5 + floatValue4;
            float floatValue8 = floatValue6 + floatValue4;
            float floatValue9 = floatValue8 + 3.0F;
            float floatValue10 = floatValue9 + 8.0F;
            float floatValue11 = floatValue7 + 3.0F;
            float floatValue12 = floatValue11 + 8.0F;
            this.it = !this.it && intValue > floatValue5 && intValue2 > floatValue6 && intValue < floatValue7 && intValue2 < floatValue8;
            this.that = !this.that && intValue > floatValue5 && intValue2 > floatValue9 && intValue < floatValue7 && intValue2 < floatValue10;
            if (!(this.I && this.I)
                    && intValue > floatValue11
                    && intValue2 > floatValue6
                    && intValue < floatValue12
                    && intValue2 < floatValue8) {
                flag = true;
            } else {
                flag = false;
            }

            this.I = flag;
        }
    }

    @Override
    public void mouseReleased(int intValue, int intValue2, int intValue3) {

        if (this.I) {
            this.I = false;
            return;
        }

        if (this.it) {
            this.it = false;
            return;
        }

        if (this.that) {
            this.that = false;
            return;
        }
    }

    public void the(int intValue, boolean flag) {

        while (flag) {
            ColorValue colorValue = this.of;
            Integer value = intValue;

            colorValue.setValue(value);

            return;
        }
        if (flag) {
            ColorValue colorValue2 = this.of;
            Integer value2 = intValue;
            colorValue2.setValue(value2);

        } else {
            ColorValue colorValue3 = this.of;
            int intValue2;
            int intValue3 = intValue >> 16;
            intValue3 &= 255;
            intValue2 = intValue >> 8;
            int intValue4;
            intValue2 &= 255;
            intValue4 = intValue & 0xFF;
            Integer rgb = new Color(intValue3, intValue2, intValue4, (int)(this.have * 255.0F)).getRGB();
            colorValue3.setValue(rgb);
        }
    }

    private void the(float f, float floatValue, float floatValue2, float floatValue3) {
        int intValue = RenderUtilities.and(Color.HSBtoRGB(this.a, 1.0f, 1.0f));
        RenderUtilities.drawGradientRect((double) f, (double) floatValue, (double) floatValue2, (double) floatValue3, true, RenderUtilities.and(0xFFFFFF), intValue);
        RenderUtilities.the(f, floatValue, floatValue2, floatValue3, 0, RenderUtilities.and(0));
    }

    public void and(int intValue) {
        float[] fArray = this.of(intValue);

        this.a = fArray[0];

        this.in = fArray[1];

        this.to = fArray[2];

        this.have = (float) (intValue >> 24 & 0xFF) / 255.0F;
    }

    private float[] of(int intValue) {
        return Color.RGBtoHSB(intValue >> 16 & 0xFF, intValue >> 8 & 0xFF, intValue & 0xFF, null);
    }

    public float to() {
        RectBounds across2 = ((ValueComponent) this).be;
        return this.recoveredField_1c0927527338 + 5.0F + across2.the + 115.0F + 11.0F - 80.333336F;
    }

    public float have() {
        return this.you + 17.0F + this.he + 10.0F + 5.0F;
    }

    public float it() {
        RectBounds across2 = ((ValueComponent) this).be;

        return this.recoveredField_1c0927527338 + 5.0F + across2.the + 115.0F + 11.0F - this.to();
    }

    public float I() {
        return 11.0F;
    }
}
