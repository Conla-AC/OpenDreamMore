package net.ccbluex.liquidbounce.utils.render;

import java.awt.Color;

public class MinecraftTextColorUtils {
    public static String the(String text) {
        String text2 = text;

        if (!text.contains("§")) {
            return text2;
        }
        int intValue = 0;
        for (; (intValue < text2.length()); ++intValue) {
            if (Character.toString(text2.charAt(intValue)).equals("§")) {
                try {
                    String text3 = text2.substring(0, intValue);

                    String text4 = text2.substring(Math.min(intValue + 2, text2.length()));

                    text2 = "" + text3 + text4;
                } catch (Exception exception) {
                    // empty catch block
                }
            }
        }
        return text2;
    }

    public static int the(int intValue, float f) {
        Color color = new Color(intValue);

        float floatValue = 0.003921569F * (float) color.getRed();

        float floatValue2 = 0.003921569F * (float) color.getGreen();

        float floatValue3 = 0.003921569F * (float) color.getBlue();

        return new Color(floatValue, floatValue2, floatValue3, f).getRGB();
    }
}
