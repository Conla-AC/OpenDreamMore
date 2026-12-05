package net.ccbluex.liquidbounce.ui.animation;

public class BackEaseAnimation extends Animation {
    private final float a;

    public BackEaseAnimation(int intValue, double d, float f) {
        super(intValue, d);
        this.a = f;
    }

    public BackEaseAnimation(int intValue, double d, float f, AnimationDirection experience2) {
        super(intValue, d, experience2);
        this.a = f;
    }

    @Override
    protected boolean to() {
        return true;
    }

    @Override
    protected double be(double d) {
        double doubleValue = d / (double) ((Animation) this).be;

        return Math.max(0.0, 1.0 + (double)(this.a + 1.0f) * Math.pow(doubleValue - 1.0, 3.0D) + (double) this.a * Math.pow(doubleValue - 1.0, 2.0D));
    }
}
