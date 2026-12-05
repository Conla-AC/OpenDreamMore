package net.ccbluex.liquidbounce.utils.timer;

import net.ccbluex.liquidbounce.utils.misc.RandomUtils;

public final class DualClockTimer {
    private long the;
    private final long be;

    public DualClockTimer() {
        this.be = System.currentTimeMillis();
    }

    public static long the(int intValue, int intValue2) {
        return RandomUtils.nextInt(intValue, intValue2);
    }

    public static long be(int intValue, int intValue2) {
        return (long)(Math.random() * (double)(1000 / intValue - 1000 / intValue2 + 1) + (double)(1000 / intValue2));
    }

    public static long the() {
        return System.nanoTime() / 1000000L;
    }

    private long of() {
        return System.nanoTime() / 1000000L;
    }

    public boolean the(double d) {
        return (double) (this.of() - this.the) >= d;
    }

    public boolean the(long l) {
        return (double) (this.of() - this.the) >= (double) l;
    }

    public long be() {
        return System.currentTimeMillis() - this.be;
    }

    public boolean be(long l) {
        return this.be() > l;
    }

    public void and() {
        this.the = this.of();
    }

    public boolean the(float f) {
        return (float) (DualClockTimer.the() - this.the) >= f;
    }

    public boolean and(long l) {
        if (DualClockTimer.the() < l) return false;

        this.and();
        return true;
    }

    public boolean be(double d) {
        if (!((double) DualClockTimer.the() >= d)) {
            return false;
        }

        this.and();
        return true;
    }
}
