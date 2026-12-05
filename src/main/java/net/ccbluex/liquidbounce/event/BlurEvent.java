package net.ccbluex.liquidbounce.event;

public final class BlurEvent extends Event {
    private final boolean bloom;
    public static Throwable yn;

    public final boolean getBloom() {
        return this.bloom;
    }

    public BlurEvent(boolean flag) {
        this.bloom = flag;
    }
}
