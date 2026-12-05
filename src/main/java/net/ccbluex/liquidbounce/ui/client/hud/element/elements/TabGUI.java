package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.internal.synthetic.EnumSwitchMappingsForHudDirection;
import net.ccbluex.liquidbounce.ui.client.hud.element.AbstractHudElement;
import net.ccbluex.liquidbounce.ui.client.hud.element.Border;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudAnchor;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudElementInfo;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudHorizontalAnchor;
import net.ccbluex.liquidbounce.ui.font.AwtGlyphFontRenderer;
import net.ccbluex.liquidbounce.ui.font.managed.FontCatalog;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.utils.render.shader.RainbowShader;
import net.ccbluex.liquidbounce.utils.render.shader.RainbowShaderConfigurer;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.FontValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

@HudElementInfo(the = "TabGUI")
public final class TabGUI extends AbstractHudElement {
    private final FloatValue rainbowXValue;
    private final FloatValue rainbowYValue;
    private final IntegerValue rectangleRedValue;
    private final IntegerValue rectangleGreenValue;
    private final IntegerValue rectangleBlueValue;
    private final IntegerValue rectangleAlphaValue;
    private final BoolValue rectangleRainbowValue;
    private final IntegerValue backgroundRedValue;
    private final IntegerValue backgroundGreenValue;
    private final IntegerValue backgroundBlueValue;
    private final IntegerValue backgroundAlphaValue;
    private final BoolValue borderValue;
    private final FloatValue borderStrengthValue;
    private final IntegerValue borderRedValue;
    private final IntegerValue borderGreenValue;
    private final IntegerValue borderBlueValue;
    private final IntegerValue borderAlphaValue;
    private final BoolValue borderRainbowValue;
    private final BoolValue arrowsValue;
    private final FontValue fontValue;
    private final BoolValue textShadowValue;
    private final BoolValue textFadeValue;
    private final FloatValue textPositionYValue;
    private final FloatValue his;
    private final FloatValue tabHeightValue;
    private final BoolValue upperCaseValue;
    private final List<TabGUI$Tab> n;
    private boolean t;
    private int by;
    private int she;
    private float or;
    private float as;

