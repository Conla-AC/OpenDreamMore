package net.ccbluex.liquidbounce.utils.time;

public final class Stopwatch {
    private long the;

    public Stopwatch() {
        this.the = -1L;
    }

    public boolean the(long l) {
        return System.currentTimeMillis() >= this.the + l;
    }

    public long be(long l) {
        return l + this.the - System.currentTimeMillis();
    }

    public void the() {
        this.the = System.currentTimeMillis();
    }
}
