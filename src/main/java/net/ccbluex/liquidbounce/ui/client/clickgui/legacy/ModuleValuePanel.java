package net.ccbluex.liquidbounce.ui.client.clickgui.legacy;

import java.awt.Color;
import java.util.HashMap;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategoryFilter;
import net.ccbluex.liquidbounce.features.module.modules.render.ClickGUI;
import net.ccbluex.liquidbounce.features.module.modules.render.HUD;
import net.ccbluex.liquidbounce.render.ColorRenderMathUtils;
import net.ccbluex.liquidbounce.render.RenderUtils;
import net.ccbluex.liquidbounce.ui.animation.Animation;
import net.ccbluex.liquidbounce.ui.animation.AnimationDirection;
import net.ccbluex.liquidbounce.ui.animation.QuadraticEaseInOutValue;
import net.ccbluex.liquidbounce.ui.animation.QuadraticEaseOut;
import net.ccbluex.liquidbounce.ui.client.clickgui.ClickGuiInputEvent;
import net.ccbluex.liquidbounce.ui.client.clickgui.components.AbstractGuiInput;
import net.ccbluex.liquidbounce.ui.font.managed.families.sf.SfFont14;
import net.ccbluex.liquidbounce.ui.font.managed.families.sf.SfFont16;
import net.ccbluex.liquidbounce.ui.font.managed.families.sf.SfFont18;
import net.ccbluex.liquidbounce.ui.font.managed.families.sf_bold.SfBoldFont18;
import net.ccbluex.liquidbounce.utils.MathUtils;
import net.ccbluex.liquidbounce.utils.render.ShapeRenderer;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.TextValue;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import org.lwjgl.opengl.GL11;

public class ModuleValuePanel extends AbstractGuiInput {
    public static float be;
    private final Module you;
    public Animation and;
    private final HashMap<Module, Animation[]> he;
    private final HashMap<IntegerValue, Float> with;
    private final HashMap<IntegerValue, Animation[]> on;
    private final HashMap<FloatValue, Float> recoveredField_7cdd1745e742;
    private final HashMap<FloatValue, Animation[]> say;
    private final HashMap<BoolValue, Animation[]> recoveredField_d43592294b41;
    private final HashMap<ListValue, Animation[]> they;
    private final HashMap<ListValue, Boolean> at;
    private final HashMap<ListValue, HashMap<String, Animation>> but;
    public Module of;
    public Value a;
    public float in;
    public float to;
    public float have;
    public float it;
    public float I;
    public int that;
    public double recoveredField_b1d627ac1f3b;
    private TextInputField we;
    private TextValue his;
    private boolean from;

    public ModuleValuePanel(Module module) {
        this.he = new HashMap();
        this.with = new HashMap();
        this.on = new HashMap();
        this.recoveredField_7cdd1745e742 = new HashMap();
        this.say = new HashMap();
        this.recoveredField_d43592294b41 = new HashMap();
        this.they = new HashMap();
        this.at = new HashMap();
        this.but = new HashMap();
        this.you = module;

        Animation[] someoneArray =
                new Animation[] {
                    new QuadraticEaseInOutValue(250, 1.0, AnimationDirection.BACKWARDS),
                    new QuadraticEaseOut(225, 1.0, AnimationDirection.BACKWARDS)
                };

        this.he.put(module, someoneArray);

        for (Value value2 : module.getValues()) {
            if (value2 instanceof FloatValue) {
                this.recoveredField_7cdd1745e742.put((FloatValue) value2, Float.valueOf(0.0f));

                Animation[] someoneArray2 =
                        new Animation[] {
                            new QuadraticEaseOut(250, 1.0, AnimationDirection.BACKWARDS),
                            new QuadraticEaseOut(200, 1.0, AnimationDirection.BACKWARDS)
                        };

                this.say.put((FloatValue) value2, someoneArray2);
            }
            if (value2 instanceof IntegerValue) {
                this.with.put((IntegerValue) value2, Float.valueOf(0.0f));

                Animation[] someoneArray3 =
                        new Animation[] {
                            new QuadraticEaseOut(250, 1.0, AnimationDirection.BACKWARDS),
                            new QuadraticEaseOut(200, 1.0, AnimationDirection.BACKWARDS)
                        };

                this.on.put((IntegerValue) value2, someoneArray3);
            }
            if (value2 instanceof BoolValue) {
                Animation[] someoneArray4 =
                        new Animation[] {
                            new QuadraticEaseOut(225, 1.0, AnimationDirection.BACKWARDS),
                            new QuadraticEaseOut(200, 1.0, AnimationDirection.BACKWARDS)
                        };

                this.recoveredField_d43592294b41.put((BoolValue) value2, someoneArray4);
            }
            if (!(value2 instanceof ListValue)) continue;
            ListValue listValue = (ListValue) value2;

            this.at.put(listValue, false);

            Animation[] someoneArray5 =
                    new Animation[] {
                        new QuadraticEaseOut(225, 1.0, AnimationDirection.BACKWARDS),
                        new QuadraticEaseInOutValue(250, 1.0, AnimationDirection.BACKWARDS)
                    };

            this.they.put(listValue, someoneArray5);
            HashMap<String, Animation> hashMap = new HashMap<String, Animation>();

            String[] stringArray = listValue.getValues();
            int length = stringArray.length;
            for (int i = 0; i < length; i -= 2) {
                hashMap.put(stringArray[i], new QuadraticEaseOut(225, 1.0, AnimationDirection.BACKWARDS));
                i += 3;
            }

            this.but.put(listValue, hashMap);
        }
    }

