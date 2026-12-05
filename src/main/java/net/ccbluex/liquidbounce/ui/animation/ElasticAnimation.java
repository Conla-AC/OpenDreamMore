package net.ccbluex.liquidbounce.ui.animation;

public class ElasticAnimation extends Animation {
    float a;
    float in;
    boolean to;

    public ElasticAnimation(int intValue, double d, float f, float floatValue, boolean flag) {
        super(intValue, d);
        this.a = f;
        this.in = floatValue;
        this.to = flag;
    }

    public ElasticAnimation(
            int intValue,
            double d,
            float f,
            float floatValue,
            boolean flag,
            AnimationDirection experience2) {
        super(intValue, d, experience2);
        this.a = f;
        this.in = floatValue;
        this.to = flag;
    }

    @Override
    protected double be(double d) {
        double doubleValue;

        double doubleValue2 = Math.pow(d / (double) ((Animation) this).be, this.in);

        double doubleValue3 = this.a * 0.1F;

        double doubleValue4 = -10.0D;

        if (this.to) {
            doubleValue = Math.sqrt(doubleValue2);
            return Math.pow(2.0D, doubleValue4 * doubleValue) * Math.sin((doubleValue2 - doubleValue3 / 4.0D) * (6.283185307179586D / doubleValue3)) + 1.0;
        }
        doubleValue = doubleValue2;
        return Math.pow(2.0D, doubleValue4 * doubleValue) * Math.sin((doubleValue2 - doubleValue3 / 4.0D) * (6.283185307179586D / doubleValue3)) + 1.0;
    }
}
