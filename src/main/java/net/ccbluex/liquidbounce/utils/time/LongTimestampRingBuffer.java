package net.ccbluex.liquidbounce.utils.time;

public class LongTimestampRingBuffer {
    private final long[] the;
    private int be;

    public LongTimestampRingBuffer(int intValue) {
        this.be = 0;
        this.the = new long[intValue];
    }

    public long[] the() {
        return this.the;
    }

    public void the(long l) {
        this.be = (this.be + 1) % this.the.length;

        this.the[this.be] = l;
    }

    public int be(long longValue) {
        int intValue = 0;

        for (; (intValue < this.the.length); intValue++) {
            if (this.the[
                            this.be < intValue
                                    ? this.the.length - intValue + this.be
                                    : this.be - intValue]
                    < longValue) {
                return intValue;
            }
        }

        return this.the.length;
    }
}
