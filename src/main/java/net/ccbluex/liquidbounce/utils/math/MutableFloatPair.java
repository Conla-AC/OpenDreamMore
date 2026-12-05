package net.ccbluex.liquidbounce.utils.math;

public class MutableFloatPair {
    private float the;
    private float be;

    public MutableFloatPair(float f, float floatValue) {
        this.the = f;
        this.be = floatValue;
    }

    public MutableFloatPair() {
        this.the = 0.0f;
        this.be = 0.0f;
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
