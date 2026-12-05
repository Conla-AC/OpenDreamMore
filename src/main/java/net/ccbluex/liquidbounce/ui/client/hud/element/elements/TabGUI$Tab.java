package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import java.awt.Color;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.utils.Throwables;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.utils.render.shader.RainbowShader;
import net.ccbluex.liquidbounce.utils.render.shader.RainbowShaderConfigurer;
import net.ccbluex.liquidbounce.utils.render.shader.ShaderProgram;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

public final class TabGUI$Tab {
    @NotNull private final List<Module> modules;
    private int menuWidth;
    private float textFade;
    @NotNull private final String tabName;
    final TabGUI the;

    @NotNull
    public final List getModules() {
        return this.modules;
    }

    public final int getMenuWidth() {
        return this.menuWidth;
    }

    public final void setMenuWidth(int intValue) {
        this.menuWidth = intValue;
    }

    public final float getTextFade() {
        return this.textFade;
    }

    public final void setTextFade(float f) {
        this.textFade = f;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void drawTab(
            float f,
            float floatValue,
            int intValue,
            int intValue2,
            int intValue3,
            float floatValue2,
            boolean flag,
            @NotNull IFontRenderer iFontRenderer,
            boolean flag2,
            boolean flag3) {
        Intrinsics.checkParameterIsNotNull(iFontRenderer, "");
        int stringWidth = 0;

        Iterator moduleIterator = this.modules.iterator();
        while (true) {
            String spacedName;
            String spacedName2;

            IFontRenderer iFontRenderer2;
            String spacedName3;
            if (!moduleIterator.hasNext()) {
                float floatValue3;
                float floatValue4;
                RainbowShader attention2;

                this.menuWidth = stringWidth;

                Number number = (Number) ((Value) TabGUI.the(this.the)).get();
                float floatValue5 = (float) this.modules.size() * number.floatValue();

                if (((Boolean) ((Value) TabGUI.be(this.the)).get()).booleanValue()) {
                    float floatValue6;
                    float floatValue7;
                    RainbowShaderConfigurer shaderFactory1 = RainbowShader.be;

                    if (((Number) ((Value) TabGUI.and(this.the)).get()).floatValue() != 0.0f) {
                        floatValue7 = 1.0f / ((Number)((Value) TabGUI.and(this.the)).get()).floatValue();
                    } else {
                        floatValue7 = 0.0f;
                    }
                    float floatValue8 = floatValue7;

                    if (((Number) ((Value) TabGUI.of(this.the)).get()).floatValue() != 0.0f) {
                        floatValue6 = 1.0f / ((Number)((Value) TabGUI.of(this.the)).get()).floatValue();
                    } else {
                        floatValue6 = 0.0f;
                    }
                    float floatValue9 = floatValue6;
                    float floatValue10 = (float) (System.currentTimeMillis() % 10000L) / 10000.0F;

                    attention2 = RainbowShader.the;
                    if (flag2) {
                        attention2.the(floatValue8);

                        attention2.be(floatValue9);

                        attention2.and(floatValue10);

                        ((ShaderProgram) attention2).the();
                    }
                    Closeable shader1 = attention2;

                    Throwable throwable = null;
                    try {
                        RainbowShader shaderContext1 = (RainbowShader) shader1;

                        RenderUtilities.a(f - 1.0f, floatValue - 1.0f, f + (float) this.menuWidth - 2.0f, floatValue + floatValue5 - 1.0f, floatValue2, intValue3);
                        Unit shaderResult1 = Unit.INSTANCE;
                    } catch (Throwable throwable2) {
                        try {
                            Throwable throwable3;
                            throwable = throwable3 = throwable2;
                            throw throwable3;
                        } catch (Throwable throwable4) {
                            Throwable throwable5 = throwable4;
                            CloseableKt.closeFinally(shader1, throwable);
                            throw Throwables.rethrow(throwable5);
                        }
                    }
                    CloseableKt.closeFinally(shader1, throwable);
                }

                RenderUtilities.of(f - 1.0f, floatValue - 1.0f, f + (float) this.menuWidth - 2.0f, floatValue + floatValue5 - 1.0f, intValue2);
                RainbowShaderConfigurer shaderFactory2 = RainbowShader.be;

                if (((Number) ((Value) TabGUI.and(this.the)).get()).floatValue() != 0.0f) {
                    floatValue4 = 1.0f / ((Number)((Value) TabGUI.and(this.the)).get()).floatValue();
                } else {
                    floatValue4 = 0.0f;
                }
                float floatValue11 = floatValue4;

                if (((Number) ((Value) TabGUI.of(this.the)).get()).floatValue() != 0.0f) {
                    floatValue3 = 1.0f / ((Number)((Value) TabGUI.of(this.the)).get()).floatValue();
                } else {
                    floatValue3 = 0.0f;
                }
                float floatValue12 = floatValue3;
                float floatValue13 = (float) (System.currentTimeMillis() % 10000L) / 10000.0F;

                attention2 = RainbowShader.the;
                if (flag3) {
                    attention2.the(floatValue11);

                    attention2.be(floatValue12);

                    attention2.and(floatValue13);

                    ((ShaderProgram) attention2).the();
                }
                Closeable shader2 = attention2;

                Throwable throwable = null;
                try {
                    RainbowShader shaderContext2 = (RainbowShader) shader2;

                    Number number10 = (Number) ((Value) TabGUI.the(this.the)).get();
                    RenderUtilities.of(
                            f - 1.0f,
                            floatValue + TabGUI.a(this.the) - 1.0f,
                            f + (float) this.menuWidth - 2.0f,
                            floatValue + TabGUI.a(this.the) + number10.floatValue() - 1.0f,
                            intValue);
                    Unit shaderResult2 = Unit.INSTANCE;
                } catch (Throwable throwable6) {
                    try {
                        Throwable throwable7;
                        throwable = throwable7 = throwable6;
                        throw throwable7;
                    } catch (Throwable throwable8) {
                        Throwable throwable9 = throwable8;
                        CloseableKt.closeFinally(shader2, throwable);
                        throw Throwables.rethrow(throwable9);
                    }
                }
                CloseableKt.closeFinally(shader2, throwable);
                GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);

                int intValue4 = 0;
                Iterator moduleIterator2 = this.modules.iterator();
                while (true) {
                    String name;
                    int rgb;
                    if (!moduleIterator2.hasNext()) {
                        return;
                    }
                    Object t = moduleIterator2.next();
                    int intValue5 = intValue4++;

                    if (intValue5 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }

                    Module module2 = (Module) t;

                    if (module2.getState()) {
                        rgb = 0xFFFFFF;
                    } else {
                        rgb = new Color(205, 205, 205).getRGB();
                    }
                    int intValue6 = rgb;
                    IFontRenderer iFontRenderer3 = iFontRenderer;
                    if (!flag) {
                        name = module2.getName();
                    } else {
                        String spacedName4 = module2.getSpacedName();
                        IFontRenderer iFontRenderer4 = iFontRenderer3;

                        if (spacedName4 == null) {
                            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                        }
                        String text = spacedName4.toUpperCase();
                        Intrinsics.checkExpressionValueIsNotNull(text, "");
                        iFontRenderer3 = iFontRenderer4;
                        name = text;
                    }

                    Number number11 = (Number) ((Value) TabGUI.the(this.the)).get();

                    Number number12 = (Number) ((Value) TabGUI.in(this.the)).get();

                    Boolean flag4 = (Boolean) ((Value) TabGUI.to(this.the)).get();
                    iFontRenderer3.drawString(name, f + 2.0f, floatValue + number11.floatValue() * (float) intValue5 + number12.floatValue(), intValue6, flag4);
                }
            }
            Module module3 = (Module) moduleIterator.next();
            IFontRenderer iFontRenderer5 = iFontRenderer;
            if (flag) {
                spacedName3 = module3.getSpacedName();
                iFontRenderer2 = iFontRenderer5;

                if (spacedName3 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                String text2 = spacedName3.toUpperCase();
                Intrinsics.checkExpressionValueIsNotNull(text2, "");
                iFontRenderer5 = iFontRenderer2;
                spacedName2 = text2;
            } else {
                spacedName2 = module3.getSpacedName();
            }
            if (iFontRenderer5.getStringWidth(spacedName2) + 4 <= stringWidth) continue;
            IFontRenderer iFontRenderer6 = iFontRenderer;
            if (!flag) {
                spacedName = module3.getSpacedName();
            } else {
                spacedName3 = module3.getSpacedName();
                iFontRenderer2 = iFontRenderer6;

                if (spacedName3 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                String text3 = spacedName3.toUpperCase();
                Intrinsics.checkExpressionValueIsNotNull(text3, "");
                iFontRenderer6 = iFontRenderer2;
                spacedName = text3;
            }
            stringWidth = (int) ((float) iFontRenderer6.getStringWidth(spacedName) + 7.0F);
        }
    }

    @NotNull
    public final String getTabName() {
        return this.tabName;
    }

    public TabGUI$Tab(@NotNull TabGUI sense2, String text) {
        List list;
        Intrinsics.checkParameterIsNotNull(text, "");
        this.the = sense2;
        this.tabName = text;

        this.modules = list = (List) new ArrayList();
    }
}