    @Override
    public void the() {}

    @Override
    public void the(char c, int intValue) {
        if (this.we != null) {
            if (intValue == 1) {
                Object value = null;

                this.we = (TextInputField) value;
                Object value2 = null;

                this.his = (TextValue) value2;
                return;
            }

            this.we.the(c, intValue);

            String text = this.we.be();

            ((Value) this.his).set(text);
        }
    }

    public void the(
            int intValue, int intValue2, int intValue3, ClickGuiInputEvent clickGuiInputEvent) {
        String text;

        byte byteValue = 2;

        Class<HUD> type = HUD.class;

        HUD hud = (HUD) LiquidBounce.moduleManager.requireModule(type);

        Color color = new Color(255, 255, 255, this.that);
        Color color2 = new Color(48, 50, 55, this.that);

        new Color(52, 52, 52, this.that);
        Color color3 = RenderUtils.and(color2, 0.8F);
        Color[] colorArray = new Color[byteValue];

        text = (String) ClickGUI.the.get();

        boolean flag = text.equalsIgnoreCase("Color");
        Color color4 = new Color(ClickGUI.be());

        colorArray = new Color[] {color4, color4};
        Color color5 = colorArray[0];
        float that = this.that;

        int intValue4;

        Color color6 = RenderUtils.be(color5, that / 255.0F);
        Color color7 = colorArray[1];
        float that2 = this.that;

        Color color8 = RenderUtils.be(color7, that2 / 255.0F);
        double doubleValue = 0.0;
        Module module = this.you;

        for (Value value : module.getValues()) {
            float floatValue = (float) MathUtils.roundToHalf(this.to + doubleValue * this.it);
            if (value instanceof FloatValue) {
                FloatValue floatValue2 = (FloatValue) value;

                double doubleValue2 = ((Float) floatValue2.getValue()).floatValue();

                String charSequence = Float.toString((float) MathUtils.round(doubleValue2, Double.longBitsToDouble(9153836458608175350L >>> 7681)));

                float floatValue3 = SfFont18.RENDERER.the("" + floatValue2.getName() + ": ");
                float floatValue4 = SfFont18.RENDERER.the(charSequence);
                float floatValue5 = this.in + this.have / 2.0F - (floatValue3 + floatValue4) / 2.0F;
                float floatValue6 = floatValue + SfFont18.RENDERER.the(this.it) - SfFont18.RENDERER.the(this.it) / 2.0F + 1.0F;
                GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);

                SfFont18.RENDERER.the("" + floatValue2.getName() + ": ", floatValue5, floatValue6, color.getRGB());
                GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
                SfBoldFont18.RENDERER.the(charSequence, floatValue5 + floatValue3, floatValue6, color.getRGB());
                Animation animation = this.say.get(floatValue2)[0];
                Animation animation2 = this.say.get(floatValue2)[1];
                float have = this.have - 10.0F;

                boolean flag2 = this.the(floatValue + 17.0F) && RenderUtils.the(this.in + 5.0F, floatValue + 17.0F, have, 6.0F, intValue, intValue2);
                if (clickGuiInputEvent == ClickGuiInputEvent.RELEASE) {
                    Object value2 = null;
                    this.a = (Value) value2;
                }

                animation.be(!flag2 && this.a != floatValue2 ? AnimationDirection.BACKWARDS : AnimationDirection.FORWARDS);

                animation2.be(this.a == floatValue2 ? AnimationDirection.FORWARDS : AnimationDirection.BACKWARDS);
                if (clickGuiInputEvent == ClickGuiInputEvent.CLICK && flag2 && intValue3 == 0) {
                    this.a = floatValue2;
                }

                double doubleValue3 = ((Float) floatValue2.getValue()).floatValue();
                if (this.a != null && this.a == value) {
                    double doubleValue4 = Math.min(1.0F, Math.max(0.0F, (intValue - (this.in + 5.0F)) / have)) * (floatValue2.and() - floatValue2.be()) + floatValue2.be();
                    Double doubleValue5 = doubleValue4;
                    floatValue2.the(doubleValue5);
                }

                float floatValue7 = (float)((doubleValue3 - floatValue2.be()) / (floatValue2.and() - floatValue2.be()));
                HashMap recoveredField_7cdd1745e742 = this.recoveredField_7cdd1745e742;
                double doubleValue6 = have * floatValue7;

                double doubleValue7 = this.recoveredField_7cdd1745e742.get(floatValue2).floatValue();

                recoveredField_7cdd1745e742.put(floatValue2, (float) RenderUtils.be(doubleValue6, doubleValue7, Double.longBitsToDouble(2295935090033478861L << 23297)));

                float floatValue8 = floatValue + 18.0F;

                ShapeRenderer.the(
                        this.in + 5.0F,
                        floatValue8,
                        have,
                        3.0F,
                        1.5F,
                        ColorRenderMathUtils.the(color3, (float)(Double.longBitsToDouble(6922933346438349147L << 10945 ^ -1403780426L) + 0.2D * animation.have())));

                ShapeRenderer.the(this.in + 5.0F, floatValue8, Math.max(4.0F, this.recoveredField_7cdd1745e742.get(floatValue2).floatValue()), 3.0F, 1.5F, !flag ? color : color8);
                ColorRenderMathUtils.the(0.0F);

                ColorRenderMathUtils.the(
                        this.in
                                + 4.0F
                                + Math.max(4.0F, this.recoveredField_7cdd1745e742.get(floatValue2).floatValue()),
                        floatValue8 + 1.5F,
                        6.0F,
                        Color.BLACK,
                        0.3F);

                double doubleValue8 = this.in + 4.0F + Math.max(4.0F, this.recoveredField_7cdd1745e742.get(floatValue2).floatValue());

                double doubleValue9 = floatValue8 + 1.5F;

                ColorRenderMathUtils.the(doubleValue8, doubleValue9, 3.75F, !flag ? color.getRGB() : color8.getRGB());
                doubleValue += 0.5D;
            }

            if (value instanceof IntegerValue) {
                IntegerValue integerValue = (IntegerValue) value;

                String charSequence2 = Float.toString((float) MathUtils.round(((Integer) integerValue.getValue()).intValue(), 1.0));

                float floatValue9 = SfFont18.RENDERER.the("" + integerValue.getName() + ": ");
                float floatValue10 = SfFont18.RENDERER.the(charSequence2);
                float floatValue11 = this.in + this.have / 2.0F - (floatValue9 + floatValue10) / 2.0F;
                float floatValue12 = floatValue + SfFont18.RENDERER.the(this.it) - SfFont18.RENDERER.the(this.it) / 2.0F + 1.0F;
                GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);

                SfFont18.RENDERER.the("" + integerValue.getName() + ": ", floatValue11, floatValue12, color.getRGB());
                GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
                SfBoldFont18.RENDERER.the(charSequence2, floatValue11 + floatValue9, floatValue12, color.getRGB());
                Animation animation3 = this.on.get(integerValue)[0];
                Animation animation4 = this.on.get(integerValue)[1];
                float have2 = this.have - 10.0F;

                boolean flag3 = this.the(floatValue + 17.0F) && RenderUtils.the(this.in + 5.0F, floatValue + 17.0F, have2, 6.0F, intValue, intValue2);
                if (clickGuiInputEvent == ClickGuiInputEvent.RELEASE) {
                    Object value3 = null;
                    this.a = (Value) value3;
                }

                animation3.be(!flag3 && this.a != integerValue ? AnimationDirection.BACKWARDS : AnimationDirection.FORWARDS);

                animation4.be(this.a == integerValue ? AnimationDirection.FORWARDS : AnimationDirection.BACKWARDS);
                if (clickGuiInputEvent == ClickGuiInputEvent.CLICK && flag3 && intValue3 == 0) {
                    this.a = integerValue;
                }

                double doubleValue10 = ((Integer) integerValue.getValue()).intValue();
                if (this.a != null && this.a == value) {
                    double doubleValue11 = Math.min(1.0F, Math.max(0.0F, (intValue - (this.in + 5.0F)) / have2)) * (integerValue.and() - integerValue.be()) + integerValue.be();
                    Double doubleValue12 = doubleValue11;
                    integerValue.the(doubleValue12);
                }

                float floatValue13 = (float)((doubleValue10 - integerValue.be()) / (integerValue.and() - integerValue.be()));
                HashMap with = this.with;
                double doubleValue13 = have2 * floatValue13;

                with.put(integerValue, (float) RenderUtils.be(doubleValue13, this.with.get(integerValue).floatValue(), 0.1D));

                float floatValue14 = floatValue + 18.0F;

                ShapeRenderer.the(
                        this.in + 5.0F,
                        floatValue14,
                        have2,
                        3.0F,
                        1.5F,
                        ColorRenderMathUtils.the(
                                color3,
                                (float)
                                        (Double.longBitsToDouble(4600877379522687793L - (1573625269L - (740005186L << 20801)))
                                                + Double.longBitsToDouble(4596373779694328218L >>> 14401 << 12993)
                                                        * animation3.have())));

                ShapeRenderer.the(this.in + 5.0F, floatValue14, Math.max(4.0F, this.with.get(integerValue).floatValue()), 3.0F, 1.5F, !flag ? color : color8);
                ColorRenderMathUtils.the(0.0F);

                ColorRenderMathUtils.the(this.in + 4.0F + Math.max(4.0F, this.with.get(integerValue).floatValue()), floatValue14 + 1.5F, 6.0F, Color.BLACK, 0.3F);

                double doubleValue14 = this.in + 4.0F + Math.max(4.0F, this.with.get(integerValue).floatValue());
                double doubleValue15 = floatValue14 + 1.5F;

                ColorRenderMathUtils.the(doubleValue14, doubleValue15, 3.75F, !flag ? color.getRGB() : color8.getRGB());
                doubleValue += 0.5D;
            }

