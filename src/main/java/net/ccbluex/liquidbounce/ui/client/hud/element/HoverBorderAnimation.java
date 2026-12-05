package net.ccbluex.liquidbounce.ui.client.hud.element;

import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.utils.timer.DualClockTimer;
import net.minecraft.client.Minecraft;

public class HoverBorderAnimation {
    protected static final Minecraft the;
    private final float be;
    private final float and;
    private final float of;
    private final float a;
    private final float in;
    private final float to;
    private final long have;
    private final DualClockTimer it;
    private float I;
    private float that;
    private float recoveredField_fb4a87a6abd5;
    private float you;

    public HoverBorderAnimation(
            float f,
            float floatValue,
            float floatValue2,
            float floatValue3,
            long l,
            float floatValue4,
            float floatValue5) {
        this.it = new DualClockTimer();
        this.be = f;
        this.and = floatValue;
        this.of = floatValue2;
        this.a = floatValue3;
        this.I = f;
        this.that = floatValue;
        this.recoveredField_fb4a87a6abd5 = floatValue2;
        this.you = floatValue3;
        this.in = floatValue4;
        this.to = floatValue5;
        this.have = l;
    }

    public void the(int intValue, int intValue2) {
        if (!RenderUtilities.be(this.I, this.that, this.recoveredField_fb4a87a6abd5, this.you, intValue, intValue2)) {
            if (!this.it.be(this.have)) return;

            this.I = RenderUtilities.the(this.be, this.I, this.in) - 0.1F;

            this.that = RenderUtilities.the(this.and, this.that, this.in) - 0.1F;

            this.recoveredField_fb4a87a6abd5 = RenderUtilities.the(this.of, this.recoveredField_fb4a87a6abd5, this.in) - 0.1F;

            this.you = RenderUtilities.the(this.a, this.you, this.in) - 0.1F;

            this.it.and();
            return;
        }

        if (!this.it.be(this.have)) {
            return;
        }

        this.I = RenderUtilities.the(this.be - this.to / 2.0f, this.I, this.in) - 0.1F;

        this.that = RenderUtilities.the(this.and - this.to / 2.0f, this.that, this.in) - 0.1F;

        this.recoveredField_fb4a87a6abd5 = RenderUtilities.the(this.of + this.to, this.recoveredField_fb4a87a6abd5, this.in) - 0.1F;

        this.you = RenderUtilities.the(this.a + this.to, this.you, this.in) - 0.1F;

        this.it.and();
    }

    public void the(float f, float floatValue, float floatValue2, float floatValue3) {
        this.I = f;

        this.that = floatValue;

        this.recoveredField_fb4a87a6abd5 = floatValue2;

        this.you = floatValue3;
    }

    public float the() {
        return this.be;
    }

    public float be() {
        return this.and;
    }

    public float and() {
        return this.of;
    }

    public float of() {
        return this.a;
    }

    public float a() {
        return this.I;
    }

    public float in() {
        return this.that;
    }

    public float to() {
        return this.recoveredField_fb4a87a6abd5;
    }

    public float have() {
        return this.you;
    }

    public float it() {
        return this.in;
    }

    public float I() {
        return this.to;
    }

    public long that() {
        return this.have;
    }

    public DualClockTimer recoveredMethod_b0ef13e33906() {
        return this.it;
    }

    static {
        the = Minecraft.func_71410_x();
    }
}
