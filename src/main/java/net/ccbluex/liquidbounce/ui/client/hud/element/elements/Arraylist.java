package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.modules.misc.blur.ArrayBlurUtils;
import net.ccbluex.liquidbounce.features.module.modules.render.CustomColor;
import net.ccbluex.liquidbounce.ui.client.hud.HudHorizontalAnchorSwitchMaps;
import net.ccbluex.liquidbounce.ui.client.hud.element.AbstractHudElement;
import net.ccbluex.liquidbounce.ui.client.hud.element.Border;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudAnchor;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudElementInfo;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudHorizontalAnchor;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudVerticalAnchor;
import net.ccbluex.liquidbounce.ui.font.AwtGlyphFontRenderer;
import net.ccbluex.liquidbounce.ui.font.managed.FontCatalog;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.jvm.JvmCompare;
import net.ccbluex.liquidbounce.utils.math.SmoothingUtils;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.utils.render.UiBlurRenderer;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.FontValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.client.renderer.GlStateManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

@HudElementInfo(the = "Arraylist", be = true)
public final class Arraylist extends AbstractHudElement {
    private final ListValue colorValue;
    private final BoolValue blurValue;
    private final FloatValue blurStrengthValue;
    private final BoolValue shadowTextValue;
    private final BoolValue shadowValue;
    private final BoolValue shadowNoCutValue;
    private final IntegerValue shadowStrengthValue;
    private final ListValue shadowColorValue;
    private final IntegerValue shadowRedValue;
    private final IntegerValue shadowGreenValue;
    private final IntegerValue shadowBlueValue;
    @NotNull private final IntegerValue redValue;
    @NotNull private final IntegerValue greenValue;
    @NotNull private final IntegerValue blueValue;
    private final IntegerValue r2Value;
    private final IntegerValue g2Value;
    private final IntegerValue b2Value;
    private final IntegerValue gidentSpeedValue;
    @NotNull private final IntegerValue alphaValue;
    private final FloatValue gradinetOffsetValue;
    private final IntegerValue gradinetRedValue;
    private final IntegerValue gradinetGreenValue;
    private final IntegerValue gradinetBlueValue;
    private final IntegerValue gradinetRed2Value;
    private final IntegerValue gradinetGreen2Value;
    private final IntegerValue gradinetBlue2Value;
    private final FloatValue n;
    private final FloatValue brightnessValue;
    private final IntegerValue skyDistanceValue;
    private final IntegerValue cRainbowSecondsValue;
    private final IntegerValue cRainbowDistanceValue;
    private final IntegerValue liquidSlowlyDistanceValue;
    private final IntegerValue fadeDistanceValue;
    private final ListValue horizontalAnimationValue;
    private final ListValue their;
    private final FloatValue can;
    private final BoolValue nameBreakValue;
    private final BoolValue alphabeticalOrderValue;
    private final BoolValue tagsValue;
    private final ListValue would;
    private final IntegerValue backgroundWidthValue;
    private final IntegerValue backgroundRValue;
    private final IntegerValue backgroundGValue;
    private final IntegerValue backgroundBValue;
    private final IntegerValue backgroundAlphaValue;
    private final ListValue know;
    private final ListValue rectLeftValue;
    private final ListValue caseValue;
    private final FloatValue spaceValue;
    private final FloatValue textHeightValue;
    private final FloatValue textYValue;
    private final BoolValue tagsArrayColorValue;
    private final FontValue so;
    private int think;
    private float when;
    private List<? extends Module> which;
    private List<? extends Module> them;
    private IFontRenderer some;

    @NotNull
    public final IntegerValue getRedValue() {
        return this.redValue;
    }

    @NotNull
    public final IntegerValue getGreenValue() {
        return this.greenValue;
    }

    @NotNull
    public final IntegerValue getBlueValue() {
        return this.blueValue;
    }

    @NotNull
    public final IntegerValue but() {
        return this.alphaValue;
    }

    public final IFontRenderer we() {
        return this.some;
    }

    public final void the(IFontRenderer iFontRenderer) {
        this.some = iFontRenderer;
    }

