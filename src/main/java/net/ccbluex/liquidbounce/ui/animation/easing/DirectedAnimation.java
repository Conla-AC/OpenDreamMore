package net.ccbluex.liquidbounce.ui.animation.easing;

import net.ccbluex.liquidbounce.ui.animation.layout.LayoutAnimationDirection;
import net.ccbluex.liquidbounce.utils.timer.Stopwatch;

public abstract class DirectedAnimation {
    public Stopwatch the;
    protected int be;
    protected double and;
    protected LayoutAnimationDirection of;

    public DirectedAnimation(int intValue, double d) {
        this.the = new Stopwatch();
        this.be = intValue;
        this.and = d;
        this.of = LayoutAnimationDirection.FORWARDS;
    }

    public DirectedAnimation(int intValue, double d, LayoutAnimationDirection position2) {
        this.the = new Stopwatch();
        this.be = intValue;
        this.and = d;
        this.of = position2;
    }

    public boolean the(LayoutAnimationDirection position2) {
        if (!this.of()) {
            return false;
        }

        return ((Object) ((Object) this.of)).equals((Object) position2);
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

    public LayoutAnimationDirection in() {
        return this.of;
    }

    public void be(LayoutAnimationDirection position2) {
        if (this.of != position2) {
            this.of = position2;

            Stopwatch player2 = this.the;
            long l = System.currentTimeMillis() - ((long) this.be - Math.min((long) this.be, player2.be()));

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
        if (this.of == LayoutAnimationDirection.FORWARDS) {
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
            double d;

            Stopwatch player3 = this.the;

            return this.be(d = (double) Math.min((long) this.be, Math.max(0L, (long) this.be - player3.be()))) * this.and;
        }

        double d = this.the.be();

        return (1.0 - this.be(d)) * this.and;
    }

    protected abstract double be(double doubleValue);
}
