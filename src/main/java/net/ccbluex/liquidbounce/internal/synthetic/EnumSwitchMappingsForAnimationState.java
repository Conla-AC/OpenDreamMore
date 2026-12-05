package net.ccbluex.liquidbounce.internal.synthetic;

import net.ccbluex.liquidbounce.ui.animation.TimedAnimationState;

public final class EnumSwitchMappingsForAnimationState {
    public static final int[] the;

    static {
        the = new int[TimedAnimationState.values().length];
        TimedAnimationState industry$the = TimedAnimationState.NOT_STARTED;
        EnumSwitchMappingsForAnimationState.the[((Enum) industry$the).ordinal()] = 1;
        TimedAnimationState industry$the2 = TimedAnimationState.DURING;
        EnumSwitchMappingsForAnimationState.the[((Enum) industry$the2).ordinal()] = 2;
        TimedAnimationState industry$the3 = TimedAnimationState.STOPPED;
        EnumSwitchMappingsForAnimationState.the[((Enum) industry$the3).ordinal()] = 3;
    }
}