    @Nullable
    @Override
    public Border you() {
        this.recoveredMethod_14115eac0cc4();

        AwtGlyphFontRenderer.the.the(true);

        IFontRenderer font = (IFontRenderer) this.fontValue.get();

        boolean rectangleRainbow = (Boolean) this.rectangleRainbowValue.get();

        int intValue = ((Number) this.backgroundRedValue.get()).intValue();

        int rgb = ((Number) this.backgroundGreenValue.get()).intValue();

        int rgb2 = ((Number) this.backgroundBlueValue.get()).intValue();

        Number backgroundAlpha = (Number) this.backgroundAlphaValue.get();
        Color color = new Color(intValue, rgb, rgb2, backgroundAlpha.intValue());

        Boolean borderRainbow = (Boolean) this.borderRainbowValue.get();
        Color black;
        if (borderRainbow) {
            black = Color.black;
        } else {
            intValue = ((Number) this.borderRedValue.get()).intValue();

            rgb = ((Number) this.borderGreenValue.get()).intValue();

            rgb2 = ((Number) this.borderBlueValue.get()).intValue();

            Number borderAlpha = (Number) this.borderAlphaValue.get();
            black = new Color(intValue, rgb, rgb2, borderAlpha.intValue());
        }

        Color color2 = black;
        float floatValue = this.n.size();

        float floatValue2 = floatValue * ((Number) this.tabHeightValue.get()).floatValue();

        RenderUtilities.of(1.0F, 0.0F, ((Number) this.his.get()).floatValue(), floatValue2, color.getRGB());

        if ((Boolean) this.borderValue.get()) {
            RainbowShaderConfigurer rainbowShaderConfigurer = RainbowShader.be;

            boolean borderRainbow2 = (Boolean) this.borderRainbowValue.get();

            Number rainbowX = (Number) this.rainbowXValue.get();
            float floatValue3;
            if (rainbowX.floatValue() != 0.0F) {
                floatValue3 = 1.0F / ((Number) this.rainbowXValue.get()).floatValue();
            } else {
                floatValue3 = 0.0F;
            }

            float floatValue4;
            float floatValue5;

            floatValue4 = floatValue3;
            Number rainbowY = (Number) this.rainbowYValue.get();
            float floatValue6;

            if (((floatValue6 = rainbowY.floatValue() - 0.0F) == 0.0F
                            ? 0
                            : (floatValue6 < 0.0F ? -1 : 1))
                    != 0) {
                floatValue5 = 1.0F / ((Number) this.rainbowYValue.get()).floatValue();
            } else {
                floatValue5 = 0.0F;
            }

            float floatValue7 = floatValue5;

            float floatValue8 = (float) (System.currentTimeMillis() % 10000);

            intValue = -1738337680;

            float floatValue9 = floatValue8 / 10000.0F;

            RainbowShader rainbowShader = RainbowShader.the;
            if (borderRainbow2) {
                rainbowShader.the(floatValue4);
                rainbowShader.be(floatValue7);
                rainbowShader.and(floatValue9);
                rainbowShader.the();
            }

            borderRainbow2 = false;
            Throwable throwable = (Throwable) null;

            try {
                try {
                    float floatValue10 = ((Number) this.his.get()).floatValue();

                    float floatValue11 = ((Number) this.borderStrengthValue.get()).floatValue();
                    Intrinsics.checkExpressionValueIsNotNull(color2, "");
                    RenderUtilities.a(1.0F, 0.0F, floatValue10, floatValue2, floatValue11, color2.getRGB());
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable throwable2) {
                    throwable = throwable2;
                    throw throwable2;
                }
            } catch (Throwable throwable3) {
                CloseableKt.closeFinally(rainbowShader, throwable);
                throw throwable3;
            }

            CloseableKt.closeFinally(rainbowShader, throwable);
        }

        if (rectangleRainbow) {
            black = Color.black;
        } else {
            intValue = ((Number) this.rectangleRedValue.get()).intValue();

            rgb = ((Number) this.rectangleGreenValue.get()).intValue();

            rgb2 = ((Number) this.rectangleBlueValue.get()).intValue();

            Number rectangleAlpha = (Number) this.rectangleAlphaValue.get();
            black = new Color(intValue, rgb, rgb2, rectangleAlpha.intValue());
        }

        Color color3 = black;
        RainbowShaderConfigurer rainbowShaderConfigurer2 = RainbowShader.be;

        Number rainbowX2 = (Number) this.rainbowXValue.get();
        float floatValue12;
        if (rainbowX2.floatValue() != 0.0F) {
            floatValue12 = 1.0F / ((Number) this.rainbowXValue.get()).floatValue();
        } else {
            floatValue12 = 0.0F;
        }

        float floatValue13 = floatValue12;

        Number rainbowY2 = (Number) this.rainbowYValue.get();
        float floatValue14;
        if (rainbowY2.floatValue() == 0.0F) {
            floatValue14 = 0.0F;
        } else {
            floatValue14 = 1.0F / ((Number) this.rainbowYValue.get()).floatValue();
        }

        RainbowShader rainbowShader2;

        float floatValue15 = floatValue14;
        long longValue = System.currentTimeMillis();

        intValue = -1021357585;

        intValue = 815810408;

        float floatValue16 = (float) (longValue % 10000) / 10000.0F;

        rainbowShader2 = RainbowShader.the;
        if (rectangleRainbow) {
            rainbowShader2.the(floatValue13);
            rainbowShader2.be(floatValue15);
            rainbowShader2.and(floatValue16);
            rainbowShader2.the();
        }

        RainbowShader rainbowShader3 = rainbowShader2;

        Throwable throwable4 = (Throwable) null;

        try {
            try {
                RenderUtilities.the(1.0F, 1 + this.or - 1, ((Number) this.his.get()).floatValue(), this.or + ((Number) this.tabHeightValue.get()).floatValue(), color3);
                Unit unit2 = Unit.INSTANCE;
            } catch (Throwable throwable5) {
                throwable4 = throwable5;
                throw throwable5;
            }
        } catch (Throwable throwable6) {
            CloseableKt.closeFinally(rainbowShader3, throwable4);
            throw throwable6;
        }

        CloseableKt.closeFinally(rainbowShader3, throwable4);
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
        float floatValue17 = 1.0F;
        Iterable iterable = this.n;

        int intValue2 = 0;

        for (Object value : iterable) {
            int intValue3 = intValue2;
            intValue2++;

            if (intValue3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }

            TabGUI$Tab tab = (TabGUI$Tab) value;

            Boolean upperCase = (Boolean) this.upperCaseValue.get();
            String tabName;
            if (upperCase) {
                String tabName2 = tab.getTabName();

                if (tabName2 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }

                tabName = tabName2.toUpperCase();
                Intrinsics.checkExpressionValueIsNotNull(tabName, "");
            } else {
                tabName = tab.getTabName();
            }

            String text = tabName;
            HudAnchor hudAnchor = this.say();
            float textFade;
            if (hudAnchor.the() == HudHorizontalAnchor.RIGHT) {
                textFade = ((Number) this.his.get()).floatValue() - font.getStringWidth(text) - tab.getTextFade() - 3;
            } else {
                textFade = tab.getTextFade() + 5;
            }

            float floatValue18 = textFade;

            float floatValue19 = floatValue17 + ((Number) this.textPositionYValue.get()).floatValue();
            int rgb3;
            if (this.by == intValue3) {
                rgb3 = 16777215;
            } else {
                intValue = 107520;

                rgb = -1641475702;

                rgb = 1326745797;

                rgb3 = new Color(210, 210, 210).getRGB();
            }

            font.drawString(text, floatValue18, floatValue19, rgb3, (Boolean) this.textShadowValue.get());

            boolean arrows = (Boolean) this.arrowsValue.get();
            if (arrows) {
                if (this.say().the() == HudHorizontalAnchor.RIGHT) {
                    String text2 = !this.t && this.by == intValue3 ? ">" : "<";
                    intValue = -239960593;

                    rgb = 46596096;

                    float floatValue20 = floatValue17 + 2.0F;
                    rgb2 = 1444631484;

                    rgb2 = -1676238557;

                    font.drawString(text2, 3.0F, floatValue20, 16777215, (Boolean) this.textShadowValue.get());
                } else {
                    String text3 = !this.t && this.by == intValue3 ? "<" : ">";

                    float floatValue21 = ((Number) this.his.get()).floatValue() - 8.0F;
                    float floatValue22 = floatValue17 + 2.0F;
                    rgb2 = 67108860;

                    font.drawString(text3, floatValue21, floatValue22, 16777215, (Boolean) this.textShadowValue.get());
                }
            }

            if (intValue3 == this.by && !this.t) {
                HudAnchor hudAnchor2 = this.say();
                float floatValue23;
                if (hudAnchor2.the() == HudHorizontalAnchor.RIGHT) {
                    floatValue23 = 1.0F - tab.getMenuWidth();
                } else {
                    floatValue23 = ((Number) this.his.get()).floatValue() + 5;
                }

                float floatValue24 = floatValue23;
                Intrinsics.checkExpressionValueIsNotNull(color3, "");
                rgb = color3.getRGB();
                rgb2 = color.getRGB();
                Intrinsics.checkExpressionValueIsNotNull(color2, "");
                int rgb4 = color2.getRGB();

                float floatValue25 = ((Number) this.borderStrengthValue.get()).floatValue();

                boolean upperCase2 = (Boolean) this.upperCaseValue.get();

                boolean borderRainbow3 = (Boolean) this.borderRainbowValue.get();

                tab.drawTab(floatValue24, floatValue17, rgb, rgb2, rgb4, floatValue25, upperCase2, font, borderRainbow3, rectangleRainbow);
            }

            Number tabHeight = (Number) this.tabHeightValue.get();
            floatValue17 += tabHeight.floatValue();
        }

        AwtGlyphFontRenderer.the.the(false);

        Number number = (Number) this.his.get();
        return new Border(1.0F, 0.0F, number.floatValue(), floatValue2);
    }

