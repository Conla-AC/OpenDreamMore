package net.ccbluex.liquidbounce.ui.animation;

import net.ccbluex.liquidbounce.utils.animation.Interpolation;

public class BooleanAnimationState {
    public float the;
    public float be;
    public float and;

    public BooleanAnimationState(float f) {
        this.be = 0.3F;
        this.and = 0.0f;
        this.the = f;
    }

    public BooleanAnimationState(float f, float floatValue) {
        this.be = 0.3F;
        this.and = 0.0f;
        this.the = f;
        this.be = floatValue;
    }

    public boolean the(boolean flag) {

        this.and = Interpolation.the(this.and, this.the, 60.0F, 0.3F);

        float f = this.and;
        float floatValue = this.the;
        int intValue = f == floatValue ? 0 : (f > floatValue ? 1 : -1);

        if (intValue == 0) {
            intValue = 1;
            return (intValue & 1) != 0;
        }
        intValue = 0;
        return (intValue & 1) != 0;
    }
}