    @Nullable
    @Override
    public Border you() {
        final float intBitsToFloat = -1.0F;
        final IFontRenderer fontRenderer = (IFontRenderer) this.so.get();
        final int[] array = {0};
        AwtGlyphFontRenderer.the.the(true);
        final int the = RenderUtilities.the;
        final String s = (String) this.colorValue.get();
        final String s2 = (String) this.colorValue.get();
        final int rgb =
                new Color(
                                ((Number) this.redValue.get()).intValue(),
                                ((Number) this.greenValue.get()).intValue(),
                                ((Number) this.blueValue.get()).intValue(),
                                ((Number) this.alphaValue.get()).intValue()).getRGB();
        final int rgb2 =
                new Color(
                                ((Number) this.redValue.get()).intValue(),
                                ((Number) this.greenValue.get()).intValue(),
                                ((Number) this.blueValue.get()).intValue(),
                                ((Number) this.alphaValue.get()).intValue()).getRGB();
        final float floatValue = ((Number) this.spaceValue.get()).floatValue();
        final float floatValue2 = ((Number) this.textHeightValue.get()).floatValue();
        final float floatValue3 = ((Number) this.textYValue.get()).floatValue();
        final int rgb3 =
                new Color(
                                ((Number) this.backgroundRValue.get()).intValue(),
                                ((Number) this.backgroundGValue.get()).intValue(),
                                ((Number) this.backgroundBValue.get()).intValue(),
                                ((Number) this.backgroundAlphaValue.get()).intValue()).getRGB();
        final int rgb4 = new Color(((Number) CustomColor.of.get()).intValue(), ((Number) CustomColor.a.get()).intValue(), ((Number) CustomColor.in.get()).intValue()).getRGB();
        final boolean booleanValue = (boolean) this.shadowTextValue.get();
        final float floatValue6 = floatValue2 + floatValue;
        final float floatValue4 = ((Number) this.n.get()).floatValue();
        final float floatValue5 = ((Number) this.brightnessValue.get()).floatValue();
        int intValue3 = 0;
        for (Module module2 : this.them) {

            if (module2.getArray() && !(!module2.getState() && module2.getSlide() == 0.0f)) {
                final int stringWidth = fontRenderer.getStringWidth(this.the(module2));
                final String s3 = (String) this.horizontalAnimationValue.get();

                switch (s3) {
                    case "Astolfo":
                        {
                            if (module2.getState()) {
                                if (module2.getSlide() < stringWidth) {
                                    module2.setSlide(module2.getSlide() + ((Number) this.can.get()).floatValue() * the);
                                    module2.setSlideStep(the / 1.0f);
                                }
                            } else if (module2.getSlide() > 0) {
                                module2.setSlide(module2.getSlide() - ((Number) this.can.get()).floatValue() * the);
                                module2.setSlideStep(0.0f);
                            }
                            if (module2.getSlide() <= stringWidth) {
                                break;
                            }

                            module2.setSlide((float) stringWidth);
                            break;
                        }
                    case "Slide":
                        {
                            if (!module2.getState()) {
                                final float floatValue7 = JvmCompare.fcmpl(module2.getSlide(), 0.0F);
                                if (floatValue7 > 0) {
                                    module2.setSlide((float) SmoothingUtils.the(-stringWidth, module2.getSlide(), ((Number) this.can.get()).floatValue() * 0.025D * the));
                                    module2.setSlideStep(0.0f);
                                }
                                break;
                            }

                            if (module2.getSlide() >= stringWidth) {
                                break;
                            }

                            module2.setSlide((float) SmoothingUtils.the(stringWidth, module2.getSlide(), ((Number) this.can.get()).floatValue() * 0.025D * the));
                            module2.setSlideStep(the / 1.0f);
                            break;
                        }
                    case "Default":
                        {
                            if (!module2.getState()) {
                                if (module2.getSlide() > 0) {
                                    module2.setSlide(SmoothingUtils.the(module2.getSlideStep(), (float) stringWidth) * stringWidth);

                                    module2.setSlideStep(module2.getSlideStep() - the / 4.0F);
                                }
                                break;
                            }

                            if (module2.getSlide() >= stringWidth) {
                                break;
                            }

                            module2.setSlide(SmoothingUtils.the(module2.getSlideStep(), (float) stringWidth) * stringWidth);
                            module2.setSlideStep(module2.getSlideStep() + the / 4.0F);
                            break;
                        }
                    default:
                        {
                            module2.setSlide(module2.getState() ? ((float) stringWidth) : 0.0f);
                            module2.setSlideStep(module2.getSlideStep() + (module2.getState() ? the : (-the)));

                            break;
                        }
                }

                module2.setSlide(RangesKt___RangesKt.coerceIn(module2.getSlide(), 0.0f, (float) stringWidth));
                module2.setSlideStep(RangesKt___RangesKt.coerceIn(module2.getSlideStep(), 0.0f, (float) stringWidth));
            }

            float higt = ((this.say().be() == HudVerticalAnchor.DOWN) ? (-floatValue6) : floatValue6) * ((this.say().be() == HudVerticalAnchor.DOWN) ? (intValue3 + 1) : intValue3);
            if (module2.getArray() && module2.getSlide() > 0.0f) {
                if (StringsKt__StringsJVMKt.equals((String) this.their.get(), "Rise", true)
                        && !module2.getState()) {
                    higt = -fontRenderer.getFontHeight() - floatValue3;
                }
                final float floatValue8 = this.which.size() * 0.02F;
                final String s4 = (String) this.their.get();

                switch (s4) {
                    case "Astolfo":
                        {
                            if ((module2.getHigt() >= higt)) {
                                module2.setHigt(module2.getHigt() - ((Number) this.can.get()).floatValue() / 2.0f * the);
                                module2.setHigt(Math.max(module2.getHigt(), higt));
                            } else {
                                module2.setHigt(module2.getHigt() + ((Number) this.can.get()).floatValue() / 2.0f * the);
                                module2.setHigt(Math.min(higt, module2.getHigt()));
                            }
                            break;
                        }
                    case "LiquidSense":
                        {
                            if (module2.getState()) {
                                if (module2.getHigt() >= higt) {
                                    module2.setHigt(module2.getHigt() - (floatValue8 - Math.min(module2.getHigt() * 0.002F, floatValue8 - module2.getHigt() * 1.0E-4F)) * the);
                                    module2.setHigt(Math.max(module2.getHigt(), higt));
                                } else {
                                    module2.setHigt(module2.getHigt() + (floatValue8 - Math.min(module2.getHigt() * 0.002F, floatValue8 - module2.getHigt() * 1.0E-4F)) * the);
                                    module2.setHigt(Math.min(higt, module2.getHigt()));
                                }
                            }
                            final Color be =
                                    RenderUtilities.be(
                                            new Color(
                                                    ((Number) CustomColor.the.get()).intValue(),
                                                    ((Number) CustomColor.be.get()).intValue(),
                                                    ((Number) CustomColor.and.get()).intValue(),
                                                    ((Number) this.backgroundAlphaValue.get()).intValue()),
                                            new Color(
                                                    ((Number) CustomColor.of.get()).intValue(),
                                                    ((Number) CustomColor.a.get()).intValue(),
                                                    ((Number) CustomColor.in.get()).intValue(),
                                                    ((Number) this.backgroundAlphaValue.get()).intValue()),
                                            Math.abs(
                                                            System.currentTimeMillis()
                                                                            / (double)
                                                                                    ((Number) CustomColor.I.get()).intValue()
                                                                    + module2.getHigt()
                                                                            / fontRenderer.getFontHeight())
                                                    / 10);
                            Intrinsics.checkExpressionValueIsNotNull(be, "");
                            be.getRGB();
                            break;
                        }
                    case "Slide":
                    case "Rise":
                        {
                            module2.setHigt((float) SmoothingUtils.the(higt, module2.getHigt(), ((Number) this.can.get()).floatValue() * 0.025D * the));

                            break;
                        }
                    default:
                        {
                            if ((((s4.hashCode() == 961091784)))
                                    || ((((s4.hashCode() == -1275652174)))
                                            || (((s4.hashCode() == 79973777))
                                                    || ((s4.hashCode() == 2547433))))) {

                                module2.setHigt(higt);

                            } else {

                                module2.setHigt((float) SmoothingUtils.the(higt, module2.getHigt(), ((Number) this.can.get()).floatValue() * 0.025D * the));
                            }
                            break;
                        }
                }

                intValue3++;
            } else {
                if (StringsKt__StringsJVMKt.equals((String) this.their.get(), "rise", true)) {
                    continue;
                }
                module2.setHigt(higt);
            }
        }
        switch (HudHorizontalAnchorSwitchMaps.the[this.say().the().ordinal()]) {
            case 2:
            case 1:
                {
                    if (this.shadowValue.get()) {
                        GL11.glTranslated(-this.of(), -this.a(), 0.0);
                        GL11.glPushMatrix();
                        UiBlurRenderer.the.the(
                                (float) ((Number) this.shadowStrengthValue.get()).intValue(),
                                new ArraylistModuleTextRenderCallback(this, floatValue4, floatValue5, array, fontRenderer, floatValue2, s, rgb, rgb4),
                                new ArraylistModuleBackgroundRenderCallback(this, floatValue2));
                        GL11.glPopMatrix();
                        GL11.glTranslated(this.of(), this.a(), 0.0);
                    }
                    if (this.blurValue.get()) {
                        GL11.glTranslated(-this.of(), -this.a(), 0.0);
                        GL11.glPushMatrix();
                        final float floatValue9 = (float) this.of();
                        final float floatValue10 = (float) this.a();
                        float floatValue11 = 0.0f;
                        float min = 0.0f;
                        final Iterable iterable = this.which;
                        int intValue4 = 0;
                        final Iterator iterator2 = iterable.iterator();
                        while (iterator2.hasNext()) {
                            final Object next = iterator2.next();
                            final int intValue5 = intValue4++;
                            if (intValue5 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }

                            final float stringWidth3 = fontRenderer.getStringWidth(this.the((Module) next)) + 2.0f;
                            floatValue11 +=
                                    ((this.say().be() == HudVerticalAnchor.DOWN)
                                            ? (-floatValue6)
                                            : (floatValue6
                                                    * ((this.say().be() == HudVerticalAnchor.DOWN)
                                                            ? (intValue5 + 1)
                                                            : intValue5)));
                            min = Math.min(min, -stringWidth3);
                        }
                        ArrayBlurUtils.blur(
                                floatValue9,
                                floatValue10,
                                floatValue9 + min,
                                floatValue10 + floatValue11,
                                ((Number) this.blurStrengthValue.get()).floatValue(),
                                false,
                                new ArraylistBlurBackgroundCallback(this, floatValue9, floatValue10, floatValue2));
                        GL11.glPopMatrix();
                        GL11.glTranslated(this.of(), this.a(), 0.0);
                    }
                    final Iterable iterable2 = this.which;
                    int intValue6 = 0;
                    for (final Object next2 : iterable2) {
                        final int intValue7 = intValue6++;
                        if (intValue7 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }

                        final Module first = (Module) next2;

                        final String the2 = this.the(first);
                        fontRenderer.getStringWidth(the2);
                        final float floatValue12 = -first.getSlide() - 2;
                        final Color hsbColor = Color.getHSBColor(first.getHue(), floatValue4, floatValue5);
                        Intrinsics.checkExpressionValueIsNotNull(hsbColor, "");
                        final int rgb5 = hsbColor.getRGB();
                        final int the3 =
                                RenderUtilities.the(
                                        array[0]
                                                * (((Number) this.skyDistanceValue.get()).intValue()
                                                        * 50),
                                        ((Number) this.n.get()).floatValue(),
                                        ((Number) this.brightnessValue.get()).floatValue());
                        final int the4 =
                                RenderUtilities.the(
                                        ((Number) this.cRainbowSecondsValue.get()).intValue(),
                                        ((Number) this.n.get()).floatValue(),
                                        ((Number) this.brightnessValue.get()).floatValue(),
                                        array[0]
                                                * (50
                                                        * ((Number) this.cRainbowDistanceValue.get()).intValue()));
                        final int rgb6 =
                                ColorUtils.fade(
                                                new Color(
                                                        ((Number) this.redValue.get()).intValue(),
                                                        ((Number) this.greenValue.get()).intValue(),
                                                        ((Number) this.blueValue.get()).intValue(),
                                                        ((Number) this.alphaValue.get()).intValue()),
                                                intValue7
                                                        * ((Number) this.fadeDistanceValue.get()).intValue(),
                                                100).getRGB();
                        --array[0];
                        final Color be2 =
                                RenderUtilities.be(
                                        new Color(
                                                ((Number) CustomColor.the.get()).intValue(),
                                                ((Number) CustomColor.be.get()).intValue(),
                                                ((Number) CustomColor.and.get()).intValue(),
                                                ((Number) this.backgroundAlphaValue.get()).intValue()),
                                        new Color(
                                                ((Number) CustomColor.of.get()).intValue(),
                                                ((Number) CustomColor.a.get()).intValue(),
                                                ((Number) CustomColor.in.get()).intValue(),
                                                ((Number) this.backgroundAlphaValue.get()).intValue()),
                                        Math.abs(System.currentTimeMillis() / (double)((Number) CustomColor.I.get()).intValue() + first.getHigt() / fontRenderer.getFontHeight())
                                                / 10);
                        Intrinsics.checkExpressionValueIsNotNull(be2, "");
                        final int rgb7 = be2.getRGB();
                        final Color liquidSlowly =
                                ColorUtils.LiquidSlowly(
                                        System.nanoTime(),
                                        intValue7
                                                * ((Number) this.liquidSlowlyDistanceValue.get()).intValue(),
                                        ((Number) this.n.get()).floatValue(),
                                        ((Number) this.brightnessValue.get()).floatValue());
                        final Integer intValue8 = (liquidSlowly != null) ? Integer.valueOf(liquidSlowly.getRGB()) : null;
                        if (intValue8 == null) {
                            Intrinsics.throwNpe();
                        }
                        final int intValue = intValue8.intValue();
                        RenderUtilities.of(
                                floatValue12
                                        - (StringsKt__StringsJVMKt.equals((String) this.know.get(), "right", true)
                                                ? 3
                                                : 2),
                                first.getHigt(),
                                StringsKt__StringsJVMKt.equals((String) this.know.get(), "right", true)
                                        ? intBitsToFloat
                                        : 0.0f,
                                first.getHigt() + floatValue2,
                                rgb3);

                        final float floatValue13 = floatValue12 - (StringsKt__StringsJVMKt.equals((String) this.know.get(), "right", true) ? 1 : 0);
                        final float floatValue14 = first.getHigt() + floatValue3;
                        int rgb8;
                        if (!StringsKt__StringsJVMKt.equals(s, "Random", true)) {
                            if (!StringsKt__StringsJVMKt.equals(s, "Sky", true)) {
                                if (!StringsKt__StringsJVMKt.equals(s, "CRainbow", true)) {
                                    if (!StringsKt__StringsJVMKt.equals(s, "LiquidSlowly", true)) {
                                        if (!StringsKt__StringsJVMKt.equals(s, "Fade", true)) {
                                            if (StringsKt__StringsJVMKt.equals(s, "DoubleColor", true)) {
                                                rgb8 = rgb7;
                                            } else if (!StringsKt__StringsJVMKt.equals(s, "Gradinet", true)) {
                                                rgb8 = rgb;
                                            } else {
                                                final Color be3 =
                                                        RenderUtilities.be(
                                                                new Color(
                                                                        ((Number) this.redValue.get()).intValue(),
                                                                        ((Number) this.greenValue.get()).intValue(),
                                                                        ((Number) this.blueValue.get()).intValue(),
                                                                        1),
                                                                new Color(
                                                                        ((Number) this.r2Value.get()).intValue(),
                                                                        ((Number) this.g2Value.get()).intValue(),
                                                                        ((Number) this.b2Value.get()).intValue(),
                                                                        1),
                                                                Math.abs(
                                                                                System.currentTimeMillis()
                                                                                                / (double)
                                                                                                        ((Number) this.gidentSpeedValue.get()).intValue()
                                                                                        + first.getHigt()
                                                                                                / fontRenderer.getFontHeight())
                                                                        / 10);
                                                Intrinsics.checkExpressionValueIsNotNull(be3, "");
                                                rgb8 = be3.getRGB();
                                            }
                                        } else {
                                            rgb8 = rgb6;
                                        }
                                    } else {
                                        rgb8 = intValue;
                                    }
                                } else {
                                    rgb8 = the4;
                                }
                            } else {
                                rgb8 = the3;
                            }
                        } else {
                            rgb8 = rgb5;
                        }
                        fontRenderer.drawString(the2, floatValue13, floatValue14, rgb8, booleanValue);
                        if (StringsKt__StringsJVMKt.equals((String) this.know.get(), "none", true)) {
                            continue;
                        }
                        int rgb9;
                        if (!StringsKt__StringsJVMKt.equals(s2, "Random", true)) {
                            if (!StringsKt__StringsJVMKt.equals(s2, "Sky", true)) {
                                if (!StringsKt__StringsJVMKt.equals(s2, "CRainbow", true)) {
                                    if (!StringsKt__StringsJVMKt.equals(s2, "LiquidSlowly", true)) {
                                        if (StringsKt__StringsJVMKt.equals(s2, "Fade", true)) {
                                            rgb9 = rgb6;
                                        } else if (!StringsKt__StringsJVMKt.equals(s2, "DoubleColor", true)) {
                                            if (!StringsKt__StringsJVMKt.equals(s2, "Gradinet", true)) {
                                                rgb9 = rgb2;
                                            } else {
                                                final Color be4 =
                                                        RenderUtilities.be(
                                                                new Color(
                                                                        ((Number) this.redValue.get()).intValue(),
                                                                        ((Number) this.greenValue.get()).intValue(),
                                                                        ((Number) this.blueValue.get()).intValue(),
                                                                        1),
                                                                new Color(
                                                                        ((Number) this.r2Value.get()).intValue(),
                                                                        ((Number) this.g2Value.get()).intValue(),
                                                                        ((Number) this.b2Value.get()).intValue(),
                                                                        1),
                                                                Math.abs(
                                                                                System.currentTimeMillis()
                                                                                                / (double)
                                                                                                        ((Number) this.gidentSpeedValue.get()).intValue()
                                                                                        + first.getHigt()
                                                                                                / fontRenderer.getFontHeight())
                                                                        / 10);
                                                Intrinsics.checkExpressionValueIsNotNull(be4, "");
                                                rgb9 = be4.getRGB();
                                            }
                                        } else {
                                            rgb9 = rgb7;
                                        }
                                    } else {
                                        rgb9 = intValue;
                                    }
                                } else {
                                    rgb9 = the4;
                                }
                            } else {
                                rgb9 = the3;
                            }
                        } else {
                            rgb9 = rgb5;
                        }
                        final int rgb92 = rgb9;

                        if (StringsKt__StringsJVMKt.equals((String) this.know.get(), "left", true)) {
                            RenderUtilities.of(floatValue12 - 3, first.getHigt(), floatValue12 - 2, first.getHigt() + floatValue2, rgb92);
                        } else if (!StringsKt__StringsJVMKt.equals((String) this.know.get(), "right", true)) {
                            if (StringsKt__StringsJVMKt.equals((String) this.know.get(), "outline", true)) {
                                RenderUtilities.of(intBitsToFloat, first.getHigt() - 1.0f, 0.0f, first.getHigt() + floatValue2, rgb92);
                                RenderUtilities.of(floatValue12 - 3, first.getHigt(), floatValue12 - 2, first.getHigt() + floatValue2, rgb92);
                                if (!(Intrinsics.areEqual(first, this.which.get(0)) ^ true)) {
                                    RenderUtilities.of(floatValue12 - 3, first.getHigt(), 0.0f, first.getHigt() - 1, rgb92);
                                } else {
                                    RenderUtilities.of(
                                            floatValue12
                                                    - 3
                                                    - (fontRenderer.getStringWidth(this.the((Module) this.which.get(intValue7 - 1)))
                                                            - fontRenderer.getStringWidth(the2)),
                                            first.getHigt(),
                                            floatValue12 - 2,
                                            first.getHigt() + 1,
                                            rgb92);
                                    if (!Intrinsics.areEqual(first, this.which.get(this.which.size() - 1))) {
                                        continue;
                                    }
                                    RenderUtilities.of(floatValue12 - 3, first.getHigt() + floatValue2, 0.0f, first.getHigt() + floatValue2 + 1, rgb92);
                                }
                            } else if (StringsKt__StringsJVMKt.equals((String) this.know.get(), "special", true)) {
                                if (Intrinsics.areEqual(first, this.which.get(0))) {
                                    RenderUtilities.of(floatValue12 - 2, first.getHigt(), 0.0f, first.getHigt() - 1, rgb92);
                                }
                                if (!Intrinsics.areEqual(first, this.which.get(this.which.size() - 1))) {
                                    continue;
                                }
                                RenderUtilities.of(floatValue12 - 2, first.getHigt() + floatValue2, 0.0f, first.getHigt() + floatValue2 + 1, rgb92);
                            } else {
                                if (!StringsKt__StringsJVMKt.equals((String) this.know.get(), "top", true)) {
                                    continue;
                                }
                                if (!Intrinsics.areEqual(first, this.which.get(0))) {
                                    continue;
                                }
                                RenderUtilities.of(floatValue12 - 2, first.getHigt(), 0.0f, first.getHigt() - 1, rgb92);
                            }
                        } else {
                            RenderUtilities.of(intBitsToFloat, first.getHigt(), 0.0f, first.getHigt() + floatValue2, rgb92);
                        }
                    }
                    break;
                }
            case 3:
                {
                    if ((boolean) this.shadowValue.get()) {
                        GL11.glTranslated(-this.of(), -this.a(), 0.0);
                        GL11.glPushMatrix();
                        UiBlurRenderer.the.the(
                                (float) ((Number) this.shadowStrengthValue.get()).intValue(),
                                new Arraylist$of(this, fontRenderer, floatValue2, floatValue4, floatValue5, array, s, rgb),
                                new Arraylist$a(this, fontRenderer, floatValue2));
                        GL11.glPopMatrix();
                        GL11.glTranslated(this.of(), this.a(), 0.0);
                    }
                    if (this.blurValue.get()) {
                        GL11.glTranslated(-this.of(), -this.a(), 0.0);
                        GL11.glPushMatrix();
                        final float floatValue15 = (float) this.of();
                        final float floatValue16 = (float) this.a();
                        float floatValue17 = 0.0f;
                        float max = 0.0f;
                        final Iterable iterable3 = this.which;
                        int intValue9 = 0;
                        for (final Object next3 : iterable3) {
                            final int intValue10 = intValue9;
                            intValue9++;

                            if (intValue10 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }

                            final float stringWidth4 = fontRenderer.getStringWidth(this.the((Module) next3)) + 2.0f;
                            floatValue17 +=
                                    ((this.say().be() == HudVerticalAnchor.DOWN)
                                            ? (-floatValue6)
                                            : (floatValue6
                                                    * ((this.say().be() == HudVerticalAnchor.DOWN)
                                                            ? (intValue10 + 1)
                                                            : intValue10)));
                            max = Math.max(max, stringWidth4);
                        }
                        ArrayBlurUtils.blur(
                                floatValue15,
                                floatValue16,
                                floatValue15 + max,
                                floatValue16 + floatValue17,
                                ((Number) this.blurStrengthValue.get()).floatValue(),
                                false,
                                new ArraylistBlurModuleBoundsCallback(this, fontRenderer, floatValue15, floatValue16, floatValue2));
                        GL11.glPopMatrix();
                        GL11.glTranslated(this.of(), this.a(), 0.0);
                    }
                    final Iterable iterable4 = this.which;
                    int intValue11 = 0;
                    for (final Object next4 : iterable4) {
                        final int intValue12 = intValue11++;
                        if (intValue12 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }

                        final Module module3 = (Module) next4;

                        final String the5 = this.the(module3);
                        final int stringWidth2 = fontRenderer.getStringWidth(the5);
                        final float floatValue18 = -(stringWidth2 - module3.getSlide()) + (StringsKt__StringsJVMKt.equals((String) this.rectLeftValue.get(), "left", true) ? 3 : 2);
                        final Color hsbColor2 = Color.getHSBColor(module3.getHue(), floatValue4, floatValue5);
                        Intrinsics.checkExpressionValueIsNotNull(hsbColor2, "");
                        final int rgb10 = hsbColor2.getRGB();
                        final Color be5 =
                                RenderUtilities.be(
                                        new Color(
                                                ((Number) CustomColor.the.get()).intValue(),
                                                ((Number) CustomColor.be.get()).intValue(),
                                                ((Number) CustomColor.and.get()).intValue(),
                                                ((Number) this.backgroundAlphaValue.get()).intValue()),
                                        new Color(
                                                ((Number) CustomColor.of.get()).intValue(),
                                                ((Number) CustomColor.a.get()).intValue(),
                                                ((Number) CustomColor.in.get()).intValue(),
                                                ((Number) this.backgroundAlphaValue.get()).intValue()),
                                        Math.abs(System.currentTimeMillis() / (double)((Number) CustomColor.I.get()).intValue() + module3.getHigt() / fontRenderer.getFontHeight())
                                                / 10);
                        Intrinsics.checkExpressionValueIsNotNull(be5, "");
                        final int rgb11 = be5.getRGB();
                        final int the6 =
                                RenderUtilities.the(
                                        array[0]
                                                * (((Number) this.skyDistanceValue.get()).intValue()
                                                        * 50),
                                        ((Number) this.n.get()).floatValue(),
                                        ((Number) this.brightnessValue.get()).floatValue());
                        final int the7 =
                                RenderUtilities.the(
                                        ((Number) this.cRainbowSecondsValue.get()).intValue(),
                                        ((Number) this.n.get()).floatValue(),
                                        ((Number) this.brightnessValue.get()).floatValue(),
                                        array[0]
                                                * (50
                                                        * ((Number) this.cRainbowDistanceValue.get()).intValue()));
                        final int rgb12 =
                                ColorUtils.fade(
                                                new Color(
                                                        ((Number) this.redValue.get()).intValue(),
                                                        ((Number) this.greenValue.get()).intValue(),
                                                        ((Number) this.blueValue.get()).intValue(),
                                                        ((Number) this.alphaValue.get()).intValue()),
                                                intValue12
                                                        * ((Number) this.fadeDistanceValue.get()).intValue(),
                                                100).getRGB();
                        --array[0];
                        final Color liquidSlowly2 =
                                ColorUtils.LiquidSlowly(
                                        System.nanoTime(),
                                        intValue12
                                                * ((Number) this.liquidSlowlyDistanceValue.get()).intValue(),
                                        ((Number) this.n.get()).floatValue(),
                                        ((Number) this.brightnessValue.get()).floatValue());
                        final Integer intValue13 = (liquidSlowly2 != null) ? Integer.valueOf(liquidSlowly2.getRGB()) : null;
                        if (intValue13 == null) {
                            Intrinsics.throwNpe();
                        }
                        final int intValue2 = intValue13.intValue();
                        RenderUtilities.of(
                                0.0f,
                                module3.getHigt(),
                                floatValue18
                                        + stringWidth2
                                        + (StringsKt__StringsJVMKt.equals((String) this.rectLeftValue.get(), "right", true)
                                                ? 3
                                                : 2),
                                module3.getHigt() + floatValue2,
                                rgb3);

                        final float floatValue19 = module3.getHigt() + floatValue3;
                        int rgb13;
                        if (!StringsKt__StringsJVMKt.equals(s, "Random", true)) {
                            if (!StringsKt__StringsJVMKt.equals(s, "Sky", true)) {
                                if (!StringsKt__StringsJVMKt.equals(s, "CRainbow", true)) {
                                    if (!StringsKt__StringsJVMKt.equals(s, "LiquidSlowly", true)) {
                                        if (!StringsKt__StringsJVMKt.equals(s, "Fade", true)) {
                                            if (!StringsKt__StringsJVMKt.equals(s, "DoubleColor", true)) {
                                                if (!StringsKt__StringsJVMKt.equals(s, "Gradinet", true)) {
                                                    rgb13 = rgb;
                                                } else {
                                                    final Color be6 =
                                                            RenderUtilities.be(
                                                                    new Color(
                                                                            ((Number) this.redValue.get()).intValue(),
                                                                            ((Number) this.greenValue.get()).intValue(),
                                                                            ((Number) this.blueValue.get()).intValue(),
                                                                            1),
                                                                    new Color(
                                                                            ((Number) this.r2Value.get()).intValue(),
                                                                            ((Number) this.g2Value.get()).intValue(),
                                                                            ((Number) this.b2Value.get()).intValue(),
                                                                            1),
                                                                    Math.abs(
                                                                                    System.currentTimeMillis()
                                                                                                    / (double)
                                                                                                            ((Number) this.gidentSpeedValue.get()).intValue()
                                                                                            + module3.getHigt()
                                                                                                    / fontRenderer.getFontHeight())
                                                                            / 10);
                                                    Intrinsics.checkExpressionValueIsNotNull(be6, "");
                                                    rgb13 = be6.getRGB();
                                                }
                                            } else {
                                                rgb13 = rgb11;
                                            }
                                        } else {
                                            rgb13 = rgb12;
                                        }
                                    } else {
                                        rgb13 = intValue2;
                                    }
                                } else {
                                    rgb13 = the7;
                                }
                            } else {
                                rgb13 = the6;
                            }
                        } else {
                            rgb13 = rgb10;
                        }
                        fontRenderer.drawString(the5, floatValue18, floatValue19, rgb13, booleanValue);
                        if (!StringsKt__StringsJVMKt.equals((String) this.rectLeftValue.get(), "none", true)) {
                            int rgb14;
                            if (!StringsKt__StringsJVMKt.equals(s2, "Random", true)) {
                                if (!StringsKt__StringsJVMKt.equals(s2, "Sky", true)) {
                                    if (StringsKt__StringsJVMKt.equals(s2, "CRainbow", true)) {
                                        rgb14 = the7;
                                    } else if (!StringsKt__StringsJVMKt.equals(s2, "LiquidSlowly", true)) {
                                        if (!StringsKt__StringsJVMKt.equals(s2, "Fade", true)) {
                                            if (!StringsKt__StringsJVMKt.equals(s2, "DoubleColor", true)) {
                                                if (!StringsKt__StringsJVMKt.equals(s2, "Gradinet", true)) {
                                                    rgb14 = rgb2;
                                                } else {
                                                    final Color be7 =
                                                            RenderUtilities.be(
                                                                    new Color(
                                                                            ((Number) this.redValue.get()).intValue(),
                                                                            ((Number) this.greenValue.get()).intValue(),
                                                                            ((Number) this.blueValue.get()).intValue(),
                                                                            1),
                                                                    new Color(
                                                                            ((Number) this.r2Value.get()).intValue(),
                                                                            ((Number) this.g2Value.get()).intValue(),
                                                                            ((Number) this.b2Value.get()).intValue(),
                                                                            1),
                                                                    Math.abs(
                                                                                    System.currentTimeMillis()
                                                                                                    / (double)
                                                                                                            ((Number) this.gidentSpeedValue.get()).intValue()
                                                                                            + module3.getHigt()
                                                                                                    / fontRenderer.getFontHeight())
                                                                            / 10);
                                                    Intrinsics.checkExpressionValueIsNotNull(be7, "");
                                                    rgb14 = be7.getRGB();
                                                }
                                            } else {
                                                rgb14 = rgb11;
                                            }
                                        } else {
                                            rgb14 = rgb12;
                                        }
                                    } else {
                                        rgb14 = intValue2;
                                    }
                                } else {
                                    rgb14 = the6;
                                }
                            } else {
                                rgb14 = rgb10;
                            }
                            final int rgb142 = rgb14;
                            if (!StringsKt__StringsJVMKt.equals((String) this.rectLeftValue.get(), "left", true)) {
                                if (!StringsKt__StringsJVMKt.equals((String) this.rectLeftValue.get(), "right", true)) {
                                    continue;
                                }
                                RenderUtilities.of(floatValue18 + stringWidth2 + 2, module3.getHigt(), floatValue18 + stringWidth2 + 2 + 1, module3.getHigt() + floatValue2, rgb142);
                            } else {
                                RenderUtilities.of(0.0f, module3.getHigt() - 1, 1.0f, module3.getHigt() + floatValue2, rgb142);
                            }
                        }
                    }
                    break;
                }
        }
        if (!MinecraftInstance.classProvider.isGuiHudDesigner(MinecraftInstance.mc.getCurrentScreen())) {
            AwtGlyphFontRenderer.the.the(false);
            GlStateManager.func_179117_G();
            return null;
        }
        this.think = Integer.MIN_VALUE;
        if (!this.which.isEmpty()) {
            for (final Module module4 : this.which) {
                switch (HudHorizontalAnchorSwitchMaps.be[this.say().the().ordinal()]) {
                    case 2:
                    case 1:
                        {
                            final int think = -(int) module4.getSlide() - 2;
                            if (this.think == Integer.MIN_VALUE || think < this.think) {
                                this.think = think;
                                continue;
                            }
                            continue;
                        }
                    case 3:
                        {
                            final int think2 = (int) module4.getSlide() + 14;
                            if (this.think == Integer.MIN_VALUE || think2 > this.think) {
                                this.think = think2;
                                continue;
                            }
                            continue;
                        }
                }
            }
            this.when = ((this.say().be() == HudVerticalAnchor.DOWN) ? (-floatValue6) : floatValue6) * this.which.size();
            return new Border(0.0f, 0.0f, this.think - 7.0F, this.when - ((this.say().be() == HudVerticalAnchor.DOWN) ? 1.0f : 0.0f));
        }
        return (this.say().the() == HudHorizontalAnchor.LEFT) ? new Border(0.0f, intBitsToFloat, 20.0F, 20.0F) : new Border(0.0f, intBitsToFloat, (-20.0F), 20.0F);
    }

