package net.ccbluex.liquidbounce.event;

public final class JumpEvent extends CancellableEvent {
    private float motion;

    public final float getMotion() {
        return this.motion;
    }

    public final void setMotion(float f) {
        this.motion = f;
    }

    public JumpEvent(float f) {
        this.motion = f;
    }
}