            if (value instanceof BoolValue || value instanceof BoolValue) {
                BoolValue boolValue;
                Animation animation5;
                Animation animation6;
                float floatValue15;
                boolean flag4;

                boolValue = (BoolValue) value;
                animation5 = this.recoveredField_d43592294b41.get(boolValue)[0];
                animation6 = this.recoveredField_d43592294b41.get(boolValue)[1];
                RenderUtils.the();
                OpenGlHelper.func_148821_a(770, 771, 1, 0);
                GlStateManager.func_179147_l();
                SfFont18.RENDERER.the(boolValue.getName(), (float)((int) MathUtils.roundToHalf(this.in + 4.0F)), floatValue + 5.0F, color.getRGB());
                floatValue15 = 16.0F;
                if (this.the(floatValue + SfFont18.RENDERER.the(this.it) - 1.0F)
                        && RenderUtils.the(this.in + this.have - (floatValue15 + 6.0F), floatValue + SfFont18.RENDERER.the(this.it) - 1.0F, floatValue15, 8.0F, intValue, intValue2)) {
                    flag4 = true;

                } else {
                    flag4 = false;
                }

                boolean flag5 = flag4;

                animation6.be(!flag5 ? AnimationDirection.BACKWARDS : AnimationDirection.FORWARDS);
                if (clickGuiInputEvent == ClickGuiInputEvent.CLICK && flag5 && intValue3 == 0) {
                    boolean flag6;

                    boolean flag7 = (Boolean) boolValue.get();
                    if (flag7) {
                        flag6 = false;
                    } else {
                        flag6 = true;
                    }

                    Boolean flag8 = flag6;
                    boolValue.set(flag8);
                }

                animation5.be(!((Boolean) boolValue.get()) ? AnimationDirection.BACKWARDS : AnimationDirection.FORWARDS);
                RenderUtils.the();
                Color color9;
                if (!flag) {
                    color9 = RenderUtils.the(color, 0.8F);
                } else {
                    color9 = RenderUtils.be(color6, 0.8F);
                }

                Color color22 = color9;

                ShapeRenderer.the(
                        this.in + this.have - (floatValue15 + 5.5F),
                        floatValue + SfFont18.RENDERER.the(this.it) + 2.0F,
                        floatValue15,
                        4.5F,
                        2.0F,
                        RenderUtils.the(RenderUtils.be(color3, 0.5F), color22, (float) animation5.have()));
                RenderUtils.the(
                        (float)
                                (this.in
                                        + this.have
                                        - (floatValue15 + 3.0F)
                                        + (floatValue15 - 5.0F) * animation5.have()),
                        floatValue + SfFont18.RENDERER.the(this.it) + 4.0F,
                        6.0F,
                        Color.BLACK,
                        0.3F);
                RenderUtils.the();
                ShapeRenderer.the(
                        (float)
                                (this.in
                                        + this.have
                                        - (floatValue15 + 6.0F)
                                        + (floatValue15 - 5.0F) * animation5.have()),
                        floatValue + SfFont18.RENDERER.the(this.it) + 1.0F,
                        6.5F,
                        6.5F,
                        3.0F,
                        color);
            }

