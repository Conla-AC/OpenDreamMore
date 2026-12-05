package net.ccbluex.liquidbounce.ui.animation;

import net.ccbluex.liquidbounce.utils.render.BufferedImageUtils;

public class QuadraticEaseInOutValue extends Animation {
    public static Throwable ln;
    public static Throwable xn;

    public QuadraticEaseInOutValue(int intValue, double d) {
        super(intValue, d);
    }

    public QuadraticEaseInOutValue(int intValue, double d, AnimationDirection experience2) {
        super(intValue, d, experience2);
    }

    @Override
    protected double be(double d) {
        double doubleValue = d / (double) ((Animation) this).be;
        return doubleValue < 0.5D ? 2.0D * Math.pow(doubleValue, 2.0D) : 1.0 - Math.pow(-2.0D * doubleValue + 2.0D, 2.0D) / 2.0D;
    }

    public static Throwable qn(Throwable throwable) {
        if (xn != null) {
            Throwable throwable2;
            BufferedImageUtils.dn = throwable2 = throwable;
        }
        return throwable;
    }
}
