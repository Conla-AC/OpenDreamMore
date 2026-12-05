package net.ccbluex.liquidbounce.ui.animation;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.utils.render.easing.EasingCurve;
import net.ccbluex.liquidbounce.utils.render.easing.EasingMode;
import org.jetbrains.annotations.NotNull;

public final class AnimatedDoubleValue {
    private TimedValueAnimation the;
    private double be;
    @NotNull private EasingCurve and;
    @NotNull private EasingMode of;
    private long a;

    public final double the() {
        if (this.the != null) {
            TimedValueAnimation industry2;

            TimedValueAnimation industry3 = this.the;
            if (industry3 == null) {
                Intrinsics.throwNpe();
            }

            this.be = industry3.and();

            TimedValueAnimation industry5 = this.the;
            if (industry5 == null) {
                Intrinsics.throwNpe();
            }
            if ((industry2 = industry5).the() == TimedAnimationState.STOPPED) {
                TimedValueAnimation industry6 = null;

                this.the = industry6;
            }
        }

        return this.be;
    }

    public final void the(double d) {

        TimedValueAnimation industry2;

        if (this.the != null) {
            if (this.the == null) return;

            TimedValueAnimation industry3 = this.the;
            if (industry3 == null) {
                Intrinsics.throwNpe();
            }
            if ((industry2 = industry3).to() == d) return;
        }

        this.the = new TimedValueAnimation(this.and, this.of, this.be, d, this.a).be();
    }

    @NotNull
    public final EasingCurve be() {
        return this.and;
    }

    public final void the(@NotNull EasingCurve cover$be) {
        Intrinsics.checkParameterIsNotNull((Object) cover$be, "");

        this.and = cover$be;
    }

    @NotNull
    public final EasingMode and() {
        return this.of;
    }

    public final void the(@NotNull EasingMode cover$the) {
        Intrinsics.checkParameterIsNotNull((Object) cover$the, "");

        this.of = cover$the;
    }

    public final long of() {
        return this.a;
    }

    public final void the(long l) {
        this.a = l;
    }

    public final double be(double d) {
        this.the(d);

        return this.the();
    }

    public AnimatedDoubleValue() {
        this.and = EasingCurve.NONE;
        this.of = EasingMode.FAST_AT_START;
        this.a = 300L;
    }
}
