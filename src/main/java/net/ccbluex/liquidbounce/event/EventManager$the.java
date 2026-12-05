package net.ccbluex.liquidbounce.event;

import java.util.function.Predicate;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

final class EventManager$the implements Predicate {
    final Listenable the;

    public boolean test(Object value) {
        return this.the((EventHook) value);
    }

    public final boolean the(@NotNull EventHook eventHook) {
        Intrinsics.checkParameterIsNotNull(eventHook, "");

        return Intrinsics.areEqual(eventHook.getEventClass(), this.the);
    }

    EventManager$the(Listenable listenable) {
        this.the = listenable;
    }
}
