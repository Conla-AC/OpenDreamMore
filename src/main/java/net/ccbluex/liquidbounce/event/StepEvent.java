package net.ccbluex.liquidbounce.event;

public final class StepEvent extends Event {
    private float stepHeight;

    public final float getStepHeight() {
        return this.stepHeight;
    }

    public final void setStepHeight(float f) {
        this.stepHeight = f;
    }

    public StepEvent(float f) {
        this.stepHeight = f;
    }
}
