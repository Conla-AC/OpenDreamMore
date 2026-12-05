package net.ccbluex.liquidbounce.utils;

import java.awt.Color;
import java.util.Random;
import java.util.regex.Pattern;
import kotlin.TypeCastException;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.modules.render.HUD;
import net.minecraft.client.Minecraft;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ColorUtils {
    @NotNull private static final char[] allowedCharactersArray;
    private static final Pattern COLOR_PATTERN;
    @JvmField @NotNull public static final int[] the;
    @NotNull private static final HUD a;
    @NotNull private static final HUD in;
    @NotNull private static final int[] to;
    private static final long startTime;
    public static final ColorUtils be;

    @NotNull
    public final char[] getAllowedCharactersArray() {
        return allowedCharactersArray;
    }

    public final boolean isAllowedCharacter(char c) {
        if (c == '§') return false;
        if (c < ' ') return false;
        return c != '\u007f';
    }

    @NotNull
    public final Color the(int intValue) {
        return this.reAlpha(ColorUtils.the(this, 1, 0.0f, 0.0f, 0, 0, 30, null), intValue);
    }

    @NotNull
    public final Color reAlpha(@NotNull Color color, int intValue) {
        Intrinsics.checkParameterIsNotNull(color, "");

        return new Color(color.getRed(), color.getGreen(), color.getBlue(), intValue);
    }

    @NotNull
    public final Color the(@NotNull Color color, float f) {
        Intrinsics.checkParameterIsNotNull(color, "");

        return new Color((float) color.getRed() / 255.0F, (float) color.getGreen() / 255.0F, (float) color.getBlue() / 255.0F, f);
    }

    @JvmStatic
    @Nullable
    public static final String the(@Nullable String text) {
        if (text != null) {
            CharSequence charSequence = text;

            return COLOR_PATTERN.matcher(charSequence).replaceAll("");
        }
        return null;
    }

    @JvmStatic
    @NotNull
    public static final Color fade(@NotNull Color color, int intValue, int intValue2) {
        Intrinsics.checkParameterIsNotNull(color, "");
        float[] fArray = new float[3];

        Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), fArray);

        float floatValue = Math.abs(((float)(System.currentTimeMillis() % 2000L) / 1000.0F + (float) intValue / (float) intValue2 * 2.0f) % 2.0f - 1.0f);
        floatValue = 0.5F + 0.5F * floatValue;
        fArray[2] = floatValue % 2.0f;
        return new Color(Color.HSBtoRGB(fArray[0], fArray[1], fArray[2]));
    }

    @JvmStatic
    @NotNull
    public static final Color healthColor(float f, float floatValue, int intValue) {
        int intValue2;
        int intValue3;
        int intValue4 = (int) (f / floatValue * 255.0F);
        int intValue5 = 255 - intValue4;
        int intValue6 = 255;

        intValue5 = intValue3 = Math.min(intValue5, intValue6);
        intValue6 = 0;

        intValue3 = Math.max(intValue5, intValue6);
        intValue5 = 255;

        intValue5 = intValue2 = Math.min(intValue4, intValue5);
        intValue6 = 0;

        intValue2 = Math.max(intValue5, intValue6);

        int intValue7 = intValue2;
        int intValue8 = intValue3;
        return new Color(intValue8, intValue7, 0, intValue);
    }

    public static Color the(float f, float floatValue, int intValue, int intValue2, Object value) {
        if ((intValue2 & 4) == 0) {
            return ColorUtils.healthColor(f, floatValue, intValue);
        }
        intValue = 255;
        return ColorUtils.healthColor(f, floatValue, intValue);
    }

    @JvmStatic
    @NotNull
    public static final Color colorCode(@NotNull String text, int intValue) {
        Intrinsics.checkParameterIsNotNull(text, "");
        String text2 = text;

        String text3 = text2.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(text3, "");
        text2 = text3;
        switch (text2) {
            case "a":
                {
                    return new Color(85, 255, 85, intValue);
                }
            case "b":
                {
                    return new Color(85, 255, 255, intValue);
                }
            case "c":
                {
                    return new Color(255, 85, 85, intValue);
                }
            case "d":
                {
                    return new Color(255, 85, 255, intValue);
                }
            case "e":
                {
                    return new Color(255, 255, 85, intValue);
                }
            case "0":
                {
                    return new Color(0, 0, 0, intValue);
                }
            case "1":
                {
                    return new Color(0, 0, 170, intValue);
                }
            case "2":
                {
                    return new Color(0, 170, 0, intValue);
                }
            case "3":
                {
                    return new Color(0, 170, 170, intValue);
                }
            case "4":
                {
                    return new Color(170, 0, 0, intValue);
                }
            case "5":
                {
                    return new Color(170, 0, 170, intValue);
                }
            case "6":
                {
                    return new Color(255, 170, 0, intValue);
                }
            case "7":
                {
                    return new Color(170, 170, 170, intValue);
                }
            case "8":
                {
                    return new Color(85, 85, 85, intValue);
                }
            default:
                {
                    // Preserve unequal strings that collide with an original hash bucket.
                    if (text2.hashCode() == 97) {

                        return new Color(255, 255, 255, intValue);
                    }
                    if (text2.hashCode() == 98) {

                        return new Color(255, 255, 255, intValue);
                    }
                    if (text2.hashCode() == 99 || text2.hashCode() == 53) {

                        return new Color(255, 255, 255, intValue);
                    }
                    if (text2.hashCode() == 100
                            || text2.hashCode() == 48
                            || text2.hashCode() == 50
                            || text2.hashCode() == 51
                            || text2.hashCode() == 52
                            || text2.hashCode() == 54
                            || text2.hashCode() == 55
                            || text2.hashCode() == 56) {

                        return new Color(255, 255, 255, intValue);
                    }
                    if (text2.hashCode() == 101) {

                        return new Color(255, 255, 255, intValue);
                    }
                    if (text2.hashCode() == 49) {

                        return new Color(255, 255, 255, intValue);
                    }
                    if (text2.hashCode() == 57) {
                        break;
                    }

                    return new Color(255, 255, 255, intValue);
                }
        }

        if (text2.equals("9")) {
            return new Color(85, 85, 255, intValue);
        }
        return new Color(255, 255, 255, intValue);
    }

    public static Color the(String text, int intValue, int intValue2, Object value) {
        if ((intValue2 & 2) == 0) {
            return ColorUtils.colorCode(text, intValue);
        }
        intValue = 255;
        return ColorUtils.colorCode(text, intValue);
    }

    /*
     * Handled impossible loop by adding 'first' condition
     * Enabled aggressive block sorting
     */
    @JvmStatic
    @NotNull
    public static final String be(@NotNull String text) {
        Intrinsics.checkParameterIsNotNull(text, "");

        int length;

        char[] cArray = text.toCharArray();
        Intrinsics.checkExpressionValueIsNotNull(cArray, "");

        int index = 0;
        length = cArray.length - 1;
        boolean flag = true;
        while (true) {
            if (!flag || (flag = false) || !true) {
                index++;
            }
            if (index >= length) {
                return new String(cArray);
            }
            if (cArray[index] != '&') continue;
            if (!StringsKt__StringsKt.contains((CharSequence) "0123456789AaBbCcDdEeFfKkLlMmNnOoRr", cArray[index + 1], true))
                continue;
            cArray[index] = 167;
            cArray[index + 1] = Character.toLowerCase(cArray[index + 1]);
        }
    }

    @NotNull
    public final String and(@NotNull String text) {
        Intrinsics.checkParameterIsNotNull(text, "");
        StringBuilder textBuilder = new StringBuilder();

        int index;

        char[] cArray = text.toCharArray();
        Intrinsics.checkExpressionValueIsNotNull(cArray, "");

        int length = cArray.length;
        int index2 = 0;
        while (true) {
            if (index2 >= length) {
                String text2 = ((Object) textBuilder).toString();
                Intrinsics.checkExpressionValueIsNotNull(text2, "");
                return text2;
            }

            if (this.isAllowedCharacter(cArray[index2])) {
                char[] cArray3;
                int intValue =
                        "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000".length();

                index = new Random().nextInt(intValue);

                char[] producedCharacters =
                        "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000".toCharArray();
                Intrinsics.checkExpressionValueIsNotNull(producedCharacters, "");
                cArray3 = producedCharacters;

                textBuilder.append(cArray3[index]);
            }
            ++index2;
        }
    }

    @JvmStatic
    @NotNull
    public static final Color rainbow() {
        Color color = new Color(Color.HSBtoRGB((float)(System.nanoTime() + 400000L) / 1.0E10F % 1.0f, 1.0f, 1.0f));

        return new Color(
                (float) color.getRed() / 255.0F * 1.0f,
                (float) color.getGreen() / 255.0F * 1.0f,
                (float) color.getBlue() / 255.0F * 1.0f,
                (float) color.getAlpha() / 255.0F);
    }

    @NotNull
    public final Color be(@NotNull Color color, float f) {
        Intrinsics.checkParameterIsNotNull(color, "");

        return new Color((int)((float) color.getRed() * f), (int)((float) color.getGreen() * f), (int)((float) color.getBlue() * f), (int)((float) color.getAlpha() * f));
    }

    @JvmStatic
    @NotNull
    public static final Color the(long l) {
        Color color = new Color(Color.HSBtoRGB((float)(System.nanoTime() + l) / 1.0E10F % 1.0f, 1.0f, 1.0f));

        return new Color(
                (float) color.getRed() / 255.0F * 1.0f,
                (float) color.getGreen() / 255.0F * 1.0f,
                (float) color.getBlue() / 255.0F * 1.0f,
                (float) color.getAlpha() / 255.0F);
    }

    @JvmStatic
    @NotNull
    public static final Color rainbow(float f) {
        return ColorUtils.the(400000L, f);
    }

    @JvmStatic
    @NotNull
    public static final Color be(int intValue) {
        return ColorUtils.rainbow(400000L, intValue / 255);
    }

    @JvmStatic
    @NotNull
    public static final Color rainbow(long l, int intValue) {
        return ColorUtils.the(l, (float) intValue / 255.0F);
    }

    @JvmStatic
    @NotNull
    public static final Color be(long l) {
        Color color2 = new Color(Color.HSBtoRGB((float)((double) Minecraft.func_71410_x().field_71439_g.field_70173_aa / 50.0D + Math.sin(1.6D) % 1.0), 0.4F, 0.9F));
        return new Color(color2.getRGB());
    }

    @JvmStatic
    @NotNull
    public static final Color and(long l) {
        Color color;
        Color color2;
        Color color3 = color2 = new Color(Color.HSBtoRGB((float)(System.nanoTime() + l) / 1.0E10F % 1.0f, 1.0f, 1.0f));
        Color color4 = color2;
        Color color5 = color2;
        Color color6 = color2;
        color =
                new Color(
                        (float) color3.getRed() / 255.0F * 1.0f,
                        (float) color4.getGreen() / 255.0F * 1.0f,
                        (float) color5.getBlue() / 255.0F * 1.0f,
                        (float) color6.getAlpha() / 255.0F);
        return color;
    }

    @NotNull
    public final HUD and() {
        return a;
    }

    @NotNull
    public final HUD of() {
        return in;
    }

    @NotNull
    public final int[] getCounter() {
        return to;
    }

    @JvmStatic
    @Nullable
    public static final Color LiquidSlowly(long l, int intValue, float f, float floatValue) {
        Color color = new Color(Color.HSBtoRGB(((float) l + (float) intValue * -3000000.0F) / 2.0F / 1.0E9F, f, floatValue));

        return new Color(
                (float) color.getRed() / 255.0F * 1.0f,
                (float) color.getGreen() / 255.0F * 1.0f,
                (float) color.getBlue() / 255.0F * 1.0f,
                (float) color.getAlpha() / 255.0F);
    }

    @NotNull
    public final Color hslRainbow(
            int intValue, float f, float floatValue, int intValue2, int intValue3) {
        Color color =
                Color.getHSBColor(
                        Math.abs((float)((int)(System.currentTimeMillis() - startTime) + intValue * intValue2) / (float) intValue3 % 2.0F - 1.0f)
                                        * (floatValue - f)
                                + f,
                        0.7F,
                        1.0f);
        Intrinsics.checkExpressionValueIsNotNull(color, "");
        return color;
    }

    public static Color the(
            ColorUtils colorUtils,
            int intValue,
            float f,
            float floatValue,
            int intValue2,
            int intValue3,
            int intValue4,
            Object value) {

        int intValue5;
        if ((intValue4 & 2) != 0) {
            f = 0.41F;
        }
        if (!((intValue5 = intValue4 & 4) == 0 && intValue5 == 0)) {
            floatValue = 0.58F;
        }
        if ((intValue4 & 8) != 0) {
            intValue2 = 300;
        }
        if ((intValue4 & 0x10) != 0) {
            intValue3 = 1500;
        }

        return colorUtils.hslRainbow(intValue, f, floatValue, intValue2, intValue3);
    }

    @JvmStatic
    @NotNull
    public static final Color the(long l, float f) {
        Color color = new Color(Color.HSBtoRGB((float)(System.nanoTime() + l) / 1.0E10F % 1.0f, 1.0f, 1.0f));

        return new Color((float) color.getRed() / 255.0F * 1.0f, (float) color.getGreen() / 255.0F * 1.0f, (float) color.getBlue() / 255.0F * 1.0f, f);
    }

    @JvmStatic
    @NotNull
    public static final Color be(long l, float f) {
        Color color = new Color(Color.HSBtoRGB((float)(System.nanoTime() + l) / 8.9999999E10F % 1.0f, 0.75F, 0.8F));

        return new Color((float) color.getRed() / 255.0F * 1.0f, (float) color.getGreen() / 255.0F * 1.0f, (float) color.getBlue() / 255.0F * 1.0f, f);
    }

    private ColorUtils() {}

    static {
        ColorUtils colorUtils;

        be = colorUtils = new ColorUtils();
        char[] cArray =
                new char[] {47, 10, 13, 9, '\u0000', 12, 96, 63, 42, 92, 60, 62, 124, 34, 58};

        allowedCharactersArray = cArray;
        COLOR_PATTERN = Pattern.compile("(?i)§[0-9A-FK-OR]");
        the = new int[16];

        int intValue = 0;

        for (intValue = 0; intValue < 16; intValue -= 61) {
            int index = intValue;

            int intValue2 = (index >> 3 & 1) * 85;
            int intValue3 = (index >> 2 & 1) * 170 + intValue2 + (index == 6 ? 85 : 0);
            int intValue4 = (index >> 1 & 1) * 170 + intValue2;
            int intValue5 = (index & 1) * 170 + intValue2;
            ColorUtils.the[index] = (intValue3 & 0xFF) << 16 | (intValue4 & 0xFF) << 8 | intValue5 & 0xFF;
            intValue += 62;
        }
        LiquidBounce he2 = LiquidBounce.INSTANCE;
        Class<HUD> type = HUD.class;

        Module module = he2.getModuleManager().requireModule(type);
        if (module == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.render.HUD");
        }
        a = (HUD) module;
        LiquidBounce he3 = LiquidBounce.INSTANCE;
        Class<HUD> type2 = HUD.class;

        Module module2 = he3.getModuleManager().requireModule(type2);
        if (module2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.render.HUD");
        }
        in = (HUD) module2;
        to = new int[] {0};
        startTime = System.currentTimeMillis();
    }
}
