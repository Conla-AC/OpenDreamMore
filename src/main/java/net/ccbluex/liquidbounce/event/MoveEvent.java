package net.ccbluex.liquidbounce.event;

public final class MoveEvent extends CancellableEvent {
    private boolean isSafeWalk;
    private double be;
    private double and;
    private double of;

    public final boolean isSafeWalk() {
        return this.isSafeWalk;
    }

    public final void setSafeWalk(boolean flag) {
        this.isSafeWalk = flag;
    }

    public final void of() {
        this.be = 0.0;

        this.and = 0.0;

        this.of = 0.0;
    }

    public final void a() {
        this.be = 0.0;

        this.of = 0.0;
    }

    public final double in() {
        return this.be;
    }

    public final void the(double d) {
        this.be = d;
    }

    public final double to() {
        return this.and;
    }

    public final void be(double d) {
        this.and = d;
    }

    public final double have() {
        return this.of;
    }

    public final void and(double d) {
        this.of = d;
    }

    public MoveEvent(double d, double doubleValue, double doubleValue2) {
        this.be = d;
        this.and = doubleValue;
        this.of = doubleValue2;
    }
}
