package net.ccbluex.liquidbounce.event;

public final class Render3DEvent extends Event {
    private final float partialTicks;

    public final float getPartialTicks() {
        return this.partialTicks;
    }

    public Render3DEvent(float f) {
        this.partialTicks = f;
    }
}
