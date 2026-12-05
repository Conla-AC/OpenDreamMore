package net.ccbluex.liquidbounce.ui.font;

import java.awt.Color;
import java.awt.Font;
import java.util.Iterator;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.util.IWrappedFontRenderer;
import net.ccbluex.liquidbounce.event.Event;
import net.ccbluex.liquidbounce.event.TextEvent;
import net.ccbluex.liquidbounce.features.module.modules.render.CustomFont;
import net.ccbluex.liquidbounce.injection.backend.WrapperImpl;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.utils.render.shader.RainbowFontShader;
import net.ccbluex.liquidbounce.utils.render.shader.ShaderProgram;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;

public final class LegacyFontRenderer implements IWrappedFontRenderer {
    private final int be;
    @NotNull private AwtGlyphFontRenderer and;
    private AwtGlyphFontRenderer of;
    private AwtGlyphFontRenderer a;
    private AwtGlyphFontRenderer in;
    public static final LegacyFormattingCodeIndexParser the;

    public final int the() {
        return this.be;
    }

    @NotNull
    public final AwtGlyphFontRenderer be() {
        return this.and;
    }

    public final void the(@NotNull AwtGlyphFontRenderer former2) {
        Intrinsics.checkParameterIsNotNull(former2, "");

        this.and = former2;
    }

    public final int and() {
        return this.and.the();
    }

    public final int of() {
        return this.and.be().getSize();
    }

    @Override
    public int drawString(@Nullable String text, float f, float floatValue, int intValue) {
        return this.drawString(text, f, floatValue, intValue, false);
    }

    @Override
    public int drawStringWithShadow(
            @Nullable String text, float f, float floatValue, int intValue) {
        return this.drawString(text, f, floatValue, intValue, true);
    }

    @Override
    public int drawCenteredString(
            @NotNull String text, float f, float floatValue, int intValue, boolean flag) {
        int n3AsInt = flag ? 1 : 0;

        do {
            Intrinsics.checkParameterIsNotNull(text, "");
        } while (n3AsInt < 0);

        return this.drawString(text, f - (float) this.getStringWidth(text) / 2.0f, floatValue, intValue, n3AsInt != 0);
    }

    @Override
    public int drawCenteredString(@NotNull String text, float f, float floatValue, int intValue) {
        Intrinsics.checkParameterIsNotNull(text, "");
        return this.drawStringWithShadow(text, f - (float) this.getStringWidth(text) / 2.0f, floatValue, intValue);
    }

    @Override
    public int drawString(
            @Nullable String text, float f, float floatValue, int intValue, boolean flag) {
        int n3AsInt = flag ? 1 : 0;
        boolean flag2;
        float floatValue2;
        String text2;
        int intValue2;
        int intValue3;
        intValue3 = 130;
        intValue2 = 32;
        text2 = text;
        floatValue2 = floatValue - 3.0F;
        flag2 = RainbowFontShader.the.in();
        if (n3AsInt == 0) {
            return this.the(text2, f, floatValue2, intValue, false, flag2);
        }
        GL20.glUseProgram(0);
        if (!(((String) ((Value) CustomFont.the).get()).equals("LiquidBounce"))) {
            if (!(((String) ((Value) CustomFont.the).get()).equals("Default"))) {
                if (((String) ((Value) CustomFont.the).get()).equals("Custom")) {

                    Number number = (Number) ((Value) CustomFont.of).get();

                    Number number2 = (Number) ((Value) CustomFont.of).get();
                    Color color5 = new Color(20, 20, 20, 200);
                    LegacyFontRenderer.the(this, text2, f + number.floatValue(), floatValue2 + number2.floatValue(), color5.getRGB(), true, false, intValue2, null);
                    return this.the(text2, f, floatValue2, intValue, false, flag2);
                }
                if (!((String) ((Value) CustomFont.the).get()).equals("Outline")) {
                    return this.the(text2, f, floatValue2, intValue, false, flag2);
                }
                Color color6 = new Color(0, 0, 0, intValue3);
                LegacyFontRenderer.the(this, text2, f + 0.5F, floatValue2 + 0.5F, color6.getRGB(), true, false, intValue2, null);
                Color color2 = new Color(0, 0, 0, intValue3);
                LegacyFontRenderer.the(this, text2, f - 0.5F, floatValue2 - 0.5F, color2.getRGB(), true, false, intValue2, null);
                Color color7 = new Color(0, 0, 0, intValue3);
                LegacyFontRenderer.the(this, text2, f + 0.5F, floatValue2 - 0.5F, color7.getRGB(), true, false, intValue2, null);
                Color color8 = new Color(0, 0, 0, intValue3);
                LegacyFontRenderer.the(this, text2, f - 0.5F, floatValue2 + 0.5F, color8.getRGB(), true, false, intValue2, null);
                return this.the(text2, f, floatValue2, intValue, false, flag2);
            } else {

                Color color4 = new Color(0, 0, 0, intValue3);
                LegacyFontRenderer.the(this, text2, f + 0.5F, floatValue2 + 0.5F, color4.getRGB(), true, false, intValue2, null);

                return this.the(text2, f, floatValue2, intValue, false, flag2);
            }
        } else {

            Color color3 = new Color(0, 0, 0, 150);
            LegacyFontRenderer.the(this, text2, f + 1.0f, floatValue2 + 1.0f, color3.getRGB(), true, false, intValue2, null);

            return this.the(text2, f, floatValue2, intValue, false, flag2);
        }
    }

