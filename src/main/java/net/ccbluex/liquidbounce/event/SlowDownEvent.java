package net.ccbluex.liquidbounce.event;

public final class SlowDownEvent extends Event {
    private float the;
    private float be;

    public final float the() {
        return this.the;
    }

    public final void the(float f) {
        this.the = f;
    }

    public final float be() {
        return this.be;
    }

    public final void be(float f) {
        this.be = f;
    }

    public SlowDownEvent(float f, float floatValue) {
        this.the = f;
        this.be = floatValue;
    }
}
