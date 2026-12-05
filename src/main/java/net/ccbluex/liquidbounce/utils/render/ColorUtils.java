package net.ccbluex.liquidbounce.utils.render;

import java.awt.Color;
import java.util.Random;
import java.util.regex.Pattern;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import net.minecraft.client.Minecraft;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ColorUtils {
    @NotNull private static final char[] allowedCharactersArray;
    private static final Pattern COLOR_PATTERN;
    @JvmField @NotNull public static final int[] hexColors;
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
    public final Color mix(@NotNull Color color, @NotNull Color color2, float f) {
        Intrinsics.checkParameterIsNotNull(color, "");
        Intrinsics.checkParameterIsNotNull(color2, "");

        if (!(f >= 0.0f && f <= 1.0f)) {
            throw new IllegalArgumentException("Color factor should be between 0 and 1".toString());
        }

        return new Color(
                (int) ((float) color.getRed() * f + (float) color2.getRed() * (1.0f - f)),
                (int) ((float) color.getGreen() * f + (float) color2.getGreen() * (1.0f - f)),
                (int) ((float) color.getBlue() * f + (float) color2.getBlue() * (1.0f - f)));
    }

    @NotNull
    public final Color fade3(
            @NotNull Color color, @NotNull Color color2, double d, double doubleValue) {
        Intrinsics.checkParameterIsNotNull(color, "");
        Intrinsics.checkParameterIsNotNull(color2, "");

        return this.mix(color, color2, (float) Math.abs(Math.sin((double) System.currentTimeMillis() * d + doubleValue)));
    }

    public static Color the(
            ColorUtils colorUtils,
            Color color,
            Color color2,
            double d,
            double doubleValue,
            int intValue,
            Object value) {
        if ((intValue & 4) != 0) {
            d = 0.001D;
        }
        if ((intValue & 8) != 0) {
            doubleValue = 0.0;
        }

        return colorUtils.fade3(color, color2, d, doubleValue);
    }

    public final int getColor(float f, float floatValue, float floatValue2) {
        return Color.HSBtoRGB((float)(System.currentTimeMillis() % (long)((int) 4500.0F)) / 4500.0F - f / 54.0F, floatValue, floatValue2);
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
    public static final Color hslRainbow(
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
        if ((intValue4 & 4) != 0) {
            floatValue = 0.58F;
        }
        if (!((intValue5 = intValue4 & 8) == 0 && intValue5 == 0)) {
            intValue2 = 300;
        }
        if ((intValue4 & 0x10) == 0) {
            return ColorUtils.hslRainbow(intValue, f, floatValue, intValue2, intValue3);
        }
        intValue3 = 1500;
        return ColorUtils.hslRainbow(intValue, f, floatValue, intValue2, intValue3);
    }

    @JvmStatic
    @NotNull
    public static final Color fade(@NotNull Color color, int intValue, int intValue2) {
        Intrinsics.checkParameterIsNotNull(color, "");
        float[] fArray = new float[3];

        Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), fArray);
        float f = Math.abs(((float)(System.currentTimeMillis() % 2000L) / 1000.0F + (float) intValue / (float) intValue2 * 2.0f) % 2.0f - 1.0f);
        f = 0.5F + 0.5F * f;
        fArray[2] = f % 2.0f;
        return new Color(Color.HSBtoRGB(fArray[0], fArray[1], fArray[2]));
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

    @JvmStatic
    @NotNull
    public static final Color the(long l) {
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

    @JvmStatic
    @NotNull
    public static final Color rainbow(float f) {
        return ColorUtils.the(400000L, f);
    }

    @JvmStatic
    @NotNull
    public static final Color rainbow(int intValue) {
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
        hexColors = new int[16];

        int intValue = 0;
        intValue = 0;

        while (true) {
            if (intValue >= 16) {
                startTime = System.currentTimeMillis();
                break;
            }
            int index = intValue;

            int intValue2 = (index >> 3 & 1) * 85;
            int intValue3 = (index >> 2 & 1) * 170 + intValue2 + (index == 6 ? 85 : 0);
            int intValue4 = (index >> 1 & 1) * 170 + intValue2;
            int intValue5 = (index & 1) * 170 + intValue2;
            ColorUtils.hexColors[index] = (intValue3 & 0xFF) << 16 | (intValue4 & 0xFF) << 8 | intValue5 & 0xFF;
            ++intValue;
        }
    }
}
