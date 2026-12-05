package net.ccbluex.liquidbounce.ui.animation.easing;

import net.ccbluex.liquidbounce.ui.animation.layout.LayoutAnimationDirection;

public class CubicSmoothstep extends DirectedAnimation {
    public CubicSmoothstep(int intValue, double d) {
        super(intValue, d);
    }

    public CubicSmoothstep(int intValue, double d, LayoutAnimationDirection position2) {
        super(intValue, d, position2);
    }

    @Override
    protected double be(double d) {
        double doubleValue = d / (double) ((DirectedAnimation) this).be;
        return -2.0D * Math.pow(doubleValue, 3.0D) + 3.0D * Math.pow(doubleValue, 2.0D);
    }
}
