package net.ccbluex.liquidbounce.ui.animation;

public class SmoothStepAnimation extends Animation {
    public SmoothStepAnimation(int intValue, double d) {
        super(intValue, d);
    }

    public SmoothStepAnimation(int intValue, double d, AnimationDirection experience2) {
        super(intValue, d, experience2);
    }

    @Override
    protected double be(double d) {
        double doubleValue = d / (double) ((Animation) this).be;
        return -2.0D * Math.pow(doubleValue, 3.0D) + 3.0D * Math.pow(doubleValue, 2.0D);
    }
}
