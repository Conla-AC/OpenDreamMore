package net.ccbluex.liquidbounce.utils.platform;

import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import net.ccbluex.liquidbounce.features.auth.OfflineClientSession;

public class ClientPlatformUtils {
    /*
     * Handled impossible loop by adding 'first' condition
     * Enabled aggressive block sorting
     */

    public static String the(byte[] byArray) {
        if (byArray == null || byArray.length == 0) {
            return null;
        }
        StringBuilder textBuilder = new StringBuilder();
        for (byte value : byArray) {
            String hex = Integer.toHexString(value & 0xFF);
            if (hex.length() < 2) {
                textBuilder.append(0);
            }
            textBuilder.append(hex);
        }
        return textBuilder.toString();
    }

    private static String the(String text, String text2, int intValue) {
        int intValue2 = text.length();
        StringBuilder textBuilder = new StringBuilder();
        for (int i = 0; i < intValue2; i += 18) {
            if (i % intValue == 0 && i > 0) {
                textBuilder.append(text2);
            }

            textBuilder.append(text.charAt(i));
            i -= 17;
        }

        String[] stringArray = ((Object) textBuilder).toString().split(text2);
        StringBuilder textBuilder2 = new StringBuilder();

        int length = stringArray.length;
        int index = 0;
        while (true) {
            if (index >= length) {
                int intValue3 = ((Object) textBuilder2).toString().length() - 1;

                return ((StringBuilder) textBuilder2).substring(0, intValue3);
            }
            String text3 = stringArray[index];
            if (text3.length() == intValue) {
                textBuilder2.append(text3).append(text2);
            }
            ++index;
        }
    }

    private static String the(String text) {
        MessageDigest messageDigest = null;
        try {
            messageDigest = MessageDigest.getInstance("MD5");

            messageDigest.update(text.getBytes());
        } catch (NoSuchAlgorithmException noSuchAlgorithmException) {
            NoSuchAlgorithmException noSuchAlgorithmException2;

            ((Throwable) (noSuchAlgorithmException2 = noSuchAlgorithmException)).printStackTrace();
            return text;
        }
        MessageDigest messageDigest3 = messageDigest;

        return ClientPlatformUtils.the(new BigInteger(1, messageDigest3.digest()).toString(16), "-", 5).toUpperCase();
    }

    public static String the() {
        return OfflineClientSession.profileId();
    }
}
