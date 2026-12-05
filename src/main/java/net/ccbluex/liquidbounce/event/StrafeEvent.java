package net.ccbluex.liquidbounce.event;

public final class StrafeEvent extends CancellableEvent {
    private final float the;
    private final float be;
    private final float and;

    public final float and() {
        return this.the;
    }

    public final float of() {
        return this.be;
    }

    public final float a() {
        return this.and;
    }

    public StrafeEvent(float f, float floatValue, float floatValue2) {
        this.the = f;
        this.be = floatValue;
        this.and = floatValue2;
    }
}
