package net.ccbluex.liquidbounce.event;

public final class ClickWindowEvent extends CancellableEvent {
    private final int the;
    private final int be;
    private final int and;
    private final int of;

    public final int and() {
        return this.the;
    }

    public final int of() {
        return this.be;
    }

    public final int a() {
        return this.and;
    }

    public final int in() {
        return this.of;
    }

    public ClickWindowEvent(int intValue, int intValue2, int intValue3, int intValue4) {
        this.the = intValue;
        this.be = intValue2;
        this.and = intValue3;
        this.of = intValue4;
    }
}