    @Override
    public void with() {
        Boolean alphabeticalOrder = (Boolean) this.alphabeticalOrderValue.get();
        Arraylist arraylist;
        List valueList;
        if (!alphabeticalOrder) {
            Iterable iterable = LiquidBounce.INSTANCE.getModuleManager().getModules();

            ArrayList valueList2 = new ArrayList();

            for (Object value : iterable) {
                boolean flag;

                Module module = (Module) value;
                if (module.getArray()) {
                    ListValue horizontalAnimationValue = this.horizontalAnimationValue;
                    boolean state;

                    if (!StringsKt__StringsJVMKt.equals((String) horizontalAnimationValue.get(), "none", true)) {
                        float slide;
                        int intValue = (slide = module.getSlide() - 0) == 0.0F ? 0 : (slide < 0.0F ? -1 : 1);
                        if (intValue <= 0) {
                            state = false;

                        } else {
                            state = true;
                        }
                    } else {

                        state = module.getState();
                    }

                    if (state) {
                        flag = true;

                    } else {
                        flag = false;
                    }
                } else {
                    flag = false;
                }

                if (flag) {
                    valueList2.add(value);
                }
            }

            List valueList3 = valueList2;
            iterable = valueList3;

            Comparator comparator = new ArraylistVisibleModuleWidthComparator(this);
            valueList3 = CollectionsKt___CollectionsKt.sortedWith(iterable, comparator);
            arraylist = this;
            valueList = valueList3;
        } else {
            Iterable modules = LiquidBounce.INSTANCE.getModuleManager().getModules();

            ArrayList valueList4 = new ArrayList();

            for (Object value2 : modules) {
                boolean flag2;

                Module module2 = (Module) value2;
                if (module2.getArray()) {
                    boolean state2;
                    if (!StringsKt__StringsJVMKt.equals((String) this.horizontalAnimationValue.get(), "none", true)) {
                        state2 = module2.getSlide() > 0;
                    } else {
                        state2 = module2.getState();
                    }
                    if (state2) {
                        flag2 = true;

                    } else {
                        flag2 = false;
                    }
                } else {
                    flag2 = false;
                }

                if (flag2) {
                    valueList4.add(value2);
                }
            }

            List valueList5 = valueList4;
            arraylist = this;
            valueList = valueList5;
        }

        List valueList6 = valueList;
        Arraylist arraylist2 = arraylist;
        arraylist2.which = valueList6;
        Arraylist arraylist3 = this;

        if (!(Boolean) this.alphabeticalOrderValue.get()) {
            Iterable modules2 = LiquidBounce.INSTANCE.getModuleManager().getModules();

            Comparator comparator2 = new ArraylistModuleWidthComparator(this);
            List valueList7 = CollectionsKt___CollectionsKt.sortedWith(modules2, comparator2);
            arraylist3 = this;
            valueList = CollectionsKt___CollectionsKt.toList(valueList7);
        } else {
            valueList = CollectionsKt___CollectionsKt.toList(LiquidBounce.INSTANCE.getModuleManager().getModules());
        }

        List valueList8 = valueList;
        Arraylist arraylist4 = arraylist3;
        arraylist4.them = valueList8;
    }

