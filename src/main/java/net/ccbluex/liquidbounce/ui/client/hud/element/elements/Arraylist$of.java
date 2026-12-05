package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import java.awt.Color;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.modules.render.CustomColor;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.value.ListValue;
import org.lwjgl.opengl.GL11;

final class Arraylist$of extends Lambda implements Function0 {
    final Arraylist the;
    final IFontRenderer be;
    final float and;
    final float of;
    final float a;
    final int[] in;
    final String to;
    final int have;

    public Object invoke() {
        this.the();
        return Unit.INSTANCE;
    }

    public final void the() {
        GL11.glPushMatrix();

        GL11.glTranslated(this.the.of(), this.the.a(), 0.0);
        Iterable iterable = Arraylist.the(this.the);

        int intValue = 0;

        for (Object value : iterable) {
            int intValue2 = intValue++;

            if (intValue2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }

            Module module = (Module) value;

            String text = this.the.the(module);
            int stringWidth = this.be.getStringWidth(text);
            float floatValue = -(stringWidth - module.getSlide());
            ListValue listValue = Arraylist.n(this.the);
            byte byteValue;
            if (!StringsKt__StringsJVMKt.equals((String) listValue.get(), "left", true)) {

                byteValue = 2;
            } else {
                byteValue = 3;
            }

            float floatValue2 = floatValue + byteValue;
            float higt = module.getHigt();
            float floatValue3 = floatValue2 + stringWidth;
            ListValue listValue2 = Arraylist.n(this.the);
            float floatValue4;
            if (!StringsKt__StringsJVMKt.equals((String) listValue2.get(), "right", true)) {
                floatValue4 = 2.0F;
            } else {
                floatValue4 = 3.0F;
            }

            floatValue3 += floatValue4;
            floatValue4 = module.getHigt() + this.and;

            String text2 = (String) Arraylist.be(this.the).get();
            float floatValue5 = floatValue4;
            float floatValue6 = floatValue3;

            int rgb;
            if (text2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }

            float floatValue7;
            float floatValue8;
            int rgb2;

            String text3 = text2.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(text3, "");
            floatValue7 = 0.0F;
            floatValue8 = higt;
            floatValue3 = floatValue6;
            floatValue4 = floatValue5;
            rgb2 = text3.hashCode();
            int intValue3;
            int intValue4;
            int intValue5;
            switch (rgb2) {
                case 3556653:
                    {
                        if ((text3.equals("text"))) {
                            Color hsbColor = Color.getHSBColor(module.getHue(), this.of, this.a);
                            Intrinsics.checkExpressionValueIsNotNull(hsbColor, "");
                            rgb = hsbColor.getRGB();
                            rgb2 = this.in[0];
                            Number number = (Number) Arraylist.in(this.the).get();
                            rgb2 *= number.intValue() * 50;
                            int intValue6 = RenderUtilities.the(rgb2, ((Number) Arraylist.to(this.the).get()).floatValue(), ((Number) Arraylist.have(this.the).get()).floatValue());
                            rgb2 = ((Number) Arraylist.it(this.the).get()).intValue();
                            float floatValue9 = ((Number) Arraylist.to(this.the).get()).floatValue();
                            float floatValue10 = ((Number) Arraylist.have(this.the).get()).floatValue();
                            int intValue7 = this.in[0];
                            Number number2 = (Number) Arraylist.I(this.the).get();
                            int intValue8 = RenderUtilities.the(rgb2, floatValue9, floatValue10, intValue7 * 50 * number2.intValue());
                            intValue4 = ((Number) this.the.getRedValue().get()).intValue();
                            int intValue9 = ((Number) this.the.getGreenValue().get()).intValue();
                            intValue5 = ((Number) this.the.getBlueValue().get()).intValue();
                            Number number3 = (Number) this.the.but().get();
                            int rgb3 =
                                    ColorUtils.fade(
                                                    new Color(intValue4, intValue9, intValue5, number3.intValue()),
                                                    intValue2
                                                            * ((Number) Arraylist.that(this.the).get()).intValue(),
                                                    100).getRGB();
                            this.in[0]--;
                            intValue4 = ((Number) CustomColor.the.get()).intValue();
                            int intValue10 = ((Number) CustomColor.be.get()).intValue();
                            intValue5 = ((Number) CustomColor.and.get()).intValue();
                            Number number4 = (Number) Arraylist.recoveredMethod_7c73b338f1bf(this.the).get();
                            Color color = new Color(intValue4, intValue10, intValue5, number4.intValue());
                            int intValue11 = ((Number) CustomColor.of.get()).intValue();
                            intValue5 = ((Number) CustomColor.a.get()).intValue();
                            int intValue12 = ((Number) CustomColor.in.get()).intValue();
                            Number number5 = (Number) Arraylist.recoveredMethod_7c73b338f1bf(this.the).get();
                            Color color2 = new Color(intValue11, intValue5, intValue12, number5.intValue());
                            double doubleValue = System.currentTimeMillis();
                            double doubleValue2 = Math.abs(doubleValue / ((Number) CustomColor.I.get()).intValue() + module.getHigt() / this.be.getFontHeight());
                            floatValue7 = 0.0F;
                            floatValue8 = higt;
                            floatValue3 = floatValue6;
                            floatValue4 = floatValue5;
                            Color color3 = RenderUtilities.be(color, color2, doubleValue2 / 10);
                            Intrinsics.checkExpressionValueIsNotNull(color3, "");
                            int rgb4 = color3.getRGB();
                            long longValue = System.nanoTime();
                            intValue3 = intValue2 * ((Number) Arraylist.you(this.the).get()).intValue();
                            Color color4 =
                                    ColorUtils.LiquidSlowly(
                                            longValue,
                                            intValue3,
                                            ((Number) Arraylist.to(this.the).get()).floatValue(),
                                            ((Number) Arraylist.have(this.the).get()).floatValue());
                            Integer rgb5;
                            if (color4 != null) {
                                rgb5 = color4.getRGB();
                            } else {
                                rgb5 = null;
                            }
                            Integer intValue13 = rgb5;
                            if (intValue13 == null) {
                                Intrinsics.throwNpe();
                            }
                            int intValue14 = intValue13.intValue();
                            if (!StringsKt__StringsJVMKt.equals(this.to, "Random", true)) {
                                if (!StringsKt__StringsJVMKt.equals(this.to, "Sky", true)) {
                                    if (StringsKt__StringsJVMKt.equals(this.to, "CRainbow", true)) {
                                        rgb2 = intValue8;
                                    } else if (!StringsKt__StringsJVMKt.equals(this.to, "LiquidSlowly", true)) {
                                        if (!StringsKt__StringsJVMKt.equals(this.to, "Fade", true)) {
                                            if (!StringsKt__StringsJVMKt.equals(this.to, "DoubleColor", true)) {
                                                if (!StringsKt__StringsJVMKt.equals(this.to, "Gradinet", true)) {
                                                    rgb2 = this.have;
                                                } else {
                                                    intValue4 = ((Number) this.the.getRedValue().get()).intValue();

                                                    int intValue15 = ((Number) this.the.getGreenValue().get()).intValue();

                                                    Number number6 = (Number) this.the.getBlueValue().get();
                                                    Color color5 = new Color(intValue4, intValue15, number6.intValue(), 1);

                                                    int intValue16 = ((Number) Arraylist.t(this.the).get()).intValue();

                                                    intValue5 = ((Number) Arraylist.by(this.the).get()).intValue();

                                                    Number number7 = (Number) Arraylist.she(this.the).get();
                                                    Color color22 = new Color(intValue16, intValue5, number7.intValue(), 1);
                                                    double doubleValue3 = System.currentTimeMillis();

                                                    Color color6 =
                                                            RenderUtilities.be(
                                                                    color5,
                                                                    color22,
                                                                    Math.abs(
                                                                                    doubleValue3
                                                                                                    / ((Number) Arraylist.or(this.the).get()).intValue()
                                                                                            + module.getHigt()
                                                                                                    / this.be.getFontHeight())
                                                                            / 10);
                                                    Intrinsics.checkExpressionValueIsNotNull(color6, "");

                                                    rgb2 = color6.getRGB();
                                                }
                                            } else {
                                                rgb2 = rgb4;
                                            }
                                        } else {
                                            rgb2 = rgb3;
                                        }
                                    } else {
                                        rgb2 = intValue14;
                                    }
                                } else {
                                    rgb2 = intValue6;
                                }
                            } else {
                                rgb2 = rgb;
                            }
                        } else {
                            {
                                intValue4 = ((Number) Arraylist.we(this.the).get()).intValue();

                                int intValue18 = ((Number) Arraylist.his(this.the).get()).intValue();

                                Number number9 = (Number) Arraylist.from(this.the).get();

                                rgb2 = new Color(intValue4, intValue18, number9.intValue()).getRGB();
                            }
                        }
                        break;
                    }
                case -1332194002:
                    {
                        if ((text3.equals("background"))) {
                            intValue4 = ((Number) Arraylist.and(this.the).get()).intValue();
                            int intValue17 = ((Number) Arraylist.of(this.the).get()).intValue();
                            Number number8 = (Number) Arraylist.a(this.the).get();
                            rgb2 = new Color(intValue4, intValue17, number8.intValue()).getRGB();
                        } else {
                            {
                                intValue4 = ((Number) Arraylist.we(this.the).get()).intValue();

                                int intValue18 = ((Number) Arraylist.his(this.the).get()).intValue();

                                Number number9 = (Number) Arraylist.from(this.the).get();

                                rgb2 = new Color(intValue4, intValue18, number9.intValue()).getRGB();
                            }
                        }
                        break;
                    }
                default:
                    {
                        {
                            intValue4 = ((Number) Arraylist.we(this.the).get()).intValue();

                            int intValue18 = ((Number) Arraylist.his(this.the).get()).intValue();

                            Number number9 = (Number) Arraylist.from(this.the).get();

                            rgb2 = new Color(intValue4, intValue18, number9.intValue()).getRGB();
                        }
                        break;
                    }
            }

            RenderUtilities.of(floatValue7, floatValue8, floatValue3, floatValue4, rgb2);
        }

        GL11.glPopMatrix();
    }

    Arraylist$of(
            Arraylist process2,
            IFontRenderer iFontRenderer,
            float f,
            float floatValue,
            float floatValue2,
            int[] nArray,
            String text,
            int intValue) {
        super(0);
        this.the = process2;
        this.be = iFontRenderer;
        this.and = f;
        this.of = floatValue;
        this.a = floatValue2;
        this.in = nArray;
        this.to = text;
        this.have = intValue;
    }
}
