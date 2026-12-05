package net.ccbluex.liquidbounce.ui.animation;

import net.ccbluex.liquidbounce.ui.client.hud.element.HudAnchorFactory;

public class QuadraticEaseOut extends Animation {
    public static Throwable hn;

    public QuadraticEaseOut(int intValue, double d) {
        super(intValue, d);
    }

    public QuadraticEaseOut(int intValue, double d, AnimationDirection experience2) {
        super(intValue, d, experience2);
    }

    @Override
    protected double be(double d) {
        double doubleValue = d / (double) ((Animation) this).be;
        return 1.0 - (doubleValue - 1.0) * (doubleValue - 1.0);
    }

    public static Throwable vn(Throwable throwable) {
        if (HudAnchorFactory.Kn != null) {
            Throwable throwable2;
            HudAnchorFactory.Kn = throwable2 = throwable;
        }
        return throwable;
    }

    public static Throwable Fn(Throwable throwable) {
        if (HudAnchorFactory.Kn != null) {
            Throwable throwable2;
            hn = throwable2 = throwable;
        }
        return throwable;
    }
}
