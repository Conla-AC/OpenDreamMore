package net.ccbluex.liquidbounce.utils.input;

import net.ccbluex.liquidbounce.utils.time.LongTimestampRingBuffer;

public class KeyCooldowns {
    private static final int the;
    private static final LongTimestampRingBuffer[] be;

    public static void the(KeyCooldowns$the wife$the) {
        long l = System.currentTimeMillis();

        be[wife$the.the(wife$the)].the(l);
    }

    public static int be(KeyCooldowns$the wife$the) {
        long l = System.currentTimeMillis() - 1000L;

        return be[wife$the.the(wife$the)].be(l);
    }

    static {
        the = 50;

        be = new LongTimestampRingBuffer[KeyCooldowns$the.values().length];
        int index = 0;
        for (; (index < be.length); ++index) {
            KeyCooldowns.be[index] = new LongTimestampRingBuffer(50);
        }
    }
}
