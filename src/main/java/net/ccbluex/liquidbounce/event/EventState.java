package net.ccbluex.liquidbounce.event;

import org.jetbrains.annotations.NotNull;

public enum EventState {
    PRE("PRE"),
    POST("POST");

    private static final EventState[] and = new EventState[] {PRE, POST};
    @NotNull private final String of;

    static {
    }

    @NotNull
    public final String the() {
        return this.of;
    }

    private EventState(String text) {
        this.of = text;
    }
}
