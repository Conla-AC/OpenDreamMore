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

final class ArraylistModuleTextRenderCallback extends Lambda implements Function0 {
    final Arraylist the;
    final float be;
    final float and;
    final int[] of;
    final IFontRenderer a;
    final float in;
    final String to;
    final int have;
    final int it;

    public Object invoke() {
        this.the();
        return Unit.INSTANCE;
    }

    public final void the() {
        int intValue;

        byte byteValue = 50;
        byte byteValue2 = 2;

        GL11.glPushMatrix();

        GL11.glTranslated(this.the.of(), this.the.a(), 0.0);
        Iterable iterable = Arraylist.the(this.the);

        int intValue2 = 0;

        for (Object value : iterable) {
            int intValue3 = intValue2++;

            if (intValue3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }

            Module module = (Module) value;

            float floatValue = -module.getSlide() - byteValue2;

            String text = (String) Arraylist.be(this.the).get();
            int rgb;
            if (text == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }

            String text2 = text.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(text2, "");
            text = text2;
            intValue = text.hashCode();

            int intValue4;

            int intValue5;
            switch (intValue) {
                case 108704142:
                    if (text.equals("round")) {
                        Color hsbColor = Color.getHSBColor(module.getHue(), this.be, this.and);
                        Intrinsics.checkExpressionValueIsNotNull(hsbColor, "");

                        rgb = hsbColor.getRGB();
                        intValue = this.of[0];

                        Number number = (Number) Arraylist.in(this.the).get();
                        intValue *= number.intValue() * byteValue;

                        int intValue6 = RenderUtilities.the(intValue, ((Number) Arraylist.to(this.the).get()).floatValue(), ((Number) Arraylist.have(this.the).get()).floatValue());

                        intValue = ((Number) Arraylist.it(this.the).get()).intValue();

                        float floatValue2 = ((Number) Arraylist.to(this.the).get()).floatValue();

                        float floatValue3 = ((Number) Arraylist.have(this.the).get()).floatValue();
                        intValue4 = this.of[0];

                        Number number2 = (Number) Arraylist.I(this.the).get();
                        int intValue7 = RenderUtilities.the(intValue, floatValue2, floatValue3, intValue4 * byteValue * number2.intValue());

                        int intValue8 = ((Number) this.the.getRedValue().get()).intValue();

                        intValue4 = ((Number) this.the.getGreenValue().get()).intValue();

                        int intValue9 = ((Number) this.the.getBlueValue().get()).intValue();

                        Number number3 = (Number) this.the.but().get();

                        int rgb2 =
                                ColorUtils.fade(
                                                new Color(intValue8, intValue4, intValue9, number3.intValue()),
                                                intValue3
                                                        * ((Number) Arraylist.that(this.the).get()).intValue(),
                                                100).getRGB();
                        this.of[0]--;

                        int intValue10 = ((Number) CustomColor.the.get()).intValue();

                        intValue4 = ((Number) CustomColor.be.get()).intValue();

                        Number number4 = (Number) CustomColor.and.get();

                        int rgb3 = new Color(intValue10, intValue4, number4.intValue()).getRGB();

                        int intValue11 = ((Number) CustomColor.the.get()).intValue();

                        intValue4 = ((Number) CustomColor.be.get()).intValue();

                        int intValue12 = ((Number) CustomColor.and.get()).intValue();

                        Number number5 = (Number) Arraylist.recoveredMethod_7c73b338f1bf(this.the).get();
                        Color color = new Color(intValue11, intValue4, intValue12, number5.intValue());

                        intValue4 = ((Number) CustomColor.of.get()).intValue();

                        int intValue13 = ((Number) CustomColor.a.get()).intValue();

                        intValue5 = ((Number) CustomColor.in.get()).intValue();

                        Number number6 = (Number) Arraylist.recoveredMethod_7c73b338f1bf(this.the).get();
                        Color color2 = new Color(intValue4, intValue13, intValue5, number6.intValue());
                        double doubleValue = System.currentTimeMillis();

                        Color color3 =
                                RenderUtilities.be(
                                        color,
                                        color2,
                                        Math.abs(doubleValue / ((Number) CustomColor.I.get()).intValue() + module.getHigt() / this.a.getFontHeight())
                                                / 10);
                        Intrinsics.checkExpressionValueIsNotNull(color3, "");

                        int rgb4 = color3.getRGB();

                        Color color4 =
                                ColorUtils.LiquidSlowly(
                                        System.nanoTime(),
                                        intValue3
                                                * ((Number) Arraylist.you(this.the).get()).intValue(),
                                        ((Number) Arraylist.to(this.the).get()).floatValue(),
                                        ((Number) Arraylist.have(this.the).get()).floatValue());
                        Integer rgb5;
                        if (color4 != null) {
                            rgb5 = color4.getRGB();
                        } else {
                            rgb5 = null;
                        }

                        Integer intValue14 = rgb5;
                        if (intValue14 == null) {
                            Intrinsics.throwNpe();
                        }

                        int intValue15 = intValue14.intValue();

                        boolean flag = StringsKt__StringsJVMKt.equals((String) Arraylist.he(this.the).get(), "right", true);
                        int intValue16;
                        if (!flag) {
                            intValue16 = 0 + ((Number) Arraylist.with(this.the).get()).intValue();
                        } else {
                            intValue16 = byteValue2 + ((Number) Arraylist.with(this.the).get()).intValue();
                        }

                        double doubleValue2 = floatValue - intValue16;
                        double doubleValue3 = module.getHigt() - (intValue3 != 0 ? 0 : 1);
                        ListValue listValue = Arraylist.he(this.the);
                        double doubleValue4;
                        if (!StringsKt__StringsJVMKt.equals((String) listValue.get(), "right", true)) {
                            doubleValue4 = 1.0;
                        } else {
                            doubleValue4 = -2.0F;
                        }

                        double doubleValue5 = module.getHigt() + this.in;
                        int rgb6;
                        if (!StringsKt__StringsJVMKt.equals(this.to, "Random", true)) {
                            if (!StringsKt__StringsJVMKt.equals(this.to, "Sky", true)) {
                                if (!StringsKt__StringsJVMKt.equals(this.to, "CRainbow", true)) {
                                    if (!StringsKt__StringsJVMKt.equals(this.to, "LiquidSlowly", true)) {
                                        if (!StringsKt__StringsJVMKt.equals(this.to, "Fade", true)) {
                                            if (StringsKt__StringsJVMKt.equals(this.to, "DoubleColor", true)) {
                                                rgb6 = rgb4;
                                            } else {
                                                if (!StringsKt__StringsJVMKt.equals(this.to, "CustomHUD", true)) {
                                                    if (StringsKt__StringsJVMKt.equals(this.to, "Gradinet", true)) {
                                                        int intValue17 = ((Number) Arraylist.on(this.the).get()).intValue();

                                                        int intValue18 = ((Number) Arraylist.recoveredMethod_0a6b16dc7a0f(this.the).get()).intValue();

                                                        Number number7 = (Number) Arraylist.say(this.the).get();
                                                        Color color5 = new Color(intValue17, intValue18, number7.intValue());

                                                        intValue18 = ((Number) Arraylist.recoveredMethod_72fd9467d648(this.the).get()).intValue();

                                                        int intValue19 = ((Number) Arraylist.they(this.the).get()).intValue();

                                                        Number number8 = (Number) Arraylist.at(this.the).get();
                                                        Color color22 = new Color(intValue18, intValue19, number8.intValue());
                                                        double doubleValue6 = intValue3;

                                                        Color color6 = RenderUtilities.be(color5, color22, doubleValue6 * ((Number) Arraylist.but(this.the).get()).floatValue());
                                                        Intrinsics.checkExpressionValueIsNotNull(color6, "");

                                                        rgb6 = color6.getRGB();
                                                    } else {
                                                        rgb6 = this.have;
                                                    }
                                                } else {
                                                    rgb6 = rgb3;
                                                }
                                            }
                                        } else {
                                            rgb6 = rgb2;
                                        }
                                    } else {
                                        rgb6 = intValue15;
                                    }
                                } else {
                                    rgb6 = intValue7;
                                }
                            } else {
                                rgb6 = intValue6;
                            }
                        } else {
                            rgb6 = rgb;
                        }

                        RenderUtilities.the(doubleValue2, doubleValue3, doubleValue4, doubleValue5, rgb6, this.it);
                        continue;
                    }
                    break;
                case 89650992:
                    if (text.equals("gradient")) {
                        Color hsbColor2 = Color.getHSBColor(module.getHue(), this.be, this.and);
                        Intrinsics.checkExpressionValueIsNotNull(hsbColor2, "");

                        rgb = hsbColor2.getRGB();
                        intValue = this.of[0];

                        Number number9 = (Number) Arraylist.in(this.the).get();
                        intValue *= number9.intValue() * byteValue;

                        int intValue20 =
                                RenderUtilities.the(intValue, ((Number) Arraylist.to(this.the).get()).floatValue(), ((Number) Arraylist.have(this.the).get()).floatValue());

                        intValue = ((Number) Arraylist.it(this.the).get()).intValue();

                        float floatValue4 = ((Number) Arraylist.to(this.the).get()).floatValue();

                        float floatValue5 = ((Number) Arraylist.have(this.the).get()).floatValue();
                        intValue4 = this.of[0];

                        Number number10 = (Number) Arraylist.I(this.the).get();
                        int intValue21 = RenderUtilities.the(intValue, floatValue4, floatValue5, intValue4 * byteValue * number10.intValue());

                        int intValue22 = ((Number) this.the.getRedValue().get()).intValue();

                        intValue4 = ((Number) this.the.getGreenValue().get()).intValue();

                        int intValue23 = ((Number) this.the.getBlueValue().get()).intValue();

                        Number number11 = (Number) this.the.but().get();

                        int rgb7 =
                                ColorUtils.fade(
                                                new Color(intValue22, intValue4, intValue23, number11.intValue()),
                                                intValue3
                                                        * ((Number) Arraylist.that(this.the).get()).intValue(),
                                                100).getRGB();
                        this.of[0]--;

                        int intValue24 = ((Number) CustomColor.the.get()).intValue();

                        intValue4 = ((Number) CustomColor.be.get()).intValue();

                        int intValue25 = ((Number) CustomColor.and.get()).intValue();

                        Number number12 = (Number) Arraylist.recoveredMethod_7c73b338f1bf(this.the).get();
                        Color color7 = new Color(intValue24, intValue4, intValue25, number12.intValue());

                        intValue4 = ((Number) CustomColor.of.get()).intValue();

                        int intValue26 = ((Number) CustomColor.a.get()).intValue();

                        intValue5 = ((Number) CustomColor.in.get()).intValue();

                        Number number13 = (Number) Arraylist.recoveredMethod_7c73b338f1bf(this.the).get();
                        Color color23 = new Color(intValue4, intValue26, intValue5, number13.intValue());
                        double doubleValue7 = System.currentTimeMillis();

                        Color color8 =
                                RenderUtilities.be(
                                        color7,
                                        color23,
                                        Math.abs(doubleValue7 / ((Number) CustomColor.I.get()).intValue() + module.getHigt() / this.a.getFontHeight())
                                                / 10);
                        Intrinsics.checkExpressionValueIsNotNull(color8, "");

                        int rgb8 = color8.getRGB();

                        Color color9 =
                                ColorUtils.LiquidSlowly(
                                        System.nanoTime(),
                                        intValue3
                                                * ((Number) Arraylist.you(this.the).get()).intValue(),
                                        ((Number) Arraylist.to(this.the).get()).floatValue(),
                                        ((Number) Arraylist.have(this.the).get()).floatValue());
                        Integer rgb9;
                        if (color9 != null) {
                            rgb9 = color9.getRGB();
                        } else {
                            rgb9 = null;
                        }

                        Integer intValue27 = rgb9;
                        if (intValue27 == null) {
                            Intrinsics.throwNpe();
                        }

                        int intValue28 = intValue27.intValue();
                        ListValue listValue2 = Arraylist.he(this.the);
                        int intValue29;
                        if (!StringsKt__StringsJVMKt.equals((String) listValue2.get(), "right", true)) {
                            intValue29 = 0 + ((Number) Arraylist.with(this.the).get()).intValue();
                        } else {
                            intValue29 = byteValue2 + ((Number) Arraylist.with(this.the).get()).intValue();
                        }

                        double doubleValue8 = floatValue - intValue29;
                        double doubleValue9 = module.getHigt() - (intValue3 != 0 ? 0 : 1);
                        ListValue listValue3 = Arraylist.he(this.the);
                        double doubleValue10;
                        if (!StringsKt__StringsJVMKt.equals((String) listValue3.get(), "right", true)) {
                            doubleValue10 = 1.0;
                        } else {
                            doubleValue10 = -2.0F;
                        }

                        float floatValue6;
                        int rgb10;

                        floatValue6 = module.getHigt() + this.in;
                        if (!StringsKt__StringsJVMKt.equals(this.to, "Random", true)) {
                            if (!StringsKt__StringsJVMKt.equals(this.to, "Sky", true)) {
                                if (!StringsKt__StringsJVMKt.equals(this.to, "CRainbow", true)) {
                                    if (!StringsKt__StringsJVMKt.equals(this.to, "LiquidSlowly", true)) {
                                        if (!StringsKt__StringsJVMKt.equals(this.to, "Fade", true)) {
                                            if (!StringsKt__StringsJVMKt.equals(this.to, "DoubleColor", true)) {
                                                if (!StringsKt__StringsJVMKt.equals(this.to, "Gradinet", true)) {
                                                    rgb10 = this.have;
                                                } else {
                                                    int intValue30 = ((Number) Arraylist.on(this.the).get()).intValue();

                                                    int intValue31 = ((Number) Arraylist.recoveredMethod_0a6b16dc7a0f(this.the).get()).intValue();

                                                    Number number14 = (Number) Arraylist.say(this.the).get();
                                                    Color color10 = new Color(intValue30, intValue31, number14.intValue());

                                                    intValue31 = ((Number) Arraylist.recoveredMethod_72fd9467d648(this.the).get()).intValue();

                                                    int intValue32 = ((Number) Arraylist.they(this.the).get()).intValue();

                                                    Number number15 = (Number) Arraylist.at(this.the).get();
                                                    Color color24 = new Color(intValue31, intValue32, number15.intValue());
                                                    double doubleValue11 = intValue3;

                                                    Color color11 = RenderUtilities.be(color10, color24, doubleValue11 * ((Number) Arraylist.but(this.the).get()).floatValue());
                                                    Intrinsics.checkExpressionValueIsNotNull(color11, "");

                                                    rgb10 = color11.getRGB();
                                                }

                                            } else {
                                                rgb10 = rgb8;
                                            }
                                        } else {
                                            rgb10 = rgb7;
                                        }
                                    } else {
                                        rgb10 = intValue28;
                                    }
                                } else {
                                    rgb10 = intValue21;
                                }
                            } else {
                                rgb10 = intValue20;
                            }
                        } else {
                            rgb10 = rgb;
                        }

                        RenderUtilities.the(doubleValue8, doubleValue9, doubleValue10, floatValue6, rgb10, this.it);
                        continue;
                    }
                    break;
                case 3556653:
                    if (text.equals("text")) {
                        Color hsbColor3 = Color.getHSBColor(module.getHue(), this.be, this.and);
                        Intrinsics.checkExpressionValueIsNotNull(hsbColor3, "");

                        rgb = hsbColor3.getRGB();
                        intValue = this.of[0];

                        Number number16 = (Number) Arraylist.in(this.the).get();
                        intValue *= number16.intValue() * byteValue;

                        int intValue33 =
                                RenderUtilities.the(intValue, ((Number) Arraylist.to(this.the).get()).floatValue(), ((Number) Arraylist.have(this.the).get()).floatValue());

                        intValue = ((Number) Arraylist.it(this.the).get()).intValue();

                        float floatValue7 = ((Number) Arraylist.to(this.the).get()).floatValue();

                        float floatValue8 = ((Number) Arraylist.have(this.the).get()).floatValue();
                        intValue4 = this.of[0];

                        Number number17 = (Number) Arraylist.I(this.the).get();
                        int intValue34 = RenderUtilities.the(intValue, floatValue7, floatValue8, intValue4 * byteValue * number17.intValue());

                        int intValue35 = ((Number) this.the.getRedValue().get()).intValue();

                        intValue4 = ((Number) this.the.getGreenValue().get()).intValue();

                        int intValue36 = ((Number) this.the.getBlueValue().get()).intValue();

                        Number number18 = (Number) this.the.but().get();
                        Color color12 = new Color(intValue35, intValue4, intValue36, number18.intValue());

                        int intValue37 = intValue3 * ((Number) Arraylist.that(this.the).get()).intValue();

                        int intValue38;

                        int rgb11 = ColorUtils.fade(color12, intValue37, 100).getRGB();
                        this.of[0]--;

                        int intValue39 = ((Number) CustomColor.the.get()).intValue();

                        intValue38 = ((Number) CustomColor.be.get()).intValue();

                        int intValue40 = ((Number) CustomColor.and.get()).intValue();

                        Number number19 = (Number) Arraylist.recoveredMethod_7c73b338f1bf(this.the).get();
                        Color color13 = new Color(intValue39, intValue38, intValue40, number19.intValue());

                        intValue38 = ((Number) CustomColor.of.get()).intValue();

                        int intValue41 = ((Number) CustomColor.a.get()).intValue();

                        intValue5 = ((Number) CustomColor.in.get()).intValue();

                        Number number20 = (Number) Arraylist.recoveredMethod_7c73b338f1bf(this.the).get();
                        Color color25 = new Color(intValue38, intValue41, intValue5, number20.intValue());
                        double doubleValue12 = System.currentTimeMillis();

                        Color color14 =
                                RenderUtilities.be(
                                        color13,
                                        color25,
                                        Math.abs(doubleValue12 / ((Number) CustomColor.I.get()).intValue() + module.getHigt() / this.a.getFontHeight())
                                                / 10);
                        Intrinsics.checkExpressionValueIsNotNull(color14, "");

                        int rgb12 = color14.getRGB();

                        Color color15 =
                                ColorUtils.LiquidSlowly(
                                        System.nanoTime(),
                                        intValue3
                                                * ((Number) Arraylist.you(this.the).get()).intValue(),
                                        ((Number) Arraylist.to(this.the).get()).floatValue(),
                                        ((Number) Arraylist.have(this.the).get()).floatValue());
                        Integer rgb13;
                        if (color15 != null) {
                            rgb13 = color15.getRGB();
                        } else {
                            rgb13 = null;
                        }

                        Integer intValue42 = rgb13;
                        if (intValue42 == null) {
                            Intrinsics.throwNpe();
                        }

                        int intValue43 = intValue42.intValue();
                        ListValue listValue4 = Arraylist.he(this.the);
                        byte byteValue3;
                        if (!StringsKt__StringsJVMKt.equals((String) listValue4.get(), "right", true)) {
                            byteValue3 = byteValue2;
                        } else {
                            byteValue3 = 3;
                        }

                        float floatValue9 = floatValue - byteValue3;
                        float higt = module.getHigt();
                        ListValue listValue5 = Arraylist.he(this.the);
                        float floatValue10;
                        if (!StringsKt__StringsJVMKt.equals((String) listValue5.get(), "right", true)) {
                            floatValue10 = 0.0F;
                        } else {

                            floatValue10 = -1.0F;
                        }

                        float floatValue11 = module.getHigt() + this.in;
                        int rgb14;
                        if (!StringsKt__StringsJVMKt.equals(this.to, "Random", true)) {
                            if (!StringsKt__StringsJVMKt.equals(this.to, "Sky", true)) {
                                if (!StringsKt__StringsJVMKt.equals(this.to, "CRainbow", true)) {
                                    if (!StringsKt__StringsJVMKt.equals(this.to, "LiquidSlowly", true)) {
                                        if (!StringsKt__StringsJVMKt.equals(this.to, "Fade", true)) {
                                            if (!StringsKt__StringsJVMKt.equals(this.to, "DoubleColor", true)) {
                                                if (!StringsKt__StringsJVMKt.equals(this.to, "Gradinet", true)) {
                                                    rgb14 = this.have;
                                                } else {
                                                    int intValue44 = ((Number) Arraylist.on(this.the).get()).intValue();

                                                    int intValue45 = ((Number) Arraylist.recoveredMethod_0a6b16dc7a0f(this.the).get()).intValue();

                                                    Number number21 = (Number) Arraylist.say(this.the).get();
                                                    Color color16 = new Color(intValue44, intValue45, number21.intValue());

                                                    intValue45 = ((Number) Arraylist.recoveredMethod_72fd9467d648(this.the).get()).intValue();

                                                    int intValue46 = ((Number) Arraylist.they(this.the).get()).intValue();

                                                    Number number22 = (Number) Arraylist.at(this.the).get();
                                                    Color color26 = new Color(intValue45, intValue46, number22.intValue());
                                                    double doubleValue13 = intValue3;

                                                    Color color17 = RenderUtilities.be(color16, color26, doubleValue13 * ((Number) Arraylist.but(this.the).get()).floatValue());
                                                    Intrinsics.checkExpressionValueIsNotNull(color17, "");

                                                    rgb14 = color17.getRGB();
                                                }
                                            } else {
                                                rgb14 = rgb12;
                                            }
                                        } else {
                                            rgb14 = rgb11;
                                        }
                                    } else {
                                        rgb14 = intValue43;
                                    }
                                } else {
                                    rgb14 = intValue34;
                                }
                            } else {
                                rgb14 = intValue33;
                            }
                        } else {
                            rgb14 = rgb;
                        }

                        RenderUtilities.be(floatValue9, higt, floatValue10, floatValue11, rgb14);
                        continue;
                    }
                    break;
                case -1332194002:
                    if (text.equals("background")) {
                        int intValue47 = ((Number) Arraylist.and(this.the).get()).intValue();

                        intValue4 = ((Number) Arraylist.of(this.the).get()).intValue();

                        Number number23 = (Number) Arraylist.a(this.the).get();

                        new Color(intValue47, intValue4, number23.intValue()).getRGB();
                        continue;
                    }
            }

            int intValue48 = ((Number) Arraylist.we(this.the).get()).intValue();

            intValue4 = ((Number) Arraylist.his(this.the).get()).intValue();

            Number number24 = (Number) Arraylist.from(this.the).get();

            new Color(intValue48, intValue4, number24.intValue()).getRGB();
        }

        GL11.glPopMatrix();
        this.of[0] = 0;
    }

    ArraylistModuleTextRenderCallback(
            Arraylist process2,
            float f,
            float floatValue,
            int[] nArray,
            IFontRenderer iFontRenderer,
            float floatValue2,
            String text,
            int intValue,
            int intValue2) {
        super(0);
        this.the = process2;
        this.be = f;
        this.and = floatValue;
        this.of = nArray;
        this.a = iFontRenderer;
        this.in = floatValue2;
        this.to = text;
        this.have = intValue;
        this.it = intValue2;
    }
}
