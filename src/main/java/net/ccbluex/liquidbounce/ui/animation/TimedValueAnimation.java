package net.ccbluex.liquidbounce.ui.animation;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.internal.synthetic.EnumSwitchMappingsForAnimationState;
import net.ccbluex.liquidbounce.utils.render.EaseUtils;
import net.ccbluex.liquidbounce.utils.render.easing.EasingCurve;
import net.ccbluex.liquidbounce.utils.render.easing.EasingMode;
import org.jetbrains.annotations.NotNull;

public final class TimedValueAnimation {
    @NotNull private TimedAnimationState the;
    private long be;
    @NotNull private final EasingCurve and;
    @NotNull private final EasingMode of;
    private final double a;
    private final double in;
    private final long to;

    @NotNull
    public final TimedAnimationState the() {
        return this.the;
    }

    public final void the(@NotNull TimedAnimationState industry$the) {
        Intrinsics.checkParameterIsNotNull((Object) industry$the, "");

        this.the = industry$the;
    }

    @NotNull
    public final TimedValueAnimation be() {
        if (this.the != TimedAnimationState.NOT_STARTED) {
            throw new IllegalStateException("Animation already started!");
        }

        this.be = System.currentTimeMillis();

        this.the = TimedAnimationState.DURING;
        return this;
    }

    public final double and() {
        double d;

        TimedAnimationState industry$the = this.the;
        switch (EnumSwitchMappingsForAnimationState.the[((Enum) industry$the).ordinal()]) {
            case 3:
                {
                    d = this.in;
                    return d;
                }
            default:
                {
                    throw new NoWhenBranchMatchedException();
                }
            case 1:
                {
                    d = this.a;
                    return d;
                }
            case 2:
        }

        double doubleValue = (double) (System.currentTimeMillis() - this.be) / (double) this.to;
        if (!(doubleValue > 1.0)) {
            EasingMode cover$the = this.of;
            EasingCurve cover$be = this.and;
            EaseUtils easeUtils = EaseUtils.the;
            d = this.a + (this.in - this.a) * easeUtils.the(cover$be, cover$the, doubleValue);
            return d;
        }

        this.the = industry$the.STOPPED;

        d = this.in;
        return d;
    }

    @NotNull
    public final EasingCurve of() {
        return this.and;
    }

    @NotNull
    public final EasingMode a() {
        return this.of;
    }

    public final double in() {
        return this.a;
    }

    public final double to() {
        return this.in;
    }

    public final long have() {
        return this.to;
    }

    public TimedValueAnimation(
            @NotNull EasingCurve cover$be,
            @NotNull EasingMode cover$the,
            double d,
            double doubleValue,
            long l) {
        Intrinsics.checkParameterIsNotNull((Object) cover$be, "");
        Intrinsics.checkParameterIsNotNull((Object) cover$the, "");
        this.and = cover$be;
        this.of = cover$the;
        this.a = d;
        this.in = doubleValue;
        this.to = l;
        this.the = TimedAnimationState.NOT_STARTED;
    }
}