    private final String be(Module module) {
        if ((Boolean) this.tagsValue.get() && module.getTag() != null) {
            StringBuilder textBuilder = new StringBuilder();

            textBuilder = textBuilder.append(' ');

            String text = textBuilder.append(!((Boolean) this.tagsArrayColorValue.get()) ? "§7" : "").toString();

            if (!StringsKt__StringsJVMKt.equals((String) this.would.get(), "default", true)) {
                String text2;

                textBuilder = new StringBuilder().append(text);
                textBuilder = textBuilder.append(String.valueOf(((String) this.would.get()).charAt(0)));
                if (!StringsKt__StringsJVMKt.equals((String) this.would.get(), "-", true)
                        && !StringsKt__StringsJVMKt.equals((String) this.would.get(), "|", true)) {
                    text2 = "";
                } else {
                    text2 = " ";
                }

                text = textBuilder.append(text2).toString();
            }

            textBuilder = new StringBuilder().append(text);

            String text3 = textBuilder.append(module.getTag()).toString();

            if (!StringsKt__StringsJVMKt.equals((String) this.would.get(), "default", true)
                    && !StringsKt__StringsJVMKt.equals((String) this.would.get(), "-", true)
                    && !StringsKt__StringsJVMKt.equals((String) this.would.get(), "|", true)) {
                textBuilder = new StringBuilder().append(text3);

                text3 = textBuilder.append(String.valueOf(((String) this.would.get()).charAt(1))).toString();
            }

            return text3;
        }

        return "";
    }

