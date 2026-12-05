package net.ccbluex.liquidbounce.utils.timer;

public class ElapsedTimeTimer {
    public long the;
    private long be;
    private long and;

    private long a() {
        return System.nanoTime() / 1000000L;
    }

    public boolean the(double d) {
        return (double) (this.a() - this.the) >= d;
    }

    public void the(long l) {
        this.the = l;
    }

    public boolean be(long l) {
        return System.currentTimeMillis() - this.the > l;
    }

    public boolean be(double d) {
        return (double) (System.currentTimeMillis() - this.and) >= d;
    }

    public boolean and(long l) {
        if (this.the() < l) {
            return false;
        }

        this.and();
        return true;
    }

    public long the() {
        return System.nanoTime() / 1000000L - this.be;
    }

    public final long be() {
        return this.a() - this.the;
    }

    public void and() {
        this.the = this.a();
    }

    public boolean the(float f) {
        return (float) (this.of() - this.the) >= f;
    }

    public long of() {
        return System.nanoTime() / 1000000L;
    }

    public boolean of(long l) {
        return System.currentTimeMillis() - this.the > l;
    }
}
