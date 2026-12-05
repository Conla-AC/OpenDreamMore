package net.ccbluex.liquidbounce.ui.client.clickgui.components;

import net.ccbluex.liquidbounce.ui.animation.Animation;
import net.ccbluex.liquidbounce.ui.animation.AnimationDirection;
import net.ccbluex.liquidbounce.ui.animation.SmoothStepAnimation;
import org.lwjgl.input.Mouse;

public class CategoryScrollController {
    private float the;
    private float be;
    private float and;
    private float of;
    private Animation a;

    public CategoryScrollController() {
        this.the = 3.4028235E38F;
        this.be = 0.0f;
        this.a = new SmoothStepAnimation(0, 0.0, AnimationDirection.BACKWARDS);
    }

    public void the(float f) {
        this.the = Math.max(0.0F, f);
        this.and = Math.max(-this.the, Math.min(0.0F, this.and));
    }

    public float the() {
        return this.the;
    }

    public void the(int intValue) {
        Animation someone2 = this.a;

        this.of = (float) ((double) this.and - someone2.have());

        this.and = this.and + (float) Mouse.getDWheel() / 4.0F;

        this.and = Math.max(Math.min(this.be, this.and), -this.the);

        this.a = new SmoothStepAnimation(intValue, this.and - this.of, AnimationDirection.BACKWARDS);
    }

    public boolean be() {
        return this.a.of();
    }

    public float and() {
        Animation someone2 = this.a;

        this.of = (float) ((double) this.and - someone2.have());

        return Math.max(-this.the, Math.min(0.0F, this.of));
    }
}
