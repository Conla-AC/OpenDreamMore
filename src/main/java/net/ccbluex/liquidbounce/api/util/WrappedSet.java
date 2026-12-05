package net.ccbluex.liquidbounce.api.util;

import java.util.Collection;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

public final class WrappedSet<O, T> extends WrappedCollection<O, T, Collection<? extends O>>
        implements Set<T>, KMappedMarker {
    private static <X> X checkedWrappedArgs(X wrapped, Object unwrapper, Object wrapper) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        Intrinsics.checkParameterIsNotNull(unwrapper, "");
        Intrinsics.checkParameterIsNotNull(wrapper, "");
        return wrapped;
    }

    public WrappedSet(
            @NotNull Set<? extends O> wrapped,
            @NotNull Function1<? super T, ? extends O> unwrapper,
            @NotNull Function1<? super O, ? extends T> wrapper) {
        super((Collection) checkedWrappedArgs(wrapped, unwrapper, wrapper), unwrapper, wrapper);
    }
}
