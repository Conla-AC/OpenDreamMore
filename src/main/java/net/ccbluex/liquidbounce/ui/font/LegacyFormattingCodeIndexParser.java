package net.ccbluex.liquidbounce.ui.font;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class LegacyFormattingCodeIndexParser {
    @JvmStatic
    public final int the(char c) {
        int intValue;

        char c3 = c;
        if ('0' <= c3 && '9' >= c3) {
            intValue = c - 48;
            return intValue;
        }
        if ('a' <= (c3 = c) && 'f' >= c3) {
            intValue = c - 97 + 10;
            return intValue;
        }
        if ('k' <= (c3 = c) && 'o' >= c3) {
            intValue = c - 107 + 16;
            return intValue;
        }

        if (c != 'r') return -1;
        return 21;
    }

    private LegacyFormattingCodeIndexParser() {}

    public LegacyFormattingCodeIndexParser(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
