package net.ccbluex.liquidbounce.ui.animation;

import net.ccbluex.liquidbounce.utils.time.ElapsedTimerWithReset;

public abstract class Animation {
    public ElapsedTimerWithReset the;
    protected int be;
    protected double and;
    protected AnimationDirection of;

    public Animation(int intValue, double d) {
        this.the = new ElapsedTimerWithReset();
        this.be = intValue;
        this.and = d;
        this.of = AnimationDirection.FORWARDS;
    }

    public Animation(int intValue, double d, AnimationDirection experience2) {
        this.the = new ElapsedTimerWithReset();
        this.be = intValue;
        this.and = d;
        this.of = experience2;
    }

    public boolean the(AnimationDirection experience2) {
        if (this.of()) {
            return ((Object) ((Object) this.of)).equals((Object) experience2);
        }
        return false;
    }

    public double the() {
        return 1.0 - (double) this.the.be() / (double) this.be * this.and;
    }

    public double be() {
        return this.and;
    }

    public void the(double d) {
        this.and = d;
    }

    public void and() {
        this.the.the();
    }

    public boolean of() {
        long l = this.be;

        return this.the.the(l);
    }

    public void a() {
        this.be(this.of.the());
    }

    public AnimationDirection in() {
        return this.of;
    }

    public void be(AnimationDirection experience2) {
        if (this.of != experience2) {
            this.of = experience2;

            ElapsedTimerWithReset yeah2 = this.the;
            long l = System.currentTimeMillis() - ((long) this.be - Math.min((long) this.be, yeah2.be()));

            this.the.be(l);
        }
    }

    public void the(int intValue) {
        this.be = intValue;
    }

    protected boolean to() {
        return false;
    }

    public double have() {
        if (this.of == AnimationDirection.FORWARDS) {
            if (!this.of()) {
                double d = this.the.be();

                return this.be(d) * this.and;
            }

            return this.and;
        }

        if (this.of()) {
            return 0.0;
        }

        if (this.to()) {
            ElapsedTimerWithReset yeah3 = this.the;
            double d = Math.min((long) this.be, Math.max(0L, (long) this.be - yeah3.be()));

            return this.be(d) * this.and;
        }

        double d = this.the.be();

        return (1.0 - this.be(d)) * this.and;
    }

    protected abstract double be(double doubleValue);
}
