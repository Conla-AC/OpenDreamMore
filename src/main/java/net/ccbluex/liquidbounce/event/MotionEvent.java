package net.ccbluex.liquidbounce.event;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class MotionEvent extends Event {
    @NotNull private final EventState the;
    private boolean onGround;

    public final boolean the() {
        return this.the == EventState.PRE;
    }

    @NotNull
    public final EventState be() {
        return this.the;
    }

    public final boolean getOnGround() {
        return this.onGround;
    }

    public final void setOnGround(boolean flag) {
        this.onGround = flag;
    }

    public MotionEvent(@NotNull EventState eventState, boolean flag) {
        Intrinsics.checkParameterIsNotNull((Object) eventState, "");
        this.the = eventState;
        this.onGround = flag;
    }
}
