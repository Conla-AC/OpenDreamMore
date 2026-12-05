package net.ccbluex.liquidbounce.utils.render;

import java.awt.Color;
import java.util.function.Supplier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public enum Palette {
    GREEN(Palette::in),
    WHITE(Palette::a),
    PURPLE(Palette::of),
    DARK_PURPLE(Palette::and),
    BLUE(Palette::be);

    private final Supplier<Color> in;
    private static final Palette[] to;

    private Palette(Supplier supplier) {
        this.in = supplier;
    }

    public static Color the(Color color) {
        return the(color, 2, 100, 2.0F);
    }

    public static Color the(Color color, int intValue, int intValue2, float floatValue) {
        float[] floatValueArray = new float[3];
        Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), floatValueArray);

        float floatValue2 =
                Math.abs(
                        ((float)
                                                                (System.currentTimeMillis()
                                                                        % ((2208890527L << 26560)
                                                                                - 1045889614
                                                                                - 1162998913L))
                                                        / 1000.0F
                                                + (float) intValue / intValue2 * 2.0F)
                                        % floatValue
                                - 1.0F);

        floatValue2 = 0.5F + 0.5F * floatValue2;
        floatValueArray[2] = floatValue2 % 2.0F;
        float floatValue3 = floatValueArray[0];
        float floatValue4 = floatValueArray[1];

        return new Color(Color.HSBtoRGB(floatValue3, floatValue4, floatValueArray[2]));
    }

    public static Color be(Color color) {
        return the(color, 2, 100);
    }

    public static Color the(Color color, int intValue, int intValue2) {
        float[] floatValueArray = new float[3];
        Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), floatValueArray);
        float floatValue = Math.abs(((float)(System.currentTimeMillis() % 2000L) / 1000.0F + (float) intValue / intValue2 * 2.0F) % 2.0F - 1.0F);

        floatValue = 0.5F + 0.5F * floatValue;
        floatValueArray[2] = floatValue % 2.0F;
        float floatValue2 = floatValueArray[0];
        float floatValue3 = floatValueArray[1];

        return new Color(Color.HSBtoRGB(floatValue2, floatValue3, floatValueArray[2]));
    }

    public static Color be(Color color, int intValue, int intValue2) {
        float[] floatValueArray = new float[3];
        Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), floatValueArray);
        float floatValue = (float) (System.currentTimeMillis() % 10000L);

        float floatValue2 = Math.abs((floatValue / 1000.0F + (float) intValue / intValue2 * 2.0F) % 2.0F - 1.0F);

        floatValue = 0.5F;

        floatValue2 = floatValue + 0.5F * floatValue2;

        floatValueArray[2] = floatValue2 % 2.0F;
        return new Color(Color.HSBtoRGB(floatValueArray[0], floatValueArray[1], floatValueArray[2]));
    }

    public Color the() {
        return this.in.get();
    }

    @Nullable
    public static Color fade2(int intValue, int intValue2, int intValue3) {
        return null;
    }

    @NotNull
    public static Object fade2(int intValue, @NotNull String text, int intValue2) {
        return null;
    }

    private static Color be() {

        return new Color(116, 202, 255);
    }

    private static Color and() {

        return new Color(133, 46, 215);
    }

    private static Color of() {
        return new Color(198, 139, 255);
    }

    private static Color a() {
        return Color.WHITE;
    }

    private static Color in() {
        return new Color(0, 255, 138);
    }

    static {
        Palette[] paletteArray = new Palette[] {GREEN, WHITE, PURPLE, DARK_PURPLE, BLUE};

        to = paletteArray;
    }
}
