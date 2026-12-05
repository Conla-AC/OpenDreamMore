package net.ccbluex.liquidbounce.ui.animation;

public enum TimedAnimationState {
    NOT_STARTED,
    DURING,
    STOPPED;

    private static final TimedAnimationState[] of;

    static {
        TimedAnimationState[] timedAnimationStateArray = new TimedAnimationState[] {NOT_STARTED, DURING, STOPPED};

        of = timedAnimationStateArray;
    }
}
