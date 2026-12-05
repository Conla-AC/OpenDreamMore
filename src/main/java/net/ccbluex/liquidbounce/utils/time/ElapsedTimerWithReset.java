package net.ccbluex.liquidbounce.utils.time;

public class ElapsedTimerWithReset {
    public long the;

    public ElapsedTimerWithReset() {
        this.the = System.currentTimeMillis();
    }

    public void the() {
        this.the = System.currentTimeMillis();
    }

    public boolean the(long l, boolean flag) {
        if (System.currentTimeMillis() - this.the <= l) {
            return false;
        }
        if (!flag) {
            return true;
        }

        this.the();
        return true;
    }

    public boolean the(long l) {
        return System.currentTimeMillis() - this.the > l;
    }

    public long be() {
        return System.currentTimeMillis() - this.the;
    }

    public void be(long l) {
        this.the = l;
    }
}