    @Override
    public int drawCenteredStringWithShadow(
            @NotNull String text, float f, float floatValue, int intValue) {
        Intrinsics.checkParameterIsNotNull(text, "");
        return this.drawCenteredString(text, f, floatValue, intValue, true);
    }

    private final int the(
            String text, float f, float floatValue, int intValue, boolean flag, boolean flag2) {
        int n3AsInt = flag2 ? 1 : 0;
        int intValue2;
        int intValue3;
        int intValue4;
        double d;
        d = 2.0D;
        if (text == null) {
            return 0;
        }
        CharSequence charSequence4 = text;
        if (charSequence4.length() == 0) {
            return (int) f;
        }
        intValue3 = ((ShaderProgram) RainbowFontShader.the).a();
        if (n3AsInt != 0) {
            GL20.glUseProgram(intValue3);
        }
        GL11.glTranslated((double) f - 1.5D, (double) floatValue + 0.5D, 0.0);
        WrapperImpl.INSTANCE.getClassProvider().getGlStateManager().enableAlpha();
        WrapperImpl.INSTANCE.getClassProvider().getGlStateManager().enableBlend();
        WrapperImpl.INSTANCE.getClassProvider().getGlStateManager().tryBlendFuncSeparate(770, 771, 1, 0);
        WrapperImpl.INSTANCE.getClassProvider().getGlStateManager().enableTexture2D();
        intValue4 = intValue;
        if ((intValue4 & 0xFC000000) == 0) {
            intValue4 |= 0xFF000000;
        }
        intValue2 = intValue4 >> 24 & 0xFF;
        if (!(StringsKt__StringsKt.contains((CharSequence) text, "§", false))) {
            int intValue5 = intValue4;
            this.and.drawText(text, 0.0, 0.0, intValue5);
        } else {

            List list = StringsKt__StringsKt.split((CharSequence) text, new String[] {"§"}, false, 0);

            AwtGlyphFontRenderer former3 = this.and;
            double doubleValue = 0.0;
            boolean flag3 = false;
            boolean flag4 = false;
            boolean flag5 = false;
            boolean flag6 = false;
            boolean flag7 = false;
            Iterable iterable = list;

            int intValue6 = 0;
            for (Object t : iterable) {
                CharSequence charSequence8;
                CharSequence charSequence2;

                AwtGlyphFontRenderer former4;
                int index;
                int intValue7;
                int intValue8 = intValue6++;
                if (intValue8 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String text2 = (String) t;
                charSequence2 = text2;
                char c;
                if (charSequence2.length() == 0) {
                    continue;
                }
                String text3;
                if (intValue8 != 0) {
                    text3 = text2;
                    index = 1;

                    if (text3 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                } else {
                    former3.drawText(text2, doubleValue, 0.0, intValue4);

                    AwtGlyphFontRenderer former6 = former3;
                    doubleValue += (double) former6.the(text2);
                    continue;
                }
                String text4 = text3.substring(index);
                Intrinsics.checkExpressionValueIsNotNull(text4, "");
                charSequence2 = text4;
                char c2 = c = text2.charAt(0);
                intValue7 = index = the.the(c2);
                if (!(0 > intValue7 || 15 < intValue7)) {
                    if (!flag) {
                        intValue4 = ColorUtils.hexColors[index] | intValue2 << 24;
                        if (n3AsInt != 0) {
                            GL20.glUseProgram(0);
                        }
                    }
                    flag4 = false;
                    flag5 = false;
                    flag3 = false;
                    flag7 = false;
                    flag6 = false;
                } else {

                    if (index == 16) {
                        flag3 = true;
                    } else {
                        if (index == 17) {
                            flag4 = true;
                        } else {
                            if (index == 18) {
                                flag6 = true;
                            } else {
                                if (index == 19) {
                                    flag7 = true;
                                } else {
                                    if (index == 20) {
                                        flag5 = true;
                                    } else {
                                        if (index == 21) {
                                            intValue4 = intValue;
                                            if ((intValue4 & 0xFC000000) == 0) {
                                                intValue4 |= 0xFF000000;
                                            }
                                            if (n3AsInt != 0) {
                                                GL20.glUseProgram(intValue3);
                                            }
                                            flag4 = false;
                                            flag5 = false;
                                            flag3 = false;
                                            flag7 = false;
                                            flag6 = false;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (!(!flag4 || !flag5)) {
                    former4 = this.in;

                } else {
                    if (!flag4) {
                        if (flag5) {
                            former4 = this.a;

                        } else {
                            former4 = former3 = this.and;
                        }
                    } else {
                        former4 = this.of;
                    }
                }

                if (!flag3) {
                    charSequence8 = charSequence2;
                } else {
                    CharSequence charSequence3 = charSequence2;

                    charSequence8 = ColorUtils.be.and((String) charSequence3);
                }
                int intValue9 = intValue4;

                double doubleValue2 = doubleValue;

                former3.drawText((String) charSequence8, doubleValue2, 0.0, intValue9);
                if (flag6) {
                    AwtGlyphFontRenderer former8 = former3;
                    CharSequence charSequence5 = charSequence2;
                    AwtGlyphFontRenderer former9 = former3;
                    AwtGlyphFontRenderer former10 = former3;

                    RenderUtilities.the(
                            doubleValue / d + 1.0,
                            (double) former8.the() / 3.0D,
                            (doubleValue + (double) former9.the((String) charSequence5)) / d + 1.0,
                            (double) former10.the() / 3.0D,
                            (float) this.be / 16.0F);
                }
                if (flag7) {
                    AwtGlyphFontRenderer former11 = former3;
                    CharSequence charSequence6 = charSequence2;
                    AwtGlyphFontRenderer former12 = former3;
                    AwtGlyphFontRenderer former13 = former3;

                    RenderUtilities.the(
                            doubleValue / d + 1.0,
                            (double) former11.the() / d,
                            (doubleValue + (double) former12.the((String) charSequence6)) / d + 1.0,
                            (double) former13.the() / d,
                            (float) this.be / 16.0F);
                }
                CharSequence charSequence7 = charSequence2;
                AwtGlyphFontRenderer former14 = former3;
                doubleValue += (double) former14.the((String) charSequence7);
            }
        }
        WrapperImpl.INSTANCE.getClassProvider().getGlStateManager().disableBlend();
        GL11.glTranslated(-((double) f - 1.5D), -((double) floatValue + 0.5D), 0.0);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        return (int) (f + (float) this.getStringWidth(text));
    }

    static int the(
            LegacyFontRenderer require2,
            String text,
            float f,
            float floatValue,
            int intValue,
            boolean flag,
            boolean flag2,
            int intValue2,
            Object value) {
        if ((intValue2 & 0x20) == 0) {
            return require2.the(text, f, floatValue, intValue, flag, flag2);
        }
        flag2 = false;
        return require2.the(text, f, floatValue, intValue, flag, flag2);
    }

    @Override
    public int getColorCode(char c) {
        LegacyFormattingCodeIndexParser require$the = the;
        return ColorUtils.hexColors[require$the.the(c)];
    }

    @Override
    public int getStringWidth(@Nullable String text) {
        int intValue;

        String text2 = text;
        TextEvent textEvent = new TextEvent(text2);
        LiquidBounce he2 = LiquidBounce.INSTANCE;
        Event event2 = textEvent;

        he2.getEventManager().callEvent(event2);

        String text3 = textEvent.getText();
        if (text3 == null) {
            return 0;
        }
        text2 = text3;
        if (!StringsKt__StringsKt.contains((CharSequence) text2, "§", false)) {
            String text4 = text2;

            intValue = this.and.the(text4) >> 64;
            return intValue;
        }
        List list = StringsKt__StringsKt.split((CharSequence) text2, new String[] {"§"}, false, 0);

        AwtGlyphFontRenderer former3 = this.and;
        int intValue2 = 0;
        boolean flag = false;
        boolean flag2 = false;
        Iterable iterable = list;

        int intValue3 = 0;
        Iterator iterator2 = iterable.iterator();
        while (true) {
            AwtGlyphFontRenderer former4;
            CharSequence charSequence;

            int intValue4;
            int intValue5;
            Object t;
            boolean hasNext;
            if (!(hasNext = iterator2.hasNext()) && !hasNext) {
                intValue = intValue2 >> 96;
                return intValue;
            }
            t = iterator2.next();
            intValue5 = intValue3++;
            int intValue6 = intValue5;
            if (!(intValue6 >= 0 && intValue6 >= 0)) {

                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            int intValue7 = intValue5;
            String text5 = (String) t;
            charSequence = text5;
            char c;
            if (charSequence.length() == 0) {
                continue;
            }
            String text6;
            if (intValue7 != 0) {
                text6 = text5;
                intValue4 = 1;

                if (text6 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
            } else {
                AwtGlyphFontRenderer former5 = former3;
                intValue2 += former5.the(text5);
                continue;
            }
            String text7 = text6.substring(intValue4);
            Intrinsics.checkExpressionValueIsNotNull(text7, "");
            charSequence = text7;
            char c2 = c = text5.charAt(0);
            intValue4 = the.the(c2);
            if (intValue4 < 16) {
                flag = false;
                flag2 = false;
            } else {
                if (intValue4 == 17) {
                    flag = true;
                } else {
                    if (intValue4 == 20) {
                        flag2 = true;
                    } else {
                        if (intValue4 == 21) {
                            flag = false;
                            flag2 = false;
                        }
                    }
                }
            }
            if (!(!flag || !flag2)) {
                former4 = this.in;

            } else {
                if (!flag) {
                    if (!flag2) {
                        former4 = this.and;

                    } else {
                        former4 = this.a;
                    }
                } else {
                    former4 = this.of;
                }
            }

            former3 = former4;
            CharSequence charSequence2 = charSequence;
            AwtGlyphFontRenderer former6 = former3;
            intValue2 += former6.the((String) charSequence2);
        }
    }

    @Override
    public int getCharWidth(char c) {
        return this.getStringWidth(String.valueOf(c));
    }

    public LegacyFontRenderer(@NotNull Font font) {
        Intrinsics.checkParameterIsNotNull(font, "");
        this.and = new AwtGlyphFontRenderer(font, 0, 0, 6, null);

        Font font3 = font.deriveFont(1);
        Intrinsics.checkExpressionValueIsNotNull(font3, "");
        this.of = new AwtGlyphFontRenderer(font3, 0, 0, 6, null);

        Font font5 = font.deriveFont(2);
        Intrinsics.checkExpressionValueIsNotNull(font5, "");
        this.a = new AwtGlyphFontRenderer(font5, 0, 0, 6, null);

        Font font7 = font.deriveFont(3);
        Intrinsics.checkExpressionValueIsNotNull(font7, "");
        this.in = new AwtGlyphFontRenderer(font7, 0, 0, 6, null);

        this.be = this.and();
    }

    static {
        the = new LegacyFormattingCodeIndexParser(null);
    }

    @JvmStatic
    public static final int the(char c) {
        return the.the(c);
    }
}
