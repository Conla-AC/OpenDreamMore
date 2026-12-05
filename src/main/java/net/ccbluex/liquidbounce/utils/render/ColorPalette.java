package net.ccbluex.liquidbounce.utils.render;

import java.awt.Color;

public enum ColorPalette {
    GREEN("§A"),
    GOLD("§6"),
    RED("§C");

    String of;
    private static final ColorPalette[] a;

    private ColorPalette(String text) {
        this.of = text;
    }

    public static Color the(Color color, int intValue) {
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), intValue);
    }

    public static Color the(float floatValue, float floatValue2) {
        float[] floatValueArray = new float[] {0.0F, 0.0F, 0.0F};

        floatValueArray[1] = 0.5F;
        floatValueArray[2] = 1.0F;

        return the(floatValueArray, new Color[] {new Color(108, 0, 0), new Color(255, 51, 0), Color.GREEN}, floatValue / floatValue2).brighter();
    }

    public static Color the(float[] floatValueArray, Color[] colorArray, float floatValue) {
        if (floatValueArray.length == colorArray.length) {
            int[] intValueArray = the(floatValueArray, floatValue);

            float[] floatValueArray2 = new float[] { floatValueArray[intValueArray[0]], floatValueArray[intValueArray[1]] };

            Color[] colorArray2 = new Color[] {colorArray[intValueArray[0]], colorArray[intValueArray[1]]};
            float floatValue2 = floatValueArray2[1] - floatValueArray2[0];

            float floatValue3 = (floatValue - floatValueArray2[0]) / floatValue2;
            return the(colorArray2[0], colorArray2[1], 1.0F - floatValue3);
        }

        throw new IllegalArgumentException("Fractions and colours must have equal number of elements");
    }

    public static int[] the(float[] floatValueArray, float floatValue) {
        int[] intValueArray = new int[2];
        int length = 0;

        for (;
                (length < floatValueArray.length && floatValueArray[length] <= floatValue);
                length++) {}

        if (length >= floatValueArray.length) {
            length = floatValueArray.length - 1;
        }

        intValueArray[0] = length - 1;
        intValueArray[1] = length;
        return intValueArray;
    }

    public static Color the(Color color, Color color2, double doubleValue) {
        float floatValue = (float) doubleValue;
        float floatValue2 = 1.0F - floatValue;

        float[] colorComponents = color.getColorComponents(new float[3]);

        float[] colorComponents2 = color2.getColorComponents(new float[3]);
        float floatValue3 = colorComponents[0] * floatValue + colorComponents2[0] * floatValue2;
        float floatValue4 = colorComponents[1] * floatValue + colorComponents2[1] * floatValue2;

        float floatValue5 = colorComponents[2] * floatValue + colorComponents2[2] * floatValue2;
        if (floatValue3 < 0.0F) {
            floatValue3 = 0.0F;
        } else if (floatValue3 > 255.0F) {
            floatValue3 = 255.0F;
        }

        if (floatValue4 < 0.0F) {
            floatValue4 = 0.0F;
        } else if (floatValue4 > 255.0F) {
            floatValue4 = 255.0F;
        }

        if (floatValue5 < 0.0F) {
            floatValue5 = 0.0F;
        } else if (floatValue5 > 255.0F) {
            floatValue5 = 255.0F;
        }

        Color color3 = null;

        try {
            color3 = new Color(floatValue3, floatValue4, floatValue5);
        } catch (IllegalArgumentException illegalArgumentException) {
        }

        return color3;
    }

    static {
        ColorPalette[] colorPaletteArray = new ColorPalette[] {GREEN, GOLD, RED};

        a = colorPaletteArray;
    }
}
