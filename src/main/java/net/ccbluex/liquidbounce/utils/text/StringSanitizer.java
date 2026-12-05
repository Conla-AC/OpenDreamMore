package net.ccbluex.liquidbounce.utils.text;

import java.util.concurrent.ThreadLocalRandom;

public class StringSanitizer {
    public static String the(int intValue) {
        return StringSanitizer.the("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ_", intValue);
    }

    public static String the(String text, int intValue) {
        StringBuilder textBuilder = new StringBuilder();
        int intValue2 = 0;
        while (true) {
            if (intValue2 >= intValue) {
                return ((Object) textBuilder).toString();
            }
            int intValue3 = text.length() - 1;

            textBuilder.append(text.charAt(ThreadLocalRandom.current().nextInt(0, intValue3)));
            intValue2++;
        }
    }

    public static boolean the(String text) {
        if (text == null) {
            return true;
        }
        int intValue = 0;
        while (true) {
            if (intValue >= text.length()) {
                return true;
            }
            if (!Character.isWhitespace(text.charAt(intValue))) {
                return false;
            }
            intValue++;
        }
    }

    private static boolean the(char c) {
        if (c == '\u0000') return true;
        if (c == '\t') return true;
        if (c == '\n') return true;
        if (c == '\r') return true;
        if (c >= ' ' && c <= '\ud7ff') return true;
        if (c >= '\ue000' && c <= '�') return true;
        if (c < 0x10000) return false;
        return c <= 0x10ffff;
    }

    public static String be(String text) {
        if (StringSanitizer.the(text)) {
            return text;
        }

        CharSequence charSequence = null;
        int intValue = text.length();
        for (int i = 0; i < intValue; ++i) {
            char c = text.charAt(i);
            if (!StringSanitizer.the(c)) {
                continue;
            }
            if (charSequence == null) {
                charSequence = new StringBuilder(text.length());
            }

            ((StringBuilder) charSequence).append(c);
        }
        if (charSequence == null) {
            return text;
        }
        if (charSequence.length() == intValue) {
            return text;
        }
        return ((Object) charSequence).toString();
    }
}
