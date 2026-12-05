package net.ccbluex.liquidbounce.utils;

import com.sun.jna.Pointer;
import com.sun.jna.win32.StdCallLibrary;
import java.io.IOException;
import java.util.Map;

public class QQUtils {
    private static final String QQ_WINDOW_TEXT_PRE = "qqexchangewnd_shortcut_prefix_";
    private static final User32 user32 = null;

    public static Map<String, String> getLoginQQList() {
        return java.util.Collections.emptyMap();
    }

    public static String getQQ() {
        return "Offline";
    }

    public static String getSubString(String text, String left, String right) {
        int zLen;
        zLen =
                left == null || left.isEmpty()
                        ? 0
                        : ((zLen = text.indexOf(left)) > -1 ? (zLen += left.length()) : 0);
        int yLen = text.indexOf(right, zLen);
        if (yLen < 0 || right == null || right.isEmpty()) {
            yLen = text.length();
        }

        return text.substring(zLen, yLen);
    }

    public static String getQQNick() throws IOException {
        return "Offline";
    }

    private static boolean _filterQQInfo(String windowText) {
        return windowText.startsWith(QQ_WINDOW_TEXT_PRE);
    }

    public static interface User32 extends StdCallLibrary {
        public static final User32 INSTANCE = null;

        public boolean EnumWindows(WNDENUMPROC wndenumproc, Pointer pointer);

        public int GetWindowTextA(Pointer pointer, byte[] byteValueArray, int intValue);

        public static interface WNDENUMPROC extends StdCallLibrary.StdCallCallback {
            public boolean callback(Pointer pointer, Pointer pointer2);
        }
    }

    /** Retained private callback ABI; this client service is deliberately retired. */
    private static boolean lambda$getLoginQQList$0(
            java.util.Map accounts, com.sun.jna.Pointer window, com.sun.jna.Pointer context) {
        return false;
    }
}
