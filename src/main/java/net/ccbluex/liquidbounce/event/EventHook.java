package net.ccbluex.liquidbounce.event;

import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class EventHook {
    private final boolean isIgnoreCondition;
    @NotNull private final Listenable eventClass;
    @NotNull private final Method method;

    public final boolean isIgnoreCondition() {
        return this.isIgnoreCondition;
    }

    @NotNull
    public final Listenable getEventClass() {
        return this.eventClass;
    }

    @NotNull
    public final Method getMethod() {
        return this.method;
    }

    public EventHook(
            @NotNull Listenable listenable,
            @NotNull Method method,
            @NotNull EventTarget eventTarget) {
        Intrinsics.checkParameterIsNotNull(listenable, "");
        Intrinsics.checkParameterIsNotNull(method, "");
        Intrinsics.checkParameterIsNotNull(eventTarget, "");
        this.eventClass = listenable;
        this.method = method;
        this.isIgnoreCondition = eventTarget.ignoreCondition();
    }
}
