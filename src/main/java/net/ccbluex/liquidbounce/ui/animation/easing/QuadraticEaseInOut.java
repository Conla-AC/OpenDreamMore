package net.ccbluex.liquidbounce.ui.animation.easing;

import net.ccbluex.liquidbounce.ui.animation.layout.LayoutAnimationDirection;

public class QuadraticEaseInOut extends DirectedAnimation {
    public QuadraticEaseInOut(int intValue, double d) {
        super(intValue, d);
    }

    public QuadraticEaseInOut(int intValue, double d, LayoutAnimationDirection position2) {
        super(intValue, d, position2);
    }

    @Override
    protected double be(double d) {
        double doubleValue = d / (double) ((DirectedAnimation) this).be;
        return doubleValue < 0.5D ? 2.0D * Math.pow(doubleValue, 2.0D) : 1.0 - Math.pow(-2.0D * doubleValue + 2.0D, 2.0D) / 2.0D;
    }
}
