package net.ccbluex.liquidbounce.api.util;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

public interface IWrappedArray<T> extends Iterable<T>, KMappedMarker {
    public static final Companion Companion = IWrappedArray.Companion.$$INSTANCE;

    public T get(int intValue);

    public void set(int intValue, T value);

    public static final class Companion {
        static final Companion $$INSTANCE;

        public final <T> void forEachIndexed(
                @NotNull IWrappedArray<? extends T> $this$forEachIndexed,
                @NotNull Function2<? super Integer, ? super T, Unit> action2) {
            Intrinsics.checkParameterIsNotNull($this$forEachIndexed, "");
            Intrinsics.checkParameterIsNotNull(action2, "");
            int index = 0;
            for (T item : $this$forEachIndexed) {
                Integer index2 = index;
                ++index;
                action2.invoke(index2, item);
            }
        }

        private Companion() {}

        static {
            Companion companion;
            $$INSTANCE = companion = new Companion();
        }
    }
}
