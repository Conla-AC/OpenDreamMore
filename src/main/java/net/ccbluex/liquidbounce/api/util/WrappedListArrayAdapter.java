package net.ccbluex.liquidbounce.api.util;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class WrappedListArrayAdapter<O, T> implements IWrappedArray<T> {
    @NotNull private final List<O> wrapped;
    @NotNull private final Function1<T, O> unwrapper;
    @NotNull private final Function1<O, T> wrapper;

    @Override
    public T get(int index) {
        return this.wrapper.invoke(this.wrapped.get(index));
    }

    @Override
    public void set(int index, T value2) {
        this.wrapped.set(index, this.unwrapper.invoke(value2));
    }

    @Override
    @NotNull
    public Iterator<T> iterator() {
        return new WrappedCollection.WrappedCollectionIterator<O, T>(this.wrapped.iterator(), this.wrapper);
    }

    @NotNull
    public final List<O> getWrapped() {
        return this.wrapped;
    }

    @NotNull
    public final Function1<T, O> getUnwrapper() {
        return this.unwrapper;
    }

    @NotNull
    public final Function1<O, T> getWrapper() {
        return this.wrapper;
    }

    public WrappedListArrayAdapter(
            @NotNull List<O> wrapped,
            @NotNull Function1<? super T, ? extends O> unwrapper,
            @NotNull Function1<? super O, ? extends T> wrapper) {
        Intrinsics.checkParameterIsNotNull(wrapped, "");
        Intrinsics.checkParameterIsNotNull(unwrapper, "");
        Intrinsics.checkParameterIsNotNull(wrapper, "");
        this.wrapped = wrapped;
        this.unwrapper = (Function1<T, O>) unwrapper;
        this.wrapper = (Function1<O, T>) wrapper;
    }
}
