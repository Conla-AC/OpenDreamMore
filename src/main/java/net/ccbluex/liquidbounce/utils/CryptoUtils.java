package net.ccbluex.liquidbounce.utils;

import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import org.apache.commons.codec.binary.Base32;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.codec.binary.BaseNCodec;

public class CryptoUtils {
    public static String the(String text, String text2) {
        byte[] byArray = CryptoUtils.the(text, text2.getBytes());

        return ((BaseNCodec) new Base32()).encodeAsString(byArray).replaceAll("=", "");
    }

    private static Key be(String text) {
        KeyGenerator keyGenerator = null;
        SecureRandom secureRandom = null;
        try {
            keyGenerator = KeyGenerator.getInstance("DES");
            secureRandom = SecureRandom.getInstance("SHA1PRNG");
        } catch (NoSuchAlgorithmException noSuchAlgorithmException) {
            NoSuchAlgorithmException noSuchAlgorithmException2;

            ((Throwable) (noSuchAlgorithmException2 = noSuchAlgorithmException)).printStackTrace();
        }

        secureRandom.setSeed(text.getBytes());

        keyGenerator.init(secureRandom);

        return keyGenerator.generateKey();
    }

    public static byte[] the(String text, byte[] byteValueArray) {
        byte[] byteValueArray2 = null;

        byte[] byteValueArray3;
        try {
            Key key = be(text);
            Cipher instance = Cipher.getInstance("DES");
            byte byteValue = 1;
            instance.init(byteValue, key);
            byteValueArray2 = instance.doFinal(byteValueArray);
            byteValueArray3 = byteValueArray2;
        } catch (Exception exception) {
            exception.printStackTrace();

            return byteValueArray2;
        }

        return byteValueArray3;
    }

    public static char[] the(char[]... cArray) {
        char[] cArray2;

        int intValue = 0;

        int length = cArray.length;
        for (int i = 0; i < length; intValue += cArray2.length, ++i) {
            cArray2 = cArray[i];
        }
        char[] cArray4 = new char[intValue];
        length = 0;

        int length2 = cArray.length;
        int index = 0;
        for (; (index < length2); index++) {
            char[] cArray6 = cArray[index];
            System.arraycopy(cArray6, 0, cArray4, length, cArray6.length);
            length += cArray6.length;
        }
        return cArray4;
    }

    public static String be(String text, String text2) {
        return Base64.encodeBase64URLSafeString(CryptoUtils.the(text, text2.getBytes()));
    }

    public static String the(String text) {
        return CryptoUtils.the("!QAZ@WSX#EDC$RFV%TGB^YHN&UJM*IK<(OL>)P:?", CryptoUtils.be("1qaz2wsx3edc4ds6g4f4g65a7ujm8ik,9ol.0p;/", text));
    }
}
