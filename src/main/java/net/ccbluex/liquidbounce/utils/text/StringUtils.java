package net.ccbluex.liquidbounce.utils.text;

import java.util.Arrays;
import java.util.HashMap;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(value = Side.CLIENT)
public final class StringUtils {
    private static HashMap<String, String> the;

    public static String the(String text) {
        StringBuilder textBuilder = new StringBuilder();

        String[] strings = text.split("");
        int intValue = 0;

        for (String text2 : strings) {
            int intValue2 = text2.equals("") ? 1 : 0;

            if (intValue2 == 0) {
                intValue2 = text2.equals(text2.toUpperCase()) ? 1 : 0;

                if (intValue2 != 0
                        && (byte) (Character.isLetter(text2.toCharArray()[0]) ? 1 : 0) != 0
                        && intValue != 0) {
                    textBuilder.append(" ");
                }

                textBuilder.append(text2);
                intValue++;
            }
        }

        return textBuilder.toString();
    }

    public static String the(String[] stringArray, int intValue) {
        if (stringArray.length > intValue) {
            return String.join((CharSequence) " ", Arrays.copyOfRange(stringArray, intValue, stringArray.length));
        }
        return "";
    }

    /*
     * Handled impossible loop by adding 'first' condition
     * Enabled aggressive block sorting
     */
    public static String be(String text) {
        if (the.containsKey(text)) return (String) the.get(text);

        text = text.replaceAll("\uf8ff", "");
        StringBuilder textBuilder = new StringBuilder();

        char[] cArray = text.toCharArray();
        int length = cArray.length;
        int index = 0;
        boolean flag = true;
        while (true) {
            if (!flag || (flag = false) || !true) {
                ++index;
            }
            if (index >= length) {
                String text2 = ((Object) textBuilder).toString();
                the.put(text, text2);
                return text2;
            }
            char c = cArray[index];
            if (c > '！' && c < '｠') {
                textBuilder.append(Character.toChars(c - 65248));
                continue;
            }

            textBuilder.append(c);
        }
    }

    public static String the(String text, String text2, String text3) {
        if (text.isEmpty()) {
            return text;
        }

        if (text2.isEmpty()) {
            return text;
        }
        if (text2.equals(text3)) {
            return text;
        }
        if (text3 == null) {
            text3 = "";
        }
        int intValue = text.length();
        int intValue2 = text2.length();
        StringBuilder textBuilder = new StringBuilder(text);
        int intValue3 = 0;
        while (intValue3 < intValue) {
            int intValue4 = intValue3++;

            int intValue5 = ((StringBuilder) textBuilder).indexOf(text2, intValue4);
            if (intValue5 == -1) {
                if (intValue3 != 0) return ((Object) textBuilder).toString();
                return text;
            }
            String text4 = text3;

            textBuilder.replace(intValue5, intValue5 + intValue2, text4);
        }
        return ((Object) textBuilder).toString();
    }

    static {
        HashMap hashMap = new HashMap();
        the = hashMap;
    }
}
