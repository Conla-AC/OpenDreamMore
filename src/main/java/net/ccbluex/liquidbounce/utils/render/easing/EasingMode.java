package net.ccbluex.liquidbounce.utils.render.easing;

import org.jetbrains.annotations.NotNull;

public enum EasingMode {
    FAST_AT_START("Out"),
    FAST_AT_END("In"),
    FAST_AT_START_AND_END("InOut");

    private static final EasingMode[] of;
    @NotNull private final String a;

    static {
        EasingMode[] easingModeArray = new EasingMode[] {FAST_AT_START, FAST_AT_END, null};
        int intValue = Integer.MIN_VALUE;

        easingModeArray[2] = FAST_AT_START_AND_END;
        of = easingModeArray;
    }

    @NotNull
    public final String the() {
        return this.a;
    }

    private EasingMode(String text) {
        this.a = text;
    }
}