            if (value instanceof ListValue) {
                ListValue listValue;
                Animation animation7;
                Animation someone2;
                boolean flag9;

                listValue = (ListValue) value;
                animation7 = this.they.get(listValue)[0];
                someone2 = this.they.get(listValue)[1];

                if (this.the(floatValue + 5.0F)
                        && RenderUtils.the(this.in + 5.0F, floatValue + 5.0F, this.have - 10.0F, this.it + 7.0F, intValue, intValue2)) {
                    flag9 = true;
                } else {
                    flag9 = false;
                }

                boolean flag10 = flag9;
                if (clickGuiInputEvent == ClickGuiInputEvent.CLICK && flag10 && intValue3 == 1) {
                    HashMap entries = this.at;

                    entries.put(listValue, !this.at.get(listValue));
                }

                animation7.be(!flag10 ? AnimationDirection.BACKWARDS : AnimationDirection.FORWARDS);

                someone2.be(this.at.get(listValue) ? AnimationDirection.FORWARDS : AnimationDirection.BACKWARDS);
                float floatValue16 = (listValue.getValues().length - 1) * this.it;
                ShapeRenderer.the(
                        this.in + 5.0F,
                        (float) (floatValue + this.it + 2.0F + 12.0D * someone2.have()),
                        this.have - 10.0F,
                        (float) (floatValue16 * someone2.have()),
                        3.0F,
                        RenderUtils.be(color3, (float) (0.3499999940395355D * someone2.have())));
                if (!someone2.of() && clickGuiInputEvent == ClickGuiInputEvent.DRAW) {

                    GL11.glEnable(3089);
                    double doubleValue16 = this.in + 5.0F;

                    RenderUtils.the(
                            doubleValue16,
                            (double)
                                    ((float)
                                            (floatValue + 7.0F + this.it + 3.0D * someone2.have())),
                            (double) (this.have - 10.0F),
                            (double) ((float) (floatValue16 * someone2.have())));
                }

                float floatValue17 = 0.0F;

                for (String charSequence3 : listValue.getValues()) {
                    if (!charSequence3.equalsIgnoreCase((String) listValue.get())) {
                        double doubleValue17 = floatValue + this.it + 11.0F;

                        float floatValue18 = (float)(doubleValue17 + (8.0F + floatValue17 * this.it) * someone2.have());
                        RenderUtils.the();

                        boolean flag11 =
                                this.the(floatValue18 - 5.0F)
                                        && someone2.in().equals(AnimationDirection.FORWARDS)
                                        && RenderUtils.the(this.in + 5.0F, floatValue18 - 5.0F, this.have - 10.0F, this.it, intValue, intValue2);
                        Animation animation8 = this.but.get(listValue).get(charSequence3);

                        animation8.be(flag11 ? AnimationDirection.FORWARDS : AnimationDirection.BACKWARDS);

                        if (animation8.the(AnimationDirection.FORWARDS) || !animation8.of()) {
                            ShapeRenderer.the(
                                    this.in + 5.0F,
                                    floatValue18 - 5.0F,
                                    this.have - 10.0F,
                                    this.it,
                                    3.0F,
                                    RenderUtils.be(color, (float)(Double.longBitsToDouble(1122161567334400L << 21708) * animation8.have())));
                        }

                        if (clickGuiInputEvent == ClickGuiInputEvent.CLICK
                                && intValue3 == 0
                                && flag11) {
                            HashMap entries2 = this.at;

                            entries2.put(listValue, !this.at.get(listValue));
                            listValue.set(charSequence3);
                        }

                        if (someone2.of() && someone2.in().equals(AnimationDirection.FORWARDS)
                                || !someone2.of()) {
                            SfFont18.RENDERER.the(charSequence3, this.in + 13.0F, floatValue18, RenderUtils.be(color, (float) someone2.have()).getRGB());
                        }

                        floatValue17++;
                    }
                }

                if (!someone2.of() && clickGuiInputEvent == ClickGuiInputEvent.DRAW) {
                    GL11.glDisable(3089);
                }

                if (this.and.of() && someone2.of() && GL11.glIsEnabled(3089)) {
                    GL11.glDisable(3089);
                }

                ShapeRenderer.the(this.in + 5.0F, floatValue + 5.0F, this.have - 10.0F, this.it + 7.0F, 3.0F, RenderUtils.be(color3, 0.45F));
                if (!(animation7.of() && !animation7.the(AnimationDirection.FORWARDS))) {

                    ShapeRenderer.the(
                            this.in + 5.0F,
                            floatValue + 5.0F,
                            this.have - 10.0F,
                            this.it + 7.0F,
                            3.0F,
                            RenderUtils.be(color, (float)(Double.longBitsToDouble(68491306600L << 2458) * animation7.have())));
                }

                float floatValue19 = (float) ((this.have - 10.0F) * someone2.have());
                if (someone2.of() && someone2.in().equals(AnimationDirection.FORWARDS)
                        || !someone2.of()) {

                    ShapeRenderer.the(
                            this.in + 5.0F + ((this.have - 10.0F) / 2.0F - floatValue19 / 2.0F),
                            floatValue + this.it + 10.5F,
                            Math.max(2.0F, floatValue19),
                            1.5F,
                            0.5F,
                            !flag ? color : color8);
                }

                SfFont14.RENDERER.the(listValue.getName(), this.in + 13.0F, floatValue + 9.0F, color.getRGB());
                RenderUtils.the();

                SfBoldFont18.RENDERER.the((CharSequence) listValue.get(), this.in + 13.0F, (float)(floatValue + 17.5D), color.getRGB());
                RenderUtils.the();

                RenderUtils.the(this.in + this.have - 15.0F, floatValue + 17.0F, 5.0F, someone2, color.getRGB());
                doubleValue += 1.0 + floatValue16 / this.it * someone2.have();
            }