    @Override
    public void the(char c, int intValue) {
        switch (intValue) {
            case 28:
                {
                    this.the(TabGuiAction.TOGGLE);
                    return;
                }
            default:
                {
                    return;
                }
            case 200:
                {
                    this.the(TabGuiAction.UP);
                    return;
                }
            case 208:
                {
                    this.the(TabGuiAction.DOWN);
                    return;
                }
            case 205:
                {
                    this.the(((AbstractHudElement) this).say().the() == HudHorizontalAnchor.RIGHT ? TabGuiAction.LEFT : TabGuiAction.RIGHT);
                    return;
                }
            case 203:
        }

        this.the(((AbstractHudElement) this).say().the() == HudHorizontalAnchor.RIGHT ? TabGuiAction.RIGHT : TabGuiAction.LEFT);
    }

    private final void recoveredMethod_14115eac0cc4() {
        int intValue;

        intValue = RenderUtilities.the;

        float f = ((Number) ((Value) this.tabHeightValue).get()).floatValue() * (float) this.by;

        if ((int) this.or != (int) f) {
            if (!(f > this.or)) {
                this.or = this.or - 0.1F * (float) intValue;
            } else {
                this.or = this.or + 0.1F * (float) intValue;
            }
        } else {
            this.or = f;
        }

        float floatValue = ((Number)((Value) this.tabHeightValue).get()).floatValue() * (float) this.she;

        if ((int) this.as != (int) floatValue) {
            if (!(floatValue > this.as)) {
                this.as = this.as - 0.1F * (float) intValue;
            } else {
                this.as = this.as + 0.1F * (float) intValue;
            }
        } else {
            this.as = floatValue;
        }

        if (this.t) {
            this.as = 0.0f;
        }

        if (((Boolean) ((Value) this.textFadeValue).get()).booleanValue()) {
            Iterable iterable = this.n;

            int intValue2 = 0;
            Iterator iterator2 = iterable.iterator();
            while (true) {
                TabGUI$Tab tabGUI$Tab;

                if (!iterator2.hasNext()) {
                    return;
                }
                Object t = iterator2.next();
                int intValue3 = intValue2++;
                if (intValue3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                tabGUI$Tab = (TabGUI$Tab) t;
                if (intValue3 == this.by) {
                    float floatValue2 = tabGUI$Tab.getTextFade() - (float) 4;
                    float floatValue3 = floatValue2 == 0.0f ? 0 : (floatValue2 < 0.0f ? -1 : 1);
                    if (!(!(floatValue3 < 0) && floatValue3 >= 0)) {

                        TabGUI$Tab tabGUI$Tab3 = tabGUI$Tab;
                        tabGUI$Tab3.setTextFade(tabGUI$Tab3.getTextFade() + 0.05F * (float) intValue);
                    }
                    if (!(tabGUI$Tab.getTextFade() > (float) 4)) continue;
                    tabGUI$Tab.setTextFade(4.0F);
                    continue;
                }

                float textFade = tabGUI$Tab.getTextFade() - 0.0f;
                float floatValue4 = textFade == 0.0f ? 0 : (textFade > 0.0f ? 1 : -1);

                if (!(!(floatValue4 > 0) && floatValue4 <= 0)) {
                    TabGUI$Tab tabGUI$Tab8 = tabGUI$Tab;

                    tabGUI$Tab8.setTextFade(tabGUI$Tab8.getTextFade() - 0.05F * (float) intValue);
                }

                if (!(tabGUI$Tab.getTextFade() < 0.0f)) continue;

                tabGUI$Tab.setTextFade(0.0f);
            }
        }

        Iterator iterator3 = this.n.iterator();
        while (iterator3.hasNext()) {
            TabGUI$Tab tabGUI$Tab = (TabGUI$Tab) iterator3.next();

            if (tabGUI$Tab.getTextFade() > 0.0f) {
                tabGUI$Tab.setTextFade(tabGUI$Tab.getTextFade() - 0.05F * (float) intValue);
            }

            if (!(tabGUI$Tab.getTextFade() < 0.0f)) continue;

            tabGUI$Tab.setTextFade(0.0f);
        }
        return;
    }

    private final void the(TabGuiAction tabGuiAction) {
        boolean flag = false;
        int she = EnumSwitchMappingsForHudDirection.the[tabGuiAction.ordinal()];

        switch (she) {
            case 2:
                if (this.t) {
                    this.by = this.by + 1;
                    if (this.by > this.n.size() - 1) {
                        byte byteValue = 0;
                        this.by = byteValue;

                        this.or = ((Number) this.tabHeightValue.get()).floatValue() * this.by;
                    }
                } else {
                    this.she = this.she + 1;
                    she = this.she;

                    if (she > this.n.get(this.by).getModules().size() - 1) {
                        byte byteValue2 = 0;
                        this.she = byteValue2;

                        this.as = ((Number) this.tabHeightValue.get()).floatValue() * this.she;
                    }
                }
                break;
            case 3:
                if (!this.t) {
                    this.t = true;
                }
                break;
            case 1:
                if (this.t) {
                    this.by = this.by + -1;
                    if (this.by < 0) {
                        this.by = this.n.size() - 1;

                        this.or = ((Number) this.tabHeightValue.get()).floatValue() * this.by;
                    }
                } else {
                    this.she = this.she + -1;
                    if (this.she < 0) {
                        this.she = this.n.get(this.by).getModules().size() - 1;

                        this.as = ((Number) this.tabHeightValue.get()).floatValue() * this.she;
                    }
                }
                break;
            case 4:
                if (this.t && this.t) {
                    this.t = false;
                    byte byteValue3 = 0;
                    this.she = byteValue3;
                    break;
                }

                flag = true;
                break;
            case 5:
                if (!this.t) {
                    flag = true;
                }
        }

        if (!flag) {
            return;
        }

        int she2 = this.she;

        ((Module) this.n.get(this.by).getModules().get(she2)).toggle();
    }

    public TabGUI(double d, double doubleValue) {
        super(d, doubleValue, 0.0f, null, 12, null);

        this.rainbowXValue = new FloatValue("Rainbow-X", (-1000.0F), (-2000.0F), 2000.0F);
        this.rainbowYValue = new FloatValue("Rainbow-Y", (-1000.0F), (-2000.0F), 2000.0F);
        this.rectangleRedValue = new IntegerValue("Rectangle Red", 0, 0, 255);
        this.rectangleGreenValue = new IntegerValue("Rectangle Green", 148, 0, 255);
        this.rectangleBlueValue = new IntegerValue("Rectangle Blue", 255, 0, 255);
        this.rectangleAlphaValue = new IntegerValue("Rectangle Alpha", 140, 0, 255);
        this.rectangleRainbowValue = new BoolValue("Rectangle Rainbow", false);
        this.backgroundRedValue = new IntegerValue("Background Red", 0, 0, 255);
        this.backgroundGreenValue = new IntegerValue("Background Green", 0, 0, 255);
        this.backgroundBlueValue = new IntegerValue("Background Blue", 0, 0, 255);
        this.backgroundAlphaValue = new IntegerValue("Background Alpha", 150, 0, 255);
        this.borderValue = new BoolValue("Border", true);
        this.borderStrengthValue = new FloatValue("Border Strength", 2.0f, 1.0f, 5.0F);
        this.borderRedValue = new IntegerValue("Border Red", 0, 0, 255);
        this.borderGreenValue = new IntegerValue("Border Green", 0, 0, 255);
        this.borderBlueValue = new IntegerValue("Border Blue", 0, 0, 255);
        this.borderAlphaValue = new IntegerValue("Border Alpha", 150, 0, 255);
        this.borderRainbowValue = new BoolValue("Border Rainbow", false);
        this.arrowsValue = new BoolValue("Arrows", true);
        IFontRenderer iFontRenderer = FontCatalog.be;
        Intrinsics.checkExpressionValueIsNotNull(iFontRenderer, "");
        this.fontValue = new FontValue("Font", iFontRenderer);
        this.textShadowValue = new BoolValue("TextShadow", false);
        this.textFadeValue = new BoolValue("TextFade", true);
        this.textPositionYValue = new FloatValue("TextPosition-Y", 2.0f, 0.0f, 5.0F);
        this.his = new FloatValue("Width", 60.0F, 55.0F, 100.0F);
        this.tabHeightValue = new FloatValue("TabHeight", 12.0F, 10.0F, 15.0F);
        this.upperCaseValue = new BoolValue("UpperCase", false);

        List list = new ArrayList();
        this.n = list;
        this.t = true;
        ModuleCategory[] moduleCategoryArray = ModuleCategory.values();
        int length = moduleCategoryArray.length;
        for (int i = 0; i < length; i += 55) {
            ModuleCategory moduleCategory;

            String text = (moduleCategory = moduleCategoryArray[i]).and();
            Intrinsics.checkExpressionValueIsNotNull(text, "");
            TabGUI$Tab tabGUI$Tab = new TabGUI$Tab(this, text);

            Iterable iterable = LiquidBounce.INSTANCE.getModuleManager().getModules();

            Iterable iterable2 = iterable;
            Collection collection2 = new ArrayList();

            Iterator iterator2 = iterable2.iterator();
            while (iterator2.hasNext()) {
                Object t = iterator2.next();

                if (moduleCategory != ((Module) t).getCategory()) continue;
                collection2.add(t);
            }
            iterable = (List) collection2;

            for (Object moduleEntry : iterable) {
                Module module2 = (Module) moduleEntry;

                tabGUI$Tab.getModules().add(module2);
            }

            this.n.add(tabGUI$Tab);
            i -= 54;
        }
    }

    public TabGUI(
            double d,
            double doubleValue,
            int intValue,
            DefaultConstructorMarker defaultConstructorMarker) {
        this((intValue & 1) != 0 ? 5.0D : d, (intValue & 2) != 0 ? 25.0D : doubleValue);
    }

    public TabGUI() {
        this(0.0, 0.0, 3, (DefaultConstructorMarker) null);
    }

    public static final FloatValue the(TabGUI sense2) {
        return sense2.tabHeightValue;
    }

    public static final BoolValue be(TabGUI sense2) {
        return sense2.borderValue;
    }

    public static final FloatValue and(TabGUI sense2) {
        return sense2.rainbowXValue;
    }

    public static final FloatValue of(TabGUI sense2) {
        return sense2.rainbowYValue;
    }

    public static final float a(TabGUI sense2) {
        return sense2.as;
    }

    public static final void the(TabGUI sense2, float f) {
        sense2.as = f;
    }

    public static final FloatValue in(TabGUI sense2) {
        return sense2.textPositionYValue;
    }

    public static final BoolValue to(TabGUI sense2) {
        return sense2.textShadowValue;
    }
}