    /*
     * WARNING - bad return control flow
     * Enabled aggressive block sorting
     */
    @NotNull
    public final String the(@NotNull Module module) {
        String text;

        String text2;
        Intrinsics.checkParameterIsNotNull(module, "");
        StringBuilder textBuilder = new StringBuilder();
        if (!((Boolean) ((Value) this.nameBreakValue).get()).booleanValue()) {
            text2 = module.getName();
        } else {
            text2 = module.getSpacedName();
        }
        String text3 = text2;
        String text4 = this.be(module);
        text = ((Object) textBuilder.append(text3).append(text4)).toString();
        String text5 = (String) ((Value) this.caseValue).get();
        String text6 = text5;
        if (text6 == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String text7 = text6.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(text7, "");
        text5 = text7;
        switch (text5) {
            case "lower":
                {
                    {
                        String text8 = text;
                        if (text8 == null) {
                            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                        }

                        String text9 = text8.toLowerCase();
                        Intrinsics.checkExpressionValueIsNotNull(text9, "");
                        return text9;
                    }
                }
            case "upper":
                {
                    break;
                }
            default:
                {
                    if (text5.hashCode() == 103164673) {

                        return text;
                    }
                    if (text5.hashCode() == 111499426) {

                        return text;
                    }
                    {
                        String text8 = text;
                        if (text8 == null) {
                            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                        }

                        String text9 = text8.toLowerCase();
                        Intrinsics.checkExpressionValueIsNotNull(text9, "");
                        return text9;
                    }
                }
        }

        String text10 = text;
        if (text10 == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }

        String text11 = text10.toUpperCase();
        Intrinsics.checkExpressionValueIsNotNull(text11, "");
        return text11;
    }

    private static HudAnchor checkedEverything(HudAnchor value) {
        Intrinsics.checkParameterIsNotNull(value, "");
        return value;
    }

    public Arraylist(double d, double doubleValue, float f, @NotNull HudAnchor everything2) {
        super(d, doubleValue, f, checkedEverything(everything2));

        String[] stringArray = new String[] { "Custom", "Random", "Sky", "CRainbow", "LiquidSlowly", "Fade", "DoubleColor", "CustomHUD", "Gradinet" };

        this.colorValue = new ListValue("Color", stringArray, "DoubleColor");
        this.blurValue = new BoolValue("Blur", false);
        this.blurStrengthValue = new FloatValue("Blur-Strength", 0.0f, 0.0f, 30.0F);
        this.shadowTextValue = new BoolValue("ShadowText", true);
        this.shadowValue = new BoolValue("Shadow", false);
        this.shadowNoCutValue = new BoolValue("Shadow-NoCut", false);
        this.shadowStrengthValue = new IntegerValue("Shadow-Strength", 1, 1, 30);
        String[] stringArray2 = new String[] {"Background", "Text", "Custom", "Round", "Gradient"};

        this.shadowColorValue = new ListValue("Shadow-Color", stringArray2, "Background");
        this.shadowRedValue = new IntegerValue("Shadow-Red", 0, 0, 255);
        this.shadowGreenValue = new IntegerValue("Shadow-Green", 111, 0, 255);
        this.shadowBlueValue = new IntegerValue("Shadow-Blue", 255, 0, 255);
        this.redValue = new IntegerValue("Red", 0, 0, 255);
        this.greenValue = new IntegerValue("Green", 111, 0, 255);
        this.blueValue = new IntegerValue("Blue", 255, 0, 255);
        this.r2Value = new IntegerValue("R2", 0, 0, 255);
        this.g2Value = new IntegerValue("G2", 111, 0, 255);
        this.b2Value = new IntegerValue("B2", 255, 0, 255);
        this.gidentSpeedValue = new IntegerValue("GidentSpeed", 100, 1, 1000);
        this.alphaValue = new IntegerValue("Alpha", 255, 0, 255);
        this.gradinetOffsetValue = new FloatValue("Gradinet-Offset", 0.2F, 0.1F, 1.0f);
        this.gradinetRedValue = new IntegerValue("Gradinet-Red", 0, 0, 255);
        this.gradinetGreenValue = new IntegerValue("Gradinet-Green", 0, 0, 255);
        this.gradinetBlueValue = new IntegerValue("Gradinet-Blue", 255, 0, 255);
        this.gradinetRed2Value = new IntegerValue("Gradinet-Red-2", 25, 0, 255);
        this.gradinetGreen2Value = new IntegerValue("Gradinet-Green-2", 45, 0, 255);
        this.gradinetBlue2Value = new IntegerValue("Gradinet-Blue-2", 150, 0, 255);
        this.n = new FloatValue("Saturation", 0.9F, 0.0f, 1.0f);
        this.brightnessValue = new FloatValue("Brightness", 1.0f, 0.0f, 1.0f);
        this.skyDistanceValue = new IntegerValue("Sky-Distance", 2, 0, 4);
        this.cRainbowSecondsValue = new IntegerValue("CRainbow-Seconds", 2, 1, 10);
        this.cRainbowDistanceValue = new IntegerValue("CRainbow-Distance", 2, 1, 6);
        this.liquidSlowlyDistanceValue = new IntegerValue("LiquidSlowly-Distance", 90, 1, 90);
        this.fadeDistanceValue = new IntegerValue("Fade-Distance", 50, 1, 100);
        String[] stringArray3 = new String[] {"Default", "None", "Slide", "Astolfo"};

        this.horizontalAnimationValue = new ListValue("HorizontalAnimation", stringArray3, "None");
        String[] stringArray4 = new String[] {"None", "LiquidSense", "Slide", "Rise", "Astolfo"};

        this.their = new ListValue("VerticalAnimation", stringArray4, "None");
        this.can = new FloatValue("Animation-Speed", 0.25F, 0.01F, 1.0f);
        this.nameBreakValue = new BoolValue("NameBreak", true);
        this.alphabeticalOrderValue = new BoolValue("Alphabetical-Order", false);
        this.tagsValue = new BoolValue("Tags", true);
        String[] stringArray5 = new String[] {"-", "|", "()", "[]", "<>", "Default"};

        this.would = new ListValue("TagsStyle", stringArray5, "-");
        this.backgroundWidthValue = new IntegerValue("Background-Width", 2, 0, 12);
        this.backgroundRValue = new IntegerValue("Background-R", 0, 0, 255);
        this.backgroundGValue = new IntegerValue("Background-G", 0, 0, 255);
        this.backgroundBValue = new IntegerValue("Background-B", 0, 0, 255);
        this.backgroundAlphaValue = new IntegerValue("Background-Alpha", 0, 0, 255);
        String[] stringArray6 = new String[] {"None", "Left", "Right", "Outline", "Special", "Top"};

        this.know = new ListValue("Rect-Right", stringArray6, "None");
        String[] stringArray7 = new String[] {"None", "Left", "Right"};

        this.rectLeftValue = new ListValue("Rect-Left", stringArray7, "None");
        String[] stringArray8 = new String[] {"None", "Lower", "Upper"};

        this.caseValue = new ListValue("Case", stringArray8, "None");
        this.spaceValue = new FloatValue("Space", 0.0f, 0.0f, 5.0F);
        this.textHeightValue = new FloatValue("TextHeight", 11.0F, 1.0f, 20.0F);
        this.textYValue = new FloatValue("TextY", 1.0f, 0.0f, 20.0F);
        this.tagsArrayColorValue = new BoolValue("TagsArrayColor", false);
        IFontRenderer iFontRenderer = FontCatalog.by;
        Intrinsics.checkExpressionValueIsNotNull(iFontRenderer, "");
        this.so = new FontValue("Font", iFontRenderer);
        this.which = CollectionsKt__CollectionsKt.emptyList();
        this.them = CollectionsKt__CollectionsKt.emptyList();
        this.some = FontCatalog.say;
    }

    public Arraylist(
            double d,
            double doubleValue,
            float f,
            HudAnchor everything2,
            int intValue,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(
                (intValue & 1) != 0 ? 1.0 : d,
                (intValue & 2) != 0 ? 2.0D : doubleValue,
                (intValue & 4) != 0 ? 1.0f : f,
                (intValue & 8) != 0
                        ? new HudAnchor(HudHorizontalAnchor.RIGHT, HudVerticalAnchor.UP)
                        : everything2);
    }

    public Arraylist() {
        this(0.0, 0.0, 0.0f, null, 15, null);
    }

    public static final List the(Arraylist process2) {
        return process2.which;
    }

    public static final void the(Arraylist process2, List list) {
        process2.which = list;
    }

    public static final ListValue be(Arraylist process2) {
        return process2.shadowColorValue;
    }

    public static final IntegerValue and(Arraylist process2) {
        return process2.backgroundRValue;
    }

    public static final IntegerValue of(Arraylist process2) {
        return process2.backgroundGValue;
    }

    public static final IntegerValue a(Arraylist process2) {
        return process2.backgroundBValue;
    }

    public static final IntegerValue in(Arraylist process2) {
        return process2.skyDistanceValue;
    }

    public static final FloatValue to(Arraylist process2) {
        return process2.n;
    }

    public static final FloatValue have(Arraylist process2) {
        return process2.brightnessValue;
    }

    public static final IntegerValue it(Arraylist process2) {
        return process2.cRainbowSecondsValue;
    }

    public static final IntegerValue I(Arraylist process2) {
        return process2.cRainbowDistanceValue;
    }

    public static final IntegerValue that(Arraylist process2) {
        return process2.fadeDistanceValue;
    }

    public static final IntegerValue recoveredMethod_7c73b338f1bf(Arraylist process2) {
        return process2.backgroundAlphaValue;
    }

    public static final IntegerValue you(Arraylist process2) {
        return process2.liquidSlowlyDistanceValue;
    }

    public static final ListValue he(Arraylist process2) {
        return process2.know;
    }

    public static final IntegerValue with(Arraylist process2) {
        return process2.backgroundWidthValue;
    }

    public static final IntegerValue on(Arraylist process2) {
        return process2.gradinetRedValue;
    }

    public static final IntegerValue recoveredMethod_0a6b16dc7a0f(Arraylist process2) {
        return process2.gradinetGreenValue;
    }

    public static final IntegerValue say(Arraylist process2) {
        return process2.gradinetBlueValue;
    }

    public static final IntegerValue recoveredMethod_72fd9467d648(Arraylist process2) {
        return process2.gradinetRed2Value;
    }

    public static final IntegerValue they(Arraylist process2) {
        return process2.gradinetGreen2Value;
    }

    public static final IntegerValue at(Arraylist process2) {
        return process2.gradinetBlue2Value;
    }

    public static final FloatValue but(Arraylist process2) {
        return process2.gradinetOffsetValue;
    }

    public static final IntegerValue we(Arraylist process2) {
        return process2.shadowRedValue;
    }

    public static final IntegerValue his(Arraylist process2) {
        return process2.shadowGreenValue;
    }

    public static final IntegerValue from(Arraylist process2) {
        return process2.shadowBlueValue;
    }

    public static final BoolValue not(Arraylist process2) {
        return process2.shadowNoCutValue;
    }

    public static final ListValue n(Arraylist process2) {
        return process2.rectLeftValue;
    }

    public static final IntegerValue t(Arraylist process2) {
        return process2.r2Value;
    }

    public static final IntegerValue by(Arraylist process2) {
        return process2.g2Value;
    }

    public static final IntegerValue she(Arraylist process2) {
        return process2.b2Value;
    }

    public static final IntegerValue or(Arraylist process2) {
        return process2.gidentSpeedValue;
    }

    public static final FontValue as(Arraylist process2) {
        return process2.so;
    }
}
