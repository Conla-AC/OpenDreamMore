package net.ccbluex.liquidbounce.ui.animation;

import net.ccbluex.liquidbounce.utils.animation.EasingUtils;
import net.ccbluex.liquidbounce.utils.animation.Interpolation;

public final class FloatPairInterpolator {
    private float the;
    private float be;
    private boolean and;

    public FloatPairInterpolator(float f, float floatValue) {
        this.and = false;
        this.the = f;
        this.be = floatValue;
    }

    public final void the(float f, float floatValue, double d) {
        if (!this.and) {
            this.the = f;

            this.be = floatValue;

            this.and = true;
            return;
        }

        this.the = EasingUtils.the(f, this.the, d);

        this.be = EasingUtils.the(floatValue, this.be, d);
    }

    public void the(float f, float floatValue) {
        this.the = Interpolation.the(this.the, f, 0.0);

        this.be = Interpolation.the(this.be, floatValue, 0.0);
    }

    public void be(float f, float floatValue, double d) {
        this.the = Interpolation.the(this.the, f, d);

        this.be = Interpolation.the(this.be, floatValue, d);
    }

    public final void and(float f, float floatValue, double d) {
        this.the = f;

        this.be = EasingUtils.the(floatValue, this.be, d);
    }

    public float the() {
        return this.the;
    }

    public void the(float f) {
        this.the = f;
    }

    public float be() {
        return this.be;
    }

    public void be(float f) {
        this.be = f;
    }
}