            if (value instanceof TextValue) {
                TextValue textValue = (TextValue) value;
                RenderUtils.the();
                SfFont16.RENDERER.the(textValue.getName(), this.in + 5.0F, floatValue + 2.0F, color.getRGB());
                int intValue5 = (int) (this.in + 5.0F);

                intValue4 = (int) (floatValue + 15.0F);
                int have3 = (int) (this.have - 10.0F);

                TextInputField textInputField = new TextInputField("Type Here...", 0, intValue5, intValue4, have3, 10, SfFont18.RENDERER);

                textInputField.the((String) textValue.get());

                textInputField.be(this.his == textValue);
                int rgb = color.getRGB();
                textInputField.be = rgb;
                int rgb2 = color.getRGB();
                textInputField.and = rgb2;

                double doubleValue18 = this.in + 30.0F;
                textInputField.have = doubleValue18;
                if (clickGuiInputEvent == ClickGuiInputEvent.CLICK) {
                    textInputField.the(intValue, intValue2, intValue3);
                }

                if (!textInputField.recoveredMethod_cbe6454db5d4()) {
                    if (this.his == textValue) {
                        Object value4 = null;
                        this.his = (TextValue) value4;
                        Object value5 = null;
                        this.we = (TextInputField) value5;
                    }
                } else {
                    this.we = textInputField;
                    this.his = textValue;
                }

                textInputField.of();

                textValue.set(textInputField.be());
                doubleValue++;
            }

            doubleValue++;
        }

        this.recoveredField_b1d627ac1f3b = doubleValue;
    }

    @Override
    public void the(int intValue, int intValue2) {
        this.the(intValue, intValue2, -1, ClickGuiInputEvent.DRAW);
    }

    @Override
    public void the(int intValue, int intValue2, int intValue3) {
        this.the(intValue, intValue2, intValue3, ClickGuiInputEvent.CLICK);
    }

    @Override
    public void be(int intValue, int intValue2, int intValue3) {
        this.the(intValue, intValue2, intValue3, ClickGuiInputEvent.RELEASE);
    }

    public boolean the(float f) {
        if (!(f > this.I)) return false;

        return f < this.I + 17.0F + ModuleCategoryFilter.and;
    }
}
